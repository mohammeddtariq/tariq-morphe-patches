<div align="center">

[![Release](https://img.shields.io/github/v/release/mohammeddtariq/tariq-morphe-patches?include_prereleases&style=for-the-badge&label=release&color=00E5FF&labelColor=0D1117)](https://github.com/mohammeddtariq/tariq-morphe-patches/releases)
[![Morphe](https://img.shields.io/badge/framework-Morphe-7C3AED?style=for-the-badge&labelColor=0D1117)](https://morphe.software)
[![License](https://img.shields.io/badge/license-GPL--3.0-3FB950?style=for-the-badge&labelColor=0D1117)](LICENSE)
[![Apps](https://img.shields.io/badge/apps-3-FF7B72?style=for-the-badge&labelColor=0D1117)](#supported-apps)


</div>

## `01` // Overview

## `02` // Supported apps

<!-- PATCHES_START -->
> **[v1.0.0-dev.2](https://github.com/mohammeddtariq/tariq-morphe-patches/releases/tag/v1.0.0-dev.2)**&nbsp;&nbsp;&middot;&nbsp;&nbsp;`dev`&nbsp;&nbsp;&middot;&nbsp;&nbsp;**3 patches** across **3 apps**&nbsp;&nbsp;&middot;&nbsp;&nbsp;[Full details](PATCHES.md)

| # | App | Patches | Version | Package |
|---|---|---|---|---|
| 1 | [**MT Capsule**](PATCHES.md#mt-capsule-compryshedkomtisland) | 1 | `20.4`, `20.5` | [`com.pryshedko.mtisland`](https://play.google.com/store/apps/details?id=com.pryshedko.mtisland) |
| 2 | [**Pitwall**](PATCHES.md#pitwall-compitwallf1app) | 1 | `2.0.48` | [`com.pitwallf1.app`](https://play.google.com/store/apps/details?id=com.pitwallf1.app) |
| 3 | [**Sensu**](PATCHES.md#sensu-compiyushpie) | 1 | `0.1.3` | [`com.piyush.pie`](https://play.google.com/store/apps/details?id=com.piyush.pie) |
<!-- PATCHES_END -->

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


## `04` // Disclaimer

> - **Not affiliated with the Morphe project or any app developer.** References to Morphe are
>   descriptive compatibility references only. See [NOTICE](NOTICE).
> - **No modified APKs are distributed here.** You must obtain your own copy of each app and patch it yourself.
> - **Use at your own risk.** I am not responsible for account bans, data loss, device issues, or
>   any pre-patched / modified APKs that other people distribute.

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

## `07` // License & credits

- **Tariq's Morphe Patches** are licensed under the
  [GNU General Public License v3.0](LICENSE).
- **Morphe** is a separate open-source project; this repository is an independent patch
  collection built to work with it. See [NOTICE](NOTICE) for the project name rules.
