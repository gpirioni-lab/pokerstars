package qm;

import dn.d;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.h;
import kotlin.reflect.jvm.internal.impl.types.b1;
import kotlin.reflect.jvm.internal.impl.types.checker.g;
import kotlin.reflect.jvm.internal.impl.types.error.k;
import kotlin.reflect.jvm.internal.impl.types.j1;
import kotlin.reflect.jvm.internal.impl.types.o0;
import org.jetbrains.annotations.NotNull;

public final class a extends o0 implements d {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final j1 f45830b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final b f45831c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f45832d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final b1 f45833e;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(j1 j1Var, b bVar, boolean z10, b1 b1Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(j1Var, (i10 & 2) != 0 ? new c(j1Var) : bVar, (i10 & 4) != 0 ? false : z10, (i10 & 8) != 0 ? b1.f42936b.h() : b1Var);
    }

    @NotNull
    public List<j1> I0() {
        return r.j();
    }

    @NotNull
    public b1 J0() {
        return this.f45833e;
    }

    public boolean L0() {
        return this.f45832d;
    }

    @NotNull
    /* renamed from: S0 */
    public o0 Q0(@NotNull b1 b1Var) {
        return new a(this.f45830b, K0(), L0(), b1Var);
    }

    @NotNull
    /* renamed from: T0 */
    public b K0() {
        return this.f45831c;
    }

    @NotNull
    /* renamed from: U0 */
    public a R0(boolean z10) {
        if (z10 == L0()) {
            return this;
        }
        return new a(this.f45830b, K0(), z10, J0());
    }

    @NotNull
    /* renamed from: V0 */
    public a P0(@NotNull g gVar) {
        return new a(this.f45830b.m(gVar), K0(), L0(), J0());
    }

    @NotNull
    public h m() {
        return k.a(kotlin.reflect.jvm.internal.impl.types.error.g.CAPTURED_TYPE_SCOPE, true, new String[0]);
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Captured(");
        sb2.append(this.f45830b);
        sb2.append(')');
        sb2.append(L0() ? "?" : "");
        return sb2.toString();
    }

    public a(@NotNull j1 j1Var, @NotNull b bVar, boolean z10, @NotNull b1 b1Var) {
        this.f45830b = j1Var;
        this.f45831c = bVar;
        this.f45832d = z10;
        this.f45833e = b1Var;
    }
}
