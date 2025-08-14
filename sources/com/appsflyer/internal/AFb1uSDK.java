package com.appsflyer.internal;

import android.util.Base64;
import androidx.annotation.Nullable;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerProperties;
import java.nio.charset.Charset;
import org.json.JSONObject;

public final class AFb1uSDK {
    public final AFb1fSDK AFInAppEventParameterName;
    public long AFInAppEventType;
    public long valueOf;
    public AFe1mSDK values;

    public AFb1uSDK() {
    }

    public AFb1uSDK(AFb1fSDK aFb1fSDK) {
        this.AFInAppEventParameterName = aFb1fSDK;
        this.values = AFKeystoreWrapper();
        this.AFInAppEventType = aFb1fSDK.AFInAppEventParameterName("af_rc_timestamp", 0);
        this.valueOf = aFb1fSDK.AFInAppEventParameterName("af_rc_max_age", 0);
    }

    @Nullable
    static JSONObject AFKeystoreWrapper(String str) {
        JSONObject valueOf2 = AFa1uSDK.valueOf(str);
        if (valueOf2 != null) {
            try {
                boolean z10 = AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.DPM, false);
                boolean optBoolean = valueOf2.optBoolean("monitor", false);
                AFb1ySDK afErrorLogForExcManagerOnly = AFa1bSDK.values().valueOf().afErrorLogForExcManagerOnly();
                if (!optBoolean || z10) {
                    afErrorLogForExcManagerOnly.AFInAppEventType();
                    afErrorLogForExcManagerOnly.values();
                } else {
                    afErrorLogForExcManagerOnly.AFInAppEventParameterName();
                }
                if (valueOf2.has("ol_id")) {
                    String optString = valueOf2.optString("ol_scheme", (String) null);
                    String optString2 = valueOf2.optString("ol_domain", (String) null);
                    String optString3 = valueOf2.optString("ol_ver", (String) null);
                    if (optString != null) {
                        AppsFlyerProperties.getInstance().set(AppsFlyerProperties.ONELINK_SCHEME, optString);
                    }
                    if (optString2 != null) {
                        AppsFlyerProperties.getInstance().set(AppsFlyerProperties.ONELINK_DOMAIN, optString2);
                    }
                    if (optString3 != null) {
                        AppsFlyerProperties.getInstance().set(AppsFlyerProperties.ONELINK_VERSION, optString3);
                    }
                }
            } catch (Throwable th2) {
                StringBuilder sb2 = new StringBuilder("Error in handleResponse: ");
                sb2.append(th2.getMessage());
                AFLogger.afErrorLogForExcManagerOnly(sb2.toString(), th2);
                AFa1bSDK.values().valueOf().afErrorLogForExcManagerOnly().AFInAppEventType();
                AFa1bSDK.values().valueOf().afErrorLogForExcManagerOnly().values();
            }
        }
        return valueOf2;
    }

    @Nullable
    private AFe1mSDK AFKeystoreWrapper() {
        String AFKeystoreWrapper = this.AFInAppEventParameterName.AFKeystoreWrapper("af_remote_config", (String) null);
        if (AFKeystoreWrapper == null) {
            AFLogger.afDebugLog("CFG: No configuration found in cache");
            return null;
        }
        try {
            return new AFe1mSDK(new String(Base64.decode(AFKeystoreWrapper, 2), Charset.defaultCharset()));
        } catch (Exception e10) {
            AFLogger.afErrorLog("CFG: Error reading malformed configuration from cache, requires fetching from remote again", e10, true);
            return null;
        }
    }
}
