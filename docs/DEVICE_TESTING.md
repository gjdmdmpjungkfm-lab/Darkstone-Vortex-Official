# Device Testing and Community Verification

This document explains how Darkstone Games evaluates Darkstone Vortex on Android devices that the project team does not own. A community test is valuable evidence, but it is not an automatic guarantee that every Vortex feature or every Windows game works on that device.

## 1. Current testing baseline

At the time of this document's preparation, the project team's primary physical test device is:

- **OPPO Reno12 F 4G (CPH2687)**
- **Qualcomm Snapdragon 685**
- **Qualcomm Adreno 610**

This is the only device currently identified as physically tested by the project team. Testing on this phone does not establish compatibility with other phone models, even if they use a Snapdragon processor.

The project welcomes voluntary testing on other Android devices. Testers do not need to buy a device for the project; they test using a device they already own and choose whether to share the results.

## 2. What "verified" means

Compatibility is recorded per **exact device configuration** and, where possible, per **Vortex system and tested game**. A video showing that the app opens is not proof that all six Vortex systems work.

Use these statuses:

| Status | Meaning |
|---|---|
| **Not tested** | No usable test evidence has been received. |
| **Community report received** | A tester has submitted details or a video; maintainer review is pending. |
| **Community-tested** | The maintainer reviewed the evidence and confirmed that the stated test was performed on the reported device. This does not mean every feature works. |
| **Partially working** | The tested feature or game works with documented limitations or errors. |
| **Verified for listed tests** | The maintainer reviewed sufficient evidence for the specific Vortex version, device, feature, and game/configuration listed in the record. This is not a universal compatibility guarantee. |
| **Not working in listed test** | The reported test was reviewed and the feature or game did not work as expected. |

A device must not be described as fully compatible based only on one successful game launch or one successful Vortex system test. The public compatibility record must state exactly what was tested.

## 3. Required video evidence

To request a community-tested or verified-for-listed-tests entry, publish a test video on YouTube and include the hashtag:

**#DarkstoneVortex**

The video may be made in either of these ways:

- Record the phone externally using another camera or phone. This can make it easier to show that the test is being performed on a physical device.
- Use Android's built-in screen recording. The recording should show the relevant device information and the actual Vortex test. If one continuous recording is not practical, multiple short clips are acceptable.

The video and its YouTube description must identify the **exact hardware variant**, not just the marketing name. Different regional, 4G/5G, memory, or chipset variants can share very similar names while having different hardware.

Show or list the following information when available:

1. **Manufacturer and full marketed model name**, including the exact variant (for example, 4G or 5G).
2. **Exact model number / model code** from the phone's About phone screen. This is important for distinguishing variants with similar names.
3. **SoC / chipset name and exact model** (for example, Qualcomm Snapdragon 685).
4. **GPU name and model** (for example, Qualcomm Adreno 610), if reliably identifiable.
5. **Physical RAM capacity**. If the phone has RAM expansion / virtual RAM, list it separately; do not add it to physical RAM.
6. **Internal storage capacity / device memory variant**, when available.
7. **Android version** and, if practical, the Android build number.
8. **Vortex version or build identifier**.
9. **Graphics driver and container settings**, when relevant to the test.
10. The Vortex feature being tested, the game or application used, the steps performed, and the observed result.

At minimum, the YouTube description must include the manufacturer, full model name, exact model number, SoC, GPU (if known), physical RAM, Android version, and Vortex version. If a value cannot be confirmed, write **Unknown** instead of guessing. The video should show the device's About phone information where practical; performance-related hardware details may be shown using a reputable device-information screen. The maintainer may ask for clarification if the model variant or hardware cannot be identified reliably.

Do **not** show IMEI numbers, serial numbers, phone numbers, account details, passwords, notification contents, private files, or other personal information. Hide or crop these before publishing. Do not ask testers to publish unique device identifiers.

A video is evidence for the actions and results it actually shows. It does not prove tests that are not shown.

## 4. How to submit a test

After publishing the video:

1. Include **#DarkstoneVortex** in the YouTube video description or title.
2. Submit the YouTube link to the Darkstone Vortex repository through the available community support or issue-reporting channel.
3. Include the details below in the report.
4. Wait for the project maintainer to review the evidence. Do not assume that a device is verified immediately after uploading a video.

### Suggested YouTube description / test report template

Copy this template into the YouTube description and complete the fields that apply:

```text
Darkstone Vortex — Community Device Test

Manufacturer:
Full phone model / variant (including 4G or 5G):
Exact model number / model code:
SoC / chipset:
GPU:
Physical RAM:
Virtual RAM / RAM expansion (if enabled; list separately):
Internal storage variant:
Android version:
Android build number (optional):
Vortex version / build:
Graphics driver (if relevant):
Container settings (if relevant):

Game / Windows application tested:
Vortex system tested:
Test steps:
Observed result:
Errors or limitations:

#DarkstoneVortex
```

Do not guess unknown specifications. Write **Unknown** when a value cannot be confirmed. The exact model number and chipset are especially important because phones with similar or identical marketing names may use different hardware.

### Test report details

- Device manufacturer and full model / variant:
- Exact model number / model code:
- SoC / chipset:
- GPU:
- Physical RAM:
- Virtual RAM / RAM expansion (separate from physical RAM):
- Internal storage variant:
- Android version:
- Vortex version or build:
- Graphics driver and container settings, if relevant:
- Game or Windows application tested:
- Vortex system tested (name each one separately):
- Steps performed:
- Result for each test:
- Known errors or limitations:
- YouTube video link (with **#DarkstoneVortex**):
- Optional sanitized logs or screenshots:

If some hardware detail is unknown, say **Unknown** rather than guessing. Do not install questionable device-information apps just to fill in a field.

## 5. Testing the six Vortex systems

Each of the six original Vortex systems must have its own result. A tester should not mark all six as working after testing only one.

The report should identify the exact system tested and describe the observed behavior. If a system is not present in that Vortex build, mark it **Not available in this build**, not as failed or passed.

The maintainer may request separate videos or additional evidence for different systems. Tests should be performed one system at a time when practical, so that the cause of a problem can be identified.

## 6. How the maintainer records a device

The project maintainer reviews the video and report, checks that the device and Vortex build are identified, and decides which specific results can be added to the public compatibility record.

A public entry should contain:

- Exact device model and model number.
- SoC and GPU, when confirmed.
- Android version.
- Vortex version/build.
- The specific Vortex systems tested and each result.
- Games/applications and relevant graphics configuration.
- Evidence link, if the tester agrees to public linking.
- Date reviewed and any known limitations.

The maintainer may ask for clarification or mark a report as inconclusive. A report is not rejected merely because a feature failed: a clearly documented failure is useful compatibility information.

Do not publish a tester's name or other personal details without their permission. The maintainer should link only to videos and reports that are public or that the tester has explicitly agreed may be shared.

## 7. Important limitations

- A device tested by a community member is not the same as a device physically tested by the project team.
- A device can pass one Vortex system test and fail another.
- A feature can work in one Vortex version and behave differently in another.
- A game can work while another game fails on the same phone.
- Results can vary with Android updates, graphics drivers, container settings, thermal conditions, and game versions.
- A successful test does not promise a particular FPS or guarantee 60 FPS.
- Emulator and automated test results are useful, but they do not replace physical-device evidence for hardware compatibility.

The public device list must distinguish **project-team physical testing** from **community testing**, and must describe the exact tests that were reviewed. The goal is an honest, evidence-based compatibility record—not an unsupported claim that every Android or Snapdragon phone is fully supported.
