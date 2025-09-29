

package com.google.androidbrowserhelper.playbilling.provider;

import com.android.billingclient.api.BillingClient;

/**
 * A helper class for {@link MockBillingWrapper} that helps keep track of which methods were called
 * and the arguments they were called with. This class keeps track of two calls - one for the inapp
 * SkuType and one for the subs SkuType.
 */
class MultiSkuTypeInvocationTracker<Argument, Callback> {
    private final InvocationTracker<Argument, Callback> mInAppInvocation =
            new InvocationTracker<>();
    private final InvocationTracker<Argument, Callback> mSubsInvocation = new InvocationTracker<>();

    private InvocationTracker<Argument, Callback>
            getTracker(@BillingClient.SkuType String skuType) {
        return BillingClient.SkuType.INAPP.equals(skuType) ? mInAppInvocation : mSubsInvocation;
    }

    /** Pretend that the method was called with the given SKU type, argument and callback. */
    public void call(@BillingClient.SkuType String skuType, Argument arg, Callback callback) {
        getTracker(skuType).call(arg, callback);
    }

    /** Returns the argument that the method was previously called with, if any. */
    public Argument getArgument(@BillingClient.SkuType String skuType) {
        return getTracker(skuType).getArgument();
    }

    /** Returns the callback that the method was previously called with, if any. */
    public Callback getCallback(@BillingClient.SkuType String skuType) {
        return getTracker(skuType).getCallback();
    }

    /** Wait until the method was called, returns {@code false} if the wait timed out. */
    public boolean waitUntilCalled() throws InterruptedException {
        return mInAppInvocation.waitUntilCalled() && mSubsInvocation.waitUntilCalled();
    }
}
