package cf;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.text.Editable;
import android.view.View;
import android.view.animation.AnticipateOvershootInterpolator;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.fragment.app.Fragment;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.analytics.reporting.MfAppHealthClient;
import com.pokerstars.casinog.views.MfSuggestionView;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y7;
import com.pokerstars.mf.z2;
import com.pokerstars.mpsrv.AcceptanceCriterion;
import com.pokerstars.mpsrv.AcceptanceStatus;
import com.pokerstars.mpsrv.Authentication;
import com.pokerstars.mpsrv.Configuration;
import com.pokerstars.mpsrv.Error;
import com.pokerstars.mpsrv.PYRAcceptanceCriterionType;
import com.pokerstars.mpsrv.VectorString;
import com.pokerstars.mpsrv.mpsrvConstants;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import ld.f0;
import ld.m1;
import ld.o1;
import le.l0;
import org.jetbrains.annotations.NotNull;
import sd.d;
import we.g0;
import we.i2;
import we.p1;
import we.z;
import wf.d1;
import wf.f1;
import wf.m0;
import wf.s0;
import ze.x0;

public final class a8 extends i0 {
    @NotNull

    /* renamed from: w  reason: collision with root package name */
    public static final a f29382w = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public final TextInputLayout f29383l;

    /* renamed from: m  reason: collision with root package name */
    private final TextInputEditText f29384m;
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    private final String f29385n;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final m0 f29386o;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    public final d1 f29387p;

    /* renamed from: q  reason: collision with root package name */
    private LinearLayoutCompat f29388q;
    /* access modifiers changed from: private */

    /* renamed from: r  reason: collision with root package name */
    public x0 f29389r;
    /* access modifiers changed from: private */

    /* renamed from: s  reason: collision with root package name */
    public boolean f29390s;
    /* access modifiers changed from: private */

    /* renamed from: t  reason: collision with root package name */
    public long f29391t = -1;

    /* renamed from: u  reason: collision with root package name */
    private final int f29392u = 2;

    /* renamed from: v  reason: collision with root package name */
    private t6 f29393v;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static final class b extends t implements Function1<String, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ a8 f29394l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(a8 a8Var) {
            super(1);
            this.f29394l = a8Var;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((String) obj);
            return Unit.f39065a;
        }

        public final void invoke(@NotNull String str) {
            this.f29394l.f29390s = false;
            l0 w10 = this.f29394l.w();
            if (w10 != null) {
                w10.l1(str);
            }
            f1 f1Var = f1.f40630c;
            l0 w11 = this.f29394l.w();
            f1Var.d(w11 != null ? w11.d0() : null);
        }
    }

    static final class c extends t implements Function1<Boolean, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ a8 f29395l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(a8 a8Var) {
            super(1);
            this.f29395l = a8Var;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke(((Boolean) obj).booleanValue());
            return Unit.f39065a;
        }

        public final void invoke(boolean z10) {
            if (!z10 && this.f29395l.f29387p.b()) {
                boolean unused = this.f29395l.j0();
            }
        }
    }

    public static final class d extends t6 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a8 f29396a;

        static final class a extends t implements Function0<Unit> {

            /* renamed from: l  reason: collision with root package name */
            public static final a f29397l = new a();

            a() {
                super(0);
            }

            public final void invoke() {
                ke.a.f26474a.a();
            }
        }

        static final class b extends t implements Function0<Unit> {

            /* renamed from: l  reason: collision with root package name */
            public static final b f29398l = new b();

            b() {
                super(0);
            }

            public final void invoke() {
                ke.a.f26474a.a();
            }
        }

        d(a8 a8Var) {
            this.f29396a = a8Var;
        }

        /* access modifiers changed from: private */
        public static final void e0(a8 a8Var, VectorString vectorString) {
            a8Var.g0(vectorString);
        }

        public void u() {
            super.u();
            this.f29396a.f29390s = true;
            this.f29396a.f29391t = -1;
            TextInputLayout Z = this.f29396a.f29383l;
            if (Z != null) {
                this.f29396a.R(Z, z2.r("TXTCLI_Stars_ID", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), true);
            }
            x0 X = this.f29396a.f29389r;
            if (X != null) {
                X.i();
            }
            z.b(a.f29397l);
        }

        public void v(@NotNull Error error, VectorString vectorString) {
            boolean z10;
            String str;
            super.v(error, vectorString);
            this.f29396a.f29390s = false;
            this.f29396a.f29391t = -1;
            boolean z11 = true;
            if (vectorString == null || !(!vectorString.isEmpty())) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (z10) {
                l0 w10 = this.f29396a.w();
                if (w10 != null) {
                    str = w10.d0();
                } else {
                    str = null;
                }
                if (str != null && !r.E(str)) {
                    z11 = false;
                }
                if (!z11) {
                    i2.l(this.f29396a.f29383l);
                    sd.c.f28159a.A("Suggested UserName", d.a.kBEInputType_dropdown);
                    TextInputLayout Z = this.f29396a.f29383l;
                    if (Z != null) {
                        this.f29396a.R(Z, z2.r("TXTMOB_Username_is_not_availableX", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), false);
                    }
                    f0.M.postDelayed(new b8(this.f29396a, vectorString), 500);
                    z.b(b.f29398l);
                }
            }
            if (error.getCode() == 3) {
                TextInputLayout Z2 = this.f29396a.f29383l;
                if (Z2 != null) {
                    this.f29396a.R(Z2, z2.r("TXTMOB_Username_may_contain_A_ZX_0_9X_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), false);
                }
            } else {
                TextInputLayout Z3 = this.f29396a.f29383l;
                if (Z3 != null) {
                    this.f29396a.R(Z3, z2.r("TXTWCL_Invalid_usernameX", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), false);
                }
            }
            x0 X = this.f29396a.f29389r;
            if (X != null) {
                X.i();
            }
            z.b(b.f29398l);
        }
    }

    public static final class e implements Animator.AnimatorListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ MfSuggestionView f29399a;

        public e(MfSuggestionView mfSuggestionView) {
            this.f29399a = mfSuggestionView;
        }

        public void onAnimationCancel(@NotNull Animator animator) {
        }

        public void onAnimationEnd(@NotNull Animator animator) {
        }

        public void onAnimationRepeat(@NotNull Animator animator) {
        }

        public void onAnimationStart(@NotNull Animator animator) {
            this.f29399a.setVisibility(0);
        }
    }

    static final class f extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        public static final f f29400l = new f();

        f() {
            super(0);
        }

        public final void invoke() {
            ke.a.f26474a.c();
        }
    }

    static final class g extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ a8 f29401l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        g(a8 a8Var) {
            super(0);
            this.f29401l = a8Var;
        }

        public final void invoke() {
            sd.c.f28159a.b(this.f29401l.f29391t, mpsrvConstants.PYRErrorContextSignUp, "userId");
        }
    }

    public a8(@NotNull View view, String str, @NotNull Fragment fragment) {
        super(view, str, fragment);
        TextInputLayout textInputLayout = (TextInputLayout) view.findViewById(m1.tilUsername);
        this.f29383l = textInputLayout;
        TextInputEditText textInputEditText = (TextInputEditText) view.findViewById(m1.etUsername);
        this.f29384m = textInputEditText;
        String r10 = z2.r("TXTCLI_Stars_ID", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        this.f29385n = r10;
        m0 m0Var = new m0(s0.Username);
        this.f29386o = m0Var;
        this.f29387p = new d1(textInputEditText, textInputLayout, r10, m0Var, (wf.x0) null, 16, (DefaultConstructorMarker) null);
    }

    private final void e0() {
        this.f29393v = new d(this);
    }

    private final void f0() {
        t6 t6Var = this.f29393v;
        if (t6Var != null) {
            t6Var.b();
        }
        this.f29393v = null;
    }

    /* access modifiers changed from: private */
    public final void g0(VectorString vectorString) {
        View view;
        LinearLayoutCompat linearLayoutCompat;
        int i10;
        View view2;
        JsonObject L = w1.L(y7.e().h("r2d-username-suggestion-popup-dialog-style"));
        TextInputLayout textInputLayout = this.f29383l;
        if (textInputLayout != null) {
            x0.a f10 = new x0.a(this.itemView.getContext(), textInputLayout).g(80).b(8388611).i(o1.r2d_username_suggestion_tooltip_popup_layout).e().f();
            f10.k(L);
            x0 a10 = f10.a();
            this.f29389r = a10;
            if (a10 != null) {
                a10.r();
            }
            x0 x0Var = this.f29389r;
            if (x0Var != null) {
                view = x0Var.j(m1.suggestions);
            } else {
                view = null;
            }
            if (view instanceof LinearLayoutCompat) {
                linearLayoutCompat = (LinearLayoutCompat) view;
            } else {
                linearLayoutCompat = null;
            }
            this.f29388q = linearLayoutCompat;
            int i11 = g0.n().x;
            int i12 = 0;
            for (Object next : vectorString) {
                int i13 = i12 + 1;
                if (i12 < 0) {
                    r.t();
                }
                String str = (String) next;
                LinearLayoutCompat linearLayoutCompat2 = this.f29388q;
                if (linearLayoutCompat2 != null) {
                    i10 = linearLayoutCompat2.getChildCount();
                } else {
                    i10 = -1;
                }
                LinearLayoutCompat linearLayoutCompat3 = this.f29388q;
                if (linearLayoutCompat3 != null && i12 < i10) {
                    if (linearLayoutCompat3 != null) {
                        view2 = linearLayoutCompat3.getChildAt(i12);
                    } else {
                        view2 = null;
                    }
                    MfSuggestionView mfSuggestionView = (MfSuggestionView) view2;
                    mfSuggestionView.setVisibility(4);
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(mfSuggestionView, "translationX", new float[]{-((float) i11), 0.0f});
                    ofFloat.addListener(new e(mfSuggestionView));
                    ofFloat.setInterpolator(new AnticipateOvershootInterpolator());
                    ofFloat.setDuration(500);
                    ofFloat.setStartDelay((((long) i12) * 70) + 200);
                    ofFloat.start();
                    mfSuggestionView.a(str);
                    mfSuggestionView.setOnClickListener(new y7(this, str));
                }
                i12 = i13;
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void h0(a8 a8Var, String str, View view) {
        sd.c.f28159a.x("Suggested UserName", d.a.kBEInputType_dropdown, "Suggested UserName");
        TextInputEditText textInputEditText = a8Var.f29384m;
        if (textInputEditText != null) {
            textInputEditText.setText(str);
        }
        a8Var.R(a8Var.f29383l, z2.r("TXTCLI_Stars_ID", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), true);
        MfRAMService.R1().a1(str);
        View focusSearch = a8Var.f29383l.focusSearch(130);
        if (focusSearch != null) {
            focusSearch.requestFocus();
        }
        f0.M.postDelayed(new z7(focusSearch), 1000);
    }

    /* access modifiers changed from: private */
    public static final void i0(View view) {
        i2.f28687a.t(view);
    }

    /* access modifiers changed from: private */
    public final boolean j0() {
        String str;
        String d02;
        boolean z10;
        MfAppHealthClient.f23736g.c();
        long generateNewRequestId = Configuration.generateNewRequestId();
        l0 w10 = w();
        String str2 = "";
        if (w10 == null || (str = w10.d0()) == null) {
            str = str2;
        }
        AcceptanceStatus checkStarsIdStrength = Authentication.checkStarsIdStrength(str, generateNewRequestId);
        x0 x0Var = this.f29389r;
        if (x0Var != null) {
            x0Var.i();
        }
        TextInputLayout textInputLayout = this.f29383l;
        if (textInputLayout != null) {
            R(textInputLayout, this.f29385n, true);
        }
        int size = checkStarsIdStrength.getCriteria().size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                break;
            }
            if (i10 < this.f29392u) {
                AcceptanceCriterion acceptanceCriterion = checkStarsIdStrength.getCriteria().get(i10);
                if (acceptanceCriterion.getType() == PYRAcceptanceCriterionType.PYRAC_AcceptanceCriterionTypeAccepted) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (!z10) {
                    TextInputLayout textInputLayout2 = this.f29383l;
                    if (textInputLayout2 != null) {
                        R(textInputLayout2, acceptanceCriterion.getLabel(), false);
                    }
                }
            }
            i10++;
        }
        boolean accepted = checkStarsIdStrength.getAccepted();
        if (checkStarsIdStrength.getAccepted() && !this.f29390s) {
            if (this.f29391t == -1) {
                z.b(f.f29400l);
                MfRAMService R1 = MfRAMService.R1();
                l0 w11 = w();
                if (!(w11 == null || (d02 = w11.d0()) == null)) {
                    str2 = d02;
                }
                this.f29391t = R1.a1(str2);
                P(new g(this));
            }
            return false;
        } else if (!accepted || !this.f29390s) {
            return false;
        } else {
            return true;
        }
    }

    public boolean I() {
        String str;
        Editable text;
        TextInputEditText textInputEditText = this.f29384m;
        if (textInputEditText == null || (text = textInputEditText.getText()) == null) {
            str = null;
        } else {
            str = text.toString();
        }
        if (p1.u(str)) {
            return super.I();
        }
        TextInputLayout textInputLayout = this.f29383l;
        if (textInputLayout != null) {
            textInputLayout.requestFocus();
        }
        i2.f28687a.t(this.f29384m);
        return true;
    }

    @NotNull
    public List<d1> O() {
        return q.e(this.f29387p);
    }

    public boolean T() {
        if (!i0.D(this, false, 1, (Object) null)) {
            return false;
        }
        return j0();
    }

    public void m(@NotNull JsonObject jsonObject, int i10) {
        super.m(jsonObject, i10);
        this.f29387p.i(d1.b.a.Username, "userId", new b(this), new c(this));
    }

    @NotNull
    public String q() {
        return "sn.r2d.credentials";
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x004c, code lost:
        if (kotlin.jvm.internal.Intrinsics.a(r4, r0) == false) goto L_0x004e;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void s(boolean r4) {
        /*
            r3 = this;
            super.s(r4)
            if (r4 == 0) goto L_0x0068
            com.pokerstars.casinog.analytics.reporting.MfAppHealthClient$c r4 = com.pokerstars.casinog.analytics.reporting.MfAppHealthClient.f23736g
            r4.h()
            java.lang.String r4 = r3.q()
            sd.a.h(r4)
            sd.c r4 = sd.c.f28159a
            java.lang.String r0 = r3.q()
            r4.C(r0)
            com.google.android.material.textfield.TextInputEditText r4 = r3.f29384m
            if (r4 == 0) goto L_0x0029
            com.pokerstars.mf.l8 r0 = com.pokerstars.mf.l8.f31330a
            r1 = 1
            android.view.View[] r1 = new android.view.View[r1]
            r2 = 0
            r1[r2] = r4
            r0.p(r1)
        L_0x0029:
            boolean r4 = r3.f29390s
            if (r4 == 0) goto L_0x004e
            com.google.android.material.textfield.TextInputEditText r4 = r3.f29384m
            r0 = 0
            if (r4 == 0) goto L_0x003d
            android.text.Editable r4 = r4.getText()
            if (r4 == 0) goto L_0x003d
            java.lang.String r4 = r4.toString()
            goto L_0x003e
        L_0x003d:
            r4 = r0
        L_0x003e:
            le.l0 r1 = r3.w()
            if (r1 == 0) goto L_0x0048
            java.lang.String r0 = r1.d0()
        L_0x0048:
            boolean r4 = kotlin.jvm.internal.Intrinsics.a(r4, r0)
            if (r4 != 0) goto L_0x0064
        L_0x004e:
            le.l0 r4 = r3.w()
            if (r4 == 0) goto L_0x0064
            java.lang.String r4 = r4.d0()
            if (r4 == 0) goto L_0x0064
            com.google.android.material.textfield.TextInputEditText r0 = r3.f29384m
            if (r0 == 0) goto L_0x0061
            r0.setText(r4)
        L_0x0061:
            r3.j0()
        L_0x0064:
            r3.e0()
            goto L_0x006f
        L_0x0068:
            r0 = -1
            r3.f29391t = r0
            r3.f0()
        L_0x006f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.a8.s(boolean):void");
    }
}
