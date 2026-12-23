package app.morphe.pairip.patch

import app.morphe.patcher.patch.classDefByOrNull
import app.morphe.patcher.patch.patch
import app.morphe.patcher.patch.PatchException
import app.morphe.pairip.shared.PairipConstants

private const val PAIRIP_LICENSE_CLIENT = PairipConstants.PAIRIP_LICENSE_CLIENT
private const val PAIRIP_APPLICATION = PairipConstants.PAIRIP_APPLICATION

/**
 * Throws a clear [PatchException] if PairIP is present in the target APK.
 *
 * Call this from other Morphe patches (from within their [execute] block) before performing
 * any modification that could conflict with PairIP licensing or integrity. This is how the
 * compatibility patch avoids conflicts with other patches: every patch that touches app
 * behaviour should call this first and abort if PairIP is present.
 *
 * This function only works while an APK is being patched (inside a patch `execute` block),
 * because [classDefByOrNull] operates on the APK being patched.
 */
fun requirePairipPreserved() {
    val pairipPresent =
        classDefByOrNull(PAIRIP_LICENSE_CLIENT) != null || classDefByOrNull(PAIRIP_APPLICATION) != null

    if (pairipPresent) {
        throw PatchException(
            "PairIP is present in the target APK. PairIP licensing and integrity are protected by " +
                "the PairIP Compatibility patch and must not be disabled, removed, or modified. " +
                "Aborting to avoid breaking third-party authentication/licensing."
        )
    }
}

/**
 * PairIP compatibility patch.
 *
 * Detects whether the target APK embeds PairIP licensing/integrity classes and preserves them.
 * This patch deliberately does NOT modify, disable, or remove PairIP: third-party
 * authentication, licensing and integrity mechanisms are preserved.
 *
 * Other patches should call [requirePairipPreserved] from their `execute` block to avoid
 * conflicting with PairIP.
 */
@Suppress("unused")
val pairipCompatibilityPatch = patch(
    name = "PairIP Compatibility",
    description = "Detects PairIP in the target app and preserves its licensing and integrity.",
    default = true,
) {
    compatibleWith(PairipConstants.COMPATIBILITY_PAIRIP)

    execute {
        val pairipPresent =
            classDefByOrNull(PAIRIP_LICENSE_CLIENT) != null ||
            classDefByOrNull(PAIRIP_APPLICATION) != null

        if (pairipPresent) {
            // PairIP is present: preserve it. This patch is a compatibility no-op with respect
            // to PairIP — it makes no modifications to PairIP classes or behaviour.
        } else {
            // No PairIP classes detected: nothing to do.
        }
    }
}
