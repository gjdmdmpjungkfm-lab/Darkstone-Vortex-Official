# Third-Party Components and Licensing

> **Central license register:** see [THIRD_PARTY_LICENSES.md](../THIRD_PARTY_LICENSES.md) for the consolidated component/license register, required evidence, and release-specific license package checklist. The register is preliminary and is not a completed audit.

Darkstone Vortex is a substantially customized derivative of **Winlator**. It uses Winlator v11.2.0 as its initial compatibility baseline and may include libraries, drivers, fonts, icons, and binary components from other projects.

Vortex retains and adapts the compatibility foundation while adding a redesigned Android application experience and original Vortex functionality. This project description does not change the licenses of upstream or third-party components.

## Known upstream baseline

| Component | Version | Source | License status | Publication status |
|---|---|---|---|---|
| Winlator | v11.2.0 baseline | [brunodev85/winlator](https://github.com/brunodev85/winlator) | Upstream repository identifies LGPL-2.1; this does not establish the license of every file, submodule, bundled dependency, driver, or binary. | Exact source snapshot and redistribution audit pending |

This table is not a complete dependency inventory. Upstream may contain submodules and bundled components with separate terms.

## Vortex proprietary systems

The six original Vortex systems are developed specifically for Darkstone Vortex. The public repository provides only their names and brief purpose descriptions. Their implementation source is maintained separately and is excluded from the planned public source snapshot.

## Required audit fields

For every included third-party component, record:
- Name, exact version or commit, and source URL.
- License identifier and a copy of the applicable license text.
- Copyright and attribution notices.
- Local modifications and patches.
- Source-distribution or corresponding-source obligations.
- Binary redistribution conditions.
- Trademark or branding restrictions.
- Review status, reviewer, and date.
- Exact files or package artifacts that contain the component.

## Before publishing

- Preserve all required upstream notices and license files.
- Include source code or corresponding materials where required.
- Audit submodules, native libraries, drivers, fonts, icons, images, and bundled binaries separately.
- Do not apply Vortex proprietary restrictions to third-party materials in conflict with their licenses.
- Keep a record of modifications against upstream.
- Do not imply endorsement by upstream maintainers.
- Confirm that each repository license and component license is compatible with the intended release.
- Keep proprietary Vortex implementation outside the public source snapshot.

## Inventory

| Component | Version / revision | License | Modifications | Obligations reviewed | Cleared for redistribution |
|---|---|---|---|---|---|
| Winlator base | v11.2.0 baseline | LGPL-2.1 identified at upstream root | Exact changes to inventory | No | No |
| Submodules | To be inventoried | Unknown | Unknown | No | No |
| Runtime libraries | To be inventoried | Unknown | Unknown | No | No |
| Graphics / driver components | To be inventoried | Unknown | Unknown | No | No |
| Fonts and visual assets | To be inventoried | Unknown | Unknown | No | No |
| Public Vortex-created code and assets | To be inventoried | Component-specific license to be assigned | Pending | No | No |
| Proprietary Vortex systems | Maintained outside the planned public source snapshot | Project-specific proprietary materials, subject to rights ownership verification | Private implementation | Not applicable to public source | Not included |

Do not add a repository-wide LICENSE file until the publication contents and compatibility have been reviewed. Do not mark any component cleared until the audit evidence is recorded.
