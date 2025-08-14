package com.urbanairship.job;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.work.c;
import androidx.work.e;
import androidx.work.g;
import androidx.work.q;
import androidx.work.r;
import androidx.work.z;
import java.util.concurrent.TimeUnit;

class a implements Scheduler {
    a() {
    }

    @NonNull
    private static g a(int i10) {
        if (i10 == 0) {
            return g.REPLACE;
        }
        if (i10 != 1) {
            return g.KEEP;
        }
        return g.APPEND_OR_REPLACE;
    }

    @NonNull
    private static c b(@NonNull JobInfo jobInfo) {
        q qVar;
        c.a aVar = new c.a();
        if (jobInfo.isNetworkAccessRequired()) {
            qVar = q.CONNECTED;
        } else {
            qVar = q.NOT_REQUIRED;
        }
        return aVar.b(qVar).a();
    }

    private static r c(@NonNull JobInfo jobInfo, long j10) {
        e a10 = b.a(jobInfo);
        androidx.work.a aVar = androidx.work.a.EXPONENTIAL;
        long initialBackOffMs = jobInfo.getInitialBackOffMs();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        r.a aVar2 = (r.a) ((r.a) ((r.a) ((r.a) new r.a(AirshipWorker.class).a("airship")).m(a10)).i(aVar, initialBackOffMs, timeUnit)).j(b(jobInfo));
        if (j10 > 0) {
            aVar2.l(j10, timeUnit);
        }
        return (r) aVar2.b();
    }

    public void schedule(@NonNull Context context, @NonNull JobInfo jobInfo, long j10) throws SchedulerException {
        try {
            r c10 = c(jobInfo, j10);
            g a10 = a(jobInfo.getConflictStrategy());
            z.f(context).d(jobInfo.getAirshipComponentName() + ":" + jobInfo.getAction(), a10, c10);
        } catch (Exception e10) {
            throw new SchedulerException("Failed to schedule job", e10);
        }
    }
}
