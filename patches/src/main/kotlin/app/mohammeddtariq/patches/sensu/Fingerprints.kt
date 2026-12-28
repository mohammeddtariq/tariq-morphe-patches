package app.mohammeddtariq.patches.sensu

import app.morphe.patcher.Fingerprint
import com.android.tools.smali.dexlib2.iface.ClassDef
import com.android.tools.smali.dexlib2.iface.Method
import com.android.tools.smali.dexlib2.iface.instruction.ReferenceInstruction
import com.android.tools.smali.dexlib2.iface.reference.MethodReference
import com.android.tools.smali.dexlib2.iface.reference.StringReference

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

/**
 * Applies the saved pie theme and look overrides to the live overlay.
 *
 * The method reads the theme from the "pie" preferences, checks the locked theme set,
 * and updates the overlay view. The locked theme check is neutralized by the patch.
 */
internal object OverlayThemeApplyFingerprint : Fingerprint(
    returnType = "V",
    parameters = listOf(),
    custom = { method, classDef ->
        classDef.hasPiePreferencesListener() &&
            method.hasInvokeMatching { reference ->
                reference.name == "contains" &&
                    reference.returnType == "Z" &&
                    reference.parameterTypes.size == 1 &&
                    reference.parameterTypes[0].toString() == "Ljava/lang/Object;"
            } &&
            method.hasInvokeMatching { reference ->
                reference.returnType == "V" &&
                    reference.parameterTypes.size == 2 &&
                    reference.parameterTypes[0].toString().startsWith("L") &&
                    reference.parameterTypes[1].toString().startsWith("L")
            }
    },
)

/**
 * Shows or hides the live overlay dialog when the pie expands or collapses.
 *
 * Refreshing the overlay here makes sure it picks up the saved theme every time
 * it opens, even if a preference change event was missed.
 */
internal object OverlayThemeShowFingerprint : Fingerprint(
    returnType = "V",
    parameters = listOf("Z"),
    custom = { method, classDef ->
        classDef.hasPiePreferencesListener() &&
            method.hasInvokeMatching { reference ->
                reference.definingClass == "Landroid/view/ViewTreeObserver;" &&
                    reference.name == "registerFrameCommitCallback"
            }
    },
)

private fun ClassDef.hasPiePreferencesListener(): Boolean =
    methods.any { method ->
        method.name == "onSharedPreferenceChanged" &&
            method.parameterTypes.map { it.toString() } ==
            listOf("Landroid/content/SharedPreferences;", "Ljava/lang/String;") &&
            method.implementation?.instructions?.any { instruction ->
                val reference = (instruction as? ReferenceInstruction)?.reference
                reference is StringReference && reference.string == "pie_theme"
            } == true
    }

private fun Method.hasInvokeMatching(predicate: (MethodReference) -> Boolean): Boolean =
    implementation?.instructions?.any { instruction ->
        val reference = (instruction as? ReferenceInstruction)?.reference as? MethodReference
        reference != null && predicate(reference)
    } == true
