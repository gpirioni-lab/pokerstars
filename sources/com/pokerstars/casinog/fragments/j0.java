package com.pokerstars.casinog.fragments;

import ae.s0;
import android.os.Bundle;
import android.text.Editable;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.core.view.n0;
import com.google.android.material.textfield.TextInputEditText;
import com.pokerstars.mf.MfPreferencesDelegate;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.f4;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.i9;
import com.pokerstars.mf.t;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y7;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mpsrv.AcceptanceCriterion;
import com.pokerstars.mpsrv.AcceptanceStatus;
import com.pokerstars.mpsrv.Authentication;
import com.pokerstars.mpsrv.Configuration;
import com.pokerstars.mpsrv.Error;
import com.pokerstars.mpsrv.PYRAcceptanceCriterionType;
import com.pokerstars.mpsrv.VectorAcceptanceCriterion;
import com.pokerstars.mpsrv.mpsrvConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jf.l;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ld.f0;
import ld.m1;
import org.jetbrains.annotations.NotNull;
import we.g0;
import we.h;
import we.i2;
import we.p1;
import ze.b0;
import ze.g;

public final class j0 extends r {
    @NotNull

    /* renamed from: j0  reason: collision with root package name */
    public static final a f24152j0 = new a((DefaultConstructorMarker) null);
    private boolean Z;

    /* renamed from: a0  reason: collision with root package name */
    private MfPreferencesDelegate f24153a0;
    @NotNull

    /* renamed from: f0  reason: collision with root package name */
    private final List<b0> f24154f0 = new ArrayList();

    /* renamed from: g0  reason: collision with root package name */
    private boolean f24155g0;
    /* access modifiers changed from: private */

    /* renamed from: h0  reason: collision with root package name */
    public boolean f24156h0;
    /* access modifiers changed from: private */

    /* renamed from: i0  reason: collision with root package name */
    public s0 f24157i0;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final j0 a(boolean z10) {
            j0 j0Var = new j0();
            Bundle bundle = new Bundle();
            bundle.putBoolean("ARG_WEAK_PASS", z10);
            j0Var.setArguments(bundle);
            return j0Var;
        }
    }

    public static final class b extends MfPreferencesDelegate {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ j0 f24158a;

        b(j0 j0Var) {
            this.f24158a = j0Var;
        }

        public void c(@NotNull String str) {
            if (Intrinsics.a("sn.change.pass", this.f24158a.i0()) && Intrinsics.a(str, "mfprefs_touchid_on")) {
                j0.h1(this.f24158a, (Boolean) null, 1, (Object) null);
            }
        }
    }

    public static final class c extends t6 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ j0 f24159a;

        c(j0 j0Var) {
            this.f24159a = j0Var;
        }

        public void d() {
            this.f24159a.g1(Boolean.FALSE);
            this.f24159a.l1();
            boolean unused = this.f24159a.r1();
        }

        public void e() {
            String str;
            TextInputEditText textInputEditText;
            Editable text;
            if (this.f24159a.r1()) {
                s0 b12 = this.f24159a.f24157i0;
                if (b12 == null || (textInputEditText = b12.f20157i) == null || (text = textInputEditText.getText()) == null || (str = text.toString()) == null) {
                    str = "";
                }
                sd.c.f28159a.b(Authentication.changePassword(str), mpsrvConstants.PYRErrorContextChangePassword, "password");
            }
        }

        public void h() {
            this.f24159a.f24156h0 = true;
            g3.h(this.f24159a, (Navigator.AnimationType) null, (Navigator.OnCompletedListener) null, 6, (Object) null);
        }

        public void i(@NotNull Error error) {
            h.j(error.getMessage(), this.f24159a, true, (Runnable) null, (List) null, 0, (String) null, 120, (Object) null);
        }
    }

    public static final class d extends ue.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ j0 f24160a;

        d(j0 j0Var) {
            this.f24160a = j0Var;
        }

        public void a(@NotNull String str) {
            boolean unused = this.f24160a.r1();
        }
    }

    public static final class e extends ue.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ j0 f24161a;

        e(j0 j0Var) {
            this.f24161a = j0Var;
        }

        public void a(@NotNull String str) {
            boolean unused = this.f24161a.r1();
        }
    }

    public static final class f extends ue.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ j0 f24162a;

        f(j0 j0Var) {
            this.f24162a = j0Var;
        }

        public void a(@NotNull String str) {
            boolean unused = this.f24162a.r1();
        }
    }

    private final void f1() {
        if (this.f24153a0 == null) {
            this.f24153a0 = new b(this);
        }
    }

    /* access modifiers changed from: private */
    public final void g1(Boolean bool) {
        boolean z10;
        boolean z11;
        if (bool != null) {
            z10 = bool.booleanValue();
        } else {
            z10 = t.f31659i.f().A(f0.y0());
        }
        if (!z10 || !f4.k(f4.f31157e.a(), "mfprefs_touchid_on", false, 2, (Object) null)) {
            z11 = false;
        } else {
            z11 = true;
        }
        this.Z = z11;
        s0 s0Var = this.f24157i0;
        if (s0Var == null) {
            return;
        }
        if (z11) {
            s0Var.f20155g.setVisibility(8);
        } else {
            s0Var.f20155g.setVisibility(0);
        }
    }

    static /* synthetic */ void h1(j0 j0Var, Boolean bool, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bool = null;
        }
        j0Var.g1(bool);
    }

    private final AcceptanceStatus i1(String str) {
        return Authentication.checkPasswordStrength(MfRAMService.R1().x2(), str, Configuration.generateNewRequestId());
    }

    /* access modifiers changed from: private */
    public final void l1() {
        String str;
        s0 s0Var = this.f24157i0;
        if (s0Var != null) {
            s0Var.f20156h.removeAllViews();
            s0Var.f20159k.removeAllViews();
            this.f24154f0.clear();
            int i10 = 0;
            int i11 = 0;
            for (Object next : i1("").getCriteria()) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    r.t();
                }
                b0 b0Var = new b0(requireContext(), "change-password-rule-style");
                b0Var.setValidationRule(new i9(((AcceptanceCriterion) next).getLabel(), false));
                this.f24154f0.add(b0Var);
                i11 = i12;
            }
            ArrayList f10 = r.f(z2.r("TXTMOB_New_password_must_differ_from__ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), z2.r("TXTMOB_Passwords_must_match", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            if (!this.Z) {
                f10.add(z2.r("TXTMOB_Current_password_must_be_corre_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            }
            int i13 = 0;
            for (Object next2 : f10) {
                int i14 = i13 + 1;
                if (i13 < 0) {
                    r.t();
                }
                List<b0> list = this.f24154f0;
                b0 b0Var2 = new b0(requireContext(), "change-password-rule-style");
                b0Var2.setValidationRule(new i9((String) next2, false));
                if (i13 == 0) {
                    str = ".newPassword";
                } else if (i13 == 1) {
                    str = ".confirmPassword";
                } else if (i13 != 2) {
                    str = null;
                } else {
                    str = ".currentPassword";
                }
                b0Var2.setTag(str);
                list.add(b0Var2);
                i13 = i14;
            }
            for (T next3 : this.f24154f0) {
                int i15 = i10 + 1;
                if (i10 < 0) {
                    r.t();
                }
                b0 b0Var3 = (b0) next3;
                if (i10 < 3) {
                    s0Var.f20156h.addView(b0Var3);
                } else {
                    s0Var.f20159k.addView(b0Var3);
                }
                i10 = i15;
            }
        }
    }

    @NotNull
    public static final j0 m1(boolean z10) {
        return f24152j0.a(z10);
    }

    private final void n1() {
        s0 s0Var = this.f24157i0;
        if (s0Var != null) {
            s0Var.f20154f.addTextChangedListener(new d(this));
            s0Var.f20158j.setHint((CharSequence) z2.r("", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            s0Var.f20157i.addTextChangedListener(new e(this));
            s0Var.f20152d.addTextChangedListener(new f(this));
            s0Var.f20152d.setOnEditorActionListener(new h0(this, s0Var));
        }
    }

    /* access modifiers changed from: private */
    public static final boolean o1(j0 j0Var, s0 s0Var, TextView textView, int i10, KeyEvent keyEvent) {
        if (2 != i10) {
            return false;
        }
        i2.l(textView);
        if (j0Var.r1()) {
            if (j0Var.Z) {
                l.f38944o.a().C(String.valueOf(s0Var.f20157i.getText()));
            } else {
                sd.c.f28159a.b(Authentication.changePassword(String.valueOf(s0Var.f20157i.getText())), mpsrvConstants.PYRErrorContextChangePassword, "password");
            }
        }
        return true;
    }

    private final void p1() {
        s0 s0Var = this.f24157i0;
        if (s0Var != null) {
            s0Var.f20150b.setOnClickListener(new i0(this, s0Var));
        }
    }

    /* access modifiers changed from: private */
    public static final void q1(j0 j0Var, s0 s0Var, View view) {
        if (j0Var.r1()) {
            i2.l(s0Var.f20150b);
            if (j0Var.Z) {
                l.f38944o.a().C(String.valueOf(s0Var.f20157i.getText()));
            } else {
                sd.c.f28159a.b(Authentication.changePassword(String.valueOf(s0Var.f20157i.getText())), mpsrvConstants.PYRErrorContextChangePassword, "password");
            }
        }
    }

    /* access modifiers changed from: private */
    public final boolean r1() {
        boolean z10;
        boolean z11;
        T t10;
        T t11;
        boolean z12;
        boolean z13;
        VectorAcceptanceCriterion criteria;
        T t12;
        boolean z14;
        String str;
        s0 s0Var = this.f24157i0;
        T t13 = null;
        if (s0Var != null) {
            Iterator<T> it = this.f24154f0.iterator();
            while (true) {
                if (!it.hasNext()) {
                    t10 = null;
                    break;
                }
                t10 = it.next();
                if (Intrinsics.a(((b0) t10).getTag(), ".currentPassword")) {
                    break;
                }
            }
            b0 b0Var = (b0) t10;
            if (b0Var != null) {
                z10 = Intrinsics.a(String.valueOf(s0Var.f20154f.getText()), Configuration.getPassword());
                b0Var.b(z10);
            } else {
                z10 = true;
            }
            if (!p1.u(String.valueOf(s0Var.f20157i.getText()))) {
                for (b0 b0Var2 : this.f24154f0) {
                    if (!Intrinsics.a(b0Var2.getTag(), ".currentPassword")) {
                        b0Var2.b(false);
                    }
                }
                return false;
            }
            T i12 = i1(String.valueOf(s0Var.f20157i.getText()));
            if (!(i12 == null || (criteria = i12.getCriteria()) == null)) {
                int i10 = 0;
                for (Object next : criteria) {
                    int i11 = i10 + 1;
                    if (i10 < 0) {
                        r.t();
                    }
                    AcceptanceCriterion acceptanceCriterion = (AcceptanceCriterion) next;
                    Iterator<T> it2 = this.f24154f0.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            t12 = null;
                            break;
                        }
                        t12 = it2.next();
                        i9 validationRule = ((b0) t12).getValidationRule();
                        if (validationRule != null) {
                            str = validationRule.a();
                        } else {
                            str = null;
                        }
                        if (Intrinsics.a(str, acceptanceCriterion.getLabel())) {
                            break;
                        }
                    }
                    b0 b0Var3 = (b0) t12;
                    if (b0Var3 != null) {
                        if (acceptanceCriterion.getType() == PYRAcceptanceCriterionType.PYRAC_AcceptanceCriterionTypeAccepted) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        b0Var3.b(z14);
                    }
                    i10 = i11;
                }
            }
            Iterator<T> it3 = this.f24154f0.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    t11 = null;
                    break;
                }
                t11 = it3.next();
                if (Intrinsics.a(((b0) t11).getTag(), ".newPassword")) {
                    break;
                }
            }
            b0 b0Var4 = (b0) t11;
            if (b0Var4 != null) {
                boolean z15 = !Intrinsics.a(Configuration.getPassword(), String.valueOf(s0Var.f20157i.getText()));
                if (!z10 || !z15) {
                    z13 = false;
                } else {
                    z13 = true;
                }
                b0Var4.b(z15);
            }
            Iterator<T> it4 = this.f24154f0.iterator();
            while (true) {
                if (!it4.hasNext()) {
                    break;
                }
                T next2 = it4.next();
                if (Intrinsics.a(((b0) next2).getTag(), ".confirmPassword")) {
                    t13 = next2;
                    break;
                }
            }
            b0 b0Var5 = (b0) t13;
            if (b0Var5 != null) {
                boolean a10 = Intrinsics.a(String.valueOf(s0Var.f20152d.getText()), String.valueOf(s0Var.f20157i.getText()));
                if (!z10 || !a10) {
                    z12 = false;
                } else {
                    z12 = true;
                }
                b0Var5.b(a10);
            }
            t13 = i12;
        } else {
            z10 = true;
        }
        if (t13 != null) {
            z11 = t13.getAccepted();
        } else {
            z11 = false;
        }
        if (!z11 || !z10) {
            return false;
        }
        return true;
    }

    public /* bridge */ /* synthetic */ List getLeftButtons() {
        return (List) j1();
    }

    public /* bridge */ /* synthetic */ List getRightButtons() {
        return (List) k1();
    }

    @NotNull
    public String getTitleText() {
        return z2.r("TXTCLI_Change_Password", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
    }

    @NotNull
    public String i0() {
        return "sn.change.pass";
    }

    public Void j1() {
        return null;
    }

    public Void k1() {
        return null;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        boolean z10 = true;
        if (arguments == null || !arguments.getBoolean("ARG_WEAK_PASS", false)) {
            z10 = false;
        }
        this.f24155g0 = z10;
    }

    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        s0 c10 = s0.c(layoutInflater, viewGroup, false);
        this.f24157i0 = c10;
        return c10.b();
    }

    public void onDestroyView() {
        MfPreferencesDelegate mfPreferencesDelegate = this.f24153a0;
        if (!(mfPreferencesDelegate == null || mfPreferencesDelegate == null)) {
            mfPreferencesDelegate.b();
        }
        this.f24157i0 = null;
        super.onDestroyView();
    }

    public void onPause() {
        t.f31659i.f().M();
        i2.l(getView());
        super.onPause();
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        View view2;
        View view3;
        View view4;
        super.onViewCreated(view, bundle);
        if (g0.F()) {
            Window window = requireActivity().getWindow();
            if (window != null) {
                view3 = window.getDecorView();
            } else {
                view3 = null;
            }
            if (view3 != null) {
                view4 = view3.findViewById(16908290);
            } else {
                view4 = null;
            }
            if (view4 instanceof ViewGroup) {
                view2 = (ViewGroup) view4;
            } else {
                view2 = null;
            }
        } else {
            view2 = view.findViewById(m1.changePasswordMainLayout);
        }
        if (view2 != null) {
            g gVar = new g(requireActivity().getWindow());
            n0.J0(view2, gVar);
            n0.S0(view2, gVar);
        }
        h1(this, (Boolean) null, 1, (Object) null);
        n1();
        p1();
        f1();
        l1();
        s0 s0Var = this.f24157i0;
        if (s0Var != null && this.f24155g0) {
            TextView textView = s0Var.f20160l;
            textView.setText(z2.r("TXTCLI_Your_password_may_not_contain__ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null) + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + z2.r("TXTCLI_Before_you_can_start_playingX__ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            textView.setVisibility(0);
        }
        com.pokerstars.casinog.views.d.K(view, w1.L(y7.e().h("change-password-style")));
    }

    public boolean shouldClose() {
        boolean shouldClose = super.shouldClose();
        if (shouldClose && this.f24155g0 && !this.f24156h0) {
            Authentication.requestLogout(true);
        }
        return shouldClose;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public t6 z0() {
        return new c(this);
    }
}
