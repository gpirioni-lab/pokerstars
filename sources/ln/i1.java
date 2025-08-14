package ln;

import kotlin.collections.h;
import org.jetbrains.annotations.NotNull;
import qn.p;

public abstract class i1 extends j0 {

    /* renamed from: b  reason: collision with root package name */
    private long f43789b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f43790c;

    /* renamed from: d  reason: collision with root package name */
    private h<z0<?>> f43791d;

    public static /* synthetic */ void c1(i1 i1Var, boolean z10, int i10, Object obj) {
        if (obj == null) {
            if ((i10 & 1) != 0) {
                z10 = false;
            }
            i1Var.b1(z10);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decrementUseCount");
    }

    private final long d1(boolean z10) {
        return z10 ? 4294967296L : 1;
    }

    public static /* synthetic */ void h1(i1 i1Var, boolean z10, int i10, Object obj) {
        if (obj == null) {
            if ((i10 & 1) != 0) {
                z10 = false;
            }
            i1Var.g1(z10);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incrementUseCount");
    }

    @NotNull
    public final j0 a1(int i10) {
        p.a(i10);
        return this;
    }

    public final void b1(boolean z10) {
        long d12 = this.f43789b - d1(z10);
        this.f43789b = d12;
        if (d12 <= 0 && this.f43790c) {
            shutdown();
        }
    }

    public final void e1(@NotNull z0<?> z0Var) {
        h<z0<?>> hVar = this.f43791d;
        if (hVar == null) {
            hVar = new h<>();
            this.f43791d = hVar;
        }
        hVar.addLast(z0Var);
    }

    /* access modifiers changed from: protected */
    public long f1() {
        h<z0<?>> hVar = this.f43791d;
        if (hVar != null && !hVar.isEmpty()) {
            return 0;
        }
        return Long.MAX_VALUE;
    }

    public final void g1(boolean z10) {
        this.f43789b += d1(z10);
        if (!z10) {
            this.f43790c = true;
        }
    }

    public final boolean i1() {
        return this.f43789b >= d1(true);
    }

    public final boolean j1() {
        h<z0<?>> hVar = this.f43791d;
        if (hVar != null) {
            return hVar.isEmpty();
        }
        return true;
    }

    public long k1() {
        return !l1() ? Long.MAX_VALUE : 0;
    }

    public final boolean l1() {
        z0 k10;
        h<z0<?>> hVar = this.f43791d;
        if (hVar == null || (k10 = hVar.k()) == null) {
            return false;
        }
        k10.run();
        return true;
    }

    public boolean m1() {
        return false;
    }

    public void shutdown() {
    }
}
