package com.pokerstars.casinog.fragments;

import ae.d1;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.cardview.widget.CardView;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.a1;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.g9;
import com.pokerstars.mf.k1;
import com.pokerstars.mf.l8;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.w2;
import com.pokerstars.mf.y7;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mpsrv.Authorization;
import com.pokerstars.mpsrv.Error;
import com.pokerstars.mpsrv.PYRWebTokenType;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import ld.f0;
import ld.m1;
import le.k0;
import org.jetbrains.annotations.NotNull;
import sd.d;
import tf.q;
import we.p1;
import we.z;

public final class l1 extends l0 {
    @NotNull
    public static final a X = new a((DefaultConstructorMarker) null);
    private boolean R;
    private d1 S;
    private w2 T;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* access modifiers changed from: private */
        public final boolean b(CompoundButton... compoundButtonArr) {
            boolean z10;
            boolean z11 = true;
            for (CompoundButton compoundButton : compoundButtonArr) {
                if (compoundButton != null) {
                    if (compoundButton.isChecked() || compoundButton.getVisibility() != 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    z11 &= z10;
                }
            }
            return z11;
        }

        public static /* synthetic */ l1 d(a aVar, String str, String str2, String str3, Date date, Long l10, String str4, int i10, Object obj) {
            return aVar.c(str, str2, str3, (i10 & 8) != 0 ? null : date, (i10 & 16) != 0 ? null : l10, (i10 & 32) != 0 ? null : str4);
        }

        @NotNull
        public final l1 c(@NotNull String str, @NotNull String str2, @NotNull String str3, Date date, Long l10, String str4) {
            l1 l1Var = new l1();
            Bundle bundle = new Bundle();
            bundle.putString("ARG_STARS_ID", str);
            bundle.putString("ARG_PASSWORD", str2);
            bundle.putString("ARG_EMAIL", str3);
            if (l10 != null) {
                bundle.putLong("ARG_DOCUMENT_TYPE", l10.longValue());
            }
            if (str4 != null) {
                bundle.putString("ARG_DOCUMENT_NUMBER", str4);
            }
            bundle.putString("ARG_EMAIL", str3);
            bundle.putSerializable("ARG_DATE_OF_BIRTH", date);
            l1Var.setArguments(bundle);
            return l1Var;
        }
    }

    public static final class b extends t6 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ l1 f24226a;

        b(l1 l1Var) {
            this.f24226a = l1Var;
        }

        public void y(@NotNull Error error) {
            g3.f(this.f24226a, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null);
        }
    }

    public static final class c implements a1 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ l1 f24227a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ d1 f24228b;

        c(l1 l1Var, d1 d1Var) {
            this.f24227a = l1Var;
            this.f24228b = d1Var;
        }

        /* access modifiers changed from: private */
        public static final void c(Object obj, View view) {
            String obj2 = obj.toString();
            sd.c.f28159a.B(obj2);
            nf.d.o(obj2);
        }

        public void a(Object obj, Object obj2, Error error) {
            if (error == null && obj2 != null && this.f24227a.isResumed()) {
                this.f24228b.f19356o.setOnClickListener(new m1(obj2));
            }
        }
    }

    static final class d extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        public static final d f24229l = new d();

        d() {
            super(0);
        }

        public final void invoke() {
            ke.a.f26474a.c();
        }
    }

    public static final class e extends w2 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ l1 f24230a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f24231b;

        e(l1 l1Var, String str) {
            this.f24230a = l1Var;
            this.f24231b = str;
        }

        public void g(boolean z10) {
            if (!z10) {
                d1 unused = this.f24230a.l1(this.f24231b);
            }
        }
    }

    public static final class f implements a1 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f24232a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f24233b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String f24234c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ TextView f24235d;

        f(String str, String str2, String str3, TextView textView) {
            this.f24232a = str;
            this.f24233b = str2;
            this.f24234c = str3;
            this.f24235d = textView;
        }

        public void a(Object obj, Object obj2, Error error) {
            String str;
            if (error == null && obj2 != null) {
                String obj3 = obj2.toString();
                String str2 = this.f24232a;
                if (str2 != null) {
                    str = z2.r(this.f24233b, str2, obj3, (String) null, (String) null, (String) null, 56, (Object) null);
                } else {
                    str = z2.r(this.f24233b, obj3, (String) null, (String) null, (String) null, (String) null, 60, (Object) null);
                }
                String str3 = this.f24234c;
                if (str3 != null) {
                    str = str3 + str;
                }
                this.f24235d.setText(p1.n(p1.G(str)));
            }
        }
    }

    private final Date W0() {
        Object obj;
        Bundle arguments = getArguments();
        Serializable serializable = null;
        if (arguments == null) {
            return null;
        }
        if (Build.VERSION.SDK_INT >= 33) {
            obj = arguments.getSerializable("ARG_DATE_OF_BIRTH", Date.class);
        } else {
            Serializable serializable2 = arguments.getSerializable("ARG_DATE_OF_BIRTH");
            if (serializable2 instanceof Date) {
                serializable = serializable2;
            }
            obj = (Date) serializable;
        }
        return (Date) obj;
    }

    private final String X0() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments.getString("ARG_DOCUMENT_NUMBER");
        }
        return null;
    }

    private final Long Y0() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return Long.valueOf(arguments.getLong("ARG_DOCUMENT_TYPE"));
        }
        return null;
    }

    private final String Z0() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments.getString("ARG_EMAIL");
        }
        return null;
    }

    private final String a1(View view) {
        int id2 = view.getId();
        if (id2 == m1.gdpr_marketing) {
            return "marketing";
        }
        if (id2 == m1.gdpr_eula) {
            return "eula";
        }
        if (id2 == m1.gdpr_privacy) {
            return "privacy";
        }
        if (id2 == m1.gdpr_game_rules) {
            return "game-rules";
        }
        return "";
    }

    private final String b1() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments.getString("ARG_PASSWORD");
        }
        return null;
    }

    private final String c1() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments.getString("ARG_STARS_ID");
        }
        return null;
    }

    private final String d1(TextView textView) {
        boolean z10;
        boolean z11;
        boolean z12;
        SwitchCompat switchCompat;
        SwitchCompat switchCompat2;
        TextView textView2;
        SwitchCompat switchCompat3;
        d1 d1Var = this.S;
        boolean z13 = true;
        if (d1Var == null || (switchCompat3 = d1Var.f19346e) == null || textView.getId() != switchCompat3.getId()) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            return "sn.eula-info";
        }
        d1 d1Var2 = this.S;
        if (d1Var2 == null || (textView2 = d1Var2.f19359r) == null || textView.getId() != textView2.getId()) {
            z11 = false;
        } else {
            z11 = true;
        }
        if (z11) {
            return "sn.eula-info";
        }
        d1 d1Var3 = this.S;
        if (d1Var3 == null || (switchCompat2 = d1Var3.f19350i) == null || textView.getId() != switchCompat2.getId()) {
            z12 = false;
        } else {
            z12 = true;
        }
        if (z12) {
            return "sn.privacypolicy";
        }
        d1 d1Var4 = this.S;
        if (d1Var4 == null || (switchCompat = d1Var4.f19348g) == null || textView.getId() != switchCompat.getId()) {
            z13 = false;
        }
        if (z13) {
            return "sn.gamingaccount";
        }
        return i0();
    }

    /* access modifiers changed from: private */
    public static final void e1(l1 l1Var) {
        g3.h(l1Var, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null, 4, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void f1(l1 l1Var, SwitchCompat[] switchCompatArr, CompoundButton compoundButton, boolean z10) {
        l1Var.R = true;
        sd.c.f28159a.x("selectAll", d.a.kBEInputType_switch, String.valueOf(z10));
        for (SwitchCompat switchCompat : switchCompatArr) {
            if (switchCompat != null) {
                switchCompat.setChecked(z10);
            }
        }
        l1Var.R = false;
    }

    /* access modifiers changed from: private */
    public static final void g1(SwitchCompat[] switchCompatArr, l1 l1Var, CompoundButton.OnCheckedChangeListener onCheckedChangeListener, CompoundButton compoundButton, boolean z10) {
        SwitchCompat switchCompat;
        if (!z10 || X.b((CompoundButton[]) Arrays.copyOf(switchCompatArr, switchCompatArr.length))) {
            d1 d1Var = l1Var.S;
            if (d1Var != null) {
                switchCompat = d1Var.f19355n;
            } else {
                switchCompat = null;
            }
            l1Var.m1(switchCompat, onCheckedChangeListener, z10);
        }
        if (compoundButton.getVisibility() == 0 && !l1Var.R) {
            sd.c.f28159a.x(l1Var.a1(compoundButton), d.a.kBEInputType_switch, String.valueOf(z10));
        }
        l1Var.o1();
    }

    /* access modifiers changed from: private */
    public static final void h1(l1 l1Var, d1 d1Var, View view) {
        boolean z10;
        SwitchCompat switchCompat;
        boolean z11;
        Editable editable;
        EditText editText;
        SwitchCompat switchCompat2;
        String c12 = l1Var.c1();
        String b12 = l1Var.b1();
        String Z0 = l1Var.Z0();
        Date W0 = l1Var.W0();
        if (c12 != null && b12 != null && Z0 != null) {
            z.b(d.f24229l);
            if (Authorization.isMarketingPromoCodeFieldVisible()) {
                d1 d1Var2 = l1Var.S;
                if (d1Var2 == null || (switchCompat2 = d1Var2.f19349h) == null) {
                    z11 = false;
                } else {
                    z11 = switchCompat2.isChecked();
                }
                d1 d1Var3 = l1Var.S;
                if (d1Var3 == null || (editText = d1Var3.f19351j) == null) {
                    editable = null;
                } else {
                    editable = editText.getText();
                }
                l1Var.I0(c12, b12, Z0, z11, s.n1(String.valueOf(editable)).toString(), W0, l1Var.Y0(), l1Var.X0());
            } else {
                d1 d1Var4 = l1Var.S;
                if (d1Var4 == null || (switchCompat = d1Var4.f19349h) == null) {
                    z10 = false;
                } else {
                    z10 = switchCompat.isChecked();
                }
                l0.J0(l1Var, c12, b12, Z0, z10, (String) null, W0, l1Var.Y0(), l1Var.X0(), 16, (Object) null);
            }
            d1Var.f19345d.setEnabled(false);
        }
    }

    /* access modifiers changed from: private */
    public static final void i1() {
        sd.c.f28159a.C("sn.native.wizard.signup.page3");
    }

    private final void j1(TextView textView, String str, String str2, String str3, String str4) {
        textView.setMovementMethod(new ve.a(d1(textView)));
        g9 n10 = g9.n();
        f fVar = new f(str3, str, str4, textView);
        MfRAMService R1 = MfRAMService.R1();
        k0 u22 = R1.u2();
        if (!Intrinsics.a(str2, "mc_eula") || u22 == null) {
            n10.x(str2, PYRWebTokenType.PYRT_None, fVar);
            return;
        }
        String str5 = str2;
        n10.y(str5, PYRWebTokenType.PYRT_None, fVar, R1.q2().c(), u22.a());
    }

    static /* synthetic */ void k1(l1 l1Var, TextView textView, String str, String str2, String str3, String str4, int i10, Object obj) {
        l1Var.j1(textView, str, str2, (i10 & 8) != 0 ? null : str3, (i10 & 16) != 0 ? null : str4);
    }

    /* access modifiers changed from: private */
    public final d1 l1(String str) {
        d1 d1Var = this.S;
        if (d1Var == null) {
            return null;
        }
        k1(this, d1Var.f19346e, "TXTCLI_I_confirm_that_I_am_at_least_N_ELL", "mc_eula", str, (String) null, 16, (Object) null);
        k1(this, d1Var.f19350i, "TXTCLI_I_have_read_and_understood_the_ELL_6", "mc_privacy", (String) null, (String) null, 24, (Object) null);
        k1(this, d1Var.f19348g, "TXTCLI_I_have_read_and_understood_the_ELL_7", "gaming_account_agreement", (String) null, (String) null, 24, (Object) null);
        return d1Var;
    }

    private final void m1(CompoundButton compoundButton, CompoundButton.OnCheckedChangeListener onCheckedChangeListener, boolean z10) {
        if (compoundButton != null) {
            compoundButton.setOnCheckedChangeListener((CompoundButton.OnCheckedChangeListener) null);
            compoundButton.setChecked(z10);
            compoundButton.setOnCheckedChangeListener(onCheckedChangeListener);
        }
    }

    /* access modifiers changed from: private */
    public static final void n1(l1 l1Var) {
        g3.h(l1Var, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null, 4, (Object) null);
    }

    private final void o1() {
        SwitchCompat switchCompat;
        SwitchCompat switchCompat2;
        SwitchCompat switchCompat3;
        SwitchCompat switchCompat4;
        SwitchCompat[] switchCompatArr = new SwitchCompat[3];
        d1 d1Var = this.S;
        Button button = null;
        if (d1Var != null) {
            switchCompat = d1Var.f19346e;
        } else {
            switchCompat = null;
        }
        switchCompatArr[0] = switchCompat;
        if (d1Var != null) {
            switchCompat2 = d1Var.f19350i;
        } else {
            switchCompat2 = null;
        }
        switchCompatArr[1] = switchCompat2;
        if (d1Var != null) {
            switchCompat3 = d1Var.f19348g;
        } else {
            switchCompat3 = null;
        }
        switchCompatArr[2] = switchCompat3;
        ArrayList f10 = r.f(switchCompatArr);
        if (q.f39874p0.c().w0()) {
            d1 d1Var2 = this.S;
            if (d1Var2 != null) {
                switchCompat4 = d1Var2.f19347f;
            } else {
                switchCompat4 = null;
            }
            f10.add(switchCompat4);
        }
        d1 d1Var3 = this.S;
        if (d1Var3 != null) {
            button = d1Var3.f19345d;
        }
        if (button != null) {
            a aVar = X;
            SwitchCompat[] switchCompatArr2 = (SwitchCompat[]) f10.toArray(new SwitchCompat[0]);
            button.setEnabled(aVar.b((CompoundButton[]) Arrays.copyOf(switchCompatArr2, switchCompatArr2.length)));
        }
    }

    @NotNull
    public String getTitleText() {
        return z2.r("TXTCLI_Privacy_Policy", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
    }

    @NotNull
    public String i0() {
        return "sn.native.wizard.signup.page3";
    }

    public boolean onBackPressed() {
        f0.M.postDelayed(new g1(this), 25);
        return true;
    }

    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        d1 c10 = d1.c(layoutInflater, viewGroup, false);
        this.S = c10;
        if (c10 != null) {
            return c10.b();
        }
        return null;
    }

    public void onDestroyView() {
        super.onDestroyView();
        w2 w2Var = this.T;
        if (w2Var != null) {
            w2Var.b();
        }
        this.T = null;
        this.S = null;
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        int i10;
        String str;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        String str2;
        int i16;
        int i17;
        super.onViewCreated(view, bundle);
        d1 d1Var = this.S;
        if (d1Var != null) {
            SwitchCompat[] switchCompatArr = {d1Var.f19349h, d1Var.f19346e, d1Var.f19350i, d1Var.f19348g, d1Var.f19347f};
            com.pokerstars.casinog.views.d.K(view, w1.L(y7.e().h("@gdpr-style")));
            String p12 = MfRAMService.R1().p1();
            CardView cardView = d1Var.f19343b;
            if (k1.ACCOUNT_CREATION_PLAY_MONEY_NOTIFICATION.on()) {
                TextView textView = d1Var.f19359r;
                textView.setClickable(true);
                String r10 = z2.r("TXTWCL_Just_so_you_knowX_youXre_about_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
                String r11 = z2.r("TXTWCL_WeXll_need_a_few_more_details__ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
                j1(textView, "TXTWCL_Read_more_about_play_money_and_ELL", "mc_eula", p12, r10 + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + r11 + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX);
                i10 = 0;
            } else {
                i10 = 8;
            }
            cardView.setVisibility(i10);
            boolean isMarketingPromoCodeFieldVisible = Authorization.isMarketingPromoCodeFieldVisible();
            if (isMarketingPromoCodeFieldVisible) {
                str = "TXTCLI_How_did_you_hear_about_PokerSt_ELL";
            } else {
                str = "TXTMOB_Nearly_Done";
            }
            String str3 = str;
            TextView textView2 = d1Var.f19357p;
            if (isMarketingPromoCodeFieldVisible) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            textView2.setVisibility(i11);
            d1Var.f19357p.setText(z2.r(str3, (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            EditText editText = d1Var.f19351j;
            if (isMarketingPromoCodeFieldVisible) {
                i12 = 0;
            } else {
                i12 = 8;
            }
            editText.setVisibility(i12);
            d1Var.f19351j.setHint(z2.r("TXTCLI_Optional", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            d1Var.f19351j.setTag(l8.f31330a.m(), "promoCode");
            TextView textView3 = d1Var.f19357p;
            if (isMarketingPromoCodeFieldVisible) {
                i13 = 0;
            } else {
                i13 = 8;
            }
            textView3.setVisibility(i13);
            EditText editText2 = d1Var.f19351j;
            if (isMarketingPromoCodeFieldVisible) {
                i14 = 0;
            } else {
                i14 = 8;
            }
            editText2.setVisibility(i14);
            editText2.setHint(z2.r("TXTCLI_Optional", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            TextView textView4 = d1Var.f19353l;
            if (k1.SAFER_GAMBLING_SIGNUP_MESSAGE.on()) {
                textView4.setText(p1.n(z2.r("TXTMOB_Gambling_is_supposed_to_be_fun_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null)));
                textView4.setMovementMethod(LinkMovementMethod.getInstance());
                textView4.setVisibility(0);
            } else {
                textView4.setVisibility(8);
            }
            d1Var.f19354m.setVisibility(textView4.getVisibility());
            d1Var.f19349h.setText(p1.n(z2.r("TXTMOB_I_consent_to_receive_details_o_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null)));
            String str4 = p12;
            d1Var.f19346e.setText(p1.n(z2.r("TXTCLI_I_confirm_that_I_am_at_least_N_ELL", p12, (String) null, (String) null, (String) null, (String) null, 60, (Object) null)));
            d1Var.f19350i.setText(p1.n(z2.r("TXTCLI_I_have_read_and_understood_the_ELL_6", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null)));
            d1Var.f19347f.setText(p1.n(z2.r("TXTCLI_I_have_read_and_understood_the_ELL_8", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null)));
            SwitchCompat switchCompat = d1Var.f19347f;
            q.a aVar = q.f39874p0;
            if (aVar.c().w0()) {
                i15 = 0;
            } else {
                i15 = 8;
            }
            switchCompat.setVisibility(i15);
            d1Var.f19348g.setText(p1.n(z2.r("TXTCLI_I_have_read_and_understood_the_ELL_7", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null)));
            d1Var.f19355n.setText(z2.r("TXTCLI_Select_All", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            if (aVar.c().n0()) {
                str2 = "TXTCLI_Continue";
            } else {
                str2 = "TXTCLI_Create_Account";
            }
            d1Var.f19345d.setText(z2.r(str2, (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            if (aVar.c().t()) {
                d1Var.f19352k.setText(z2.r("TXTCLI_For_your_protectionX_we_offer__ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
                TextView textView5 = d1Var.f19356o;
                textView5.setText(z2.r("TXTMOB_Tap_here_to_learn_more_about_t_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
                textView5.setTextColor(textView5.getLinkTextColors().getDefaultColor());
                g9.n().x("account_security_webpage", PYRWebTokenType.PYRT_None, new c(this, d1Var));
            } else {
                d1Var.f19352k.setVisibility(8);
                d1Var.f19356o.setVisibility(8);
            }
            l1(str4);
            h1 h1Var = new h1(this, switchCompatArr);
            i1 i1Var = new i1(switchCompatArr, this, h1Var);
            for (int i18 = 0; i18 < 5; i18++) {
                SwitchCompat switchCompat2 = switchCompatArr[i18];
                if (switchCompat2 != null) {
                    switchCompat2.setOnCheckedChangeListener(i1Var);
                }
            }
            d1Var.f19355n.setOnCheckedChangeListener(h1Var);
            d1Var.f19345d.setOnClickListener(new j1(this, d1Var));
            SwitchCompat switchCompat3 = d1Var.f19348g;
            if (q.f39874p0.c().M()) {
                i16 = 0;
            } else {
                i16 = 8;
            }
            switchCompat3.setVisibility(i16);
            ImageView imageView = d1Var.f19344c;
            if (k1.TRUST_ICON.on()) {
                i17 = 0;
            } else {
                i17 = 8;
            }
            imageView.setVisibility(i17);
            o1();
            f0.M.postDelayed(new k1(), 1000);
            if (this.T == null) {
                this.T = new e(this, str4);
            }
            l8.f31330a.q(d1Var.f19351j);
        }
    }

    public boolean shouldClose() {
        sd.c.f28159a.q("close");
        f0.M.postDelayed(new f1(this), 25);
        return true;
    }

    public void y0(@NotNull View view) {
        super.y0(view);
        com.pokerstars.casinog.views.d.K(view, w1.L(y7.e().h("@gdpr-style")));
    }

    /* access modifiers changed from: protected */
    @NotNull
    public t6 z0() {
        return new b(this);
    }
}
