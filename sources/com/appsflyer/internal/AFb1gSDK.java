package com.appsflyer.internal;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerProperties;

public final class AFb1gSDK {
    private static String AFKeystoreWrapper = "265";
    private Bundle AFInAppEventType = null;
    public final AFb1fSDK valueOf;
    public final AFc1zSDK values;

    public AFb1gSDK(AFc1zSDK aFc1zSDK, AFb1fSDK aFb1fSDK) {
        this.values = aFc1zSDK;
        this.valueOf = aFb1fSDK;
    }

    @Nullable
    public static String valueOf() {
        StringBuilder sb2 = new StringBuilder("version: 6.12.3 (build ");
        sb2.append(AFKeystoreWrapper);
        sb2.append(")");
        return sb2.toString();
    }

    public static String values() {
        return AppsFlyerProperties.getInstance().getString(AppsFlyerProperties.APP_USER_ID);
    }

    @Nullable
    public final String AFInAppEventParameterName(String str) {
        Object obj;
        try {
            if (this.AFInAppEventType == null) {
                this.AFInAppEventType = this.values.values.getPackageManager().getApplicationInfo(this.values.values.getPackageName(), 128).metaData;
            }
            Bundle bundle = this.AFInAppEventType;
            if (bundle == null || (obj = bundle.get(str)) == null) {
                return null;
            }
            return obj.toString();
        } catch (Throwable th2) {
            StringBuilder sb2 = new StringBuilder("Could not load manifest metadata!");
            sb2.append(th2.getMessage());
            AFLogger.afErrorLog(sb2.toString(), th2);
            return null;
        }
    }

    public final boolean AFInAppEventType(String str) {
        String AFInAppEventParameterName = AFInAppEventParameterName(str);
        if (AFInAppEventParameterName != null) {
            return Boolean.parseBoolean(AFInAppEventParameterName);
        }
        return false;
    }

    @Nullable
    public final String AFKeystoreWrapper() {
        String string = AppsFlyerProperties.getInstance().getString(AppsFlyerProperties.CHANNEL);
        if (string == null) {
            string = AFInAppEventParameterName("CHANNEL");
        }
        if (string == null || !string.equals("")) {
            return string;
        }
        return null;
    }
}
