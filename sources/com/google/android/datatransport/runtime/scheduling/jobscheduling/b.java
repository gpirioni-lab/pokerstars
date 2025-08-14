package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobParameters;

public final /* synthetic */ class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ JobInfoSchedulerService f10671a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ JobParameters f10672b;

    public /* synthetic */ b(JobInfoSchedulerService jobInfoSchedulerService, JobParameters jobParameters) {
        this.f10671a = jobInfoSchedulerService;
        this.f10672b = jobParameters;
    }

    public final void run() {
        this.f10671a.lambda$onStartJob$0(this.f10672b);
    }
}
