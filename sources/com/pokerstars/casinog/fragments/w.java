package com.pokerstars.casinog.fragments;

import ae.k0;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import com.google.android.material.textfield.TextInputEditText;
import com.pokerstars.casinog.fragments.l1;
import com.pokerstars.casinog.views.MfSwitchView;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.j4;
import com.pokerstars.mf.l8;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y7;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpsrv.AcceptanceCriterion;
import com.pokerstars.mpsrv.AcceptanceStatus;
import com.pokerstars.mpsrv.Authentication;
import com.pokerstars.mpsrv.Configuration;
import com.pokerstars.mpsrv.Error;
import com.pokerstars.mpsrv.PYRAcceptanceCriterionType;
import com.pokerstars.mpsrv.mpsrvConstants;
import java.io.Serializable;
import java.text.ParseException;
import java.util.Date;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import we.f0;
import we.i2;
import we.z;
import wf.b1;
import wf.d1;
import wf.m0;
import wf.n0;
import wf.s0;
import wf.x;
import wf.x0;

public final class w extends l0 {
    @NotNull

    /* renamed from: g0  reason: collision with root package name */
    public static final a f24661g0 = new a((DefaultConstructorMarker) null);
    private k0 R;
    /* access modifiers changed from: private */
    @NotNull
    public final m0 S = new m0(s0.PersonalIdentificationNumber);
    private d1 T;
    private String X;
    /* access modifiers changed from: private */
    @NotNull
    public final qe.e Y;
    @NotNull
    private final x Z;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a0  reason: collision with root package name */
    public final String f24662a0;
    /* access modifiers changed from: private */

    /* renamed from: f0  reason: collision with root package name */
    public d1 f24663f0;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final w a(@NotNull String str, @NotNull String str2, @NotNull String str3) {
            w wVar = new w();
            Bundle bundle = new Bundle();
            bundle.putString("ARG_STARS_ID", str);
            bundle.putString("ARG_PASSWORD", str2);
            bundle.putString("ARG_EMAIL", str3);
            wVar.setArguments(bundle);
            return wVar;
        }
    }

    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f24664a;

        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        static {
            /*
                wf.b[] r0 = wf.b.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                wf.b r1 = wf.b.PersonalIdentificationNumber     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                wf.b r1 = wf.b.PersonalNumberOfForeigner     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                f24664a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.casinog.fragments.w.b.<clinit>():void");
        }
    }

    public static final class c extends t6 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ w f24665a;

        c(w wVar) {
            this.f24665a = wVar;
        }

        public void y(@NotNull Error error) {
            g3.f(this.f24665a, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null);
        }
    }

    static final class d extends t implements Function2<String, Bundle, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ w f24666l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(w wVar) {
            super(2);
            this.f24666l = wVar;
        }

        public final void a(@NotNull String str, @NotNull Bundle bundle) {
            Object obj;
            if (Build.VERSION.SDK_INT >= 33) {
                obj = bundle.getSerializable("SELECTED_DOCUMENT_TYPE", wf.b.class);
            } else {
                Serializable serializable = bundle.getSerializable("SELECTED_DOCUMENT_TYPE");
                if (!(serializable instanceof wf.b)) {
                    serializable = null;
                }
                obj = (wf.b) serializable;
            }
            this.f24666l.j1((wf.b) obj);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((String) obj, (Bundle) obj2);
            return Unit.f39065a;
        }
    }

    static final class e extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        public static final e f24667l = new e();

        e() {
            super(0);
        }

        public final void invoke() {
        }
    }

    static final class f extends t implements Function1<String, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ w f24668l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        f(w wVar) {
            super(1);
            this.f24668l = wVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((String) obj);
            return Unit.f39065a;
        }

        public final void invoke(@NotNull String str) {
            if (this.f24668l.S.b(str).isValid()) {
                wf.c.f40603a.a().S0(str);
            } else {
                wf.c.f40603a.a().S0((String) null);
            }
        }
    }

    static final class g extends t implements Function1<Boolean, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ k0 f24669l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        g(k0 k0Var) {
            super(1);
            this.f24669l = k0Var;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke(((Boolean) obj).booleanValue());
            return Unit.f39065a;
        }

        public final void invoke(boolean z10) {
            if (!z10) {
                Editable text = this.f24669l.f19753g.getText();
                if (text == null || r.E(text)) {
                    l8.f31330a.w("FIELD_CANNOT_BE_EMPTY", (String) null, mpsrvConstants.PYRErrorContextSignUp, "personalIdentificationNumber");
                }
            }
        }
    }

    static final class h extends t implements Function1<String, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ w f24670l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        h(w wVar) {
            super(1);
            this.f24670l = wVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((String) obj);
            return Unit.f39065a;
        }

        public final void invoke(@NotNull String str) {
            d1 W0 = this.f24670l.f24663f0;
            if (W0 != null) {
                W0.p();
            }
        }
    }

    static final class i extends t implements Function1<Boolean, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ k0 f24671l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ w f24672m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        i(k0 k0Var, w wVar) {
            super(1);
            this.f24671l = k0Var;
            this.f24672m = wVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke(((Boolean) obj).booleanValue());
            return Unit.f39065a;
        }

        public final void invoke(boolean z10) {
            this.f24671l.f19752f.setHint(z10 ? this.f24672m.f24662a0 : "");
        }
    }

    public static final class j extends we.x {

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ w f24673g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        j(w wVar, TextInputEditText textInputEditText, String str, String str2) {
            super(textInputEditText, str, str2);
            this.f24673g = wVar;
        }

        public void c(@NotNull String str, int i10) {
            try {
                wf.c.f40603a.a().w0(this.f24673g.Y.a().parse(str));
            } catch (ParseException unused) {
                wf.c.f40603a.a().w0((Date) null);
            }
        }
    }

    static final class k extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        public static final k f24674l = new k();

        k() {
            super(0);
        }

        public final void invoke() {
            ke.a.f26474a.a();
        }
    }

    static final class l extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        public static final l f24675l = new l();

        l() {
            super(0);
        }

        public final void invoke() {
        }
    }

    public w() {
        qe.e n10 = j4.f31247a.n();
        this.Y = n10;
        this.Z = new x(n10);
        String r10 = z2.r("TXTCLI_Date_of_Birth", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        String b10 = n10.b();
        this.f24662a0 = r10 + " (" + b10 + ")";
    }

    private final String Y0(wf.b bVar) {
        int i10 = b.f24664a[bVar.ordinal()];
        return i10 != 1 ? i10 != 2 ? "Unified Civil Number (UCN/EGN)" : "Personal Number of Foreigner (PNF/LNCH)" : "Personal Identification Number (PIN)";
    }

    private final String Z0(wf.b bVar) {
        return new Regex("\\(.*\\)").replace(bVar.getLabel(), "");
    }

    private final String a1() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments.getString("ARG_EMAIL");
        }
        return null;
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

    /* access modifiers changed from: private */
    public static final void d1(w wVar) {
        g3.h(wVar, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null, 4, (Object) null);
    }

    private final void e1() {
        Boolean bool;
        Boolean bool2;
        b1 p10;
        b1 p11;
        k0 k0Var = this.R;
        if (k0Var != null) {
            String L = wf.c.f40603a.a().L();
            SwitchCompat switchCompat = k0Var.f19748b.getSwitch();
            if (switchCompat != null) {
                boolean isChecked = switchCompat.isChecked();
                k0Var.f19748b.setValid(isChecked);
                d1 d1Var = this.T;
                Boolean bool3 = null;
                if (d1Var == null || (p11 = d1Var.p()) == null) {
                    bool = null;
                } else {
                    bool = Boolean.valueOf(p11.isValid());
                }
                d1 d1Var2 = this.f24663f0;
                if (d1Var2 == null || (p10 = d1Var2.p()) == null) {
                    bool2 = null;
                } else {
                    bool2 = Boolean.valueOf(p10.isValid());
                }
                Boolean bool4 = Boolean.TRUE;
                if (Intrinsics.a(bool, bool4) && Intrinsics.a(bool2, bool4) && isChecked) {
                    if (L != null) {
                        bool3 = Boolean.valueOf(k1(L));
                    }
                    if (Intrinsics.a(bool3, bool4)) {
                        i2.l(k0Var.f19752f);
                        i1();
                    }
                } else if (!isChecked) {
                    k0Var.f19751e.b(z2.r("TXTMOB_You_need_to_accept_all_require_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
                    sd.c.f28159a.u("You need to accept all required options highlighted in red above");
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void f1(k0 k0Var, w wVar, View view) {
        i2.l(k0Var.f19752f);
        sd.c cVar = sd.c.f28159a;
        wf.c cVar2 = wf.c.f40603a;
        cVar.q(wVar.Y0(cVar2.a().M()));
        g3.J(y.f24751g0.a(cVar2.a().M()), wVar, Navigator.AnimationType.DEFAULT, (Navigator.OnCompletedListener) null);
    }

    /* access modifiers changed from: private */
    public static final void g1(w wVar, View view) {
        wVar.e1();
    }

    /* access modifiers changed from: private */
    public static final void h1(k0 k0Var, MfSwitchView mfSwitchView, SwitchCompat switchCompat, CompoundButton compoundButton, boolean z10) {
        if (z10) {
            k0Var.f19751e.a();
            mfSwitchView.setValid(true);
        }
        l8.f31330a.D(switchCompat);
    }

    private final void i1() {
        l1 l1Var;
        String b12;
        String a12;
        String c12 = c1();
        if (c12 == null || (b12 = b1()) == null || (a12 = a1()) == null) {
            l1Var = null;
        } else {
            l1.a aVar = l1.X;
            wf.c cVar = wf.c.f40603a;
            l1Var = aVar.c(c12, b12, a12, cVar.a().o(), Long.valueOf((long) cVar.a().M().getPyrSwigValue()), cVar.a().L());
        }
        z.b(k.f24674l);
        if (l1Var != null) {
            g3.J(l1Var, this, Navigator.AnimationType.DEFAULT, (Navigator.OnCompletedListener) null);
        }
    }

    /* access modifiers changed from: private */
    public final void j1(wf.b bVar) {
        if (bVar != null) {
            wf.c cVar = wf.c.f40603a;
            if (bVar != cVar.a().M()) {
                cVar.a().T0(bVar);
                k0 k0Var = this.R;
                if (k0Var != null) {
                    k0Var.f19755i.b(bVar.getLabel(), l.f24675l);
                    Editable text = k0Var.f19753g.getText();
                    if (text != null) {
                        text.clear();
                    }
                }
                String Z0 = Z0(bVar);
                this.X = Z0;
                d1 d1Var = this.T;
                if (d1Var != null) {
                    if (Z0 == null) {
                        Z0 = null;
                    }
                    d1Var.u(Z0, true);
                }
            }
        }
        k0 k0Var2 = this.R;
        if (k0Var2 != null) {
            k0Var2.f19753g.requestFocus();
            i2.f28687a.t(k0Var2.f19753g);
        }
    }

    private final boolean k1(String str) {
        AcceptanceStatus checkNationalDocument = Authentication.checkNationalDocument(str, n0.f40665a.c(wf.c.f40603a.a()), Configuration.generateNewRequestId());
        Iterator it = checkNationalDocument.getCriteria().iterator();
        int i10 = 0;
        while (true) {
            boolean z10 = true;
            if (it.hasNext()) {
                Object next = it.next();
                int i11 = i10 + 1;
                if (i10 < 0) {
                    r.t();
                }
                AcceptanceCriterion acceptanceCriterion = (AcceptanceCriterion) next;
                if (acceptanceCriterion.getType() != PYRAcceptanceCriterionType.PYRAC_AcceptanceCriterionTypeAccepted) {
                    z10 = false;
                }
                if (!z10) {
                    f0.k(f0.f28664a, acceptanceCriterion.getLabel(), false, (String) null, false, false, "@info-dialog-style", getTag(), (Navigator.DialogPriority) null, com.plaid.internal.f.SDK_ASSET_ILLUSTRATION_SDK_NAVBAR_PLAID_LOGO_VALUE, (Object) null);
                    return false;
                }
                i10 = i11;
            } else if (checkNationalDocument.getAccepted()) {
                return true;
            } else {
                return false;
            }
        }
    }

    @NotNull
    public String getTitleText() {
        return z2.r("TXTCLI_Your_PIN_1", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
    }

    @NotNull
    public String i0() {
        return "sn.native.signup.blacklistcheck";
    }

    public boolean onBackPressed() {
        ld.f0.M.postDelayed(new s(this), 25);
        return true;
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        androidx.fragment.app.z.d(this, "blacklistCheckRequestKey", new d(this));
        k0 c10 = k0.c(layoutInflater, viewGroup, false);
        this.R = c10;
        return c10.b();
    }

    public void onDestroyView() {
        androidx.fragment.app.z.b(this, "blacklistCheckRequestKey");
        d1 d1Var = this.T;
        if (d1Var != null) {
            d1Var.l();
        }
        d1 d1Var2 = this.f24663f0;
        if (d1Var2 != null) {
            d1Var2.l();
        }
        this.T = null;
        this.f24663f0 = null;
        this.R = null;
        super.onDestroyView();
    }

    public void onViewStateRestored(Bundle bundle) {
        super.onViewStateRestored(bundle);
        k0 k0Var = this.R;
        if (k0Var != null) {
            wf.c cVar = wf.c.f40603a;
            this.T = new d1(k0Var.f19753g, k0Var.f19757k, Z0(cVar.a().M()), this.S, (x0) null, 16, (DefaultConstructorMarker) null);
            this.f24663f0 = new d1(k0Var.f19752f, k0Var.f19756j, this.f24662a0, this.Z, new wf.e());
            TextView textView = k0Var.f19748b.getTextView();
            if (textView != null) {
                textView.setText(z2.r("TXTCLI_I_understand_that_this_informa_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            }
            View divider = k0Var.f19748b.getDivider();
            if (divider != null) {
                divider.setVisibility(8);
            }
            k0Var.f19755i.b(cVar.a().M().getLabel(), e.f24667l);
            k0Var.f19755i.setOnClickListener(new t(k0Var, this));
            d1 d1Var = this.T;
            if (d1Var != null) {
                d1Var.i(d1.b.a.Number, "personalIdentificationNumber", new f(this), new g(k0Var));
            }
            d1 d1Var2 = this.f24663f0;
            if (d1Var2 != null) {
                d1Var2.i(d1.b.a.NumberSigned, "dateOfBirth", new h(this), new i(k0Var, this));
            }
            TextInputEditText textInputEditText = k0Var.f19752f;
            textInputEditText.setTypeface(Typeface.MONOSPACE);
            textInputEditText.addTextChangedListener(new j(this, k0Var.f19752f, this.Y.f(), this.Y.b()));
            Button button = k0Var.f19750d;
            l8 l8Var = l8.f31330a;
            button.setTag(l8Var.m(), "continue");
            button.setOnClickListener(new u(this));
            MfSwitchView mfSwitchView = k0Var.f19748b;
            SwitchCompat switchCompat = mfSwitchView.getSwitch();
            if (switchCompat != null) {
                switchCompat.setTag(l8Var.m(), "acknowledgeSwitch");
                switchCompat.setOnCheckedChangeListener(new v(k0Var, mfSwitchView, switchCompat));
            }
            l8Var.p(k0Var.f19752f, k0Var.f19753g, k0Var.f19750d);
        }
    }

    public void y0(@NotNull View view) {
        super.y0(view);
        com.pokerstars.casinog.views.d.K(view, w1.L(y7.e().h("@blacklisted-check-style")));
    }

    /* access modifiers changed from: protected */
    @NotNull
    public t6 z0() {
        return new c(this);
    }
}
