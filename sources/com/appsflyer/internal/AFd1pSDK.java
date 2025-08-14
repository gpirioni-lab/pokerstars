package com.appsflyer.internal;

import android.content.Context;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.PurchaseHandler;
import com.appsflyer.attribution.AppsFlyerRequestListener;
import com.appsflyer.internal.AFc1tSDK;
import com.urbanairship.util.Attributes;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

public abstract class AFd1pSDK extends AFd1lSDK<String> {
    private final AFb1gSDK AFLogger;
    @Nullable
    private final String AFLogger$LogLevel;
    @Nullable
    private final PurchaseHandler.PurchaseValidationCallback AFVersionDeclaration;
    private final AFb1fSDK afErrorLogForExcManagerOnly;
    @NonNull
    private final Map<String, Object> afWarnLog;
    private final AFe1rSDK getLevel;
    @Nullable
    private final String onAppOpenAttributionNative;

    public AFd1pSDK(@NonNull AFd1tSDK aFd1tSDK, @NonNull AFd1tSDK[] aFd1tSDKArr, @NonNull AFc1ySDK aFc1ySDK, @Nullable String str, Map<String, Object> map, @Nullable PurchaseHandler.PurchaseValidationCallback purchaseValidationCallback) {
        super(aFd1tSDK, aFd1tSDKArr, aFc1ySDK, str);
        String str2;
        String str3;
        String str4;
        String str5;
        AFb1gSDK AFInAppEventParameterName = aFc1ySDK.AFInAppEventParameterName();
        this.AFLogger = AFInAppEventParameterName;
        AFb1fSDK AFKeystoreWrapper = aFc1ySDK.AFKeystoreWrapper();
        this.afErrorLogForExcManagerOnly = AFKeystoreWrapper;
        AFe1rSDK AFLogger2 = aFc1ySDK.AFLogger();
        this.getLevel = AFLogger2;
        String str6 = null;
        if (map.containsKey("billing_library_version")) {
            str2 = (String) map.remove("billing_library_version");
        } else {
            str2 = null;
        }
        this.AFLogger$LogLevel = str2;
        if (map.containsKey("connector_version")) {
            str3 = (String) map.remove("connector_version");
        } else {
            str3 = null;
        }
        this.onAppOpenAttributionNative = str3;
        HashMap hashMap = new HashMap(new HashMap(map));
        hashMap.put("app_id", AFInAppEventParameterName.values.values.getPackageName());
        hashMap.put("event_timestamp", Long.valueOf(AFLogger2.AFKeystoreWrapper()));
        String values = AFb1gSDK.values();
        if (values != null) {
            hashMap.put("cuid", values);
        }
        Context context = AFInAppEventParameterName.values.values;
        hashMap.put("app_version_name", AFa1fSDK.AFKeystoreWrapper(context, context.getPackageName()));
        HashMap hashMap2 = new HashMap();
        AFc1tSDK.AFa1wSDK AFInAppEventType = AFa1eSDK.AFInAppEventType(AFInAppEventParameterName.values.values, new HashMap());
        if (AFInAppEventType != null) {
            str4 = AFInAppEventType.AFInAppEventParameterName;
        } else {
            str4 = null;
        }
        if (!AFb1tSDK.AFKeystoreWrapper(str4)) {
            hashMap2.put(Attributes.ADVERTISING_ID, str4);
        }
        AFc1tSDK.AFa1wSDK AFInAppEventParameterName2 = AFa1eSDK.AFInAppEventParameterName(AFInAppEventParameterName.values.values.getContentResolver());
        if (AFInAppEventParameterName2 != null) {
            str5 = AFInAppEventParameterName2.AFInAppEventParameterName;
        } else {
            str5 = null;
        }
        if (!AFb1tSDK.AFKeystoreWrapper(str5)) {
            hashMap2.put("oaid", str5);
        }
        AFc1tSDK.AFa1wSDK AFInAppEventParameterName3 = AFa1eSDK.AFInAppEventParameterName(AFInAppEventParameterName.values.values.getContentResolver());
        str6 = AFInAppEventParameterName3 != null ? AFInAppEventParameterName3.AFInAppEventParameterName : str6;
        if (!AFb1tSDK.AFKeystoreWrapper(str6)) {
            hashMap2.put("amazon_aid", str6);
        }
        if (!AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.DEVICE_TRACKING_DISABLED, false)) {
            String AFInAppEventType2 = this.afRDLog.AFInAppEventType(AFKeystoreWrapper);
            if (!AFb1tSDK.AFKeystoreWrapper(AFInAppEventType2)) {
                hashMap2.put("imei", AFInAppEventType2);
            }
        }
        hashMap2.put("appsflyer_id", AFa1aSDK.valueOf(AFInAppEventParameterName.values, AFInAppEventParameterName.valueOf));
        StringBuilder sb2 = new StringBuilder();
        sb2.append(Build.VERSION.SDK_INT);
        hashMap2.put("os_version", sb2.toString());
        hashMap2.put("sdk_version", "6.12.3");
        if (!AFb1tSDK.AFKeystoreWrapper(str3)) {
            hashMap2.put("sdk_connector_version", str3);
        }
        hashMap.put("device_data", hashMap2);
        if (!AFb1tSDK.AFKeystoreWrapper(str2)) {
            hashMap.put("billing_lib_version", str2);
        }
        this.afWarnLog = hashMap;
        this.AFVersionDeclaration = purchaseValidationCallback;
    }

    /* access modifiers changed from: protected */
    public final void AFInAppEventParameterName(String str) {
        String jSONObject = new JSONObject(this.afWarnLog).toString();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this);
        sb2.append(": preparing data: ");
        sb2.append(jSONObject);
        AFc1sSDK.values(sb2.toString());
        this.afInfoLog.values(str, jSONObject);
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final AppsFlyerRequestListener AFLogger() {
        return null;
    }

    @Nullable
    public final String AFVersionDeclaration() {
        return this.AFLogger$LogLevel;
    }

    /* access modifiers changed from: protected */
    @NonNull
    public final Map<String, Object> afErrorLogForExcManagerOnly() {
        return this.afWarnLog;
    }

    /* access modifiers changed from: protected */
    public final boolean afRDLog() {
        return true;
    }

    public boolean valueOf() {
        AFc1dSDK<Result> aFc1dSDK = this.afDebugLog;
        if (aFc1dSDK == null || aFc1dSDK.getStatusCode() != 503) {
            return super.valueOf();
        }
        return true;
    }

    public final void values() {
        PurchaseHandler.PurchaseValidationCallback purchaseValidationCallback;
        PurchaseHandler.PurchaseValidationCallback purchaseValidationCallback2;
        super.values();
        Throwable afInfoLog = afInfoLog();
        if (!(afInfoLog == null || (purchaseValidationCallback2 = this.AFVersionDeclaration) == null)) {
            purchaseValidationCallback2.onFailure(afInfoLog);
        }
        AFc1dSDK<Result> aFc1dSDK = this.afDebugLog;
        if (aFc1dSDK != null && (purchaseValidationCallback = this.AFVersionDeclaration) != null) {
            purchaseValidationCallback.onResponse(aFc1dSDK);
        }
    }
}
