package com.urbanairship.util;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.annotation.NonNull;
import com.urbanairship.AirshipConfigOptions;
import com.urbanairship.google.PlayServicesUtils;

public final class AppStoreUtils {
    private AppStoreUtils() {
    }

    private static boolean a(@NonNull Context context) {
        return PlayServicesUtils.isGooglePlayStoreAvailable(context.getApplicationContext());
    }

    @NonNull
    public static Intent getAppStoreIntent(@NonNull Context context, int i10, @NonNull AirshipConfigOptions airshipConfigOptions) {
        if (airshipConfigOptions.appStoreUri != null) {
            Intent intent = new Intent("android.intent.action.VIEW", airshipConfigOptions.appStoreUri);
            if (airshipConfigOptions.appStoreUri.toString().startsWith("https://play.google.com/store") && a(context)) {
                intent.setPackage("com.android.vending");
            }
            return intent;
        }
        String packageName = context.getPackageName();
        if (i10 == 1) {
            return new Intent("android.intent.action.VIEW", Uri.parse("amzn://apps/android?p=" + packageName));
        }
        Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/apps/details?id=" + packageName));
        if (a(context)) {
            intent2.setPackage("com.android.vending");
        }
        return intent2;
    }
}
