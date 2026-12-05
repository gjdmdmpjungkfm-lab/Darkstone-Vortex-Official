# Darkstone Vortex UI architecture (stage 1)

Branch: `ui-redesign`.

## Principles
- `launcher/src/main/java/com/winlator/MainActivity.java` replaces the upstream `MainActivity` as a whole file. No text patching of the activity.
- Persistent left sidebar (landscape), immersive fullscreen, single host activity.
- `VortexUi` is the design system (colors, cards, buttons). All new screens use it.
- Public API of upstream `MainActivity` (constants, `preloaderDialog`, `showFragment`, `setOpenFileCallback`) is preserved.

## Sections
| Sidebar | Fragment | Status |
|---|---|---|
| Dashboard | `VortexDashboardFragment` | new, real data (ContainerManager, StatFs, versionName) |
| Containers | `VortexContainersFragment` | existing Vortex screen, to be redesigned (stage 2) |
| Game Library | `VortexLauncherFragment` | existing Vortex screen |
| Graphics & Drivers | `VortexHubFragment` | new hub linking to real screens |
| Input & Controls | upstream `InputControlsFragment` | legacy look, to be restyled |
| Settings | upstream `SettingsFragment` | legacy look, to be restyled |
| About | `VortexHubFragment` | new |

## Build workflow change required
The workflow step "Install Vortex launcher UI" must copy `launcher/src/main/java/com/winlator/*.java`, `launcher/src/main/res/drawable/*.xml` and `launcher/src/main/res/layout/*.xml` into the upstream app, and must NOT patch MainActivity (the three MainActivity text patches are removed).

## Not yet done
Container wizard (5 steps), restyling of legacy screens and dialogs, vector icons.
