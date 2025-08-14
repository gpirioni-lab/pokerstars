package com.urbanairship.util;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.j;

public class CachedValue<T> {

    /* renamed from: a  reason: collision with root package name */
    private final Object f38008a;

    /* renamed from: b  reason: collision with root package name */
    private final Clock f38009b;

    /* renamed from: c  reason: collision with root package name */
    private long f38010c;

    /* renamed from: d  reason: collision with root package name */
    private T f38011d;

    public CachedValue() {
        this(Clock.DEFAULT_CLOCK);
    }

    public void expire() {
        synchronized (this.f38008a) {
            this.f38011d = null;
            this.f38010c = 0;
        }
    }

    public void expireIf(j<T> jVar) {
        synchronized (this.f38008a) {
            T t10 = this.f38011d;
            if (t10 != null && jVar.test(t10)) {
                this.f38011d = null;
                this.f38010c = 0;
            }
        }
    }

    @Nullable
    public T get() {
        synchronized (this.f38008a) {
            if (this.f38009b.currentTimeMillis() >= this.f38010c) {
                return null;
            }
            T t10 = this.f38011d;
            return t10;
        }
    }

    public void set(@Nullable T t10, long j10) {
        synchronized (this.f38008a) {
            this.f38011d = t10;
            this.f38010c = j10;
        }
    }

    public CachedValue(@NonNull Clock clock) {
        this.f38008a = new Object();
        this.f38009b = clock;
    }
}
