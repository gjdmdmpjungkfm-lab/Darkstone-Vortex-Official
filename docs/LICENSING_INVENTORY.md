# Licensing Inventory

This file is the source-of-truth checklist for assigning licenses to files and components before publication. Entries must be completed with real paths and evidence; do not guess licenses or mark items cleared without review.

## Status definitions

- **Not inventoried:** source, ownership, or license has not been identified.
- **Review pending:** candidate license and source are known; obligations have not been fully checked.
- **Reviewed:** review evidence and notices are recorded.
- **Cleared for release:** exact files and release artifact have been checked for the intended distribution.

## Vortex-owned materials

| Component / system | Exact paths / files | Authors / rights owner verified | License assigned | Review evidence | Status |
|---|---|---|---|---|---|
| Vortex Adaptive Engine | Private implementation; exact paths not recorded here | Pending | Proprietary policy planned; final component notice pending | None | Not inventoried |
| Adaptive Frame Pacing | Private implementation; exact paths not recorded here | Pending | Proprietary policy planned; final component notice pending | None | Not inventoried |
| Automatic Game Profiles | Private implementation; exact paths not recorded here | Pending | Proprietary policy planned; final component notice pending | None | Not inventoried |
| Vortex Compatibility Intelligence (VCI) | Private implementation; exact paths not recorded here | Pending | Proprietary policy planned; final component notice pending | None | Not inventoried |
| Vortex Graphics Optimization Engine (VGOE) | Private implementation; exact paths not recorded here | Pending | Proprietary policy planned; final component notice pending | None | Not inventoried |
| Vortex RenderMind | Private implementation; exact paths not recorded here | Pending | Proprietary policy planned; final component notice pending | Tested, but validation incomplete; may work partially, incorrectly, or fail in some cases | Not inventoried |
| Public Vortex UI / app shell | Not yet published | Pending | To be decided per exact files | None | Not inventoried |
| Vortex documentation | Repository docs | Ownership and sources to verify | No blanket documentation license currently declared | None | Review pending |
| Vortex logo / artwork / fonts | Not fully inventoried | Pending | Per asset; third-party items may require separate terms | None | Not inventoried |

## Upstream and third-party materials

| Component | Version / commit | License | Notice/source location | Changes | Distribution review |
|---|---|---|---|---|---|
| Winlator | v11.2.0 baseline | Upstream root identifies LGPL-2.1 | To be recorded per release | Patches to inventory | Pending |
| Submodules | Unknown | Unknown | Pending | Unknown | Not inventoried |
| Libraries and native runtimes | Unknown | Unknown | Pending | Unknown | Not inventoried |
| Graphics drivers / components | Unknown | Unknown | Pending | Unknown | Not inventoried |
| Fonts, icons, images, UI assets | Unknown | Unknown | Pending | Unknown | Not inventoried |
| Build tools and scripts | Unknown | Unknown | Pending | Pending | Not inventoried |

## Required evidence per entry

For each file/component, add:
- Exact path(s), package, or binary identifier.
- Origin URL and pinned version/commit.
- License identifier and full text or link.
- Copyright / attribution notices.
- Modification details and date.
- Source or corresponding-source requirements.
- Binary redistribution requirements.
- Any special permissions or restrictions.
- Reviewer and date.
- Release artifact(s) in which it appears.

## Release rule

Nothing may be marked **Cleared for release** until the exact release candidate is checked and the required notices, source, and permissions are included. This inventory is currently incomplete and must not be presented as a completed legal audit.
