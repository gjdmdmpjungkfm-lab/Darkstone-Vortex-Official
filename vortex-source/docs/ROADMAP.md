# Roadmap

Dates are intentionally not promised. Each stage depends on feasibility and testing.

## Phase 0 — Foundation
- [x] Private repository created.
- [x] Project identity and initial documentation.
- [x] Select upstream source and exact revision: Winlator v11.2.0.
- [ ] Audit upstream and third-party licenses.
- [ ] Document build environment and Android support.
- [ ] Choose primary test device and test application.
- [ ] Establish versioning and issue workflow.

## Phase 1 — Reproducible baseline (active)
- [ ] Import/fork upstream cleanly at the approved tag.
- [ ] Build APK using documented instructions.
- [ ] Install and launch on the primary device.
- [ ] Record baseline issues and limitations.
- [ ] Verify packaging and redistribution requirements.
- [ ] Keep upstream changes minimal and documented.

## Phase 2 — Darkstone identity and launcher
- [ ] Branding and app identity.
- [ ] Launcher/navigation shell.
- [ ] Container list and management.
- [ ] Game/application library.
- [ ] Launch flow and useful error messages.
- [ ] Logs and supported import/export.

## Phase 3 — Device detection and profiles
- [ ] Capability detection with unknown-value handling.
- [ ] Profile schema and versioning.
- [ ] Safe presets and validation.
- [ ] Backup/restore/reset.
- [ ] Plain-language setting explanations.

## Phase 4 — Vortex Adaptive Engine
- [ ] Inventory verified runtime options.
- [ ] Implement rule-based recommendations first.
- [ ] Include explanation, tradeoff, and confidence.
- [ ] User approval and rollback.
- [ ] Test against recorded scenarios.

## Phase 5 — Adaptive Frame Pacing
- [ ] Verify available telemetry.
- [ ] Implement supported FPS cap choices.
- [ ] Test frame-time consistency.
- [ ] Add conservative hysteresis and dwell.
- [ ] Clearly report when measurement is unavailable.

## Phase 6 — Wider testing
- [ ] Test multiple Snapdragon/Adreno generations.
- [ ] Recruit voluntary testers on additional devices.
- [ ] Provide report template and sanitization.
- [ ] Maintain known issues and tested configurations.
- [ ] Evaluate other GPU families as resources allow.

## Phase 7 — Public beta readiness
- [ ] Privacy/security review.
- [ ] Licensing and attribution audit.
- [ ] Reproducible release build.
- [ ] Installation and troubleshooting guide.
- [ ] Publish tested results and limitations.
- [ ] Decide release and support channels.

Priority: baseline first, launcher second, profiles and recommendations third, adaptive behavior only after reliable measurement and testing.
