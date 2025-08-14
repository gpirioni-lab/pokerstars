package com.urbanairship.push.fcm;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.FirebaseApp;
import com.google.firebase.messaging.FirebaseMessaging;
import com.urbanairship.AirshipConfigOptions;
import com.urbanairship.AirshipVersionInfo;
import com.urbanairship.BuildConfig;
import com.urbanairship.UALog;
import com.urbanairship.UAirship;
import com.urbanairship.google.PlayServicesUtils;
import com.urbanairship.push.PushProvider;
import com.urbanairship.util.UAStringUtil;

public class FcmPushProvider implements PushProvider, AirshipVersionInfo {
    @NonNull
    private static FirebaseMessaging a() throws IllegalStateException {
        AirshipConfigOptions airshipConfigOptions = UAirship.shared().getAirshipConfigOptions();
        if (UAStringUtil.isEmpty(airshipConfigOptions.fcmFirebaseAppName)) {
            return FirebaseMessaging.getInstance();
        }
        return (FirebaseMessaging) FirebaseApp.getInstance(airshipConfigOptions.fcmFirebaseAppName).get(FirebaseMessaging.class);
    }

    @NonNull
    public String getAirshipVersion() {
        return "17.2.1";
    }

    @NonNull
    public String getDeliveryType() {
        return "fcm";
    }

    @NonNull
    public String getPackageVersion() {
        return BuildConfig.SDK_VERSION;
    }

    public int getPlatform() {
        return 2;
    }

    @Nullable
    public String getRegistrationToken(@NonNull Context context) throws PushProvider.RegistrationException {
        try {
            return (String) Tasks.await(a().getToken());
        } catch (Exception e10) {
            throw new PushProvider.RegistrationException("FCM error " + e10.getMessage(), true, e10);
        }
    }

    public boolean isAvailable(@NonNull Context context) {
        try {
            if (PlayServicesUtils.isGooglePlayServicesAvailable(context) == 0) {
                return true;
            }
            UALog.i("Google Play services is currently unavailable.", new Object[0]);
            return false;
        } catch (Exception e10) {
            UALog.e(e10, "Unable to register with FCM.", new Object[0]);
            return false;
        }
    }

    public boolean isSupported(@NonNull Context context) {
        return PlayServicesUtils.isGooglePlayStoreAvailable(context);
    }

    @NonNull
    public String toString() {
        return "FCM Push Provider " + getAirshipVersion();
    }
}
