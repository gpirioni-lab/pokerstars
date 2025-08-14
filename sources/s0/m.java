package s0;

import a1.l;
import android.util.Size;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import androidx.camera.core.a3;
import androidx.camera.core.h2;
import androidx.camera.core.impl.n;
import androidx.camera.core.impl.p1;
import androidx.camera.core.impl.q1;
import androidx.camera.core.impl.utils.q;
import androidx.camera.core.impl.z0;
import androidx.camera.core.m0;
import androidx.camera.core.v1;
import androidx.core.util.i;
import com.google.auto.value.AutoValue;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

@RequiresApi
class m {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final Set<Integer> f14654a = new HashSet();

    /* renamed from: b  reason: collision with root package name */
    private final Set<v1> f14655b = new HashSet();

    /* renamed from: c  reason: collision with root package name */
    private b0 f14656c = null;

    /* renamed from: d  reason: collision with root package name */
    a3 f14657d;

    /* renamed from: e  reason: collision with root package name */
    private b f14658e;

    /* renamed from: f  reason: collision with root package name */
    private a f14659f;

    @AutoValue
    static abstract class a {

        /* renamed from: a  reason: collision with root package name */
        private n f14660a;

        /* renamed from: b  reason: collision with root package name */
        private z0 f14661b;

        a() {
        }

        @NonNull
        static a g(Size size, int i10) {
            return new b(size, i10, new l());
        }

        /* access modifiers changed from: package-private */
        public void a() {
            this.f14661b.c();
        }

        /* access modifiers changed from: package-private */
        public n b() {
            return this.f14660a;
        }

        /* access modifiers changed from: package-private */
        public abstract int c();

        /* access modifiers changed from: package-private */
        @NonNull
        public abstract l<b0> d();

        /* access modifiers changed from: package-private */
        public abstract Size e();

        /* access modifiers changed from: package-private */
        @NonNull
        public z0 f() {
            return this.f14661b;
        }

        /* access modifiers changed from: package-private */
        public void h(@NonNull n nVar) {
            this.f14660a = nVar;
        }

        /* access modifiers changed from: package-private */
        public void i(@NonNull Surface surface) {
            boolean z10;
            if (this.f14661b == null) {
                z10 = true;
            } else {
                z10 = false;
            }
            i.j(z10, "The surface is already set.");
            this.f14661b = new q1(surface);
        }
    }

    @AutoValue
    static abstract class b {
        b() {
        }

        static b d(int i10) {
            return new c(new l(), new l(), i10);
        }

        /* access modifiers changed from: package-private */
        public abstract int a();

        /* access modifiers changed from: package-private */
        public abstract l<v1> b();

        /* access modifiers changed from: package-private */
        public abstract l<b0> c();
    }

    m() {
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c(p1 p1Var) {
        v1 g10 = p1Var.g();
        Objects.requireNonNull(g10);
        e(g10);
    }

    private void d(@NonNull v1 v1Var) {
        Object c10 = v1Var.G0().b().c(this.f14656c.g());
        Objects.requireNonNull(c10);
        int intValue = ((Integer) c10).intValue();
        boolean contains = this.f14654a.contains(Integer.valueOf(intValue));
        i.j(contains, "Received an unexpected stage id" + intValue);
        this.f14654a.remove(Integer.valueOf(intValue));
        if (this.f14654a.isEmpty()) {
            this.f14656c.l();
            this.f14656c = null;
        }
        this.f14658e.b().accept(v1Var);
    }

    public int b() {
        boolean z10;
        q.a();
        if (this.f14657d != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        i.j(z10, "The ImageReader is not initialized.");
        return this.f14657d.i();
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public void e(@NonNull v1 v1Var) {
        q.a();
        if (this.f14656c == null) {
            this.f14655b.add(v1Var);
        } else {
            d(v1Var);
        }
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public void f(@NonNull b0 b0Var) {
        boolean z10;
        q.a();
        boolean z11 = true;
        if (b() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        i.j(z10, "Too many acquire images. Close image to be able to process next.");
        if (this.f14656c != null && !this.f14654a.isEmpty()) {
            z11 = false;
        }
        i.j(z11, "The previous request is not complete");
        this.f14656c = b0Var;
        this.f14654a.addAll(b0Var.f());
        this.f14658e.c().accept(b0Var);
        for (v1 d10 : this.f14655b) {
            d(d10);
        }
        this.f14655b.clear();
    }

    public void g() {
        q.a();
        a3 a3Var = this.f14657d;
        if (a3Var != null) {
            a3Var.l();
        }
        a aVar = this.f14659f;
        if (aVar != null) {
            aVar.a();
        }
    }

    public void h(m0.a aVar) {
        boolean z10;
        q.a();
        if (this.f14657d != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        i.j(z10, "The ImageReader is not initialized.");
        this.f14657d.m(aVar);
    }

    @NonNull
    public b i(@NonNull a aVar) {
        this.f14659f = aVar;
        Size e10 = aVar.e();
        h2 h2Var = new h2(e10.getWidth(), e10.getHeight(), aVar.c(), 4);
        this.f14657d = new a3(h2Var);
        aVar.h(h2Var.m());
        Surface surface = h2Var.getSurface();
        Objects.requireNonNull(surface);
        Surface surface2 = surface;
        aVar.i(surface);
        h2Var.f(new k(this), t0.a.d());
        aVar.d().a(new l(this));
        b d10 = b.d(aVar.c());
        this.f14658e = d10;
        return d10;
    }
}
