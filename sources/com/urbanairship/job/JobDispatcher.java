package com.urbanairship.job;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.urbanairship.UALog;
import com.urbanairship.job.JobRunner;
import com.urbanairship.job.RateLimiter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import si.c;
import si.d;

public class JobDispatcher {

    /* renamed from: g  reason: collision with root package name */
    static final long f37409g = TimeUnit.HOURS.toMillis(1);
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: h  reason: collision with root package name */
    private static JobDispatcher f37410h;

    /* renamed from: a  reason: collision with root package name */
    private final Context f37411a;

    /* renamed from: b  reason: collision with root package name */
    private final JobRunner f37412b;

    /* renamed from: c  reason: collision with root package name */
    private final RateLimiter f37413c;

    /* renamed from: d  reason: collision with root package name */
    private final Scheduler f37414d;

    /* renamed from: e  reason: collision with root package name */
    private final List<a> f37415e;

    /* renamed from: f  reason: collision with root package name */
    private final Runnable f37416f;

    private static class a {
        /* access modifiers changed from: private */
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        public final JobInfo f37417a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public final long f37418b;

        a(@NonNull JobInfo jobInfo, long j10) {
            this.f37417a = jobInfo;
            this.f37418b = j10;
        }
    }

    private JobDispatcher(@NonNull Context context) {
        this(context, new a());
    }

    private void c(@NonNull JobInfo jobInfo, long j10) {
        try {
            d();
            this.f37414d.schedule(this.f37411a, jobInfo, j10);
        } catch (SchedulerException e10) {
            UALog.e(e10, "Scheduler failed to schedule jobInfo", new Object[0]);
            synchronized (this.f37415e) {
                this.f37415e.add(new a(jobInfo, j10));
                j();
            }
        }
    }

    private void d() throws SchedulerException {
        synchronized (this.f37415e) {
            Iterator it = new ArrayList(this.f37415e).iterator();
            while (it.hasNext()) {
                a aVar = (a) it.next();
                this.f37414d.schedule(this.f37411a, aVar.f37417a, aVar.f37418b);
                this.f37415e.remove(aVar);
            }
        }
    }

    private long e(@NonNull JobInfo jobInfo) {
        return Math.max(jobInfo.getMinDelayMs(), f(jobInfo));
    }

    private long f(@NonNull JobInfo jobInfo) {
        long j10 = 0;
        for (String status : jobInfo.getRateLimitIds()) {
            RateLimiter.Status status2 = this.f37413c.status(status);
            if (status2 != null && status2.getLimitStatus() == RateLimiter.LimitStatus.OVER) {
                j10 = Math.max(j10, status2.getNextAvailable(TimeUnit.MILLISECONDS));
            }
        }
        return j10;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g() {
        try {
            d();
        } catch (SchedulerException unused) {
            j();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h(JobInfo jobInfo, long j10, androidx.core.util.a aVar, JobResult jobResult) {
        boolean z10;
        boolean z11;
        boolean z12;
        UALog.v("Job finished. Job info: %s, result: %s", jobInfo, jobResult);
        if (jobResult == JobResult.RETRY) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (j10 >= 5) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (jobInfo.getConflictStrategy() == 1) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (!z10 || !z11 || z12) {
            aVar.accept(jobResult);
            return;
        }
        UALog.v("Job retry limit reached. Rescheduling for a later time. Job info: %s", jobInfo);
        c(jobInfo, f37409g);
        aVar.accept(JobResult.FAILURE);
    }

    private void j() {
        Handler handler = new Handler(Looper.getMainLooper());
        handler.removeCallbacks(this.f37416f);
        handler.postDelayed(this.f37416f, 1000);
    }

    @VisibleForTesting
    public static void setInstance(@NonNull JobDispatcher jobDispatcher) {
        synchronized (JobDispatcher.class) {
            f37410h = jobDispatcher;
        }
    }

    @NonNull
    public static JobDispatcher shared(@NonNull Context context) {
        if (f37410h == null) {
            synchronized (JobDispatcher.class) {
                if (f37410h == null) {
                    f37410h = new JobDispatcher(context);
                }
            }
        }
        return f37410h;
    }

    public void dispatch(@NonNull JobInfo jobInfo) {
        c(jobInfo, e(jobInfo));
    }

    /* access modifiers changed from: protected */
    public void i(@NonNull JobInfo jobInfo, long j10, @NonNull androidx.core.util.a<JobResult> aVar) {
        UALog.v("Running job: %s, run attempt: %s", jobInfo, Long.valueOf(j10));
        long f10 = f(jobInfo);
        if (f10 > 0) {
            aVar.accept(JobResult.FAILURE);
            c(jobInfo, f10);
            return;
        }
        for (String track : jobInfo.getRateLimitIds()) {
            this.f37413c.track(track);
        }
        this.f37412b.run(jobInfo, new d(this, jobInfo, j10, aVar));
    }

    public void setRateLimit(@NonNull String str, int i10, long j10, @NonNull TimeUnit timeUnit) {
        this.f37413c.setLimit(str, i10, j10, timeUnit);
    }

    @VisibleForTesting
    public JobDispatcher(@NonNull Context context, @NonNull Scheduler scheduler) {
        this(context, scheduler, new JobRunner.DefaultRunner(), new RateLimiter());
    }

    @VisibleForTesting
    public JobDispatcher(@NonNull Context context, @NonNull Scheduler scheduler, @NonNull JobRunner jobRunner, @NonNull RateLimiter rateLimiter) {
        this.f37415e = new ArrayList();
        this.f37416f = new c(this);
        this.f37411a = context.getApplicationContext();
        this.f37414d = scheduler;
        this.f37412b = jobRunner;
        this.f37413c = rateLimiter;
    }
}
