package jf;

import com.pokerstars.casinog.fragments.n2;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.k1;
import com.pokerstars.mf.o8;
import com.pokerstars.mpbba.api.Navigator;
import jf.a;
import we.h;

public final class k0 extends a {

    /* renamed from: c  reason: collision with root package name */
    private final boolean f38943c = MfRAMService.R1().W2();

    public k0(a.C0674a aVar) {
        super(aVar);
    }

    public boolean D() {
        if (k1.CAN_CREATE_ACCOUNT.off()) {
            h.n();
            finish();
            return false;
        } else if (this.f38943c) {
            return super.D();
        } else {
            l.f38944o.a().z0(new r0(l()), false);
            return true;
        }
    }

    public boolean E() {
        l.f38944o.a().z0(new s0(l()), false);
        return true;
    }

    public boolean e() {
        if (!this.f38943c) {
            return super.e();
        }
        l.f38944o.a().z0(new h(l()), false);
        return true;
    }

    public void j() {
        if (k1.GEO_LOCATION_CHECK.on()) {
            g3.F(n2.y1(2), Navigator.AnimationType.NONE, (Navigator.OnCompletedListener) null);
        } else if (this.f38943c) {
            l.f38944o.a().A();
        } else if (!k1.UNI_CLIENT.on() || o8.u()) {
            l.f38944o.a().Y();
        } else {
            l.f38944o.a().Z();
        }
    }
}
