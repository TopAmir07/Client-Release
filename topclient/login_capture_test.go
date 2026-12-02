package main

import "testing"

func TestExpectedOAuthRedirect(t *testing.T) {
	prefix := "https://login.live.com/oauth20_desktop.srf"
	if !isExpectedOAuthRedirect(prefix+"?code=one-time-code", prefix) {
		t.Fatal("expected the exact Microsoft redirect with a code to be accepted")
	}
	for _, raw := range []string{
		"https://login.live.com.evil.example/oauth20_desktop.srf?code=x",
		"https://login.live.com/oauth20_desktop.srf.evil?code=x",
		"http://login.live.com/oauth20_desktop.srf?code=x",
		"https://example.com/oauth20_desktop.srf?code=x",
		"https://login.live.com/oauth20_desktop.srf?state=only",
		"https://user@login.live.com/oauth20_desktop.srf?code=x",
	} {
		if isExpectedOAuthRedirect(raw, prefix) {
			t.Fatalf("unexpectedly accepted redirect: %s", raw)
		}
	}
}
