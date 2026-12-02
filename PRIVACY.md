# TopClient Privacy

Last reviewed: 2026-12-02

TopClient is intended to be a free Minecraft launcher. It does not require a TopClient account, a product key, a paid plan, or license activation.

## Data stored on your device

- Launcher settings, profiles, and local launcher state are stored in the TopClient application-data folder.
- Minecraft account access and refresh tokens are stored in an encrypted file using Windows DPAPI. DPAPI protects the file for the Windows user account on that PC. The launcher does not send these tokens to a TopClient server.
- The launcher UI receives account display information (such as the Minecraft name and UUID), not the stored access or refresh tokens.
- Downloaded game files, mods, skins, logs, and caches are stored locally in the launcher data folder.
- The launcher log may contain diagnostic information. Avoid sharing it publicly without checking it for personal information first.

## Network connections

The launcher source currently uses HTTPS requests to the services needed for its features:

- Microsoft sign-in and token refresh, Xbox authentication, and Minecraft services when you choose to sign in or launch Minecraft.
- Mojang/Minecraft services for game metadata, libraries, assets, and skins.
- Fabric services when installing Fabric.
- Modrinth for mod search, project information, downloads, and modpack features.
- GitHub Releases for launcher update checks and downloads.
- Dawn for public profile-share links when you use that feature.
- LRCLIB only when the optional lyrics feature is enabled.

The launcher periodically checks whether a signed-in Microsoft account needs its token refreshed while the launcher is open. This is part of keeping Minecraft sign-in ready; it communicates with Microsoft's sign-in services.

TopClient's launcher API listens on the local computer (127.0.0.1) and uses a random local token. It is not intended to be accessible from other devices on your network.

## Analytics and advertising

The launcher source reviewed for this document does not include an analytics or advertising SDK, and no TopClient telemetry endpoint is configured. This statement describes the current source code and may need updating if future versions add services.

## Your choices

- You can use the launcher without signing in until you want to use Minecraft account features.
- You can remove a Microsoft account from the launcher's account screen.
- You can disable optional lyrics features.
- You can inspect the public source code and release history.

This document is informational and should be updated whenever the launcher's network behavior or data handling changes.
