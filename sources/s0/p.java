package s0;

import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.d0;
import androidx.camera.core.impl.i1;
import androidx.camera.core.impl.n2;
import androidx.camera.core.impl.p0;
import androidx.camera.core.impl.q0;
import androidx.camera.core.impl.s0;
import androidx.camera.core.impl.utils.q;
import androidx.camera.core.impl.utils.r;
import androidx.camera.core.m0;
import androidx.core.util.d;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import s0.m;
import y0.a;

@RequiresApi
public class p {

    /* renamed from: g  reason: collision with root package name */
    static final a f14668g = new a();
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final i1 f14669a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final q0 f14670b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    private final m f14671c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    private final g0 f14672d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    private final a0 f14673e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    private final m.a f14674f;

    public p(@NonNull i1 i1Var, @NonNull Size size) {
        q.a();
        this.f14669a = i1Var;
        this.f14670b = q0.a.j(i1Var).h();
        m mVar = new m();
        this.f14671c = mVar;
        g0 g0Var = new g0();
        this.f14672d = g0Var;
        Executor N = i1Var.N(t0.a.c());
        Objects.requireNonNull(N);
        a0 a0Var = new a0(N);
        this.f14673e = a0Var;
        m.a g10 = m.a.g(size, i1Var.i());
        this.f14674f = g10;
        a0Var.p(g0Var.f(mVar.i(g10)));
    }

    private j b(@NonNull p0 p0Var, @NonNull p0 p0Var2, @NonNull h0 h0Var) {
        ArrayList arrayList = new ArrayList();
        String valueOf = String.valueOf(p0Var.hashCode());
        List<s0> a10 = p0Var.a();
        Objects.requireNonNull(a10);
        for (s0 s0Var : a10) {
            q0.a aVar = new q0.a();
            aVar.q(this.f14670b.g());
            aVar.e(this.f14670b.d());
            aVar.a(p0Var2.m());
            aVar.f(this.f14674f.f());
            if (this.f14674f.c() == 256) {
                if (f14668g.a()) {
                    aVar.d(q0.f2356h, Integer.valueOf(p0Var2.k()));
                }
                aVar.d(q0.f2357i, Integer.valueOf(g(p0Var2)));
            }
            aVar.e(s0Var.a().d());
            aVar.g(valueOf, Integer.valueOf(s0Var.getId()));
            aVar.c(this.f14674f.b());
            arrayList.add(aVar.h());
        }
        return new j(arrayList, h0Var);
    }

    @NonNull
    private p0 c() {
        p0 H = this.f14669a.H(d0.c());
        Objects.requireNonNull(H);
        return H;
    }

    @NonNull
    private b0 d(@NonNull p0 p0Var, @NonNull p0 p0Var2, @NonNull h0 h0Var) {
        return new b0(p0Var, p0Var2.j(), p0Var2.f(), p0Var2.k(), p0Var2.h(), p0Var2.l(), h0Var);
    }

    public void a() {
        q.a();
        this.f14671c.g();
        this.f14672d.d();
        this.f14673e.n();
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public d<j, b0> e(@NonNull p0 p0Var, @NonNull h0 h0Var) {
        q.a();
        p0 c10 = c();
        return new d<>(b(c10, p0Var, h0Var), d(c10, p0Var, h0Var));
    }

    @NonNull
    public n2.b f() {
        n2.b o10 = n2.b.o(this.f14669a);
        o10.h(this.f14674f.f());
        return o10;
    }

    /* access modifiers changed from: package-private */
    public int g(@NonNull p0 p0Var) {
        boolean z10;
        if (p0Var.i() != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        boolean e10 = r.e(p0Var.f(), this.f14674f.e());
        if (!z10 || !e10) {
            return p0Var.h();
        }
        if (p0Var.e() == 0) {
            return 100;
        }
        return 95;
    }

    public int h() {
        q.a();
        return this.f14671c.b();
    }

    /* access modifiers changed from: package-private */
    public void i(@NonNull b0 b0Var) {
        q.a();
        this.f14674f.d().accept(b0Var);
    }

    public void j(@NonNull m0.a aVar) {
        q.a();
        this.f14671c.h(aVar);
    }
}
