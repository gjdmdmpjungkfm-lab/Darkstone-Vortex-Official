# Darkstone Vortex Licensing Policy

**Policy status:** Project policy draft for repository planning. It is not legal advice and must be reviewed by a qualified lawyer before source or binary publication.

This file explains the intended component-based licensing model for Darkstone Vortex. No single license applies automatically to every file in the repository or to the application as a whole.

## 1. Project structure and intended model

Darkstone Vortex is a substantially customized derivative of **Winlator**, using Winlator v11.2.0 as its initial compatibility baseline. It retains and adapts the existing compatibility foundation while adding a redesigned Android application experience and original functionality developed by Darkstone Games.

The intended publication model is component-based:

- **Public Vortex application source:** selected application code and materials approved for publication, each under its applicable license.
- **Proprietary Vortex systems:** the implementation source for the six original Vortex systems is maintained separately and excluded from the planned public source snapshot.
- **Winlator-derived and third-party components:** governed by their own licenses, notices, and redistribution requirements.
- **Documentation and branding:** governed by their applicable notices and policies.

This is not a claim that every part of the product is open source, nor does it imply that third-party license obligations can be removed.

## 2. Six Vortex systems

The six Vortex-specific systems are:

1. Vortex Adaptive Engine — device- and game-aware optimization guidance.
2. Adaptive Frame Pacing — smoother frame delivery.
3. Automatic Game Profiles — individual settings for games.
4. Vortex Compatibility Intelligence (VCI) — compatibility assistance.
5. Vortex Graphics Optimization Engine (VGOE) — supported graphics optimization options.
6. Vortex RenderMind — per-game graphics component configuration assistance.

Public documentation intentionally limits itself to these names and brief purpose descriptions. Internal designs, implementation details, algorithms, and development instructions are not part of the public documentation.

Vortex RenderMind has been tested, but testing and validation are not complete across physical devices, games, and graphics configurations. It may work as expected, partially, incorrectly, or fail to work in some cases. The other five systems are planned. Statuses must be updated only when supported by implementation and verification evidence.

## 3. Proprietary implementation

Unless an individual file or component is accompanied by a license granting permission, Darkstone Games does not grant a license to copy, modify, redistribute, sublicense, publish, or incorporate project-owned proprietary implementation materials into another product.

This does not restrict:
- rights granted by applicable third-party licenses;
- statutory exceptions, limitations, or other non-waivable rights;
- independent implementation that does not copy protected expression;
- lawful use of publicly described ideas or functionality.

Copyright does not automatically protect abstract ideas, general functionality, methods, or system behavior. This policy must not be used to claim exclusive rights over those things.

## 4. Winlator and third-party compliance

The project uses Winlator v11.2.0 as its initial compatibility baseline. The upstream repository identifies LGPL-2.1; exact files, submodules, bundled dependencies, drivers, assets, binary redistribution conditions, and modifications must be audited before a release.

For any component with an existing license:
- preserve required copyright, license, and attribution notices;
- provide required source or corresponding materials;
- comply with modification, redistribution, relinking, and notice requirements;
- do not apply this proprietary policy in a way that conflicts with that license.

Third-party licenses may permit reuse or distribution of derivative projects. This policy cannot prohibit rights already granted by those licenses.

## 5. Public repository approach

The public repository is intended to contain the approved Vortex application source and documentation, excluding the private implementation source for the six proprietary Vortex systems.

Before publication, maintainers must map every included source file and asset to its applicable license and confirm that no proprietary implementation or unauthorized third-party material is included. A root-level license must not be added until the exact contents and license compatibility have been reviewed.

Public repository visibility and platform terms must be considered when choosing what to publish. Source that must remain private should not be placed in a public repository.

## 6. Branding and official releases

No source-code license automatically grants rights to use Darkstone Vortex or Darkstone Games names, logos, or branding to imply an official release or endorsement. See [BRANDING_POLICY.md](BRANDING_POLICY.md).

## 7. Ownership and contributions

Before accepting contributions into proprietary Vortex modules, maintainers must establish that contributors have the right to submit their work and define the project's permission to use, modify, distribute, and license those contributions. Contributions to proprietary modules should not be accepted until a suitable contribution process is adopted and reviewed.

## 8. Publication gate

Before any public repository, source archive, or APK release:

- [ ] identify the rights owner for every project-owned file;
- [ ] map each included file to its license and notices;
- [ ] audit the Winlator-derived foundation and all third-party components;
- [ ] confirm binary and source redistribution compliance;
- [ ] separate proprietary Vortex implementation from the public source snapshot;
- [ ] ensure GitHub visibility and platform terms match the intended publication strategy;
- [ ] prepare a contribution permission process;
- [ ] have final licensing and brand documents reviewed by a qualified lawyer.

Do not represent this checklist as completed until evidence is recorded.

## 9. Change control

Any change to the licensing model must be recorded in the changelog and reviewed before a release. Licenses already granted for a specific version generally cannot be silently withdrawn retroactively; the exact legal effect depends on the applicable license and facts.
