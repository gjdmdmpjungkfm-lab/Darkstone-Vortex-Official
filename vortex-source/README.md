# Darkstone Vortex

**Windows Gaming Environment for Android**  
*Adaptive Windows gaming on Android.*

Darkstone Vortex is an Android Windows-gaming environment based on the Winlator v11.2.0 compatibility foundation. The preview introduces a Vortex launcher, branded navigation, a violet/cyan theme, container-list cards, and a simplified game-library entry point. The native compatibility engine remains upstream-derived while the UI is being replaced incrementally.

**Core principle: stable frame pacing and compatibility are more important than chasing the highest FPS counter.**

**Status: early preview.** Vortex is a Winlator-derived fork and uses the Winlator application identity, so installing Vortex replaces the existing Winlator installation. It cannot currently be installed alongside the original Winlator app. UI modernization is in progress; not all upstream screens have been redesigned yet.

## Vision
- Reuse mature compatibility components instead of recreating Wine, CPU translation, and graphics translation from scratch.
- Build a clean mobile-first launcher and game library.
- Detect device capabilities and recommend appropriate settings.
- Optimize conservatively, transparently, and reversibly.
- Prioritize Snapdragon/Adreno devices initially while keeping the design extensible.

## Planned systems
- Vortex Launcher — game library, search, guided add-game entry, and launch cards.\n- Vortex UI — custom brand identity, global violet/cyan palette, and redesigned container list.
- Vortex Adaptive Engine — device/game-aware recommendations and, later, optional automatic adaptation.
- Adaptive Frame Pacing — sustainable frame targets and consistent delivery.
- Diagnostics — local logs and user-controlled report export.

## Preview APK builds

The GitHub Actions workflow builds from the Winlator v11.2.0 source foundation. The current Vortex build uses Winlator's application identity and replaces the original Winlator installation. This is a preview build, not a release.

## Preview build
The APK build is automated with GitHub Actions. Android SDK setup installs platform-tools explicitly to avoid the removed legacy `tools` package.

## Docs
- Project overview: docs/PROJECT_OVERVIEW.md
- Proposed architecture: docs/ARCHITECTURE.md
- Roadmap: docs/ROADMAP.md
- Development and AI rules: docs/DEVELOPMENT.md
- Optimization principles: docs/OPTIMIZATION.md
- Compatibility testing: docs/COMPATIBILITY.md
- Privacy: docs/PRIVACY.md
- Third-party licensing: docs/THIRD_PARTY.md

## Principles
- No promise of universal game compatibility or 60 FPS.
- Do not assume one graphics driver works across all GPUs.
- Recommendations must explain tradeoffs and be reversible.
- Automatic changes must be opt-in.
- No hidden telemetry or automatic report uploads.
- Preserve upstream licenses, notices, and source obligations.

Darkstone Vortex is an independent project and is not affiliated with Microsoft, Android, Qualcomm, Winlator, game publishers, or driver developers unless explicitly stated. Users are responsible for having appropriate licenses for Windows software and games.