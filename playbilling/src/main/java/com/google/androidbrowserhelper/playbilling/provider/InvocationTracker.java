

package com.google.androidbrowserhelper.playbilling.provider;

import androidx.annotation.Nullable;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/**
 * A helper class for {@link MockBillingWrapper} that helps keep track of which methods were called
 * and the arguments they were called with.
 */
class InvocationTracker<Argument, Callback> {
    private final CountDownLatch mCalledLatch = new CountDownLatch(1);

    @Nullable private Callback mCallback;
    @Nullable private Argument mArgument;

    /** Pretend that the method was called with the given argument and callback. */
    public void call(Argument argument, Callback callback) {
        mCallback = callback;
        mArgument = argument;
        mCalledLatch.countDown();
    }

    /** Returns the argument that the method was previously called with, if any. */
    public @Nullable Argument getArgument() {
        return mArgument;
    }

    /** Returns the callback that the method was previously called with, if any. */
    public @Nullable Callback getCallback() {
        return mCallback;
    }

    /** Wait until the method was called, returns {@code false} if the wait timed out. */
    public boolean waitUntilCalled() throws InterruptedException {
        return mCalledLatch.await(5, TimeUnit.SECONDS);
    }
}
