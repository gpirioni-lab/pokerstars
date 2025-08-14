package jf;

import android.os.Bundle;
import com.pokerstars.casinog.fragments.n2;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.k1;
import com.pokerstars.mpbba.api.Navigator;
import ee.b;
import jf.a;

public final class j0 extends a {
    public j0(a.C0674a aVar) {
        super(aVar);
    }

    /* access modifiers changed from: private */
    public static final void L() {
        l.f38944o.a().T();
    }

    public boolean d() {
        l.f38944o.a().z0(new g(l()), false);
        return true;
    }

    public void finish() {
        super.finish();
        MfRAMService.R1().l1();
    }

    public void j() {
        if (MfLobbyService.n1().p3()) {
            g3.Q(new i0(), (Navigator.OnCompletedListener) null, 2, (Object) null);
        } else if (k1.GEO_LOCATION_CHECK.on()) {
            g3.F(n2.y1(1), Navigator.AnimationType.NONE, (Navigator.OnCompletedListener) null);
        } else {
            l.f38944o.a().G(l());
        }
    }

    public boolean p() {
        l.f38944o.a().z0(new x(l()), false);
        return true;
    }

    public boolean q() {
        return true;
    }

    public boolean u(a.C0674a aVar) {
        l.f38944o.a().u0(aVar);
        b.C0359b bVar = b.S;
        if (g3.W(bVar.c())) {
            return true;
        }
        b.C0359b.i(bVar, b.a.MODE_LOGIN, (Bundle) null, 2, (Object) null);
        return true;
    }
}
