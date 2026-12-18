package app.mohammeddtariq.patches.mtcapsule

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.extensions.InstructionExtensions.getInstruction
import app.morphe.patcher.methodCall
import app.morphe.patcher.patch.patch
import app.morphe.patcher.util.findInstructionIndicesReversed
import app.morphe.patcher.util.proxy.mutableTypes.MutableMethod
import app.mohammeddtariq.patches.shared.Constants
import app.mohammeddtariq.patches.shared.LicenseCheckFingerprint
import app.morphe.patcher.util.returnBoxedBooleanEarly
import app.morphe.patcher.util.returnEarly
import com.android.tools.smali.dexlib2.Opcode
import com.android.tools.smali.dexlib2.iface.instruction.OneRegisterInstruction

/**
 * The comparison result is boxed before the rest of the app reads it.
 */
private val BOX_BOOLEAN_FILTER = methodCall(
    definingClass = "Ljava/lang/Boolean;",
    name = "valueOf",
    parameters = listOf("Z"),
    returnType = "Ljava/lang/Boolean;",
)

@Suppress("unused")
val unlockProPatch = patch(
    name = "Unlock Pro",
    description = "Unlocks the Pro features.",
    default = true,
) {
    compatibleWith(Constants.MT_CAPSULE)

    execute {
        // Skip the Play license check so the patched APK does not show the Play Store screen.
        LicenseCheckFingerprint.method.returnEarly()

        // Screens that read the stored marker once.
        ProStateCheckFingerprint.method.returnBoxedBooleanEarly(true)

        // Screens that observe the marker through a flow.
        ProStateFlowFingerprint.method.forceEmittedState(true)
    }
}

/**
 * Replaces the boxed result of every Pro marker comparison in this method with
 * [java.lang.Boolean.TRUE], so the flow emits an unlocked state.
 *
 * The method has one comparison per branch of its state machine and every branch
 * boxes the comparison result right before emitting it.
 */
private fun MutableMethod.forceEmittedState(value: Boolean) {
    // Inserting an instruction shifts every later index, so work backwards.
    findInstructionIndicesReversed(BOX_BOOLEAN_FILTER).forEach { index ->
        val resultIndex = index + 1
        check(getInstruction(resultIndex).opcode == Opcode.MOVE_RESULT_OBJECT) {
            "Expected a boxed Pro marker in $definingClass->$name."
        }

        val resultRegister = getInstruction<OneRegisterInstruction>(resultIndex).registerA
        addInstructions(
            resultIndex + 1,
            "sget-object v$resultRegister, Ljava/lang/Boolean;->${if (value) "TRUE" else "FALSE"}:Ljava/lang/Boolean;",
        )
    }
}
