# Darkstone Vortex — Architecture Overview

**Document status:** Public, high-level overview. This document describes the project's major areas without disclosing private implementation details of proprietary Vortex systems.

## 1. Project foundation

Darkstone Vortex is a customized derivative of **Winlator**, using Winlator v11.2.0 as its initial compatibility baseline. It retains and adapts the existing Windows-compatibility foundation while introducing a substantially redesigned Android application experience and original functionality developed by Darkstone Games.

The exact upstream revision, modifications, dependencies, and redistribution requirements must be documented for each public source snapshot. Third-party licenses continue to apply to their respective components.

## 2. Main application areas

| Area | Public purpose | Status |
|---|---|---|
| Android application and interface | Vortex navigation, dashboard, settings, game library, and container management | Custom development; release snapshot in preparation |
| Windows compatibility foundation | Supports running Windows software through the underlying compatibility stack | Winlator-based foundation; publication review pending |
| Vortex systems | Project-specific features that extend the Vortex experience | Experimental feature under testing; other systems planned |
| Documentation and release materials | Explain project scope, supported configurations, and release information | In preparation |

## 3. Vortex systems — public overview

The following descriptions intentionally remain high-level. Private implementation code, internal architecture, algorithms, and detailed operating procedures are maintained separately and are not documented in this public repository.

| System | Purpose | Public status |
|---|---|---|
| Vortex Adaptive Engine | Device- and game-aware optimization guidance | Planned |
| Adaptive Frame Pacing | Smoother and more consistent frame delivery | Planned |
| Automatic Game Profiles | Separate settings for individual games | Planned |
| Vortex Compatibility Intelligence (VCI) | Compatibility information and troubleshooting assistance | Planned |
| Vortex Graphics Optimization Engine (VGOE) | A unified experience for supported graphics optimizations | Planned |
| Vortex RenderMind | Per-game graphics component configuration assistance | **Experimental — tested, but not fully validated; may work partially, incorrectly, or not at all** |

### Vortex RenderMind — limitations and validation

Vortex RenderMind is experimental and has been tested, but validation is not complete on physical devices, across different games, or with all relevant graphics configurations. Depending on the device or game, it may work as expected, work only partially, behave incorrectly, or fail to work. It may provide incorrect recommendations or select unsuitable components. Its recommendations are not a guarantee of successful game launch or stable performance. Users should check settings for each game and retain the ability to restore the previous configuration.

A feature will not be described as device-verified or release-ready until the corresponding tests have been completed and recorded. A successful CI build is build evidence, not a substitute for physical-device testing.

## 4. General design principles

- Preserve the underlying compatibility functionality required by existing workflows.
- Keep the Vortex application experience distinct from the compatibility foundation.
- Prefer clear, user-controlled settings and explain meaningful trade-offs.
- Avoid claiming support for capabilities that the device or runtime does not expose.
- Keep proprietary Vortex implementation separate from the public source snapshot.
- Respect the licenses and notices of Winlator and all other third-party components.

## 5. Validation and release evidence

For each public release, maintainers should record the exact source snapshot, build result, Android test device, relevant configuration, test scenario, observed result, and known limitations.

The project distinguishes between:
- **Implemented:** the feature's implementation has been completed.
- **Build verified:** the relevant source revision completed the configured automated build.
- **Device verified:** the application or feature was installed and tested on a physical device.
- **Release published:** the reviewed source and corresponding release artifacts have been published.

These statuses must not be treated as interchangeable.

See [Platform and Hardware Support](PLATFORM_SUPPORT.md), [Roadmap](ROADMAP.md), [Release Process](RELEASE_PROCESS.md), and [Licensing Inventory](LICENSING_INVENTORY.md).
