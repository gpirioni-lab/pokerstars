package androidx.camera.core;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.a2;
import androidx.camera.core.impl.c3;
import androidx.camera.core.impl.d3;
import androidx.camera.core.impl.f2;
import androidx.camera.core.impl.h1;
import androidx.camera.core.impl.j0;
import androidx.camera.core.impl.n1;
import androidx.camera.core.impl.n2;
import androidx.camera.core.impl.q1;
import androidx.camera.core.impl.t0;
import androidx.camera.core.impl.u0;
import androidx.camera.core.impl.utils.q;
import androidx.camera.core.impl.z0;
import androidx.camera.core.impl.z1;
import androidx.core.util.i;
import com.plaid.internal.f;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.UUID;
import java.util.concurrent.Executor;
import v0.j;

@RequiresApi
public final class r0 extends p3 {

    /* renamed from: q  reason: collision with root package name */
    public static final d f2696q = new d();

    /* renamed from: r  reason: collision with root package name */
    private static final Boolean f2697r = null;

    /* renamed from: m  reason: collision with root package name */
    final u0 f2698m;

    /* renamed from: n  reason: collision with root package name */
    private final Object f2699n = new Object();

    /* renamed from: o  reason: collision with root package name */
    private a f2700o;
    @Nullable

    /* renamed from: p  reason: collision with root package name */
    private z0 f2701p;

    public interface a {
        @Nullable
        Size a();

        void b(@NonNull v1 v1Var);
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    public static final class c implements c3.a<r0, h1, c> {

        /* renamed from: a  reason: collision with root package name */
        private final a2 f2702a;

        public c() {
            this(a2.L());
        }

        @NonNull
        static c d(@NonNull u0 u0Var) {
            return new c(a2.M(u0Var));
        }

        @NonNull
        public z1 a() {
            return this.f2702a;
        }

        @NonNull
        public r0 c() {
            if (a().d(n1.f2328g, null) == null || a().d(n1.f2331j, null) == null) {
                return new r0(b());
            }
            throw new IllegalArgumentException("Cannot use both setTargetResolution and setTargetAspectRatio on the same config.");
        }

        @NonNull
        /* renamed from: e */
        public h1 b() {
            return new h1(f2.J(this.f2702a));
        }

        @NonNull
        public c f(int i10) {
            a().o(h1.B, Integer.valueOf(i10));
            return this;
        }

        @NonNull
        public c g(@NonNull Size size) {
            a().o(n1.f2332k, size);
            return this;
        }

        @NonNull
        public c h(int i10) {
            a().o(h1.E, Integer.valueOf(i10));
            return this;
        }

        @NonNull
        public c i(int i10) {
            a().o(c3.f2276r, Integer.valueOf(i10));
            return this;
        }

        @NonNull
        public c j(int i10) {
            a().o(n1.f2328g, Integer.valueOf(i10));
            return this;
        }

        @NonNull
        public c k(@NonNull Class<r0> cls) {
            a().o(j.f15714x, cls);
            if (a().d(j.f15713w, null) == null) {
                l(cls.getCanonicalName() + "-" + UUID.randomUUID());
            }
            return this;
        }

        @NonNull
        public c l(@NonNull String str) {
            a().o(j.f15713w, str);
            return this;
        }

        @NonNull
        public c m(@NonNull Size size) {
            a().o(n1.f2331j, size);
            return this;
        }

        @NonNull
        public c n(int i10) {
            a().o(n1.f2329h, Integer.valueOf(i10));
            return this;
        }

        private c(a2 a2Var) {
            Class<r0> cls = r0.class;
            this.f2702a = a2Var;
            Class cls2 = (Class) a2Var.d(j.f15714x, null);
            if (cls2 == null || cls2.equals(cls)) {
                k(cls);
                return;
            }
            throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls2);
        }
    }

    public static final class d {

        /* renamed from: a  reason: collision with root package name */
        private static final Size f2703a;

        /* renamed from: b  reason: collision with root package name */
        private static final h1 f2704b;

        static {
            Size size = new Size(640, 480);
            f2703a = size;
            f2704b = new c().g(size).i(1).j(0).b();
        }

        @NonNull
        public h1 a() {
            return f2704b;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface e {
    }

    r0(@NonNull h1 h1Var) {
        super(h1Var);
        if (((h1) g()).I(0) == 1) {
            this.f2698m = new v0();
        } else {
            this.f2698m = new w0(h1Var.H(t0.a.b()));
        }
        this.f2698m.t(U());
        this.f2698m.u(W());
    }

    private boolean V(@NonNull j0 j0Var) {
        if (!W() || k(j0Var) % f.SDK_ASSET_HEADER_NOT_LISTED_ERROR_VALUE == 0) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void X(a3 a3Var, a3 a3Var2) {
        a3Var.l();
        if (a3Var2 != null) {
            a3Var2.l();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y(String str, h1 h1Var, Size size, n2 n2Var, n2.f fVar) {
        P();
        this.f2698m.g();
        if (q(str)) {
            J(Q(str, h1Var, size).m());
            u();
        }
    }

    private void b0() {
        j0 d10 = d();
        if (d10 != null) {
            this.f2698m.w(k(d10));
        }
    }

    public void B() {
        P();
        this.f2698m.j();
    }

    /* JADX WARNING: type inference failed for: r4v0, types: [androidx.camera.core.impl.c3$a, androidx.camera.core.l0, androidx.camera.core.impl.c3$a<?, ?, ?>] */
    /* access modifiers changed from: protected */
    /* JADX WARNING: Unknown variable types count: 1 */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public androidx.camera.core.impl.c3<?> C(@androidx.annotation.NonNull androidx.camera.core.impl.h0 r3, @androidx.annotation.NonNull androidx.camera.core.impl.c3.a<?, ?, ?> r4) {
        /*
            r2 = this;
            java.lang.Boolean r0 = r2.T()
            androidx.camera.core.impl.j2 r3 = r3.e()
            java.lang.Class<x0.d> r1 = x0.d.class
            boolean r3 = r3.a(r1)
            androidx.camera.core.u0 r1 = r2.f2698m
            if (r0 != 0) goto L_0x0013
            goto L_0x0017
        L_0x0013:
            boolean r3 = r0.booleanValue()
        L_0x0017:
            r1.s(r3)
            java.lang.Object r3 = r2.f2699n
            monitor-enter(r3)
            androidx.camera.core.r0$a r0 = r2.f2700o     // Catch:{ all -> 0x0042 }
            if (r0 == 0) goto L_0x0026
            android.util.Size r0 = r0.a()     // Catch:{ all -> 0x0042 }
            goto L_0x0027
        L_0x0026:
            r0 = 0
        L_0x0027:
            monitor-exit(r3)     // Catch:{ all -> 0x0042 }
            if (r0 == 0) goto L_0x003d
            androidx.camera.core.impl.c3 r3 = r4.b()
            androidx.camera.core.impl.u0$a<android.util.Size> r1 = androidx.camera.core.impl.n1.f2331j
            boolean r3 = r3.b(r1)
            if (r3 != 0) goto L_0x003d
            androidx.camera.core.impl.z1 r3 = r4.a()
            r3.o(r1, r0)
        L_0x003d:
            androidx.camera.core.impl.c3 r3 = r4.b()
            return r3
        L_0x0042:
            r4 = move-exception
            monitor-exit(r3)     // Catch:{ all -> 0x0042 }
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.r0.C(androidx.camera.core.impl.h0, androidx.camera.core.impl.c3$a):androidx.camera.core.impl.c3");
    }

    /* access modifiers changed from: protected */
    @NonNull
    public Size F(@NonNull Size size) {
        J(Q(f(), (h1) g(), size).m());
        return size;
    }

    public void H(@NonNull Matrix matrix) {
        super.H(matrix);
        this.f2698m.x(matrix);
    }

    public void I(@NonNull Rect rect) {
        super.I(rect);
        this.f2698m.y(rect);
    }

    public void O() {
        synchronized (this.f2699n) {
            this.f2698m.r((Executor) null, (a) null);
            if (this.f2700o != null) {
                t();
            }
            this.f2700o = null;
        }
    }

    /* access modifiers changed from: package-private */
    public void P() {
        q.a();
        z0 z0Var = this.f2701p;
        if (z0Var != null) {
            z0Var.c();
            this.f2701p = null;
        }
    }

    /* access modifiers changed from: package-private */
    public n2.b Q(@NonNull String str, @NonNull h1 h1Var, @NonNull Size size) {
        int i10;
        a3 a3Var;
        boolean z10;
        int i11;
        int i12;
        int i13;
        boolean z11;
        a3 a3Var2;
        q.a();
        Executor executor = (Executor) i.g(h1Var.H(t0.a.b()));
        boolean z12 = true;
        if (R() == 1) {
            i10 = S();
        } else {
            i10 = 4;
        }
        if (h1Var.K() != null) {
            a3Var = new a3(h1Var.K().a(size.getWidth(), size.getHeight(), i(), i10, 0));
        } else {
            a3Var = new a3(x1.a(size.getWidth(), size.getHeight(), i(), i10));
        }
        if (d() != null) {
            z10 = V(d());
        } else {
            z10 = false;
        }
        if (z10) {
            i11 = size.getHeight();
        } else {
            i11 = size.getWidth();
        }
        if (z10) {
            i12 = size.getWidth();
        } else {
            i12 = size.getHeight();
        }
        if (U() == 2) {
            i13 = 1;
        } else {
            i13 = 35;
        }
        if (i() == 35 && U() == 2) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (i() != 35 || ((d() == null || k(d()) == 0) && !Boolean.TRUE.equals(T()))) {
            z12 = false;
        }
        if (z11 || z12) {
            a3Var2 = new a3(x1.a(i11, i12, i13, a3Var.e()));
        } else {
            a3Var2 = null;
        }
        if (a3Var2 != null) {
            this.f2698m.v(a3Var2);
        }
        b0();
        a3Var.f(this.f2698m, executor);
        n2.b o10 = n2.b.o(h1Var);
        z0 z0Var = this.f2701p;
        if (z0Var != null) {
            z0Var.c();
        }
        q1 q1Var = new q1(a3Var.getSurface(), size, i());
        this.f2701p = q1Var;
        q1Var.i().addListener(new n0(a3Var, a3Var2), t0.a.d());
        o10.k(this.f2701p);
        o10.f(new o0(this, str, h1Var, size));
        return o10;
    }

    public int R() {
        return ((h1) g()).I(0);
    }

    public int S() {
        return ((h1) g()).J(6);
    }

    @Nullable
    public Boolean T() {
        return ((h1) g()).L(f2697r);
    }

    public int U() {
        return ((h1) g()).M(1);
    }

    public boolean W() {
        return ((h1) g()).N(Boolean.FALSE).booleanValue();
    }

    public void a0(@NonNull Executor executor, @NonNull a aVar) {
        synchronized (this.f2699n) {
            this.f2698m.r(executor, new p0(aVar));
            if (this.f2700o == null) {
                s();
            }
            this.f2700o = aVar;
        }
    }

    @Nullable
    public c3<?> h(boolean z10, @NonNull d3 d3Var) {
        u0 a10 = d3Var.a(d3.b.IMAGE_ANALYSIS, 1);
        if (z10) {
            a10 = t0.b(a10, f2696q.a());
        }
        if (a10 == null) {
            return null;
        }
        return o(a10).b();
    }

    @NonNull
    public c3.a<?, ?, ?> o(@NonNull u0 u0Var) {
        return c.d(u0Var);
    }

    @NonNull
    public String toString() {
        return "ImageAnalysis:" + j();
    }

    public void y() {
        this.f2698m.f();
    }
}
