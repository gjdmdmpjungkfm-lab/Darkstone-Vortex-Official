# Public Repository Readiness Checklist

This checklist tracks remaining publication-quality, licensing, build, and release verification tasks. The repository has already been made public and the Vortex 1.0 release has been published; unchecked items remain open until evidence is recorded.

## Repository hygiene
- [ ] README accurately describes current implementation and status.
- [ ] No unfinished development notes or private planning details remain.
- [ ] No private repository URLs or internal-only references are exposed unintentionally.
- [ ] No credentials, tokens, signing keys, private logs, or personal data are present.
- [ ] Build outputs and local machine files are excluded.
- [ ] Issue and pull request templates are reviewed.
- [x] Public repository visibility is intentional and approved.

## Source and licensing
- [ ] Exact source commit and upstream revision are recorded.
- [ ] Upstream and submodule history/attribution is preserved as required.
- [ ] All dependency, asset, driver, font, and binary licenses are inventoried.
- [ ] Required license texts and notices are included.
- [ ] Source and binary redistribution obligations are satisfied.
- [ ] Every project-owned file has an identified copyright owner and license.
- [ ] Proprietary Vortex files are separated and identified; they are not accidentally covered by an incompatible root license.
- [ ] GitHub public repository/fork terms are considered for any source intended to remain proprietary.
- [ ] Contribution permissions are established before accepting contributions into proprietary modules.
- [ ] Brand/name/logo policy is reviewed and official contact details are established.
- [ ] Final licensing strategy and notices receive qualified legal review.
- [ ] Repository-level license is selected only after compatibility review.

## Build and testing
- [ ] Build instructions work from a clean checkout.
- [ ] CI builds the intended source revision.
- [ ] APK installs on documented Android test device(s).
- [ ] Core flows are tested.
- [ ] Compatibility claims match actual test evidence.
- [ ] Known issues and limitations are documented.

## Release
- [ ] Version and tag are correct.
- [ ] Changelog and release notes are complete.
- [ ] APK corresponds to the published source tag or a documented source snapshot.
- [ ] APK checksum is recorded.
- [ ] Release artifacts contain no signing secrets or private data.
- [ ] All bundled licenses and required source/offer materials are included.
- [ ] Final visibility and publication review is approved.

A repository is not ready for public release merely because its README and folders look complete.
