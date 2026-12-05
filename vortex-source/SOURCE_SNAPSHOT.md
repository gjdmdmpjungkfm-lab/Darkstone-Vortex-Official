# Vortex project source snapshot

This directory contains the project-owned source files and build overlays copied from the `ui-redesign` branch of `gjdmdmpjungkfm-lab/darkstone-vortex`.

- Source branch: `ui-redesign`
- Source commit: `9e6d99d201518c7a1560dd7255904048821b1aed`
- Upstream baseline used by the build workflow: Winlator `v11.2.0`
- Snapshot purpose: preserve the Vortex launcher overlay, project resources, scripts, documentation, and CI workflow in the official repository.

## Scope

This is the complete tracked project overlay from the Vortex development repository at the source commit, with the Vortex RenderMind implementation and all known integration points removed from this public snapshot.

The following were excluded:
- `VortexRenderCore.java`
- `VortexRenderMind.java`
- `VortexRenderMindControl.java`
- `VortexRenderMindSwitch.java`
- The RenderMind settings control in `settings_fragment.xml`
- RenderMind-specific UI and launch logic in `VortexRunExeFragment.java`
- The RenderMind-specific ProGuard keep rule

The ordinary executable-launch path remains in `VortexRunExeFragment.java`; removing RenderMind does not remove the general .exe launcher.

## Important: upstream source is separate

This snapshot is the Vortex-owned overlay, not a standalone copy of the complete Winlator application. The preserved CI workflow checks out the Winlator v11.2.0 repository and its submodules separately before applying these files. The upstream application source and third-party components must be obtained from their original repositories and distributed under their respective licenses.

Review the official repository's `THIRD_PARTY_LICENSES.md`, `docs/THIRD_PARTY.md`, and `docs/LICENSING_INVENTORY.md` before redistributing or publishing a build. This snapshot does not by itself certify that every upstream component or binary asset is cleared for redistribution.

## Build and R8

The preserved workflow configures the upstream app build to use R8's optimized default ProGuard configuration and this snapshot's `launcher/proguard-rules.pro`. R8 shrinking/obfuscation is a build-time transformation; it is not encryption and does not make reverse engineering impossible.

The workflow is retained as source material under this directory. GitHub Actions only runs workflows located at the repository's root `.github/workflows` directory, so this archived copy is not automatically an active workflow in the Official repository.
