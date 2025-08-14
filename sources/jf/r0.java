package jf;

import androidx.fragment.app.Fragment;
import com.pokerstars.casinog.activities.AdaptiveDialogActivity;
import com.pokerstars.casinog.fragments.tc;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.j4;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.api.ScreenType;
import ee.b;
import ee.j;
import jf.a;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import tf.q;
import wf.b0;

public final class r0 extends a {

    static final class a extends t implements Function1<Fragment, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ r0 f38989l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(r0 r0Var) {
            super(1);
            this.f38989l = r0Var;
        }

        public final void a(Fragment fragment) {
            if (fragment != null) {
                this.f38989l.L(fragment);
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((Fragment) obj);
            return Unit.f39065a;
        }
    }

    public r0(a.C0674a aVar) {
        super(aVar);
    }

    /* access modifiers changed from: private */
    public final void L(Fragment fragment) {
        Navigator.PresentationRequest presentationRequest = new Navigator.PresentationRequest(ScreenType.DIALOG, fragment, Navigator.AnimationType.FADE_IN_OUT, (Navigator.OnCompletedListener) null, AdaptiveDialogActivity.class, (Object) null, 32, (DefaultConstructorMarker) null);
        if (!j4.f31247a.V()) {
            presentationRequest.setParentFragmentTag(b.S.c());
        }
        g3.w(presentationRequest);
    }

    public void j() {
        MfRAMService.R1().S5();
        if (q.f39874p0.c().F0()) {
            L(new j().init());
        } else if (j4.f31247a.V()) {
            b0.m(new a(this));
        } else {
            L(tc.f24516s0.a());
        }
    }

    public boolean o(boolean z10) {
        l.f38944o.a().z0(new u(z10, l()), false);
        return true;
    }
}
