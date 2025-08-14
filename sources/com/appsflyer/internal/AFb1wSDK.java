package com.appsflyer.internal;

import androidx.annotation.Nullable;
import com.appsflyer.AFLogger;

public final class AFb1wSDK implements AFd1vSDK {
    private final AFe1pSDK AFInAppEventParameterName;
    private final Object AFInAppEventType;
    private final AFe1xSDK AFKeystoreWrapper;
    private final AFe1uSDK AFLogger;
    @Nullable
    private AFd1dSDK afDebugLog;
    private final AFd1xSDK afErrorLog;
    private final AFc1oSDK afInfoLog;
    @Nullable
    private AFf1ySDK afRDLog;
    public final AFb1uSDK valueOf;
    private final AFb1gSDK values;

    public AFb1wSDK() {
    }

    public AFb1wSDK(AFe1xSDK aFe1xSDK, AFb1gSDK aFb1gSDK, AFe1pSDK aFe1pSDK, AFb1uSDK aFb1uSDK, AFc1oSDK aFc1oSDK, AFe1uSDK aFe1uSDK, AFd1xSDK aFd1xSDK) {
        this.AFInAppEventType = new Object();
        this.AFKeystoreWrapper = aFe1xSDK;
        this.values = aFb1gSDK;
        this.AFInAppEventParameterName = aFe1pSDK;
        this.valueOf = aFb1uSDK;
        this.afInfoLog = aFc1oSDK;
        this.AFLogger = aFe1uSDK;
        this.afErrorLog = aFd1xSDK;
        aFd1xSDK.AFKeystoreWrapper.add(this);
    }

    private void AFInAppEventParameterName(AFd1dSDK aFd1dSDK, AFe1zSDK aFe1zSDK) {
        synchronized (this.AFInAppEventType) {
            this.afDebugLog = aFd1dSDK;
        }
        if (aFe1zSDK != null) {
            aFe1zSDK.onRemoteConfigUpdateFinished(aFd1dSDK);
        }
    }

    @Nullable
    public final AFf1ySDK AFInAppEventType() {
        AFf1ySDK aFf1ySDK;
        synchronized (this.AFInAppEventType) {
            aFf1ySDK = this.afRDLog;
            this.afRDLog = null;
        }
        return aFf1ySDK;
    }

    public final void AFInAppEventType(AFd1uSDK<?> aFd1uSDK) {
    }

    public final void AFKeystoreWrapper(AFd1uSDK<?> aFd1uSDK, AFc1bSDK aFc1bSDK) {
        if (aFd1uSDK instanceof AFd1cSDK) {
            AFd1cSDK aFd1cSDK = (AFd1cSDK) aFd1uSDK;
            AFd1dSDK aFd1dSDK = aFd1cSDK.afErrorLog;
            if (aFd1dSDK == null) {
                AFLogger.afWarnLog("CFG: update RC returned null result, something went wrong!");
                aFd1dSDK = AFd1dSDK.FAILURE;
            }
            if (aFd1dSDK != AFd1dSDK.USE_CACHED) {
                AFf1ySDK aFf1ySDK = aFd1cSDK.afDebugLog;
                synchronized (this.AFInAppEventType) {
                    this.afRDLog = aFf1ySDK;
                }
            }
            AFInAppEventParameterName(aFd1dSDK, aFd1cSDK.afRDLog);
        }
    }

    public final void valueOf(AFe1zSDK aFe1zSDK) {
        AFd1cSDK aFd1cSDK = new AFd1cSDK(this.AFKeystoreWrapper, this.values, this.AFInAppEventParameterName, this.valueOf, this.afInfoLog, this.AFLogger, "v1", aFe1zSDK);
        AFd1xSDK aFd1xSDK = this.afErrorLog;
        aFd1xSDK.valueOf.execute(new Runnable(aFd1cSDK) {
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

    public final void valueOf(AFd1uSDK<?> aFd1uSDK) {
        if (aFd1uSDK instanceof AFd1cSDK) {
            AFd1cSDK aFd1cSDK = (AFd1cSDK) aFd1uSDK;
            synchronized (this.AFInAppEventType) {
                this.afRDLog = null;
            }
            AFInAppEventParameterName(AFd1dSDK.FAILURE, aFd1cSDK.afRDLog);
        }
    }
}
