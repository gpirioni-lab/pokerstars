package cf;

import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.view.View;
import android.widget.EditText;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.fragment.app.Fragment;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.analytics.reporting.MfAppHealthClient;
import com.pokerstars.mf.i9;
import com.pokerstars.mf.l8;
import com.pokerstars.mf.r2d.R2DSignUpDelegate;
import com.pokerstars.mf.z2;
import com.pokerstars.mpsrv.AcceptanceCriterion;
import com.pokerstars.mpsrv.AcceptanceStatus;
import com.pokerstars.mpsrv.Authentication;
import com.pokerstars.mpsrv.Configuration;
import com.pokerstars.mpsrv.PYRAcceptanceCriterionType;
import com.pokerstars.mpsrv.mpsrvConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import ld.m1;
import le.l0;
import org.jetbrains.annotations.NotNull;
import sd.d;
import we.p1;
import wf.d1;
import wf.m0;
import wf.s0;
import wf.x0;
import ze.b0;

public final class a7 extends i0 {
    @NotNull

    /* renamed from: u  reason: collision with root package name */
    public static final a f29367u = new a((DefaultConstructorMarker) null);

    /* renamed from: l  reason: collision with root package name */
    private final TextInputLayout f29368l;
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public final TextInputEditText f29369m;
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    private final String f29370n;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final m0 f29371o;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    public final d1 f29372p;
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    private final List<b0> f29373q = new ArrayList();

    /* renamed from: r  reason: collision with root package name */
    private final LinearLayoutCompat f29374r;

    /* renamed from: s  reason: collision with root package name */
    private final LinearLayoutCompat f29375s;

    /* renamed from: t  reason: collision with root package name */
    private R2DSignUpDelegate f29376t;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static final class b extends t implements Function1<String, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ a7 f29377l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(a7 a7Var) {
            super(1);
            this.f29377l = a7Var;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((String) obj);
            return Unit.f39065a;
        }

        public final void invoke(@NotNull String str) {
            MfAppHealthClient.f23736g.h();
            l0 w10 = this.f29377l.w();
            String P = w10 != null ? w10.P() : null;
            if (P == null) {
                P = "";
            }
            if (!Intrinsics.a(str, P)) {
                l0 w11 = this.f29377l.w();
                if (w11 != null) {
                    w11.W0(str);
                }
                boolean unused = this.f29377l.c0();
            }
        }
    }

    static final class c extends t implements Function1<Boolean, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ a7 f29378l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(a7 a7Var) {
            super(1);
            this.f29378l = a7Var;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke(((Boolean) obj).booleanValue());
            return Unit.f39065a;
        }

        public final void invoke(boolean z10) {
            if (!z10 && this.f29378l.f29372p.b()) {
                boolean unused = this.f29378l.d0();
            }
        }
    }

    static final class d extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ boolean f29379l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(boolean z10) {
            super(0);
            this.f29379l = z10;
        }

        public final void invoke() {
            sd.c.f28159a.x("securePassword", d.a.kBEInputType_switch, s.n1(String.valueOf(this.f29379l)).toString());
        }
    }

    public static final class e extends R2DSignUpDelegate {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a7 f29380a;

        e(a7 a7Var) {
            this.f29380a = a7Var;
        }

        public void c(String str) {
            TextInputEditText V = this.f29380a.f29369m;
            if (V != null) {
                V.setText("");
            }
        }
    }

    static final class f extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        public static final f f29381l = new f();

        f() {
            super(0);
        }

        public final void invoke() {
            sd.c.f28159a.w("FIELD_CANNOT_BE_EMPTY", (String) null, mpsrvConstants.PYRErrorContextSignUp, "password");
        }
    }

    public a7(@NotNull View view, String str, @NotNull Fragment fragment) {
        super(view, str, fragment);
        TextInputLayout textInputLayout = (TextInputLayout) view.findViewById(m1.tilPassword);
        this.f29368l = textInputLayout;
        TextInputEditText textInputEditText = (TextInputEditText) view.findViewById(m1.etPass);
        this.f29369m = textInputEditText;
        String r10 = z2.r("TXTCLI_Password", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        this.f29370n = r10;
        m0 m0Var = new m0(s0.Password);
        this.f29371o = m0Var;
        this.f29372p = new d1(textInputEditText, textInputLayout, r10, m0Var, (x0) null, 16, (DefaultConstructorMarker) null);
        this.f29374r = (LinearLayoutCompat) view.findViewById(m1.llLeftPasswordValidationRules);
        this.f29375s = (LinearLayoutCompat) view.findViewById(m1.llRightPasswordValidationRules);
    }

    private final void Z() {
        LinearLayoutCompat linearLayoutCompat = this.f29374r;
        if (linearLayoutCompat != null) {
            linearLayoutCompat.removeAllViews();
        }
        LinearLayoutCompat linearLayoutCompat2 = this.f29375s;
        if (linearLayoutCompat2 != null) {
            linearLayoutCompat2.removeAllViews();
        }
        this.f29373q.clear();
        int i10 = 0;
        for (Object next : b0().getCriteria()) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                r.t();
            }
            AcceptanceCriterion acceptanceCriterion = (AcceptanceCriterion) next;
            Fragment u10 = u();
            if (u10 != null) {
                b0 b0Var = new b0(u10.requireContext(), "@r2d-password-validation-rule-style");
                b0Var.setValidationRule(new i9(acceptanceCriterion.getLabel(), false));
                if (i10 < 2) {
                    LinearLayoutCompat linearLayoutCompat3 = this.f29374r;
                    if (linearLayoutCompat3 != null) {
                        linearLayoutCompat3.addView(b0Var);
                    }
                } else {
                    LinearLayoutCompat linearLayoutCompat4 = this.f29375s;
                    if (linearLayoutCompat4 != null) {
                        linearLayoutCompat4.addView(b0Var);
                    }
                }
                this.f29373q.add(b0Var);
            }
            i10 = i11;
        }
    }

    /* access modifiers changed from: private */
    public static final void a0(a7 a7Var, View view) {
        int i10;
        TransformationMethod transformationMethod;
        EditText editText = a7Var.f29368l.getEditText();
        if (editText != null) {
            i10 = editText.getSelectionEnd();
        } else {
            i10 = 0;
        }
        if (editText != null) {
            transformationMethod = editText.getTransformationMethod();
        } else {
            transformationMethod = null;
        }
        boolean z10 = transformationMethod instanceof PasswordTransformationMethod;
        if (z10) {
            if (editText != null) {
                editText.setTransformationMethod((TransformationMethod) null);
            }
        } else if (editText != null) {
            editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
        a7Var.P(new d(!z10));
        if (editText != null) {
            editText.setSelection(i10);
        }
    }

    private final AcceptanceStatus b0() {
        String str;
        String P;
        long generateNewRequestId = Configuration.generateNewRequestId();
        sd.c.f28159a.b(generateNewRequestId, mpsrvConstants.PYRErrorContextSignUp, "password");
        l0 w10 = w();
        String str2 = "";
        if (w10 == null || (str = w10.d0()) == null) {
            str = str2;
        }
        l0 w11 = w();
        if (!(w11 == null || (P = w11.P()) == null)) {
            str2 = P;
        }
        return Authentication.checkPasswordStrength(str, str2, generateNewRequestId);
    }

    /* access modifiers changed from: private */
    public final boolean c0() {
        T t10;
        boolean z10;
        AcceptanceStatus b02 = b0();
        int i10 = 0;
        for (Object next : b02.getCriteria()) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                r.t();
            }
            AcceptanceCriterion acceptanceCriterion = (AcceptanceCriterion) next;
            Iterator<T> it = this.f29373q.iterator();
            while (true) {
                t10 = null;
                if (!it.hasNext()) {
                    break;
                }
                T next2 = it.next();
                i9 validationRule = ((b0) next2).getValidationRule();
                if (validationRule != null) {
                    t10 = validationRule.a();
                }
                if (Intrinsics.a(t10, acceptanceCriterion.getLabel())) {
                    t10 = next2;
                    break;
                }
            }
            b0 b0Var = (b0) t10;
            if (b0Var != null) {
                if (acceptanceCriterion.getType() == PYRAcceptanceCriterionType.PYRAC_AcceptanceCriterionTypeAccepted) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                b0Var.b(z10);
            }
            i10 = i11;
        }
        return b02.getAccepted();
    }

    /* access modifiers changed from: private */
    public final boolean d0() {
        String str;
        l0 w10 = w();
        if (w10 != null) {
            str = w10.P();
        } else {
            str = null;
        }
        if (!p1.u(str)) {
            TextInputLayout textInputLayout = this.f29368l;
            if (textInputLayout != null) {
                R(textInputLayout, y(), false);
            }
            for (b0 b10 : this.f29373q) {
                b10.b(false);
            }
            P(f.f29381l);
            return false;
        }
        boolean c02 = c0();
        TextInputLayout textInputLayout2 = this.f29368l;
        if (textInputLayout2 != null) {
            R(textInputLayout2, this.f29370n, c02);
        }
        MfAppHealthClient.f23736g.c();
        return c02;
    }

    @NotNull
    public List<d1> O() {
        return q.e(this.f29372p);
    }

    public boolean T() {
        if (!i0.D(this, false, 1, (Object) null)) {
            return false;
        }
        return d0();
    }

    public void m(@NotNull JsonObject jsonObject, int i10) {
        super.m(jsonObject, i10);
        this.f29372p.i(d1.b.a.Password, "password", new b(this), new c(this));
        TextInputLayout textInputLayout = this.f29368l;
        if (textInputLayout != null) {
            textInputLayout.setEndIconVisible(true);
        }
        TextInputEditText textInputEditText = this.f29369m;
        if (textInputEditText != null) {
            textInputEditText.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
        TextInputLayout textInputLayout2 = this.f29368l;
        if (textInputLayout2 != null) {
            textInputLayout2.setEndIconOnClickListener(new z6(this));
        }
        this.f29376t = new e(this);
    }

    @NotNull
    public String q() {
        return "sn.r2d.credentials";
    }

    public void s(boolean z10) {
        String P;
        super.s(z10);
        if (z10) {
            MfAppHealthClient.f23736g.h();
            sd.a.h(q());
            sd.c.f28159a.C(q());
            TextInputEditText textInputEditText = this.f29369m;
            if (textInputEditText != null) {
                l8.f31330a.p(textInputEditText);
            }
            Z();
            l0 w10 = w();
            if (w10 != null && (P = w10.P()) != null) {
                TextInputEditText textInputEditText2 = this.f29369m;
                if (textInputEditText2 != null) {
                    textInputEditText2.setText(P);
                }
                d0();
            }
        }
    }

    public void t() {
        super.t();
        R2DSignUpDelegate r2DSignUpDelegate = this.f29376t;
        if (r2DSignUpDelegate != null) {
            r2DSignUpDelegate.b();
        }
        this.f29376t = null;
    }
}
