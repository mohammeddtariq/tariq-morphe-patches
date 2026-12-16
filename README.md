<div align="center">

<img src="https://capsule-render.vercel.app/api?type=waving&color=0:0d1117,55:161b22,100:00e5ff&height=190&section=header&text=Tariq%27s%20Morphe%20Patches&fontSize=44&fontColor=ffffff&fontAlignY=36&desc=Local%20Pro%20unlocks%20for%20apps%20I%20use&descSize=16&descAlignY=58" width="100%" alt="Tariq's Morphe Patches" />

[![Release](https://img.shields.io/github/v/release/mohammeddtariq/tariq-morphe-patches?include_prereleases&style=for-the-badge&label=release&color=00E5FF&labelColor=0D1117)](https://github.com/mohammeddtariq/tariq-morphe-patches/releases)
[![Morphe](https://img.shields.io/badge/framework-Morphe-7C3AED?style=for-the-badge&labelColor=0D1117)](https://morphe.software)
[![License](https://img.shields.io/badge/license-GPL--3.0-3FB950?style=for-the-badge&labelColor=0D1117)](LICENSE)
[![Apps](https://img.shields.io/badge/apps-4-FF7B72?style=for-the-badge&labelColor=0D1117)](#supported-apps)

```text
[ tariq@morphe ] $ ./patch --scope local --mode pro-unlock
[ tariq@morphe ] $ _
```

</div>

## `01` // Overview

A small, focused collection of custom bytecode patches for the [Morphe](https://morphe.software)
patch framework. Each patch unlocks the **local Pro features** of an app and bypasses the
Google Play license check (PairIP) so a re-signed build launches normally.

- Patch code only — no modified APKs are hosted or distributed here.
- Pinned to exact app versions; see the supported apps table below.
- Server-side features, accounts and remote entitlements are not touched.

## `02` // Supported apps

<!-- PATCHES_START -->
> **[v1.0.0-dev.3](https://github.com/mohammeddtariq/tariq-morphe-patches/releases/tag/v1.0.0-dev.3)**&nbsp;&nbsp;&middot;&nbsp;&nbsp;`dev`&nbsp;&nbsp;&middot;&nbsp;&nbsp;**4 patches** across **4 apps**&nbsp;&nbsp;&middot;&nbsp;&nbsp;[Full details](PATCHES.md)

| # | App | Patches | Version | Package |
|---|---|---|---|---|
| 1 | [**MT Capsule**](PATCHES.md#mt-capsule-compryshedkomtisland) | 1 | `20.4`, `20.5` | [`com.pryshedko.mtisland`](https://play.google.com/store/apps/details?id=com.pryshedko.mtisland) |
| 2 | [**P1T**](PATCHES.md#p1t-comp1tapp) | 1 | `2.0.7` | [`com.p1t.app`](https://play.google.com/store/apps/details?id=com.p1t.app) |
| 3 | [**Pitwall**](PATCHES.md#pitwall-compitwallf1app) | 1 | `2.0.48` | [`com.pitwallf1.app`](https://play.google.com/store/apps/details?id=com.pitwallf1.app) |
| 4 | [**Sensu**](PATCHES.md#sensu-compiyushpie) | 1 | `0.1.3` | [`com.piyush.pie`](https://play.google.com/store/apps/details?id=com.piyush.pie) |
<!-- PATCHES_END -->

> [!TIP]
> The apps above show up **automatically** in Morphe Manager, even if they are not installed on
> your device. Don't have the APK? Select the app, choose **Yes, help me find an APK**, and
> Morphe will point you to the exact required version (APKMirror / Uptodown).

## `03` // Install

1. Open Morphe Manager and add this repository as a patch source:

   ```text
   https://github.com/mohammeddtariq/tariq-morphe-patches
   ```

   Or tap the button below:

   <a href="https://morphe.software/add-source?github=mohammeddtariq/tariq-morphe-patches">
     <img src=".github/assets/add-to-morphe.svg" alt="Add to Morphe" height="44">
   </a>

2. Pick an app from the list and let Morphe download the required original APK — or supply your
   own unmodified copy of the supported version.
3. Apply the **Unlock Pro** patch, let Morphe build the patched APK locally, and install it.
4. If you want development builds, enable **pre-releases** for this source in Morphe Manager.
   Stable releases are published from `main`.

> [!NOTE]
> Patching re-signs the APK with a different certificate. If the patched app keeps the original
> package name, Android may ask you to uninstall the stock app first (which erases its data).

## `04` // What gets patched

| Layer | What the patch does |
|---|---|
| **PairIP license check** | Makes `LicenseClient.checkLicense` return immediately so the re-signed build does not show the "Get this app from Play" screen. |
| **Pro / Pass state** | Forces the local subscription / Pro state checks to report active, unlocking the in-app Pro features and themes. |
| **What is NOT touched** | No network traffic, accounts, servers or remote feature flags are modified. Anything verified server-side still needs a real entitlement. |

## `05` // Disclaimer

> [!WARNING]
> **Educational purposes only.** This project exists to learn how Android apps gate features and
> how bytecode patches work with Morphe.
>
> - **Not affiliated with the Morphe project or any app developer.** References to Morphe are
>   descriptive compatibility references only. See [NOTICE](NOTICE).
> - **No modified APKs are distributed here.** This repository contains patch code only. You
>   must obtain your own copy of each app and patch it yourself.
> - **Use at your own risk.** I am not responsible for account bans, data loss, device issues, or
>   any pre-patched / modified APKs that other people distribute.
> - **Support the developers.** Only local features are unlocked; remote services may still
>   require a real subscription. If you rely on an app, buy the Pro version.

## `06` // Build from source

**Requirements:** JDK 21+ and the Android SDK.

```bash
./gradlew buildAndroid
```

The patch bundle is written to `patches/build/libs/patches-*.mpp`. Load it in
[Morphe Desktop](https://github.com/MorpheApp/morphe-desktop) or Morphe Manager like any other
patch bundle and apply it to your own copy of an app.

Useful commands:

```bash
./gradlew generatePatchesList   # regenerate patches-list.json + PATCHES.md
./gradlew check                 # API compatibility checks
```

See the [Morphe patcher documentation](https://github.com/MorpheApp/morphe-patcher/blob/main/docs/1_patcher_intro.md)
for patch development details.

### Workflow

- All development happens on `dev`; stable releases come from `main`.
- Commits follow semantic style (`feat:`, `fix:`, `chore:`).
- Generated release files (`PATCHES.md`, `CHANGELOG.md`, `patches-list.json`,
  `patches-bundle.json`) are maintained by the release workflow — don't edit them by hand.

## `07` // License & credits

- **Tariq's Morphe Patches** are licensed under the
  [GNU General Public License v3.0](LICENSE).
- **Morphe** is a separate open-source project; this repository is an independent patch
  collection built to work with it. See [NOTICE](NOTICE) for the project name rules.
