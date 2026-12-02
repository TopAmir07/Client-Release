package main

import "testing"

func TestAnalyzeCrashOutOfMemory(t *testing.T) {
	title, hint, _, suspects := analyzeCrash("java.lang.OutOfMemoryError: Java heap space", nil)
	if title != "Minecraft ran out of memory" || hint == "" || len(suspects) != 0 {
		t.Fatalf("unexpected analysis: title=%q hint=%q suspects=%v", title, hint, suspects)
	}
}

func TestAnalyzeCrashJavaVersion(t *testing.T) {
	title, _, _, _ := analyzeCrash("java.lang.UnsupportedClassVersionError: class file version mismatch", nil)
	if title != "A mod needs a newer Java" {
		t.Fatalf("unexpected title: %q", title)
	}
}

func TestAnalyzeCrashModDependency(t *testing.T) {
	report := "- Mod 'Example Mod' (example_mod) requires version 2.0 of another mod"
	title, _, _, suspects := analyzeCrash(report, map[string]modFile{
		"example_mod": {File: "example-mod.jar", Name: "Example Mod", Enabled: true},
	})
	if title != "Two of your mods don't fit together" {
		t.Fatalf("unexpected title: %q", title)
	}
	if len(suspects) != 1 || suspects[0].ModID != "example_mod" || suspects[0].File != "example-mod.jar" || !suspects[0].Enabled {
		t.Fatalf("unexpected suspects: %#v", suspects)
	}
}

func TestAnalyzeCrashUnknownCauseIsHonest(t *testing.T) {
	title, hint, _, _ := analyzeCrash("Minecraft stopped unexpectedly", nil)
	if title != "Minecraft crashed" || hint == "" {
		t.Fatalf("unexpected fallback: title=%q hint=%q", title, hint)
	}
}
