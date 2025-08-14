package jf;

import androidx.fragment.app.Fragment;
import com.pokerstars.casinog.fragments.o7;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.api.ScreenType;
import com.pokerstars.mpbba.api.components.MessageBoxFragment;
import com.pokerstars.mpbba.api.components.WebCashier2Fragment;
import jf.a;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class w0 extends a {
    public w0() {
        super((a.C0674a) null, 1, (DefaultConstructorMarker) null);
    }

    /* access modifiers changed from: private */
    public static final void L() {
        g3.C(new WebCashier2Fragment().initCashout(), (Fragment) null, Navigator.DialogPriority.ELEVATED, Navigator.AnimationType.DEFAULT, (Navigator.OnCompletedListener) null, 16, (Object) null);
    }

    public void m() {
        o7 o7Var = new o7();
        o7.b bVar = new o7.b();
        bVar.setTitle(z2.r("TXTWCL_Withdrawal_Method_Verification", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
        bVar.l(z2.r("TXTWCL_You_must_add_and_verify_your_w_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null) + 10 + 10 + z2.r("TXTWCL_Please_noteX_If_you_want_to_re_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null) + 10);
        bVar.setButtons(q.e(new MessageBoxFragment.AlertScreenButton(z2.r("TXTMOB_Add_Now", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), "addNow", new v0())));
        bVar.p("@info-dialog-style");
        bVar.k(true);
        bVar.q(true);
        bVar.setAutoDismissOnLogout(true);
        bVar.setStateClassToFinishOnDismiss(w0.class);
        Navigator.PresentationRequest presentationRequest = new Navigator.PresentationRequest(ScreenType.DIALOG, o7.X0(o7Var, bVar, (String) null, 2, (Object) null), Navigator.AnimationType.FADE_IN_OUT, (Navigator.OnCompletedListener) null, (Class) null, (Object) null, 32, (DefaultConstructorMarker) null);
        presentationRequest.setPriority(Navigator.DialogPriority.REGULAR);
        g3.w(presentationRequest);
    }
}
