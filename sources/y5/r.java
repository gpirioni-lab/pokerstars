package y5;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.util.f;
import com.bumptech.glide.h;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import n6.j;
import r5.h;
import y5.n;

public class r {

    /* renamed from: e  reason: collision with root package name */
    private static final c f16313e = new c();

    /* renamed from: f  reason: collision with root package name */
    private static final n<Object, Object> f16314f = new a();

    /* renamed from: a  reason: collision with root package name */
    private final List<b<?, ?>> f16315a;

    /* renamed from: b  reason: collision with root package name */
    private final c f16316b;

    /* renamed from: c  reason: collision with root package name */
    private final Set<b<?, ?>> f16317c;

    /* renamed from: d  reason: collision with root package name */
    private final f<List<Throwable>> f16318d;

    private static class a implements n<Object, Object> {
        a() {
        }

        public boolean a(@NonNull Object obj) {
            return false;
        }

        @Nullable
        public n.a<Object> b(@NonNull Object obj, int i10, int i11, @NonNull h hVar) {
            return null;
        }
    }

    private static class b<Model, Data> {

        /* renamed from: a  reason: collision with root package name */
        private final Class<Model> f16319a;

        /* renamed from: b  reason: collision with root package name */
        final Class<Data> f16320b;

        /* renamed from: c  reason: collision with root package name */
        final o<? extends Model, ? extends Data> f16321c;

        public b(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull o<? extends Model, ? extends Data> oVar) {
            this.f16319a = cls;
            this.f16320b = cls2;
            this.f16321c = oVar;
        }

        public boolean a(@NonNull Class<?> cls) {
            return this.f16319a.isAssignableFrom(cls);
        }

        public boolean b(@NonNull Class<?> cls, @NonNull Class<?> cls2) {
            return a(cls) && this.f16320b.isAssignableFrom(cls2);
        }
    }

    static class c {
        c() {
        }

        @NonNull
        public <Model, Data> q<Model, Data> a(@NonNull List<n<Model, Data>> list, @NonNull f<List<Throwable>> fVar) {
            return new q<>(list, fVar);
        }
    }

    public r(@NonNull f<List<Throwable>> fVar) {
        this(fVar, f16313e);
    }

    private <Model, Data> void a(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull o<? extends Model, ? extends Data> oVar, boolean z10) {
        int i10;
        b bVar = new b(cls, cls2, oVar);
        List<b<?, ?>> list = this.f16315a;
        if (z10) {
            i10 = list.size();
        } else {
            i10 = 0;
        }
        list.add(i10, bVar);
    }

    @NonNull
    private <Model, Data> n<Model, Data> e(@NonNull b<?, ?> bVar) {
        return (n) j.d(bVar.f16321c.b(this));
    }

    @NonNull
    private static <Model, Data> n<Model, Data> f() {
        return f16314f;
    }

    /* access modifiers changed from: package-private */
    public synchronized <Model, Data> void b(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull o<? extends Model, ? extends Data> oVar) {
        a(cls, cls2, oVar, true);
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public synchronized <Model> List<n<Model, ?>> c(@NonNull Class<Model> cls) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            for (b next : this.f16315a) {
                if (!this.f16317c.contains(next)) {
                    if (next.a(cls)) {
                        this.f16317c.add(next);
                        arrayList.add(e(next));
                        this.f16317c.remove(next);
                    }
                }
            }
        } catch (Throwable th2) {
            this.f16317c.clear();
            throw th2;
        }
        return arrayList;
    }

    @NonNull
    public synchronized <Model, Data> n<Model, Data> d(@NonNull Class<Model> cls, @NonNull Class<Data> cls2) {
        try {
            ArrayList arrayList = new ArrayList();
            boolean z10 = false;
            for (b next : this.f16315a) {
                if (this.f16317c.contains(next)) {
                    z10 = true;
                } else if (next.b(cls, cls2)) {
                    this.f16317c.add(next);
                    arrayList.add(e(next));
                    this.f16317c.remove(next);
                }
            }
            if (arrayList.size() > 1) {
                return this.f16316b.a(arrayList, this.f16318d);
            } else if (arrayList.size() == 1) {
                return (n) arrayList.get(0);
            } else if (z10) {
                return f();
            } else {
                throw new h.c(cls, cls2);
            }
        } catch (Throwable th2) {
            this.f16317c.clear();
            throw th2;
        }
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public synchronized List<Class<?>> g(@NonNull Class<?> cls) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (b next : this.f16315a) {
            if (!arrayList.contains(next.f16320b) && next.a(cls)) {
                arrayList.add(next.f16320b);
            }
        }
        return arrayList;
    }

    @VisibleForTesting
    r(@NonNull f<List<Throwable>> fVar, @NonNull c cVar) {
        this.f16315a = new ArrayList();
        this.f16317c = new HashSet();
        this.f16318d = fVar;
        this.f16316b = cVar;
    }
}
