package cf;

import android.text.Editable;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.views.MfErrorView;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.l8;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.z2;
import com.pokerstars.mpsrv.Error;
import com.pokerstars.mpsrv.mpsrvConstants;
import ge.m;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import ld.m1;
import le.l0;
import org.jetbrains.annotations.NotNull;
import we.d2;
import we.i2;
import we.p1;
import wf.d1;
import wf.m0;
import wf.s0;
import wf.x0;

public final class l6 extends i0 {
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public final TextInputLayout f29825l;

    /* renamed from: m  reason: collision with root package name */
    private final TextInputEditText f29826m;
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    private final String f29827n;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final m0 f29828o;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    public final d1 f29829p;

    /* renamed from: q  reason: collision with root package name */
    private t6 f29830q;
    /* access modifiers changed from: private */

    /* renamed from: r  reason: collision with root package name */
    public final MfErrorView f29831r;
    /* access modifiers changed from: private */

    /* renamed from: s  reason: collision with root package name */
    public boolean f29832s;

    static final class a extends t implements Function1<String, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ l6 f29833l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(l6 l6Var) {
            super(1);
            this.f29833l = l6Var;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((String) obj);
            return Unit.f39065a;
        }

        public final void invoke(@NotNull String str) {
            this.f29833l.f29832s = false;
            l0 w10 = this.f29833l.w();
            if (w10 != null) {
                w10.I0(str);
            }
            MfErrorView V = this.f29833l.f29831r;
            if (V != null) {
                V.a();
            }
        }
    }

    static final class b extends t implements Function1<Boolean, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ l6 f29834l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(l6 l6Var) {
            super(1);
            this.f29834l = l6Var;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke(((Boolean) obj).booleanValue());
            return Unit.f39065a;
        }

        public final void invoke(boolean z10) {
            if (!z10 && this.f29834l.f29829p.b()) {
                boolean unused = this.f29834l.d0();
            }
        }
    }

    public static final class c extends t6 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ l6 f29835a;

        c(l6 l6Var) {
            this.f29835a = l6Var;
        }

        public void s() {
            super.s();
            TextInputLayout X = this.f29835a.f29825l;
            if (X != null) {
                this.f29835a.R(X, z2.r("TXTCLI_Email", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), true);
            }
            MfErrorView V = this.f29835a.f29831r;
            if (V != null) {
                V.a();
            }
            m z10 = this.f29835a.z();
            if (z10 != null) {
                z10.d();
            }
            m z11 = this.f29835a.z();
            if (z11 != null) {
                z11.k(true);
            }
            this.f29835a.b0();
        }

        public void t(@NotNull Error error) {
            super.t(error);
            if (error.getCode() == 35) {
                MfErrorView V = this.f29835a.f29831r;
                if (V != null) {
                    V.b(error.getMessage());
                }
                TextInputLayout X = this.f29835a.f29825l;
                if (X != null) {
                    this.f29835a.R(X, z2.r("TXTCLI_Email_address_is_not_valid", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), false);
                }
            } else {
                TextInputLayout X2 = this.f29835a.f29825l;
                if (X2 != null) {
                    this.f29835a.R(X2, error.getMessage(), false);
                }
            }
            m z10 = this.f29835a.z();
            if (z10 != null) {
                z10.k(true);
            }
        }
    }

    static final class d extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        public static final d f29836l = new d();

        d() {
            super(0);
        }

        public final void invoke() {
            sd.c.f28159a.w("FIELD_CANNOT_BE_EMPTY", "", mpsrvConstants.PYRErrorContextSignUp, "email");
        }
    }

    static final class e extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        public static final e f29837l = new e();

        e() {
            super(0);
        }

        public final void invoke() {
            sd.c.f28159a.w("INVALID_EMAIL", "", mpsrvConstants.PYRErrorContextSignUp, "email");
        }
    }

    public l6(@NotNull View view, String str, @NotNull Fragment fragment) {
        super(view, str, fragment);
        TextInputLayout textInputLayout = (TextInputLayout) view.findViewById(m1.tilEmail);
        this.f29825l = textInputLayout;
        TextInputEditText textInputEditText = (TextInputEditText) view.findViewById(m1.etEmail);
        this.f29826m = textInputEditText;
        String r10 = z2.r("TXTCLI_Email", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        this.f29827n = r10;
        m0 m0Var = new m0(s0.Email);
        this.f29828o = m0Var;
        this.f29829p = new d1(textInputEditText, textInputLayout, r10, m0Var, (x0) null, 16, (DefaultConstructorMarker) null);
        this.f29831r = (MfErrorView) view.findViewById(m1.errorView);
    }

    private final void a0() {
        this.f29830q = new c(this);
    }

    /* access modifiers changed from: private */
    public final void b0() {
        t6 t6Var = this.f29830q;
        if (t6Var != null) {
            t6Var.b();
        }
        this.f29830q = null;
    }

    private final void c0(Function0<Unit> function0) {
        if (!this.f29832s) {
            this.f29832s = true;
            function0.invoke();
        }
    }

    /* access modifiers changed from: private */
    public final boolean d0() {
        Editable editable;
        d2 d2Var = d2.f28646a;
        TextInputEditText textInputEditText = this.f29826m;
        if (textInputEditText != null) {
            editable = textInputEditText.getText();
        } else {
            editable = null;
        }
        int a10 = d2Var.a(String.valueOf(editable));
        if (a10 != 0) {
            if (a10 != 1) {
                TextInputLayout textInputLayout = this.f29825l;
                if (textInputLayout != null) {
                    R(textInputLayout, z2.r("TXTCLI_Email_address_is_not_valid", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), false);
                }
                c0(e.f29837l);
            } else {
                TextInputLayout textInputLayout2 = this.f29825l;
                if (textInputLayout2 != null) {
                    R(textInputLayout2, z2.r("TXTMOB_Field_cannot_be_empty", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), false);
                }
                c0(d.f29836l);
            }
            return false;
        }
        TextInputLayout textInputLayout3 = this.f29825l;
        if (textInputLayout3 == null) {
            return true;
        }
        R(textInputLayout3, z2.r("TXTCLI_Email", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), true);
        return true;
    }

    public boolean I() {
        String str;
        Editable text;
        TextInputEditText textInputEditText = this.f29826m;
        if (textInputEditText == null || (text = textInputEditText.getText()) == null) {
            str = null;
        } else {
            str = text.toString();
        }
        if (p1.u(str)) {
            return super.I();
        }
        TextInputLayout textInputLayout = this.f29825l;
        if (textInputLayout != null) {
            textInputLayout.requestFocus();
        }
        i2.f28687a.t(this.f29826m);
        return true;
    }

    @NotNull
    public List<d1> O() {
        return q.e(this.f29829p);
    }

    public boolean T() {
        String str;
        l0 w10 = w();
        if (w10 != null) {
            str = w10.B();
        } else {
            str = null;
        }
        TextInputEditText textInputEditText = this.f29826m;
        if (textInputEditText != null) {
            l8.f31330a.x(textInputEditText);
        }
        if (i0.D(this, false, 1, (Object) null) && str != null && d0()) {
            m z10 = z();
            if (z10 != null) {
                z10.k(false);
            }
            sd.c.f28159a.b(MfRAMService.R1().Y0(str), mpsrvConstants.PYRErrorContextSignUp, "email");
        }
        return false;
    }

    public void m(@NotNull JsonObject jsonObject, int i10) {
        super.m(jsonObject, i10);
        this.f29829p.i(d1.b.a.Email, "email", new a(this), new b(this));
    }

    @NotNull
    public String q() {
        return "sn.r2d.email";
    }

    public void s(boolean z10) {
        String B;
        TextInputEditText textInputEditText;
        super.s(z10);
        if (z10) {
            sd.c.f28159a.C(q());
            TextInputEditText textInputEditText2 = this.f29826m;
            if (textInputEditText2 != null) {
                l8.f31330a.p(textInputEditText2);
            }
            sd.a.h(q());
            l0 w10 = w();
            if (!(w10 == null || (B = w10.B()) == null || (textInputEditText = this.f29826m) == null)) {
                textInputEditText.setText(B);
            }
            a0();
        } else {
            b0();
        }
        m z11 = z();
        if (z11 != null) {
            z11.k(true);
        }
    }

    public void t() {
        b0();
    }
}
