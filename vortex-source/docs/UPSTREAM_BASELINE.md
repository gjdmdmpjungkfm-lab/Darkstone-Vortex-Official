# Upstream Selection: Winlator 11.2.0

**Decision:** Use the official Winlator **v11.2.0** release as the initial upstream baseline for Darkstone Vortex.

- Upstream repository: https://github.com/brunodev85/winlator
- Release: https://github.com/brunodev85/winlator/releases/tag/v11.2.0
- Tag: `v11.2.0`
- Release commit shown by upstream: `fb66541`
- Upstream license: LGPL-2.1 (verify the exact license file and obligations in the source snapshot before redistribution)

## Why this baseline

We chose the official stable release rather than an experimental beta or an unrelated fork. This gives us a known starting point with the upstream project's existing Wine/Box86/Box64 integration and Android app.

The release notes list updated Mesa Turnip, XInput raw input support, rendered-image presentation improvements, and an optional foreground-service mode. These are upstream features, not Darkstone Vortex changes.

## Rules for importing

1. Pin the exact tag/commit; do not silently track upstream `main`.
2. Preserve upstream history where feasible and keep a clear record of our modifications.
3. Audit submodules and bundled components individually; the top-level license does not replace component-specific notices.
4. Do not remove attribution or license files.
5. Do not advertise features or compatibility until they have been built and tested in this project.
6. First goal is a reproducible baseline build and install—not optimization or UI redesign.

## Current status

Selection approved. Source import and build verification are not yet complete.
