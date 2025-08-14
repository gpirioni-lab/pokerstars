package com.appsflyer.internal;

import android.app.Activity;
import android.net.Uri;
import android.os.Build;
import org.jetbrains.annotations.NotNull;

public final class AFf1sSDK implements AFf1rSDK {
    private String values;

    private static String AFInAppEventType(Activity activity) {
        Uri AFInAppEventType = AFb1pSDK.AFInAppEventType(activity != null ? activity.getIntent() : null);
        String obj = AFInAppEventType != null ? AFInAppEventType.toString() : null;
        if (obj == null) {
            obj = "";
        }
        if (AFInAppEventType(obj)) {
            return null;
        }
        return obj;
    }

    @NotNull
    public final String AFKeystoreWrapper(Activity activity) {
        Uri uri;
        String str = null;
        if (activity == null || activity.getIntent() == null) {
            uri = null;
        } else if (Build.VERSION.SDK_INT >= 22) {
            uri = activity.getReferrer();
        } else {
            uri = AFb1pSDK.AFInAppEventType(activity.getIntent());
        }
        if (uri != null) {
            str = uri.toString();
        }
        if (str == null) {
            return "";
        }
        return str;
    }

    public final String valueOf(Activity activity) {
        boolean z10;
        String str = this.values;
        this.values = null;
        if (str == null || str.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            return str;
        }
        return AFInAppEventType(activity);
    }

    public final void values(@NotNull Activity activity) {
        boolean z10;
        String str = this.values;
        if (str == null || str.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            this.values = AFInAppEventType(activity);
        }
    }

    private static boolean AFInAppEventType(String str) {
        return r.R(str, "android-app://", false, 2, (Object) null);
    }
}
