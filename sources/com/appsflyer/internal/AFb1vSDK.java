package com.appsflyer.internal;

import android.content.pm.PackageManager;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerProperties;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.bouncycastle.pqc.math.linearalgebra.Matrix;

public final class AFb1vSDK implements AFb1ySDK {
    private static int[] AFLogger = {803441607, -2127868959, -20861591, -1919345172, 1663761886, 687002566, -763622058, -814229148, 980791924, -347164093, 1770085727, -140717371, -2087184244, -1541437230, -1971153576, -813176931, 1879211624, -144884304};
    private static int afErrorLog = 1;
    private static int afRDLog;
    private boolean AFInAppEventParameterName = true;
    private boolean AFInAppEventType = false;
    private List<String> AFKeystoreWrapper = new ArrayList();
    private boolean afDebugLog = (true ^ AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.DPM, false));
    private String afInfoLog = "-1";
    private int valueOf = 0;
    @NonNull
    private final Map<String, Object> values = new HashMap();

    @NonNull
    private synchronized Map<String, Object> AFLogger() {
        Map<String, Object> map;
        int i10 = afRDLog + 75;
        afErrorLog = i10 % 128;
        int i11 = i10 % 2;
        this.values.put("data", this.AFKeystoreWrapper);
        afRDLog();
        map = this.values;
        int i12 = afRDLog + 7;
        afErrorLog = i12 % 128;
        int i13 = i12 % 2;
        return map;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x002a, code lost:
        if (r4.AFInAppEventParameterName == false) goto L_0x0038;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0036, code lost:
        if ((!r4.AFInAppEventParameterName) != false) goto L_0x0038;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean afDebugLog() {
        /*
            r4 = this;
            int r0 = afErrorLog
            int r0 = r0 + 17
            int r1 = r0 % 128
            afRDLog = r1
            int r0 = r0 % 2
            if (r0 != 0) goto L_0x003f
            boolean r0 = r4.afDebugLog
            r2 = 44
            if (r0 == 0) goto L_0x0015
            r0 = 44
            goto L_0x0016
        L_0x0015:
            r0 = 5
        L_0x0016:
            r3 = 0
            if (r0 == r2) goto L_0x001a
            goto L_0x003d
        L_0x001a:
            int r1 = r1 + 87
            int r0 = r1 % 128
            afErrorLog = r0
            int r1 = r1 % 2
            r0 = 1
            if (r1 != 0) goto L_0x002f
            boolean r1 = r4.AFInAppEventParameterName
            r2 = 16
            int r2 = r2 / r3
            if (r1 != 0) goto L_0x003e
            goto L_0x0038
        L_0x002d:
            r0 = move-exception
            throw r0
        L_0x002f:
            boolean r1 = r4.AFInAppEventParameterName
            if (r1 != 0) goto L_0x0035
            r1 = 1
            goto L_0x0036
        L_0x0035:
            r1 = 0
        L_0x0036:
            if (r1 == 0) goto L_0x003e
        L_0x0038:
            boolean r1 = r4.AFInAppEventType
            if (r1 == 0) goto L_0x003d
            goto L_0x003e
        L_0x003d:
            return r3
        L_0x003e:
            return r0
        L_0x003f:
            r0 = 0
            throw r0     // Catch:{ all -> 0x0041 }
        L_0x0041:
            r0 = move-exception
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFb1vSDK.afDebugLog():boolean");
    }

    private synchronized void afRDLog() {
        char c10;
        this.AFKeystoreWrapper = new ArrayList();
        this.valueOf = 0;
        int i10 = afErrorLog + 87;
        afRDLog = i10 % 128;
        if (i10 % 2 != 0) {
            c10 = 24;
        } else {
            c10 = 'c';
        }
        if (c10 != 'c') {
            throw null;
        }
    }

    private synchronized void valueOf(String str, String str2, String str3, String str4) {
        try {
            this.values.put("sdk_version", str);
            if (str2 != null) {
                if (!(str2.length() <= 0)) {
                    this.values.put("devkey", str2);
                }
            }
            if (str3 != null) {
                int i10 = afErrorLog + 7;
                afRDLog = i10 % 128;
                if ((i10 % 2 != 0 ? ':' : 'F') == 'F') {
                    if ((str3.length() > 0 ? '#' : '+') == '#') {
                        this.values.put("originalAppsFlyerId", str3);
                        int i11 = afRDLog + 49;
                        afErrorLog = i11 % 128;
                        int i12 = i11 % 2;
                    }
                } else {
                    throw null;
                }
            }
            if (str4 != null) {
                int i13 = afErrorLog + 33;
                afRDLog = i13 % 128;
                if (i13 % 2 != 0) {
                    throw null;
                } else if (str4.length() > 0) {
                    this.values.put("uid", str4);
                }
            }
        } catch (Throwable unused) {
        }
    }

    public final synchronized void AFInAppEventParameterName() {
        this.AFInAppEventType = true;
        valueOf("r_debugging_on", new SimpleDateFormat("yyyy-MM-dd HH:mm:ssZ", Locale.ENGLISH).format(Long.valueOf(System.currentTimeMillis())), new String[0]);
        int i10 = afRDLog + 51;
        afErrorLog = i10 % 128;
        int i11 = i10 % 2;
    }

    public final void AFInAppEventType(String str, PackageManager packageManager, AFc1ySDK aFc1ySDK) {
        try {
            AFd1aSDK aFd1aSDK = new AFd1aSDK(AFKeystoreWrapper(str, packageManager, aFc1ySDK), aFc1ySDK);
            AFd1xSDK AFLogger$LogLevel = aFc1ySDK.AFLogger$LogLevel();
            AFLogger$LogLevel.valueOf.execute(new Runnable(aFd1aSDK) {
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
            int i10 = afRDLog + 69;
            afErrorLog = i10 % 128;
            if (!(i10 % 2 != 0)) {
                throw null;
            }
        } catch (Throwable th2) {
            AFLogger.afErrorLogForExcManagerOnly("could not send proxy data", th2);
        }
    }

    public final synchronized void AFKeystoreWrapper() {
        int i10 = afErrorLog + 123;
        afRDLog = i10 % 128;
        if (i10 % 2 == 0) {
            this.values.clear();
            this.AFKeystoreWrapper.clear();
            this.valueOf = 0;
        } else {
            this.values.clear();
            this.AFKeystoreWrapper.clear();
            this.valueOf = 1;
        }
        int i11 = afErrorLog + 29;
        afRDLog = i11 % 128;
        if (!(i11 % 2 == 0)) {
            int i12 = 38 / 0;
        }
    }

    public final boolean afInfoLog() {
        int i10 = afErrorLog;
        int i11 = i10 + 93;
        afRDLog = i11 % 128;
        boolean z10 = true;
        if (i11 % 2 == 0) {
            boolean z11 = this.AFInAppEventType;
            int i12 = i10 + 91;
            afRDLog = i12 % 128;
            if (i12 % 2 == 0) {
                z10 = false;
            }
            if (!z10) {
                return z11;
            }
            int i13 = 97 / 0;
            return z11;
        }
        throw null;
    }

    public final synchronized void values(String str) {
        int i10 = afRDLog;
        int i11 = i10 + 65;
        afErrorLog = i11 % 128;
        int i12 = i11 % 2;
        this.afInfoLog = str;
        int i13 = i10 + 85;
        afErrorLog = i13 % 128;
        int i14 = i13 % 2;
    }

    public final synchronized void values() {
        valueOf("r_debugging_off", new SimpleDateFormat("yyyy-MM-dd HH:mm:ssZ", Locale.ENGLISH).format(Long.valueOf(System.currentTimeMillis())), new String[0]);
        this.AFInAppEventType = false;
        this.AFInAppEventParameterName = false;
        int i10 = afRDLog + 15;
        afErrorLog = i10 % 128;
        int i11 = i10 % 2;
    }

    public final void AFInAppEventParameterName(String str, String... strArr) {
        int i10 = afRDLog + 115;
        afErrorLog = i10 % 128;
        int i11 = i10 % 2;
        valueOf("public_api_call", str, strArr);
        int i12 = afErrorLog + 115;
        afRDLog = i12 % 128;
        if ((i12 % 2 != 0 ? 'Q' : 'F') == 'Q') {
            throw null;
        }
    }

    public final void AFInAppEventParameterName(String str, String str2) {
        int i10 = afRDLog + 61;
        afErrorLog = i10 % 128;
        int i11 = i10 % 2;
        boolean z10 = true;
        valueOf((String) null, str, str2);
        int i12 = afRDLog + 111;
        afErrorLog = i12 % 128;
        if (i12 % 2 != 0) {
            z10 = false;
        }
        if (z10) {
            int i13 = 77 / 0;
        }
    }

    public final void values(String str, String str2) {
        int i10 = afErrorLog + 93;
        afRDLog = i10 % 128;
        if ((i10 % 2 != 0 ? '$' : '/') != '$') {
            valueOf("server_request", str, str2);
        } else {
            valueOf("server_request", str, str2);
        }
        int i11 = afRDLog + 115;
        afErrorLog = i11 % 128;
        if ((i11 % 2 == 0 ? (char) 6 : 25) == 6) {
            int i12 = 14 / 0;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0080, code lost:
        if (r9.length() > 0) goto L_0x0082;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private synchronized void AFInAppEventType(java.lang.String r9, java.lang.String r10, java.lang.String r11) {
        /*
            r8 = this;
            monitor-enter(r8)
            int r0 = afErrorLog     // Catch:{ all -> 0x00d2 }
            r1 = 3
            int r0 = r0 + r1
            int r2 = r0 % 128
            afRDLog = r2     // Catch:{ all -> 0x00d2 }
            r2 = 2
            int r0 = r0 % r2
            java.util.Map<java.lang.String, java.lang.Object> r0 = r8.values     // Catch:{ all -> 0x00d0 }
            r3 = 4
            int[] r3 = new int[r3]     // Catch:{ all -> 0x00d0 }
            r4 = 59651958(0x38e3776, float:8.358743E-37)
            r5 = 0
            r3[r5] = r4     // Catch:{ all -> 0x00d0 }
            r4 = 926946707(0x37401593, float:1.1449115E-5)
            r6 = 1
            r3[r6] = r4     // Catch:{ all -> 0x00d0 }
            r4 = 1802169227(0x6b6aeb8b, float:2.8400096E26)
            r3[r2] = r4     // Catch:{ all -> 0x00d0 }
            r4 = 40311366(0x2671a46, float:1.697874E-37)
            r3[r1] = r4     // Catch:{ all -> 0x00d0 }
            int r4 = android.os.Process.myPid()     // Catch:{ all -> 0x00d0 }
            int r4 = r4 >> 22
            int r4 = r4 + 5
            java.lang.Object[] r7 = new java.lang.Object[r6]     // Catch:{ all -> 0x00d0 }
            AFKeystoreWrapper((int[]) r3, (int) r4, (java.lang.Object[]) r7)     // Catch:{ all -> 0x00d0 }
            r3 = r7[r5]     // Catch:{ all -> 0x00d0 }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ all -> 0x00d0 }
            java.lang.String r3 = r3.intern()     // Catch:{ all -> 0x00d0 }
            java.lang.String r4 = android.os.Build.BRAND     // Catch:{ all -> 0x00d0 }
            r0.put(r3, r4)     // Catch:{ all -> 0x00d0 }
            java.util.Map<java.lang.String, java.lang.Object> r0 = r8.values     // Catch:{ all -> 0x00d0 }
            java.lang.String r3 = "model"
            java.lang.String r4 = android.os.Build.MODEL     // Catch:{ all -> 0x00d0 }
            r0.put(r3, r4)     // Catch:{ all -> 0x00d0 }
            java.util.Map<java.lang.String, java.lang.Object> r0 = r8.values     // Catch:{ all -> 0x00d0 }
            java.lang.String r3 = "platform"
            java.lang.String r4 = "Android"
            r0.put(r3, r4)     // Catch:{ all -> 0x00d0 }
            java.util.Map<java.lang.String, java.lang.Object> r0 = r8.values     // Catch:{ all -> 0x00d0 }
            java.lang.String r3 = "platform_version"
            java.lang.String r4 = android.os.Build.VERSION.RELEASE     // Catch:{ all -> 0x00d0 }
            r0.put(r3, r4)     // Catch:{ all -> 0x00d0 }
            if (r9 == 0) goto L_0x0092
            int r0 = afErrorLog     // Catch:{ all -> 0x00d2 }
            int r0 = r0 + 9
            int r3 = r0 % 128
            afRDLog = r3     // Catch:{ all -> 0x00d2 }
            int r0 = r0 % r2
            if (r0 == 0) goto L_0x006a
            r0 = 0
            goto L_0x006b
        L_0x006a:
            r0 = 1
        L_0x006b:
            if (r0 == r6) goto L_0x007c
            int r0 = r9.length()     // Catch:{ all -> 0x00d0 }
            r3 = 14
            int r3 = r3 / r5
            if (r0 <= 0) goto L_0x0078
            r0 = 0
            goto L_0x0079
        L_0x0078:
            r0 = 1
        L_0x0079:
            if (r0 == 0) goto L_0x0082
            goto L_0x0092
        L_0x007c:
            int r0 = r9.length()     // Catch:{ all -> 0x00d0 }
            if (r0 <= 0) goto L_0x0092
        L_0x0082:
            int r0 = afErrorLog     // Catch:{ all -> 0x00d2 }
            int r0 = r0 + 91
            int r3 = r0 % 128
            afRDLog = r3     // Catch:{ all -> 0x00d2 }
            int r0 = r0 % r2
            java.util.Map<java.lang.String, java.lang.Object> r0 = r8.values     // Catch:{ all -> 0x00d0 }
            java.lang.String r3 = "advertiserId"
            r0.put(r3, r9)     // Catch:{ all -> 0x00d0 }
        L_0x0092:
            if (r10 == 0) goto L_0x00ba
            int r9 = r10.length()     // Catch:{ all -> 0x00d0 }
            if (r9 <= 0) goto L_0x00ba
            int r9 = afErrorLog     // Catch:{ all -> 0x00d2 }
            int r9 = r9 + r1
            int r0 = r9 % 128
            afRDLog = r0     // Catch:{ all -> 0x00d2 }
            int r9 = r9 % r2
            if (r9 == 0) goto L_0x00a6
            r9 = 1
            goto L_0x00a7
        L_0x00a6:
            r9 = 0
        L_0x00a7:
            if (r9 != 0) goto L_0x00b1
            java.util.Map<java.lang.String, java.lang.Object> r9 = r8.values     // Catch:{ all -> 0x00d0 }
            java.lang.String r0 = "imei"
            r9.put(r0, r10)     // Catch:{ all -> 0x00d0 }
            goto L_0x00ba
        L_0x00b1:
            java.util.Map<java.lang.String, java.lang.Object> r9 = r8.values     // Catch:{ all -> 0x00d0 }
            java.lang.String r11 = "imei"
            r9.put(r11, r10)     // Catch:{ all -> 0x00d0 }
            r9 = 0
            throw r9     // Catch:{ all -> 0x00d0 }
        L_0x00ba:
            if (r11 == 0) goto L_0x00ce
            int r9 = r11.length()     // Catch:{ all -> 0x00d0 }
            if (r9 <= 0) goto L_0x00c3
            goto L_0x00c4
        L_0x00c3:
            r5 = 1
        L_0x00c4:
            if (r5 == 0) goto L_0x00c7
            goto L_0x00ce
        L_0x00c7:
            java.util.Map<java.lang.String, java.lang.Object> r9 = r8.values     // Catch:{ all -> 0x00d0 }
            java.lang.String r10 = "android_id"
            r9.put(r10, r11)     // Catch:{ all -> 0x00d0 }
        L_0x00ce:
            monitor-exit(r8)
            return
        L_0x00d0:
            monitor-exit(r8)
            return
        L_0x00d2:
            r9 = move-exception
            monitor-exit(r8)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFb1vSDK.AFInAppEventType(java.lang.String, java.lang.String, java.lang.String):void");
    }

    public final void values(String str, int i10, String str2) {
        int i11 = afErrorLog + 49;
        afRDLog = i11 % 128;
        if (i11 % 2 != 0) {
            String[] strArr = new String[5];
            strArr[1] = String.valueOf(i10);
            strArr[1] = str2;
            valueOf("server_response", str, strArr);
        } else {
            valueOf("server_response", str, String.valueOf(i10), str2);
        }
        int i12 = afRDLog + 5;
        afErrorLog = i12 % 128;
        int i13 = i12 % 2;
    }

    private static String[] values(String str, StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr == null) {
            int i10 = afErrorLog + 71;
            int i11 = i10 % 128;
            afRDLog = i11;
            int i12 = i10 % 2;
            String[] strArr = {str};
            int i13 = i11 + 85;
            afErrorLog = i13 % 128;
            int i14 = i13 % 2;
            return strArr;
        }
        String[] strArr2 = new String[(stackTraceElementArr.length + 1)];
        strArr2[0] = str;
        int i15 = 1;
        while (true) {
            if (!(i15 < stackTraceElementArr.length)) {
                return strArr2;
            }
            strArr2[i15] = stackTraceElementArr[i15].toString();
            i15++;
            int i16 = afRDLog + 77;
            afErrorLog = i16 % 128;
            int i17 = i16 % 2;
        }
    }

    @VisibleForTesting
    private Map<String, Object> AFKeystoreWrapper(String str, PackageManager packageManager, AFc1ySDK aFc1ySDK) {
        Map<String, Object> map;
        int i10 = afRDLog + 89;
        afErrorLog = i10 % 128;
        if (!(i10 % 2 == 0)) {
            valueOf(str, packageManager, aFc1ySDK.getLevel());
            map = AFLogger();
        } else {
            valueOf(str, packageManager, aFc1ySDK.getLevel());
            map = AFLogger();
            int i11 = 12 / 0;
        }
        int i12 = afRDLog + 49;
        afErrorLog = i12 % 128;
        int i13 = i12 % 2;
        return map;
    }

    private synchronized void AFKeystoreWrapper(String str, String str2, String str3, String str4) {
        if (str != null) {
            try {
                if (str.length() > 0) {
                    this.values.put("app_id", str);
                }
            } catch (Throwable unused) {
                return;
            }
        }
        if (str2 != null && str2.length() > 0) {
            this.values.put("app_version", str2);
            int i10 = afRDLog + 15;
            afErrorLog = i10 % 128;
            int i11 = i10 % 2;
        }
        if (str3 != null) {
            int i12 = afErrorLog + 95;
            afRDLog = i12 % 128;
            if (i12 % 2 == 0) {
                if ((str3.length() > 0 ? ';' : '`') != '`') {
                    this.values.put(AppsFlyerProperties.CHANNEL, str3);
                }
            } else {
                throw null;
            }
        }
        if (!(str4 == null)) {
            int i13 = afErrorLog + 31;
            afRDLog = i13 % 128;
            if (!(i13 % 2 == 0)) {
                int i14 = 27 / 0;
                if (str4.length() > 0) {
                }
            } else {
                if ((str4.length() > 0 ? 'c' : Matrix.MATRIX_TYPE_RANDOM_REGULAR) != 'c') {
                }
            }
            this.values.put("preInstall", str4);
        }
    }

    private synchronized void valueOf(String str, String str2, String... strArr) {
        String str3;
        int i10 = afRDLog + 121;
        afErrorLog = i10 % 128;
        if (i10 % 2 != 0) {
            boolean z10 = false;
            if (afDebugLog()) {
                if (this.valueOf < 98304) {
                    try {
                        long currentTimeMillis = System.currentTimeMillis();
                        String join = TextUtils.join(", ", strArr);
                        if (str != null) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(currentTimeMillis);
                            sb2.append(StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX);
                            sb2.append(Thread.currentThread().getId());
                            sb2.append(" _/AppsFlyer_6.12.3 [");
                            sb2.append(str);
                            sb2.append("] ");
                            sb2.append(str2);
                            sb2.append(StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX);
                            sb2.append(join);
                            str3 = sb2.toString();
                        } else {
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append(currentTimeMillis);
                            sb3.append(StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX);
                            sb3.append(Thread.currentThread().getId());
                            sb3.append(StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX);
                            sb3.append(str2);
                            sb3.append("/AppsFlyer_6.12.3 ");
                            sb3.append(join);
                            str3 = sb3.toString();
                        }
                        this.AFKeystoreWrapper.add(str3);
                        this.valueOf += str3.length() << 1;
                        int i11 = afRDLog + 97;
                        afErrorLog = i11 % 128;
                        if (i11 % 2 == 0) {
                            throw null;
                        }
                        return;
                    } catch (Throwable unused) {
                        return;
                    }
                }
            }
            int i12 = afErrorLog + 69;
            afRDLog = i12 % 128;
            if (i12 % 2 != 0) {
                z10 = true;
            }
            if (z10) {
                throw null;
            }
            return;
        }
        afDebugLog();
        throw null;
    }

    public final void AFInAppEventType(Throwable th2) {
        StackTraceElement[] stackTraceElementArr;
        Throwable cause = th2.getCause();
        String simpleName = th2.getClass().getSimpleName();
        String message = cause == null ? th2.getMessage() : cause.getMessage();
        if ((cause == null ? '+' : 29) != '+') {
            stackTraceElementArr = cause.getStackTrace();
        } else {
            int i10 = afErrorLog + 101;
            afRDLog = i10 % 128;
            int i11 = i10 % 2;
            stackTraceElementArr = th2.getStackTrace();
            int i12 = afRDLog + 109;
            afErrorLog = i12 % 128;
            int i13 = i12 % 2;
        }
        valueOf("exception", simpleName, values(message, stackTraceElementArr));
    }

    private static void AFKeystoreWrapper(int[] iArr, int i10, Object[] objArr) {
        String str;
        synchronized (AFg1jSDK.AFKeystoreWrapper) {
            char[] cArr = new char[4];
            char[] cArr2 = new char[(iArr.length << 1)];
            int[] iArr2 = (int[]) AFLogger.clone();
            AFg1jSDK.AFInAppEventParameterName = 0;
            while (true) {
                int i11 = AFg1jSDK.AFInAppEventParameterName;
                if (i11 < iArr.length) {
                    int i12 = iArr[i11];
                    char c10 = (char) (i12 >> 16);
                    cArr[0] = c10;
                    char c11 = (char) i12;
                    cArr[1] = c11;
                    char c12 = (char) (iArr[i11 + 1] >> 16);
                    cArr[2] = c12;
                    char c13 = (char) iArr[i11 + 1];
                    cArr[3] = c13;
                    AFg1jSDK.valueOf = (c10 << 16) + c11;
                    AFg1jSDK.values = (c12 << 16) + c13;
                    AFg1jSDK.AFInAppEventParameterName(iArr2);
                    for (int i13 = 0; i13 < 16; i13++) {
                        int i14 = AFg1jSDK.valueOf ^ iArr2[i13];
                        AFg1jSDK.valueOf = i14;
                        AFg1jSDK.values = AFg1jSDK.valueOf(i14) ^ AFg1jSDK.values;
                        int i15 = AFg1jSDK.valueOf;
                        AFg1jSDK.valueOf = AFg1jSDK.values;
                        AFg1jSDK.values = i15;
                    }
                    int i16 = AFg1jSDK.valueOf;
                    AFg1jSDK.valueOf = AFg1jSDK.values;
                    AFg1jSDK.values = i16;
                    AFg1jSDK.values = i16 ^ iArr2[16];
                    AFg1jSDK.valueOf ^= iArr2[17];
                    int i17 = AFg1jSDK.AFInAppEventParameterName;
                    int i18 = AFg1jSDK.valueOf;
                    cArr[0] = (char) (i18 >>> 16);
                    cArr[1] = (char) i18;
                    int i19 = AFg1jSDK.values;
                    cArr[2] = (char) (i19 >>> 16);
                    cArr[3] = (char) i19;
                    AFg1jSDK.AFInAppEventParameterName(iArr2);
                    int i20 = AFg1jSDK.AFInAppEventParameterName;
                    cArr2[i20 << 1] = cArr[0];
                    cArr2[(i20 << 1) + 1] = cArr[1];
                    cArr2[(i20 << 1) + 2] = cArr[2];
                    cArr2[(i20 << 1) + 3] = cArr[3];
                    AFg1jSDK.AFInAppEventParameterName = i20 + 2;
                } else {
                    str = new String(cArr2, 0, i10);
                }
            }
        }
        objArr[0] = str;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(8:6|7|8|9|10|11|12|(1:14)(1:15)) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x0075 */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0091  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0094  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private synchronized void valueOf(java.lang.String r6, android.content.pm.PackageManager r7, com.appsflyer.internal.AFe1pSDK r8) {
        /*
            r5 = this;
            monitor-enter(r5)
            com.appsflyer.AppsFlyerProperties r0 = com.appsflyer.AppsFlyerProperties.getInstance()     // Catch:{ all -> 0x00ab }
            java.lang.String r1 = "remote_debug_static_data"
            java.lang.String r2 = r0.getString(r1)     // Catch:{ all -> 0x00ab }
            java.util.Map<java.lang.String, java.lang.Object> r3 = r5.values     // Catch:{ all -> 0x00ab }
            r3.clear()     // Catch:{ all -> 0x00ab }
            if (r2 == 0) goto L_0x0021
            java.util.Map<java.lang.String, java.lang.Object> r6 = r5.values     // Catch:{ all -> 0x0096 }
            org.json.JSONObject r7 = new org.json.JSONObject     // Catch:{ all -> 0x0096 }
            r7.<init>(r2)     // Catch:{ all -> 0x0096 }
            java.util.Map r7 = com.appsflyer.internal.AFa1uSDK.valueOf((org.json.JSONObject) r7)     // Catch:{ all -> 0x0096 }
            r6.putAll(r7)     // Catch:{ all -> 0x0096 }
            goto L_0x0096
        L_0x0021:
            com.appsflyer.internal.AFa1bSDK r2 = com.appsflyer.internal.AFa1bSDK.values()     // Catch:{ all -> 0x00ab }
            java.lang.String r3 = "advertiserId"
            java.lang.String r3 = r0.getString(r3)     // Catch:{ all -> 0x00ab }
            java.lang.String r8 = r8.AFLogger     // Catch:{ all -> 0x00ab }
            java.lang.String r4 = r2.afRDLog     // Catch:{ all -> 0x00ab }
            r5.AFInAppEventType((java.lang.String) r3, (java.lang.String) r8, (java.lang.String) r4)     // Catch:{ all -> 0x00ab }
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ all -> 0x00ab }
            java.lang.String r3 = "6.12.3."
            r8.<init>(r3)     // Catch:{ all -> 0x00ab }
            java.lang.String r3 = com.appsflyer.internal.AFa1bSDK.valueOf     // Catch:{ all -> 0x00ab }
            r8.append(r3)     // Catch:{ all -> 0x00ab }
            java.lang.String r8 = r8.toString()     // Catch:{ all -> 0x00ab }
            com.appsflyer.internal.AFc1ySDK r2 = r2.valueOf()     // Catch:{ all -> 0x00ab }
            com.appsflyer.internal.AFe1pSDK r2 = r2.getLevel()     // Catch:{ all -> 0x00ab }
            java.lang.String r2 = r2.values     // Catch:{ all -> 0x00ab }
            java.lang.String r3 = "KSAppsFlyerId"
            java.lang.String r3 = r0.getString(r3)     // Catch:{ all -> 0x00ab }
            java.lang.String r4 = "uid"
            java.lang.String r4 = r0.getString(r4)     // Catch:{ all -> 0x00ab }
            r5.valueOf(r8, r2, r3, r4)     // Catch:{ all -> 0x00ab }
            r8 = 0
            android.content.pm.PackageInfo r7 = r7.getPackageInfo(r6, r8)     // Catch:{ all -> 0x0075 }
            int r7 = r7.versionCode     // Catch:{ all -> 0x0075 }
            java.lang.String r8 = "channel"
            java.lang.String r8 = r0.getString(r8)     // Catch:{ all -> 0x0075 }
            java.lang.String r2 = "preInstallName"
            java.lang.String r2 = r0.getString(r2)     // Catch:{ all -> 0x0075 }
            java.lang.String r7 = java.lang.String.valueOf(r7)     // Catch:{ all -> 0x0075 }
            r5.AFKeystoreWrapper(r6, r7, r8, r2)     // Catch:{ all -> 0x0075 }
        L_0x0075:
            org.json.JSONObject r6 = new org.json.JSONObject     // Catch:{ all -> 0x00ab }
            java.util.Map<java.lang.String, java.lang.Object> r7 = r5.values     // Catch:{ all -> 0x00ab }
            r6.<init>(r7)     // Catch:{ all -> 0x00ab }
            java.lang.String r6 = r6.toString()     // Catch:{ all -> 0x00ab }
            r0.set((java.lang.String) r1, (java.lang.String) r6)     // Catch:{ all -> 0x00ab }
            int r6 = afRDLog     // Catch:{ all -> 0x00ab }
            int r6 = r6 + 115
            int r7 = r6 % 128
            afErrorLog = r7     // Catch:{ all -> 0x00ab }
            int r6 = r6 % 2
            r7 = 62
            if (r6 != 0) goto L_0x0094
            r6 = 60
            goto L_0x0096
        L_0x0094:
            r6 = 62
        L_0x0096:
            java.util.Map<java.lang.String, java.lang.Object> r6 = r5.values     // Catch:{ all -> 0x00ab }
            java.lang.String r7 = "launch_counter"
            java.lang.String r8 = r5.afInfoLog     // Catch:{ all -> 0x00ab }
            r6.put(r7, r8)     // Catch:{ all -> 0x00ab }
            int r6 = afErrorLog     // Catch:{ all -> 0x00ab }
            int r6 = r6 + 125
            int r7 = r6 % 128
            afRDLog = r7     // Catch:{ all -> 0x00ab }
            int r6 = r6 % 2
            monitor-exit(r5)
            return
        L_0x00ab:
            r6 = move-exception
            monitor-exit(r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFb1vSDK.valueOf(java.lang.String, android.content.pm.PackageManager, com.appsflyer.internal.AFe1pSDK):void");
    }

    public final synchronized void AFInAppEventType() {
        int i10 = afErrorLog + 3;
        afRDLog = i10 % 128;
        if ((i10 % 2 != 0 ? 12 : '+') != 12) {
            this.AFInAppEventParameterName = false;
        } else {
            this.AFInAppEventParameterName = false;
        }
        afRDLog();
    }

    public final void valueOf() {
        int i10 = afRDLog;
        int i11 = i10 + 15;
        afErrorLog = i11 % 128;
        int i12 = i11 % 2;
        this.afDebugLog = false;
        int i13 = i10 + 57;
        afErrorLog = i13 % 128;
        if ((i13 % 2 == 0 ? 'O' : '7') != '7') {
            throw null;
        }
    }
}
