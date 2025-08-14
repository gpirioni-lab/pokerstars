package com.appsflyer.internal;

import android.content.ContentResolver;
import android.os.Build;
import android.provider.Settings;
import androidx.annotation.Nullable;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.internal.AFc1tSDK;
import com.urbanairship.util.Attributes;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

public final class AFa1eSDK implements Runnable {
    @Nullable
    static Boolean AFInAppEventParameterName;
    static String values;
    private final Map<String, Object> AFInAppEventType;
    @NotNull
    private final AFc1ySDK AFKeystoreWrapper;
    @NotNull
    private final AFa1tSDK valueOf;

    public AFa1eSDK() {
    }

    public AFa1eSDK(AFc1ySDK aFc1ySDK, AFa1tSDK aFa1tSDK, Map<String, ? extends Object> map) {
        this.AFKeystoreWrapper = aFc1ySDK;
        this.valueOf = aFa1tSDK;
        this.AFInAppEventType = map;
    }

    @Nullable
    public static AFc1tSDK.AFa1wSDK AFInAppEventParameterName(ContentResolver contentResolver) {
        String str;
        if (!AFInAppEventParameterName() || contentResolver == null || AppsFlyerProperties.getInstance().getString("amazon_aid") != null || !"Amazon".equals(Build.MANUFACTURER)) {
            return null;
        }
        int i10 = Settings.Secure.getInt(contentResolver, "limit_ad_tracking", 2);
        if (i10 == 0) {
            return new AFc1tSDK.AFa1wSDK(Settings.Secure.getString(contentResolver, Attributes.ADVERTISING_ID), Boolean.FALSE);
        }
        if (i10 == 2) {
            return null;
        }
        try {
            str = Settings.Secure.getString(contentResolver, Attributes.ADVERTISING_ID);
        } catch (Throwable th2) {
            AFLogger.afErrorLog("Couldn't fetch Amazon Advertising ID (Ad-Tracking is limited!)", th2);
            str = "";
        }
        return new AFc1tSDK.AFa1wSDK(str, Boolean.TRUE);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v0, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v0, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v1, resolved type: java.lang.Boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v2, resolved type: java.lang.Boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v3, resolved type: java.lang.Boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v4, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v7, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v5, resolved type: java.lang.Boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v7, resolved type: java.lang.Boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v12, resolved type: java.lang.Boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v9, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v12, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v13, resolved type: java.lang.Boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v14, resolved type: java.lang.Boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v15, resolved type: java.lang.Boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v14, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v15, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v16, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v17, resolved type: java.lang.Object} */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0040, code lost:
        if (r8.length() == 0) goto L_0x0042;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x009b A[SYNTHETIC, Splitter:B:34:0x009b] */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x00fe  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x0110  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x0134  */
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.appsflyer.internal.AFc1tSDK.AFa1wSDK AFInAppEventType(android.content.Context r13, java.util.Map<java.lang.String, java.lang.Object> r14) {
        /*
            java.lang.String r0 = "advertiserIdEnabled"
            java.lang.String r1 = "advertiserId"
            boolean r2 = AFInAppEventParameterName()
            r3 = 0
            if (r2 != 0) goto L_0x000c
            return r3
        L_0x000c:
            java.lang.String r2 = "Trying to fetch GAID.."
            com.appsflyer.AFLogger.afInfoLog(r2)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r4 = -1
            com.google.android.gms.common.GoogleApiAvailability r5 = com.google.android.gms.common.GoogleApiAvailability.getInstance()     // Catch:{ all -> 0x0020 }
            int r4 = r5.isGooglePlayServicesAvailable(r13)     // Catch:{ all -> 0x0020 }
            goto L_0x0026
        L_0x0020:
            r5 = move-exception
            java.lang.String r6 = "isGooglePlayServicesAvailable error"
            com.appsflyer.AFLogger.afErrorLogForExcManagerOnly(r6, r5)
        L_0x0026:
            r5 = 0
            r6 = 1
            com.google.android.gms.ads.identifier.AdvertisingIdClient$Info r7 = com.google.android.gms.ads.identifier.AdvertisingIdClient.getAdvertisingIdInfo(r13)     // Catch:{ all -> 0x0061 }
            if (r7 == 0) goto L_0x0054
            java.lang.String r8 = r7.getId()     // Catch:{ all -> 0x0061 }
            boolean r7 = r7.isLimitAdTrackingEnabled()     // Catch:{ all -> 0x004d }
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r7)     // Catch:{ all -> 0x004d }
            if (r8 == 0) goto L_0x0042
            int r7 = r8.length()     // Catch:{ all -> 0x004a }
            if (r7 != 0) goto L_0x0047
        L_0x0042:
            java.lang.String r7 = "emptyOrNull |"
            r2.append(r7)     // Catch:{ all -> 0x004a }
        L_0x0047:
            r9 = 1
            goto L_0x0100
        L_0x004a:
            r7 = move-exception
            r9 = 1
            goto L_0x004f
        L_0x004d:
            r7 = move-exception
            r9 = 0
        L_0x004f:
            r12 = r7
            r7 = r3
            r3 = r8
            r8 = r12
            goto L_0x0065
        L_0x0054:
            java.lang.String r7 = "gpsAdInfo-null |"
            r2.append(r7)     // Catch:{ all -> 0x0061 }
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException     // Catch:{ all -> 0x0061 }
            java.lang.String r8 = "GpsAdIndo is null"
            r7.<init>(r8)     // Catch:{ all -> 0x0061 }
            throw r7     // Catch:{ all -> 0x0061 }
        L_0x0061:
            r7 = move-exception
            r8 = r7
            r9 = 0
            r7 = r3
        L_0x0065:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r11 = "Google Play Services is missing "
            r10.<init>(r11)
            java.lang.String r11 = r8.getMessage()
            r10.append(r11)
            java.lang.String r10 = r10.toString()
            com.appsflyer.AFLogger.afErrorLog(r10, r8)
            java.lang.Class r8 = r8.getClass()
            java.lang.String r8 = r8.getSimpleName()
            r2.append(r8)
            java.lang.String r8 = " |"
            r2.append(r8)
            java.lang.String r10 = "WARNING: Google Play Services is missing."
            com.appsflyer.AFLogger.afInfoLog(r10)
            com.appsflyer.AppsFlyerProperties r10 = com.appsflyer.AppsFlyerProperties.getInstance()
            java.lang.String r11 = "enableGpsFallback"
            boolean r10 = r10.getBoolean(r11, r6)
            if (r10 == 0) goto L_0x00fe
            com.appsflyer.internal.AFa1hSDK$AFa1xSDK r3 = com.appsflyer.internal.AFa1hSDK.AFInAppEventType((android.content.Context) r13)     // Catch:{ all -> 0x00b8 }
            java.lang.String r7 = r3.values     // Catch:{ all -> 0x00b8 }
            boolean r3 = r3.AFKeystoreWrapper()     // Catch:{ all -> 0x00b8 }
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)     // Catch:{ all -> 0x00b8 }
            if (r7 == 0) goto L_0x00b1
            int r10 = r7.length()     // Catch:{ all -> 0x00b8 }
            if (r10 != 0) goto L_0x00b6
        L_0x00b1:
            java.lang.String r10 = "emptyOrNull (bypass) |"
            r2.append(r10)     // Catch:{ all -> 0x00b8 }
        L_0x00b6:
            r8 = r7
            goto L_0x0100
        L_0x00b8:
            r3 = move-exception
            java.lang.String r7 = r3.getMessage()
            com.appsflyer.AFLogger.afErrorLog(r7, r3, r6, r5, r5)
            java.lang.Class r5 = r3.getClass()
            java.lang.String r5 = r5.getSimpleName()
            r2.append(r5)
            r2.append(r8)
            com.appsflyer.AppsFlyerProperties r5 = com.appsflyer.AppsFlyerProperties.getInstance()
            java.lang.String r8 = r5.getString(r1)
            com.appsflyer.AppsFlyerProperties r5 = com.appsflyer.AppsFlyerProperties.getInstance()
            java.lang.String r5 = r5.getString(r0)
            boolean r5 = java.lang.Boolean.parseBoolean(r5)
            r5 = r5 ^ r6
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            java.lang.String r7 = r3.getLocalizedMessage()
            if (r7 == 0) goto L_0x00f5
            java.lang.String r3 = r3.getLocalizedMessage()
            com.appsflyer.AFLogger.afInfoLog(r3)
            goto L_0x00fc
        L_0x00f5:
            java.lang.String r3 = r3.toString()
            com.appsflyer.AFLogger.afInfoLog(r3)
        L_0x00fc:
            r3 = r5
            goto L_0x0100
        L_0x00fe:
            r8 = r3
            r3 = r7
        L_0x0100:
            java.lang.Class r13 = r13.getClass()
            java.lang.String r13 = r13.getName()
            java.lang.String r5 = "android.app.ReceiverRestrictedContext"
            boolean r13 = r13.equals(r5)
            if (r13 == 0) goto L_0x012e
            com.appsflyer.AppsFlyerProperties r13 = com.appsflyer.AppsFlyerProperties.getInstance()
            java.lang.String r8 = r13.getString(r1)
            com.appsflyer.AppsFlyerProperties r13 = com.appsflyer.AppsFlyerProperties.getInstance()
            java.lang.String r13 = r13.getString(r0)
            boolean r13 = java.lang.Boolean.parseBoolean(r13)
            r13 = r13 ^ r6
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r13)
            java.lang.String r13 = "context = android.app.ReceiverRestrictedContext |"
            r2.append(r13)
        L_0x012e:
            int r13 = r2.length()
            if (r13 <= 0) goto L_0x014d
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            r13.append(r4)
            java.lang.String r4 = ": "
            r13.append(r4)
            r13.append(r2)
            java.lang.String r13 = r13.toString()
            java.lang.String r2 = "gaidError"
            r14.put(r2, r13)
        L_0x014d:
            if (r8 == 0) goto L_0x0180
            if (r3 == 0) goto L_0x0180
            r14.put(r1, r8)
            boolean r13 = r3.booleanValue()
            r13 = r13 ^ r6
            java.lang.String r13 = java.lang.String.valueOf(r13)
            r14.put(r0, r13)
            com.appsflyer.AppsFlyerProperties r13 = com.appsflyer.AppsFlyerProperties.getInstance()
            r13.set((java.lang.String) r1, (java.lang.String) r8)
            com.appsflyer.AppsFlyerProperties r13 = com.appsflyer.AppsFlyerProperties.getInstance()
            boolean r1 = r3.booleanValue()
            r1 = r1 ^ r6
            java.lang.String r1 = java.lang.String.valueOf(r1)
            r13.set((java.lang.String) r0, (java.lang.String) r1)
            java.lang.String r13 = java.lang.String.valueOf(r9)
            java.lang.String r0 = "isGaidWithGps"
            r14.put(r0, r13)
        L_0x0180:
            com.appsflyer.internal.AFc1tSDK$AFa1wSDK r13 = new com.appsflyer.internal.AFc1tSDK$AFa1wSDK
            r13.<init>(r8, r3)
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFa1eSDK.AFInAppEventType(android.content.Context, java.util.Map):com.appsflyer.internal.AFc1tSDK$AFa1wSDK");
    }

    /* JADX WARNING: Removed duplicated region for block: B:29:0x0050  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x005c A[RETURN] */
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.appsflyer.internal.AFc1tSDK.AFa1wSDK valueOf(android.content.Context r5) {
        /*
            com.appsflyer.AppsFlyerProperties r0 = com.appsflyer.AppsFlyerProperties.getInstance()
            java.lang.String r1 = values
            r2 = 1
            if (r1 == 0) goto L_0x000b
            r3 = 1
            goto L_0x000c
        L_0x000b:
            r3 = 0
        L_0x000c:
            r4 = 0
            if (r3 == 0) goto L_0x0011
        L_0x000f:
            r5 = r4
            goto L_0x004e
        L_0x0011:
            java.lang.Boolean r1 = AFInAppEventParameterName
            if (r1 == 0) goto L_0x001b
            boolean r1 = r1.booleanValue()
            if (r1 != 0) goto L_0x0027
        L_0x001b:
            java.lang.Boolean r1 = AFInAppEventParameterName
            if (r1 != 0) goto L_0x004c
            java.lang.String r1 = "collectOAID"
            boolean r1 = r0.getBoolean(r1, r2)
            if (r1 == 0) goto L_0x004c
        L_0x0027:
            com.appsflyer.oaid.OaidClient r1 = new com.appsflyer.oaid.OaidClient     // Catch:{ all -> 0x0045 }
            r1.<init>(r5)     // Catch:{ all -> 0x0045 }
            boolean r5 = r0.isEnableLog()     // Catch:{ all -> 0x0045 }
            r1.setLogging(r5)     // Catch:{ all -> 0x0045 }
            com.appsflyer.oaid.OaidClient$Info r5 = r1.fetch()     // Catch:{ all -> 0x0045 }
            if (r5 == 0) goto L_0x004c
            java.lang.String r0 = r5.getId()     // Catch:{ all -> 0x0045 }
            java.lang.Boolean r5 = r5.getLat()     // Catch:{ all -> 0x0043 }
            r1 = r0
            goto L_0x004e
        L_0x0043:
            r1 = r0
            goto L_0x0046
        L_0x0045:
            r1 = r4
        L_0x0046:
            java.lang.String r5 = "No OAID library"
            com.appsflyer.AFLogger.afDebugLog(r5)
            goto L_0x000f
        L_0x004c:
            r5 = r4
            r1 = r5
        L_0x004e:
            if (r1 == 0) goto L_0x005c
            com.appsflyer.internal.AFc1tSDK$AFa1wSDK r0 = new com.appsflyer.internal.AFc1tSDK$AFa1wSDK
            r0.<init>(r1, r5)
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r3)
            r0.AFKeystoreWrapper = r5
            return r0
        L_0x005c:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFa1eSDK.valueOf(android.content.Context):com.appsflyer.internal.AFc1tSDK$AFa1wSDK");
    }

    public final void run() {
        AFd1hSDK aFd1hSDK;
        if (this.valueOf.AFInAppEventParameterName()) {
            AFd1hSDK aFd1hSDK2 = new AFd1hSDK(this.valueOf, this.AFKeystoreWrapper);
            aFd1hSDK2.afWarnLog = this.AFInAppEventType;
            aFd1hSDK = aFd1hSDK2;
        } else {
            aFd1hSDK = new AFd1fSDK(this.valueOf, this.AFKeystoreWrapper);
        }
        AFd1xSDK AFLogger$LogLevel = this.AFKeystoreWrapper.AFLogger$LogLevel();
        AFLogger$LogLevel.valueOf.execute(new Runnable(aFd1hSDK) {
            private /* synthetic */ AFd1uSDK AFInAppEventType;

            {
                this.AFInAppEventType = r2;
            }

            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final void run() {
                /*
                    r6 = this;
                    com.appsflyer.internal.AFd1xSDK r0 = com.appsflyer.internal.AFd1xSDK.this
                    java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r0 = r0.afRDLog
                    monitor-enter(r0)
                    com.appsflyer.internal.AFd1xSDK r1 = com.appsflyer.internal.AFd1xSDK.this     // Catch:{ all -> 0x018f }
                    java.util.Set<com.appsflyer.internal.AFd1uSDK<?>> r1 = r1.afErrorLog     // Catch:{ all -> 0x018f }
                    com.appsflyer.internal.AFd1uSDK r2 = r6.AFInAppEventType     // Catch:{ all -> 0x018f }
                    boolean r1 = r1.contains(r2)     // Catch:{ all -> 0x018f }
                    if (r1 == 0) goto L_0x0026
                    java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x018f }
                    java.lang.String r2 = "QUEUE: tried to add already running task: "
                    r1.<init>(r2)     // Catch:{ all -> 0x018f }
                    com.appsflyer.internal.AFd1uSDK r2 = r6.AFInAppEventType     // Catch:{ all -> 0x018f }
                    r1.append(r2)     // Catch:{ all -> 0x018f }
                    java.lang.String r1 = r1.toString()     // Catch:{ all -> 0x018f }
                    com.appsflyer.AFLogger.afDebugLog(r1)     // Catch:{ all -> 0x018f }
                    monitor-exit(r0)     // Catch:{ all -> 0x018f }
                    return
                L_0x0026:
                    com.appsflyer.internal.AFd1xSDK r1 = com.appsflyer.internal.AFd1xSDK.this     // Catch:{ all -> 0x018f }
                    java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r1 = r1.afRDLog     // Catch:{ all -> 0x018f }
                    com.appsflyer.internal.AFd1uSDK r2 = r6.AFInAppEventType     // Catch:{ all -> 0x018f }
                    boolean r1 = r1.contains(r2)     // Catch:{ all -> 0x018f }
                    if (r1 != 0) goto L_0x017a
                    com.appsflyer.internal.AFd1xSDK r1 = com.appsflyer.internal.AFd1xSDK.this     // Catch:{ all -> 0x018f }
                    java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r1 = r1.AFLogger     // Catch:{ all -> 0x018f }
                    com.appsflyer.internal.AFd1uSDK r2 = r6.AFInAppEventType     // Catch:{ all -> 0x018f }
                    boolean r1 = r1.contains(r2)     // Catch:{ all -> 0x018f }
                    if (r1 == 0) goto L_0x0040
                    goto L_0x017a
                L_0x0040:
                    com.appsflyer.internal.AFd1xSDK r1 = com.appsflyer.internal.AFd1xSDK.this     // Catch:{ all -> 0x018f }
                    com.appsflyer.internal.AFd1uSDK r2 = r6.AFInAppEventType     // Catch:{ all -> 0x018f }
                    java.util.Set<com.appsflyer.internal.AFd1tSDK> r3 = r2.values     // Catch:{ all -> 0x018f }
                    java.util.Iterator r3 = r3.iterator()     // Catch:{ all -> 0x018f }
                L_0x004a:
                    boolean r4 = r3.hasNext()     // Catch:{ all -> 0x018f }
                    if (r4 == 0) goto L_0x0064
                    java.lang.Object r4 = r3.next()     // Catch:{ all -> 0x018f }
                    com.appsflyer.internal.AFd1tSDK r4 = (com.appsflyer.internal.AFd1tSDK) r4     // Catch:{ all -> 0x018f }
                    java.util.Set<com.appsflyer.internal.AFd1tSDK> r5 = r1.AFInAppEventParameterName     // Catch:{ all -> 0x018f }
                    boolean r5 = r5.contains(r4)     // Catch:{ all -> 0x018f }
                    if (r5 == 0) goto L_0x004a
                    java.util.Set<com.appsflyer.internal.AFd1tSDK> r5 = r2.valueOf     // Catch:{ all -> 0x018f }
                    r5.add(r4)     // Catch:{ all -> 0x018f }
                    goto L_0x004a
                L_0x0064:
                    com.appsflyer.internal.AFd1xSDK r1 = com.appsflyer.internal.AFd1xSDK.this     // Catch:{ all -> 0x018f }
                    com.appsflyer.internal.AFd1uSDK r2 = r6.AFInAppEventType     // Catch:{ all -> 0x018f }
                    boolean r1 = r1.AFInAppEventType(r2)     // Catch:{ all -> 0x018f }
                    if (r1 == 0) goto L_0x0079
                    com.appsflyer.internal.AFd1xSDK r1 = com.appsflyer.internal.AFd1xSDK.this     // Catch:{ all -> 0x018f }
                    java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r1 = r1.afRDLog     // Catch:{ all -> 0x018f }
                    com.appsflyer.internal.AFd1uSDK r2 = r6.AFInAppEventType     // Catch:{ all -> 0x018f }
                    boolean r1 = r1.add(r2)     // Catch:{ all -> 0x018f }
                    goto L_0x009d
                L_0x0079:
                    com.appsflyer.internal.AFd1xSDK r1 = com.appsflyer.internal.AFd1xSDK.this     // Catch:{ all -> 0x018f }
                    java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r1 = r1.AFLogger     // Catch:{ all -> 0x018f }
                    com.appsflyer.internal.AFd1uSDK r2 = r6.AFInAppEventType     // Catch:{ all -> 0x018f }
                    boolean r1 = r1.add(r2)     // Catch:{ all -> 0x018f }
                    if (r1 == 0) goto L_0x009d
                    java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x018f }
                    java.lang.String r3 = "QUEUE: new task was blocked: "
                    r2.<init>(r3)     // Catch:{ all -> 0x018f }
                    com.appsflyer.internal.AFd1uSDK r3 = r6.AFInAppEventType     // Catch:{ all -> 0x018f }
                    r2.append(r3)     // Catch:{ all -> 0x018f }
                    java.lang.String r2 = r2.toString()     // Catch:{ all -> 0x018f }
                    com.appsflyer.AFLogger.afDebugLog(r2)     // Catch:{ all -> 0x018f }
                    com.appsflyer.internal.AFd1uSDK r2 = r6.AFInAppEventType     // Catch:{ all -> 0x018f }
                    r2.AFInAppEventParameterName()     // Catch:{ all -> 0x018f }
                L_0x009d:
                    if (r1 == 0) goto L_0x00b0
                    com.appsflyer.internal.AFd1xSDK r2 = com.appsflyer.internal.AFd1xSDK.this     // Catch:{ all -> 0x018f }
                    java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r3 = r2.afRDLog     // Catch:{ all -> 0x018f }
                    java.util.List<com.appsflyer.internal.AFd1uSDK<?>> r2 = r2.afDebugLog     // Catch:{ all -> 0x018f }
                    r3.addAll(r2)     // Catch:{ all -> 0x018f }
                    com.appsflyer.internal.AFd1xSDK r2 = com.appsflyer.internal.AFd1xSDK.this     // Catch:{ all -> 0x018f }
                    java.util.List<com.appsflyer.internal.AFd1uSDK<?>> r2 = r2.afDebugLog     // Catch:{ all -> 0x018f }
                    r2.clear()     // Catch:{ all -> 0x018f }
                    goto L_0x00c3
                L_0x00b0:
                    java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x018f }
                    java.lang.String r3 = "QUEUE: task not added, it's already in the queue: "
                    r2.<init>(r3)     // Catch:{ all -> 0x018f }
                    com.appsflyer.internal.AFd1uSDK r3 = r6.AFInAppEventType     // Catch:{ all -> 0x018f }
                    r2.append(r3)     // Catch:{ all -> 0x018f }
                    java.lang.String r2 = r2.toString()     // Catch:{ all -> 0x018f }
                    com.appsflyer.AFLogger.afDebugLog(r2)     // Catch:{ all -> 0x018f }
                L_0x00c3:
                    monitor-exit(r0)     // Catch:{ all -> 0x018f }
                    if (r1 == 0) goto L_0x0166
                    com.appsflyer.internal.AFd1xSDK r0 = com.appsflyer.internal.AFd1xSDK.this
                    java.util.Set<com.appsflyer.internal.AFd1tSDK> r0 = r0.AFInAppEventParameterName
                    com.appsflyer.internal.AFd1uSDK r1 = r6.AFInAppEventType
                    com.appsflyer.internal.AFd1tSDK r1 = r1.AFInAppEventParameterName
                    r0.add(r1)
                    java.lang.StringBuilder r0 = new java.lang.StringBuilder
                    java.lang.String r1 = "QUEUE: new task added: "
                    r0.<init>(r1)
                    com.appsflyer.internal.AFd1uSDK r1 = r6.AFInAppEventType
                    r0.append(r1)
                    java.lang.String r0 = r0.toString()
                    com.appsflyer.AFLogger.afDebugLog(r0)
                    com.appsflyer.internal.AFd1xSDK r0 = com.appsflyer.internal.AFd1xSDK.this
                    java.util.List<com.appsflyer.internal.AFd1vSDK> r0 = r0.AFKeystoreWrapper
                    java.util.Iterator r0 = r0.iterator()
                L_0x00ec:
                    boolean r1 = r0.hasNext()
                    if (r1 == 0) goto L_0x00f9
                    java.lang.Object r1 = r0.next()
                    com.appsflyer.internal.AFd1vSDK r1 = (com.appsflyer.internal.AFd1vSDK) r1
                    goto L_0x00ec
                L_0x00f9:
                    com.appsflyer.internal.AFd1xSDK r0 = com.appsflyer.internal.AFd1xSDK.this
                    java.util.concurrent.ExecutorService r1 = r0.AFInAppEventType
                    r1.submit(r0)
                    com.appsflyer.internal.AFd1xSDK r0 = com.appsflyer.internal.AFd1xSDK.this
                    java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r1 = r0.afRDLog
                    monitor-enter(r1)
                    java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r2 = r0.afRDLog     // Catch:{ all -> 0x0163 }
                    int r2 = r2.size()     // Catch:{ all -> 0x0163 }
                    java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r3 = r0.AFLogger     // Catch:{ all -> 0x0163 }
                    int r3 = r3.size()     // Catch:{ all -> 0x0163 }
                    int r2 = r2 + r3
                    int r2 = r2 + -40
                L_0x0114:
                    if (r2 <= 0) goto L_0x0161
                    java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r3 = r0.AFLogger     // Catch:{ all -> 0x0163 }
                    boolean r3 = r3.isEmpty()     // Catch:{ all -> 0x0163 }
                    r4 = 1
                    if (r3 != 0) goto L_0x0121
                    r3 = 1
                    goto L_0x0122
                L_0x0121:
                    r3 = 0
                L_0x0122:
                    java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r5 = r0.afRDLog     // Catch:{ all -> 0x0163 }
                    boolean r5 = r5.isEmpty()     // Catch:{ all -> 0x0163 }
                    r4 = r4 ^ r5
                    if (r4 == 0) goto L_0x014f
                    if (r3 == 0) goto L_0x014f
                    java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r3 = r0.afRDLog     // Catch:{ all -> 0x0163 }
                    java.lang.Object r3 = r3.first()     // Catch:{ all -> 0x0163 }
                    com.appsflyer.internal.AFd1uSDK r3 = (com.appsflyer.internal.AFd1uSDK) r3     // Catch:{ all -> 0x0163 }
                    java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r4 = r0.AFLogger     // Catch:{ all -> 0x0163 }
                    java.lang.Object r4 = r4.first()     // Catch:{ all -> 0x0163 }
                    com.appsflyer.internal.AFd1uSDK r4 = (com.appsflyer.internal.AFd1uSDK) r4     // Catch:{ all -> 0x0163 }
                    int r3 = r3.compareTo((com.appsflyer.internal.AFd1uSDK<?>) r4)     // Catch:{ all -> 0x0163 }
                    if (r3 <= 0) goto L_0x0149
                    java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r3 = r0.afRDLog     // Catch:{ all -> 0x0163 }
                    r0.valueOf(r3)     // Catch:{ all -> 0x0163 }
                    goto L_0x015e
                L_0x0149:
                    java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r3 = r0.AFLogger     // Catch:{ all -> 0x0163 }
                    r0.valueOf(r3)     // Catch:{ all -> 0x0163 }
                    goto L_0x015e
                L_0x014f:
                    if (r4 == 0) goto L_0x0157
                    java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r3 = r0.afRDLog     // Catch:{ all -> 0x0163 }
                    r0.valueOf(r3)     // Catch:{ all -> 0x0163 }
                    goto L_0x015e
                L_0x0157:
                    if (r3 == 0) goto L_0x015e
                    java.util.NavigableSet<com.appsflyer.internal.AFd1uSDK<?>> r3 = r0.AFLogger     // Catch:{ all -> 0x0163 }
                    r0.valueOf(r3)     // Catch:{ all -> 0x0163 }
                L_0x015e:
                    int r2 = r2 + -1
                    goto L_0x0114
                L_0x0161:
                    monitor-exit(r1)     // Catch:{ all -> 0x0163 }
                    return
                L_0x0163:
                    r0 = move-exception
                    monitor-exit(r1)
                    throw r0
                L_0x0166:
                    java.lang.StringBuilder r0 = new java.lang.StringBuilder
                    java.lang.String r1 = "QUEUE: tried to add already pending task: "
                    r0.<init>(r1)
                    com.appsflyer.internal.AFd1uSDK r1 = r6.AFInAppEventType
                    r0.append(r1)
                    java.lang.String r0 = r0.toString()
                    com.appsflyer.AFLogger.afWarnLog(r0)
                    return
                L_0x017a:
                    java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x018f }
                    java.lang.String r2 = "QUEUE: tried to add already scheduled task: "
                    r1.<init>(r2)     // Catch:{ all -> 0x018f }
                    com.appsflyer.internal.AFd1uSDK r2 = r6.AFInAppEventType     // Catch:{ all -> 0x018f }
                    r1.append(r2)     // Catch:{ all -> 0x018f }
                    java.lang.String r1 = r1.toString()     // Catch:{ all -> 0x018f }
                    com.appsflyer.AFLogger.afDebugLog(r1)     // Catch:{ all -> 0x018f }
                    monitor-exit(r0)     // Catch:{ all -> 0x018f }
                    return
                L_0x018f:
                    r1 = move-exception
                    monitor-exit(r0)
                    throw r1
                */
                throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFd1xSDK.AnonymousClass4.run():void");
            }
        });
    }

    private static boolean AFInAppEventParameterName() {
        Boolean bool = AFInAppEventParameterName;
        return bool == null || bool.booleanValue();
    }
}
