package ee;

import ae.n1;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import com.google.firebase.remoteconfig.RemoteConfigComponent;
import com.pokerstars.casinog.fragments.r;
import com.pokerstars.casinog.views.d;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.k1;
import com.pokerstars.mf.l8;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.y6;
import com.pokerstars.mf.y7;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.FragmentTagDelegate;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.api.components.MessageBoxFragment;
import com.pokerstars.mpsrv.Authentication;
import com.pokerstars.mpsrv.PYRPinStatus;
import com.pokerstars.mpsrv.mpsrvConstants;
import hf.i;
import hf.u0;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import le.m0;
import org.jetbrains.annotations.NotNull;

public final class f0 extends r implements FragmentTagDelegate {
    @NotNull

    /* renamed from: k0  reason: collision with root package name */
    public static final a f25243k0 = new a((DefaultConstructorMarker) null);
    private final boolean Z;

    /* renamed from: a0  reason: collision with root package name */
    private boolean f25244a0;

    /* renamed from: f0  reason: collision with root package name */
    private n1 f25245f0;
    @NotNull

    /* renamed from: g0  reason: collision with root package name */
    private String f25246g0;
    @NotNull

    /* renamed from: h0  reason: collision with root package name */
    private PYRPinStatus f25247h0;

    /* renamed from: i0  reason: collision with root package name */
    private Authentication.Listener f25248i0;
    /* access modifiers changed from: private */

    /* renamed from: j0  reason: collision with root package name */
    public boolean f25249j0;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean a() {
            return g3.W("NativeRSATokenLandingFragment");
        }

        @NotNull
        public final f0 b() {
            return new f0();
        }
    }

    public static final class b extends t6 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ f0 f25250a;

        b(f0 f0Var) {
            this.f25250a = f0Var;
        }

        public void H(@NotNull String str) {
            if (Authentication.getRsaStatus() == PYRPinStatus.PYRPS_EnabledRSA) {
                g3.h(this.f25250a, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null, 4, (Object) null);
            }
        }

        public void J() {
            if (k1.RESET_TO_LOBBY_ON_LOGOUT.off()) {
                g3.h(this.f25250a, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null, 4, (Object) null);
            }
        }
    }

    public static final class c extends Authentication.Listener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ f0 f25251a;

        c(f0 f0Var) {
            this.f25251a = f0Var;
        }

        public void onActivateRsa(long j10) {
            super.onActivateRsa(j10);
            this.f25251a.q1();
        }

        public void onChangeRsaState(long j10) {
            super.onChangeRsaState(j10);
            this.f25251a.q1();
            if (this.f25251a.f25249j0 && Authentication.getRsaStatus() == PYRPinStatus.PYRPS_Created) {
                g3.h(this.f25251a, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null, 4, (Object) null);
            }
        }

        public void onLogin(long j10, @NotNull String str) {
            super.onLogin(j10, str);
            this.f25251a.q1();
        }

        public void onValidateRsaSerialNumber(long j10) {
            super.onValidateRsaSerialNumber(j10);
            this.f25251a.q1();
        }
    }

    public f0() {
        boolean z10;
        PYRPinStatus rsaStatus = Authentication.getRsaStatus();
        PYRPinStatus pYRPinStatus = PYRPinStatus.PYRPS_Unknown;
        if (rsaStatus == pYRPinStatus || Authentication.getRsaStatus() == PYRPinStatus.PYRPS_NotCreated) {
            z10 = false;
        } else {
            z10 = true;
        }
        this.Z = z10;
        this.f25246g0 = "ACTIVATE";
        this.f25247h0 = pYRPinStatus;
    }

    private final void f1() {
        String str;
        n1 n1Var = this.f25245f0;
        if (n1Var != null && this.f25247h0 != Authentication.getRsaStatus()) {
            this.f25247h0 = Authentication.getRsaStatus();
            Button button = n1Var.f19898c;
            p1(button, this.Z);
            if (Authentication.getRsaStatus() == PYRPinStatus.PYRPS_NotCreated) {
                str = z2.r("TXTCLI_Enable_RSA_Security_Token", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
            } else if (Authentication.getRsaStatus() == PYRPinStatus.PYRPS_Created || Authentication.getRsaStatus() == PYRPinStatus.PYRPS_EnabledStarsPin) {
                str = z2.r("TXTCLI_Enable_RSA_Security_Token", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
            } else {
                str = z2.r("TXTMOB_Disable_RSA_Security_Token", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
            }
            button.setText(str);
            button.invalidate();
            Button button2 = n1Var.f19897b;
            p1(button2, !this.Z);
            button2.invalidate();
        }
    }

    private final void g1() {
        i.j().g(this, u0.J("sn.vip", y6.b.PUSHED));
    }

    @NotNull
    public static final f0 h1() {
        return f25243k0.b();
    }

    /* access modifiers changed from: private */
    public static final void i1(f0 f0Var, View view) {
        if (Authentication.getStarsPinStatus() == PYRPinStatus.PYRPS_EnabledStarsPin) {
            f0Var.f25246g0 = "ACTIVATE";
            f0Var.l1();
            return;
        }
        f0Var.o1("ACTIVATE");
    }

    /* access modifiers changed from: private */
    public static final void j1(f0 f0Var, View view) {
        if (Authentication.getStarsPinStatus() == PYRPinStatus.PYRPS_EnabledStarsPin) {
            f0Var.f25246g0 = "ENABLE";
            f0Var.l1();
            return;
        }
        f0Var.o1("ENABLE");
    }

    /* access modifiers changed from: private */
    public static final void k1(f0 f0Var, View view) {
        f0Var.g1();
    }

    private final void l1() {
        List m10 = r.m(new MessageBoxFragment.AlertScreenButton(z2.r("TXTCLI_Cancel", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), mpsrvConstants.PYRBEButtonNameCancel, (Runnable) null), new MessageBoxFragment.AlertScreenButton(z2.r("TXTCLI_Disable_PIN", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), mpsrvConstants.PYRErrorContextDisablePin, new d0(this)));
        we.f0.m(we.f0.f28664a, z2.r("TXTMOB_To_activate_your_RSA_security__ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), false, z2.r("TXTCLI_Disable_PIN", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), false, true, "@rsa-disable-pin-dialog-style", m10, 10, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void m1(f0 f0Var) {
        f0Var.n1();
    }

    private final void n1() {
        this.f25244a0 = true;
        i.j().g(this, u0.J("sn.pin-disable", y6.b.PUSHED));
    }

    private final void o1(String str) {
        m0.f26952a.a();
        i.j().g(this, u0.K("sn.rsatoken-action", str, y6.b.ADAPT));
    }

    private final void p1(Button button, boolean z10) {
        float f10;
        button.setEnabled(z10);
        if (!button.isEnabled()) {
            f10 = 0.5f;
        } else {
            f10 = 1.0f;
        }
        button.setAlpha(f10);
    }

    /* access modifiers changed from: private */
    public final void q1() {
        ld.f0.M.postDelayed(new e0(this), 1000);
    }

    /* access modifiers changed from: private */
    public static final void r1(f0 f0Var) {
        f0Var.f1();
    }

    public List<View> getLeftButtons() {
        return null;
    }

    @NotNull
    public String getTitleText() {
        return z2.r("TXTCLI_RSA_Security_Token", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
    }

    @NotNull
    public String getUniqueCustomFragmentTag() {
        return "NativeRSATokenLandingFragment";
    }

    @NotNull
    public String i0() {
        return "sn.rsatoken-native-landing";
    }

    public boolean onBackPressed() {
        return shouldClose();
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        n1 c10 = n1.c(layoutInflater, viewGroup, false);
        this.f25245f0 = c10;
        return c10.b();
    }

    public void onDestroyView() {
        this.f25245f0 = null;
        Authentication.Listener listener = this.f25248i0;
        if (listener != null) {
            listener.delete();
        }
        this.f25248i0 = null;
        super.onDestroyView();
    }

    public void onFragmentFocusChanged(boolean z10) {
        n1 n1Var;
        super.onFragmentFocusChanged(z10);
        if (z10 && this.f25244a0 && Authentication.getStarsPinStatus() != PYRPinStatus.PYRPS_EnabledStarsPin) {
            this.f25244a0 = false;
            o1(this.f25246g0);
        }
        if (z10 && (n1Var = this.f25245f0) != null) {
            l8.f31330a.q(n1Var.f19898c, n1Var.f19899d, n1Var.f19897b);
        }
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        boolean z10;
        super.onViewCreated(view, bundle);
        d.K(view, y7.f("native-rsa-token-landing-style"));
        if (Authentication.getRsaStatus() == PYRPinStatus.PYRPS_EnabledRSA) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.f25249j0 = z10;
        n1 n1Var = this.f25245f0;
        if (n1Var != null) {
            n1Var.f19902g.setVisibility(8);
            Button button = n1Var.f19897b;
            l8 l8Var = l8.f31330a;
            button.setTag(l8Var.m(), RemoteConfigComponent.ACTIVATE_FILE_NAME);
            p1(button, !this.Z);
            button.setOnClickListener(new a0(this));
            Button button2 = n1Var.f19898c;
            button2.setTag(l8Var.m(), "changeState");
            p1(button2, this.Z);
            button2.setOnClickListener(new b0(this));
            f1();
            Button button3 = n1Var.f19899d;
            button3.setTag(l8Var.m(), "order");
            p1(button3, true ^ this.Z);
            button3.setOnClickListener(new c0(this));
            n1Var.f19907l.setText(z2.r("TXTCLI_Note_that_you_remain_solely_re_ELL_1", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            n1Var.f19906k.setText(z2.r("TXTMOB_The_RSA_Security_Token_will_up_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
        }
        this.f25248i0 = new c(this);
    }

    public boolean shouldClose() {
        g3.h(this, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null, 4, (Object) null);
        return true;
    }

    public boolean showLeftBackButton() {
        return true;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public t6 z0() {
        return new b(this);
    }
}
