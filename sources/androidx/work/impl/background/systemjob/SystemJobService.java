package androidx.work.impl.background.systemjob;

import android.app.Application;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.net.Network;
import android.net.Uri;
import android.os.PersistableBundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.work.impl.e;
import androidx.work.impl.e0;
import androidx.work.impl.v;
import androidx.work.impl.w;
import androidx.work.p;
import java.util.HashMap;
import java.util.Map;
import r3.l;

@RequiresApi
public class SystemJobService extends JobService implements e {

    /* renamed from: d  reason: collision with root package name */
    private static final String f7471d = p.i("SystemJobService");

    /* renamed from: a  reason: collision with root package name */
    private e0 f7472a;

    /* renamed from: b  reason: collision with root package name */
    private final Map<l, JobParameters> f7473b = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    private final w f7474c = new w();

    @RequiresApi
    static class a {
        static String[] a(JobParameters jobParameters) {
            return jobParameters.getTriggeredContentAuthorities();
        }

        static Uri[] b(JobParameters jobParameters) {
            return jobParameters.getTriggeredContentUris();
        }
    }

    @RequiresApi
    static class b {
        static Network a(JobParameters jobParameters) {
            return jobParameters.getNetwork();
        }
    }

    @Nullable
    private static l a(@NonNull JobParameters jobParameters) {
        try {
            PersistableBundle extras = jobParameters.getExtras();
            if (extras == null || !extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return new l(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION"));
        } catch (NullPointerException unused) {
            return null;
        }
    }

    public void d(@NonNull l lVar, boolean z10) {
        JobParameters remove;
        p e10 = p.e();
        String str = f7471d;
        e10.a(str, lVar.b() + " executed on JobScheduler");
        synchronized (this.f7473b) {
            remove = this.f7473b.remove(lVar);
        }
        this.f7474c.b(lVar);
        if (remove != null) {
            jobFinished(remove, z10);
        }
    }

    public void onCreate() {
        super.onCreate();
        try {
            e0 m10 = e0.m(getApplicationContext());
            this.f7472a = m10;
            m10.o().g(this);
        } catch (IllegalStateException unused) {
            if (Application.class.equals(getApplication().getClass())) {
                p.e().k(f7471d, "Could not find WorkManager instance; this may be because an auto-backup is in progress. Ignoring JobScheduler commands for now. Please make sure that you are initializing WorkManager if you have manually disabled WorkManagerInitializer.");
                return;
            }
            throw new IllegalStateException("WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().");
        }
    }

    public void onDestroy() {
        super.onDestroy();
        e0 e0Var = this.f7472a;
        if (e0Var != null) {
            e0Var.o().n(this);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x006e, code lost:
        r2 = null;
        r3 = android.os.Build.VERSION.SDK_INT;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0073, code lost:
        if (r3 < 24) goto L_0x00a4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0075, code lost:
        r2 = new androidx.work.WorkerParameters.a();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x007e, code lost:
        if (androidx.work.impl.background.systemjob.SystemJobService.a.b(r8) == null) goto L_0x008a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0080, code lost:
        r2.f7336b = java.util.Arrays.asList(androidx.work.impl.background.systemjob.SystemJobService.a.b(r8));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x008e, code lost:
        if (androidx.work.impl.background.systemjob.SystemJobService.a.a(r8) == null) goto L_0x009a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0090, code lost:
        r2.f7335a = java.util.Arrays.asList(androidx.work.impl.background.systemjob.SystemJobService.a.a(r8));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x009c, code lost:
        if (r3 < 28) goto L_0x00a4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x009e, code lost:
        r2.f7337c = androidx.work.impl.background.systemjob.SystemJobService.b.a(r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x00a4, code lost:
        r7.f7472a.y(r7.f7474c.e(r0), r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x00af, code lost:
        return true;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean onStartJob(@androidx.annotation.NonNull android.app.job.JobParameters r8) {
        /*
            r7 = this;
            androidx.work.impl.e0 r0 = r7.f7472a
            r1 = 1
            r2 = 0
            if (r0 != 0) goto L_0x0015
            androidx.work.p r0 = androidx.work.p.e()
            java.lang.String r3 = f7471d
            java.lang.String r4 = "WorkManager is not initialized; requesting retry."
            r0.a(r3, r4)
            r7.jobFinished(r8, r1)
            return r2
        L_0x0015:
            r3.l r0 = a(r8)
            if (r0 != 0) goto L_0x0027
            androidx.work.p r8 = androidx.work.p.e()
            java.lang.String r0 = f7471d
            java.lang.String r1 = "WorkSpec id not found!"
            r8.c(r0, r1)
            return r2
        L_0x0027:
            java.util.Map<r3.l, android.app.job.JobParameters> r3 = r7.f7473b
            monitor-enter(r3)
            java.util.Map<r3.l, android.app.job.JobParameters> r4 = r7.f7473b     // Catch:{ all -> 0x00b0 }
            boolean r4 = r4.containsKey(r0)     // Catch:{ all -> 0x00b0 }
            if (r4 == 0) goto L_0x004e
            androidx.work.p r8 = androidx.work.p.e()     // Catch:{ all -> 0x00b0 }
            java.lang.String r1 = f7471d     // Catch:{ all -> 0x00b0 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x00b0 }
            r4.<init>()     // Catch:{ all -> 0x00b0 }
            java.lang.String r5 = "Job is already being executed by SystemJobService: "
            r4.append(r5)     // Catch:{ all -> 0x00b0 }
            r4.append(r0)     // Catch:{ all -> 0x00b0 }
            java.lang.String r0 = r4.toString()     // Catch:{ all -> 0x00b0 }
            r8.a(r1, r0)     // Catch:{ all -> 0x00b0 }
            monitor-exit(r3)     // Catch:{ all -> 0x00b0 }
            return r2
        L_0x004e:
            androidx.work.p r2 = androidx.work.p.e()     // Catch:{ all -> 0x00b0 }
            java.lang.String r4 = f7471d     // Catch:{ all -> 0x00b0 }
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ all -> 0x00b0 }
            r5.<init>()     // Catch:{ all -> 0x00b0 }
            java.lang.String r6 = "onStartJob for "
            r5.append(r6)     // Catch:{ all -> 0x00b0 }
            r5.append(r0)     // Catch:{ all -> 0x00b0 }
            java.lang.String r5 = r5.toString()     // Catch:{ all -> 0x00b0 }
            r2.a(r4, r5)     // Catch:{ all -> 0x00b0 }
            java.util.Map<r3.l, android.app.job.JobParameters> r2 = r7.f7473b     // Catch:{ all -> 0x00b0 }
            r2.put(r0, r8)     // Catch:{ all -> 0x00b0 }
            monitor-exit(r3)     // Catch:{ all -> 0x00b0 }
            r2 = 0
            int r3 = android.os.Build.VERSION.SDK_INT
            r4 = 24
            if (r3 < r4) goto L_0x00a4
            androidx.work.WorkerParameters$a r2 = new androidx.work.WorkerParameters$a
            r2.<init>()
            android.net.Uri[] r4 = androidx.work.impl.background.systemjob.SystemJobService.a.b(r8)
            if (r4 == 0) goto L_0x008a
            android.net.Uri[] r4 = androidx.work.impl.background.systemjob.SystemJobService.a.b(r8)
            java.util.List r4 = java.util.Arrays.asList(r4)
            r2.f7336b = r4
        L_0x008a:
            java.lang.String[] r4 = androidx.work.impl.background.systemjob.SystemJobService.a.a(r8)
            if (r4 == 0) goto L_0x009a
            java.lang.String[] r4 = androidx.work.impl.background.systemjob.SystemJobService.a.a(r8)
            java.util.List r4 = java.util.Arrays.asList(r4)
            r2.f7335a = r4
        L_0x009a:
            r4 = 28
            if (r3 < r4) goto L_0x00a4
            android.net.Network r8 = androidx.work.impl.background.systemjob.SystemJobService.b.a(r8)
            r2.f7337c = r8
        L_0x00a4:
            androidx.work.impl.e0 r8 = r7.f7472a
            androidx.work.impl.w r3 = r7.f7474c
            androidx.work.impl.v r0 = r3.e(r0)
            r8.y(r0, r2)
            return r1
        L_0x00b0:
            r8 = move-exception
            monitor-exit(r3)     // Catch:{ all -> 0x00b0 }
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.work.impl.background.systemjob.SystemJobService.onStartJob(android.app.job.JobParameters):boolean");
    }

    public boolean onStopJob(@NonNull JobParameters jobParameters) {
        if (this.f7472a == null) {
            p.e().a(f7471d, "WorkManager is not initialized; requesting retry.");
            return true;
        }
        l a10 = a(jobParameters);
        if (a10 == null) {
            p.e().c(f7471d, "WorkSpec id not found!");
            return false;
        }
        p e10 = p.e();
        String str = f7471d;
        e10.a(str, "onStopJob for " + a10);
        synchronized (this.f7473b) {
            this.f7473b.remove(a10);
        }
        v b10 = this.f7474c.b(a10);
        if (b10 != null) {
            this.f7472a.A(b10);
        }
        return !this.f7472a.o().j(a10.b());
    }
}
