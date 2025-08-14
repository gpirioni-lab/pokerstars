package cf;

import android.text.Editable;
import android.text.InputFilter;
import android.text.Layout;
import android.text.SpannedString;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.MotionEvent;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.appcompat.widget.SwitchCompat;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import com.google.android.material.textfield.TextInputLayout;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.fragments.b8;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.a1;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.j4;
import com.pokerstars.mf.l8;
import com.pokerstars.mf.v1;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.api.ScreenType;
import com.pokerstars.mpbba.api.components.MessageBoxFragment;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import com.pokerstars.mpbba.impl.utils.HtmlCompat;
import com.pokerstars.mpsrv.Error;
import com.pokerstars.mpsrv.mpsrvConstants;
import ge.m;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.p;
import kotlin.text.Regex;
import ld.k1;
import ld.m1;
import le.l0;
import org.jetbrains.annotations.NotNull;
import we.i2;
import we.m0;
import we.o0;
import we.p1;
import wf.r0;
import wf.u;

public final class m5 extends i0 {
    /* access modifiers changed from: private */
    @NotNull
    public final String A = z2.r("TXTMOB_Incorrect_Bonus_Code", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
    /* access modifiers changed from: private */
    @NotNull
    public final String B = z2.r("TXTMOB_You_have_entered_an_incorrect__ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
    /* access modifiers changed from: private */
    @NotNull
    public final String C = z2.r("TXTMOB_Validation_not_possible", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
    /* access modifiers changed from: private */
    @NotNull
    public final String D = z2.r("TXTMOB_Currently_we_are_unable_to_val_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
    @NotNull
    private final b E = new b();

    /* renamed from: l  reason: collision with root package name */
    private final LinearLayoutCompat f29863l;

    /* renamed from: m  reason: collision with root package name */
    private final TextView f29864m;

    /* renamed from: n  reason: collision with root package name */
    private final TextView f29865n;

    /* renamed from: o  reason: collision with root package name */
    private final CardView f29866o;

    /* renamed from: p  reason: collision with root package name */
    private final ImageView f29867p;

    /* renamed from: q  reason: collision with root package name */
    private final TextView f29868q;

    /* renamed from: r  reason: collision with root package name */
    private final TextView f29869r;

    /* renamed from: s  reason: collision with root package name */
    private final TextView f29870s;
    /* access modifiers changed from: private */

    /* renamed from: t  reason: collision with root package name */
    public final SwitchCompat f29871t;

    /* renamed from: u  reason: collision with root package name */
    private final LinearLayout f29872u;

    /* renamed from: v  reason: collision with root package name */
    private final TextView f29873v;

    /* renamed from: w  reason: collision with root package name */
    private final TextView f29874w;

    /* renamed from: x  reason: collision with root package name */
    private final TextInputLayout f29875x;

    /* renamed from: y  reason: collision with root package name */
    private final EditText f29876y;
    @NotNull

    /* renamed from: z  reason: collision with root package name */
    private final r0 f29877z;

    public static final class a extends ue.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ m5 f29878a;

        a(m5 m5Var) {
            this.f29878a = m5Var;
        }

        public void a(@NotNull String str) {
            SwitchCompat c02 = this.f29878a.f29871t;
            if (c02 != null) {
                c02.setChecked(false);
            }
        }
    }

    public static final class b implements View.OnTouchListener {
        b() {
        }

        public boolean onTouch(View view, MotionEvent motionEvent) {
            boolean z10;
            if (!(view instanceof TextView)) {
                return false;
            }
            TextView textView = (TextView) view;
            CharSequence text = textView.getText();
            if (motionEvent != null && (text instanceof SpannedString) && (motionEvent.getAction() == 1 || motionEvent.getAction() == 0)) {
                int x10 = (((int) motionEvent.getX()) - textView.getTotalPaddingLeft()) + textView.getScrollX();
                Layout layout = textView.getLayout();
                int offsetForHorizontal = layout.getOffsetForHorizontal(layout.getLineForVertical((((int) motionEvent.getY()) - textView.getTotalPaddingTop()) + textView.getScrollY()), (float) x10);
                ClickableSpan[] clickableSpanArr = (ClickableSpan[]) ((SpannedString) text).getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                if (clickableSpanArr.length == 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (!z10) {
                    if (motionEvent.getAction() == 1) {
                        clickableSpanArr[0].onClick(view);
                    }
                    return true;
                }
            }
            return false;
        }
    }

    /* synthetic */ class c extends p implements Function0<Boolean> {
        c(Object obj) {
            super(0, obj, m5.class, "validateBonusCode", "validateBonusCode()Z", 0);
        }

        @NotNull
        /* renamed from: j */
        public final Boolean invoke() {
            return Boolean.valueOf(((m5) this.receiver).s0());
        }
    }

    public static final class d implements a1 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ m5 f29879a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f29880b;

        d(m5 m5Var, String str) {
            this.f29879a = m5Var;
            this.f29880b = str;
        }

        public void a(Object obj, Object obj2, Error error) {
            boolean z10;
            if (this.f29879a.E()) {
                Fragment u10 = this.f29879a.u();
                if (u10 == null || !u10.isResumed()) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (!z10) {
                    return;
                }
                if (obj2 instanceof Boolean) {
                    Boolean bool = (Boolean) obj2;
                    if (bool.booleanValue()) {
                        l0 w10 = this.f29879a.w();
                        if (w10 != null) {
                            w10.o0(this.f29880b);
                        }
                        m z11 = this.f29879a.z();
                        if (z11 != null) {
                            z11.d();
                        }
                    } else {
                        m z12 = this.f29879a.z();
                        if (z12 != null) {
                            z12.k(true);
                        }
                        m5 m5Var = this.f29879a;
                        m5Var.l0(m5Var.A, this.f29879a.B, this.f29880b);
                    }
                    this.f29879a.Q(bool.booleanValue());
                    m z13 = this.f29879a.z();
                    if (z13 != null) {
                        z13.i(false);
                        return;
                    }
                    return;
                }
                m5 m5Var2 = this.f29879a;
                m5Var2.l0(m5Var2.C, this.f29879a.D, this.f29880b);
            }
        }
    }

    public m5(@NotNull View view, String str, @NotNull Fragment fragment) {
        super(view, str, fragment);
        this.f29863l = (LinearLayoutCompat) view.findViewById(m1.llBonusSwitch);
        this.f29864m = (TextView) view.findViewById(m1.tvWelcomeBonus);
        this.f29865n = (TextView) view.findViewById(m1.tvBonusCode);
        this.f29866o = (CardView) view.findViewById(m1.cvWelcomeBonus);
        this.f29867p = (ImageView) view.findViewById(m1.ivWelcomeBonus);
        this.f29868q = (TextView) view.findViewById(m1.tvWelcomeBonusName);
        this.f29869r = (TextView) view.findViewById(m1.tvWelcomeBonusInfo);
        this.f29870s = (TextView) view.findViewById(m1.tvWelcomeBonusTermsTitle);
        this.f29871t = (SwitchCompat) view.findViewById(m1.scSwitch);
        this.f29872u = (LinearLayout) view.findViewById(m1.llWelcomeBonusTerms);
        this.f29873v = (TextView) view.findViewById(m1.tvWelcomeBonusTerms);
        this.f29874w = (TextView) view.findViewById(m1.tvBonusCodeLabel);
        this.f29875x = (TextInputLayout) view.findViewById(m1.tilBonusCode);
        EditText editText = (EditText) view.findViewById(m1.etBonusCode);
        this.f29876y = editText;
        this.f29877z = new r0(editText, (Function0<Boolean>) new c(this));
    }

    /* access modifiers changed from: private */
    public static final void h0(m5 m5Var, View view) {
        sd.c.f28159a.q("welcomeBonus");
        l0 w10 = m5Var.w();
        if (w10 != null) {
            w10.m1(true);
        }
        m5Var.q0();
    }

    /* access modifiers changed from: private */
    public static final void i0(m5 m5Var, View view) {
        sd.c.f28159a.q(WebComponentsConstants.StarsWebConstants.BONUS_CODE);
        l0 w10 = m5Var.w();
        if (w10 != null) {
            w10.m1(false);
        }
        m5Var.q0();
    }

    /* access modifiers changed from: private */
    public static final void j0(m5 m5Var, SwitchCompat switchCompat, CompoundButton compoundButton, boolean z10) {
        m5Var.o0(z10);
        l8.f31330a.D(switchCompat);
    }

    /* access modifiers changed from: private */
    public static final void k0(m5 m5Var) {
        i2.f28687a.t(m5Var.f29876y);
    }

    /* access modifiers changed from: private */
    public final void l0(String str, String str2, String str3) {
        sd.c.f28159a.w("INVALID_BONUS_CODE", "", mpsrvConstants.PYRErrorContextSignUp, WebComponentsConstants.StarsWebConstants.BONUS_CODE);
        m z10 = z();
        if (z10 != null) {
            z10.k(true);
        }
        m z11 = z();
        if (z11 != null) {
            z11.i(false);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new MessageBoxFragment.AlertScreenButton(z2.r("TXTCLI_Yes", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), mpsrvConstants.PYRBEButtonNameYes, new j5(this, str3)));
        arrayList.add(new MessageBoxFragment.AlertScreenButton(z2.r("TXTCLI_No", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), mpsrvConstants.PYRBEButtonNameNo, new k5(this)));
        Navigator.PresentationRequest presentationRequest = new Navigator.PresentationRequest(ScreenType.DIALOG, b8.K0(new b8(), str, str2, true, arrayList, Boolean.FALSE, 0, 32, (Object) null), Navigator.AnimationType.FADE_IN_OUT, (Navigator.OnCompletedListener) null, (Class) null, (Object) null, 48, (DefaultConstructorMarker) null);
        presentationRequest.setParentFragmentTag(A());
        g3.w(presentationRequest);
    }

    /* access modifiers changed from: private */
    public static final void m0(m5 m5Var) {
        i2.f28687a.t(m5Var.f29876y);
    }

    /* access modifiers changed from: private */
    public static final void n0(m5 m5Var, String str) {
        l0 w10 = m5Var.w();
        if (w10 != null) {
            w10.o0(str);
        }
        m z10 = m5Var.z();
        if (z10 != null) {
            z10.d();
        }
    }

    private final void o0(boolean z10) {
        qe.b bVar;
        l0 w10 = w();
        if (w10 != null) {
            l0 w11 = w();
            boolean z11 = true;
            if (w11 == null || !w11.h0()) {
                z11 = false;
            }
            String str = null;
            if (z11 && z10 && (bVar = u.f40752d) != null) {
                str = bVar.a();
            }
            w10.o0(str);
        }
    }

    private final void p0(View view, boolean z10) {
        view.setBackground(androidx.core.content.a.getDrawable(view.getContext(), z10 ? k1.deposit_active_switch_frame : k1.deposit_inactive_switch_frame));
    }

    private final void q0() {
        boolean z10;
        TextInputLayout textInputLayout = this.f29875x;
        boolean z11 = false;
        if (textInputLayout != null && textInputLayout.hasFocus()) {
            z11 = true;
        }
        if (z11) {
            this.f29875x.clearFocus();
            i2.l(this.f29875x);
        }
        l0 w10 = w();
        if (w10 != null) {
            z10 = w10.h0();
        } else {
            z10 = true;
        }
        TextView textView = this.f29864m;
        if (textView != null) {
            p0(textView, z10);
        }
        TextView textView2 = this.f29865n;
        if (textView2 != null) {
            p0(textView2, !z10);
        }
        CardView cardView = this.f29866o;
        if (cardView != null) {
            r0(cardView, z10);
        }
        TextView textView3 = this.f29874w;
        if (textView3 != null) {
            r0(textView3, !z10);
        }
        TextInputLayout textInputLayout2 = this.f29875x;
        if (textInputLayout2 != null) {
            r0(textInputLayout2, !z10);
        }
        SwitchCompat switchCompat = this.f29871t;
        if (switchCompat != null) {
            o0(switchCompat.isChecked());
        }
    }

    private final void r0(View view, boolean z10) {
        view.setVisibility(z10 ? 0 : 8);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0006, code lost:
        r0 = r0.getText();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean s0() {
        /*
            r3 = this;
            android.widget.EditText r0 = r3.f29876y
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L_0x0014
            android.text.Editable r0 = r0.getText()
            if (r0 == 0) goto L_0x0014
            boolean r0 = kotlin.text.r.E(r0)
            r0 = r0 ^ r2
            if (r0 != r2) goto L_0x0014
            r1 = 1
        L_0x0014:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.m5.s0():boolean");
    }

    private final void t0(String str) {
        m z10 = z();
        if (z10 != null) {
            z10.k(false);
        }
        m z11 = z();
        if (z11 != null) {
            z11.i(true);
        }
        u.f40749a.i(p1.C(str), new d(this, str));
    }

    public boolean I() {
        boolean z10;
        String str;
        Editable text;
        l0 w10 = w();
        boolean z11 = true;
        if (w10 == null || w10.h0()) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            EditText editText = this.f29876y;
            if (editText == null || (text = editText.getText()) == null) {
                str = null;
            } else {
                str = text.toString();
            }
            if (!p1.u(str)) {
                TextInputLayout textInputLayout = this.f29875x;
                if (textInputLayout != null) {
                    textInputLayout.requestFocus();
                }
                EditText editText2 = this.f29876y;
                if (editText2 != null) {
                    editText2.post(new l5(this));
                }
                return true;
            }
        }
        l0 w11 = w();
        if (w11 == null || !w11.h0()) {
            z11 = false;
        }
        if (z11) {
            return false;
        }
        return super.I();
    }

    @NotNull
    public List<r0> O() {
        return q.e(this.f29877z);
    }

    public boolean T() {
        boolean z10;
        l0 w10 = w();
        if (w10 == null || !w10.h0()) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            return true;
        }
        Editable editable = null;
        if (!i0.D(this, false, 1, (Object) null)) {
            return true;
        }
        EditText editText = this.f29876y;
        if (editText != null) {
            editable = editText.getText();
        }
        t0(String.valueOf(editable));
        return false;
    }

    public void m(@NotNull JsonObject jsonObject, int i10) {
        String str;
        String str2;
        String e10;
        String str3;
        String str4;
        int i11;
        super.m(jsonObject, i10);
        TextView textView = this.f29864m;
        if (textView != null) {
            textView.setOnClickListener(new g5(this));
        }
        TextView textView2 = this.f29865n;
        if (textView2 != null) {
            textView2.setOnClickListener(new h5(this));
        }
        EditText editText = this.f29876y;
        boolean z10 = true;
        int i12 = 0;
        if (editText != null) {
            editText.setTag(l8.f31330a.m(), WebComponentsConstants.StarsWebConstants.BONUS_CODE);
            editText.addTextChangedListener(new a(this));
            if (j4.f31247a.c0()) {
                editText.setFilters((InputFilter[]) new InputFilter.AllCaps[]{new InputFilter.AllCaps()});
            }
        }
        boolean a10 = Intrinsics.a(u.f40751c, Boolean.TRUE);
        Regex regex = null;
        boolean d10 = v1.d("swc-affiliate-bonus", false, 2, (Object) null);
        LinearLayoutCompat linearLayoutCompat = this.f29863l;
        if (linearLayoutCompat != null) {
            if (!a10 || !d10) {
                i11 = 8;
            } else {
                i11 = 0;
            }
            linearLayoutCompat.setVisibility(i11);
        }
        if (d10) {
            l0 w10 = w();
            if (w10 != null) {
                w10.m1(false);
            }
            q0();
        }
        if (a10) {
            l0 w11 = w();
            if (w11 != null) {
                w11.m1(true);
            }
            q0();
            qe.b bVar = u.f40752d;
            ImageView imageView = this.f29867p;
            if (bVar != null) {
                str = bVar.b();
            } else {
                str = null;
            }
            o0.i(imageView, str, k1.gi_loader_poker_04);
            TextView textView3 = this.f29868q;
            if (textView3 != null) {
                if (bVar == null || (str4 = bVar.d()) == null) {
                    str4 = "";
                }
                textView3.setText(str4);
                if (str4.length() <= 0) {
                    z10 = false;
                }
                if (!z10) {
                    i12 = 8;
                }
                textView3.setVisibility(i12);
            }
            TextView textView4 = this.f29869r;
            if (textView4 != null) {
                Fragment u10 = u();
                if (bVar != null) {
                    str3 = bVar.c();
                } else {
                    str3 = null;
                }
                textView4.setText(HtmlCompat.fromHtml(u10, str3));
                textView4.setMovementMethod(LinkMovementMethod.getInstance());
            }
            TextView textView5 = this.f29870s;
            if (textView5 != null) {
                textView5.setText(z2.r("TXTCLI_Terms_X_Conditions", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            }
            TextView textView6 = this.f29873v;
            if (textView6 != null) {
                m0 m0Var = m0.f28724a;
                Fragment u11 = u();
                if (bVar == null || (e10 = bVar.e()) == null) {
                    str2 = null;
                } else {
                    str2 = s.n1(e10).toString();
                }
                String O1 = MfLobbyService.n1().O1();
                if (O1 != null) {
                    regex = new Regex(O1);
                }
                textView6.setText(m0Var.h(u11, str2, regex));
                textView6.setOnTouchListener(this.E);
            }
            SwitchCompat switchCompat = this.f29871t;
            if (switchCompat != null) {
                switchCompat.setTag(l8.f31330a.m(), "chooseBonus");
                switchCompat.setOnCheckedChangeListener(new i5(this, switchCompat));
                switchCompat.setChecked(j4.f31247a.j0());
            }
            i2.f28687a.g(this.f29872u);
        }
    }

    @NotNull
    public String q() {
        return "sn.r2d.bonuses";
    }

    public void s(boolean z10) {
        super.s(z10);
        if (z10) {
            sd.a.h(q());
            sd.c.f28159a.C(q());
            EditText editText = this.f29876y;
            if (editText != null) {
                l8.f31330a.p(editText);
            }
            i2.l(this.f29876y);
            m z11 = z();
            if (z11 != null) {
                z11.k(true);
            }
        }
    }
}
