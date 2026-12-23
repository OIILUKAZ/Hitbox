package app.morphe.pairip.extension;

@SuppressWarnings("unused")
public class ExtensionPatch {

    /**
     * Returns whether the PairIP licensing/integrity classes are present in the patched app.
     *
     * Other Morphe patches can call this (via the merged extension DEX) to avoid conflicting
     * with PairIP. This extension is merged into the patched APK by the Morphe patches plugin
     * and does not modify, disable, or remove PairIP.
     */
    public static boolean isPairipPresent() {
        try {
            Class.forName("com.pairip.licensecheck.LicenseClient");
            return true;
        } catch (ClassNotFoundException ignored) {
            // fall through
        }
        try {
            Class.forName("com.pairip.application.Application");
            return true;
        } catch (ClassNotFoundException ignored) {
            return false;
        }
    }

    /**
     * Returns a human-readable compatibility notice about PairIP.
     */
    public static String pairipCompatibilityNotice() {
        return "PairIP licensing and integrity are preserved by the Morphe PairIP Compatibility patch.";
    }
}
