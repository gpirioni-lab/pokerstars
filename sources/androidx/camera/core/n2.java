package androidx.camera.core;

import a1.b0;
import a1.e0;
import a1.u;
import a1.x;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import androidx.camera.core.e3;
import androidx.camera.core.impl.a2;
import androidx.camera.core.impl.c3;
import androidx.camera.core.impl.d3;
import androidx.camera.core.impl.f2;
import androidx.camera.core.impl.h2;
import androidx.camera.core.impl.j0;
import androidx.camera.core.impl.j1;
import androidx.camera.core.impl.n;
import androidx.camera.core.impl.n1;
import androidx.camera.core.impl.n2;
import androidx.camera.core.impl.r0;
import androidx.camera.core.impl.s0;
import androidx.camera.core.impl.t0;
import androidx.camera.core.impl.u0;
import androidx.camera.core.impl.utils.q;
import androidx.camera.core.impl.w;
import androidx.camera.core.impl.z0;
import androidx.camera.core.impl.z1;
import androidx.camera.core.o3;
import androidx.core.util.i;
import java.util.Collections;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.Executor;
import v0.j;

@RequiresApi
public final class n2 extends p3 {

    /* renamed from: t  reason: collision with root package name */
    public static final c f2616t = new c();

    /* renamed from: u  reason: collision with root package name */
    private static final Executor f2617u = t0.a.d();
    @Nullable

    /* renamed from: m  reason: collision with root package name */
    private d f2618m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    private Executor f2619n = f2617u;

    /* renamed from: o  reason: collision with root package name */
    private z0 f2620o;
    @VisibleForTesting
    @Nullable

    /* renamed from: p  reason: collision with root package name */
    o3 f2621p;
    @Nullable

    /* renamed from: q  reason: collision with root package name */
    private Size f2622q;
    @Nullable

    /* renamed from: r  reason: collision with root package name */
    private b0 f2623r;
    @Nullable

    /* renamed from: s  reason: collision with root package name */
    private e0 f2624s;

    class a extends n {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ j1 f2625a;

        a(j1 j1Var) {
            this.f2625a = j1Var;
        }

        public void b(@NonNull w wVar) {
            super.b(wVar);
            if (this.f2625a.a(new v0.c(wVar))) {
                n2.this.w();
            }
        }
    }

    public static final class b implements c3.a<n2, h2, b> {

        /* renamed from: a  reason: collision with root package name */
        private final a2 f2627a;

        public b() {
            this(a2.L());
        }

        @NonNull
        static b d(@NonNull u0 u0Var) {
            return new b(a2.M(u0Var));
        }

        @NonNull
        public z1 a() {
            return this.f2627a;
        }

        @NonNull
        public n2 c() {
            if (a().d(n1.f2328g, null) == null || a().d(n1.f2331j, null) == null) {
                return new n2(b());
            }
            throw new IllegalArgumentException("Cannot use both setTargetResolution and setTargetAspectRatio on the same config.");
        }

        @NonNull
        /* renamed from: e */
        public h2 b() {
            return new h2(f2.J(this.f2627a));
        }

        @NonNull
        public b f(int i10) {
            a().o(c3.f2276r, Integer.valueOf(i10));
            return this;
        }

        @NonNull
        public b g(int i10) {
            a().o(n1.f2328g, Integer.valueOf(i10));
            return this;
        }

        @NonNull
        public b h(@NonNull Class<n2> cls) {
            a().o(j.f15714x, cls);
            if (a().d(j.f15713w, null) == null) {
                i(cls.getCanonicalName() + "-" + UUID.randomUUID());
            }
            return this;
        }

        @NonNull
        public b i(@NonNull String str) {
            a().o(j.f15713w, str);
            return this;
        }

        private b(a2 a2Var) {
            Class<n2> cls = n2.class;
            this.f2627a = a2Var;
            Class cls2 = (Class) a2Var.d(j.f15714x, null);
            if (cls2 == null || cls2.equals(cls)) {
                h(cls);
                return;
            }
            throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls2);
        }
    }

    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        private static final h2 f2628a = new b().f(2).g(0).b();

        @NonNull
        public h2 a() {
            return f2628a;
        }
    }

    public interface d {
        void a(@NonNull o3 o3Var);
    }

    n2(@NonNull h2 h2Var) {
        super(h2Var);
    }

    private void N(@NonNull n2.b bVar, @NonNull String str, @NonNull h2 h2Var, @NonNull Size size) {
        if (this.f2618m != null) {
            bVar.k(this.f2620o);
        }
        bVar.f(new m2(this, str, h2Var, size));
    }

    private void O() {
        z0 z0Var = this.f2620o;
        if (z0Var != null) {
            z0Var.c();
            this.f2620o = null;
        }
        e0 e0Var = this.f2624s;
        if (e0Var != null) {
            e0Var.f();
            this.f2624s = null;
        }
        this.f2621p = null;
    }

    @NonNull
    private n2.b Q(@NonNull String str, @NonNull h2 h2Var, @NonNull Size size) {
        Size size2 = size;
        q.a();
        i.g(this.f2623r);
        j0 d10 = d();
        i.g(d10);
        O();
        this.f2624s = new e0(d10, e3.b.USE_SURFACE_TEXTURE_TRANSFORM, this.f2623r);
        Matrix matrix = new Matrix();
        Rect R = R(size2);
        Objects.requireNonNull(R);
        Rect rect = R;
        u uVar = new u(1, size, 34, matrix, true, R, k(d10), false);
        x a10 = x.a(Collections.singletonList(uVar));
        this.f2620o = uVar;
        this.f2621p = this.f2624s.i(a10).b().get(0).u(d10);
        if (this.f2618m != null) {
            U();
        }
        n2.b o10 = n2.b.o(h2Var);
        String str2 = str;
        h2 h2Var2 = h2Var;
        N(o10, str, h2Var, size2);
        return o10;
    }

    @Nullable
    private Rect R(@Nullable Size size) {
        if (p() != null) {
            return p();
        }
        if (size != null) {
            return new Rect(0, 0, size.getWidth(), size.getHeight());
        }
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S(String str, h2 h2Var, Size size, androidx.camera.core.impl.n2 n2Var, n2.f fVar) {
        if (q(str)) {
            J(P(str, h2Var, size).m());
            u();
        }
    }

    private void U() {
        this.f2619n.execute(new l2((d) i.g(this.f2618m), (o3) i.g(this.f2621p)));
        V();
    }

    private void V() {
        j0 d10 = d();
        d dVar = this.f2618m;
        Rect R = R(this.f2622q);
        o3 o3Var = this.f2621p;
        if (d10 != null && dVar != null && R != null && o3Var != null) {
            o3Var.y(o3.g.d(R, k(d10), b()));
        }
    }

    private void Z(@NonNull String str, @NonNull h2 h2Var, @NonNull Size size) {
        J(P(str, h2Var, size).m());
    }

    public void B() {
        O();
    }

    /* JADX WARNING: type inference failed for: r4v0, types: [androidx.camera.core.impl.c3$a, androidx.camera.core.l0, androidx.camera.core.impl.c3$a<?, ?, ?>] */
    /* access modifiers changed from: protected */
    /* JADX WARNING: Unknown variable types count: 1 */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public androidx.camera.core.impl.c3<?> C(@androidx.annotation.NonNull androidx.camera.core.impl.h0 r3, @androidx.annotation.NonNull androidx.camera.core.impl.c3.a<?, ?, ?> r4) {
        /*
            r2 = this;
            androidx.camera.core.impl.z1 r3 = r4.a()
            androidx.camera.core.impl.u0$a<androidx.camera.core.impl.r0> r0 = androidx.camera.core.impl.h2.C
            r1 = 0
            java.lang.Object r3 = r3.d(r0, r1)
            if (r3 == 0) goto L_0x001d
            androidx.camera.core.impl.z1 r3 = r4.a()
            androidx.camera.core.impl.u0$a<java.lang.Integer> r0 = androidx.camera.core.impl.l1.f2318f
            r1 = 35
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r3.o(r0, r1)
            goto L_0x002c
        L_0x001d:
            androidx.camera.core.impl.z1 r3 = r4.a()
            androidx.camera.core.impl.u0$a<java.lang.Integer> r0 = androidx.camera.core.impl.l1.f2318f
            r1 = 34
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r3.o(r0, r1)
        L_0x002c:
            androidx.camera.core.impl.c3 r3 = r4.b()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.n2.C(androidx.camera.core.impl.h0, androidx.camera.core.impl.c3$a):androidx.camera.core.impl.c3");
    }

    /* access modifiers changed from: protected */
    @NonNull
    public Size F(@NonNull Size size) {
        this.f2622q = size;
        Z(f(), (h2) g(), this.f2622q);
        return size;
    }

    public void I(@NonNull Rect rect) {
        super.I(rect);
        V();
    }

    /* access modifiers changed from: package-private */
    public n2.b P(@NonNull String str, @NonNull h2 h2Var, @NonNull Size size) {
        h2 h2Var2 = h2Var;
        Size size2 = size;
        if (this.f2623r != null) {
            return Q(str, h2Var, size);
        }
        q.a();
        n2.b o10 = n2.b.o(h2Var);
        r0 H = h2Var2.H((r0) null);
        O();
        o3 o3Var = new o3(size2, d(), h2Var2.J(false));
        this.f2621p = o3Var;
        if (this.f2618m != null) {
            U();
        }
        if (H != null) {
            s0.a aVar = new s0.a();
            HandlerThread handlerThread = new HandlerThread("CameraX-preview_processing");
            handlerThread.start();
            String num = Integer.toString(aVar.hashCode());
            x2 x2Var = r5;
            x2 x2Var2 = new x2(size.getWidth(), size.getHeight(), h2Var.i(), new Handler(handlerThread.getLooper()), aVar, H, o3Var.k(), num);
            o10.d(x2Var.s());
            x2Var.i().addListener(new k2(handlerThread), t0.a.a());
            this.f2620o = x2Var;
            o10.l(num, Integer.valueOf(aVar.getId()));
        } else {
            j1 I = h2Var2.I((j1) null);
            if (I != null) {
                o10.d(new a(I));
            }
            this.f2620o = o3Var.k();
        }
        N(o10, str, h2Var2, size2);
        return o10;
    }

    public void W(@Nullable b0 b0Var) {
        this.f2623r = b0Var;
    }

    public void X(@Nullable d dVar) {
        Y(f2617u, dVar);
    }

    public void Y(@NonNull Executor executor, @Nullable d dVar) {
        q.a();
        if (dVar == null) {
            this.f2618m = null;
            t();
            return;
        }
        this.f2618m = dVar;
        this.f2619n = executor;
        s();
        if (c() != null) {
            Z(f(), (h2) g(), c());
            u();
        }
    }

    @Nullable
    public c3<?> h(boolean z10, @NonNull d3 d3Var) {
        u0 a10 = d3Var.a(d3.b.PREVIEW, 1);
        if (z10) {
            a10 = t0.b(a10, f2616t.a());
        }
        if (a10 == null) {
            return null;
        }
        return o(a10).b();
    }

    @NonNull
    public c3.a<?, ?, ?> o(@NonNull u0 u0Var) {
        return b.d(u0Var);
    }

    @NonNull
    public String toString() {
        return "Preview:" + j();
    }
}
