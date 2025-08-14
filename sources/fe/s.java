package fe;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.pokerstars.mpbba.api.components.MessageBoxFragment;
import com.pokerstars.mpsrv.Authentication;
import com.pokerstars.mpsrv.PYRPinStatus;
import com.pokerstars.mpsrv.Translation;
import com.pokerstars.mpsrv.mpsrvConstants;
import fe.i;
import java.util.ArrayList;
import ld.m1;
import ld.o1;
import nf.d;
import org.jetbrains.annotations.NotNull;
import we.j;
import we.m0;

public final class s extends b {

    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f25378a;

        /* JADX WARNING: Can't wrap try/catch for region: R(11:0|1|2|3|4|5|6|7|8|9|11) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
        static {
            /*
                com.pokerstars.mpsrv.PYRPinStatus[] r0 = com.pokerstars.mpsrv.PYRPinStatus.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.pokerstars.mpsrv.PYRPinStatus r1 = com.pokerstars.mpsrv.PYRPinStatus.PYRPS_NotCreated     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.pokerstars.mpsrv.PYRPinStatus r1 = com.pokerstars.mpsrv.PYRPinStatus.PYRPS_EnabledStarsPin     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.pokerstars.mpsrv.PYRPinStatus r1 = com.pokerstars.mpsrv.PYRPinStatus.PYRPS_Created     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                com.pokerstars.mpsrv.PYRPinStatus r1 = com.pokerstars.mpsrv.PYRPinStatus.PYRPS_EnabledRSA     // Catch:{ NoSuchFieldError -> 0x002b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                f25378a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: fe.s.a.<clinit>():void");
        }
    }

    public s() {
        super("pin-onboarding-style");
    }

    /* access modifiers changed from: private */
    public static final void B(s sVar, View view) {
        sVar.t(i.d.CHANGE_PIN_CONFIRM);
    }

    /* access modifiers changed from: private */
    public static final void C(s sVar, View view) {
        int i10;
        PYRPinStatus starsPinStatus = Authentication.getStarsPinStatus();
        if (starsPinStatus == null) {
            i10 = -1;
        } else {
            i10 = a.f25378a[starsPinStatus.ordinal()];
        }
        if (i10 == 1) {
            sVar.t(i.d.CREATE_PIN);
        } else if (i10 == 2 || i10 == 3) {
            sVar.t(i.d.CHANGE_PIN_STATE);
        } else if (i10 != 4) {
            String str = "R.id.pin_onboarding_second_button click - Wrong StarsPinStatus - " + starsPinStatus.name();
            j.a(str, new Throwable(str));
        } else {
            sVar.D();
        }
    }

    private final void D() {
        i h10 = h();
        if (h10 != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new MessageBoxFragment.AlertScreenButton(Translation.translate("TXTWCL_Disable_RSA_Token"), "disable-rsa-token", new r()));
            arrayList.add(new MessageBoxFragment.AlertScreenButton(Translation.translate("TXTCLI_Cancel"), mpsrvConstants.PYRBEButtonNameCancel, (Runnable) null));
            h10.y1(Translation.translate("TXTCLI_Please_disable_your_RSA_Securi_ELL"), Translation.translate("TXTWCL_Disable_RSA_Token"), arrayList);
        }
    }

    /* access modifiers changed from: private */
    public static final void E() {
        i.f25346j0.f(true);
    }

    public View m(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(o1.fragment_pin_onboarding, viewGroup, false);
    }

    public void n() {
    }

    public void x(@NotNull View view) {
        TextView textView = (TextView) view.findViewById(m1.pin_onboarding_second_text);
        if (textView != null) {
            m0.j(m0.f28724a, textView, h(), "TXTMOB_A_Xa_hrefXXN0XXPINX_aX_is_a_6__ELL", d.f39372a.c("resolve/mc_security"), (String) null, (String) null, (String) null, (String) null, 240, (Object) null);
        }
        View findViewById = view.findViewById(m1.pin_onboarding_first_button);
        if (findViewById != null) {
            findViewById.setOnClickListener(new p(this));
        }
        View findViewById2 = view.findViewById(m1.pin_onboarding_second_button);
        if (findViewById2 != null) {
            findViewById2.setOnClickListener(new q(this));
        }
    }
}
