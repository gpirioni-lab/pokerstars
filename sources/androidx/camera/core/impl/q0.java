package androidx.camera.core.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.u0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@RequiresApi
public final class q0 {

    /* renamed from: h  reason: collision with root package name */
    public static final u0.a<Integer> f2356h = u0.a.a("camerax.core.captureConfig.rotation", Integer.TYPE);

    /* renamed from: i  reason: collision with root package name */
    public static final u0.a<Integer> f2357i = u0.a.a("camerax.core.captureConfig.jpegQuality", Integer.class);

    /* renamed from: a  reason: collision with root package name */
    final List<z0> f2358a;

    /* renamed from: b  reason: collision with root package name */
    final u0 f2359b;

    /* renamed from: c  reason: collision with root package name */
    final int f2360c;

    /* renamed from: d  reason: collision with root package name */
    final List<n> f2361d;

    /* renamed from: e  reason: collision with root package name */
    private final boolean f2362e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    private final v2 f2363f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private final w f2364g;

    public interface b {
        void a(@NonNull c3<?> c3Var, @NonNull a aVar);
    }

    q0(List<z0> list, u0 u0Var, int i10, List<n> list2, boolean z10, @NonNull v2 v2Var, @Nullable w wVar) {
        this.f2358a = list;
        this.f2359b = u0Var;
        this.f2360c = i10;
        this.f2361d = Collections.unmodifiableList(list2);
        this.f2362e = z10;
        this.f2363f = v2Var;
        this.f2364g = wVar;
    }

    @NonNull
    public static q0 a() {
        return new a().h();
    }

    @NonNull
    public List<n> b() {
        return this.f2361d;
    }

    @Nullable
    public w c() {
        return this.f2364g;
    }

    @NonNull
    public u0 d() {
        return this.f2359b;
    }

    @NonNull
    public List<z0> e() {
        return Collections.unmodifiableList(this.f2358a);
    }

    @NonNull
    public v2 f() {
        return this.f2363f;
    }

    public int g() {
        return this.f2360c;
    }

    public boolean h() {
        return this.f2362e;
    }

    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final Set<z0> f2365a;

        /* renamed from: b  reason: collision with root package name */
        private z1 f2366b;

        /* renamed from: c  reason: collision with root package name */
        private int f2367c;

        /* renamed from: d  reason: collision with root package name */
        private List<n> f2368d;

        /* renamed from: e  reason: collision with root package name */
        private boolean f2369e;

        /* renamed from: f  reason: collision with root package name */
        private c2 f2370f;
        @Nullable

        /* renamed from: g  reason: collision with root package name */
        private w f2371g;

        public a() {
            this.f2365a = new HashSet();
            this.f2366b = a2.L();
            this.f2367c = -1;
            this.f2368d = new ArrayList();
            this.f2369e = false;
            this.f2370f = c2.f();
        }

        @NonNull
        public static a j(@NonNull c3<?> c3Var) {
            b n10 = c3Var.n((b) null);
            if (n10 != null) {
                a aVar = new a();
                n10.a(c3Var, aVar);
                return aVar;
            }
            throw new IllegalStateException("Implementation is missing option unpacker for " + c3Var.r(c3Var.toString()));
        }

        @NonNull
        public static a k(@NonNull q0 q0Var) {
            return new a(q0Var);
        }

        public void a(@NonNull Collection<n> collection) {
            for (n c10 : collection) {
                c(c10);
            }
        }

        public void b(@NonNull v2 v2Var) {
            this.f2370f.e(v2Var);
        }

        public void c(@NonNull n nVar) {
            if (!this.f2368d.contains(nVar)) {
                this.f2368d.add(nVar);
            }
        }

        public <T> void d(@NonNull u0.a<T> aVar, @NonNull T t10) {
            this.f2366b.o(aVar, t10);
        }

        public void e(@NonNull u0 u0Var) {
            for (u0.a next : u0Var.c()) {
                Object d10 = this.f2366b.d(next, null);
                Object a10 = u0Var.a(next);
                if (d10 instanceof y1) {
                    ((y1) d10).a(((y1) a10).c());
                } else {
                    if (a10 instanceof y1) {
                        a10 = ((y1) a10).clone();
                    }
                    this.f2366b.k(next, u0Var.e(next), a10);
                }
            }
        }

        public void f(@NonNull z0 z0Var) {
            this.f2365a.add(z0Var);
        }

        public void g(@NonNull String str, @NonNull Object obj) {
            this.f2370f.h(str, obj);
        }

        @NonNull
        public q0 h() {
            return new q0(new ArrayList(this.f2365a), f2.J(this.f2366b), this.f2367c, this.f2368d, this.f2369e, v2.b(this.f2370f), this.f2371g);
        }

        public void i() {
            this.f2365a.clear();
        }

        @NonNull
        public Set<z0> l() {
            return this.f2365a;
        }

        public int m() {
            return this.f2367c;
        }

        public boolean n(@NonNull n nVar) {
            return this.f2368d.remove(nVar);
        }

        public void o(@NonNull w wVar) {
            this.f2371g = wVar;
        }

        public void p(@NonNull u0 u0Var) {
            this.f2366b = a2.M(u0Var);
        }

        public void q(int i10) {
            this.f2367c = i10;
        }

        public void r(boolean z10) {
            this.f2369e = z10;
        }

        private a(q0 q0Var) {
            HashSet hashSet = new HashSet();
            this.f2365a = hashSet;
            this.f2366b = a2.L();
            this.f2367c = -1;
            this.f2368d = new ArrayList();
            this.f2369e = false;
            this.f2370f = c2.f();
            hashSet.addAll(q0Var.f2358a);
            this.f2366b = a2.M(q0Var.f2359b);
            this.f2367c = q0Var.f2360c;
            this.f2368d.addAll(q0Var.b());
            this.f2369e = q0Var.h();
            this.f2370f = c2.g(q0Var.f());
        }
    }
}
