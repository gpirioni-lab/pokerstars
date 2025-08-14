package kotlin.reflect.jvm.internal.impl.types;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.h;
import kotlin.reflect.jvm.internal.impl.types.checker.g;
import kotlin.reflect.jvm.internal.impl.types.error.f;
import kotlin.reflect.jvm.internal.impl.types.error.l;
import org.jetbrains.annotations.NotNull;

final class p0 extends o0 {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final f1 f43116b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final List<j1> f43117c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f43118d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final h f43119e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final Function1<g, o0> f43120f;

    public p0(@NotNull f1 f1Var, @NotNull List<? extends j1> list, boolean z10, @NotNull h hVar, @NotNull Function1<? super g, ? extends o0> function1) {
        this.f43116b = f1Var;
        this.f43117c = list;
        this.f43118d = z10;
        this.f43119e = hVar;
        this.f43120f = function1;
        if ((m() instanceof f) && !(m() instanceof l)) {
            throw new IllegalStateException("SimpleTypeImpl should not be created for error type: " + m() + 10 + K0());
        }
    }

    @NotNull
    public List<j1> I0() {
        return this.f43117c;
    }

    @NotNull
    public b1 J0() {
        return b1.f42936b.h();
    }

    @NotNull
    public f1 K0() {
        return this.f43116b;
    }

    public boolean L0() {
        return this.f43118d;
    }

    @NotNull
    /* renamed from: R0 */
    public o0 O0(boolean z10) {
        if (z10 == L0()) {
            return this;
        }
        if (z10) {
            return new m0(this);
        }
        return new k0(this);
    }

    @NotNull
    /* renamed from: S0 */
    public o0 Q0(@NotNull b1 b1Var) {
        if (b1Var.isEmpty()) {
            return this;
        }
        return new q0(this, b1Var);
    }

    @NotNull
    /* renamed from: T0 */
    public o0 P0(@NotNull g gVar) {
        o0 invoke = this.f43120f.invoke(gVar);
        return invoke == null ? this : invoke;
    }

    @NotNull
    public h m() {
        return this.f43119e;
    }
}
