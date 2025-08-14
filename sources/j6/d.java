package j6;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.a;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import n6.i;

public class d {

    /* renamed from: a  reason: collision with root package name */
    private final AtomicReference<i> f11807a = new AtomicReference<>();

    /* renamed from: b  reason: collision with root package name */
    private final a<i, List<Class<?>>> f11808b = new a<>();

    @Nullable
    public List<Class<?>> a(@NonNull Class<?> cls, @NonNull Class<?> cls2, @NonNull Class<?> cls3) {
        List<Class<?>> list;
        i andSet = this.f11807a.getAndSet((Object) null);
        if (andSet == null) {
            andSet = new i(cls, cls2, cls3);
        } else {
            andSet.a(cls, cls2, cls3);
        }
        synchronized (this.f11808b) {
            list = this.f11808b.get(andSet);
        }
        this.f11807a.set(andSet);
        return list;
    }

    public void b(@NonNull Class<?> cls, @NonNull Class<?> cls2, @NonNull Class<?> cls3, @NonNull List<Class<?>> list) {
        synchronized (this.f11808b) {
            this.f11808b.put(new i(cls, cls2, cls3), list);
        }
    }
}
