package com.google.firebase.crashlytics.internal.send;

import java.util.concurrent.CountDownLatch;

public final /* synthetic */ class c implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ReportQueue f17821a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CountDownLatch f17822b;

    public /* synthetic */ c(ReportQueue reportQueue, CountDownLatch countDownLatch) {
        this.f17821a = reportQueue;
        this.f17822b = countDownLatch;
    }

    public final void run() {
        this.f17821a.lambda$flushScheduledReportsIfAble$0(this.f17822b);
    }
}
