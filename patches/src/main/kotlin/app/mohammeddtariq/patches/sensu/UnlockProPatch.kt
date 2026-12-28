package app.mohammeddtariq.patches.sensu

import app.mohammeddtariq.patches.shared.Constants
import app.mohammeddtariq.patches.shared.LicenseCheckFingerprint
import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.extensions.InstructionExtensions.replaceInstruction
import app.morphe.patcher.patch.patch
import app.morphe.patcher.util.proxy.mutableTypes.MutableMethod
import app.morphe.patcher.util.returnEarly
import com.android.tools.smali.dexlib2.Opcode
import com.android.tools.smali.dexlib2.iface.instruction.OneRegisterInstruction
import com.android.tools.smali.dexlib2.iface.instruction.ReferenceInstruction
import com.android.tools.smali.dexlib2.iface.reference.MethodReference

@Suppress("unused")
val unlockProPatch = patch(
    name = "Unlock Pro",
    description = "Unlocks the Pro features and all themes.",
    default = true,
) {
    compatibleWith(Constants.SENSU)

    execute {
        // Skip the Play license check so the patched APK does not show the Play Store screen.
        LicenseCheckFingerprint.method.returnEarly()

        // The owned products always include the Pro unlock.
        IsProFingerprint.method.returnEarly(true)

        // Every theme is reported as available.
        HasAllThemesFingerprint.method.returnEarly(true)

        // Always apply the saved pie theme to the live overlay, even if the locked theme
        // set still contains it.
        val applyThemeMethod = OverlayThemeApplyFingerprint.method
        applyThemeMethod.ignoreContainsResult()

        // Reload the saved theme and look overrides whenever the overlay opens.
        val showOverlayMethod = OverlayThemeShowFingerprint.method
        showOverlayMethod.addInstructions(
            0,
            "invoke-virtual {v${showOverlayMethod.thisRegister()}}, " +
                "${applyThemeMethod.definingClass}->${applyThemeMethod.name}()V",
        )
    }
}

/**
 * Replaces the result of `Set.contains` with `false` so a saved theme is never discarded
 * just because the locked theme set reports it as locked.
 */
private fun MutableMethod.ignoreContainsResult() {
    val instructions = implementation!!.instructions.toList()
    val callIndex = instructions.indexOfFirst { instruction ->
        val reference = (instruction as? ReferenceInstruction)?.reference as? MethodReference
        reference != null &&
            reference.name == "contains" &&
            reference.returnType == "Z" &&
            reference.parameterTypes.size == 1 &&
            reference.parameterTypes[0].toString() == "Ljava/lang/Object;"
    }
    check(callIndex >= 0) {
        "No locked theme check found in $definingClass->$name."
    }

    val resultIndex = callIndex + 1
    val resultInstruction = instructions[resultIndex]
    check(resultInstruction.opcode == Opcode.MOVE_RESULT) {
        "Expected the locked theme check result in $definingClass->$name."
    }

    val resultRegister = (resultInstruction as OneRegisterInstruction).registerA
    replaceInstruction(resultIndex, "const/4 v$resultRegister, 0")
}

/**
 * Returns the register that holds `this` in a non-static method.
 */
private fun MutableMethod.thisRegister(): Int {
    val parameterRegisterCount = parameterTypes.sumOf { type ->
        if (type == "J" || type == "D") 2 else 1
    }
    return implementation!!.registerCount - parameterRegisterCount - 1
}
