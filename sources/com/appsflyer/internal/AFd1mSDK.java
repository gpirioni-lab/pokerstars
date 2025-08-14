package com.appsflyer.internal;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.appsflyer.AFLogger;
import com.appsflyer.attribution.AppsFlyerRequestListener;

public final class AFd1mSDK extends AFd1lSDK<String> {
    @NonNull
    private final String AFLogger;
    @Nullable
    private final AFg1ySDK AFLogger$LogLevel;

    public AFd1mSDK(@NonNull AFc1ySDK aFc1ySDK, @NonNull String str, @Nullable AFg1ySDK aFg1ySDK) {
        super(AFd1tSDK.IMPRESSIONS, new AFd1tSDK[]{AFd1tSDK.RC_CDN}, aFc1ySDK, str);
        this.AFLogger = str;
        this.AFLogger$LogLevel = aFg1ySDK;
    }

    /* access modifiers changed from: protected */
    public final AFc1qSDK<String> AFInAppEventType(@NonNull String str) {
        return this.afErrorLog.AFKeystoreWrapper(this.AFLogger);
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final AppsFlyerRequestListener AFLogger() {
        return null;
    }

    /* access modifiers changed from: protected */
    public final boolean afRDLog() {
        return false;
    }

    public final boolean valueOf() {
        return false;
    }

    public final void values() {
        super.values();
        AFc1dSDK<Result> aFc1dSDK = this.afDebugLog;
        if (aFc1dSDK != null) {
            int statusCode = aFc1dSDK.getStatusCode();
            if (statusCode == 200) {
                StringBuilder sb2 = new StringBuilder("Cross promotion impressions success: ");
                sb2.append(this.AFLogger);
                AFLogger.afInfoLog(sb2.toString(), false);
            } else if (statusCode == 301 || statusCode == 302) {
                StringBuilder sb3 = new StringBuilder("Cross promotion redirection success: ");
                sb3.append(this.AFLogger);
                AFLogger.afInfoLog(sb3.toString(), false);
                String AFKeystoreWrapper = aFc1dSDK.AFKeystoreWrapper("Location");
                AFg1ySDK aFg1ySDK = this.AFLogger$LogLevel;
                if (aFg1ySDK != null && AFKeystoreWrapper != null) {
                    aFg1ySDK.values = AFKeystoreWrapper;
                    Context context = aFg1ySDK.AFInAppEventType.get();
                    if (context != null) {
                        try {
                            if (aFg1ySDK.values != null) {
                                context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(aFg1ySDK.values)).setFlags(268435456));
                            }
                        } catch (Exception e10) {
                            AFLogger.afErrorLog("Failed to open cross promotion url, does OS have browser installed?".concat(String.valueOf(e10)), e10);
                        }
                    }
                }
            } else {
                StringBuilder sb4 = new StringBuilder("call to ");
                sb4.append(this.AFLogger);
                sb4.append(" failed: ");
                sb4.append(statusCode);
                AFLogger.afInfoLog(sb4.toString());
            }
        }
    }
}
