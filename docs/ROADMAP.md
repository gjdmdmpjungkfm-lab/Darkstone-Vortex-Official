# Darkstone Vortex — Project Roadmap

This roadmap presents the public project direction and high-level milestones. It intentionally avoids private implementation plans for proprietary Vortex systems. Statuses reflect recorded work and verification, not estimates or promises.

> **Current stage:** private pre-release preparation. Vortex RenderMind has been tested, but testing and validation are not yet complete across physical devices, different games, and graphics configurations. Depending on the device or game, it may work as expected, work only partially, behave incorrectly, or fail to work. The other five systems remain planned.

## Phase 0 — Project and publication foundation

- [x] Create the official repository.
- [x] Add project overview and repository documentation.
- [x] Define contribution, support, and security guidance.
- [ ] Complete the source, dependency, asset, and license audit.
- [ ] Confirm the exact public source snapshot and required notices.

## Phase 1 — Vortex application release

- [ ] Confirm the exact Winlator-derived compatibility source revision.
- [ ] Prepare the reviewed Vortex application source snapshot.
- [ ] Complete the landscape-first application experience and core navigation.
- [ ] Verify container and game-management workflows.
- [ ] Produce a clean automated APK build from the approved source snapshot.
- [ ] Install and test the release candidate on the primary Android device.
- [ ] Publish known issues and verified compatibility information.

## Phase 2 — Vortex systems

The public repository lists the six systems by name and purpose only. Their proprietary implementation details are maintained separately.

| System | Public goal | Status |
|---|---|---|
| Vortex Adaptive Engine | Device- and game-aware optimization guidance | Planned |
| Adaptive Frame Pacing | Smoother frame delivery | Planned |
| Automatic Game Profiles | Individual game settings | Planned |
| Vortex Compatibility Intelligence (VCI) | Compatibility assistance | Planned |
| Vortex Graphics Optimization Engine (VGOE) | Supported graphics optimization options | Planned |
| Vortex RenderMind | Per-game graphics component configuration assistance | **Experimental — tested, but not fully validated; may work partially, incorrectly, or not at all** |

### Vortex RenderMind — testing notice

Vortex RenderMind has been tested, but its testing and validation are not complete on physical devices, individual games, or all supported graphics configurations. Depending on the device or game, it may work as expected, work only partially, behave incorrectly, or fail to work. It may also select unsuitable settings or make incorrect recommendations. It is not a guarantee that a game will launch or run correctly. Users should verify changes per game and keep a way to restore previous settings.

A system's status will be advanced only when its implementation and relevant verification evidence are available. The project will not label an untested feature as device-verified.

## Phase 3 — Compatibility and device testing

- [ ] Maintain a list of physically tested device and runtime configurations.
- [ ] Record Android version, chipset, GPU, graphics configuration, and test results.
- [ ] Document known compatibility limitations.
- [ ] Evaluate additional device families as testing resources allow.
- [ ] Distinguish intended targets from confirmed compatible devices.
- [ ] Validate Vortex RenderMind recommendations across different games and graphics configurations before changing its status.

## Phase 4 — Public release

- [ ] Complete the source and third-party license audit.
- [ ] Confirm that proprietary Vortex implementation is excluded from the public source snapshot.
- [ ] Complete privacy and security review.
- [ ] Build and install-test the official APK.
- [ ] Publish the reviewed source snapshot and required third-party notices.
- [ ] Publish the APK, release notes, checksum, and verified compatibility information.

## Phase 5 — Long-term fork portability and dynamic paths

**Status: planned for the future; not part of the immediate release scope.**

A long-term Vortex goal is to reduce the hardcoded Winlator application-path assumptions that make independent forks difficult to build and maintain.

When this work becomes necessary, the project intends to:

- Identify hardcoded package IDs and filesystem paths across the Android application, build scripts, native components, launch scripts, and compatibility files.
- Introduce centralized fork configuration for the application ID and other fork-specific settings.
- Resolve Android application data, files, and cache directories dynamically wherever supported, rather than assuming the original Winlator package path.
- Adapt and rebuild affected native components and related artifacts where runtime path resolution alone is insufficient.
- Make selected adapted Winlator compatibility components reusable by other projects without requiring the complete Vortex launcher, where licensing and technical dependencies permit.
- Document the configuration process so developers can create their own forks without manually editing many unrelated source files.

This initiative is intended to give developers more freedom to adapt the source code to their own projects. It does not mean that every component can use arbitrary paths without changes, nor that the work has already been implemented. The exact scope will be determined by a source audit and tested incrementally when this roadmap phase is started.


## Phase 6 — Vortex Extension System and community-developed systems

**Status: long-term planned feature; not implemented and not part of the immediate release scope.**

The project plans to explore a Vortex Extension System that allows users to add community-created optimization features to an already installed Vortex app, without rebuilding or reinstalling the complete APK for each extension.

The intended direction includes:

- Define a documented, versioned extension API and a package format with a manifest describing the author, purpose, version, supported Vortex versions, compatibility requirements, and requested capabilities.
- Allow users to import or install extensions separately, inspect their information and permissions, and enable, disable, update, or remove them independently.
- Support game-specific optimization profiles and other narrowly scoped configuration extensions through approved Vortex interfaces.
- Check compatibility and detect conflicts between extensions; provide diagnostic information and a recovery path if an extension causes problems.
- Establish a community submission and review process before any extension can be presented as an official Vortex feature.
- Provide clear author attribution, contribution terms, source publication, and maintenance expectations for accepted community work.

### Community extension adoption into official Vortex

A community-created extension may be proposed for adoption into the official Vortex project. Acceptance is subject to review by the project team; submitting or installing an extension does not automatically make it official.

The review should cover at least functionality, compatibility, security, code quality, licensing, documentation, and whether the feature can be maintained. The project team may accept it, request changes, defer it, or decline it.

If accepted as an official community-developed Vortex system or feature:

- Its **complete source code** will be publicly available in the official project repository or a clearly linked official source repository.
- The source and build/maintenance materials needed to work on it will be published, subject to the chosen license and any third-party obligations.
- The original community author and other contributors will receive clear credit.
- Its license will be explicitly stated and compatible with the components it uses.
- Its status will identify it as community-developed, rather than implying that Darkstone Games originally authored it.
- The project will document who is responsible for maintaining it and how future changes are reviewed.

This is intentionally different from the six original proprietary Vortex systems, whose implementation source is maintained separately. An accepted community-developed system is intended to remain open source; it must not be used as a route to expose or depend on private implementation details of those proprietary systems.

### Security and compatibility principles

The initial extension design should favor constrained, declarative configuration packages and documented APIs rather than unrestricted execution of arbitrary code. Extensions should not automatically receive arbitrary filesystem access, shell execution, privileged Android operations, or access to private Vortex system internals. Any extension capability beyond the documented interface would require a separate security design, clear disclosure, and explicit user consent.

The final package format, API, signing or integrity checks, distribution model, review workflow, and update mechanism have not yet been selected. These decisions must be made before implementation. Community extensions will need clear warnings that third-party code is not automatically trusted or guaranteed to work.

This phase is a future direction only. No extension manager, public extension catalog, community-to-official promotion pipeline, or extension API is currently claimed as implemented.

## Prioritization principles

1. **Reliability before claims:** publish only what can be supported by evidence.
2. **Verification before status changes:** a successful build is not the same as a successful device test.
3. **Preserve compatibility:** avoid unnecessary disruption to the Winlator-derived foundation.
4. **User control:** keep settings understandable and changes recoverable.
5. **License compliance:** respect upstream and third-party obligations.
6. **Protect proprietary implementation:** publish only the approved public source and high-level system descriptions.

See [Platform and Hardware Support](PLATFORM_SUPPORT.md), [Release Process](RELEASE_PROCESS.md), and [Publication Checklist](PUBLICATION_CHECKLIST.md).
