package o6;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.core.util.h;
import java.util.ArrayList;
import java.util.List;

public final class a {

    /* renamed from: a  reason: collision with root package name */
    private static final g<Object> f13251a = new C0187a();

    /* renamed from: o6.a$a  reason: collision with other inner class name */
    class C0187a implements g<Object> {
        C0187a() {
        }

        public void a(@NonNull Object obj) {
        }
    }

    class b implements d<List<T>> {
        b() {
        }

        @NonNull
        /* renamed from: b */
        public List<T> a() {
            return new ArrayList();
        }
    }

    class c implements g<List<T>> {
        c() {
        }

        /* renamed from: b */
        public void a(@NonNull List<T> list) {
            list.clear();
        }
    }

    public interface d<T> {
        T a();
    }

    private static final class e<T> implements androidx.core.util.f<T> {

        /* renamed from: a  reason: collision with root package name */
        private final d<T> f13252a;

        /* renamed from: b  reason: collision with root package name */
        private final g<T> f13253b;

        /* renamed from: c  reason: collision with root package name */
        private final androidx.core.util.f<T> f13254c;

        e(@NonNull androidx.core.util.f<T> fVar, @NonNull d<T> dVar, @NonNull g<T> gVar) {
            this.f13254c = fVar;
            this.f13252a = dVar;
            this.f13253b = gVar;
        }

        public boolean a(@NonNull T t10) {
            if (t10 instanceof f) {
                ((f) t10).c().b(true);
            }
            this.f13253b.a(t10);
            return this.f13254c.a(t10);
        }

        public T acquire() {
            T acquire = this.f13254c.acquire();
            if (acquire == null) {
                acquire = this.f13252a.a();
                if (Log.isLoggable("FactoryPools", 2)) {
                    Log.v("FactoryPools", "Created new " + acquire.getClass());
                }
            }
            if (acquire instanceof f) {
                ((f) acquire).c().b(false);
            }
            return acquire;
        }
    }

    public interface f {
        @NonNull
        c c();
    }

    public interface g<T> {
        void a(@NonNull T t10);
    }

    @NonNull
    private static <T extends f> androidx.core.util.f<T> a(@NonNull androidx.core.util.f<T> fVar, @NonNull d<T> dVar) {
        return b(fVar, dVar, c());
    }

    @NonNull
    private static <T> androidx.core.util.f<T> b(@NonNull androidx.core.util.f<T> fVar, @NonNull d<T> dVar, @NonNull g<T> gVar) {
        return new e(fVar, dVar, gVar);
    }

    @NonNull
    private static <T> g<T> c() {
        return f13251a;
    }

    @NonNull
    public static <T extends f> androidx.core.util.f<T> d(int i10, @NonNull d<T> dVar) {
        return a(new h(i10), dVar);
    }

    @NonNull
    public static <T> androidx.core.util.f<List<T>> e() {
        return f(20);
    }

    @NonNull
    public static <T> androidx.core.util.f<List<T>> f(int i10) {
        return b(new h(i10), new b(), new c());
    }
}
