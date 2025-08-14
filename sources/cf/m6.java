package cf;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.views.MfErrorView;
import com.pokerstars.casinog.views.MfInfoLabelView;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.a1;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.j4;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mpsrv.AcceptanceCriterion;
import com.pokerstars.mpsrv.Authentication;
import com.pokerstars.mpsrv.Configuration;
import com.pokerstars.mpsrv.Error;
import com.pokerstars.mpsrv.MapUserDataUpdateToString;
import com.pokerstars.mpsrv.PYRAcceptanceCriterionType;
import com.pokerstars.mpsrv.PYRUserDataUpdateType;
import com.pokerstars.mpsrv.UserInfo;
import ge.m;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import ld.m1;
import le.l0;
import org.jetbrains.annotations.NotNull;
import we.f0;
import we.h0;
import we.i2;
import we.p1;
import we.v1;
import we.z;
import wf.c0;
import wf.d0;
import wf.d1;
import wf.n0;
import wf.x0;

public final class m6 extends i0 {

    /* renamed from: l  reason: collision with root package name */
    private final MfInfoLabelView f29881l;
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public final MfErrorView f29882m;

    /* renamed from: n  reason: collision with root package name */
    private final TextInputLayout f29883n;

    /* renamed from: o  reason: collision with root package name */
    private final TextInputEditText f29884o;
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    private final d0 f29885p;
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    private final String f29886q;
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    private final d1 f29887r;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: s  reason: collision with root package name */
    public final String f29888s = z2.r("TXTWCL_Please_enter_your_Fiscal_CodeX_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
    /* access modifiers changed from: private */

    /* renamed from: t  reason: collision with root package name */
    public String f29889t;

    static final class a extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ m6 f29890l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(m6 m6Var) {
            super(0);
            this.f29890l = m6Var;
        }

        public final void invoke() {
            i2.l(this.f29890l.itemView);
            f0.k(f0.f28664a, this.f29890l.f29888s, false, z2.r("TXTCLI_Fiscal_Code", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), false, true, "@fiscal-code-dialog-style", this.f29890l.A(), (Navigator.DialogPriority) null, 138, (Object) null);
        }
    }

    static final class b extends t implements Function1<String, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ m6 f29891l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(m6 m6Var) {
            super(1);
            this.f29891l = m6Var;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((String) obj);
            return Unit.f39065a;
        }

        public final void invoke(@NotNull String str) {
            l0 w10 = this.f29891l.w();
            if (w10 != null) {
                w10.S0(r.L(str, StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX, "", false, 4, (Object) null));
            }
            MfErrorView V = this.f29891l.f29882m;
            if (V != null) {
                V.a();
            }
        }
    }

    static final class c extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ m6 f29892l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(m6 m6Var) {
            super(0);
            this.f29892l = m6Var;
        }

        public final void invoke() {
            f0.o(f0.f28664a, z2.r("TXTMOB_Fiscal_Code_is_locked", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), (String) null, (List) null, (Function0) null, false, this.f29892l.A(), 30, (Object) null);
        }
    }

    static final class d extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        public static final d f29893l = new d();

        d() {
            super(0);
        }

        public final void invoke() {
            ke.a.f26474a.c();
        }
    }

    public static final class e implements a1 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ m6 f29894a;

        static final class a extends t implements Function0<Unit> {

            /* renamed from: l  reason: collision with root package name */
            public static final a f29895l = new a();

            a() {
                super(0);
            }

            public final void invoke() {
                ke.a.f26474a.a();
            }
        }

        e(m6 m6Var) {
            this.f29894a = m6Var;
        }

        public void a(Object obj, Object obj2, Error error) {
            String U = this.f29894a.f29889t;
            if (U != null) {
                m6 m6Var = this.f29894a;
                g3.i(U, (Navigator.AnimationType) null, (Navigator.OnCompletedListener) null, 6, (Object) null);
                m6Var.f29889t = null;
            }
            z.b(a.f29895l);
            if (obj2 instanceof Boolean) {
                Boolean bool = (Boolean) obj2;
                if (bool.booleanValue()) {
                    m z10 = this.f29894a.z();
                    if (z10 != null) {
                        z10.d();
                        return;
                    }
                    return;
                }
                this.f29894a.Z(z2.r("TXTWCL_The_Fiscal_Code_is_already_reg_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null) + ' ' + z2.r("TXTWCL_You_may_only_own_a_single_Star_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null) + ' ' + z2.r("TXTWCL_Please_log_in_to_an_existing_X_ELL_1", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
                this.f29894a.Q(bool.booleanValue());
            } else {
                this.f29894a.Z(z2.r("TXTMOB_We_cannot_validate_your_Fiscal_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            }
            m z11 = this.f29894a.z();
            if (z11 != null) {
                z11.i(false);
            }
            m z12 = this.f29894a.z();
            if (z12 != null) {
                z12.k(true);
            }
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public m6(@NotNull View view, String str, @NotNull Fragment fragment) {
        super(view, str, fragment);
        View view2 = view;
        this.f29881l = (MfInfoLabelView) view2.findViewById(m1.infoLabelView);
        this.f29882m = (MfErrorView) view2.findViewById(m1.errorView);
        TextInputLayout textInputLayout = (TextInputLayout) view2.findViewById(m1.tilFiscalCode);
        this.f29883n = textInputLayout;
        TextInputEditText textInputEditText = (TextInputEditText) view2.findViewById(m1.etFiscalCode);
        this.f29884o = textInputEditText;
        d0 d0Var = new d0();
        this.f29885p = d0Var;
        String r10 = z2.r("TXTCLI_Fiscal_Code", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        this.f29886q = r10;
        this.f29887r = new d1(textInputEditText, textInputLayout, r10, d0Var, (x0) null, 16, (DefaultConstructorMarker) null);
    }

    /* access modifiers changed from: private */
    public final void Z(String str) {
        MfErrorView mfErrorView = this.f29882m;
        if (mfErrorView != null) {
            mfErrorView.b(str);
        }
        i2.l(this.f29884o);
    }

    private final void a0(String str) {
        m z10 = z();
        if (z10 != null) {
            z10.k(false);
        }
        m z11 = z();
        if (z11 != null) {
            z11.i(true);
        }
        z.b(d.f29893l);
        c0.f40605a.d(str, new e(this));
    }

    @NotNull
    public List<d1> O() {
        return q.e(this.f29887r);
    }

    @NotNull
    public List<PYRUserDataUpdateType> S() {
        return q.e(PYRUserDataUpdateType.PYRUPD_NationalDocument);
    }

    public boolean T() {
        String str;
        boolean z10;
        UserInfo F2 = MfRAMService.R1().F2();
        String str2 = null;
        if (F2 != null) {
            str = F2.getNationalDocument();
        } else {
            str = null;
        }
        if (p1.u(str)) {
            return true;
        }
        if (!i0.D(this, false, 1, (Object) null)) {
            return false;
        }
        l0 w10 = w();
        if (w10 != null) {
            str2 = w10.L();
        }
        String C = p1.C(str2);
        MapUserDataUpdateToString h10 = n0.f40665a.h(w());
        for (Map.Entry entry : h10.entrySet()) {
            h10.put((PYRUserDataUpdateType) entry.getKey(), p1.f28760a.o((String) entry.getValue()));
        }
        int i10 = 0;
        for (Object next : Authentication.checkNationalDocument(C, h10, Configuration.generateNewRequestId()).getCriteria()) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                r.t();
            }
            AcceptanceCriterion acceptanceCriterion = (AcceptanceCriterion) next;
            if (acceptanceCriterion.getType() == PYRAcceptanceCriterionType.PYRAC_AcceptanceCriterionTypeAccepted) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                Z(acceptanceCriterion.getError().getMessage());
                return false;
            }
            i10 = i11;
        }
        a0(C);
        return false;
    }

    public void m(@NotNull JsonObject jsonObject, int i10) {
        super.m(jsonObject, i10);
        MfInfoLabelView mfInfoLabelView = this.f29881l;
        if (mfInfoLabelView != null) {
            mfInfoLabelView.b(this.f29888s, new a(this));
        }
        d1.j(this.f29887r, d1.b.a.FiscalCode, (String) null, new b(this), (Function1) null, 10, (Object) null);
        TextInputEditText textInputEditText = this.f29884o;
        if (textInputEditText != null) {
            textInputEditText.addTextChangedListener(new h0(textInputEditText, j4.f31247a.r()));
        }
    }

    @NotNull
    public String q() {
        return "sn.r2d.fiscalCode";
    }

    public void s(boolean z10) {
        String str;
        String L;
        TextInputEditText textInputEditText;
        TextInputEditText textInputEditText2;
        String str2;
        super.s(z10);
        if (z10) {
            sd.a.h(q());
            sd.c.f28159a.C(q());
            UserInfo F2 = MfRAMService.R1().F2();
            if (F2 != null) {
                str = F2.getNationalDocument();
            } else {
                str = null;
            }
            if (p1.u(str)) {
                l0 w10 = w();
                if (w10 != null) {
                    if (F2 != null) {
                        str2 = F2.getNationalDocument();
                    } else {
                        str2 = null;
                    }
                    w10.S0(str2);
                }
                TextInputLayout textInputLayout = this.f29883n;
                if (!(textInputLayout == null || (textInputEditText2 = this.f29884o) == null)) {
                    v1.f28794a.h((String) null, textInputLayout, textInputEditText2, new c(this));
                }
            }
            l0 w11 = w();
            if (!(w11 == null || (L = w11.L()) == null || (textInputEditText = this.f29884o) == null)) {
                textInputEditText.setText(L);
            }
            this.f29889t = null;
        }
    }
}
