# Rights and third-party licence status

Last reviewed: 2026-12-03

This file is a source-review record, not legal advice and not a grant of rights.

## TopClient launcher

There is currently no root-level `LICENSE` file in this repository. Do not assume that the launcher source is public domain, MIT, Apache-2.0, or otherwise freely reusable. Until the maintainer chooses and adds a licence, the default copyright rules apply to the original launcher code.

The launcher is distributed without a TopClient product key, paid activation, or TopClient account. That does not change the copyright status of its source code or third-party components.

## TopClient Fabric mod and inherited source

- `topclient-mod/LICENSE` currently contains a copyright notice and “All rights reserved.”
- `topclient-mod/README.md` identifies this project as a fork of AfrikaClient 26.2 and says that AfrikaClient is based on lvstrng's client source.
- The public repository inspected for BestOfAfrika/AfrikaClient did not contain a root `LICENSE` file at the time of this review, and its GitHub repository metadata did not identify a licence.
- The upstream lvstrng source licence could not be independently verified from the public source references available during this review.

**Do not treat the absence of a licence file as permission to copy, modify, publish, or sell upstream code.** Before redistributing source-derived portions, obtain and retain written permission or a verifiable licence from the relevant upstream rightsholders. Preserve all required attribution and restrictions. Do not replace the existing all-rights-reserved notice with an open-source licence unless the people who own all covered code have authorised that change.

## Third-party components identified in the mod build

These are the licences indicated by the upstream projects' public repository metadata or the bundled licence file. Verify the exact version and licence terms of the resolved artifact before making a release.

| Component | Version used by this project | Licence status / source |
|---|---:|---|
| Fabric API | 0.161.0+26.2 | Apache-2.0 — https://github.com/FabricMC/fabric-api |
| Fabric Loader | 0.20.1 | Apache-2.0 — https://github.com/FabricMC/fabric-loader |
| Project Lombok | 1.18.44 | Upstream repository reports “Other” / NOASSERTION; inspect the exact release's bundled licence before redistribution — https://github.com/projectlombok/lombok |
| JetBrains annotations | 24.1.0 | Apache-2.0 — https://github.com/JetBrains/java-annotations |
| Inter font | Bundled font files | The bundled `src/main/resources/assets/topclient/font/INTER_LICENSE.txt` records SIL OFL-1.1 and Apache-2.0 terms. Keep that notice with the font files. |

The Gradle build currently declares these dependencies. This table is not a complete binary software bill of materials: transitive dependencies and any files copied into the final JAR must also be checked.

## Minecraft

Minecraft game files are obtained from Mojang/Microsoft services by the launcher. They are not TopClient-owned assets and must not be repackaged or redistributed as if they were TopClient files. Follow the applicable Minecraft EULA and usage guidelines: https://www.minecraft.net/eula

## Release checklist

Before publishing a new source archive or mod JAR:

1. Confirm written permission or a verifiable licence for all inherited AfrikaClient/lvstrng code.
2. Generate a complete dependency inventory for the exact release, including transitive dependencies and embedded resources.
3. Include the required third-party copyright and licence notices in the source archive and, where required, in the distributed JAR.
4. Keep Minecraft game files out of TopClient release assets.
5. Do not advertise the whole project as MIT, Apache-2.0, or another open-source licence unless every included part is actually covered by that grant.
