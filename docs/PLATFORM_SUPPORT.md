# Platform and Hardware Support

This document defines the intended platform scope and hardware priorities of **Darkstone Vortex**. It distinguishes the project's declared direction, its primary development device, and compatibility that has actually been verified.

## 1. Platform scope

| Platform | Support status | Notes |
|---|---|---|
| Android | **Primary and only planned mobile platform** | Darkstone Vortex is designed as an Android application and Windows gaming environment. |
| iOS / iPadOS | **Not supported — no plans to support** | An iPhone or iPad version is outside the project's scope. |
| Windows, macOS, Linux desktop | **Not a target platform** | The project is intended to run on Android devices, not as a desktop application. |

The Android-only decision is intentional. Darkstone Vortex is not being planned as a cross-platform Android/iOS product. Requests to add an iOS or iPadOS edition do not reflect the project's roadmap.

## 2. Primary hardware target: Qualcomm Snapdragon

Darkstone Vortex is developed **primarily for Android devices powered by Qualcomm Snapdragon system-on-chips (SoCs)**.

The preferred device configuration is:

- A Qualcomm Snapdragon processor.
- A Qualcomm Adreno GPU.
- A 64-bit ARM Android environment.
- Android graphics-driver support suitable for the selected compatibility configuration.
- Sufficient memory, storage, and thermal capacity for the Windows software or games being run.

Snapdragon is the project's primary optimization and testing direction. This does not mean every Snapdragon device or every Windows game is automatically compatible. Results can differ by Snapdragon generation, Adreno GPU, Android version, graphics driver, memory, thermal limits, and the configuration selected by the user.

### Primary development device

The current primary development device is:

| Property | Device details |
|---|---|
| Model | **OPPO Reno12 F 4G** |
| Model number | **CPH2687** |
| SoC | **Qualcomm Snapdragon 685** |
| GPU | **Qualcomm Adreno 610** |
| Role | **Primary development and initial test device** |
| Compatibility status | **Physically tested — initial game testing completed** |

This phone is the project's primary development and physically tested device. Initial testing included launching a Windows game; performance reached approximately 11 FPS at most in that particular test. This is a result for one game and one device, not a general performance rating for Vortex or a prediction for other games. Demanding games may not reach 60 FPS on this hardware, while results for other games and configurations may differ.

The control experience observed during this initial test should not be treated as a limitation of the planned Vortex control system. Vortex is intended to receive a complete redesign of its controls and configuration experience, allowing users to customize controls and create separate layouts for individual games. This is a planned capability, not a claim that the redesigned system is already implemented.

Other Snapdragon + Adreno devices remain part of the target hardware family, but their behavior may vary and should not be described as physically tested unless they have actually been tested.

## 3. Other Android chipsets

Devices using non-Snapdragon platforms — for example MediaTek, Samsung Exynos, Google Tensor, or HiSilicon Kirin — are **not primary targets**.

Their compatibility is not guaranteed. They should be treated as unsupported or experimental unless a specific device and configuration are explicitly listed in a future tested compatibility table.

The project may evaluate other chipsets later, but this does not create a commitment to support them.

## 4. Android architecture and application requirements

The project is based on an Android version of the Winlator compatibility stack. Its intended environment is a 64-bit ARM Android device.

Important distinctions:

- Darkstone Vortex is an Android application; it is not a native Windows installation.
- Windows applications and games run through compatibility and translation components supplied by the underlying stack.
- Compatibility depends on the application or game as well as the Android device, graphics driver, and selected container configuration.
- A successful installation of the APK does not guarantee that every Windows program will launch or run correctly.

The exact minimum Android version, ABI requirements, and device-level compatibility list will be published only after they are confirmed against the release build.

## 5. Graphics and driver compatibility

Graphics compatibility is device- and driver-dependent. A supported Android device may still require a suitable graphics driver and container configuration for a particular game.

This document does not promise support for every Adreno generation, Vulkan feature level, OpenGL feature, or third-party driver package. Driver availability and compatibility must be verified for each release and device profile.

## 6. Verified device list

The process for submitting community test videos, reviewing evidence, and recording per-device/per-system results is defined in [Device Testing and Community Verification](DEVICE_TESTING.md). Community reports must remain distinct from devices physically tested by the project team.

**OPPO Reno12 F 4G (CPH2687) — physically tested (initial validation).** One Windows game has been tested; the observed result included performance of up to approximately 11 FPS. This confirms that the device was used for a real test, but it is not a certification of good performance, full compatibility, or successful operation across other games. Performance depends on the individual game, graphics configuration, and device limits; 60 FPS cannot be assumed for every game.

The control experience from this initial test is not recorded as a Vortex limitation. A fully redesigned, customizable control system with game-specific layouts is planned, so users will be able to configure controls for their preferences and for different games once that system is implemented.

A device may be listed as physically tested once a Vortex build has been installed and exercised on it. Broader compatibility claims require additional tests. Future entries should include, where available:

- Device model and Snapdragon SoC.
- Adreno GPU model.
- Android version.
- Darkstone Vortex version.
- Graphics driver and relevant container settings.
- Tested applications or games and the observed result.

The project does not need to physically own every Snapdragon model to target the broader Snapdragon + Adreno family. However, untested models must remain identified as target devices or unverified devices, rather than being presented as confirmed compatible.

## 7. Summary

- **Android:** the only planned mobile platform.
- **iOS / iPadOS:** explicitly out of scope; no plans for an edition.
- **Snapdragon + Adreno:** primary hardware target.
- **Primary physically tested device:** OPPO Reno12 F 4G (CPH2687), Snapdragon 685, Adreno 610; one initial game test recorded at up to approximately 11 FPS.
- **Game performance:** varies by game and configuration; not every game can reach 60 FPS on every device.
- **Controls:** a complete redesign with user-customizable, game-specific layouts is planned; the initial test's control experience is not a verdict on the future system.
- **Other Snapdragon devices:** part of the target hardware family, but not automatically verified.
- **Other chipsets:** not guaranteed; experimental only when specifically tested.
- **Compatibility:** assessed per device, driver, configuration, and Windows application.

This document describes project scope and the current development-device baseline. Additional game and configuration results will be added as testing is completed.
