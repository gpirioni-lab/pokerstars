package com.android.billingclient.api;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

final class h implements ThreadFactory {

    /* renamed from: a  reason: collision with root package name */
    private final ThreadFactory f8703a = Executors.defaultThreadFactory();

    /* renamed from: b  reason: collision with root package name */
    private final AtomicInteger f8704b = new AtomicInteger(1);

    h(c cVar) {
    }

    public final Thread newThread(Runnable runnable) {
        Thread newThread = this.f8703a.newThread(runnable);
        int andIncrement = this.f8704b.getAndIncrement();
        newThread.setName("PlayBillingLibrary-" + andIncrement);
        return newThread;
    }
}
