

package com.google.androidbrowserhelper.locationdelegation;

import android.content.Context;
import android.location.Location;
import android.os.Bundle;
import android.util.Log;

import androidx.annotation.Nullable;
import androidx.browser.trusted.TrustedWebActivityCallbackRemote;

import com.google.android.gms.location.LocationServices;

/**
 * Abstract LocationProvider class for start and stop getting location updates.
 */
public abstract class LocationProvider {
    private static final String TAG = "TWA_LocationProvider";
    static final String EXTRA_NEW_LOCATION_AVAILABLE_CALLBACK = "onNewLocationAvailable";
    static final String EXTRA_NEW_ERROR_AVAILABLE_CALLBACK = "onNewErrorAvailable";

    protected TrustedWebActivityLocationCallback mCallback;

    static LocationProvider create(Context context) {
        if (LocationProviderGmsCore.isGooglePlayServicesAvailable(context)) {
            return new LocationProviderGmsCore(
                    context, LocationServices.getFusedLocationProviderClient(context));
        }
        return new LocationProviderAndroid(context);
    }

    /**
     * Start listening for location updates. Calling several times before stop() is interpreted as
     * restart.
     *
     * @param callback           Callback to provide location updates.
     * @param enableHighAccuracy Whether or not to enable high accuracy location.
     */
    abstract void start(TrustedWebActivityLocationCallback callback, boolean enableHighAccuracy);

    /**
     * Stop listening for location updates.
     */
    abstract void stop();

    /**
     * Returns true if we are currently listening for location updates, false if not.
     */
    abstract boolean isRunning();

    protected void onNewLocationAvailable(@Nullable Location location) {
        if (location == null) return;

        Bundle locationResult = new Bundle();
        locationResult.putDouble("latitude", location.getLatitude());
        locationResult.putDouble("longitude", location.getLongitude());
        locationResult.putLong("timeStamp", location.getTime());
        if (location.hasAltitude()) {
            locationResult.putDouble("altitude", location.getAltitude());
        }
        if (location.hasAccuracy()) {
            locationResult.putDouble("accuracy", location.getAccuracy());
        }
        if (location.hasBearing()) {
            locationResult.putDouble("bearing", location.getBearing());
        }
        if (location.hasSpeed()) {
            locationResult.putDouble("speed", location.getSpeed());
        }

        if (mCallback != null) {
            mCallback.run(EXTRA_NEW_LOCATION_AVAILABLE_CALLBACK, locationResult);
        }
    }

    protected void notifyLocationErrorWithMessage(String message) {
        Bundle locationResult = new Bundle();
        locationResult.putString("message", message);
        if (mCallback != null) {
            mCallback.run(EXTRA_NEW_ERROR_AVAILABLE_CALLBACK, locationResult);
        }
    }
}
