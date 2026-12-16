package app.mohammeddtariq.patches.sensu

import app.morphe.patcher.Fingerprint

/**
 * Checks whether the owned products include the Pro unlock.
 */
internal object IsProFingerprint : Fingerprint(
    isStatic = true,
    returnType = "Z",
    parameters = listOf("Ljava/util/Set;"),
    strings = listOf("pro_unlock", "pro_everything"),
)

/**
 * Checks whether a theme is available with the owned products.
 */
internal object HasAllThemesFingerprint : Fingerprint(
    isStatic = true,
    returnType = "Z",
    parameters = listOf("Ljava/util/Set;", "L"),
    strings = listOf("themes_all", "pro_everything"),
)
