package kotlin.reflect.jvm.internal.impl.types;

import dn.e;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.checker.i;
import kotlin.reflect.jvm.internal.impl.types.checker.m;
import kotlin.reflect.jvm.internal.impl.types.checker.n;
import org.jetbrains.annotations.NotNull;
import pl.f1;
import pl.h;
import rl.k0;

public final class p extends r implements n, e {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final a f43113d = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final o0 f43114b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f43115c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final boolean a(u1 u1Var) {
            if ((u1Var.K0() instanceof m) || (u1Var.K0().n() instanceof f1) || (u1Var instanceof i) || (u1Var instanceof v0)) {
                return true;
            }
            return false;
        }

        public static /* synthetic */ p c(a aVar, u1 u1Var, boolean z10, boolean z11, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                z10 = false;
            }
            if ((i10 & 4) != 0) {
                z11 = false;
            }
            return aVar.b(u1Var, z10, z11);
        }

        private final boolean d(u1 u1Var, boolean z10) {
            k0 k0Var;
            boolean z11 = false;
            if (!a(u1Var)) {
                return false;
            }
            if (u1Var instanceof v0) {
                return r1.l(u1Var);
            }
            h n10 = u1Var.K0().n();
            if (n10 instanceof k0) {
                k0Var = (k0) n10;
            } else {
                k0Var = null;
            }
            if (k0Var != null && !k0Var.R0()) {
                z11 = true;
            }
            if (z11) {
                return true;
            }
            if (!z10 || !(u1Var.K0().n() instanceof f1)) {
                return !n.f42968a.a(u1Var);
            }
            return r1.l(u1Var);
        }

        public final p b(@NotNull u1 u1Var, boolean z10, boolean z11) {
            if (u1Var instanceof p) {
                return (p) u1Var;
            }
            if (!z11 && !d(u1Var, z10)) {
                return null;
            }
            if (u1Var instanceof a0) {
                a0 a0Var = (a0) u1Var;
                Intrinsics.a(a0Var.S0().K0(), a0Var.T0().K0());
            }
            return new p(d0.c(u1Var).R0(false), z10, (DefaultConstructorMarker) null);
        }
    }

    private p(o0 o0Var, boolean z10) {
        this.f43114b = o0Var;
        this.f43115c = z10;
    }

    public /* synthetic */ p(o0 o0Var, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
        this(o0Var, z10);
    }

    public boolean D0() {
        if ((T0().K0() instanceof m) || (T0().K0().n() instanceof f1)) {
            return true;
        }
        return false;
    }

    public boolean L0() {
        return false;
    }

    @NotNull
    /* renamed from: R0 */
    public o0 O0(boolean z10) {
        return z10 ? T0().R0(z10) : this;
    }

    @NotNull
    /* renamed from: S0 */
    public o0 Q0(@NotNull b1 b1Var) {
        return new p(T0().S0(b1Var), this.f43115c);
    }

    /* access modifiers changed from: protected */
    @NotNull
    public o0 T0() {
        return this.f43114b;
    }

    @NotNull
    public final o0 W0() {
        return this.f43114b;
    }

    @NotNull
    /* renamed from: X0 */
    public p V0(@NotNull o0 o0Var) {
        return new p(o0Var, this.f43115c);
    }

    @NotNull
    public g0 i0(@NotNull g0 g0Var) {
        return s0.e(g0Var.N0(), this.f43115c);
    }

    @NotNull
    public String toString() {
        return T0() + " & Any";
    }
}
