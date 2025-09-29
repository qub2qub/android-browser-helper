

package com.google.androidbrowserhelper.playbilling.provider;

import android.util.Log;

import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.Purchase;

import java.util.List;

import androidx.annotation.Nullable;

/**
 * Consolidates all the logging for this package in one place.
 */
public class Logging {
    private static final String TAG = "TwaBilling.P";

    static void logLaunchPaymentFlow(BillingResult result) {
        logResult(result, "Payment flow launch:");
    }

    static void logPurchasesUpdate(BillingResult result, @Nullable List<Purchase> list) {
        logResult(result, "Purchases updated:");

        if (list == null) {
            Log.d(TAG, "No items updated.");
        } else {
            Log.d(TAG, list.size() + " item(s) updated.");
        }
    }

    private static void logResult(BillingResult result, String message) {
        int responseCode = result.getResponseCode();

        Log.d(TAG, message + " " + responseCode);
        String debugMessage = result.getDebugMessage();
        if (debugMessage != null && !debugMessage.isEmpty()) {
            Log.d(TAG, debugMessage);
        }
    }
}
