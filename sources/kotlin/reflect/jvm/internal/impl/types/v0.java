package kotlin.reflect.jvm.internal.impl.types;

import kotlin.reflect.jvm.internal.impl.resolve.scopes.h;
import kotlin.reflect.jvm.internal.impl.types.checker.m;
import org.jetbrains.annotations.NotNull;

public final class v0 extends e {
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final f1 f43137f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final h f43138g;

    public v0(@NotNull m mVar, boolean z10, @NotNull f1 f1Var) {
        super(mVar, z10);
        this.f43137f = f1Var;
        this.f43138g = mVar.l().i().m();
    }

    @NotNull
    public f1 K0() {
        return this.f43137f;
    }

    @NotNull
    public e U0(boolean z10) {
        return new v0(T0(), z10, K0());
    }

    @NotNull
    public h m() {
        return this.f43138g;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Stub (BI): ");
        sb2.append(T0());
        sb2.append(L0() ? "?" : "");
        return sb2.toString();
    }
}
