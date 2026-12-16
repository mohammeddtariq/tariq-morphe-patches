# Tariq's Morphe Patches

Custom patches for the [Morphe](https://morphe.software) patch framework.

## About

This repository contains a small set of patches that unlock the local Pro features of a few
apps. The patches are written against the exact app versions listed below, and they only change
code that runs on your own device.

### Disclaimer

- **Not affiliated with the Morphe project.** This is an independent, personal patch
  repository that is compatible with the Morphe patch framework. It is not authored,
  endorsed or supported by the Morphe project.
- **Educational purposes only.** These patches exist to learn how Android apps gate features and
  how bytecode patches work.
- **No modified APKs are distributed here.** This repository contains patch code only. There are
  no APK, XAPK or APKM files, and no patched builds of any app.
- **You need your own copy of each app.** Get the apps from the store or from a mirror, apply the
  patches locally with Morphe, and keep the result for your own use.
- **Only local features are unlocked.** Purchases, servers, accounts and any content that is
  checked remotely are not affected. Features that need a working server-side entitlement will
  keep failing even with the patch applied.
- **Support the developers.** If you use an app regularly, buy the Pro version. These patches are
  not a replacement for paying for software you rely on.

### How to use these patches

Click the button below, or manually add this repository URL to Morphe Manager:
`https://github.com/mohammeddtariq/tariq-morphe-patches`

<a href="https://morphe.software/add-source?github=mohammeddtariq/tariq-morphe-patches">
  <img src=".github/assets/add-to-morphe.svg" alt="Add to Morphe" height="48">
</a>

## Patches list

<!-- PATCHES_START -->
> **[v1.0.0-dev.2](https://github.com/mohammeddtariq/tariq-morphe-patches/releases/tag/v1.0.0-dev.2)**&nbsp;&nbsp;&middot;&nbsp;&nbsp;`dev`&nbsp;&nbsp;&middot;&nbsp;&nbsp;**3 patches** across **3 apps**&nbsp;&nbsp;&middot;&nbsp;&nbsp;[Full details](PATCHES.md)

| # | App | Patches | Version | Package |
|---|---|---|---|---|
| 1 | [**MT Capsule**](PATCHES.md#mt-capsule-compryshedkomtisland) | 1 | `20.4`, `20.5` | [`com.pryshedko.mtisland`](https://play.google.com/store/apps/details?id=com.pryshedko.mtisland) |
| 2 | [**Pitwall**](PATCHES.md#pitwall-compitwallf1app) | 1 | `2.0.48` | [`com.pitwallf1.app`](https://play.google.com/store/apps/details?id=com.pitwallf1.app) |
| 3 | [**Sensu**](PATCHES.md#sensu-compiyushpie) | 1 | `0.1.3` | [`com.piyush.pie`](https://play.google.com/store/apps/details?id=com.piyush.pie) |
<!-- PATCHES_END -->

## Building locally

Requirements:

- JDK 21 or newer
- Android SDK (the Gradle build downloads the required dependencies)

Build the patches file:

```bash
./gradlew buildAndroid
```

The built `.mpp` file is written to `patches/build/libs/patches-*.mpp`. Load it in
[Morphe Desktop](https://github.com/MorpheApp/morphe-desktop) like any other patch bundle and
apply it to your own copy of an app.

See the [Morphe patcher documentation](https://github.com/MorpheApp/morphe-patcher/blob/main/docs/1_patcher_intro.md)
for more information about how patches are written.

### Repository conventions

- All development happens on the `dev` branch. Merges to `main` are for stable releases.
- Commit messages follow the semantic style: `feat:`, `fix:` or `chore:`.
- Generated files (`PATCHES.md`, `CHANGELOG.md`, `patches-list.json`, ...) are created by the
  release workflow and must not be edited or committed by hand.

## License

Tariq's Morphe Patches are licensed under the [GNU General Public License v3.0](LICENSE).
