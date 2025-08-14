package com.google.common.util.concurrent;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.collect.ForwardingDeque;
import java.util.Collection;
import java.util.concurrent.BlockingDeque;
import java.util.concurrent.TimeUnit;

@ElementTypesAreNonnullByDefault
@GwtIncompatible
public abstract class ForwardingBlockingDeque<E> extends ForwardingDeque<E> implements BlockingDeque<E> {
    protected ForwardingBlockingDeque() {
    }

    /* access modifiers changed from: protected */
    public abstract BlockingDeque<E> delegate();

    public int drainTo(Collection<? super E> collection) {
        return delegate().drainTo(collection);
    }

    public boolean offer(E e10, long j10, TimeUnit timeUnit) throws InterruptedException {
        return delegate().offer(e10, j10, timeUnit);
    }

    public boolean offerFirst(E e10, long j10, TimeUnit timeUnit) throws InterruptedException {
        return delegate().offerFirst(e10, j10, timeUnit);
    }

    public boolean offerLast(E e10, long j10, TimeUnit timeUnit) throws InterruptedException {
        return delegate().offerLast(e10, j10, timeUnit);
    }

    public E poll(long j10, TimeUnit timeUnit) throws InterruptedException {
        return delegate().poll(j10, timeUnit);
    }

    public E pollFirst(long j10, TimeUnit timeUnit) throws InterruptedException {
        return delegate().pollFirst(j10, timeUnit);
    }

    public E pollLast(long j10, TimeUnit timeUnit) throws InterruptedException {
        return delegate().pollLast(j10, timeUnit);
    }

    public void put(E e10) throws InterruptedException {
        delegate().put(e10);
    }

    public void putFirst(E e10) throws InterruptedException {
        delegate().putFirst(e10);
    }

    public void putLast(E e10) throws InterruptedException {
        delegate().putLast(e10);
    }

    public int remainingCapacity() {
        return delegate().remainingCapacity();
    }

    public E take() throws InterruptedException {
        return delegate().take();
    }

    public E takeFirst() throws InterruptedException {
        return delegate().takeFirst();
    }

    public E takeLast() throws InterruptedException {
        return delegate().takeLast();
    }

    public int drainTo(Collection<? super E> collection, int i10) {
        return delegate().drainTo(collection, i10);
    }
}
