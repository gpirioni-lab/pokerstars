package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.checker.f;
import kotlin.reflect.jvm.internal.impl.types.e1;
import kotlin.reflect.jvm.internal.impl.types.f;
import kotlin.reflect.jvm.internal.impl.types.g0;
import kotlin.reflect.jvm.internal.impl.types.u1;
import org.jetbrains.annotations.NotNull;
import pm.k;

public final class l implements k {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final g f42965c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final f f42966d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final k f42967e;

    public l(@NotNull g gVar, @NotNull f fVar) {
        this.f42965c = gVar;
        this.f42966d = fVar;
        this.f42967e = k.m(c());
    }

    @NotNull
    public k a() {
        return this.f42967e;
    }

    public boolean b(@NotNull g0 g0Var, @NotNull g0 g0Var2) {
        return e(a.b(false, false, (b) null, f(), c(), 6, (Object) null), g0Var.N0(), g0Var2.N0());
    }

    @NotNull
    public g c() {
        return this.f42965c;
    }

    public boolean d(@NotNull g0 g0Var, @NotNull g0 g0Var2) {
        return g(a.b(true, false, (b) null, f(), c(), 6, (Object) null), g0Var.N0(), g0Var2.N0());
    }

    public final boolean e(@NotNull e1 e1Var, @NotNull u1 u1Var, @NotNull u1 u1Var2) {
        return f.f43027a.k(e1Var, u1Var, u1Var2);
    }

    @NotNull
    public f f() {
        return this.f42966d;
    }

    public final boolean g(@NotNull e1 e1Var, @NotNull u1 u1Var, @NotNull u1 u1Var2) {
        return f.t(f.f43027a, e1Var, u1Var, u1Var2, false, 8, (Object) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l(g gVar, f fVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(gVar, (i10 & 2) != 0 ? f.a.f42953a : fVar);
    }
}
