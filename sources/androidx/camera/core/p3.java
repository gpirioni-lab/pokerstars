package androidx.camera.core;

import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.a2;
import androidx.camera.core.impl.c3;
import androidx.camera.core.impl.d3;
import androidx.camera.core.impl.e0;
import androidx.camera.core.impl.h0;
import androidx.camera.core.impl.j0;
import androidx.camera.core.impl.n1;
import androidx.camera.core.impl.n2;
import androidx.camera.core.impl.u0;
import androidx.camera.core.impl.z0;
import androidx.core.util.i;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import v0.j;

@RequiresApi
public abstract class p3 {

    /* renamed from: a  reason: collision with root package name */
    private final Set<d> f2670a = new HashSet();

    /* renamed from: b  reason: collision with root package name */
    private final Object f2671b = new Object();

    /* renamed from: c  reason: collision with root package name */
    private c f2672c = c.INACTIVE;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private c3<?> f2673d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    private c3<?> f2674e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    private c3<?> f2675f;

    /* renamed from: g  reason: collision with root package name */
    private Size f2676g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    private c3<?> f2677h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    private Rect f2678i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    private Matrix f2679j = new Matrix();

    /* renamed from: k  reason: collision with root package name */
    private j0 f2680k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    private n2 f2681l = n2.a();

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f2682a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|6) */
        /* JADX WARNING: Code restructure failed: missing block: B:7:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        static {
            /*
                androidx.camera.core.p3$c[] r0 = androidx.camera.core.p3.c.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f2682a = r0
                androidx.camera.core.p3$c r1 = androidx.camera.core.p3.c.INACTIVE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f2682a     // Catch:{ NoSuchFieldError -> 0x001d }
                androidx.camera.core.p3$c r1 = androidx.camera.core.p3.c.ACTIVE     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.p3.a.<clinit>():void");
        }
    }

    public interface b {
        void a(@NonNull t tVar);

        void b();
    }

    enum c {
        ACTIVE,
        INACTIVE
    }

    public interface d {
        void c(@NonNull p3 p3Var);

        void d(@NonNull p3 p3Var);

        void k(@NonNull p3 p3Var);

        void n(@NonNull p3 p3Var);
    }

    protected p3(@NonNull c3<?> c3Var) {
        this.f2674e = c3Var;
        this.f2675f = c3Var;
    }

    private void G(@NonNull d dVar) {
        this.f2670a.remove(dVar);
    }

    private void a(@NonNull d dVar) {
        this.f2670a.add(dVar);
    }

    public void A(@NonNull j0 j0Var) {
        boolean z10;
        B();
        b E = this.f2675f.E((b) null);
        if (E != null) {
            E.b();
        }
        synchronized (this.f2671b) {
            if (j0Var == this.f2680k) {
                z10 = true;
            } else {
                z10 = false;
            }
            i.a(z10);
            G(this.f2680k);
            this.f2680k = null;
        }
        this.f2676g = null;
        this.f2678i = null;
        this.f2675f = this.f2674e;
        this.f2673d = null;
        this.f2677h = null;
    }

    public void B() {
    }

    /* JADX WARNING: type inference failed for: r2v0, types: [androidx.camera.core.impl.c3$a, androidx.camera.core.impl.c3$a<?, ?, ?>] */
    /* access modifiers changed from: protected */
    /* JADX WARNING: Unknown variable types count: 1 */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public androidx.camera.core.impl.c3<?> C(@androidx.annotation.NonNull androidx.camera.core.impl.h0 r1, @androidx.annotation.NonNull androidx.camera.core.impl.c3.a<?, ?, ?> r2) {
        /*
            r0 = this;
            androidx.camera.core.impl.c3 r1 = r2.b()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.p3.C(androidx.camera.core.impl.h0, androidx.camera.core.impl.c3$a):androidx.camera.core.impl.c3");
    }

    public void D() {
        z();
    }

    public void E() {
    }

    /* access modifiers changed from: protected */
    @NonNull
    public abstract Size F(@NonNull Size size);

    public void H(@NonNull Matrix matrix) {
        this.f2679j = new Matrix(matrix);
    }

    public void I(@NonNull Rect rect) {
        this.f2678i = rect;
    }

    /* access modifiers changed from: protected */
    public void J(@NonNull n2 n2Var) {
        this.f2681l = n2Var;
        for (z0 next : n2Var.k()) {
            if (next.e() == null) {
                next.o(getClass());
            }
        }
    }

    public void K(@NonNull Size size) {
        this.f2676g = F(size);
    }

    /* access modifiers changed from: protected */
    public int b() {
        return ((n1) this.f2675f).q(-1);
    }

    @Nullable
    public Size c() {
        return this.f2676g;
    }

    @Nullable
    public j0 d() {
        j0 j0Var;
        synchronized (this.f2671b) {
            j0Var = this.f2680k;
        }
        return j0Var;
    }

    /* access modifiers changed from: protected */
    @NonNull
    public e0 e() {
        synchronized (this.f2671b) {
            j0 j0Var = this.f2680k;
            if (j0Var == null) {
                e0 e0Var = e0.f2288a;
                return e0Var;
            }
            e0 e10 = j0Var.e();
            return e10;
        }
    }

    /* access modifiers changed from: protected */
    @NonNull
    public String f() {
        j0 d10 = d();
        return ((j0) i.h(d10, "No camera attached to use case: " + this)).j().a();
    }

    @NonNull
    public c3<?> g() {
        return this.f2675f;
    }

    @Nullable
    public abstract c3<?> h(boolean z10, @NonNull d3 d3Var);

    public int i() {
        return this.f2675f.i();
    }

    @NonNull
    public String j() {
        c3<?> c3Var = this.f2675f;
        String r10 = c3Var.r("<UnknownUseCase-" + hashCode() + ">");
        Objects.requireNonNull(r10);
        return r10;
    }

    /* access modifiers changed from: protected */
    public int k(@NonNull j0 j0Var) {
        return j0Var.j().j(n());
    }

    @NonNull
    public Matrix l() {
        return this.f2679j;
    }

    @NonNull
    public n2 m() {
        return this.f2681l;
    }

    /* access modifiers changed from: protected */
    @SuppressLint({"WrongConstant"})
    public int n() {
        return ((n1) this.f2675f).x(0);
    }

    @NonNull
    public abstract c3.a<?, ?, ?> o(@NonNull u0 u0Var);

    @Nullable
    public Rect p() {
        return this.f2678i;
    }

    /* access modifiers changed from: protected */
    public boolean q(@NonNull String str) {
        if (d() == null) {
            return false;
        }
        return Objects.equals(str, f());
    }

    @NonNull
    public c3<?> r(@NonNull h0 h0Var, @Nullable c3<?> c3Var, @Nullable c3<?> c3Var2) {
        a2 a2Var;
        if (c3Var2 != null) {
            a2Var = a2.M(c3Var2);
            a2Var.N(j.f15713w);
        } else {
            a2Var = a2.L();
        }
        for (u0.a next : this.f2674e.c()) {
            a2Var.k(next, this.f2674e.e(next), this.f2674e.a(next));
        }
        if (c3Var != null) {
            for (u0.a next2 : c3Var.c()) {
                if (!next2.c().equals(j.f15713w.c())) {
                    a2Var.k(next2, c3Var.e(next2), c3Var.a(next2));
                }
            }
        }
        if (a2Var.b(n1.f2331j)) {
            u0.a<Integer> aVar = n1.f2328g;
            if (a2Var.b(aVar)) {
                a2Var.N(aVar);
            }
        }
        return C(h0Var, o(a2Var));
    }

    /* access modifiers changed from: protected */
    public final void s() {
        this.f2672c = c.ACTIVE;
        v();
    }

    /* access modifiers changed from: protected */
    public final void t() {
        this.f2672c = c.INACTIVE;
        v();
    }

    /* access modifiers changed from: protected */
    public final void u() {
        for (d k10 : this.f2670a) {
            k10.k(this);
        }
    }

    public final void v() {
        int i10 = a.f2682a[this.f2672c.ordinal()];
        if (i10 == 1) {
            for (d n10 : this.f2670a) {
                n10.n(this);
            }
        } else if (i10 == 2) {
            for (d c10 : this.f2670a) {
                c10.c(this);
            }
        }
    }

    /* access modifiers changed from: protected */
    public final void w() {
        for (d d10 : this.f2670a) {
            d10.d(this);
        }
    }

    @SuppressLint({"WrongConstant"})
    public void x(@NonNull j0 j0Var, @Nullable c3<?> c3Var, @Nullable c3<?> c3Var2) {
        synchronized (this.f2671b) {
            this.f2680k = j0Var;
            a(j0Var);
        }
        this.f2673d = c3Var;
        this.f2677h = c3Var2;
        c3<?> r10 = r(j0Var.j(), this.f2673d, this.f2677h);
        this.f2675f = r10;
        b E = r10.E((b) null);
        if (E != null) {
            E.a(j0Var.j());
        }
        y();
    }

    public void y() {
    }

    /* access modifiers changed from: protected */
    public void z() {
    }
}
