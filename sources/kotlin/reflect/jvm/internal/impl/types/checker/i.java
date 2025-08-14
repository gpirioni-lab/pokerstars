package kotlin.reflect.jvm.internal.impl.types.checker;

import dn.b;
import dn.d;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.h;
import kotlin.reflect.jvm.internal.impl.types.b1;
import kotlin.reflect.jvm.internal.impl.types.error.g;
import kotlin.reflect.jvm.internal.impl.types.error.k;
import kotlin.reflect.jvm.internal.impl.types.j1;
import kotlin.reflect.jvm.internal.impl.types.o0;
import kotlin.reflect.jvm.internal.impl.types.u1;
import org.jetbrains.annotations.NotNull;
import pl.f1;

public final class i extends o0 implements d {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final b f42956b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final NewCapturedTypeConstructor f42957c;

    /* renamed from: d  reason: collision with root package name */
    private final u1 f42958d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final b1 f42959e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f42960f;

    /* renamed from: g  reason: collision with root package name */
    private final boolean f42961g;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i(b bVar, NewCapturedTypeConstructor newCapturedTypeConstructor, u1 u1Var, b1 b1Var, boolean z10, boolean z11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(bVar, newCapturedTypeConstructor, u1Var, (i10 & 8) != 0 ? b1.f42936b.h() : b1Var, (i10 & 16) != 0 ? false : z10, (i10 & 32) != 0 ? false : z11);
    }

    @NotNull
    public List<j1> I0() {
        return r.j();
    }

    @NotNull
    public b1 J0() {
        return this.f42959e;
    }

    public boolean L0() {
        return this.f42960f;
    }

    @NotNull
    /* renamed from: S0 */
    public o0 Q0(@NotNull b1 b1Var) {
        return new i(this.f42956b, K0(), this.f42958d, b1Var, L0(), this.f42961g);
    }

    @NotNull
    public final b T0() {
        return this.f42956b;
    }

    @NotNull
    /* renamed from: U0 */
    public NewCapturedTypeConstructor K0() {
        return this.f42957c;
    }

    public final u1 V0() {
        return this.f42958d;
    }

    public final boolean W0() {
        return this.f42961g;
    }

    @NotNull
    /* renamed from: X0 */
    public i R0(boolean z10) {
        return new i(this.f42956b, K0(), this.f42958d, J0(), z10, false, 32, (DefaultConstructorMarker) null);
    }

    @NotNull
    /* renamed from: Y0 */
    public i P0(@NotNull g gVar) {
        u1 u1Var;
        b bVar = this.f42956b;
        NewCapturedTypeConstructor f10 = K0().m(gVar);
        u1 u1Var2 = this.f42958d;
        if (u1Var2 != null) {
            u1Var = gVar.h(u1Var2).N0();
        } else {
            u1Var = null;
        }
        return new i(bVar, f10, u1Var, J0(), L0(), false, 32, (DefaultConstructorMarker) null);
    }

    @NotNull
    public h m() {
        return k.a(g.CAPTURED_TYPE_SCOPE, true, new String[0]);
    }

    public i(@NotNull b bVar, @NotNull NewCapturedTypeConstructor newCapturedTypeConstructor, u1 u1Var, @NotNull b1 b1Var, boolean z10, boolean z11) {
        this.f42956b = bVar;
        this.f42957c = newCapturedTypeConstructor;
        this.f42958d = u1Var;
        this.f42959e = b1Var;
        this.f42960f = z10;
        this.f42961g = z11;
    }

    public i(@NotNull b bVar, u1 u1Var, @NotNull j1 j1Var, @NotNull f1 f1Var) {
        this(bVar, new NewCapturedTypeConstructor(j1Var, (Function0) null, (NewCapturedTypeConstructor) null, f1Var, 6, (DefaultConstructorMarker) null), u1Var, (b1) null, false, false, 56, (DefaultConstructorMarker) null);
    }
}
