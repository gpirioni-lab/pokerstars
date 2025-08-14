package cf;

import ae.m1;
import ag.b;
import android.content.Context;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.method.PasswordTransformationMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import ce.g0;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.fragments.b8;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.f4;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.l8;
import com.pokerstars.mf.r6;
import com.pokerstars.mf.r9;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.api.components.MessageBoxFragment;
import com.pokerstars.mpsrv.Authentication;
import com.pokerstars.mpsrv.PYRPinAction;
import com.pokerstars.mpsrv.PYRPinStatus;
import com.pokerstars.mpsrv.mpsrvConstants;
import ge.m;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ld.j1;
import ld.k1;
import org.jetbrains.annotations.NotNull;
import we.f0;
import we.i2;
import wf.b1;
import wf.d1;
import wf.g;
import wf.m0;
import wf.o0;
import wf.r0;
import wf.s0;
import wf.x0;
import wf.y0;

public final class a4 extends i0 implements r9 {
    @NotNull
    public static final a Z = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: a0  reason: collision with root package name */
    public static a.C0464a f29343a0;
    /* access modifiers changed from: private */

    /* renamed from: f0  reason: collision with root package name */
    public static ag.b f29344f0;
    private final TextInputEditText A;
    @NotNull
    private final m0 B;
    @NotNull
    private final String C;
    @NotNull
    private final d1 D;
    private final TextInputLayout E;
    private final TextInputEditText F;
    @NotNull
    private final m0 G;
    @NotNull
    private final String H;
    @NotNull
    private final d1 I;
    private final TextInputLayout K;
    private final TextInputEditText L;
    @NotNull
    private final String O;
    @NotNull
    private final o0 P;
    @NotNull
    private final d1 Q;
    private final TextInputLayout R;
    private final TextInputEditText S;
    @NotNull
    private final m0 T;
    @NotNull
    private final String X;
    @NotNull
    private d1 Y;
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private final m1 f29345l;

    /* renamed from: m  reason: collision with root package name */
    private final boolean f29346m;

    /* renamed from: n  reason: collision with root package name */
    private final boolean f29347n;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private String f29348o;
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    private String f29349p;
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    private String f29350q;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    public String f29351r;
    @NotNull

    /* renamed from: s  reason: collision with root package name */
    private String f29352s;
    @NotNull

    /* renamed from: t  reason: collision with root package name */
    private PYRPinAction f29353t;

    /* renamed from: u  reason: collision with root package name */
    private g0 f29354u;

    /* renamed from: v  reason: collision with root package name */
    private r6 f29355v;

    /* renamed from: w  reason: collision with root package name */
    private boolean f29356w;
    @NotNull

    /* renamed from: x  reason: collision with root package name */
    private final String f29357x;
    /* access modifiers changed from: private */

    /* renamed from: y  reason: collision with root package name */
    public final boolean f29358y;

    /* renamed from: z  reason: collision with root package name */
    private final TextInputLayout f29359z;

    public static final class a {

        /* renamed from: cf.a4$a$a  reason: collision with other inner class name */
        public static final class C0464a implements b.a {
            @NotNull

            /* renamed from: a  reason: collision with root package name */
            private WeakReference<a4> f29360a = new WeakReference<>((Object) null);

            public void a() {
                a4 a4Var = this.f29360a.get();
                if (a4Var != null) {
                    a4Var.r0(true);
                }
            }

            public final void b(a4 a4Var) {
                this.f29360a = new WeakReference<>(a4Var);
            }

            public Fragment getFragment() {
                a4 a4Var = this.f29360a.get();
                if (a4Var != null) {
                    return a4Var.u();
                }
                return null;
            }

            public void onSuccess(@NotNull String str) {
                a4 a4Var = this.f29360a.get();
                if (a4Var != null) {
                    a4Var.f29351r = str;
                    a4Var.k0();
                }
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ag.b a() {
            return a4.f29344f0;
        }

        public final C0464a b() {
            return a4.f29343a0;
        }

        public final void c(@NotNull a4 a4Var) {
            e(new C0464a());
            C0464a b10 = b();
            if (b10 != null) {
                b10.b(a4Var);
                a aVar = a4.Z;
                aVar.d(new ag.b(new WeakReference(aVar.b())));
                ag.b a10 = aVar.a();
                boolean z10 = true;
                if (a10 == null || !a10.b()) {
                    z10 = false;
                }
                if (!z10) {
                    b10.a();
                }
            }
        }

        public final void d(ag.b bVar) {
            a4.f29344f0 = bVar;
        }

        public final void e(C0464a aVar) {
            a4.f29343a0 = aVar;
        }
    }

    private final class b extends g {
        public b() {
        }

        @NotNull
        public y0 a(@NotNull d1 d1Var, @NotNull b1 b1Var) {
            if (b1Var != b1.Min || a4.this.f29358y) {
                return super.a(d1Var, b1Var);
            }
            return new y0(false, z2.r("TXTMOB_Incorrect_PIN_Code", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
        }
    }

    private final class c extends g {
        public c() {
        }

        @NotNull
        public y0 a(@NotNull d1 d1Var, @NotNull b1 b1Var) {
            if (b1Var == b1.Invalid) {
                return new y0(false, z2.r("TXTCLI_The_password_is_incorrectX", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            }
            return super.a(d1Var, b1Var);
        }
    }

    private final class d extends g {
        public d() {
        }

        @NotNull
        public y0 a(@NotNull d1 d1Var, @NotNull b1 b1Var) {
            if (b1Var != b1.Min || a4.this.f29358y) {
                return super.a(d1Var, b1Var);
            }
            return new y0(false, z2.r("TXTMOB_Incorrect_Token_Code", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
        }
    }

    public /* synthetic */ class e {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f29364a;

        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        static {
            /*
                com.pokerstars.mpsrv.PYRPinStatus[] r0 = com.pokerstars.mpsrv.PYRPinStatus.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.pokerstars.mpsrv.PYRPinStatus r1 = com.pokerstars.mpsrv.PYRPinStatus.PYRPS_EnabledRSA     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.pokerstars.mpsrv.PYRPinStatus r1 = com.pokerstars.mpsrv.PYRPinStatus.PYRPS_Created     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                f29364a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: cf.a4.e.<clinit>():void");
        }
    }

    public static final class f extends ClickableSpan {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a4 f29365a;

        f(a4 a4Var) {
            this.f29365a = a4Var;
        }

        public void onClick(@NotNull View view) {
            this.f29365a.o0();
        }

        public void updateDrawState(@NotNull TextPaint textPaint) {
            textPaint.setUnderlineText(false);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public a4(@NotNull View view, String str, @NotNull Fragment fragment) {
        super(view, str, fragment);
        boolean z10;
        String string;
        View view2 = view;
        this.f29345l = m1.a(view);
        if (Authentication.getRsaStatus() == PYRPinStatus.PYRPS_EnabledRSA) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.f29346m = z10;
        this.f29347n = f4.k(f4.f31157e.a(), "mfprefs_touchid_on", false, 2, (Object) null);
        String str2 = "";
        this.f29348o = str2;
        this.f29349p = str2;
        this.f29350q = str2;
        this.f29351r = str2;
        this.f29352s = str2;
        this.f29353t = PYRPinAction.PYRPA_Disable;
        Bundle arguments = fragment.getArguments();
        if (!(arguments == null || (string = arguments.getString("RSA_ACTION")) == null)) {
            str2 = string;
        }
        this.f29357x = str2;
        this.f29358y = Intrinsics.a(str2, "ACTIVATE");
        TextInputLayout textInputLayout = (TextInputLayout) view2.findViewById(ld.m1.tilTokenSerialNum);
        this.f29359z = textInputLayout;
        TextInputEditText textInputEditText = (TextInputEditText) view2.findViewById(ld.m1.etTokenSerialNum);
        this.A = textInputEditText;
        m0 m0Var = new m0(s0.RsaSerialTokenNum);
        this.B = m0Var;
        String r10 = z2.r("TXTMOB_Token_Serial_Number", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        this.C = r10;
        this.D = new d1(textInputEditText, textInputLayout, r10, m0Var, (x0) null, 16, (DefaultConstructorMarker) null);
        TextInputLayout textInputLayout2 = (TextInputLayout) view2.findViewById(ld.m1.tilPin);
        this.E = textInputLayout2;
        TextInputEditText textInputEditText2 = (TextInputEditText) view2.findViewById(ld.m1.etPin);
        this.F = textInputEditText2;
        m0 m0Var2 = new m0(s0.RsaPin);
        this.G = m0Var2;
        String r11 = z2.r("TXTMOB_PIN_Code", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        this.H = r11;
        this.I = new d1(textInputEditText2, textInputLayout2, r11, m0Var2, new b());
        TextInputLayout textInputLayout3 = (TextInputLayout) view2.findViewById(ld.m1.tilPassword);
        this.K = textInputLayout3;
        TextInputEditText textInputEditText3 = (TextInputEditText) view2.findViewById(ld.m1.etPassword);
        this.L = textInputEditText3;
        String r12 = z2.r("TXTCLI_Password", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        this.O = r12;
        o0 o0Var = new o0(s0.Password, str2);
        this.P = o0Var;
        this.Q = new d1(textInputEditText3, textInputLayout3, r12, o0Var, new c());
        TextInputLayout textInputLayout4 = (TextInputLayout) view2.findViewById(ld.m1.tilToken);
        this.R = textInputLayout4;
        TextInputEditText textInputEditText4 = (TextInputEditText) view2.findViewById(ld.m1.etToken);
        this.S = textInputEditText4;
        m0 m0Var3 = new m0(s0.RsaToken);
        this.T = m0Var3;
        String r13 = z2.r("TXTMOB_Token_Code", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        this.X = r13;
        this.Y = new d1(textInputEditText4, textInputLayout4, r13, m0Var3, new d());
    }

    private final void f0() {
        j0().m(this.f29348o);
    }

    private final boolean g0() {
        boolean z10;
        boolean z11;
        m1 m1Var = this.f29345l;
        if (m1Var.f19852h.getVisibility() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            this.Q.p();
        }
        if (m1Var.f19855k.getVisibility() == 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            this.D.p();
        }
        this.I.p();
        this.Y.p();
        return i0.D(this, false, 1, (Object) null);
    }

    private final void h0(PYRPinAction pYRPinAction) {
        j0().f(this.f29350q, this.f29349p, pYRPinAction, this.f29351r);
    }

    private final PYRPinAction i0() {
        int i10;
        PYRPinStatus rsaStatus = Authentication.getRsaStatus();
        if (rsaStatus == null) {
            i10 = -1;
        } else {
            i10 = e.f29364a[rsaStatus.ordinal()];
        }
        if (i10 == 1) {
            return PYRPinAction.PYRPA_Disable;
        }
        if (i10 != 2) {
            return PYRPinAction.PYRPA_Disable;
        }
        return PYRPinAction.PYRPA_Enable;
    }

    private final r6 j0() {
        if (this.f29355v == null) {
            this.f29355v = new r6(this);
        }
        return this.f29355v;
    }

    /* access modifiers changed from: private */
    public final void k0() {
        this.f29353t = i0();
        String str = this.f29352s;
        if (Intrinsics.a(str, "ACTIVATE")) {
            f0();
        } else if (Intrinsics.a(str, "ENABLE")) {
            h0(this.f29353t);
        }
    }

    private final void l0(String str) {
        String str2;
        String str3;
        String str4;
        if (Intrinsics.a(str, "ACTIVATE")) {
            m z10 = z();
            if (z10 != null) {
                z10.a(z2.r("TXTCLI_Activate_RSA_Token", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            }
            if (this.f29347n) {
                str2 = z2.r("TXTMOB_To_activate_your_RSA_Security__ELL_1", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
            } else {
                str2 = z2.r("TXTMOB_To_activate_your_RSA_Security__ELL_2", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
            }
        } else if (Intrinsics.a(str, "ENABLE")) {
            m z11 = z();
            if (z11 != null) {
                if (this.f29346m) {
                    str4 = "TXTWCL_Disable_RSA_Token";
                } else {
                    str4 = "TXTMOB_Enable_RSA_Token";
                }
                z11.a(z2.r(str4, (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            }
            if (this.f29347n) {
                if (this.f29346m) {
                    str2 = z2.r("TXTMOB_To_disable_your_RSA_Security_T_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
                } else {
                    str2 = z2.r("TXTMOB_To_enable_your_RSA_Security_To_ELL_1", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
                }
            } else if (this.f29346m) {
                str2 = z2.r("TXTMOB_To_disable_your_RSA_Security_T_ELL_1", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
            } else {
                str2 = z2.r("TXTMOB_To_enable_your_RSA_Security_To_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
            }
        } else {
            str2 = "";
        }
        this.f29352s = str;
        if (!s.W(str2, ">", false, 2, (Object) null) || !s.W(str2, "<", false, 2, (Object) null)) {
            str3 = "";
        } else {
            str3 = s.i1(s.a1(str2, ">", (String) null, 2, (Object) null), "<", (String) null, 2, (Object) null);
        }
        if (s.W(str2, ">", false, 2, (Object) null) && s.W(str2, "<", false, 2, (Object) null)) {
            str2 = s.H0(str2, s.l0(str2, "<", 0, false, 6, (Object) null), str2.length(), "").toString();
        }
        String str5 = str2 + str3;
        SpannableString spannableString = new SpannableString(str5);
        f fVar = new f(this);
        Context context = this.f29345l.b().getContext();
        if (context != null) {
            spannableString.setSpan(fVar, str2.length(), str5.length(), 33);
            spannableString.setSpan(new ForegroundColorSpan(androidx.core.content.a.getColor(context, j1.starsGreen)), str2.length(), str5.length(), 33);
            AppCompatTextView appCompatTextView = this.f29345l.f19856l;
            appCompatTextView.setMovementMethod(LinkMovementMethod.getInstance());
            appCompatTextView.setText(spannableString, TextView.BufferType.SPANNABLE);
            appCompatTextView.setHighlightColor(0);
        }
    }

    /* access modifiers changed from: private */
    public static final void n0() {
    }

    /* access modifiers changed from: private */
    public final void o0() {
        f0 f0Var = f0.f28664a;
        String r10 = z2.r("TXTMOB_Serial_number", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        String r11 = z2.r("TXTCLI_The_serial_number_is_a_9_digit_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        String r12 = z2.r("TXTMOB_PIN_Code", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        String r13 = z2.r("TXTMOB_Your_RSA_Security_PIN_is_the_f_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        String r14 = z2.r("TXTMOB_Token_Code", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        String r15 = z2.r("TXTMOB_The_Token_Code_is_displayed_on_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        f0.k(f0Var, "<b><h2>" + r10 + "</h2></b>" + r11 + "<br /> <b><h2>" + r12 + "</h2></b>" + r13 + "<br /><b><h2>" + r14 + "</h2></b>" + r15, false, (String) null, false, true, "@rsa-serial-number-dialog-style", A(), (Navigator.DialogPriority) null, 142, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void q0(CharSequence charSequence) {
        i2.x(charSequence, "alert-snackbar-green-style", (View.OnClickListener) null, 4, (Object) null);
    }

    /* access modifiers changed from: private */
    public final void r0(boolean z10) {
        m z11 = z();
        if (z11 != null) {
            z11.k(z10);
        }
    }

    private final void s0(View view, float f10) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null && (layoutParams instanceof ConstraintLayout.b)) {
            ((ConstraintLayout.b) layoutParams).setMargins(0, we.g0.e(view.getContext(), f10), 0, 0);
            view.setLayoutParams(layoutParams);
        }
    }

    @NotNull
    public List<r0> O() {
        String str;
        Bundle arguments;
        ArrayList arrayList = new ArrayList();
        Fragment u10 = u();
        if (u10 == null || (arguments = u10.getArguments()) == null || (str = arguments.getString("RSA_ACTION")) == null) {
            str = "";
        }
        if (!this.f29347n) {
            arrayList.add(this.Q);
        }
        if (Intrinsics.a(str, "ACTIVATE")) {
            arrayList.add(this.D);
        }
        arrayList.add(this.I);
        arrayList.add(this.Y);
        return arrayList;
    }

    public boolean T() {
        if (g0()) {
            r0(false);
            m1 m1Var = this.f29345l;
            this.f29350q = String.valueOf(m1Var.f19847c.getText());
            this.f29349p = String.valueOf(m1Var.f19848d.getText());
            this.f29348o = String.valueOf(m1Var.f19849e.getText());
            this.f29351r = String.valueOf(m1Var.f19846b.getText());
            if (this.f29347n) {
                Z.c(this);
            } else {
                k0();
            }
        }
        return false;
    }

    public void b() {
        j0().e(this.f29350q, this.f29349p, this.f29348o);
    }

    public void g() {
        g0 g0Var = this.f29354u;
        if (g0Var != null) {
            g0Var.dismiss();
        }
        g0 g0Var2 = new g0("ENABLE", this.f29350q, this.f29349p, this.f29351r, this);
        this.f29354u = g0Var2;
        g0Var2.setCancelable(false);
        g0 g0Var3 = this.f29354u;
        if (g0Var3 != null) {
            g0Var3.D0();
        }
    }

    public void k() {
        g0 g0Var = this.f29354u;
        if (g0Var != null) {
            g0Var.dismiss();
        }
        p0(z2.r("TXTMOB_Your_RSA_Security_Token_is_ena_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
    }

    public void l() {
        g0 g0Var = this.f29354u;
        if (g0Var != null) {
            g0Var.dismiss();
        }
        if (Authentication.getRsaStatus() == PYRPinStatus.PYRPS_EnabledRSA) {
            g0 g0Var2 = new g0("RECONNECT", this.f29350q, this.f29349p, this.f29351r, this);
            this.f29354u = g0Var2;
            g0Var2.setCancelable(false);
            g0 g0Var3 = this.f29354u;
            if (g0Var3 != null) {
                g0Var3.D0();
                return;
            }
            return;
        }
        p0(z2.r("TXTMOB_Your_RSA_token_is_now_disabled_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
    }

    public void m(@NotNull JsonObject jsonObject, int i10) {
        int i11;
        int i12;
        super.m(jsonObject, i10);
        l0(this.f29357x);
        m1 m1Var = this.f29345l;
        TextInputLayout textInputLayout = m1Var.f19855k;
        if (Intrinsics.a(this.f29357x, "ACTIVATE")) {
            d1.j(this.D, d1.b.a.Number, (String) null, (Function1) null, (Function1) null, 14, (Object) null);
            i11 = 0;
        } else {
            i11 = 8;
        }
        textInputLayout.setVisibility(i11);
        d1 d1Var = this.I;
        d1.b.a aVar = d1.b.a.Number;
        d1.j(d1Var, aVar, (String) null, (Function1) null, (Function1) null, 14, (Object) null);
        d1.j(this.Y, aVar, (String) null, (Function1) null, (Function1) null, 14, (Object) null);
        if (this.f29347n) {
            m1Var.f19852h.setVisibility(8);
            TextInputLayout textInputLayout2 = m1Var.f19855k;
            textInputLayout2.setBackground(androidx.core.content.a.getDrawable(textInputLayout2.getContext(), k1.white_background_top_bottom_stroke_gray));
            s0(textInputLayout2, 16.0f);
            s0(m1Var.f19850f, 22.0f);
            return;
        }
        TextInputLayout textInputLayout3 = m1Var.f19852h;
        textInputLayout3.setVisibility(0);
        Context context = textInputLayout3.getContext();
        if (Intrinsics.a(this.f29357x, "ACTIVATE")) {
            i12 = k1.white_background_top_bottom_stroke_gray;
        } else {
            i12 = k1.white_background_top_stroke_gray;
        }
        textInputLayout3.setBackground(androidx.core.content.a.getDrawable(context, i12));
        if (Intrinsics.a(this.f29357x, "ENABLE")) {
            s0(m1Var.f19850f, 22.0f);
            textInputLayout3.setBackground(androidx.core.content.a.getDrawable(textInputLayout3.getContext(), k1.white_background_top_bottom_stroke_gray));
        }
        d1.j(this.Q, d1.b.a.Password, (String) null, (Function1) null, (Function1) null, 14, (Object) null);
        m1Var.f19852h.setEndIconVisible(true);
        m1Var.f19846b.setTransformationMethod(PasswordTransformationMethod.getInstance());
    }

    public final void m0(@NotNull String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new MessageBoxFragment.AlertScreenButton(z2.r("TXTCLI_Ok", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), mpsrvConstants.PYRBEButtonNameOk, new y3()));
        g3.K(b8.K0(new b8(), z2.r("TXTCLI_Error", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), str, true, arrayList, Boolean.FALSE, 0, 32, (Object) null), g3.m(), Navigator.AnimationType.FADE_IN_OUT, (Navigator.OnCompletedListener) null);
    }

    public void onClose() {
        g0 g0Var = this.f29354u;
        if (g0Var != null) {
            g0Var.dismiss();
        }
        m z10 = z();
        if (z10 != null) {
            m.a.a(z10, (Navigator.OnCompletedListener) null, 1, (Object) null);
        }
    }

    public void onError(@NotNull String str) {
        g0 g0Var = this.f29354u;
        if (g0Var != null) {
            g0Var.P0(true);
        }
        r0(true);
        m0(str);
    }

    public final void p0(CharSequence charSequence) {
        m z10 = z();
        if (z10 != null) {
            m.a.a(z10, (Navigator.OnCompletedListener) null, 1, (Object) null);
        }
        if (charSequence != null) {
            ld.f0.M.postDelayed(new z3(charSequence), 500);
        }
    }

    @NotNull
    public String q() {
        return "sn.r2d.citizenship";
    }

    public void s(boolean z10) {
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        super.s(z10);
        if (z10) {
            m1 m1Var = this.f29345l;
            boolean z16 = false;
            l8.f31330a.q(m1Var.f19849e, m1Var.f19848d, m1Var.f19846b, m1Var.f19846b, m1Var.f19847c);
            r0(true);
            if (m1Var.f19852h.getVisibility() == 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                m1Var.f19846b.requestFocus();
                i2.f28687a.t(m1Var.f19846b);
            } else {
                if (m1Var.f19855k.getVisibility() == 0) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                if (z15) {
                    m1Var.f19849e.requestFocus();
                    i2.f28687a.t(m1Var.f19849e);
                } else {
                    m1Var.f19847c.requestFocus();
                    i2.f28687a.t(m1Var.f19849e);
                }
            }
            le.m0 m0Var = le.m0.f26952a;
            String b10 = m0Var.b();
            if (b10 == null || r.E(b10)) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (!z12) {
                m1Var.f19846b.setText(m0Var.b());
            }
            String c10 = m0Var.c();
            if (c10 == null || r.E(c10)) {
                z13 = true;
            } else {
                z13 = false;
            }
            if (!z13) {
                m1Var.f19847c.setText(m0Var.c());
            }
            String d10 = m0Var.d();
            if (d10 == null || r.E(d10)) {
                z14 = true;
            } else {
                z14 = false;
            }
            if (!z14) {
                m1Var.f19848d.setText(m0Var.d());
            }
            String e10 = m0Var.e();
            if (e10 == null || r.E(e10)) {
                z16 = true;
            }
            if (!z16) {
                m1Var.f19849e.setText(m0Var.e());
            }
            this.f29356w = true;
            if (!MfRAMService.R1().B3()) {
                onClose();
            }
        }
    }
}
