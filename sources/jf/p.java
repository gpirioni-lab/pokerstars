package jf;

import com.pokerstars.casinog.fragments.b8;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.MessageBoxFragmentData;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.api.ScreenType;
import com.pokerstars.mpbba.api.components.MessageBoxFragment;
import com.pokerstars.mpsrv.Authentication;
import com.pokerstars.mpsrv.Translation;
import com.pokerstars.mpsrv.mpsrvConstants;
import java.util.ArrayList;
import jf.a;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class p extends a {
    public p() {
        super((a.C0674a) null, 1, (DefaultConstructorMarker) null);
    }

    /* access modifiers changed from: private */
    public static final void M() {
    }

    /* access modifiers changed from: private */
    public static final void N() {
        Authentication.requestLogout(false);
    }

    public void m() {
        String translate = Translation.translate("TXTMOB_Are_you_eligible_and_fit_for_p_ELL");
        String translate2 = Translation.translate("TXTMOB_By_confirmingX_you_acknowledge_ELL");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new MessageBoxFragment.AlertScreenButton(z2.r("TXTCLI_Confirm", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), "confirm", new n()));
        arrayList.add(new MessageBoxFragment.AlertScreenButton(z2.r("TXTCLI_Decline", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), mpsrvConstants.PYRBEButtonNameDecline, new o()));
        MessageBoxFragmentData cancelable = new MessageBoxFragmentData().setTitle(translate).setMessage(translate2).setAutoDismissOnLogout(true).setButtons(arrayList).setCancelable(false);
        cancelable.setStateClassToFinishOnDismiss(p.class);
        Navigator.PresentationRequest presentationRequest = new Navigator.PresentationRequest(ScreenType.DIALOG, new b8().init(cancelable), Navigator.AnimationType.FADE_IN_OUT, (Navigator.OnCompletedListener) null, (Class) null, (Object) null, 32, (DefaultConstructorMarker) null);
        presentationRequest.setPriority(Navigator.DialogPriority.TOP);
        g3.w(presentationRequest);
    }
}
