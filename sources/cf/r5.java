package cf;

import android.text.Editable;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import be.q;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.views.MfInfoLabelView;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.j4;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpsrv.PYRUserDataUpdateType;
import com.pokerstars.mpsrv.UserInfo;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.t;
import ld.m1;
import le.l0;
import org.jetbrains.annotations.NotNull;
import we.f0;
import we.i2;
import we.v1;
import wf.d1;
import wf.m0;
import wf.s0;
import wf.v;
import wf.x0;

public final class r5 extends i0 {
    @NotNull
    private final String A;
    @NotNull
    private final m0 B;
    @NotNull
    private final d1 C;
    private final TextInputLayout D;
    private final TextInputEditText E;
    @NotNull
    private final String F;
    @NotNull
    private final m0 G;
    @NotNull
    private final d1 H;
    @NotNull
    private final String I = z2.r("TXTMOB_Please_select_2", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
    private boolean K = true;
    private boolean L = true;
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private final MfInfoLabelView f30012l;

    /* renamed from: m  reason: collision with root package name */
    private final TextView f30013m;
    /* access modifiers changed from: private */

    /* renamed from: n  reason: collision with root package name */
    public final TextInputLayout f30014n;
    /* access modifiers changed from: private */

    /* renamed from: o  reason: collision with root package name */
    public final TextInputEditText f30015o;
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    private final String f30016p;
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    private final m0 f30017q;
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    private final d1 f30018r;

    /* renamed from: s  reason: collision with root package name */
    private final TextInputLayout f30019s;

    /* renamed from: t  reason: collision with root package name */
    private final TextInputEditText f30020t;
    @NotNull

    /* renamed from: u  reason: collision with root package name */
    private final String f30021u;
    @NotNull

    /* renamed from: v  reason: collision with root package name */
    private final m0 f30022v;
    @NotNull

    /* renamed from: w  reason: collision with root package name */
    private final d1 f30023w;

    /* renamed from: x  reason: collision with root package name */
    private final TextView f30024x;
    /* access modifiers changed from: private */

    /* renamed from: y  reason: collision with root package name */
    public final TextInputLayout f30025y;
    /* access modifiers changed from: private */

    /* renamed from: z  reason: collision with root package name */
    public final TextInputEditText f30026z;

    static final class a extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ r5 f30027l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(r5 r5Var) {
            super(0);
            this.f30027l = r5Var;
        }

        public final void invoke() {
            i2.l(this.f30027l.itemView);
            f0 f0Var = f0.f28664a;
            String r10 = z2.r("TXTCLI_Challenge_Questions", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
            f0.k(f0Var, z2.r("TXTCLI_You_must_select_two_different__ELL_2", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null) + 10 + 10 + z2.r("TXTCLI_Answers_must_be_uniqueX_at_lea_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null) + 10 + 10 + z2.r("TXTMOB_Please_visit_our_Xa_hrefXXN0XX_ELL", MfLobbyService.n1().f1(), (String) null, (String) null, (String) null, (String) null, 60, (Object) null), true, r10, false, false, "@info-dialog-style", this.f30027l.A(), (Navigator.DialogPriority) null, com.plaid.internal.f.SDK_ASSET_ILLUSTRATION_PLAID_OVERLAY_BANK_VALUE, (Object) null);
        }
    }

    static final class b extends t implements Function1<String, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ r5 f30028l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(r5 r5Var) {
            super(1);
            this.f30028l = r5Var;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((String) obj);
            return Unit.f39065a;
        }

        public final void invoke(@NotNull String str) {
            l0 w10 = this.f30028l.w();
            if (w10 != null) {
                w10.p0(str);
            }
        }
    }

    static final class c extends t implements Function1<String, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ r5 f30029l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(r5 r5Var) {
            super(1);
            this.f30029l = r5Var;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((String) obj);
            return Unit.f39065a;
        }

        public final void invoke(@NotNull String str) {
            l0 w10 = this.f30029l.w();
            if (w10 != null) {
                w10.r0(str);
            }
        }
    }

    static final class d extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ r5 f30030l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(r5 r5Var) {
            super(0);
            this.f30030l = r5Var;
        }

        public final void invoke() {
            TextInputLayout a02 = this.f30030l.f30014n;
            if (a02 != null) {
                a02.setEnabled(true);
            }
            TextInputEditText Y = this.f30030l.f30015o;
            if (Y != null) {
                Y.setEnabled(true);
            }
        }
    }

    static final class e extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ r5 f30031l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(r5 r5Var) {
            super(0);
            this.f30031l = r5Var;
        }

        public final void invoke() {
            TextInputLayout b02 = this.f30031l.f30025y;
            if (b02 != null) {
                b02.setEnabled(true);
            }
            TextInputEditText Z = this.f30031l.f30026z;
            if (Z != null) {
                Z.setEnabled(true);
            }
        }
    }

    /* synthetic */ class f extends p implements Function0<Unit> {
        f(Object obj) {
            super(0, obj, r5.class, "showChallengeQuestionsLockedDialog", "showChallengeQuestionsLockedDialog()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            j();
            return Unit.f39065a;
        }

        public final void j() {
            ((r5) this.receiver).k0();
        }
    }

    /* synthetic */ class g extends p implements Function0<Unit> {
        g(Object obj) {
            super(0, obj, r5.class, "showChallengeQuestionsLockedDialog", "showChallengeQuestionsLockedDialog()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            j();
            return Unit.f39065a;
        }

        public final void j() {
            ((r5) this.receiver).k0();
        }
    }

    /* synthetic */ class h extends p implements Function0<Unit> {
        h(Object obj) {
            super(0, obj, r5.class, "showChallengeQuestionsLockedDialog", "showChallengeQuestionsLockedDialog()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            j();
            return Unit.f39065a;
        }

        public final void j() {
            ((r5) this.receiver).k0();
        }
    }

    /* synthetic */ class i extends p implements Function0<Unit> {
        i(Object obj) {
            super(0, obj, r5.class, "showChallengeQuestionsLockedDialog", "showChallengeQuestionsLockedDialog()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            j();
            return Unit.f39065a;
        }

        public final void j() {
            ((r5) this.receiver).k0();
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public r5(@NotNull View view, String str, @NotNull Fragment fragment) {
        super(view, str, fragment);
        View view2 = view;
        this.f30012l = (MfInfoLabelView) view2.findViewById(m1.infoLabelView);
        this.f30013m = (TextView) view2.findViewById(m1.tvQuestion1Hint);
        TextInputLayout textInputLayout = (TextInputLayout) view2.findViewById(m1.tilQuestion1);
        this.f30014n = textInputLayout;
        TextInputEditText textInputEditText = (TextInputEditText) view2.findViewById(m1.etQuestion1);
        this.f30015o = textInputEditText;
        String r10 = z2.r("TXTWCL_Question_N0", IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE, (String) null, (String) null, (String) null, (String) null, 60, (Object) null);
        this.f30016p = r10;
        m0 m0Var = new m0(s0.Question1);
        this.f30017q = m0Var;
        this.f30018r = new d1(textInputEditText, textInputLayout, r10, m0Var, (x0) null, 16, (DefaultConstructorMarker) null);
        TextInputLayout textInputLayout2 = (TextInputLayout) view2.findViewById(m1.tilAnswer1);
        this.f30019s = textInputLayout2;
        TextInputEditText textInputEditText2 = (TextInputEditText) view2.findViewById(m1.etAnswer1);
        this.f30020t = textInputEditText2;
        String r11 = z2.r("TXTWCL_Answer_N0", IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE, (String) null, (String) null, (String) null, (String) null, 60, (Object) null);
        this.f30021u = r11;
        m0 m0Var2 = new m0(s0.Answer1);
        this.f30022v = m0Var2;
        this.f30023w = new d1(textInputEditText2, textInputLayout2, r11, m0Var2, (x0) null, 16, (DefaultConstructorMarker) null);
        this.f30024x = (TextView) view2.findViewById(m1.tvQuestion2Hint);
        TextInputLayout textInputLayout3 = (TextInputLayout) view2.findViewById(m1.tilQuestion2);
        this.f30025y = textInputLayout3;
        TextInputEditText textInputEditText3 = (TextInputEditText) view2.findViewById(m1.etQuestion2);
        this.f30026z = textInputEditText3;
        String r12 = z2.r("TXTWCL_Question_N0", "2", (String) null, (String) null, (String) null, (String) null, 60, (Object) null);
        this.A = r12;
        m0 m0Var3 = new m0(s0.Question2);
        this.B = m0Var3;
        this.C = new d1(textInputEditText3, textInputLayout3, r12, m0Var3, (x0) null, 16, (DefaultConstructorMarker) null);
        TextInputLayout textInputLayout4 = (TextInputLayout) view2.findViewById(m1.tilAnswer2);
        this.D = textInputLayout4;
        TextInputEditText textInputEditText4 = (TextInputEditText) view2.findViewById(m1.etAnswer2);
        this.E = textInputEditText4;
        String r13 = z2.r("TXTWCL_Answer_N0", "2", (String) null, (String) null, (String) null, (String) null, 60, (Object) null);
        this.F = r13;
        m0 m0Var4 = new m0(s0.Answer2);
        this.G = m0Var4;
        this.H = new d1(textInputEditText4, textInputLayout4, r13, m0Var4, (x0) null, 16, (DefaultConstructorMarker) null);
    }

    private final void d0() {
        d1.j(this.f30023w, d1.b.a.Text, (String) null, new b(this), (Function1) null, 10, (Object) null);
        l0();
    }

    private final void e0() {
        d1.j(this.H, d1.b.a.Text, (String) null, new c(this), (Function1) null, 10, (Object) null);
        m0();
    }

    private final void f0() {
        d1.j(this.f30018r, d1.b.a.Text, (String) null, (Function1) null, (Function1) null, 14, (Object) null);
        TextView textView = this.f30013m;
        if (textView != null) {
            textView.setText(this.I);
        }
        TextInputEditText textInputEditText = this.f30015o;
        if (textInputEditText != null) {
            v1 v1Var = v1.f28794a;
            v1Var.n(textInputEditText);
            v1Var.e(textInputEditText);
        }
        o5 o5Var = new o5(this);
        TextInputLayout textInputLayout = this.f30014n;
        if (textInputLayout != null) {
            textInputLayout.setOnClickListener(o5Var);
        }
        TextInputEditText textInputEditText2 = this.f30015o;
        if (textInputEditText2 != null) {
            textInputEditText2.setOnClickListener(o5Var);
        }
    }

    /* access modifiers changed from: private */
    public static final void g0(r5 r5Var, View view) {
        TextInputLayout textInputLayout = r5Var.f30014n;
        if (textInputLayout != null) {
            textInputLayout.setEnabled(false);
        }
        TextInputEditText textInputEditText = r5Var.f30015o;
        if (textInputEditText != null) {
            textInputEditText.setEnabled(false);
        }
        be.p.f20666h0.a(new d(r5Var));
    }

    private final void h0() {
        d1.j(this.C, d1.b.a.Text, (String) null, (Function1) null, (Function1) null, 14, (Object) null);
        TextView textView = this.f30024x;
        if (textView != null) {
            textView.setText(this.I);
        }
        TextInputEditText textInputEditText = this.f30026z;
        if (textInputEditText != null) {
            v1 v1Var = v1.f28794a;
            v1Var.n(textInputEditText);
            v1Var.e(textInputEditText);
        }
        q5 q5Var = new q5(this);
        TextInputLayout textInputLayout = this.f30025y;
        if (textInputLayout != null) {
            textInputLayout.setOnClickListener(q5Var);
        }
        TextInputEditText textInputEditText2 = this.f30026z;
        if (textInputEditText2 != null) {
            textInputEditText2.setOnClickListener(q5Var);
        }
    }

    /* access modifiers changed from: private */
    public static final void i0(r5 r5Var, View view) {
        TextInputLayout textInputLayout = r5Var.f30025y;
        if (textInputLayout != null) {
            textInputLayout.setEnabled(false);
        }
        TextInputEditText textInputEditText = r5Var.f30026z;
        if (textInputEditText != null) {
            textInputEditText.setEnabled(false);
        }
        q.f20669h0.a(new e(r5Var));
    }

    private final void j0() {
        Long l10;
        Long l11;
        TextInputEditText textInputEditText;
        TextInputEditText textInputEditText2;
        TextInputEditText textInputEditText3;
        TextInputEditText textInputEditText4;
        UserInfo F2 = MfRAMService.R1().F2();
        v vVar = v.f40767a;
        if (F2 != null) {
            l10 = Long.valueOf(F2.getChallengeQuestionId1());
        } else {
            l10 = null;
        }
        wf.d d10 = vVar.d(l10);
        if (d10 != null) {
            vVar.k(d10);
            if (j4.f31247a.M()) {
                TextInputLayout textInputLayout = this.f30014n;
                if (!(textInputLayout == null || (textInputEditText4 = this.f30015o) == null)) {
                    v1.f28794a.h((String) null, textInputLayout, textInputEditText4, new f(this));
                }
                TextInputLayout textInputLayout2 = this.f30019s;
                if (!(textInputLayout2 == null || (textInputEditText3 = this.f30020t) == null)) {
                    v1.f28794a.h((String) null, textInputLayout2, textInputEditText3, new g(this));
                }
                this.K = false;
            }
            n0(false);
        }
        if (F2 != null) {
            l11 = Long.valueOf(F2.getChallengeQuestionId2());
        } else {
            l11 = null;
        }
        wf.d d11 = vVar.d(l11);
        if (d11 != null) {
            vVar.l(d11);
            if (j4.f31247a.M()) {
                TextInputLayout textInputLayout3 = this.f30025y;
                if (!(textInputLayout3 == null || (textInputEditText2 = this.f30026z) == null)) {
                    v1.f28794a.h((String) null, textInputLayout3, textInputEditText2, new h(this));
                }
                TextInputLayout textInputLayout4 = this.D;
                if (!(textInputLayout4 == null || (textInputEditText = this.E) == null)) {
                    v1.f28794a.h((String) null, textInputLayout4, textInputEditText, new i(this));
                }
                this.L = false;
            }
            q0(false);
        }
    }

    /* access modifiers changed from: private */
    public final void k0() {
        f0.o(f0.f28664a, z2.r("TXTMOB_Challenge_question_answer_is_l_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), (String) null, (List) null, (Function0) null, false, A(), 30, (Object) null);
    }

    private final void l0() {
        boolean z10;
        float f10;
        TextInputLayout textInputLayout = this.f30019s;
        if (textInputLayout != null) {
            if (v.f40767a.f() != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            textInputLayout.setEnabled(z10);
            if (z10) {
                f10 = 1.0f;
            } else {
                f10 = 0.5f;
            }
            textInputLayout.setAlpha(f10);
        }
    }

    private final void m0() {
        boolean z10;
        float f10;
        TextInputLayout textInputLayout = this.D;
        if (textInputLayout != null) {
            if (v.f40767a.g() != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            textInputLayout.setEnabled(z10);
            if (z10) {
                f10 = 1.0f;
            } else {
                f10 = 0.5f;
            }
            textInputLayout.setAlpha(f10);
        }
    }

    private final void n0(boolean z10) {
        String str;
        String str2;
        l0 w10;
        boolean z11;
        String str3;
        TextInputEditText textInputEditText;
        Editable text;
        TextInputEditText textInputEditText2 = this.f30015o;
        Long l10 = null;
        if (textInputEditText2 == null || (text = textInputEditText2.getText()) == null) {
            str = null;
        } else {
            str = text.toString();
        }
        v vVar = v.f40767a;
        wf.d f10 = vVar.f();
        if (f10 != null) {
            str2 = f10.getLabel();
        } else {
            str2 = null;
        }
        if (!Intrinsics.a(str, str2) && (textInputEditText = this.f30020t) != null) {
            textInputEditText.setText((CharSequence) null);
            if (z10) {
                textInputEditText.post(new p5(textInputEditText));
            }
        }
        TextInputEditText textInputEditText3 = this.f30015o;
        if (textInputEditText3 != null) {
            wf.d f11 = vVar.f();
            if (f11 != null) {
                str3 = f11.getLabel();
            } else {
                str3 = null;
            }
            textInputEditText3.setText(str3);
        }
        TextView textView = this.f30013m;
        if (textView != null) {
            int i10 = 0;
            if (vVar.f() == null) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (!z11) {
                i10 = 8;
            }
            textView.setVisibility(i10);
        }
        if (this.K && (w10 = w()) != null) {
            wf.d f12 = vVar.f();
            if (f12 != null) {
                l10 = Long.valueOf(f12.a());
            }
            w10.q0(l10);
        }
    }

    static /* synthetic */ void o0(r5 r5Var, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        r5Var.n0(z10);
    }

    /* access modifiers changed from: private */
    public static final void p0(TextInputEditText textInputEditText) {
        textInputEditText.requestFocus();
        i2.f28687a.t(textInputEditText);
    }

    private final void q0(boolean z10) {
        String str;
        String str2;
        l0 w10;
        boolean z11;
        String str3;
        TextInputEditText textInputEditText;
        Editable text;
        TextInputEditText textInputEditText2 = this.f30026z;
        Long l10 = null;
        if (textInputEditText2 == null || (text = textInputEditText2.getText()) == null) {
            str = null;
        } else {
            str = text.toString();
        }
        v vVar = v.f40767a;
        wf.d g10 = vVar.g();
        if (g10 != null) {
            str2 = g10.getLabel();
        } else {
            str2 = null;
        }
        if (!Intrinsics.a(str, str2) && (textInputEditText = this.E) != null) {
            textInputEditText.setText((CharSequence) null);
            if (z10) {
                textInputEditText.post(new n5(textInputEditText));
            }
        }
        TextInputEditText textInputEditText3 = this.f30026z;
        if (textInputEditText3 != null) {
            wf.d g11 = vVar.g();
            if (g11 != null) {
                str3 = g11.getLabel();
            } else {
                str3 = null;
            }
            textInputEditText3.setText(str3);
        }
        TextView textView = this.f30024x;
        if (textView != null) {
            int i10 = 0;
            if (vVar.g() == null) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (!z11) {
                i10 = 8;
            }
            textView.setVisibility(i10);
        }
        if (this.L && (w10 = w()) != null) {
            wf.d g12 = vVar.g();
            if (g12 != null) {
                l10 = Long.valueOf(g12.a());
            }
            w10.s0(l10);
        }
    }

    static /* synthetic */ void r0(r5 r5Var, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        r5Var.q0(z10);
    }

    /* access modifiers changed from: private */
    public static final void s0(TextInputEditText textInputEditText) {
        textInputEditText.requestFocus();
        i2.f28687a.t(textInputEditText);
    }

    public boolean I() {
        return false;
    }

    @NotNull
    public List<d1> O() {
        boolean z10;
        d1[] d1VarArr = new d1[4];
        boolean z11 = false;
        d1VarArr[0] = this.f30018r;
        d1 d1Var = this.f30023w;
        v vVar = v.f40767a;
        if (vVar.f() == null || !this.K) {
            z10 = false;
        } else {
            z10 = true;
        }
        d1 d1Var2 = null;
        if (!z10) {
            d1Var = null;
        }
        d1VarArr[1] = d1Var;
        d1VarArr[2] = this.C;
        d1 d1Var3 = this.H;
        if (vVar.g() != null && this.L) {
            z11 = true;
        }
        if (z11) {
            d1Var2 = d1Var3;
        }
        d1VarArr[3] = d1Var2;
        return r.o(d1VarArr);
    }

    @NotNull
    public List<PYRUserDataUpdateType> S() {
        return r.m(PYRUserDataUpdateType.PYRUPD_ChallengeQuestion1Id, PYRUserDataUpdateType.PYRUPD_ChallengeQuestion1Answer, PYRUserDataUpdateType.PYRUPD_ChallengeQuestion2Id, PYRUserDataUpdateType.PYRUPD_ChallengeQuestion2Answer);
    }

    public boolean T() {
        return i0.D(this, false, 1, (Object) null);
    }

    public void m(@NotNull JsonObject jsonObject, int i10) {
        super.m(jsonObject, i10);
        this.f30012l.b(z2.r("TXTWCL_If_you_forget_your_passwordX_y_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), new a(this));
        f0();
        d0();
        h0();
        e0();
        j0();
    }

    @NotNull
    public String q() {
        return "sn.r2d.challenge_questions";
    }

    public void s(boolean z10) {
        super.s(z10);
        if (z10) {
            sd.a.h(q());
            sd.c.f28159a.C(q());
            o0(this, false, 1, (Object) null);
            l0();
            r0(this, false, 1, (Object) null);
            m0();
            i2.l(this.f30020t);
        }
    }

    public void t() {
        v.f40767a.i();
        super.t();
    }
}
