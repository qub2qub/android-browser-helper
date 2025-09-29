

package com.google.androidbrowserhelper.playbilling.provider;

import android.os.Build;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.annotation.Config;
import org.robolectric.annotation.internal.DoNotInstrument;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

/**
 * Tests for {@link PaymentResult}.
 */
@RunWith(RobolectricTestRunner.class)
@DoNotInstrument
@Config(sdk = {Build.VERSION_CODES.O_MR1})
public class PaymentResultTest {
    @Test
    public void paymentSuccess_containsToken() {
        String json = PaymentResult.paymentSuccess("abc").getDetails();
        String expected = "'purchaseToken':'abc'".replace('\'', '\"');
        assertTrue(json.contains(expected));
    }

    @Test
    public void paymentSuccess_containsTokenLegacy() {
        String json = PaymentResult.paymentSuccess("abc").getDetails();
        String expected = "'token':'abc'".replace('\'', '\"');
        assertTrue(json.contains(expected));
    }

    @Test
    public void priceChangeSuccess() {
        String json = PaymentResult.priceChangeSuccess().getDetails();
        assertEquals("{}", json);
    }

    @Test
    public void failure_containsMessage() {
        String json = PaymentResult.failure("some error").getDetails();
        String expected = "'error':'some error'".replace('\'', '\"');
        assertTrue(json.contains(expected));
    }
}
