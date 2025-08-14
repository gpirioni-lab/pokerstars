package jf;

import androidx.fragment.app.Fragment;
import com.pokerstars.casinog.fragments.l3;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.g3;
import com.pokerstars.mpbba.api.Navigator;
import hf.i;
import hf.u0;
import jf.a;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;
import ld.f0;
import tf.q;
import we.z;

public final class d extends a {

    static final class a extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        public static final a f38926l = new a();

        a() {
            super(0);
        }

        public final void invoke() {
            ke.a.f26474a.a();
        }
    }

    public d(a.C0674a aVar) {
        super(aVar);
    }

    /* access modifiers changed from: private */
    public static final void M() {
        g3.D(l3.N0(), Navigator.AnimationType.FADE_IN_OUT, (Navigator.OnCompletedListener) null);
        z.b(a.f38926l);
        if (q.f39874p0.c().m0()) {
            l.f38944o.a().E();
        }
    }

    /* access modifiers changed from: private */
    public static final void N() {
        i.j().g((Fragment) null, u0.I("sn.bank-id-validation"));
    }

    public boolean h() {
        l.f38944o.a().z0(new p(), true);
        return true;
    }

    public void m() {
        if (!MfRAMService.R1().V2()) {
            f0.M.postDelayed(new b(), 1250);
        } else {
            f0.M.postDelayed(new c(), 1250);
        }
    }

    public boolean q() {
        l.f38944o.a().z0(new w(true), false);
        return true;
    }
}
