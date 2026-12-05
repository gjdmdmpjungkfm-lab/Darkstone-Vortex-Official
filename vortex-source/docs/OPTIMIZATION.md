# Optimization Principles

## Objective
Aim for smooth and sustainable performance rather than the largest FPS number. Stable pacing at a sustainable target can feel better than fluctuating FPS. Software cannot remove physical CPU, GPU, memory, thermal, or compatibility limits.

## Vortex Adaptive Engine
Start as a recommendation system. Later, consider a clearly user-enabled automatic mode for a limited set of verified and reversible changes.

## Inputs, if reliably available
- Selected game and profile.
- Device capabilities.
- Supported runtime options.
- FPS and frame-time signals.
- CPU/GPU load signals, if trustworthy and exposed.
- Android thermal status, when supported.
- User preference: quality, balanced, smoothness, or battery.

Unknown signals remain unknown. Do not fabricate telemetry.

## Recommendation areas
Only verified options from the integrated runtime may be considered: resolution/scaling, supported graphics backend, compatibility profile, CPU translation options, FPS cap, and documented game settings.

Recommendations must explain tradeoffs. For example, reducing render resolution may help a GPU-limited workload but reduce sharpness.

## Bottleneck handling
- GPU-limited: consider lowering resolution or graphics settings if adjustable.
- CPU-limited: investigate workload and verified options; do not promise a preset will fix it.
- Memory pressure: warn and avoid risky changes.
- Thermal limits: suggest reducing sustained workload or lowering target; respect device thermal protection.
- Compatibility issues: prefer a known-working configuration over performance tweaks.

Do not react aggressively to one noisy measurement.

## Frame pacing
- Choose sustainable targets rather than forcing 60.
- Candidate targets may be 30/40/45/50/60 where supported.
- Prioritize consistency and frame-time stability.
- Use hysteresis and minimum dwell time to avoid rapid target changes.
- Make automatic adaptation bounded and conservative.
- If telemetry is unavailable, provide manual settings and disclose the limitation.

## User control
Manual control remains available. Recommendations are previewed. Automatic mode is opt-in. Users can disable it per game and restore prior settings. Changes are logged locally.

## Testing
Evaluate FPS when measurable, frame-time consistency, stutter, visual quality, stability, thermal indicators, and battery use when meaningful. FPS alone is not proof of improvement.