# Darkstone Vortex — Third-Party Licenses Register

**Status: preliminary register — not a completed license audit.**

This file is the central index of licenses that may apply to Darkstone Vortex and its release packages. It must be updated against the exact source revision and APK selected for each release. A component must not be marked cleared for distribution until its exact version, license text, notices, modifications, and redistribution obligations have been checked.

This register is a project record, not legal advice or a substitute for qualified legal review.

## 1. Confirmed upstream license information

| Component | Version / revision | License information currently identified | Source | Audit status |
|---|---|---|---|---|
| Winlator | v11.2.0 initial baseline | The upstream repository identifies **GNU Lesser General Public License v2.1 (LGPL-2.1)** at its root. The exact applicable variant and the license of every individual file or bundled component must still be verified against the precise source snapshot used by Vortex. | [Winlator upstream repository](https://github.com/brunodev85/winlator) · [GNU LGPL v2.1 text](https://www.gnu.org/licenses/old-licenses/lgpl-2.1.html) | **Partially identified — not cleared for release** |

The Winlator root license must not be assumed to cover every submodule, native library, runtime, graphics driver, font, icon, image, or other bundled asset. Those items may carry separate licenses and notices.

## 2. Components requiring identification

The following categories are known or reasonably expected to require inspection in the release source and APK. Their individual licenses are **not confirmed in this register**.

| Component category | What must be recorded | Current status |
|---|---|---|
| Winlator submodules | Repository, pinned commit, license, notices, modifications | Not inventoried |
| Java / Android dependencies | Artifact name, exact version, publisher, license, notices | Not inventoried |
| Native libraries and runtimes | Library name, version, origin, license, source obligations | Not inventoried |
| Graphics translation layers and drivers | Exact component/build, source, license, redistribution terms | Not inventoried |
| Fonts | Font family, version, author, license, embedding/redistribution terms | Not inventoried |
| Icons, images, textures and other assets | Exact asset, creator, source, license, attribution requirements | Not inventoried |
| Build tools and bundled utilities | Tool/version, distribution status, license and notices | Not inventoried |
| Other APK-bundled binaries | File/package identity, origin, license, redistribution permission | Not inventoried |

Do not infer a license from a component's name, download page, file extension, or the license of its parent project.

## 3. Vortex-created materials

Vortex-created materials must be separated from third-party materials and assigned terms only after ownership and contributor rights are verified.

| Material | Intended treatment | Current status |
|---|---|---|
| Six proprietary Vortex systems | Private implementation; intended to remain outside the public source snapshot and subject to a project-specific proprietary policy | Ownership and exact-file inventory pending |
| Vortex application UI and app-shell code | License must be decided for the exact files selected for public release | Not inventoried |
| Vortex documentation | File-specific terms or a documentation license must be decided | Review pending |
| Vortex logo and original artwork | Confirm creator, ownership, source files, and any embedded third-party elements | Not inventoried |

The [Proprietary Vortex Components Notice](VORTEX-PROPRIETARY-LICENSE.md) is currently a draft project notice. It applies only to original Vortex materials that the project owns or is authorized to license. It does not replace or override any third-party license, and it should not be treated as a completed legal review.

## 4. Required record for every component

Before a component is marked reviewed, add all applicable information:

1. Component name and purpose.
2. Exact version, commit, package coordinate, or binary identifier.
3. Original source and project URL.
4. Exact license identifier and applicable license variant.
5. Full license text or a stable source for that text.
6. Copyright, attribution, and required notice text.
7. Whether Vortex modified the component, and where those modifications are recorded.
8. Source-code, relinking, corresponding-source, or offer requirements, if applicable.
9. Binary redistribution and notice requirements.
10. Trademark, branding, and asset restrictions, if applicable.
11. Exact source paths and APK artifacts containing the component.
12. Reviewer, review date, evidence, and release version.

## 5. Release-specific license package

For each APK release, prepare a license package that corresponds to the exact artifact. Depending on the components actually included, it should contain:

- This updated register.
- The applicable full license texts.
- Required copyright and attribution notices.
- Required source code or corresponding-source materials and instructions.
- A record of modifications to licensed components.
- Any required written permissions for assets or binaries.
- A mapping from distributed components to their licenses and locations in the APK or source snapshot.

A link to an upstream project is not a substitute for providing materials that the applicable license requires Vortex to distribute.

## 6. Release clearance rules

- **Identified** means a likely license or source has been found; obligations are not yet fully checked.
- **Reviewed** means the exact version, license text, notices, modifications, and obligations have been examined and recorded.
- **Cleared for release** means the exact files and release artifact have been checked for the intended distribution and all required materials are included.

No component is cleared merely because the application builds or runs. No license should be guessed to fill an incomplete inventory. If a component's origin or redistribution permission cannot be established, exclude it from the release candidate until resolved.

## 7. Related documents

- [Third-party components and licensing overview](docs/THIRD_PARTY.md)
- [Licensing inventory checklist](docs/LICENSING_INVENTORY.md)
- [Project licensing policy](LICENSING_POLICY.md)
- [Proprietary Vortex components notice](VORTEX-PROPRIETARY-LICENSE.md)
- [Release process](docs/RELEASE_PROCESS.md)
- [Publication readiness checklist](docs/PUBLICATION_CHECKLIST.md)

---

**Important:** This register currently identifies the Winlator upstream root license only. It does not claim that all dependencies have been discovered, that the complete APK is legally cleared, or that the first release is ready for distribution. Complete the inventory against the exact release candidate before publishing the APK.
