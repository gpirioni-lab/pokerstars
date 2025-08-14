package a1;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Range;
import android.util.Size;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.e3;
import androidx.camera.core.impl.j0;
import androidx.camera.core.impl.utils.q;
import androidx.camera.core.impl.z0;
import androidx.camera.core.o3;
import androidx.concurrent.futures.c;
import androidx.core.util.i;
import com.google.common.util.concurrent.ListenableFuture;
import t0.a;
import u0.f;

@RequiresApi
public class u extends z0 {

    /* renamed from: m  reason: collision with root package name */
    private final ListenableFuture<Surface> f112m;

    /* renamed from: n  reason: collision with root package name */
    c.a<Surface> f113n;

    /* renamed from: o  reason: collision with root package name */
    private final Matrix f114o;

    /* renamed from: p  reason: collision with root package name */
    private final boolean f115p;

    /* renamed from: q  reason: collision with root package name */
    private final Rect f116q;

    /* renamed from: r  reason: collision with root package name */
    private final boolean f117r;

    /* renamed from: s  reason: collision with root package name */
    private final int f118s;

    /* renamed from: t  reason: collision with root package name */
    private int f119t;
    @Nullable

    /* renamed from: u  reason: collision with root package name */
    private a0 f120u;

    /* renamed from: v  reason: collision with root package name */
    private boolean f121v = false;

    /* renamed from: w  reason: collision with root package name */
    private boolean f122w = false;
    @Nullable

    /* renamed from: x  reason: collision with root package name */
    private o3 f123x;

    public u(int i10, @NonNull Size size, int i11, @NonNull Matrix matrix, boolean z10, @NonNull Rect rect, int i12, boolean z11) {
        super(size, i11);
        this.f118s = i10;
        this.f114o = matrix;
        this.f115p = z10;
        this.f116q = rect;
        this.f119t = i12;
        this.f117r = z11;
        this.f112m = c.a(new p(this, size));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D() {
        a0 a0Var = this.f120u;
        if (a0Var != null) {
            a0Var.j();
            this.f120u = null;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ ListenableFuture E(e3.b bVar, Size size, Rect rect, int i10, boolean z10, Surface surface) throws Exception {
        i.g(surface);
        try {
            j();
            a0 a0Var = new a0(surface, C(), x(), B(), bVar, size, rect, i10, z10);
            a0Var.g().addListener(new t(this), a.a());
            this.f120u = a0Var;
            return f.h(a0Var);
        } catch (z0.a e10) {
            return f.f(e10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object F(Size size, c.a aVar) throws Exception {
        this.f113n = aVar;
        return "SettableFuture size: " + size + " hashCode: " + hashCode();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void G(z0 z0Var) {
        z0Var.d();
        z0Var.c();
    }

    private void H() {
        o3 o3Var = this.f123x;
        if (o3Var != null) {
            o3Var.y(o3.g.d(this.f116q, this.f119t, -1));
        }
    }

    @NonNull
    public Matrix A() {
        return this.f114o;
    }

    @NonNull
    public Size B() {
        return f();
    }

    public int C() {
        return this.f118s;
    }

    public void I(@NonNull z0 z0Var) throws z0.a {
        q.a();
        J(z0Var.h());
        z0Var.j();
        i().addListener(new r(z0Var), a.a());
    }

    public void J(@NonNull ListenableFuture<Surface> listenableFuture) {
        q.a();
        i.j(!this.f121v, "Provider can only be linked once.");
        this.f121v = true;
        f.k(listenableFuture, this.f113n);
    }

    public void K(int i10) {
        q.a();
        if (this.f119t != i10) {
            this.f119t = i10;
            H();
        }
    }

    public final void c() {
        super.c();
        a.d().execute(new q(this));
    }

    /* access modifiers changed from: protected */
    @NonNull
    public ListenableFuture<Surface> n() {
        return this.f112m;
    }

    @NonNull
    public ListenableFuture<e3> t(@NonNull e3.b bVar, @NonNull Size size, @NonNull Rect rect, int i10, boolean z10) {
        q.a();
        i.j(!this.f122w, "Consumer can only be linked once.");
        this.f122w = true;
        return f.p(h(), new s(this, bVar, size, rect, i10, z10), a.d());
    }

    @NonNull
    public o3 u(@NonNull j0 j0Var) {
        return v(j0Var, (Range<Integer>) null);
    }

    @NonNull
    public o3 v(@NonNull j0 j0Var, @Nullable Range<Integer> range) {
        q.a();
        o3 o3Var = new o3(B(), j0Var, true, range);
        try {
            I(o3Var.k());
            this.f123x = o3Var;
            H();
            return o3Var;
        } catch (z0.a e10) {
            throw new AssertionError("Surface is somehow already closed", e10);
        }
    }

    @NonNull
    public Rect w() {
        return this.f116q;
    }

    public int x() {
        return g();
    }

    public boolean y() {
        return this.f117r;
    }

    public int z() {
        return this.f119t;
    }
}
