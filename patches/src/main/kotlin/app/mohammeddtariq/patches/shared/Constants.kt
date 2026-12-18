package app.mohammeddtariq.patches.shared

import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility

object Constants {
    val MT_CAPSULE = Compatibility(
        name = "MT Capsule",
        packageName = "com.pryshedko.mtisland",
        // Published as an XAPK with split configuration APKs.
        apkFileType = ApkFileType.XAPK,
        appIconColor = 0x212121,
        targets = listOf(
            AppTarget(version = "20.4", minSdk = 32),
            AppTarget(version = "20.5", minSdk = 32),
        ),
    )

    val PITWALL = Compatibility(
        name = "Pitwall",
        packageName = "com.pitwallf1.app",
        // Published as an XAPK with split configuration APKs.
        apkFileType = ApkFileType.XAPK,
        appIconColor = 0xC8102E,
        targets = listOf(
            AppTarget(version = "2.0.48", minSdk = 32),
        ),
    )

    val SENSU = Compatibility(
        name = "Sensu",
        packageName = "com.piyush.pie",
        // Published as an XAPK with a split configuration APK.
        apkFileType = ApkFileType.XAPK,
        appIconColor = 0x6750A4,
        targets = listOf(
            AppTarget(version = "0.1.3", minSdk = 32),
        ),
    )

    val P1T = Compatibility(
        name = "P1T",
        packageName = "com.p1t.app",
        // Published as an XAPK with split configuration APKs.
        apkFileType = ApkFileType.XAPK,
        appIconColor = 0xE53935,
        targets = listOf(
            AppTarget(version = "2.0.7", minSdk = 24),
        ),
    )

    val VOLV = Compatibility(
        name = "Volv",
        packageName = "com.volvmedia.volvapp",
        // Published as an XAPK with split configuration APKs.
        apkFileType = ApkFileType.XAPK,
        appIconColor = 0x023248,
        targets = listOf(
            AppTarget(version = "3.9.32", minSdk = 24),
        ),
    )
}
