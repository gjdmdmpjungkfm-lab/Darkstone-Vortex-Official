# Project Overview

## Identity
- Name: Darkstone Vortex
- Repository: darkstone-vortex
- Description: Windows Gaming Environment for Android
- Tagline: Adaptive Windows gaming on Android.
- Optimizer: Vortex Adaptive Engine
- Frame pacing system: Adaptive Frame Pacing
- Status: Foundation / pre-development

## Problem
Compatibility environments expose many technical options. Users may not know which runtime, graphics backend, resolution, or profile suits their device and game. Settings that work on one phone may perform poorly or fail on another.

## Mission
Create a dependable Android launcher and optimization toolkit around a mature Windows compatibility stack, helping users configure, launch, diagnose, and tune supported Windows software.

## Initial audience
Android users interested in supported Windows games, users who want simpler settings, and community testers willing to voluntarily report compatibility across devices.

## In scope
- Android app and launcher interface.
- Integration with an upstream compatibility runtime.
- Container, game, and profile management.
- Capability detection where APIs permit.
- User-approved presets and recommendations.
- Local diagnostics and optional report export.
- FPS cap and pacing controls where supported.
- Community compatibility testing.

## Out of scope initially
- Recreating Wine or a complete emulator from scratch.
- Guaranteeing all Windows games work.
- Bypassing DRM, anti-cheat, or licensing.
- Bundling game files or copyrighted assets without permission.
- Requiring root.
- Hidden analytics or mandatory cloud accounts.
- Changing Android system settings the app cannot control.

## Intended user flow
1. Install and read a clear first-run notice.
2. Inspect detected device capabilities; unknown values remain unknown.
3. Create or import a supported container/profile.
4. Add a game/application and launch configuration.
5. Review baseline settings and optional recommendations.
6. Apply selected settings and launch.
7. Review available diagnostics and restore prior settings if needed.
8. Optionally export a sanitized report for troubleshooting.

## Success criteria
- Build instructions can reproduce a working app.
- Baseline runtime works on the primary test device.
- Settings are understandable and reversible.
- Recommendations include reasons and confidence.
- Compatibility reports document the tested configuration.
- Diagnostic export does not silently include personal information.