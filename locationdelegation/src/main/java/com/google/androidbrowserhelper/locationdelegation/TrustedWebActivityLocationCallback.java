
package com.google.androidbrowserhelper.locationdelegation;

import android.os.Bundle;

/**
 * A wrapper for {@link androidx.browser.trusted.TrustedWebActivityCallbackRemote} that we can
 * construct and use for testing.
 */
public interface TrustedWebActivityLocationCallback {
    /** Runs the callback with the given name and args. **/
    void run(String callbackName, Bundle args);
}
