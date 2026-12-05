# Darkstone Vortex

<div align="center">

### Customized Windows Gaming Environment for Android

**A Winlator-based Android gaming environment with a redesigned interface, improved workflows, and original Vortex systems.**

[Project Roadmap](docs/ROADMAP.md) · [Architecture](docs/ARCHITECTURE.md) · [Changelog](CHANGELOG.md) · [Support](SUPPORT.md) · [Security](SECURITY.md)

</div>

---

> [!IMPORTANT]
> **Public source snapshot — Vortex 1.0.** The official repository is public. Download the published APK from [GitHub Releases](../../releases/tag/v1.0). Compatibility is device- and game-dependent; see the testing and licensing documents for current limitations.

## About

**Darkstone Vortex** (short name: **Vortex**) is an Android Windows gaming environment developed by **Darkstone Games**.

Vortex is based on **Winlator** and retains its Windows-compatibility foundation. It is a substantially customized derivative: Darkstone Games has redesigned the application interface, navigation, menus, and user workflows, and is developing additional Vortex-specific functionality. Vortex is not simply an unchanged Winlator build or a visual reskin.

The project aims to make configuring, managing, and launching supported Windows games on Android clearer and more convenient. Actual compatibility depends on the device, Android version, graphics components, configuration, and individual game.

## Vortex Systems

Vortex includes six original systems developed specifically for the project. This public documentation intentionally provides only their names and high-level purpose. It does not publish internal designs, implementation details, algorithms, or development instructions.

| System | Public description | Status |
|---|---|---|
| **Vortex Adaptive Engine** | Provides device- and game-aware optimization guidance. | Planned |
| **Adaptive Frame Pacing** | Focuses on smoother and more consistent frame delivery. | Planned |
| **Automatic Game Profiles** | Makes it easier to keep separate settings for individual games. | Planned |
| **Vortex Compatibility Intelligence (VCI)** | Helps users understand compatibility issues and possible solutions. | Planned |
| **Vortex Graphics Optimization Engine (VGOE)** | Brings supported graphics optimization options together. | Planned |
| **Vortex RenderMind** | Helps configure suitable graphics components for individual games. | **Experimental — tested, but not fully validated; may work partially, incorrectly, or not work in some cases.** |

> [!WARNING]
> **Vortex RenderMind is experimental.** The feature has been tested, but testing and validation are not yet complete across physical devices, different games, and graphics configurations. Depending on the device or game, it may work as expected, work only partially, behave incorrectly, or fail to work. Its recommendations do not guarantee that a game will launch correctly. Verify settings for each game and be prepared to restore the previous configuration.

The status shown here reflects the evidence currently available. A successful automated build confirms that the configured build completed; it does not by itself confirm correct behavior on a physical device. Planned systems will be marked implemented only after their implementation has been reviewed and verified.

The source code for the six proprietary Vortex systems is maintained separately and is not part of the planned public source snapshot. The public repository may describe their purpose at a high level, but does not contain their private implementation.

## Project direction

- **Distinctive Vortex interface** — a cohesive identity, landscape-first navigation, and a gaming-focused experience.
- **Fully redesigned customizable controls** — a new control configuration experience intended to let users create and adjust separate layouts for different games.
- **Improved container and game management** — clearer workflows for configuring and launching supported Windows software.
- **Original Vortex functionality** — project-specific systems designed to improve usability and reduce manual setup.
- **Device-aware guidance** — recommendations based on capabilities that can actually be detected.
- **Conservative optimization** — prioritize stability, explain trade-offs, and keep user control.
- **Local-first diagnostics** — useful troubleshooting information without hidden telemetry or automatic uploads.

The customizable control system is planned as a complete redesign. Users are intended to be able to configure controls for their own preferences and create game-specific layouts. The initial device test's control experience should therefore not be interpreted as a limitation of the planned Vortex control system.

Performance also varies by game and hardware. Not every demanding Windows game can reach 60 FPS on every device; Vortex aims to help users find the most stable performance their device and the individual game can reasonably deliver.

## Technical foundation

Darkstone Vortex is based on **Winlator v11.2.0** as its initial compatibility baseline. In technical terms, it is a customized Winlator-derived project. It retains and adapts existing compatibility components while adding a substantially redesigned Android application experience and original Vortex functionality.

Winlator-derived and other third-party components remain subject to their own licenses. The exact source revision, submodules, bundled components, modifications, and redistribution obligations still require a complete release-specific audit. Vortex-specific proprietary systems are kept outside the public source snapshot.

### Long-term direction: universal fork adaptation and dynamic paths

A long-term goal of Darkstone Vortex is to make Winlator-derived projects easier to adapt and fork independently.

During Vortex development, the project encountered components that rely on hardcoded paths associated with the original Winlator application identity. Such assumptions can make it difficult for developers to build an independent fork with a different application ID and its own Android data directories. Addressing this properly may require adapting build scripts and application code, as well as rebuilding affected native components and other parts of the compatibility stack.

In the future, Vortex plans to introduce a centralized configuration and path-resolution approach. The intended direction is to let a developer configure a fork's application identity and relevant paths in one place, then have the build and runtime components use those settings wherever technically possible. The work may also make selected adapted Winlator compatibility components reusable independently of the Vortex launcher.

**This is a long-term planned initiative, not a feature currently claimed as implemented and not a requirement for the immediate release.** It will be undertaken when the project reaches the stage where independent fork portability is needed. The goal is to reduce manual source edits and make it easier for other developers to adapt the code to their own projects, while preserving applicable upstream licenses and notices.


### Long-term direction: Vortex Extension System

Another planned long-term direction is a **Vortex Extension System** that would let users add community-created optimization features to an already installed copy of Vortex, without needing a separate full APK build for every extension.

The intended model is an extension interface with documented, versioned Vortex APIs and a defined package/manifest format. Extensions could provide things such as game-specific optimization profiles or additional configuration helpers. Users should be able to review an extension's information, install it, enable or disable it, and remove it independently. Compatibility checks, conflict handling, clear permissions, and a way to recover from a faulty extension are important parts of the design.

#### Community extensions and official adoption

A community-created extension may be considered for **official inclusion in Vortex**. This would not happen automatically: the project team would review its functionality, compatibility, security, maintenance readiness, licensing, and documentation before accepting it. If accepted, it could become an officially recognized, community-developed Vortex system or feature.

Unlike the six original proprietary Vortex systems, an accepted community-developed system is intended to remain **publicly open source**. Its complete source code and the materials needed to build and maintain it would be published, with clear author attribution and an explicit compatible open-source license. The original community author would be credited, and the project would document whether the feature is community-maintained or maintained by Darkstone Games.

Community authorship does not make a feature part of the official Vortex release by itself. Until it passes review and is accepted, it remains an independent community extension and must not be presented as an official Vortex system.

**This is a future plan, not a feature currently available or implemented.** The extension format, API, review process, and distribution method still need to be designed.

For safety and reliability, the initial design should prefer constrained configuration-based extensions and documented APIs over unrestricted execution of arbitrary code. Extensions should not receive automatic access to private Vortex system implementations, arbitrary Android files, shell commands, or privileged device operations. Any broader capabilities would require a separate security design and explicit user consent.

### Application installation model

The current Vortex build uses the same application identity as Winlator and replaces an existing Winlator installation. It is **not designed to be installed alongside the original Winlator app**. Back up important data before switching applications.

## Repository model

This repository is the curated destination for reviewed, publication-ready source snapshots, official project documentation, and official releases.

Active development, experiments, unfinished changes, and the private implementation of Vortex's proprietary systems remain outside this repository. Only source approved for publication, with its applicable license and notices, should be transferred here.

## Project status

| Area | Status |
|---|---|
| Winlator compatibility foundation | Base identified; exact release snapshot and license audit pending |
| Vortex application and interface | Public Vortex 1.0 source overlay snapshot published; not a complete standalone Winlator source tree |
| Vortex RenderMind | Experimental; tested but not fully validated; may work partially, incorrectly, or not at all |
| Other five Vortex systems | Planned; no implementation status claimed here |
| Public source snapshot | Published in this repository; see `vortex-source/` and its scope notes |
| Official APK | Published as Vortex 1.0 in [GitHub Releases](../../releases/tag/v1.0) |
| Device compatibility | OPPO Reno12 F 4G (CPH2687) physically tested; one game's initial test showed performance of up to approximately 11 FPS; results vary by game; broader compatibility remains unverified |
| Third-party license audit | Incomplete; required notices and redistribution obligations must be verified before further redistribution |

See the [roadmap](docs/ROADMAP.md) for project milestones.

## Downloads

The official **Vortex 1.0** APK is available through [GitHub Releases](../../releases/tag/v1.0). Review the release notes and checksum before installing. Compatibility remains limited to the devices and games actually tested.

## Documentation

- [Project roadmap](docs/ROADMAP.md)
- [Architecture overview](docs/ARCHITECTURE.md)
- [Platform and hardware support](docs/PLATFORM_SUPPORT.md)
- [Device testing and community verification](docs/DEVICE_TESTING.md)
- [Release process](docs/RELEASE_PROCESS.md)
- [Third-party components and licensing](docs/THIRD_PARTY.md)
- [Complete third-party license register](THIRD_PARTY_LICENSES.md)
- [Licensing policy](LICENSING_POLICY.md)
- [Proprietary Vortex components notice](VORTEX-PROPRIETARY-LICENSE.md)
- [Branding policy](BRANDING_POLICY.md)
- [Contribution guidelines](CONTRIBUTING.md)
- [Support and bug reports](SUPPORT.md)
- [Security policy](SECURITY.md)
- [Community standards](CODE_OF_CONDUCT.md)
- [Public release readiness checklist](docs/PUBLICATION_CHECKLIST.md)
- [Licensing inventory](docs/LICENSING_INVENTORY.md)
- [Changelog](CHANGELOG.md)

## Credits and licensing

Darkstone Vortex is based on [Winlator](https://github.com/brunodev85/winlator) and may include other third-party software. The initial compatibility baseline is Winlator v11.2.0; this does not mean every bundled dependency uses the same license.

The project intends a component-based publication model. Publicly released files will carry the licenses applicable to those files. Original proprietary Vortex systems are excluded from the public source snapshot. Third-party code and materials remain governed by their own licenses, and required notices and source-distribution obligations must be preserved.

No repository-wide license is being declared until the exact publication contents and license compatibility have been audited. Source visibility is not a permission to reuse proprietary implementation materials, and a proprietary notice cannot override rights granted by third-party licenses.

See the [Licensing Policy](LICENSING_POLICY.md), [Proprietary Vortex Components Notice](VORTEX-PROPRIETARY-LICENSE.md), and [Licensing Inventory](docs/LICENSING_INVENTORY.md). These are project-planning documents, not a final legal opinion. The inventory is incomplete.

Darkstone Vortex is an independent project and is not affiliated with Microsoft, Android, Qualcomm, Winlator, game publishers, or driver developers unless explicitly stated. Users are responsible for holding appropriate licenses for Windows software and games.

## Vortex 1.0 project source snapshot

The project-owned Vortex source overlay from the development repository's `ui-redesign` branch is preserved in [`vortex-source/`](vortex-source/README.md). The public snapshot excludes Vortex RenderMind implementation and integration code. It is a Vortex overlay, not a standalone copy of the upstream Winlator application; see the snapshot README and licensing documents before redistribution.
