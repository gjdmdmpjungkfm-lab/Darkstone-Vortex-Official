# Changelog

All notable, user-visible changes to **Darkstone Vortex** will be documented here.

This project follows the principles of [Keep a Changelog](https://keepachangelog.com/en/1.1.0). Version numbers will follow [Semantic Versioning](https://semver.org/) where practical.

## [Unreleased]

### Added
- Public-facing overview of the six Vortex systems, limited to names and brief purpose descriptions.
- Clear distinction between the Winlator-derived compatibility foundation, public Vortex application source, and privately maintained proprietary systems.
- Explicit build and device-validation status definitions.

### Changed
- Updated project description to identify Vortex as a substantially customized Winlator-derived project.
- Simplified architecture, roadmap, and licensing documentation to avoid publishing proprietary system implementation details.
- Clarified that the six proprietary Vortex system implementations are excluded from the planned public source snapshot.
- Updated RenderMind status to distinguish completed implementation and successful automated build from pending physical-device validation.
- Aligned third-party licensing documentation with the Winlator-based project structure.

### Not changed
- No third-party license obligations are waived or changed by these documentation updates.
- No device compatibility is newly claimed.
- No proprietary system implementation source is added to this repository.

---

## [1.0] — 2026-12-05

### Released
- Published the official Vortex 1.0 APK through GitHub Releases.
- Published the curated Vortex application source overlay snapshot in `vortex-source/`.
- Documented the experimental status of RenderMind and the limits of the public source snapshot.

### Notes
- The public source snapshot is not a standalone copy of the complete upstream Winlator application.
- The third-party license inventory remains incomplete; consult `THIRD_PARTY_LICENSES.md` and `docs/LICENSING_INVENTORY.md` before redistribution.
- Device and game compatibility claims remain limited to documented tests.
