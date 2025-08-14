package ce;

import ae.l1;
import android.os.Bundle;
import android.text.InputFilter;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.pokerstars.casinog.fragments.o;
import com.pokerstars.casinog.views.MfErrorView;
import com.pokerstars.casinog.views.d;
import com.pokerstars.mf.l8;
import com.pokerstars.mf.r6;
import com.pokerstars.mf.r9;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y7;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mpsrv.Authentication;
import com.pokerstars.mpsrv.Error;
import com.pokerstars.mpsrv.PYRLoginAction;
import com.pokerstars.mpsrv.PYRPinAction;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import ld.f0;
import org.jetbrains.annotations.NotNull;
import sk.m;
import we.i2;

public final class g0 extends o {
    @NotNull
    private final String O;
    @NotNull
    private final String P;
    @NotNull
    private final String Q;
    @NotNull
    private final String R;
    @NotNull
    private final r9 S;
    @NotNull
    private String T = "";
    private t6 X;
    private l1 Y;
    /* access modifiers changed from: private */
    public boolean Z = true;
    @NotNull

    /* renamed from: a0  reason: collision with root package name */
    private final m f20755a0 = o.a(a.f20756l);

    static final class a extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        public static final a f20756l = new a();

        a() {
            super(0);
        }

        @NotNull
        public final String invoke() {
            return z2.r("TXTCLI_You_have_already_used_this_RSA_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        }
    }

    public static final class b extends ue.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ g0 f20757a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ l1 f20758b;

        b(g0 g0Var, l1 l1Var) {
            this.f20757a = g0Var;
            this.f20758b = l1Var;
        }

        public void a(@NotNull String str) {
            if (Intrinsics.a(str, this.f20757a.M0())) {
                this.f20757a.Q0(true);
                this.f20758b.f19801b.setEnabled(false);
                return;
            }
            this.f20757a.S0(z2.r("TXTMOB_Token_Code", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), true);
            this.f20757a.Q0(false);
            this.f20758b.f19801b.setEnabled(true);
        }
    }

    public static final class c extends t6 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ g0 f20759a;

        c(g0 g0Var) {
            this.f20759a = g0Var;
        }

        public void H(@NotNull String str) {
            this.f20759a.Z = false;
            this.f20759a.L0().k();
        }

        public void b0(@NotNull Error error, @NotNull PYRLoginAction pYRLoginAction, @NotNull String str) {
            this.f20759a.Z = false;
            Authentication.requestLogout(true);
            this.f20759a.L0().onClose();
        }
    }

    public g0(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull r9 r9Var) {
        this.O = str;
        this.P = str2;
        this.Q = str3;
        this.R = str4;
        this.S = r9Var;
    }

    private final String K0() {
        return (String) this.f20755a0.getValue();
    }

    /* access modifiers changed from: private */
    public static final void N0(g0 g0Var, l1 l1Var, View view) {
        if (g0Var.T0()) {
            g0Var.P0(false);
            g0Var.T = String.valueOf(l1Var.f19803d.getText());
            sd.c.f28159a.q("continue");
            if (Intrinsics.a(g0Var.O, "ENABLE")) {
                g0Var.Z = false;
                new r6(g0Var.S).f(g0Var.P, g0Var.T, PYRPinAction.PYRPA_Enable, g0Var.R);
            }
            if (Intrinsics.a(g0Var.O, "RECONNECT")) {
                new r6(g0Var.S).k(g0Var.P, g0Var.T);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void O0(TextInputEditText textInputEditText) {
        i2.f28687a.t(textInputEditText);
    }

    /* access modifiers changed from: private */
    public final void Q0(boolean z10) {
        MfErrorView mfErrorView;
        l1 l1Var = this.Y;
        if (l1Var != null && (mfErrorView = l1Var.f19802c) != null) {
            if (z10) {
                mfErrorView.b(K0());
            } else {
                mfErrorView.a();
            }
        }
    }

    private final void R0(TextInputLayout textInputLayout, String str, boolean z10) {
        String str2;
        textInputLayout.setHint((CharSequence) str);
        if (z10) {
            str2 = null;
        } else {
            str2 = StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX;
        }
        textInputLayout.setError(str2);
        textInputLayout.setExpandedHintEnabled(z10);
        EditText editText = textInputLayout.getEditText();
        if (editText != null) {
            editText.setHint((CharSequence) null);
        }
    }

    /* access modifiers changed from: private */
    public final void S0(String str, boolean z10) {
        l1 l1Var = this.Y;
        if (l1Var != null) {
            R0(l1Var.f19806g, str, z10);
        }
    }

    private final boolean T0() {
        l1 l1Var = this.Y;
        if (l1Var == null) {
            return true;
        }
        if (r.E(String.valueOf(l1Var.f19803d.getText()))) {
            S0(z2.r("TXTMOB_Field_cannot_be_empty", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), false);
        } else if (String.valueOf(l1Var.f19803d.getText()).length() == 6) {
            return true;
        } else {
            String r10 = z2.r("TXTMOB_Min_characters", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
            S0(r10 + ": 6", false);
        }
        return false;
    }

    @NotNull
    public final r9 L0() {
        return this.S;
    }

    @NotNull
    public final String M0() {
        return this.Q;
    }

    public final void P0(boolean z10) {
        l1 l1Var = this.Y;
        Button button = l1Var != null ? l1Var.f19801b : null;
        if (button != null) {
            button.setEnabled(z10);
        }
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        l1 c10 = l1.c(layoutInflater, viewGroup, false);
        this.Y = c10;
        return c10.b();
    }

    public void onDestroy() {
        t6 t6Var = this.X;
        if (t6Var != null) {
            t6Var.b();
        }
        this.X = null;
        super.onDestroy();
    }

    public void onDestroyView() {
        if (this.Z) {
            Authentication.requestLogout(true);
        }
        this.Y = null;
        super.onDestroyView();
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        sd.c.f28159a.C("sn.confirm_address");
        l1 l1Var = this.Y;
        if (l1Var != null) {
            l1Var.f19808i.setText(z2.r("TXTCLI_Enable_RSA_Security_Token", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            if (Intrinsics.a(this.O, "ENABLE")) {
                this.Z = false;
                l1Var.f19807h.setText(z2.r("TXTMOB_To_activate_your_RSA_Security__ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            } else {
                l1Var.f19807h.setText(z2.r("TXTMOB_Final_stepX_please_wait_until__ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            }
            Button button = l1Var.f19801b;
            l8 l8Var = l8.f31330a;
            button.setTag(l8Var.m(), "continue");
            button.setOnClickListener(new e0(this, l1Var));
            TextInputEditText textInputEditText = l1Var.f19803d;
            textInputEditText.setFilters((InputFilter[]) new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(6)});
            textInputEditText.setTag(l8Var.m(), "RSA Token Code");
            textInputEditText.requestFocus();
            f0.M.postDelayed(new f0(textInputEditText), 500);
            textInputEditText.addTextChangedListener(new b(this, l1Var));
            l8Var.q(l1Var.f19801b, l1Var.f19803d);
        }
        this.X = new c(this);
    }

    public void z0(@NotNull View view) {
        d.K(view, w1.L(y7.e().h("@native-action-rsa-dialog-style")));
    }
}
