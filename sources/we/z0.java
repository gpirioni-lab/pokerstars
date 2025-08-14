package we;

import androidx.fragment.app.Fragment;
import com.pokerstars.casinog.fragments.b8;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.MessageBoxFragmentData;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.api.components.MessageBoxFragment;
import com.pokerstars.mppoker.Error;
import com.pokerstars.mppoker.PKRBuyInRegErrorCode;
import com.pokerstars.mpsrv.Translation;
import hf.i;
import hf.u0;
import ld.f0;
import org.jetbrains.annotations.NotNull;

public final class z0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final z0 f28814a = new z0();
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public static boolean f28815b;

    public static final class a implements Navigator.OnCompletedListener {
        a() {
        }

        public void onCompleted(@NotNull Navigator.ActionResult actionResult) {
            z0.f28815b = false;
        }
    }

    private z0() {
    }

    @NotNull
    public static final String c(@NotNull String str) {
        String r10 = z2.r("TXTCLI_Your_request_could_not_be_comp_ELL_1", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        return r10 + "\n(Ref: " + str + ")";
    }

    public static final void d(@NotNull String str) {
        i(str, (String) null, (Fragment) null, (String) null, false, (Navigator.OnCompletedListener) null, (MessageBoxFragment.AlertScreenButton) null, 126, (Object) null);
    }

    public static final void e(@NotNull String str, String str2, Fragment fragment, @NotNull String str3) {
        i(str, str2, fragment, str3, false, (Navigator.OnCompletedListener) null, (MessageBoxFragment.AlertScreenButton) null, 112, (Object) null);
    }

    public static final void f(@NotNull String str, String str2, Fragment fragment, @NotNull String str3, boolean z10) {
        i(str, str2, fragment, str3, z10, (Navigator.OnCompletedListener) null, (MessageBoxFragment.AlertScreenButton) null, 96, (Object) null);
    }

    public static final void g(@NotNull String str, String str2, Fragment fragment, @NotNull String str3, boolean z10, Navigator.OnCompletedListener onCompletedListener) {
        i(str, str2, fragment, str3, z10, onCompletedListener, (MessageBoxFragment.AlertScreenButton) null, 64, (Object) null);
    }

    public static final void h(@NotNull String str, String str2, Fragment fragment, @NotNull String str3, boolean z10, Navigator.OnCompletedListener onCompletedListener, MessageBoxFragment.AlertScreenButton alertScreenButton) {
        MessageBoxFragmentData autoDismissOnHrefClick = new MessageBoxFragmentData().setTitle(str2).setMessage(str).setScreenName(str3).setAutoDismissOnHrefClick(z10);
        if (alertScreenButton != null) {
            autoDismissOnHrefClick.setButton(alertScreenButton);
        }
        autoDismissOnHrefClick.addCloseButton();
        g3.K(new b8().init(autoDismissOnHrefClick), fragment, Navigator.AnimationType.FADE_IN_OUT, onCompletedListener);
    }

    public static /* synthetic */ void i(String str, String str2, Fragment fragment, String str3, boolean z10, Navigator.OnCompletedListener onCompletedListener, MessageBoxFragment.AlertScreenButton alertScreenButton, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = "";
        }
        MessageBoxFragment.AlertScreenButton alertScreenButton2 = null;
        Fragment fragment2 = (i10 & 4) != 0 ? null : fragment;
        if ((i10 & 8) != 0) {
            str3 = "sn.error-message";
        }
        String str4 = str3;
        boolean z11 = (i10 & 16) != 0 ? false : z10;
        Navigator.OnCompletedListener onCompletedListener2 = (i10 & 32) != 0 ? null : onCompletedListener;
        if ((i10 & 64) == 0) {
            alertScreenButton2 = alertScreenButton;
        }
        h(str, str2, fragment2, str4, z11, onCompletedListener2, alertScreenButton2);
    }

    public static final void j(@NotNull Error error) {
        MessageBoxFragment.AlertScreenButton alertScreenButton;
        String str;
        if (!f28815b) {
            boolean z10 = true;
            f28815b = true;
            if (((short) PKRBuyInRegErrorCode.PKRBIREC_FrNotAllowedSharedLiquidity.swigValue()) == error.getCode()) {
                alertScreenButton = new MessageBoxFragment.AlertScreenButton(Translation.translate("TXTCLI_Verify_My_Account"), "verifyMyAccount", new y0());
            } else {
                alertScreenButton = null;
            }
            MessageBoxFragment.AlertScreenButton alertScreenButton2 = alertScreenButton;
            String message = error.getMessage();
            if (message.length() != 0) {
                z10 = false;
            }
            if (z10) {
                short code = error.getCode();
                str = c("PKR-BP " + code);
            } else {
                str = message;
            }
            h(str, f0.A0().getAppName(), (Fragment) null, "sn.error-message", false, new a(), alertScreenButton2);
        }
    }

    /* access modifiers changed from: private */
    public static final void k() {
        sd.a.h("sn.r2d.verify-account-id-scan");
        i.j().g((Fragment) null, u0.I("sn.verify-account-idscan"));
    }
}
