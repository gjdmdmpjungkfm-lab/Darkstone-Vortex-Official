# Compatibility and Testing

Compatibility varies by Android version, device architecture, GPU/driver, runtime components, game version, container configuration, and software-specific requirements. Maintain a tested list, not universal support claims.

## Initial focus
Snapdragon/Adreno Android devices and Vulkan paths where supported by the integrated stack. Keep architecture flexible for other hardware later. GPU drivers and backends are not universal; verify support for each device/runtime combination.

## Test report fields
- App build/version.
- Android version.
- Device, SoC, GPU, when voluntarily provided.
- Runtime/component versions.
- Game or app version.
- Profile, settings, resolution, FPS cap.
- Result: launches, playable, issues, or failed in this tested configuration.
- FPS/frame-time observations if measured.
- Stability, graphics, audio, and input issues.
- Reproduction notes and sanitized logs.
- Thermal/performance observations without unsafe stress testing.

## Status vocabulary
- Untested — no verified report.
- Launches — starts, playability not established.
- Playable — usable under stated test conditions.
- Stable in test — no significant issues during a specified test, not a guarantee.
- Issues — known problem described.
- Failed in tested configuration — failure documented with configuration.

## Safe testing
Testing should be ordinary use. Do not recommend extreme stress tests, unsafe temperatures, bypassing protections, or firmware modification as a requirement.

Community reports are voluntary. Users should be able to remove identifying details before sharing. Do not require automatic telemetry.