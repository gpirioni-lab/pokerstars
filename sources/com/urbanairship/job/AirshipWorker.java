package com.urbanairship.job;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.concurrent.futures.c;
import androidx.work.WorkerParameters;
import androidx.work.o;
import com.google.common.util.concurrent.ListenableFuture;
import com.urbanairship.UALog;
import com.urbanairship.json.JsonException;
import java.util.UUID;
import si.b;

public class AirshipWorker extends o {

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f37408a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|(3:5|6|8)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        static {
            /*
                com.urbanairship.job.JobResult[] r0 = com.urbanairship.job.JobResult.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f37408a = r0
                com.urbanairship.job.JobResult r1 = com.urbanairship.job.JobResult.RETRY     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f37408a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.urbanairship.job.JobResult r1 = com.urbanairship.job.JobResult.FAILURE     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f37408a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.urbanairship.job.JobResult r1 = com.urbanairship.job.JobResult.SUCCESS     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.job.AirshipWorker.a.<clinit>():void");
        }
    }

    public AirshipWorker(@NonNull Context context, @NonNull WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void d(c.a aVar, JobResult jobResult) {
        int i10 = a.f37408a[jobResult.ordinal()];
        if (i10 == 1) {
            aVar.c(o.a.b());
        } else if (i10 != 2) {
            if (i10 != 3) {
                return;
            }
            aVar.c(o.a.c());
        }
        aVar.c(o.a.a());
        aVar.c(o.a.c());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object e(c.a aVar) throws Exception {
        JobInfo g10 = g();
        if (g10 == null) {
            return Boolean.valueOf(aVar.c(o.a.a()));
        }
        UUID id2 = getId();
        int runAttemptCount = getRunAttemptCount();
        UALog.v("Running job: %s, work Id: %s run attempt: %s", g10, id2, Integer.valueOf(runAttemptCount));
        JobDispatcher.shared(getApplicationContext()).i(g10, (long) runAttemptCount, new b(aVar));
        return g10;
    }

    @Nullable
    private JobInfo g() {
        try {
            return b.b(getInputData());
        } catch (JsonException e10) {
            UALog.e(e10, "Failed to parse jobInfo.", new Object[0]);
            return null;
        }
    }

    @NonNull
    public ListenableFuture<o.a> startWork() {
        return c.a(new si.a(this));
    }
}
