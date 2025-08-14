package androidx.lifecycle;

import androidx.annotation.NonNull;
import androidx.lifecycle.c;
import androidx.lifecycle.m;

@Deprecated
class ReflectiveGenericLifecycleObserver implements s {

    /* renamed from: a  reason: collision with root package name */
    private final Object f5864a;

    /* renamed from: b  reason: collision with root package name */
    private final c.a f5865b;

    ReflectiveGenericLifecycleObserver(Object obj) {
        this.f5864a = obj;
        this.f5865b = c.f5913c.c(obj.getClass());
    }

    public void k(@NonNull v vVar, @NonNull m.a aVar) {
        this.f5865b.a(vVar, aVar, this.f5864a);
    }
}
