package y5;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.f;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class p {

    /* renamed from: a  reason: collision with root package name */
    private final r f16300a;

    /* renamed from: b  reason: collision with root package name */
    private final a f16301b;

    private static class a {

        /* renamed from: a  reason: collision with root package name */
        private final Map<Class<?>, C0227a<?>> f16302a = new HashMap();

        /* renamed from: y5.p$a$a  reason: collision with other inner class name */
        private static class C0227a<Model> {

            /* renamed from: a  reason: collision with root package name */
            final List<n<Model, ?>> f16303a;

            public C0227a(List<n<Model, ?>> list) {
                this.f16303a = list;
            }
        }

        a() {
        }

        public void a() {
            this.f16302a.clear();
        }

        @Nullable
        public <Model> List<n<Model, ?>> b(Class<Model> cls) {
            C0227a aVar = this.f16302a.get(cls);
            if (aVar == null) {
                return null;
            }
            return aVar.f16303a;
        }

        public <Model> void c(Class<Model> cls, List<n<Model, ?>> list) {
            if (this.f16302a.put(cls, new C0227a(list)) != null) {
                throw new IllegalStateException("Already cached loaders for model: " + cls);
            }
        }
    }

    public p(@NonNull f<List<Throwable>> fVar) {
        this(new r(fVar));
    }

    @NonNull
    private static <A> Class<A> b(@NonNull A a10) {
        return a10.getClass();
    }

    @NonNull
    private synchronized <A> List<n<A, ?>> e(@NonNull Class<A> cls) {
        List<n<A, ?>> b10;
        b10 = this.f16301b.b(cls);
        if (b10 == null) {
            b10 = Collections.unmodifiableList(this.f16300a.c(cls));
            this.f16301b.c(cls, b10);
        }
        return b10;
    }

    public synchronized <Model, Data> void a(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull o<? extends Model, ? extends Data> oVar) {
        this.f16300a.b(cls, cls2, oVar);
        this.f16301b.a();
    }

    @NonNull
    public synchronized List<Class<?>> c(@NonNull Class<?> cls) {
        return this.f16300a.g(cls);
    }

    @NonNull
    public <A> List<n<A, ?>> d(@NonNull A a10) {
        List e10 = e(b(a10));
        int size = e10.size();
        List<n<A, ?>> emptyList = Collections.emptyList();
        boolean z10 = true;
        for (int i10 = 0; i10 < size; i10++) {
            n nVar = (n) e10.get(i10);
            if (nVar.a(a10)) {
                if (z10) {
                    emptyList = new ArrayList<>(size - i10);
                    z10 = false;
                }
                emptyList.add(nVar);
            }
        }
        return emptyList;
    }

    private p(@NonNull r rVar) {
        this.f16301b = new a();
        this.f16300a = rVar;
    }
}
