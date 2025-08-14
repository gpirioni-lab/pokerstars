package j6;

import androidx.annotation.Nullable;
import androidx.collection.a;
import androidx.core.util.f;
import g6.g;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import u5.i;
import u5.t;

public class c {

    /* renamed from: c  reason: collision with root package name */
    private static final t<?, ?, ?> f11804c = new t(Object.class, Object.class, Object.class, Collections.singletonList(new i(Object.class, Object.class, Object.class, Collections.emptyList(), new g(), (f<List<Throwable>>) null)), (f<List<Throwable>>) null);

    /* renamed from: a  reason: collision with root package name */
    private final a<n6.i, t<?, ?, ?>> f11805a = new a<>();

    /* renamed from: b  reason: collision with root package name */
    private final AtomicReference<n6.i> f11806b = new AtomicReference<>();

    private n6.i b(Class<?> cls, Class<?> cls2, Class<?> cls3) {
        n6.i andSet = this.f11806b.getAndSet((Object) null);
        if (andSet == null) {
            andSet = new n6.i();
        }
        andSet.a(cls, cls2, cls3);
        return andSet;
    }

    @Nullable
    public <Data, TResource, Transcode> t<Data, TResource, Transcode> a(Class<Data> cls, Class<TResource> cls2, Class<Transcode> cls3) {
        t<Data, TResource, Transcode> tVar;
        n6.i b10 = b(cls, cls2, cls3);
        synchronized (this.f11805a) {
            tVar = this.f11805a.get(b10);
        }
        this.f11806b.set(b10);
        return tVar;
    }

    public boolean c(@Nullable t<?, ?, ?> tVar) {
        return f11804c.equals(tVar);
    }

    public void d(Class<?> cls, Class<?> cls2, Class<?> cls3, @Nullable t<?, ?, ?> tVar) {
        synchronized (this.f11805a) {
            a<n6.i, t<?, ?, ?>> aVar = this.f11805a;
            n6.i iVar = new n6.i(cls, cls2, cls3);
            if (tVar == null) {
                tVar = f11804c;
            }
            aVar.put(iVar, tVar);
        }
    }
}
