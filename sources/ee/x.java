package ee;

import ae.h1;
import ae.o3;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.URLUtil;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.pokerstars.casinog.fragments.q;
import com.pokerstars.casinog.views.PinView;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.a1;
import com.pokerstars.mf.a3;
import com.pokerstars.mf.g9;
import com.pokerstars.mf.k1;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.y7;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.utils.NoSelectionLinkMovementMethod;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mpsrv.Error;
import com.pokerstars.mpsrv.PYRLoginAction;
import com.pokerstars.mpsrv.PYRWebTokenType;
import java.lang.ref.WeakReference;
import java.util.List;
import jf.a;
import jf.l;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m0;
import kotlin.jvm.internal.t;
import ld.f0;
import org.jetbrains.annotations.NotNull;
import we.g0;
import we.h;
import we.i2;
import we.p1;

public final class x extends q {
    @NotNull
    public static final a Y = new a((DefaultConstructorMarker) null);
    @NotNull
    private static String Z = "";

    /* renamed from: a0  reason: collision with root package name */
    private static boolean f25293a0;
    /* access modifiers changed from: private */
    public PinView O;
    /* access modifiers changed from: private */
    public String P;
    /* access modifiers changed from: private */
    public String Q;
    @NotNull
    private PYRLoginAction R = PYRLoginAction.PYRLA_None;
    /* access modifiers changed from: private */
    public long S;
    /* access modifiers changed from: private */
    public h1 T;
    /* access modifiers changed from: private */
    public final boolean X = k1.PIN_EFFECTS.on();

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final x a(@NotNull String str, @NotNull String str2, int i10) {
            x xVar = new x();
            Bundle bundle = new Bundle();
            bundle.putString("ARG_LOGIN", str);
            bundle.putString("ARG_PASSWORD", str2);
            bundle.putInt("ARG_LOGIN_ACTION_SWIG", i10);
            xVar.setArguments(bundle);
            return xVar;
        }
    }

    public final class b implements PinView.a.C0475a {
        public b() {
        }

        public void a(@NotNull CharSequence charSequence) {
            Button button;
            if (charSequence.length() == 6) {
                i2 i2Var = i2.f28687a;
                h1 G0 = x.this.T;
                if (G0 != null) {
                    button = G0.f19603e;
                } else {
                    button = null;
                }
                i2Var.y(button);
            }
        }

        public void b() {
            i2 i2Var = i2.f28687a;
            h1 G0 = x.this.T;
            i2Var.y(G0 != null ? G0.f19603e : null);
        }
    }

    public static final class c extends k {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ x f25295b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ WeakReference<x> f25296c;

        static final class a extends t implements Function0<Unit> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ c f25297l;

            /* renamed from: m  reason: collision with root package name */
            final /* synthetic */ String f25298m;

            /* renamed from: n  reason: collision with root package name */
            final /* synthetic */ x f25299n;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(c cVar, String str, x xVar) {
                super(0);
                this.f25297l = cVar;
                this.f25298m = str;
                this.f25299n = xVar;
            }

            public final void invoke() {
                c.super.H(this.f25298m);
                this.f25299n.O0();
            }
        }

        static final class b extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ Error f25300l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            b(Error error) {
                super(0);
                this.f25300l = error;
            }

            @NotNull
            public final String invoke() {
                Error error = this.f25300l;
                return "Mf - onLoginError: " + error;
            }
        }

        c(x xVar, WeakReference<x> weakReference) {
            this.f25295b = xVar;
            this.f25296c = weakReference;
        }

        /* access modifiers changed from: private */
        public static final void g0(x xVar) {
            PinView J0 = xVar.O;
            if (J0 != null) {
                J0.o();
            }
        }

        /* access modifiers changed from: private */
        public static final void h0(x xVar) {
            PinView J0 = xVar.O;
            if (J0 != null) {
                J0.o();
            }
        }

        public void H(@NotNull String str) {
            if (this.f25295b.X) {
                PinView J0 = this.f25295b.O;
                if (J0 != null) {
                    J0.n(new a(this, str, this.f25295b));
                    return;
                }
                return;
            }
            super.H(str);
            this.f25295b.O0();
        }

        public void b0(@NotNull Error error, @NotNull PYRLoginAction pYRLoginAction, @NotNull String str) {
            boolean z10;
            o3 o3Var;
            PinView b10;
            Error error2 = error;
            PYRLoginAction pYRLoginAction2 = pYRLoginAction;
            super.b0(error, pYRLoginAction, str);
            this.f25295b.O0();
            a3.v(a3.f30956a, this, (com.pokerstars.mf.f) null, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new b(error2), 7, (Object) null);
            if (error.getRequestId() == this.f25295b.S) {
                x xVar = this.f25296c.get();
                if (pYRLoginAction2 != PYRLoginAction.PYRLA_None) {
                    if (this.f25295b.X) {
                        f0.M.postDelayed(new z(this.f25295b), 200);
                    }
                    f0.A0().K0(error2, pYRLoginAction2, str);
                } else if (xVar != null) {
                    String errStr = error.getErrStr();
                    if (errStr == null || errStr.length() == 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (!z10) {
                        h.j(errStr, this.f25295b, true, (Runnable) null, (List) null, 0, (String) null, 120, (Object) null);
                        if (this.f25295b.X) {
                            f0.M.postDelayed(new y(this.f25295b), 200);
                        }
                    }
                    h1 G0 = this.f25295b.T;
                    if (G0 != null && (o3Var = G0.f19605g) != null && (b10 = o3Var.b()) != null) {
                        b10.t(0);
                    }
                }
            }
        }
    }

    static final class d extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ x f25301l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(x xVar) {
            super(0);
            this.f25301l = xVar;
        }

        @NotNull
        public final String invoke() {
            x xVar = this.f25301l;
            return "Mf - onDestroyView " + xVar;
        }
    }

    static final class e extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ x f25302l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ String f25303m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(x xVar, String str) {
            super(0);
            this.f25302l = xVar;
            this.f25303m = str;
        }

        public final void invoke() {
            x xVar = this.f25302l;
            MfRAMService R1 = MfRAMService.R1();
            String H0 = this.f25302l.P;
            String str = null;
            if (H0 == null) {
                H0 = null;
            }
            String I0 = this.f25302l.Q;
            if (I0 != null) {
                str = I0;
            }
            xVar.S = R1.U5(H0, str, this.f25303m);
        }
    }

    public static final class f implements a1 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ m0<String> f25304a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ x f25305b;

        f(m0<String> m0Var, x xVar) {
            this.f25304a = m0Var;
            this.f25305b = xVar;
        }

        public void a(Object obj, Object obj2, Error error) {
            if (g9.o(error, obj2)) {
                this.f25304a.f39149a = String.valueOf(obj2);
                if (!URLUtil.isValidUrl((String) this.f25304a.f39149a)) {
                    this.f25304a.f39149a = "";
                }
                this.f25305b.T0((String) this.f25304a.f39149a);
                return;
            }
            this.f25305b.T0((String) this.f25304a.f39149a);
        }
    }

    private final boolean P0() {
        PYRLoginAction pYRLoginAction = this.R;
        return pYRLoginAction == PYRLoginAction.PYRLA_RequestPinTemp || pYRLoginAction == PYRLoginAction.PYRLA_RequestPinTempSMS;
    }

    /* access modifiers changed from: private */
    public static final void Q0(h1 h1Var, x xVar, View view) {
        String pin = h1Var.f19605g.b().getPin();
        if (!r.E(pin)) {
            i2.l(h1Var.f19605g.b());
            if (xVar.X) {
                PinView pinView = xVar.O;
                if (pinView != null) {
                    pinView.l(new e(xVar, pin));
                    return;
                }
                return;
            }
            MfRAMService R1 = MfRAMService.R1();
            String str = xVar.P;
            String str2 = null;
            if (str == null) {
                str = null;
            }
            String str3 = xVar.Q;
            if (str3 != null) {
                str2 = str3;
            }
            xVar.S = R1.U5(str, str2, pin);
        }
    }

    /* access modifiers changed from: private */
    public static final void R0(PinView pinView) {
        PinView.u(pinView, 0, 1, (Object) null);
    }

    private final void S0() {
        m0 m0Var = new m0();
        m0Var.f39149a = "";
        g9.n().z("mc_faq", PYRWebTokenType.PYRT_None, true, new f(m0Var, this));
    }

    /* access modifiers changed from: private */
    public final void T0(String str) {
        h1 h1Var = this.T;
        if (h1Var != null) {
            h1Var.f19601c.setText(p1.n(z2.r("TXTWCL_If_you_havenXt_received_a_PIN__ELL", str, (String) null, (String) null, (String) null, (String) null, 60, (Object) null)));
            h1Var.f19601c.setOnClickListener((View.OnClickListener) null);
            h1Var.f19601c.setMovementMethod(NoSelectionLinkMovementMethod.Companion.getInstance());
        }
    }

    public final void O0() {
        o3 o3Var;
        PinView b10;
        Z = "";
        h1 h1Var = this.T;
        if (h1Var != null && (o3Var = h1Var.f19605g) != null && (b10 = o3Var.b()) != null) {
            b10.z("");
        }
    }

    @NotNull
    public String i0() {
        return P0() ? "sn.temporary-pin-prompt" : "sn.pin-prompt";
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        h1 c10 = h1.c(layoutInflater, viewGroup, false);
        this.T = c10;
        return c10.b();
    }

    public void onDestroyView() {
        h1 h1Var = this.T;
        if (h1Var != null) {
            h1Var.f19605g.b().setListener((PinView.a.C0475a) null);
        }
        this.T = null;
        super.onDestroyView();
        a3.v(a3.f30956a, this, (com.pokerstars.mf.f) null, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new d(this), 7, (Object) null);
    }

    public void onSaveInstanceState(@NotNull Bundle bundle) {
        boolean z10;
        o3 o3Var;
        PinView b10;
        String str;
        o3 o3Var2;
        PinView b11;
        if (g0.F() && k1.RESPONSIVE_TABLET_ORIENTATION.on()) {
            h1 h1Var = this.T;
            if (h1Var == null || (o3Var2 = h1Var.f19605g) == null || (b11 = o3Var2.b()) == null || (str = b11.getPin()) == null) {
                str = "";
            }
            Z = str;
        }
        h1 h1Var2 = this.T;
        if (h1Var2 == null || (o3Var = h1Var2.f19605g) == null || (b10 = o3Var.b()) == null) {
            z10 = false;
        } else {
            z10 = b10.getPinVisible();
        }
        f25293a0 = z10;
        super.onSaveInstanceState(bundle);
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        String str;
        int i10;
        String str2;
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.P = arguments.getString("ARG_LOGIN", "");
            this.Q = arguments.getString("ARG_PASSWORD", "");
            this.R = PYRLoginAction.swigToEnum(arguments.getInt("ARG_LOGIN_ACTION_SWIG"));
        }
        h1 h1Var = this.T;
        if (h1Var != null) {
            this.O = h1Var.f19605g.b();
            PinView b10 = h1Var.f19605g.b();
            b10.setupViews(6);
            b10.setListener(new b());
            TextView textView = h1Var.f19600b;
            if (P0()) {
                String r10 = z2.r("TXTCLI_A_temporary_PIN_has_been_set_o_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
                if (this.R == PYRLoginAction.PYRLA_RequestPinTempSMS) {
                    str2 = z2.r("TXTMOB_WeXve_sent_a_text_message_to_y_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
                } else {
                    str2 = z2.r("TXTCLI_Please_check_your_email_for_in_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
                }
                str = r10 + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + str2;
            } else {
                str = z2.r("TXTCLI_Enter_PokerStars_PIN", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
            }
            textView.setText(str);
            if (this.R == PYRLoginAction.PYRLA_RequestPinTempSMS) {
                S0();
            } else {
                we.m0.j(we.m0.f28724a, h1Var.f19601c, this, "TXTCLI_If_you_have_forgotten_your_PIN_ELL", "pokerstars://recover_pin", (String) null, (String) null, (String) null, (String) null, 240, (Object) null);
            }
            h1Var.f19603e.setText(z2.f31909a.f());
            h1Var.f19603e.setOnClickListener(new v(h1Var, this));
            ImageView imageView = h1Var.f19602d;
            if (k1.TRUST_ICON.on()) {
                i10 = 0;
            } else {
                i10 = 8;
            }
            imageView.setVisibility(i10);
            PinView b11 = h1Var.f19605g.b();
            b11.I(f25293a0);
            b11.setFocus(true);
            if (true ^ r.E(Z)) {
                b11.z(Z);
            }
            f0.M.postDelayed(new w(b11), 500);
        }
    }

    public boolean shouldClose() {
        O0();
        l.K(l.f38944o.a(), (a.C0674a) null, 1, (Object) null);
        return super.shouldClose();
    }

    public void y0(@NotNull View view) {
        super.y0(view);
        com.pokerstars.casinog.views.d.K(view, y7.f("pin-style"));
    }

    /* access modifiers changed from: protected */
    @NotNull
    public t6 z0() {
        return new c(this, new WeakReference(this));
    }
}
