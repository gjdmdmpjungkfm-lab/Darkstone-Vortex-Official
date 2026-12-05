# Proposed Architecture

This is a design direction, not a description of code that already exists. Inspect the chosen upstream project and adapt to its actual structure before implementation.

## Layer 1 — Compatibility runtime
Reuse the upstream Windows compatibility stack, container tooling, Wine, CPU translation, graphics translation, and other supported components. Avoid privately replacing mature low-level technologies.

## Layer 2 — Android application
Application lifecycle, permissions, navigation, launcher UI, container management, game library, settings, import/export, and diagnostics.

## Layer 3 — Device capabilities
Read only supported and available information, such as Android version, ABI, GPU/graphics API capability, RAM information, display modes, and thermal status where APIs exist. Clearly distinguish measured, estimated, and unknown values. Avoid guessing based on device marketing names.

## Layer 4 — Profiles and configuration
- Device profile: capabilities, not sensitive personal data.
- Game profile: selected title, executable, launch options, settings, notes.
- Runtime profile: container and backend configuration.
- Presets: named configurations.
- Versioned data models with migration, backup, and restore.

Validate values against the actual runtime version. Unsupported settings must not be silently accepted.

## Layer 5 — Vortex Adaptive Engine
Initially a testable recommendation engine. It evaluates available signals and supported options, explains recommendations, and applies changes only according to the user's automation policy. Dynamic changes are a later stage and must be restricted to settings verified as safe to change during runtime.

## Layer 6 — Adaptive Frame Pacing
Select sustainable frame targets only when the game, runtime, and display support them. Candidate caps may include 30, 40, 45, 50, or 60 FPS. Use hysteresis and minimum dwell time to prevent constant switching. Use reliable frame-time measurements if available. Never claim active adaptation when telemetry is unavailable.

## Layer 7 — Diagnostics
Local categorized logs, failure summaries, and previewable sanitized exports. No automatic uploads by default.

## Conceptual modules
- launcher
- runtime integration
- containers
- game library
- profiles and persistence
- device detection
- optimizer
- frame pacing
- diagnostics
- privacy controls

## Constraints
- Keep UI independent of low-level runtime details.
- Optimizer logic should be testable without launching a game.
- Avoid circular dependencies.
- Do not assume all devices expose the same capabilities.
- Preserve upstream behavior and trace changes.
- Keep user data app-private and document backup behavior.