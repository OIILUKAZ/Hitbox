package app.morphe.pairip.shared

import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility
import app.morphe.patcher.patch.FormFactor

/**
 * Compatibility declaration for the PairIP compatibility patch.
 *
 * PairIP is a third-party licensing/integrity library embedded in many different apps,
 * so this patch is intentionally universal: it applies to any app that embeds PairIP
 * classes. Declaring no [packageName] makes the patch compatible with any package
 * (see Morphe Patcher docs: "If `compatibleWith` is not used, the patch is treated
 * as compatible with any package").
 *
 * This patch deliberately does NOT modify, disable, or remove PairIP. Third-party
 * authentication, licensing and integrity mechanisms are preserved.
 */
object PairipConstants {
    val COMPATIBILITY_PAIRIP = Compatibility(
        name = "Apps protected by PairIP",
        // Universal: any app embedding PairIP classes.
        packageName = null,
        apkFileType = ApkFileType.APK,
        appIconColor = 0xFF6D4C41,
        formFactor = FormFactor.MOBILE,
        targets = listOf(
            // Experimental: any app version that embeds PairIP classes.
            AppTarget(
                version = null,
                isExperimental = true,
                description = "Any app version embedding PairIP classes.",
            ),
        ),
    )

    /** Fully-qualified internal names of the PairIP classes we detect (never modify). */
    const val PAIRIP_LICENSE_CLIENT = "Lcom/pairip/licensecheck/LicenseClient;"
    const val PAIRIP_APPLICATION = "Lcom/pairip/application/Application;"
}
