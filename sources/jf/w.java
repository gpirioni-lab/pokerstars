package jf;

import com.pokerstars.casinog.fragments.n2;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.b2;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.j1;
import com.pokerstars.mf.k1;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpsrv.LicenseMismatchInfo;
import ee.b;
import jf.a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ld.f0;
import org.jetbrains.annotations.NotNull;

public final class w extends a {

    /* renamed from: c  reason: collision with root package name */
    private final boolean f39001c;

    public static final class a implements Navigator.OnCompletedListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ l f39002a;

        a(l lVar) {
            this.f39002a = lVar;
        }

        /* access modifiers changed from: private */
        public static final void b(l lVar) {
            l.K(lVar, (a.C0674a) null, 1, (Object) null);
        }

        public void onCompleted(@NotNull Navigator.ActionResult actionResult) {
            f0.M.postDelayed(new v(this.f39002a), 300);
        }
    }

    public w() {
        this(false, 1, (DefaultConstructorMarker) null);
    }

    public w(boolean z10) {
        super((a.C0674a) null, 1, (DefaultConstructorMarker) null);
        this.f39001c = z10;
    }

    public boolean D() {
        l.f38944o.a().z0(new k0(l()), true);
        return true;
    }

    public boolean G() {
        l.f38944o.a().z0(new u0((a.C0674a) null, 1, (DefaultConstructorMarker) null), true);
        return true;
    }

    public boolean J(@NotNull String str) {
        l.f38944o.a().z0(new z0(str), true);
        return true;
    }

    public void j() {
        if (MfLobbyService.n1().p3()) {
            l.f38944o.a().T();
        }
    }

    public void m() {
        l a10 = l.f38944o.a();
        if (j1.b((LicenseMismatchInfo) null, 1, (Object) null) || a10.k0()) {
            a10.w0(false);
        } else if (this.f39001c) {
            String c10 = b.S.c();
            if (c10 != null) {
                g3.g(c10, Navigator.AnimationType.SYMMETRIC, new a(a10));
            } else {
                l.K(a10, (a.C0674a) null, 1, (Object) null);
            }
        } else if ((k1.GEO_LOCATION_CHECK.on() && b2.h("countries.verify_on_lobby")) || (k1.CANADA_FIX.on() && k1.CANADA_LOCATION_RULE.on())) {
            g3.F(n2.y1(0), Navigator.AnimationType.NONE, (Navigator.OnCompletedListener) null);
        }
    }

    public boolean o(boolean z10) {
        l.f38944o.a().z0(new u(z10, l()), false);
        return true;
    }

    public boolean p() {
        l.f38944o.a().z0(new j0(l()), true);
        return true;
    }

    public boolean r(@NotNull String str) {
        l.f38944o.a().z0(new y(str, l()), true);
        return true;
    }

    public boolean u(a.C0674a aVar) {
        l.f38944o.a().z0(new j0(aVar), true);
        return true;
    }

    public boolean v(a.C0674a aVar) {
        l.f38944o.a().z0(new k0(aVar), true);
        return true;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w(boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10);
    }
}
