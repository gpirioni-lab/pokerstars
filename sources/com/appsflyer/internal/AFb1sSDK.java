package com.appsflyer.internal;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerConversionListener;
import com.appsflyer.deeplink.DeepLink;
import com.appsflyer.deeplink.DeepLinkListener;
import com.appsflyer.deeplink.DeepLinkResult;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

public final class AFb1sSDK {
    public static Intent values;
    public String AFInAppEventParameterName;
    public Map<String, String> AFInAppEventType;
    @NonNull
    public List<List<String>> AFKeystoreWrapper = new ArrayList();
    @NonNull
    public final List<String> AFLogger = new ArrayList();
    @Nullable
    public String[] afDebugLog;
    private final AFc1ySDK afErrorLog;
    public long afRDLog;
    @Nullable
    public DeepLinkListener valueOf;

    public AFb1sSDK(@NonNull AFc1ySDK aFc1ySDK) {
        this.afErrorLog = aFc1ySDK;
    }

    @Nullable
    private Uri valueOf(Object obj, Iterator<String> it) {
        while (obj != JSONObject.NULL) {
            if (!it.hasNext()) {
                Uri parse = Uri.parse(obj.toString());
                if (parse == null || parse.getScheme() == null || parse.getHost() == null) {
                    return null;
                }
                return parse;
            }
            try {
                obj = new JSONObject(obj.toString()).get(it.next());
            } catch (JSONException e10) {
                AFLogger.afErrorLogForExcManagerOnly("recursiveSearch error", e10);
                return null;
            }
        }
        return null;
    }

    private static void values(String str) {
        AppsFlyerConversionListener appsFlyerConversionListener = AFa1bSDK.values().AFKeystoreWrapper;
        if (appsFlyerConversionListener != null) {
            try {
                AFLogger.afDebugLog("Calling onAppOpenAttributionFailure with: ".concat(String.valueOf(str)));
                appsFlyerConversionListener.onAttributionFailure(str);
            } catch (Throwable th2) {
                AFLogger.afErrorLog(th2.getLocalizedMessage(), th2);
            }
        }
    }

    public final void AFInAppEventType(Context context, Map<String, Object> map, Uri uri) {
        AFd1iSDK aFd1iSDK = new AFd1iSDK(context, map, uri, this.AFLogger);
        AFa1bSDK.values().AFInAppEventType(context);
        AFd1xSDK AFLogger$LogLevel = this.afErrorLog.AFLogger$LogLevel();
        AFLogger$LogLevel.valueOf.execute(new Runnable(aFd1iSDK) {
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
        values = null;
    }

    public final void AFKeystoreWrapper(Map<String, Object> map, Intent intent, Context context) {
        AFc1xSDK aFc1xSDK = (AFc1xSDK) this.afErrorLog;
        if (context != null) {
            aFc1xSDK.valueOf.values = context.getApplicationContext();
        }
        if (!values(intent, context, map) && this.valueOf != null && this.afErrorLog.AFInAppEventParameterName().valueOf.values("appsFlyerCount", 0) == 0 && !this.afErrorLog.AFKeystoreWrapper().AFInAppEventType("ddl_sent")) {
            AFb1oSDK aFb1oSDK = new AFb1oSDK(this.afErrorLog);
            AFd1xSDK AFLogger$LogLevel = this.afErrorLog.AFLogger$LogLevel();
            AFLogger$LogLevel.valueOf.execute(new Runnable(new AFd1jSDK(aFb1oSDK)) {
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
        }
        this.afErrorLog.AFKeystoreWrapper().valueOf("ddl_sent", true);
    }

    /* JADX WARNING: Removed duplicated region for block: B:54:0x0074 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean values(android.content.Intent r9, android.content.Context r10, java.util.Map<java.lang.String, java.lang.Object> r11) {
        /*
            r8 = this;
            java.lang.String r0 = "android.intent.action.VIEW"
            r1 = 0
            if (r9 == 0) goto L_0x0014
            java.lang.String r2 = r9.getAction()
            boolean r2 = r0.equals(r2)
            if (r2 == 0) goto L_0x0014
            android.net.Uri r2 = r9.getData()
            goto L_0x0015
        L_0x0014:
            r2 = r1
        L_0x0015:
            android.content.Intent r3 = values
            if (r3 == 0) goto L_0x0028
            java.lang.String r4 = r3.getAction()
            boolean r0 = r0.equals(r4)
            if (r0 == 0) goto L_0x0028
            android.net.Uri r0 = r3.getData()
            goto L_0x0029
        L_0x0028:
            r0 = r1
        L_0x0029:
            if (r9 != 0) goto L_0x0031
            java.lang.String r3 = "Could not extract deeplink from null intent"
            com.appsflyer.AFLogger.afDebugLog(r3)
            goto L_0x0095
        L_0x0031:
            android.os.Bundle r3 = r9.getExtras()
            java.util.List<java.util.List<java.lang.String>> r4 = r8.AFKeystoreWrapper
            boolean r4 = r4.isEmpty()
            if (r4 != 0) goto L_0x0095
            if (r3 != 0) goto L_0x0040
            goto L_0x0095
        L_0x0040:
            java.util.List<java.util.List<java.lang.String>> r4 = r8.AFKeystoreWrapper
            java.util.Iterator r4 = r4.iterator()
        L_0x0046:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x0095
            java.lang.Object r5 = r4.next()
            java.util.List r5 = (java.util.List) r5
            if (r5 != 0) goto L_0x0056
        L_0x0054:
            r6 = r1
            goto L_0x0072
        L_0x0056:
            java.util.Iterator r6 = r5.iterator()
            boolean r7 = r6.hasNext()
            if (r7 != 0) goto L_0x0061
            goto L_0x0054
        L_0x0061:
            java.lang.Object r7 = r6.next()
            java.lang.String r7 = (java.lang.String) r7
            java.lang.String r7 = r3.getString(r7)
            if (r7 != 0) goto L_0x006e
            goto L_0x0054
        L_0x006e:
            android.net.Uri r6 = r8.valueOf((java.lang.Object) r7, (java.util.Iterator<java.lang.String>) r6)
        L_0x0072:
            if (r6 == 0) goto L_0x0046
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "Found deeplink in push payload at "
            r1.<init>(r3)
            java.lang.String r3 = r5.toString()
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            com.appsflyer.AFLogger.afDebugLog(r1)
            java.util.Map r1 = com.appsflyer.internal.AFa1bSDK.AFInAppEventParameterName((java.util.Map<java.lang.String, java.lang.Object>) r11)
            java.util.List<java.util.List<java.lang.String>> r3 = r8.AFKeystoreWrapper
            java.lang.String r4 = "payloadKey"
            r1.put(r4, r3)
            r1 = r6
        L_0x0095:
            r3 = 1
            java.lang.String r4 = " w/af_consumed"
            r5 = 0
            java.lang.String r6 = "af_consumed"
            if (r2 == 0) goto L_0x00cc
            com.appsflyer.internal.AFf1eSDK r0 = new com.appsflyer.internal.AFf1eSDK
            r0.<init>(r9)
            boolean r9 = r0.AFInAppEventType(r6)
            if (r9 != 0) goto L_0x00b3
            long r4 = java.lang.System.currentTimeMillis()
            r0.AFInAppEventType(r6, r4)
            r8.AFInAppEventType(r10, r11, r2)
            return r3
        L_0x00b3:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r10 = "skipping re-use of previously consumed deep link: "
            r9.<init>(r10)
            java.lang.String r10 = r2.toString()
            r9.append(r10)
            r9.append(r4)
            java.lang.String r9 = r9.toString()
            com.appsflyer.AFLogger.afInfoLog(r9)
            return r5
        L_0x00cc:
            if (r0 == 0) goto L_0x00ff
            com.appsflyer.internal.AFf1eSDK r9 = new com.appsflyer.internal.AFf1eSDK
            android.content.Intent r1 = values
            r9.<init>(r1)
            boolean r1 = r9.AFInAppEventType(r6)
            if (r1 != 0) goto L_0x00e6
            long r1 = java.lang.System.currentTimeMillis()
            r9.AFInAppEventType(r6, r1)
            r8.AFInAppEventType(r10, r11, r0)
            return r3
        L_0x00e6:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r10 = "skipping re-use of previously consumed trampoline deep link: "
            r9.<init>(r10)
            java.lang.String r10 = r0.toString()
            r9.append(r10)
            r9.append(r4)
            java.lang.String r9 = r9.toString()
            com.appsflyer.AFLogger.afInfoLog(r9)
            return r5
        L_0x00ff:
            if (r1 == 0) goto L_0x0130
            com.appsflyer.internal.AFf1eSDK r0 = new com.appsflyer.internal.AFf1eSDK
            r0.<init>(r9)
            boolean r9 = r0.AFInAppEventType(r6)
            if (r9 != 0) goto L_0x0117
            long r4 = java.lang.System.currentTimeMillis()
            r0.AFInAppEventType(r6, r4)
            r8.AFInAppEventType(r10, r11, r1)
            return r3
        L_0x0117:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r10 = "skipping re-use of previously consumed deep link from push: "
            r9.<init>(r10)
            java.lang.String r10 = r1.toString()
            r9.append(r10)
            r9.append(r4)
            java.lang.String r9 = r9.toString()
            com.appsflyer.AFLogger.afInfoLog(r9)
            return r5
        L_0x0130:
            java.lang.String r9 = "No deep link detected"
            com.appsflyer.AFLogger.afDebugLog(r9)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFb1sSDK.values(android.content.Intent, android.content.Context, java.util.Map):boolean");
    }

    public final void AFInAppEventType(DeepLinkResult deepLinkResult) {
        if (this.valueOf != null) {
            StringBuilder sb2 = new StringBuilder("[DDL] Calling onDeepLinking with:\n");
            sb2.append(deepLinkResult.toString());
            AFLogger.afDebugLog(sb2.toString());
            try {
                this.valueOf.onDeepLinking(deepLinkResult);
            } catch (Throwable th2) {
                AFLogger.afErrorLog(th2.getLocalizedMessage(), th2);
            }
        } else {
            AFLogger.afDebugLog("[DDL] skipping, no callback registered");
        }
    }

    public final void valueOf(String str, DeepLinkResult.Error error) {
        if (this.valueOf != null) {
            AFLogger.afDebugLog("[DDL] Error occurred: ".concat(String.valueOf(str)));
            AFInAppEventType(new DeepLinkResult((DeepLink) null, error));
            return;
        }
        values(str);
    }

    private static void AFInAppEventType(Map<String, String> map) {
        AppsFlyerConversionListener appsFlyerConversionListener = AFa1bSDK.values().AFKeystoreWrapper;
        if (appsFlyerConversionListener != null) {
            try {
                StringBuilder sb2 = new StringBuilder("Calling onAppOpenAttribution with:\n");
                sb2.append(map.toString());
                AFLogger.afDebugLog(sb2.toString());
                appsFlyerConversionListener.onAppOpenAttribution(map);
            } catch (Throwable th2) {
                AFLogger.afErrorLog(th2.getLocalizedMessage(), th2);
            }
        }
    }

    public final void valueOf(Map<String, String> map) {
        DeepLinkResult deepLinkResult;
        if (this.valueOf != null) {
            try {
                DeepLink values2 = DeepLink.values(map);
                values2.values.put("is_deferred", false);
                deepLinkResult = new DeepLinkResult(values2, (DeepLinkResult.Error) null);
            } catch (JSONException e10) {
                AFLogger.afErrorLog("[DDL] Error occurred", e10, true);
                deepLinkResult = new DeepLinkResult((DeepLink) null, DeepLinkResult.Error.UNEXPECTED);
            } catch (Throwable th2) {
                AFInAppEventType(new DeepLinkResult((DeepLink) null, (DeepLinkResult.Error) null));
                throw th2;
            }
            AFInAppEventType(deepLinkResult);
            return;
        }
        AFInAppEventType(map);
    }
}
