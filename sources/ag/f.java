package ag;

import com.pokerstars.casinog.fragments.o8;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.v1;
import com.pokerstars.mf.y6;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import org.jetbrains.annotations.NotNull;

public final class f {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final f f29178a = new f();

    private f() {
    }

    public final void a() {
        if (v1.d("Loyalty_Mobile_MyRewards", false, 2, (Object) null)) {
            y6.l("sn.starsrewards.game", y6.b.DIALOG, StyleConstants.StyleNames.PLATFORM_SCREEN_BIG_DIALOG_STYLE);
        } else if (!MfRAMService.R1().j4()) {
            y6.l("sn.starsrewards.optin", y6.b.DIALOG, StyleConstants.StyleNames.PLATFORM_SCREEN_BIG_DIALOG_STYLE);
        } else if (!g3.W("MfRewardWidgetDialog")) {
            g3.H(new o8(), Navigator.AnimationType.FADE_IN_OUT, (Navigator.OnCompletedListener) null, 4, (Object) null);
        }
    }
}
