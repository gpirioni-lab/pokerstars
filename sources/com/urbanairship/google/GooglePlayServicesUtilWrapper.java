package com.urbanairship.google;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.gms.common.GoogleApiAvailability;

public class GooglePlayServicesUtilWrapper {
    public static int isGooglePlayServicesAvailable(@NonNull Context context) {
        return GoogleApiAvailability.getInstance().isGooglePlayServicesAvailable(context);
    }

    public static boolean isUserRecoverableError(int i10) {
        return GoogleApiAvailability.getInstance().isUserResolvableError(i10);
    }
}
