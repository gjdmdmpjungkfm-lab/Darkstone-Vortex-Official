# Release Process

This document defines the publication path from private development to an official Darkstone Vortex release.

## Repository roles

- **Private development repository:** active implementation, experiments, incomplete work, and development builds.
- **Darkstone-Vortex-Official:** reviewed source snapshots, public documentation, and official release history.

The public repository must not be used as a live mirror of every development commit. Updates are curated and published after review.

## Publication stages

1. **Freeze a candidate:** identify the exact development commit or source snapshot intended for publication.
2. **Review changes:** inspect the diff, build configuration, dependencies, assets, and generated files.
3. **Audit licensing:** verify every upstream component, submodule, library, driver, font, icon, and bundled binary.
4. **Review privacy and security:** remove secrets, signing material, private logs, personal data, and local machine files.
5. **Build:** run the documented CI build from a clean checkout.
6. **Validate:** download the resulting APK, install it, and test the documented core flows on the target device(s).
7. **Publish source:** transfer only the approved source snapshot and required notices.
8. **Tag and release:** create a version tag, update the changelog, and publish release notes with the verified APK.
9. **Maintain:** document known issues and publish fixes through the same process.

## Release checklist

### Source and licensing
- [ ] Exact source revision recorded.
- [ ] Third-party inventory and license obligations reviewed.
- [ ] Required source code and notices included.
- [ ] No unauthorized proprietary assets or binaries included.
- [ ] No secrets, credentials, signing keys, or private data included.

### Build and validation
- [ ] Clean CI build completed successfully.
- [ ] APK artifact downloaded and install-tested.
- [ ] App identity and package information checked.
- [ ] Core navigation and container workflows checked.
- [ ] Known issues and tested configurations documented.
- [ ] No claim exceeds the tests actually performed.

### Release metadata
- [ ] Version and tag are correct.
- [ ] Changelog updated.
- [ ] Release notes reviewed.
- [ ] APK checksum recorded.
- [ ] Source snapshot corresponds to the release tag.

A successful CI build proves only that the configured build job completed. It does not prove runtime correctness or universal device compatibility.
