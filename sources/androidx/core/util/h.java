package androidx.core.util;

import androidx.annotation.NonNull;

public class h<T> extends g<T> {

    /* renamed from: c  reason: collision with root package name */
    private final Object f4682c = new Object();

    public h(int i10) {
        super(i10);
    }

    public boolean a(@NonNull T t10) {
        boolean a10;
        synchronized (this.f4682c) {
            a10 = super.a(t10);
        }
        return a10;
    }

    public T acquire() {
        T acquire;
        synchronized (this.f4682c) {
            acquire = super.acquire();
        }
        return acquire;
    }
}
