package androidx.work.impl.background.systemjob;

import android.annotation.SuppressLint;
import android.app.job.JobInfo;
import android.app.job.JobInfo$TriggerContentUri;
import android.content.ComponentName;
import android.content.Context;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import androidx.work.c;
import androidx.work.p;
import androidx.work.q;

@RequiresApi
@SuppressLint({"ClassVerificationFailure"})
class j {

    /* renamed from: b  reason: collision with root package name */
    private static final String f7475b = p.i("SystemJobInfoConverter");

    /* renamed from: a  reason: collision with root package name */
    private final ComponentName f7476a;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f7477a;

        /* JADX WARNING: Can't wrap try/catch for region: R(12:0|1|2|3|4|5|6|7|8|9|10|12) */
        /* JADX WARNING: Code restructure failed: missing block: B:13:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                androidx.work.q[] r0 = androidx.work.q.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f7477a = r0
                androidx.work.q r1 = androidx.work.q.NOT_REQUIRED     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f7477a     // Catch:{ NoSuchFieldError -> 0x001d }
                androidx.work.q r1 = androidx.work.q.CONNECTED     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f7477a     // Catch:{ NoSuchFieldError -> 0x0028 }
                androidx.work.q r1 = androidx.work.q.UNMETERED     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f7477a     // Catch:{ NoSuchFieldError -> 0x0033 }
                androidx.work.q r1 = androidx.work.q.NOT_ROAMING     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f7477a     // Catch:{ NoSuchFieldError -> 0x003e }
                androidx.work.q r1 = androidx.work.q.METERED     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.work.impl.background.systemjob.j.a.<clinit>():void");
        }
    }

    @VisibleForTesting
    j(@NonNull Context context) {
        this.f7476a = new ComponentName(context.getApplicationContext(), SystemJobService.class);
    }

    @RequiresApi
    private static JobInfo$TriggerContentUri b(c.C0109c cVar) {
        return new JobInfo$TriggerContentUri(cVar.a(), cVar.b() ? 1 : 0);
    }

    static int c(q qVar) {
        int i10 = a.f7477a[qVar.ordinal()];
        if (i10 == 1) {
            return 0;
        }
        if (i10 == 2) {
            return 1;
        }
        if (i10 == 3) {
            return 2;
        }
        if (i10 != 4) {
            if (i10 == 5 && Build.VERSION.SDK_INT >= 26) {
                return 4;
            }
        } else if (Build.VERSION.SDK_INT >= 24) {
            return 3;
        }
        p e10 = p.e();
        String str = f7475b;
        e10.a(str, "API version too low. Cannot convert network type value " + qVar);
        return 1;
    }

    static void d(@NonNull JobInfo.Builder builder, @NonNull q qVar) {
        if (Build.VERSION.SDK_INT < 30 || qVar != q.TEMPORARILY_UNMETERED) {
            builder.setRequiredNetworkType(c(qVar));
        } else {
            JobInfo.Builder unused = builder.setRequiredNetwork(new NetworkRequest.Builder().addCapability(25).build());
        }
    }

    /* access modifiers changed from: package-private */
    public JobInfo a(androidx.work.impl.model.a aVar, int i10) {
        boolean z10;
        int i11;
        c cVar = aVar.f7618j;
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("EXTRA_WORK_SPEC_ID", aVar.f7609a);
        persistableBundle.putInt("EXTRA_WORK_SPEC_GENERATION", aVar.f());
        persistableBundle.putBoolean("EXTRA_IS_PERIODIC", aVar.j());
        JobInfo.Builder extras = new JobInfo.Builder(i10, this.f7476a).setRequiresCharging(cVar.g()).setRequiresDeviceIdle(cVar.h()).setExtras(persistableBundle);
        d(extras, cVar.d());
        boolean z11 = false;
        if (!cVar.h()) {
            if (aVar.f7620l == androidx.work.a.LINEAR) {
                i11 = 0;
            } else {
                i11 = 1;
            }
            extras.setBackoffCriteria(aVar.f7621m, i11);
        }
        long max = Math.max(aVar.c() - System.currentTimeMillis(), 0);
        int i12 = Build.VERSION.SDK_INT;
        if (i12 <= 28) {
            extras.setMinimumLatency(max);
        } else if (max > 0) {
            extras.setMinimumLatency(max);
        } else if (!aVar.f7625q) {
            JobInfo.Builder unused = extras.setImportantWhileForeground(true);
        }
        if (i12 >= 24 && cVar.e()) {
            for (c.C0109c b10 : cVar.c()) {
                JobInfo.Builder unused2 = extras.addTriggerContentUri(b(b10));
            }
            JobInfo.Builder unused3 = extras.setTriggerContentUpdateDelay(cVar.b());
            JobInfo.Builder unused4 = extras.setTriggerContentMaxDelay(cVar.a());
        }
        extras.setPersisted(false);
        int i13 = Build.VERSION.SDK_INT;
        if (i13 >= 26) {
            JobInfo.Builder unused5 = extras.setRequiresBatteryNotLow(cVar.f());
            JobInfo.Builder unused6 = extras.setRequiresStorageNotLow(cVar.i());
        }
        if (aVar.f7619k > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (max > 0) {
            z11 = true;
        }
        if (i13 >= 31 && aVar.f7625q && !z10 && !z11) {
            JobInfo.Builder unused7 = extras.setExpedited(true);
        }
        return extras.build();
    }
}
