package app.mohammeddtariq.patches.mtcapsule

import app.morphe.patcher.Fingerprint

/**
 * Reads the encrypted Pro marker from the secure preferences and returns the result
 * of comparing it with `"yes"`.
 *
 * This is the direct check that screens and services call while the app starts.
 */
internal object ProStateCheckFingerprint : Fingerprint(
    returnType = "Ljava/lang/Object;",
    parameters = listOf("L"),
    strings = listOf("yes"),
)

/**
 * The flow that watches the secure preferences and emits the Pro marker every time
 * the stored value changes.
 *
 * The generator emits the value for each branch of its state machine, so the patch
 * has to replace every boxed boolean inside of it.
 */
internal object ProStateFlowFingerprint : Fingerprint(
    returnType = "Ljava/lang/Object;",
    parameters = listOf("Ljava/lang/Object;", "L"),
    strings = listOf("yes"),
)
