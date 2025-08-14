package com.urbanairship.reactive;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public class Subscription {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private Runnable f37807a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f37808b = false;

    protected Subscription() {
    }

    @NonNull
    public static Subscription create(@Nullable Runnable runnable) {
        return new Subscription(runnable);
    }

    @NonNull
    public static Subscription empty() {
        return new Subscription();
    }

    public synchronized void cancel() {
        Runnable runnable = this.f37807a;
        if (runnable != null) {
            runnable.run();
            this.f37807a = null;
        }
        this.f37808b = true;
    }

    public synchronized boolean isCancelled() {
        return this.f37808b;
    }

    protected Subscription(@Nullable Runnable runnable) {
        this.f37807a = runnable;
    }
}
