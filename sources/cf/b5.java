package cf;

import android.content.res.ColorStateList;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.l2;
import androidx.fragment.app.Fragment;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.views.MfErrorView;
import com.pokerstars.casinog.views.MfSwitchView;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.a1;
import com.pokerstars.mf.g9;
import com.pokerstars.mf.k1;
import com.pokerstars.mf.l8;
import com.pokerstars.mf.w2;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mpsrv.Authorization;
import com.pokerstars.mpsrv.Error;
import com.pokerstars.mpsrv.PYRWebTokenType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import ld.m1;
import le.k0;
import le.l0;
import org.jetbrains.annotations.NotNull;
import sd.d;
import tf.q;
import we.i2;
import we.p1;

public final class b5 extends i0 {
    private final SwitchCompat A;
    private final CardView B;
    private final TextView C;
    /* access modifiers changed from: private */
    @NotNull
    public String D = "";
    private w2 E;
    private boolean F;
    private boolean G;
    @NotNull
    private final MfSwitchView[] H;

    /* renamed from: l  reason: collision with root package name */
    private final TextInputLayout f29419l;

    /* renamed from: m  reason: collision with root package name */
    private final TextInputEditText f29420m;

    /* renamed from: n  reason: collision with root package name */
    private final TextView f29421n;

    /* renamed from: o  reason: collision with root package name */
    private final RelativeLayout f29422o;

    /* renamed from: p  reason: collision with root package name */
    private final TextView f29423p;

    /* renamed from: q  reason: collision with root package name */
    private final ConstraintLayout f29424q;

    /* renamed from: r  reason: collision with root package name */
    private final MfSwitchView f29425r;

    /* renamed from: s  reason: collision with root package name */
    private final MfSwitchView f29426s;

    /* renamed from: t  reason: collision with root package name */
    private final MfSwitchView f29427t;

    /* renamed from: u  reason: collision with root package name */
    private final MfSwitchView f29428u;

    /* renamed from: v  reason: collision with root package name */
    private final MfSwitchView f29429v;

    /* renamed from: w  reason: collision with root package name */
    private final MfSwitchView f29430w;
    /* access modifiers changed from: private */

    /* renamed from: x  reason: collision with root package name */
    public final MfSwitchView f29431x;

    /* renamed from: y  reason: collision with root package name */
    private final MfSwitchView f29432y;

    /* renamed from: z  reason: collision with root package name */
    private final MfErrorView f29433z;

    public static final class a extends ue.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b5 f29434a;

        a(b5 b5Var) {
            this.f29434a = b5Var;
        }

        public void a(@NotNull String str) {
            this.f29434a.D = str;
            l0 w10 = this.f29434a.w();
            if (w10 != null) {
                w10.f1(str);
            }
        }
    }

    static final class b extends t implements Function1<String, CharSequence> {

        /* renamed from: l  reason: collision with root package name */
        public static final b f29435l = new b();

        b() {
            super(1);
        }

        @NotNull
        public final CharSequence invoke(@NotNull String str) {
            if (!(str.length() > 0)) {
                return str;
            }
            StringBuilder sb2 = new StringBuilder();
            char charAt = str.charAt(0);
            sb2.append(Character.isLowerCase(charAt) ? CharsKt__CharJVMKt.c(charAt, Locale.ROOT) : String.valueOf(charAt));
            sb2.append(str.substring(1));
            return sb2.toString();
        }
    }

    public static final class c implements a1 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b5 f29436a;

        c(b5 b5Var) {
            this.f29436a = b5Var;
        }

        /* access modifiers changed from: private */
        public static final void c(Object obj, View view) {
            nf.d.o(obj.toString());
        }

        public void a(Object obj, Object obj2, Error error) {
            MfSwitchView X;
            if (error == null && obj2 != null && (X = this.f29436a.f29431x) != null) {
                X.setOnClickListener(new c5(obj2));
            }
        }
    }

    public static final class d extends w2 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b5 f29437a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f29438b;

        d(b5 b5Var, String str) {
            this.f29437a = b5Var;
            this.f29438b = str;
        }

        public void g(boolean z10) {
            if (!z10) {
                this.f29437a.k0(this.f29438b);
            }
        }
    }

    public static final class e implements a1 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f29439a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f29440b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String f29441c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ TextView f29442d;

        e(String str, String str2, String str3, TextView textView) {
            this.f29439a = str;
            this.f29440b = str2;
            this.f29441c = str3;
            this.f29442d = textView;
        }

        public void a(Object obj, Object obj2, Error error) {
            String str;
            if (error == null && obj2 != null) {
                String obj3 = obj2.toString();
                String str2 = this.f29439a;
                if (str2 != null) {
                    str = z2.r(this.f29440b, str2, obj3, (String) null, (String) null, (String) null, 56, (Object) null);
                } else {
                    str = z2.r(this.f29440b, obj3, (String) null, (String) null, (String) null, (String) null, 60, (Object) null);
                }
                String str3 = this.f29441c;
                if (str3 != null) {
                    str = str3 + str;
                }
                this.f29442d.setText(p1.n(p1.G(str)));
            }
        }
    }

    public b5(@NotNull View view, String str, @NotNull Fragment fragment) {
        super(view, str, fragment);
        this.f29419l = (TextInputLayout) view.findViewById(m1.tilOptional);
        this.f29420m = (TextInputEditText) view.findViewById(m1.etOptional);
        this.f29421n = (TextView) view.findViewById(m1.tvOptionalLabel);
        this.f29422o = (RelativeLayout) view.findViewById(m1.rlSelectAll);
        this.f29423p = (TextView) view.findViewById(m1.tvSelectAllLabel);
        this.f29424q = (ConstraintLayout) view.findViewById(m1.clSwitchLayout);
        MfSwitchView mfSwitchView = (MfSwitchView) view.findViewById(m1.gsEula);
        this.f29425r = mfSwitchView;
        MfSwitchView mfSwitchView2 = (MfSwitchView) view.findViewById(m1.gsPrivacy);
        this.f29426s = mfSwitchView2;
        MfSwitchView mfSwitchView3 = (MfSwitchView) view.findViewById(m1.gsGameRules);
        this.f29427t = mfSwitchView3;
        MfSwitchView mfSwitchView4 = (MfSwitchView) view.findViewById(m1.gsGameAccount);
        this.f29428u = mfSwitchView4;
        MfSwitchView mfSwitchView5 = (MfSwitchView) view.findViewById(m1.gsMarketing);
        this.f29429v = mfSwitchView5;
        this.f29430w = (MfSwitchView) view.findViewById(m1.gsProtection);
        this.f29431x = (MfSwitchView) view.findViewById(m1.gsTapToLearn);
        MfSwitchView mfSwitchView6 = (MfSwitchView) view.findViewById(m1.gsPlayerFundProtection);
        this.f29432y = mfSwitchView6;
        this.f29433z = (MfErrorView) view.findViewById(m1.errorView);
        this.A = (SwitchCompat) view.findViewById(m1.scSelectAllSwitch);
        this.B = (CardView) view.findViewById(m1.cvPlayMoneyInfo);
        this.C = (TextView) view.findViewById(m1.tvInfo);
        this.H = new MfSwitchView[]{mfSwitchView5, mfSwitchView, mfSwitchView2, mfSwitchView4, mfSwitchView3, mfSwitchView6};
    }

    private final boolean a0(MfSwitchView[] mfSwitchViewArr, boolean z10) {
        boolean z11;
        boolean z12 = true;
        for (MfSwitchView mfSwitchView : mfSwitchViewArr) {
            SwitchCompat switchCompat = mfSwitchView.getSwitch();
            if (switchCompat != null) {
                if (switchCompat.isChecked() || mfSwitchView.getVisibility() != 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (z11 || z10) {
                    mfSwitchView.setValid(z11);
                }
                z12 &= z11;
            }
        }
        return z12;
    }

    static /* synthetic */ boolean b0(b5 b5Var, MfSwitchView[] mfSwitchViewArr, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return b5Var.a0(mfSwitchViewArr, z10);
    }

    /* access modifiers changed from: private */
    public static final void c0(b5 b5Var, CompoundButton compoundButton, boolean z10) {
        SwitchCompat switchCompat;
        b5Var.G = true;
        sd.c.f28159a.x("selectAll", d.a.kBEInputType_switch, String.valueOf(z10));
        for (MfSwitchView mfSwitchView : b5Var.H) {
            if (mfSwitchView != null) {
                switchCompat = mfSwitchView.getSwitch();
            } else {
                switchCompat = null;
            }
            if (switchCompat != null) {
                switchCompat.setChecked(z10);
            }
        }
        b5Var.G = false;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0015, code lost:
        if (b0(r4, (com.pokerstars.casinog.views.MfSwitchView[]) java.util.Arrays.copyOf(r2, r2.length), false, 2, (java.lang.Object) null) != false) goto L_0x0017;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void d0(cf.b5 r4, android.widget.CompoundButton.OnCheckedChangeListener r5, android.widget.CompoundButton r6, boolean r7) {
        /*
            r4.Q(r7)
            r0 = 0
            r1 = 0
            if (r7 == 0) goto L_0x0017
            com.pokerstars.casinog.views.MfSwitchView[] r2 = r4.H
            int r3 = r2.length
            java.lang.Object[] r2 = java.util.Arrays.copyOf(r2, r3)
            com.pokerstars.casinog.views.MfSwitchView[] r2 = (com.pokerstars.casinog.views.MfSwitchView[]) r2
            r3 = 2
            boolean r2 = b0(r4, r2, r1, r3, r0)
            if (r2 == 0) goto L_0x001c
        L_0x0017:
            androidx.appcompat.widget.SwitchCompat r2 = r4.A
            r4.l0(r2, r5, r7)
        L_0x001c:
            le.l0 r5 = r4.w()
            if (r5 != 0) goto L_0x0023
            goto L_0x0036
        L_0x0023:
            com.pokerstars.casinog.views.MfSwitchView r2 = r4.f29429v
            if (r2 == 0) goto L_0x0032
            androidx.appcompat.widget.SwitchCompat r2 = r2.getSwitch()
            if (r2 == 0) goto L_0x0032
            boolean r2 = r2.isChecked()
            goto L_0x0033
        L_0x0032:
            r2 = 0
        L_0x0033:
            r5.V0(r2)
        L_0x0036:
            int r5 = r6.getVisibility()
            if (r5 != 0) goto L_0x004f
            boolean r5 = r4.G
            if (r5 != 0) goto L_0x004f
            sd.c r5 = sd.c.f28159a
            java.lang.String r6 = r4.g0(r6)
            sd.d$a r2 = sd.d.a.kBEInputType_switch
            java.lang.String r7 = java.lang.String.valueOf(r7)
            r5.x(r6, r2, r7)
        L_0x004f:
            r5 = 1
            n0(r4, r1, r5, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.b5.d0(cf.b5, android.widget.CompoundButton$OnCheckedChangeListener, android.widget.CompoundButton, boolean):void");
    }

    /* access modifiers changed from: private */
    public static final void e0(b5 b5Var, View view) {
        SwitchCompat switchCompat = b5Var.A;
        if (switchCompat != null) {
            switchCompat.toggle();
        }
    }

    private final void f0() {
        int i10;
        ConstraintLayout constraintLayout;
        MfSwitchView mfSwitchView;
        boolean z10;
        ConstraintLayout constraintLayout2 = this.f29424q;
        if (constraintLayout2 != null) {
            int childCount = constraintLayout2.getChildCount();
            i10 = -1;
            for (int i11 = 0; i11 < childCount; i11++) {
                if (constraintLayout2.getChildAt(i11).getVisibility() == 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    i10 = i11;
                }
            }
        } else {
            i10 = -1;
        }
        if (i10 != -1 && (constraintLayout = this.f29424q) != null) {
            View a10 = l2.a(constraintLayout, i10);
            View view = null;
            if (a10 instanceof MfSwitchView) {
                mfSwitchView = (MfSwitchView) a10;
            } else {
                mfSwitchView = null;
            }
            if (mfSwitchView != null) {
                view = mfSwitchView.getDivider();
            }
            if (view != null) {
                view.setVisibility(8);
            }
        }
    }

    private final String g0(View view) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        SwitchCompat switchCompat;
        SwitchCompat switchCompat2;
        SwitchCompat switchCompat3;
        SwitchCompat switchCompat4;
        SwitchCompat switchCompat5;
        int id2 = view.getId();
        MfSwitchView mfSwitchView = this.f29429v;
        boolean z14 = true;
        if (mfSwitchView == null || (switchCompat5 = mfSwitchView.getSwitch()) == null || id2 != switchCompat5.getId()) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            return "marketing";
        }
        MfSwitchView mfSwitchView2 = this.f29425r;
        if (mfSwitchView2 == null || (switchCompat4 = mfSwitchView2.getSwitch()) == null || id2 != switchCompat4.getId()) {
            z11 = false;
        } else {
            z11 = true;
        }
        if (z11) {
            return "eula";
        }
        MfSwitchView mfSwitchView3 = this.f29426s;
        if (mfSwitchView3 == null || (switchCompat3 = mfSwitchView3.getSwitch()) == null || id2 != switchCompat3.getId()) {
            z12 = false;
        } else {
            z12 = true;
        }
        if (z12) {
            return "privacy";
        }
        MfSwitchView mfSwitchView4 = this.f29427t;
        if (mfSwitchView4 == null || (switchCompat2 = mfSwitchView4.getSwitch()) == null || id2 != switchCompat2.getId()) {
            z13 = false;
        } else {
            z13 = true;
        }
        if (z13) {
            return "game-rules";
        }
        MfSwitchView mfSwitchView5 = this.f29428u;
        if (mfSwitchView5 == null || (switchCompat = mfSwitchView5.getSwitch()) == null || id2 != switchCompat.getId()) {
            z14 = false;
        }
        if (z14) {
            return "game-account";
        }
        return "";
    }

    private final String h0(MfSwitchView mfSwitchView) {
        boolean z10;
        boolean z11;
        boolean z12 = true;
        if (mfSwitchView != null) {
            MfSwitchView mfSwitchView2 = this.f29425r;
            if (mfSwitchView2 == null || mfSwitchView.getId() != mfSwitchView2.getId()) {
                z11 = false;
            } else {
                z11 = true;
            }
            if (z11) {
                return "sn.eula-info";
            }
        }
        if (mfSwitchView != null) {
            MfSwitchView mfSwitchView3 = this.f29426s;
            if (mfSwitchView3 == null || mfSwitchView.getId() != mfSwitchView3.getId()) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (z10) {
                return "sn.privacypolicy";
            }
        }
        if (mfSwitchView != null) {
            MfSwitchView mfSwitchView4 = this.f29428u;
            if (mfSwitchView4 == null || mfSwitchView.getId() != mfSwitchView4.getId()) {
                z12 = false;
            }
            if (z12) {
                return "sn.gamingaccount";
            }
        }
        return "sn.gai.dontsend";
    }

    private final void i0(TextView textView, String str, String str2, String str3, String str4, String str5) {
        if (textView != null) {
            textView.setMovementMethod(new ve.a(str4));
            g9 n10 = g9.n();
            e eVar = new e(str3, str, str5, textView);
            MfRAMService R1 = MfRAMService.R1();
            k0 u22 = R1.u2();
            if (!Intrinsics.a(str2, "mc_eula") || u22 == null) {
                n10.x(str2, PYRWebTokenType.PYRT_None, eVar);
                return;
            }
            String str6 = str2;
            n10.y(str6, PYRWebTokenType.PYRT_None, eVar, R1.q2().c(), u22.a());
        }
    }

    static /* synthetic */ void j0(b5 b5Var, TextView textView, String str, String str2, String str3, String str4, String str5, int i10, Object obj) {
        b5Var.i0(textView, str, str2, (i10 & 8) != 0 ? null : str3, str4, (i10 & 32) != 0 ? null : str5);
    }

    /* access modifiers changed from: private */
    public final void k0(String str) {
        TextView textView;
        TextView textView2;
        TextView textView3;
        TextView textView4;
        MfSwitchView mfSwitchView = this.f29427t;
        TextView textView5 = null;
        if (mfSwitchView != null) {
            textView = mfSwitchView.getTextView();
        } else {
            textView = null;
        }
        j0(this, textView, "TXTCLI_I_have_read_and_understood_the_ELL_8", "", (String) null, h0(this.f29427t), (String) null, 32, (Object) null);
        MfSwitchView mfSwitchView2 = this.f29429v;
        if (mfSwitchView2 != null) {
            textView2 = mfSwitchView2.getTextView();
        } else {
            textView2 = null;
        }
        j0(this, textView2, "TXTMOB_I_consent_to_receive_details_o_ELL", "", (String) null, h0(this.f29429v), (String) null, 32, (Object) null);
        MfSwitchView mfSwitchView3 = this.f29425r;
        if (mfSwitchView3 != null) {
            textView3 = mfSwitchView3.getTextView();
        } else {
            textView3 = null;
        }
        j0(this, textView3, "TXTCLI_I_confirm_that_I_am_at_least_N_ELL", "mc_eula", str, h0(this.f29425r), (String) null, 32, (Object) null);
        MfSwitchView mfSwitchView4 = this.f29426s;
        if (mfSwitchView4 != null) {
            textView4 = mfSwitchView4.getTextView();
        } else {
            textView4 = null;
        }
        j0(this, textView4, "TXTCLI_I_have_read_and_understood_the_ELL_6", "mc_privacy", (String) null, h0(this.f29426s), (String) null, 32, (Object) null);
        MfSwitchView mfSwitchView5 = this.f29428u;
        if (mfSwitchView5 != null) {
            textView5 = mfSwitchView5.getTextView();
        }
        j0(this, textView5, "TXTCLI_I_have_read_and_understood_the_ELL_7", "gaming_account_agreement", (String) null, h0(this.f29428u), (String) null, 32, (Object) null);
    }

    private final void l0(CompoundButton compoundButton, CompoundButton.OnCheckedChangeListener onCheckedChangeListener, boolean z10) {
        if (compoundButton != null) {
            compoundButton.setOnCheckedChangeListener((CompoundButton.OnCheckedChangeListener) null);
            compoundButton.setChecked(z10);
            compoundButton.setOnCheckedChangeListener(onCheckedChangeListener);
        }
    }

    private final void m0(boolean z10) {
        MfErrorView mfErrorView;
        ArrayList f10 = r.f(this.f29425r, this.f29426s, this.f29428u);
        q.a aVar = q.f39874p0;
        if (aVar.c().w0()) {
            f10.add(this.f29427t);
        }
        if (aVar.c().v0()) {
            f10.add(this.f29432y);
        }
        MfSwitchView[] mfSwitchViewArr = (MfSwitchView[]) f10.toArray(new MfSwitchView[0]);
        boolean a02 = a0((MfSwitchView[]) Arrays.copyOf(mfSwitchViewArr, mfSwitchViewArr.length), z10);
        this.F = a02;
        if (a02 && (mfErrorView = this.f29433z) != null) {
            mfErrorView.a();
        }
    }

    static /* synthetic */ void n0(b5 b5Var, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        b5Var.m0(z10);
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0016  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0045  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean T() {
        /*
            r15 = this;
            com.google.android.material.textfield.TextInputEditText r0 = r15.f29420m
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L_0x0013
            int r0 = r0.getVisibility()
            if (r0 != 0) goto L_0x000e
            r0 = 1
            goto L_0x000f
        L_0x000e:
            r0 = 0
        L_0x000f:
            if (r0 != r2) goto L_0x0013
            r0 = 1
            goto L_0x0014
        L_0x0013:
            r0 = 0
        L_0x0014:
            if (r0 == 0) goto L_0x003c
            com.google.android.material.textfield.TextInputEditText r0 = r15.f29420m
            android.text.Editable r0 = r0.getText()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            boolean r0 = kotlin.text.r.E(r0)
            if (r0 == 0) goto L_0x0027
            r1 = 1
        L_0x0027:
            if (r1 != 0) goto L_0x003c
            sd.c r0 = sd.c.f28159a
            sd.d$a r1 = sd.d.a.kBEInputType_text
            com.google.android.material.textfield.TextInputEditText r3 = r15.f29420m
            android.text.Editable r3 = r3.getText()
            java.lang.String r3 = java.lang.String.valueOf(r3)
            java.lang.String r4 = "optional"
            r0.x(r4, r1, r3)
        L_0x003c:
            boolean r0 = r15.F
            r15.m0(r2)
            com.pokerstars.casinog.views.MfErrorView r1 = r15.f29433z
            if (r1 == 0) goto L_0x006b
            boolean r2 = r15.F
            if (r2 == 0) goto L_0x004d
            r1.a()
            goto L_0x006b
        L_0x004d:
            sd.c r2 = sd.c.f28159a
            java.lang.String r3 = "ACCEPT_ALL_REQUIRED_OPTIONS"
            java.lang.String r4 = ""
            java.lang.String r5 = "signUp"
            java.lang.String r6 = "privacyPolicy"
            r2.w(r3, r4, r5, r6)
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 62
            r14 = 0
            java.lang.String r7 = "TXTMOB_You_need_to_accept_all_require_ELL"
            java.lang.String r2 = com.pokerstars.mf.z2.r(r7, r8, r9, r10, r11, r12, r13, r14)
            r1.b(r2)
        L_0x006b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.b5.T():boolean");
    }

    public void m(@NotNull JsonObject jsonObject, int i10) {
        SwitchCompat switchCompat;
        TextView textView;
        TextView textView2;
        TextView textView3;
        Integer num;
        TextView textView4;
        TextView textView5;
        ColorStateList linkTextColors;
        int i11;
        int i12;
        SwitchCompat switchCompat2;
        super.m(jsonObject, i10);
        TextInputEditText textInputEditText = this.f29420m;
        if (textInputEditText != null) {
            textInputEditText.setTag(l8.f31330a.m(), "optional");
            textInputEditText.addTextChangedListener(new a(this));
        }
        for (MfSwitchView mfSwitchView : this.H) {
            if (!(mfSwitchView == null || (switchCompat2 = mfSwitchView.getSwitch()) == null)) {
                switchCompat2.setId(mfSwitchView.getId());
            }
        }
        TextView textView6 = this.f29423p;
        if (textView6 != null) {
            textView6.setText(z.r0(s.N0(z2.r("TXTCLI_Select_All", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), new char[]{' '}, false, 0, 6, (Object) null), StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, b.f29435l, 30, (Object) null));
        }
        String p12 = MfRAMService.R1().p1();
        CardView cardView = this.B;
        int i13 = 8;
        if (cardView != null) {
            if (k1.ACCOUNT_CREATION_PLAY_MONEY_NOTIFICATION.on()) {
                TextView textView7 = this.C;
                sd.c.f28159a.q("moreInfo");
                cardView.setClickable(true);
                i0(textView7, "TXTWCL_Read_more_about_play_money_and_ELL", "mc_eula", p12, "sn.eula-info", z2.r("TXTWCL_Just_so_you_knowX_youXre_about_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null) + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + z2.r("TXTWCL_WeXll_need_a_few_more_details__ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null) + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX);
                i12 = 0;
            } else {
                i12 = 8;
            }
            cardView.setVisibility(i12);
        }
        MfSwitchView mfSwitchView2 = this.f29427t;
        if (mfSwitchView2 != null) {
            if (q.f39874p0.c().w0()) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            mfSwitchView2.setVisibility(i11);
        }
        q.a aVar = q.f39874p0;
        if (aVar.c().t()) {
            MfSwitchView mfSwitchView3 = this.f29430w;
            if (mfSwitchView3 != null) {
                textView2 = mfSwitchView3.getTextView();
            } else {
                textView2 = null;
            }
            j0(this, textView2, "TXTCLI_For_your_protectionX_we_offer__ELL", "", (String) null, h0(this.f29430w), (String) null, 32, (Object) null);
            MfSwitchView mfSwitchView4 = this.f29431x;
            if (mfSwitchView4 != null) {
                textView3 = mfSwitchView4.getTextView();
            } else {
                textView3 = null;
            }
            j0(this, textView3, "TXTMOB_Tap_here_to_learn_more_about_t_ELL", "", (String) null, h0(this.f29431x), (String) null, 32, (Object) null);
            MfSwitchView mfSwitchView5 = this.f29431x;
            if (mfSwitchView5 == null || (textView5 = mfSwitchView5.getTextView()) == null || (linkTextColors = textView5.getLinkTextColors()) == null) {
                num = null;
            } else {
                num = Integer.valueOf(linkTextColors.getDefaultColor());
            }
            if (num != null) {
                int intValue = num.intValue();
                MfSwitchView mfSwitchView6 = this.f29431x;
                if (!(mfSwitchView6 == null || (textView4 = mfSwitchView6.getTextView()) == null)) {
                    textView4.setTextColor(intValue);
                }
            }
            g9.n().x("account_security_webpage", PYRWebTokenType.PYRT_None, new c(this));
        } else {
            MfSwitchView mfSwitchView7 = this.f29430w;
            if (mfSwitchView7 != null) {
                mfSwitchView7.setVisibility(8);
            }
            MfSwitchView mfSwitchView8 = this.f29431x;
            if (mfSwitchView8 != null) {
                mfSwitchView8.setVisibility(8);
            }
        }
        if (aVar.c().v0()) {
            MfSwitchView mfSwitchView9 = this.f29432y;
            if (mfSwitchView9 != null) {
                textView = mfSwitchView9.getTextView();
            } else {
                textView = null;
            }
            j0(this, textView, "TXTWCL_I_acknowledge_I_have_read_and__ELL", "mc_rg_account_balance_security", (String) null, h0(this.f29432y), (String) null, 32, (Object) null);
        } else {
            MfSwitchView mfSwitchView10 = this.f29432y;
            if (mfSwitchView10 != null) {
                mfSwitchView10.setVisibility(8);
            }
        }
        MfSwitchView mfSwitchView11 = this.f29428u;
        if (mfSwitchView11 != null) {
            if (aVar.c().M()) {
                i13 = 0;
            }
            mfSwitchView11.setVisibility(i13);
        }
        k0(p12);
        y4 y4Var = new y4(this);
        z4 z4Var = new z4(this, y4Var);
        for (MfSwitchView mfSwitchView12 : this.H) {
            if (!(mfSwitchView12 == null || (switchCompat = mfSwitchView12.getSwitch()) == null)) {
                switchCompat.setOnCheckedChangeListener(z4Var);
            }
        }
        SwitchCompat switchCompat3 = this.A;
        if (switchCompat3 != null) {
            switchCompat3.setOnCheckedChangeListener(y4Var);
        }
        RelativeLayout relativeLayout = this.f29422o;
        if (relativeLayout != null) {
            relativeLayout.setOnClickListener(new a5(this));
        }
        f0();
        if (this.E == null) {
            this.E = new d(this, p12);
        }
    }

    @NotNull
    public String q() {
        return "sn.r2d.acceptterms";
    }

    public void s(boolean z10) {
        String str;
        int i10;
        super.s(z10);
        if (z10) {
            TextInputEditText textInputEditText = this.f29420m;
            int i11 = 0;
            if (textInputEditText != null) {
                l8.f31330a.q(textInputEditText);
            }
            sd.a.h(q());
            sd.c.f28159a.C(q());
            TextInputEditText textInputEditText2 = this.f29420m;
            if (textInputEditText2 != null) {
                i2.l(textInputEditText2);
            }
            boolean isMarketingPromoCodeFieldVisible = Authorization.isMarketingPromoCodeFieldVisible();
            if (isMarketingPromoCodeFieldVisible) {
                str = "TXTCLI_How_did_you_hear_about_PokerSt_ELL";
            } else {
                str = "TXTMOB_Nearly_Done";
            }
            String str2 = str;
            TextView textView = this.f29421n;
            if (textView != null) {
                textView.setText(z2.r(str2, (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            }
            TextView textView2 = this.f29421n;
            if (textView2 != null) {
                if (isMarketingPromoCodeFieldVisible) {
                    i10 = 0;
                } else {
                    i10 = 8;
                }
                textView2.setVisibility(i10);
            }
            TextInputLayout textInputLayout = this.f29419l;
            if (textInputLayout != null) {
                if (!isMarketingPromoCodeFieldVisible) {
                    i11 = 8;
                }
                textInputLayout.setVisibility(i11);
            }
        }
    }

    public void t() {
        super.t();
        w2 w2Var = this.E;
        if (w2Var != null) {
            w2Var.b();
        }
        this.E = null;
    }
}
