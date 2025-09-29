

package com.google.androidbrowserhelper.trusted;

import android.content.pm.PackageManager;

public class ChromeOsSupport {
    /** Feature name for ARC++ (App Runtime for Chrome running on Chrome OS). */
    public static final String ARC_FEATURE = "org.chromium.arc";

    /** The ARC++ package that quries for payments on behalf of TWAs on Chrome OS */
    public static final String ARC_PAYMENT_APP = "org.chromium.arc.payment_app";

    /**
     * Checks if the application is running on ARC++.
     *
     * @param pm A {@link PackageManager}.
     * @return True if running on ARC++.
     */
    public static boolean isRunningOnArc(PackageManager pm) {
        return pm.hasSystemFeature(ARC_FEATURE);
    }
}
