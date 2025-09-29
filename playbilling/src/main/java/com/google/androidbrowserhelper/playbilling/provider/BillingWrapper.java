

package com.google.androidbrowserhelper.playbilling.provider;

import android.app.Activity;

import com.android.billingclient.api.AcknowledgePurchaseResponseListener;
import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingClientStateListener;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.ConsumeResponseListener;
import com.android.billingclient.api.PurchaseHistoryResponseListener;
import com.android.billingclient.api.PurchasesResponseListener;
import com.android.billingclient.api.SkuDetails;
import com.android.billingclient.api.SkuDetailsResponseListener;
import com.google.androidbrowserhelper.playbilling.digitalgoods.ConnectedBillingWrapper;

import java.util.List;

/**
 * Wraps communication with Play Billing to provide a simpler interface and allowing mocking in
 * tests.
 */
public interface BillingWrapper {
    /**
     * Callbacks for connection state and for purchase flow completion.
     */
    interface Listener {
        /** Will be called after a call to {@link #launchPaymentFlow} that returns {@code true}. */
        void onPurchaseFlowComplete(BillingResult result, String purchaseToken);
    }

    /** Connect to the Play Billing client. */
    void connect(BillingClientStateListener callback);

    /**
     * Get {@link SkuDetails} objects for the provided SKUs.
     */
    void querySkuDetails(@BillingClient.SkuType String skuType, List<String> skus,
            SkuDetailsResponseListener callback);

    /**
     * Returns details for currently owned items.
     */
    void queryPurchases(@BillingClient.SkuType String skuType, PurchasesResponseListener callback);

    /**
     * Returns details for all previously purchased items.
     */
    void queryPurchaseHistory(@BillingClient.SkuType String skuType,
                              PurchaseHistoryResponseListener callback);

    /**
     * Acknowledges that a purchase has occured.
     */
    void acknowledge(String token, AcknowledgePurchaseResponseListener callback);

    /**
     * Consumes a repeatable purchase.
     */
    void consume(String token, ConsumeResponseListener callback);

    /**
     * Launches the Payment Flow. If it returns {@code true},
     * {@link Listener#onPurchaseFlowComplete} should be called.
     */
    boolean launchPaymentFlow(Activity activity, SkuDetails sku, MethodData methodData);

}
