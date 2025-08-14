package kf;

import jf.a;
import jf.l;
import jf.u0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class a0 extends a {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f39029b;

    public a0(@NotNull String str) {
        super((a.C0674a) null, 1, (DefaultConstructorMarker) null);
        this.f39029b = str;
    }

    public boolean a(@NotNull a aVar) {
        return l.f38944o.a().n0();
    }

    public boolean b(@NotNull a aVar) {
        if (!Intrinsics.a(this.f39029b, "sn.whatsnew") || !l.f38944o.a().B0(u0.class)) {
            return aVar.J(this.f39029b);
        }
        return true;
    }
}
