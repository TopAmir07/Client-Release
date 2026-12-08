# OneClient research and clean-room implementation notes

Last reviewed: 2026-12-08

This document records a design-reference review for TopClient. It does not grant TopClient any rights to OneClient code, assets, names, logos, or branding. It is not legal advice.

## Reference project

- Project: Polyfrost OneClient / OneLauncher
- Repository reviewed: https://github.com/Polyfrost/OneLauncher
- Licence file: https://github.com/Polyfrost/OneLauncher/blob/main/LICENSE
- Attribution file: https://github.com/Polyfrost/OneLauncher/blob/main/ATTRIBUTION.md
- The repository identifies its source code as GNU GPL version 3 only (GPL-3.0-only).
- The attribution file states that Polyfrost branding and specified graphics/assets are all-rights-reserved. Those materials must not be copied into TopClient.

## Legal implementation boundary

For this project, OneClient is used only as a reference for broad product ideas and user-experience patterns. TopClient implementations must be independently designed and written, using TopClient's existing architecture, naming, visual identity, and assets.

Do not:
- copy or adapt OneClient source files, code snippets, UI artwork, logos, icons, fonts, screenshots, or other protected assets;
- use Polyfrost or OneClient branding in TopClient;
- imply endorsement, affiliation, or compatibility that has not been authorised;
- assume that a public repository or a visible feature is automatically free to copy.

If a future change genuinely needs to incorporate GPL-3.0-only code, stop and perform a separate licence-compatibility review first. Incorporating GPL-covered code may impose GPL obligations on the combined covered work, including source-distribution and licence-notice requirements. Do not mix such code into TopClient as a shortcut.

## Independent TopClient feature directions

These are general feature concepts, not copied implementations:

1. **Module discovery:** searchable categories, clear module descriptions, and visible status for unavailable or planned modules.
2. **HUD customisation:** a TopClient-native editor for positioning and configuring supported HUD elements.
3. **Profile-aware configuration:** save and restore client settings per Minecraft profile, with safe defaults.
4. **Mod discovery:** show loader/game-version compatibility before installation and preserve required dependency handling.
5. **Appearance controls:** original TopClient themes, colour controls, motion preferences, and accessible contrast.
6. **Launcher navigation:** consistent page navigation, clear loading/error states, and keyboard-accessible controls.

## Review checklist for future changes

- [ ] Feature is implemented independently; no OneClient code or protected assets were copied.
- [ ] TopClient name, logo, visual identity, and existing architecture are retained.
- [ ] Third-party libraries and assets have their own licence review and required notices.
- [ ] Compatibility is checked against the actual Minecraft version and loader.
- [ ] Build and relevant tests pass before claiming the feature is ready.
- [ ] Any remaining limitations are described honestly in the UI and release notes.
