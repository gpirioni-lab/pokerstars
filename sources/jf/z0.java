package jf;

import androidx.fragment.app.Fragment;
import hf.i;
import hf.u0;
import jf.a;
import jf.l;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ld.f0;
import org.jetbrains.annotations.NotNull;

public final class z0 extends a {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final String f39007c;

    public z0(@NotNull String str) {
        super((a.C0674a) null, 1, (DefaultConstructorMarker) null);
        this.f39007c = str;
    }

    /* access modifiers changed from: private */
    public static final void L() {
        f0.A0().x1(2);
    }

    public boolean J(@NotNull String str) {
        super.J(str);
        return true;
    }

    public void m() {
        f0.M.postDelayed(new y0(), 625);
        i.j().g((Fragment) null, u0.I(this.f39007c));
    }

    public boolean t() {
        return true;
    }

    public boolean u(a.C0674a aVar) {
        l.a aVar2 = l.f38944o;
        if (aVar2.a().n0()) {
            return super.u(aVar);
        }
        aVar2.a().z0(new j0(aVar), false);
        return true;
    }
}
