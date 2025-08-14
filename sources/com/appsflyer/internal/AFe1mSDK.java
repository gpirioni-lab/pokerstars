package com.appsflyer.internal;

import android.content.Context;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.appsflyer.AFLogger;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import org.json.JSONException;
import org.json.JSONObject;

public final class AFe1mSDK {
    @Nullable
    public final AFe1wSDK AFInAppEventParameterName;
    @NonNull
    public final String AFInAppEventType;
    @NonNull
    public final AFf1vSDK AFKeystoreWrapper;
    @NonNull
    public final String valueOf;
    private final boolean values;

    public AFe1mSDK() {
    }

    public AFe1mSDK(String str) throws JSONException {
        AFf1vSDK aFf1vSDK;
        if (str != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                String string = jSONObject.getString("ver");
                this.AFInAppEventType = string;
                this.values = jSONObject.optBoolean("test_mode");
                this.valueOf = str;
                if (string.startsWith(StyleConstants.SystemFontNames.DEFAULT)) {
                    aFf1vSDK = AFf1vSDK.DEFAULT;
                } else {
                    aFf1vSDK = AFf1vSDK.CUSTOM;
                }
                this.AFKeystoreWrapper = aFf1vSDK;
                AFe1wSDK aFe1wSDK = null;
                JSONObject optJSONObject = jSONObject.optJSONObject("features");
                this.AFInAppEventParameterName = optJSONObject != null ? new AFe1wSDK(optJSONObject) : aFe1wSDK;
            } catch (JSONException e10) {
                AFLogger.afErrorLogForExcManagerOnly("Error in RC config parsing", e10);
                throw new JSONException("Failed to parse remote configuration JSON");
            }
        } else {
            throw new JSONException("Failed to parse remote configuration JSON: originalJson is null");
        }
    }

    public static boolean AFKeystoreWrapper(Context context) {
        if (Build.VERSION.SDK_INT >= 26) {
            return context.getPackageManager().isInstantApp();
        }
        try {
            context.getClassLoader().loadClass("com.google.android.instantapps.supervisor.InstantAppsRuntime");
            return true;
        } catch (ClassNotFoundException e10) {
            AFLogger.afErrorLogForExcManagerOnly("InstantAppsRuntime not found", e10, true);
            return false;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || AFe1mSDK.class != obj.getClass()) {
            return false;
        }
        AFe1mSDK aFe1mSDK = (AFe1mSDK) obj;
        if (this.values == aFe1mSDK.values && this.AFInAppEventType.equals(aFe1mSDK.AFInAppEventType)) {
            return this.valueOf.equals(aFe1mSDK.valueOf);
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = ((((this.values ? 1 : 0) * true) + this.AFInAppEventType.hashCode()) * 31) + this.valueOf.hashCode();
        AFe1wSDK aFe1wSDK = this.AFInAppEventParameterName;
        if (aFe1wSDK != null) {
            return (hashCode * 31) + aFe1wSDK.hashCode();
        }
        return hashCode;
    }
}
