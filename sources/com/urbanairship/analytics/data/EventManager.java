package com.urbanairship.analytics.data;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.pokerstars.mpsrv.impl.SrvAppDelegateImpl;
import com.urbanairship.PreferenceDataStore;
import com.urbanairship.UALog;
import com.urbanairship.analytics.Analytics;
import com.urbanairship.analytics.Event;
import com.urbanairship.app.ActivityMonitor;
import com.urbanairship.app.GlobalActivityMonitor;
import com.urbanairship.config.AirshipRuntimeConfig;
import com.urbanairship.job.JobDispatcher;
import com.urbanairship.job.JobInfo;
import com.urbanairship.json.JsonException;
import com.urbanairship.remotedata.RemoteData;
import java.util.concurrent.TimeUnit;

public class EventManager {
    @NonNull
    public static final String ACTION_SEND = "ACTION_SEND";

    /* renamed from: a  reason: collision with root package name */
    private final PreferenceDataStore f36517a;

    /* renamed from: b  reason: collision with root package name */
    private final JobDispatcher f36518b;

    /* renamed from: c  reason: collision with root package name */
    private final ActivityMonitor f36519c;

    /* renamed from: d  reason: collision with root package name */
    private final EventDao f36520d;

    /* renamed from: e  reason: collision with root package name */
    private final EventApiClient f36521e;

    /* renamed from: f  reason: collision with root package name */
    private final AirshipRuntimeConfig f36522f;

    /* renamed from: g  reason: collision with root package name */
    private final Object f36523g;

    /* renamed from: h  reason: collision with root package name */
    private final Object f36524h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f36525i;

    public EventManager(@NonNull Context context, @NonNull PreferenceDataStore preferenceDataStore, @NonNull AirshipRuntimeConfig airshipRuntimeConfig) {
        this(preferenceDataStore, airshipRuntimeConfig, JobDispatcher.shared(context), GlobalActivityMonitor.shared(context), AnalyticsDatabase.createDatabase(context, airshipRuntimeConfig).getEventDao(), new EventApiClient(airshipRuntimeConfig));
    }

    private long a() {
        return Math.max((this.f36517a.getLong("com.urbanairship.analytics.LAST_SEND", 0) + ((long) this.f36517a.getInt("com.urbanairship.analytics.MIN_BATCH_INTERVAL", SrvAppDelegateImpl.MILLIS_IN_MINUTE))) - System.currentTimeMillis(), 0);
    }

    public void addEvent(@NonNull Event event, @NonNull String str) {
        try {
            EventEntity create = EventEntity.create(event, str);
            synchronized (this.f36523g) {
                this.f36520d.insert(create);
                this.f36520d.trimDatabase(this.f36517a.getInt("com.urbanairship.analytics.MAX_TOTAL_DB_SIZE", 5242880));
            }
            int priority = event.getPriority();
            if (priority == 1) {
                scheduleEventUpload(Math.max(a(), RemoteData.DEFAULT_FOREGROUND_REFRESH_INTERVAL_MS), TimeUnit.MILLISECONDS);
            } else if (priority == 2) {
                scheduleEventUpload(0, TimeUnit.MILLISECONDS);
            } else if (this.f36519c.isAppForegrounded()) {
                scheduleEventUpload(Math.max(a(), 30000), TimeUnit.MILLISECONDS);
            } else {
                scheduleEventUpload(Math.max(Math.max(this.f36522f.getConfigOptions().backgroundReportingIntervalMS - (System.currentTimeMillis() - this.f36517a.getLong("com.urbanairship.analytics.LAST_SEND", 0)), a()), 30000), TimeUnit.MILLISECONDS);
            }
        } catch (JsonException e10) {
            UALog.e(e10, "Analytics - Invalid event: %s", event);
        }
    }

    public void deleteEvents() {
        synchronized (this.f36523g) {
            this.f36520d.deleteAll();
        }
    }

    public void scheduleEventUpload(long j10, @NonNull TimeUnit timeUnit) {
        int i10;
        long millis = timeUnit.toMillis(j10);
        UALog.v("Requesting to schedule event upload with delay %s ms.", Long.valueOf(millis));
        synchronized (this.f36524h) {
            if (this.f36525i) {
                long max = Math.max(System.currentTimeMillis() - this.f36517a.getLong("com.urbanairship.analytics.SCHEDULED_SEND_TIME", 0), 0);
                if (max < millis) {
                    UALog.v("Event upload already scheduled for an earlier time.", new Object[0]);
                    millis = max;
                    i10 = 2;
                    UALog.v("Scheduling upload in %s ms.", Long.valueOf(millis));
                    this.f36518b.dispatch(JobInfo.newBuilder().setAction(ACTION_SEND).setNetworkAccessRequired(true).setAirshipComponent(Analytics.class).setMinDelay(millis, TimeUnit.MILLISECONDS).setConflictStrategy(i10).build());
                    this.f36517a.put("com.urbanairship.analytics.SCHEDULED_SEND_TIME", System.currentTimeMillis() + millis);
                    this.f36525i = true;
                }
            }
            i10 = 0;
            UALog.v("Scheduling upload in %s ms.", Long.valueOf(millis));
            this.f36518b.dispatch(JobInfo.newBuilder().setAction(ACTION_SEND).setNetworkAccessRequired(true).setAirshipComponent(Analytics.class).setMinDelay(millis, TimeUnit.MILLISECONDS).setConflictStrategy(i10).build());
            this.f36517a.put("com.urbanairship.analytics.SCHEDULED_SEND_TIME", System.currentTimeMillis() + millis);
            this.f36525i = true;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x004f, code lost:
        if (r4.isEmpty() == false) goto L_0x0059;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0051, code lost:
        com.urbanairship.UALog.v("No analytics events to send.", new java.lang.Object[0]);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0058, code lost:
        return false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0059, code lost:
        r0 = new java.util.ArrayList(r4.size());
        r5 = r4.iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x006a, code lost:
        if (r5.hasNext() == false) goto L_0x0078;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x006c, code lost:
        r0.add(r5.next().data);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:?, code lost:
        r10 = r9.f36521e.c(r10, r0, r11);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0082, code lost:
        if (r10.isSuccessful() != false) goto L_0x008c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0084, code lost:
        com.urbanairship.UALog.d("Analytic upload failed.", new java.lang.Object[0]);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x008b, code lost:
        return false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x008c, code lost:
        com.urbanairship.UALog.d("Analytic events uploaded.", new java.lang.Object[0]);
        r11 = r9.f36523g;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0095, code lost:
        monitor-enter(r11);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:?, code lost:
        r9.f36520d.deleteBatch(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x009b, code lost:
        monitor-exit(r11);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:?, code lost:
        r9.f36517a.put("com.urbanairship.analytics.MAX_TOTAL_DB_SIZE", r10.getResult().b());
        r9.f36517a.put("com.urbanairship.analytics.MAX_BATCH_SIZE", r10.getResult().a());
        r9.f36517a.put("com.urbanairship.analytics.MIN_BATCH_INTERVAL", r10.getResult().c());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x00d4, code lost:
        if ((r2 - r4.size()) <= 0) goto L_0x00dd;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00d6, code lost:
        scheduleEventUpload(1000, java.util.concurrent.TimeUnit.MILLISECONDS);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x00dd, code lost:
        return true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x00e1, code lost:
        r10 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x00e2, code lost:
        com.urbanairship.UALog.e(r10, "EventManager - Failed to upload events", new java.lang.Object[0]);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x00e9, code lost:
        return false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean uploadEvents(@androidx.annotation.NonNull java.lang.String r10, @androidx.annotation.NonNull java.util.Map<java.lang.String, java.lang.String> r11) {
        /*
            r9 = this;
            java.lang.Object r0 = r9.f36524h
            monitor-enter(r0)
            r1 = 0
            r9.f36525i = r1     // Catch:{ all -> 0x00f6 }
            com.urbanairship.PreferenceDataStore r2 = r9.f36517a     // Catch:{ all -> 0x00f6 }
            java.lang.String r3 = "com.urbanairship.analytics.LAST_SEND"
            long r4 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x00f6 }
            r2.put((java.lang.String) r3, (long) r4)     // Catch:{ all -> 0x00f6 }
            monitor-exit(r0)     // Catch:{ all -> 0x00f6 }
            java.lang.Object r0 = r9.f36523g     // Catch:{ SQLiteException -> 0x00ed }
            monitor-enter(r0)     // Catch:{ SQLiteException -> 0x00ed }
            com.urbanairship.analytics.data.EventDao r2 = r9.f36520d     // Catch:{ all -> 0x00ea }
            int r2 = r2.count()     // Catch:{ all -> 0x00ea }
            r3 = 1
            if (r2 > 0) goto L_0x0027
            java.lang.String r10 = "No events to send."
            java.lang.Object[] r11 = new java.lang.Object[r1]     // Catch:{ all -> 0x00ea }
            com.urbanairship.UALog.d((java.lang.String) r10, (java.lang.Object[]) r11)     // Catch:{ all -> 0x00ea }
            monitor-exit(r0)     // Catch:{ all -> 0x00ea }
            return r3
        L_0x0027:
            com.urbanairship.analytics.data.EventDao r4 = r9.f36520d     // Catch:{ all -> 0x00ea }
            int r4 = r4.databaseSize()     // Catch:{ all -> 0x00ea }
            int r4 = r4 / r2
            int r4 = java.lang.Math.max(r3, r4)     // Catch:{ all -> 0x00ea }
            r5 = 500(0x1f4, float:7.0E-43)
            com.urbanairship.PreferenceDataStore r6 = r9.f36517a     // Catch:{ all -> 0x00ea }
            java.lang.String r7 = "com.urbanairship.analytics.MAX_BATCH_SIZE"
            r8 = 512000(0x7d000, float:7.17465E-40)
            int r6 = r6.getInt(r7, r8)     // Catch:{ all -> 0x00ea }
            int r6 = r6 / r4
            int r4 = java.lang.Math.min(r5, r6)     // Catch:{ all -> 0x00ea }
            com.urbanairship.analytics.data.EventDao r5 = r9.f36520d     // Catch:{ all -> 0x00ea }
            java.util.List r4 = r5.getBatch(r4)     // Catch:{ all -> 0x00ea }
            monitor-exit(r0)     // Catch:{ all -> 0x00ea }
            boolean r0 = r4.isEmpty()
            if (r0 == 0) goto L_0x0059
            java.lang.String r10 = "No analytics events to send."
            java.lang.Object[] r11 = new java.lang.Object[r1]
            com.urbanairship.UALog.v((java.lang.String) r10, (java.lang.Object[]) r11)
            return r1
        L_0x0059:
            java.util.ArrayList r0 = new java.util.ArrayList
            int r5 = r4.size()
            r0.<init>(r5)
            java.util.Iterator r5 = r4.iterator()
        L_0x0066:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L_0x0078
            java.lang.Object r6 = r5.next()
            com.urbanairship.analytics.data.EventEntity$EventIdAndData r6 = (com.urbanairship.analytics.data.EventEntity.EventIdAndData) r6
            com.urbanairship.json.JsonValue r6 = r6.data
            r0.add(r6)
            goto L_0x0066
        L_0x0078:
            com.urbanairship.analytics.data.EventApiClient r5 = r9.f36521e     // Catch:{ RequestException -> 0x00e1 }
            com.urbanairship.http.Response r10 = r5.c(r10, r0, r11)     // Catch:{ RequestException -> 0x00e1 }
            boolean r11 = r10.isSuccessful()     // Catch:{ RequestException -> 0x00e1 }
            if (r11 != 0) goto L_0x008c
            java.lang.String r10 = "Analytic upload failed."
            java.lang.Object[] r11 = new java.lang.Object[r1]     // Catch:{ RequestException -> 0x00e1 }
            com.urbanairship.UALog.d((java.lang.String) r10, (java.lang.Object[]) r11)     // Catch:{ RequestException -> 0x00e1 }
            return r1
        L_0x008c:
            java.lang.String r11 = "Analytic events uploaded."
            java.lang.Object[] r0 = new java.lang.Object[r1]     // Catch:{ RequestException -> 0x00e1 }
            com.urbanairship.UALog.d((java.lang.String) r11, (java.lang.Object[]) r0)     // Catch:{ RequestException -> 0x00e1 }
            java.lang.Object r11 = r9.f36523g     // Catch:{ RequestException -> 0x00e1 }
            monitor-enter(r11)     // Catch:{ RequestException -> 0x00e1 }
            com.urbanairship.analytics.data.EventDao r0 = r9.f36520d     // Catch:{ all -> 0x00de }
            r0.deleteBatch(r4)     // Catch:{ all -> 0x00de }
            monitor-exit(r11)     // Catch:{ all -> 0x00de }
            com.urbanairship.PreferenceDataStore r11 = r9.f36517a     // Catch:{ RequestException -> 0x00e1 }
            java.lang.String r0 = "com.urbanairship.analytics.MAX_TOTAL_DB_SIZE"
            java.lang.Object r5 = r10.getResult()     // Catch:{ RequestException -> 0x00e1 }
            com.urbanairship.analytics.data.a r5 = (com.urbanairship.analytics.data.a) r5     // Catch:{ RequestException -> 0x00e1 }
            int r5 = r5.b()     // Catch:{ RequestException -> 0x00e1 }
            r11.put((java.lang.String) r0, (int) r5)     // Catch:{ RequestException -> 0x00e1 }
            com.urbanairship.PreferenceDataStore r11 = r9.f36517a     // Catch:{ RequestException -> 0x00e1 }
            java.lang.String r0 = "com.urbanairship.analytics.MAX_BATCH_SIZE"
            java.lang.Object r5 = r10.getResult()     // Catch:{ RequestException -> 0x00e1 }
            com.urbanairship.analytics.data.a r5 = (com.urbanairship.analytics.data.a) r5     // Catch:{ RequestException -> 0x00e1 }
            int r5 = r5.a()     // Catch:{ RequestException -> 0x00e1 }
            r11.put((java.lang.String) r0, (int) r5)     // Catch:{ RequestException -> 0x00e1 }
            com.urbanairship.PreferenceDataStore r11 = r9.f36517a     // Catch:{ RequestException -> 0x00e1 }
            java.lang.String r0 = "com.urbanairship.analytics.MIN_BATCH_INTERVAL"
            java.lang.Object r10 = r10.getResult()     // Catch:{ RequestException -> 0x00e1 }
            com.urbanairship.analytics.data.a r10 = (com.urbanairship.analytics.data.a) r10     // Catch:{ RequestException -> 0x00e1 }
            int r10 = r10.c()     // Catch:{ RequestException -> 0x00e1 }
            r11.put((java.lang.String) r0, (int) r10)     // Catch:{ RequestException -> 0x00e1 }
            int r10 = r4.size()     // Catch:{ RequestException -> 0x00e1 }
            int r2 = r2 - r10
            if (r2 <= 0) goto L_0x00dd
            r10 = 1000(0x3e8, double:4.94E-321)
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch:{ RequestException -> 0x00e1 }
            r9.scheduleEventUpload(r10, r0)     // Catch:{ RequestException -> 0x00e1 }
        L_0x00dd:
            return r3
        L_0x00de:
            r10 = move-exception
            monitor-exit(r11)     // Catch:{ all -> 0x00de }
            throw r10     // Catch:{ RequestException -> 0x00e1 }
        L_0x00e1:
            r10 = move-exception
            java.lang.String r11 = "EventManager - Failed to upload events"
            java.lang.Object[] r0 = new java.lang.Object[r1]
            com.urbanairship.UALog.e(r10, r11, r0)
            return r1
        L_0x00ea:
            r10 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x00ea }
            throw r10     // Catch:{ SQLiteException -> 0x00ed }
        L_0x00ed:
            r10 = move-exception
            java.lang.String r11 = "EventManager - Failed to query batched events"
            java.lang.Object[] r0 = new java.lang.Object[r1]
            com.urbanairship.UALog.e(r10, r11, r0)
            return r1
        L_0x00f6:
            r10 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x00f6 }
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.analytics.data.EventManager.uploadEvents(java.lang.String, java.util.Map):boolean");
    }

    @VisibleForTesting
    EventManager(@NonNull PreferenceDataStore preferenceDataStore, @NonNull AirshipRuntimeConfig airshipRuntimeConfig, @NonNull JobDispatcher jobDispatcher, @NonNull ActivityMonitor activityMonitor, @NonNull EventDao eventDao, @NonNull EventApiClient eventApiClient) {
        this.f36523g = new Object();
        this.f36524h = new Object();
        this.f36517a = preferenceDataStore;
        this.f36522f = airshipRuntimeConfig;
        this.f36518b = jobDispatcher;
        this.f36519c = activityMonitor;
        this.f36520d = eventDao;
        this.f36521e = eventApiClient;
    }
}
