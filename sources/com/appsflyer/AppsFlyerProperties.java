package com.appsflyer;

import androidx.annotation.Nullable;
import com.appsflyer.AFLogger;
import com.appsflyer.internal.AFb1fSDK;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

public class AppsFlyerProperties {
    public static final String ADDITIONAL_CUSTOM_DATA = "additionalCustomData";
    private static final AppsFlyerProperties AFInAppEventType = new AppsFlyerProperties();
    public static final String AF_STORE_FROM_API = "api_store_value";
    public static final String AF_WAITFOR_CUSTOMERID = "waitForCustomerId";
    public static final String APP_ID = "appid";
    public static final String APP_USER_ID = "AppUserId";
    public static final String CHANNEL = "channel";
    public static final String COLLECT_ANDROID_ID = "collectAndroidId";
    public static final String COLLECT_ANDROID_ID_FORCE_BY_USER = "collectAndroidIdForceByUser";
    public static final String COLLECT_FACEBOOK_ATTR_ID = "collectFacebookAttrId";
    public static final String COLLECT_IMEI = "collectIMEI";
    public static final String COLLECT_IMEI_FORCE_BY_USER = "collectIMEIForceByUser";
    public static final String COLLECT_OAID = "collectOAID";
    public static final String CURRENCY_CODE = "currencyCode";
    public static final String DEVICE_TRACKING_DISABLED = "deviceTrackingDisabled";
    public static final String DISABLE_KEYSTORE = "keyPropDisableAFKeystore";
    public static final String DISABLE_LOGS_COMPLETELY = "disableLogs";
    public static final String DISABLE_NETWORK_DATA = "disableCollectNetworkData";
    public static final String DISABLE_OTHER_SDK = "disableOtherSdk";
    public static final String DPM = "disableProxy";
    public static final String EMAIL_CRYPT_TYPE = "userEmailsCryptType";
    public static final String ENABLE_GPS_FALLBACK = "enableGpsFallback";
    public static final String EXTENSION = "sdkExtension";
    public static final String HTTP_CACHE = "http_cache";
    public static final String IS_UPDATE = "IS_UPDATE";
    public static final String LAUNCH_PROTECT_ENABLED = "launchProtectEnabled";
    public static final String NEW_REFERRER_SENT = "newGPReferrerSent";
    public static final String ONELINK_DOMAIN = "onelinkDomain";
    public static final String ONELINK_ID = "oneLinkSlug";
    public static final String ONELINK_SCHEME = "onelinkScheme";
    public static final String ONELINK_VERSION = "onelinkVersion";
    public static final String USER_EMAILS = "userEmails";
    public static final String USE_HTTP_FALLBACK = "useHttpFallback";
    private final Map<String, Object> AFInAppEventParameterName = new HashMap();
    public String AFKeystoreWrapper;
    private boolean valueOf = false;
    public boolean values;

    public enum EmailsCryptType {
        NONE(0),
        SHA256(3);
        
        private final int AFKeystoreWrapper;

        private EmailsCryptType(int i10) {
            this.AFKeystoreWrapper = i10;
        }

        public final int getValue() {
            return this.AFKeystoreWrapper;
        }
    }

    private AppsFlyerProperties() {
    }

    public static AppsFlyerProperties getInstance() {
        return AFInAppEventType;
    }

    private boolean valueOf() {
        return this.valueOf;
    }

    public final boolean AFInAppEventParameterName() {
        return this.values;
    }

    public boolean getBoolean(String str, boolean z10) {
        String string = getString(str);
        if (string == null) {
            return z10;
        }
        return Boolean.parseBoolean(string);
    }

    public int getInt(String str, int i10) {
        String string = getString(str);
        if (string == null) {
            return i10;
        }
        return Integer.parseInt(string);
    }

    public long getLong(String str, long j10) {
        String string = getString(str);
        if (string == null) {
            return j10;
        }
        return Long.parseLong(string);
    }

    public synchronized Object getObject(String str) {
        return this.AFInAppEventParameterName.get(str);
    }

    public String getReferrer(AFb1fSDK aFb1fSDK) {
        String str = this.AFKeystoreWrapper;
        if (str != null) {
            return str;
        }
        if (getString("AF_REFERRER") != null) {
            return getString("AF_REFERRER");
        }
        return aFb1fSDK.AFKeystoreWrapper("referrer", (String) null);
    }

    @Nullable
    public synchronized String getString(String str) {
        return (String) this.AFInAppEventParameterName.get(str);
    }

    public boolean isEnableLog() {
        AFLogger.LogLevel logLevel = AFLogger.LogLevel.NONE;
        if (getInt("logLevel", logLevel.getLevel()) > logLevel.getLevel()) {
            return true;
        }
        return false;
    }

    public boolean isLogsDisabledCompletely() {
        return getBoolean(DISABLE_LOGS_COMPLETELY, false);
    }

    public boolean isOtherSdkStringDisabled() {
        return getBoolean(DISABLE_OTHER_SDK, false);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0077, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void loadProperties(com.appsflyer.internal.AFb1fSDK r6) {
        /*
            r5 = this;
            monitor-enter(r5)
            boolean r0 = r5.valueOf()     // Catch:{ all -> 0x0078 }
            if (r0 == 0) goto L_0x0009
            monitor-exit(r5)
            return
        L_0x0009:
            java.lang.String r0 = "savedProperties"
            r1 = 0
            java.lang.String r0 = r6.AFKeystoreWrapper(r0, r1)     // Catch:{ all -> 0x0078 }
            if (r0 == 0) goto L_0x0076
            java.lang.String r1 = "Loading properties.."
            com.appsflyer.AFLogger.afDebugLog(r1)     // Catch:{ all -> 0x0078 }
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch:{ JSONException -> 0x005d }
            r1.<init>(r0)     // Catch:{ JSONException -> 0x005d }
            java.util.Iterator r0 = r1.keys()     // Catch:{ JSONException -> 0x005d }
        L_0x0020:
            boolean r2 = r0.hasNext()     // Catch:{ JSONException -> 0x005d }
            if (r2 == 0) goto L_0x003e
            java.lang.Object r2 = r0.next()     // Catch:{ JSONException -> 0x005d }
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ JSONException -> 0x005d }
            java.util.Map<java.lang.String, java.lang.Object> r3 = r5.AFInAppEventParameterName     // Catch:{ JSONException -> 0x005d }
            java.lang.Object r3 = r3.get(r2)     // Catch:{ JSONException -> 0x005d }
            if (r3 != 0) goto L_0x0020
            java.util.Map<java.lang.String, java.lang.Object> r3 = r5.AFInAppEventParameterName     // Catch:{ JSONException -> 0x005d }
            java.lang.String r4 = r1.getString(r2)     // Catch:{ JSONException -> 0x005d }
            r3.put(r2, r4)     // Catch:{ JSONException -> 0x005d }
            goto L_0x0020
        L_0x003e:
            java.lang.String r0 = "AppsFlyerKey"
            java.lang.String r1 = "custom_host"
            java.lang.String r2 = "custom_host_prefix"
            java.lang.String[] r0 = new java.lang.String[]{r0, r1, r2}     // Catch:{ JSONException -> 0x005d }
            r1 = 0
        L_0x0049:
            r2 = 3
            if (r1 >= r2) goto L_0x0056
            r2 = r0[r1]     // Catch:{ JSONException -> 0x005d }
            java.util.Map<java.lang.String, java.lang.Object> r3 = r5.AFInAppEventParameterName     // Catch:{ JSONException -> 0x005d }
            r3.remove(r2)     // Catch:{ JSONException -> 0x005d }
            int r1 = r1 + 1
            goto L_0x0049
        L_0x0056:
            r5.saveProperties(r6)     // Catch:{ JSONException -> 0x005d }
            r6 = 1
            r5.valueOf = r6     // Catch:{ JSONException -> 0x005d }
            goto L_0x0063
        L_0x005d:
            r6 = move-exception
            java.lang.String r0 = "Failed loading properties"
            com.appsflyer.AFLogger.afErrorLog(r0, r6)     // Catch:{ all -> 0x0078 }
        L_0x0063:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ all -> 0x0078 }
            java.lang.String r0 = "Done loading properties: "
            r6.<init>(r0)     // Catch:{ all -> 0x0078 }
            boolean r0 = r5.valueOf     // Catch:{ all -> 0x0078 }
            r6.append(r0)     // Catch:{ all -> 0x0078 }
            java.lang.String r6 = r6.toString()     // Catch:{ all -> 0x0078 }
            com.appsflyer.AFLogger.afDebugLog(r6)     // Catch:{ all -> 0x0078 }
        L_0x0076:
            monitor-exit(r5)
            return
        L_0x0078:
            r6 = move-exception
            monitor-exit(r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.AppsFlyerProperties.loadProperties(com.appsflyer.internal.AFb1fSDK):void");
    }

    public synchronized void remove(String str) {
        this.AFInAppEventParameterName.remove(str);
    }

    public synchronized void saveProperties(AFb1fSDK aFb1fSDK) {
        this.AFInAppEventParameterName.remove("AppsFlyerKey");
        aFb1fSDK.values("savedProperties", new JSONObject(this.AFInAppEventParameterName).toString());
    }

    public synchronized void set(String str, String str2) {
        this.AFInAppEventParameterName.put(str, str2);
    }

    public synchronized void setCustomData(String str) {
        this.AFInAppEventParameterName.put(ADDITIONAL_CUSTOM_DATA, str);
    }

    public synchronized void setUserEmails(String str) {
        this.AFInAppEventParameterName.put(USER_EMAILS, str);
    }

    public synchronized void set(String str, String[] strArr) {
        this.AFInAppEventParameterName.put(str, strArr);
    }

    public synchronized void set(String str, int i10) {
        this.AFInAppEventParameterName.put(str, Integer.toString(i10));
    }

    public synchronized void set(String str, long j10) {
        this.AFInAppEventParameterName.put(str, Long.toString(j10));
    }

    public synchronized void set(String str, boolean z10) {
        this.AFInAppEventParameterName.put(str, Boolean.toString(z10));
    }
}
