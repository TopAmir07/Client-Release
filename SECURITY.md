# Security Policy

TopClient is a free Minecraft launcher. It does not use product keys, paid activation, or a TopClient account.

## Security goals

- No hidden remote-control feature, spyware, keylogger, or credential collection.
- Microsoft authentication is used for Minecraft sign-in; account tokens are stored locally using Windows DPAPI.
- The launcher’s local HTTP interface binds to 127.0.0.1 and uses a random token.
- Outbound launcher requests are restricted to HTTPS and an explicit host allowlist.
- Launcher updates are checked against SHA-256 checksums before installation.
- Modpack imports validate download hosts and checksums; executable and script files from embedded overrides are skipped, and embedded JAR files are held disabled until the user chooses to enable them.

These are design measures, not a guarantee that every release is free of vulnerabilities or antivirus false positives.

## Reporting a security issue

Please do not post passwords, Microsoft tokens, private account data, or exploit details in a public issue. Report suspected security problems privately to the repository maintainer through GitHub's available private reporting/contact options.

Include the TopClient version, Windows version, steps to reproduce, and relevant sanitized logs. Remove usernames, file paths, tokens, and other personal details before sharing logs.

## Antivirus detections

TopClient will not ask users to disable Microsoft Defender, add an exclusion, or run an unknown script to install it. If a release is detected, do not bypass the warning. Check that the download came from the official release page and report a suspected false positive to Microsoft for review.

Code signing, checksums, and public source code improve verifiability but cannot guarantee that every antivirus product will show no warning.
