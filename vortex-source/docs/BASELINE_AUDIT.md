# Upstream Baseline Audit Checklist

This checklist is for the initial Winlator 11.2.0 source import.

## Source integrity
- [ ] Confirm the tag resolves to the intended commit.
- [ ] Record the full commit SHA.
- [ ] Import source and submodules without changing their revisions.
- [ ] Record upstream remotes and the method used to import.
- [ ] Check for unexpected generated files or binaries.

## Build
- [ ] Identify the documented Android/Gradle/NDK/JDK versions.
- [ ] Confirm required SDK components.
- [ ] Build a debug APK from a clean checkout.
- [ ] Record build command, environment, and result.
- [ ] Resolve only build blockers; keep patches small and documented.

## Runtime baseline
- [ ] Install the baseline APK on the primary test device.
- [ ] Launch and complete initial setup.
- [ ] Create a container using default settings.
- [ ] Confirm basic input and display functionality.
- [ ] Export logs with private information removed.
- [ ] Record crashes, thermal behavior, and frame pacing only where measurable.

## License and notices
- [ ] Read the upstream license file.
- [ ] Inventory submodules and their licenses.
- [ ] Inventory bundled assets and binary components.
- [ ] Preserve required copyright and license notices.
- [ ] Determine source-distribution obligations for any redistributed binaries.

## Deliverable
A baseline report containing the exact source revision, build environment, build status, install status, known issues, and license/notice inventory.
