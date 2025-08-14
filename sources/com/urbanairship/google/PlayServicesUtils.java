package com.urbanairship.google;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import androidx.annotation.NonNull;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.urbanairship.UALog;

public class PlayServicesUtils {
    public static final int MISSING_PLAY_SERVICE_DEPENDENCY = -1;

    /* renamed from: a  reason: collision with root package name */
    private static Boolean f37293a;

    /* renamed from: b  reason: collision with root package name */
    private static Boolean f37294b;

    /* renamed from: c  reason: collision with root package name */
    private static Boolean f37295c;

    /* renamed from: d  reason: collision with root package name */
    private static Boolean f37296d;

    private static boolean a(Context context, String str) {
        try {
            context.getPackageManager().getPackageInfo(str, 0);
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    public static void handleAnyPlayServicesError(@NonNull Context context) {
        if (isGooglePlayServicesDependencyAvailable()) {
            try {
                int isGooglePlayServicesAvailable = GooglePlayServicesUtilWrapper.isGooglePlayServicesAvailable(context);
                if (isGooglePlayServicesAvailable != 0) {
                    if (GooglePlayServicesUtilWrapper.isUserRecoverableError(isGooglePlayServicesAvailable)) {
                        UALog.d("Launching Play Services Activity to resolve error.", new Object[0]);
                        try {
                            context.startActivity(new Intent(context, PlayServicesErrorActivity.class));
                        } catch (ActivityNotFoundException e10) {
                            UALog.e(e10);
                        }
                    } else {
                        UALog.i("Error %s is not user recoverable.", Integer.valueOf(isGooglePlayServicesAvailable));
                    }
                }
            } catch (IllegalStateException e11) {
                UALog.e(e11, "Google Play services developer error.", new Object[0]);
            }
        }
    }

    public static boolean isFusedLocationDependencyAvailable() {
        if (f37294b == null) {
            if (!isGooglePlayServicesDependencyAvailable()) {
                f37294b = Boolean.FALSE;
            } else {
                try {
                    f37294b = Boolean.TRUE;
                } catch (ClassNotFoundException unused) {
                    f37294b = Boolean.FALSE;
                }
            }
        }
        return f37294b.booleanValue();
    }

    public static boolean isGoogleAdsDependencyAvailable() {
        if (f37296d == null) {
            if (!isGooglePlayServicesDependencyAvailable()) {
                f37296d = Boolean.FALSE;
            } else {
                try {
                    f37296d = Boolean.TRUE;
                } catch (ClassNotFoundException unused) {
                    f37296d = Boolean.FALSE;
                }
            }
        }
        return f37296d.booleanValue();
    }

    public static int isGooglePlayServicesAvailable(@NonNull Context context) {
        if (isGooglePlayServicesDependencyAvailable()) {
            return GooglePlayServicesUtilWrapper.isGooglePlayServicesAvailable(context);
        }
        return -1;
    }

    public static boolean isGooglePlayServicesDependencyAvailable() {
        if (f37293a == null) {
            try {
                String str = GooglePlayServicesUtil.GMS_ERROR_DIALOG;
                f37293a = Boolean.TRUE;
            } catch (ClassNotFoundException unused) {
                f37293a = Boolean.FALSE;
            }
        }
        return f37293a.booleanValue();
    }

    public static boolean isGooglePlayStoreAvailable(@NonNull Context context) {
        boolean z10;
        if (f37295c == null) {
            if (a(context, "com.android.vending") || a(context, "com.google.market")) {
                z10 = true;
            } else {
                z10 = false;
            }
            f37295c = Boolean.valueOf(z10);
        }
        return f37295c.booleanValue();
    }
}
