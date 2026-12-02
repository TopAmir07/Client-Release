package main

import "testing"

func TestNewer(t *testing.T) {
	cases := []struct {
		a, b string
		want bool
	}{{"2.4.0", "2.3.0", true}, {"v2.10.0", "2.9.9", true}, {"2.3.0", "2.3.0", false}, {"2.3", "2.3.1", false}, {"3.0.0-beta", "2.9", true}}
	for _, c := range cases {
		if newerThan(c.a, c.b) != c.want {
			t.Fatalf("%s > %s should be %v", c.a, c.b, c.want)
		}
	}
	settings = map[string]any{"updateRepo": "https://github.com/bloom/TopClient/"}
	if updateRepo() != "bloom/TopClient" {
		t.Fatal(updateRepo())
	}
	settings["updateRepo"] = "../evil"
	if updateRepo() != "" {
		t.Fatal("bad repo accepted")
	}
}

func TestTagFromURL(t *testing.T) {
	m := tagFromURL.FindStringSubmatch("https://github.com/BestOfAfrika/TopClient/releases/tag/v4.3.2")
	if m == nil || m[1] != "v4.3.2" {
		t.Fatal(m)
	}
}


func TestReleaseAssetURL(t *testing.T) {
	repo, tag := "TopAmir07/Client-Release", "v2.0.0"
	browser := "https://github.com/TopAmir07/Client-Release/releases/download/v2.0.0/TopClient.exe"
	api := "https://api.github.com/repos/TopAmir07/Client-Release/releases/assets/12345"
	if !releaseAssetURL(browser, repo, tag, "TopClient.exe", false) {
		t.Fatal("expected official browser asset URL to be accepted")
	}
	if !releaseAssetURL(api, repo, tag, "TopClient.exe", true) {
		t.Fatal("expected official API asset URL to be accepted")
	}
	for _, bad := range []string{
		"https://github.com/other/repo/releases/download/v2.0.0/TopClient.exe",
		"https://github.com/TopAmir07/Client-Release/releases/download/v2.0.0/other.exe",
		"http://github.com/TopAmir07/Client-Release/releases/download/v2.0.0/TopClient.exe",
		"https://evil.example/TopClient.exe",
		"https://api.github.com/repos/other/repo/releases/assets/12345",
		"https://api.github.com/repos/TopAmir07/Client-Release/releases/assets/not-a-number",
	} {
		if releaseAssetURL(bad, repo, tag, "TopClient.exe", false) ||
			releaseAssetURL(bad, repo, tag, "TopClient.exe", true) {
			t.Fatalf("unexpectedly accepted URL: %s", bad)
		}
	}
}

func TestReleaseTagValidation(t *testing.T) {
	for _, tag := range []string{"v1.2.3", "1.0.0-beta", "release_2026"} {
		if !releaseTagRe.MatchString(tag) {
			t.Fatalf("expected tag to be accepted: %s", tag)
		}
	}
	for _, tag := range []string{"", "../evil", "v1/../../evil", "tag?query"} {
		if releaseTagRe.MatchString(tag) {
			t.Fatalf("unexpectedly accepted tag: %s", tag)
		}
	}
}


func TestUpdateLockSerializesInstallPaths(t *testing.T) {
	upd.mu.Lock()
	oldBusy := upd.busy
	upd.busy = false
	upd.mu.Unlock()
	defer func() {
		upd.mu.Lock()
		upd.busy = oldBusy
		upd.mu.Unlock()
	}()

	if !beginUpdate() {
		t.Fatal("first update should acquire the lock")
	}
	if beginUpdate() {
		t.Fatal("second simultaneous update must be rejected")
	}
	if !upd.busy {
		t.Fatal("update lock should remain busy")
	}
	endUpdate()
	if upd.busy {
		t.Fatal("update lock should be released")
	}
	if !beginUpdate() {
		t.Fatal("a later update should be allowed after release")
	}
	endUpdate()
}
