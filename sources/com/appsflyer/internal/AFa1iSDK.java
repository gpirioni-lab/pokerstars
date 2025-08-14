package com.appsflyer.internal;

import android.content.Context;
import androidx.annotation.NonNull;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerInAppPurchaseValidatorListener;
import com.appsflyer.AppsFlyerLib;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.attribution.AppsFlyerRequestListener;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

public final class AFa1iSDK implements Runnable {
    final String AFInAppEventParameterName;
    private final WeakReference<Context> AFInAppEventType;
    private final String AFKeystoreWrapper;
    private final String afDebugLog;
    private final AFb1gSDK afErrorLog;
    private final Map<String, String> afInfoLog;
    private final String afRDLog;
    final String valueOf;
    final String values;

    AFa1iSDK(Context context, String str, AFb1gSDK aFb1gSDK, String str2, String str3, String str4, String str5, String str6, Map<String, String> map) {
        this.AFInAppEventType = new WeakReference<>(context);
        this.AFKeystoreWrapper = str;
        this.afDebugLog = str2;
        this.values = str4;
        this.valueOf = str5;
        this.AFInAppEventParameterName = str6;
        this.afInfoLog = map;
        this.afRDLog = str3;
        this.afErrorLog = aFb1gSDK;
    }

    private static AFd1fSDK AFInAppEventParameterName(Context context, @NonNull AFf1xSDK aFf1xSDK) {
        AFa1bSDK.values().AFInAppEventType(context);
        AFc1ySDK valueOf2 = AFa1bSDK.values().valueOf();
        aFf1xSDK.values(valueOf2.AFInAppEventParameterName().valueOf.values("appsFlyerCount", 0));
        AFd1fSDK aFd1fSDK = new AFd1fSDK(aFf1xSDK, valueOf2);
        AFd1xSDK AFLogger$LogLevel = valueOf2.AFLogger$LogLevel();
        AFLogger$LogLevel.valueOf.execute(new Runnable(aFd1fSDK) {
            private /* synthetic */ AFd1uSDK AFInAppEventType;

            {
                this.AFInAppEventType = r2;
            }

            /* JADX WARNING: Code restructure failed: missing block: B:29:0x00c4, code lost:
                if (r1 == false) goto L_0x0166;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:30:0x00c6, code lost:
                r6.AFInAppEventParameterName.AFInAppEventParameterName.add(r6.AFInAppEventType.AFInAppEventParameterName);
                r0 = new java.lang.StringBuilder("QUEUE: new task added: ");
                r0.append(r6.AFInAppEventType);
                com.appsflyer.AFLogger.afDebugLog(r0.toString());
                r0 = r6.AFInAppEventParameterName.AFKeystoreWrapper.iterator();
             */
            /* JADX WARNING: Code restructure failed: missing block: B:32:0x00f0, code lost:
                if (r0.hasNext() == false) goto L_0x00f9;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:33:0x00f2, code lost:
                r1 = r0.next();
             */
            /* JADX WARNING: Code restructure failed: missing block: B:34:0x00f9, code lost:
                r0 = r6.AFInAppEventParameterName;
                r0.AFInAppEventType.submit(r0);
                r0 = r6.AFInAppEventParameterName;
                r1 = r0.afRDLog;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:35:0x0104, code lost:
                monitor-enter(r1);
             */
            /* JADX WARNING: Code restructure failed: missing block: B:37:?, code lost:
                r2 = (r0.afRDLog.size() + r0.AFLogger.size()) - 40;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:38:0x0114, code lost:
                if (r2 <= 0) goto L_0x0161;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:40:0x011d, code lost:
                if (r0.AFLogger.isEmpty() != false) goto L_0x0121;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:41:0x011f, code lost:
                r3 = true;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:42:0x0121, code lost:
                r3 = false;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:43:0x0122, code lost:
                r4 = true ^ r0.afRDLog.isEmpty();
             */
            /* JADX WARNING: Code restructure failed: missing block: B:44:0x0129, code lost:
                if (r4 == false) goto L_0x014f;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:45:0x012b, code lost:
                if (r3 == false) goto L_0x014f;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:47:0x0141, code lost:
                if (r0.afRDLog.first().values(r0.AFLogger.first()) <= 0) goto L_0x0149;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:48:0x0143, code lost:
                r0.valueOf(r0.afRDLog);
             */
            /* JADX WARNING: Code restructure failed: missing block: B:49:0x0149, code lost:
                r0.valueOf(r0.AFLogger);
             */
            /* JADX WARNING: Code restructure failed: missing block: B:50:0x014f, code lost:
                if (r4 == false) goto L_0x0157;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:51:0x0151, code lost:
                r0.valueOf(r0.afRDLog);
             */
            /* JADX WARNING: Code restructure failed: missing block: B:52:0x0157, code lost:
                if (r3 == false) goto L_0x015e;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:53:0x0159, code lost:
                r0.valueOf(r0.AFLogger);
             */
            /* JADX WARNING: Code restructure failed: missing block: B:54:0x015e, code lost:
                r2 = r2 - 1;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:55:0x0161, code lost:
                monitor-exit(r1);
             */
            /* JADX WARNING: Code restructure failed: missing block: B:56:0x0162, code lost:
                return;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:60:0x0166, code lost:
                r0 = new java.lang.StringBuilder("QUEUE: tried to add already pending task: ");
                r0.append(r6.AFInAppEventType);
                com.appsflyer.AFLogger.afWarnLog(r0.toString());
             */
            /* JADX WARNING: Code restructure failed: missing block: B:61:0x0179, code lost:
                return;
             */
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
                    int r3 = r3.values((com.appsflyer.internal.AFd1uSDK<?>) r4)     // Catch:{ all -> 0x0163 }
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
        return aFd1fSDK;
    }

    public final void run() {
        String str = this.AFKeystoreWrapper;
        if (str != null && str.length() != 0 && !AppsFlyerLib.getInstance().isStopped()) {
            try {
                Context context = this.AFInAppEventType.get();
                if (context != null) {
                    HashMap hashMap = new HashMap();
                    hashMap.put("public-key", this.afDebugLog);
                    hashMap.put("sig-data", this.values);
                    hashMap.put("signature", this.afRDLog);
                    HashMap hashMap2 = new HashMap(hashMap);
                    Map<String, String> map = this.afInfoLog;
                    String AFKeystoreWrapper2 = AFa1bSDK.values().valueOf().AFKeystoreWrapper().AFKeystoreWrapper("referrer", "");
                    AFf1zSDK aFf1zSDK = new AFf1zSDK();
                    aFf1zSDK.afRDLog = AFKeystoreWrapper2;
                    AFa1bSDK values2 = AFa1bSDK.values();
                    Map<String, Object> values3 = values2.values((AFa1tSDK) aFf1zSDK);
                    values3.put("price", this.valueOf);
                    values3.put("currency", this.AFInAppEventParameterName);
                    values3.put("receipt_data", hashMap2);
                    if (map != null) {
                        values3.put("extra_prms", map);
                    }
                    values3.putAll(values2.valueOf().getLevel().AFInAppEventType());
                    aFf1zSDK.valueOf(values3);
                    aFf1zSDK.values(new AFg1wSDK(this.afErrorLog).valueOf(aFf1zSDK));
                    AFInAppEventParameterName(context, aFf1zSDK);
                    hashMap.put("dev_key", this.AFKeystoreWrapper);
                    hashMap.put("app_id", context.getPackageName());
                    hashMap.put("uid", AppsFlyerLib.getInstance().getAppsFlyerUID(context));
                    String string = AppsFlyerProperties.getInstance().getString("advertiserId");
                    if (string != null) {
                        hashMap.put("advertiserId", string);
                    }
                    AFf1wSDK aFf1wSDK = (AFf1wSDK) new AFf1wSDK().valueOf(hashMap);
                    aFf1wSDK.values(new AFg1wSDK(this.afErrorLog).valueOf(aFf1wSDK));
                    final AFd1fSDK AFInAppEventParameterName2 = AFInAppEventParameterName(context, aFf1wSDK);
                    aFf1wSDK.AFKeystoreWrapper = new AppsFlyerRequestListener() {
                        public final void onError(int i10, @NonNull String str) {
                            AFc1dSDK<Result> aFc1dSDK;
                            if (i10 == 50 && (aFc1dSDK = AFInAppEventParameterName2.afDebugLog) != null) {
                                str = aFc1dSDK.toString();
                            }
                            AFa1iSDK aFa1iSDK = AFa1iSDK.this;
                            AFa1iSDK.AFInAppEventParameterName(false, aFa1iSDK.values, aFa1iSDK.valueOf, aFa1iSDK.AFInAppEventParameterName, str);
                        }

                        public final void onSuccess() {
                            try {
                                JSONObject jSONObject = new JSONObject((String) AFInAppEventParameterName2.afDebugLog.getBody());
                                AFLogger.afInfoLog("Validate response ok: ".concat(String.valueOf(jSONObject)));
                                boolean optBoolean = jSONObject.optBoolean("result");
                                AFa1iSDK aFa1iSDK = AFa1iSDK.this;
                                AFa1iSDK.AFInAppEventParameterName(optBoolean, aFa1iSDK.values, aFa1iSDK.valueOf, aFa1iSDK.AFInAppEventParameterName, jSONObject.toString());
                            } catch (Exception e10) {
                                AFLogger.afErrorLog("Failed Validate request: ".concat(String.valueOf(e10)), e10);
                                AFa1iSDK aFa1iSDK2 = AFa1iSDK.this;
                                AFa1iSDK.AFInAppEventParameterName(false, aFa1iSDK2.values, aFa1iSDK2.valueOf, aFa1iSDK2.AFInAppEventParameterName, e10.getMessage());
                            }
                        }
                    };
                }
            } catch (Throwable th2) {
                if (AFa1bSDK.AFInAppEventParameterName != null) {
                    AFLogger.afErrorLog("Failed Validate request + ex", th2);
                    AFInAppEventParameterName(false, this.values, this.valueOf, this.AFInAppEventParameterName, th2.getMessage());
                }
                AFLogger.afErrorLog(th2.getMessage(), th2);
            }
        }
    }

    static void AFInAppEventParameterName(boolean z10, String str, String str2, String str3, String str4) {
        if (AFa1bSDK.AFInAppEventParameterName != null) {
            StringBuilder sb2 = new StringBuilder("Validate callback parameters: ");
            sb2.append(str);
            sb2.append(StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX);
            sb2.append(str2);
            sb2.append(StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX);
            sb2.append(str3);
            AFLogger.afDebugLog(sb2.toString());
            if (z10) {
                AFLogger.afDebugLog("Validate in app purchase success: ".concat(String.valueOf(str4)));
                AFa1bSDK.AFInAppEventParameterName.onValidateInApp();
                return;
            }
            AFLogger.afDebugLog("Validate in app purchase failed: ".concat(String.valueOf(str4)));
            AppsFlyerInAppPurchaseValidatorListener appsFlyerInAppPurchaseValidatorListener = AFa1bSDK.AFInAppEventParameterName;
            if (str4 == null) {
                str4 = "Failed validating";
            }
            appsFlyerInAppPurchaseValidatorListener.onValidateInAppFailure(str4);
        }
    }
}
