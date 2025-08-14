package jf;

import com.pokerstars.casinog.fragments.l;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.g3;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.api.ScreenType;
import ee.b;
import jf.a;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class h extends a {
    public h(a.C0674a aVar) {
        super(aVar);
    }

    public boolean D() {
        l.f38944o.a().z0(new r0(l()), false);
        return true;
    }

    public void j() {
        MfRAMService.R1().S5();
        Navigator.PresentationRequest presentationRequest = new Navigator.PresentationRequest(ScreenType.DIALOG, l.S.a(), Navigator.AnimationType.FADE_IN_OUT, (Navigator.OnCompletedListener) null, (Class) null, (Object) null, 56, (DefaultConstructorMarker) null);
        presentationRequest.setParentFragmentTag(b.S.c());
        g3.w(presentationRequest);
    }

    public boolean p() {
        l.f38944o.a().z0(new x(l()), false);
        return true;
    }
}
