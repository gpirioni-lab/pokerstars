package com.google.common.util.concurrent;

import java.util.Date;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;

@ElementTypesAreNonnullByDefault
abstract class ForwardingCondition implements Condition {
    ForwardingCondition() {
    }

    public void await() throws InterruptedException {
        delegate().await();
    }

    public long awaitNanos(long j10) throws InterruptedException {
        return delegate().awaitNanos(j10);
    }

    public void awaitUninterruptibly() {
        delegate().awaitUninterruptibly();
    }

    public boolean awaitUntil(Date date) throws InterruptedException {
        return delegate().awaitUntil(date);
    }

    /* access modifiers changed from: package-private */
    public abstract Condition delegate();

    public void signal() {
        delegate().signal();
    }

    public void signalAll() {
        delegate().signalAll();
    }

    public boolean await(long j10, TimeUnit timeUnit) throws InterruptedException {
        return delegate().await(j10, timeUnit);
    }
}
