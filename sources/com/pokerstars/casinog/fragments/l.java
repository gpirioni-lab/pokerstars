package com.pokerstars.casinog.fragments;

import ae.f2;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y7;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import jf.a;
import jf.h;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ld.f0;
import org.jetbrains.annotations.NotNull;
import we.g0;

public final class l extends l0 {
    @NotNull
    public static final a S = new a((DefaultConstructorMarker) null);
    private f2 R;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final l a() {
            return new l();
        }
    }

    public static final class b extends t6 {
        b() {
        }
    }

    public static final class c implements Navigator.OnCompletedListener {
        c() {
        }

        public void onCompleted(@NotNull Navigator.ActionResult actionResult) {
            jf.l.f38944o.a().Y();
        }
    }

    public static final class d implements Navigator.OnCompletedListener {
        d() {
        }

        public void onCompleted(@NotNull Navigator.ActionResult actionResult) {
            jf.l.f38944o.a().Y();
        }
    }

    public static final class e implements Navigator.OnCompletedListener {
        e() {
        }

        public void onCompleted(@NotNull Navigator.ActionResult actionResult) {
            jf.l.K(jf.l.f38944o.a(), (a.C0674a) null, 1, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public static final void T0(l lVar, View view) {
        sd.a.g("SE_BankID_Verification", "Bank_ID_Selection", "BankID_Selected", 0, 8, (Object) null);
        g3.f(lVar, Navigator.AnimationType.SYMMETRIC, new c());
        MfRAMService.R1().l6(true);
    }

    /* access modifiers changed from: private */
    public static final void U0(l lVar, View view) {
        sd.a.g("SE_BankID_Verification", "Bank_ID_Selection", "No_BankID_Selected", 0, 8, (Object) null);
        g3.f(lVar, Navigator.AnimationType.SYMMETRIC, new d());
    }

    /* access modifiers changed from: private */
    public static final void V0(l lVar, View view) {
        sd.a.g("SE_BankID_Verification", "Bank_ID_Selection", "Login_Selected", 0, 8, (Object) null);
        g3.f(lVar, Navigator.AnimationType.SYMMETRIC, new e());
    }

    /* access modifiers changed from: private */
    public static final void W0(l lVar) {
        g3.f(lVar, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null);
    }

    @NotNull
    public Class<h> getStateToFinishOnDismiss() {
        return h.class;
    }

    @NotNull
    public String getStyleName() {
        return g0.F() ? StyleConstants.StyleNames.PLATFORM_STYLE : "@platform-screen-full-screen";
    }

    @NotNull
    public String i0() {
        return "sn.native.signup.bank-id-option";
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        f2 c10 = f2.c(layoutInflater, viewGroup, false);
        this.R = c10;
        return c10.b();
    }

    public void onDestroyView() {
        this.R = null;
        super.onDestroyView();
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        f2 f2Var = this.R;
        if (f2Var != null) {
            f2Var.f19463h.setText(z2.f31909a.f());
            f2Var.f19458c.setOnClickListener(new h(this));
            f2Var.f19457b.setOnClickListener(new i(this));
            f2Var.f19463h.setOnClickListener(new j(this));
        }
    }

    public boolean shouldClose() {
        sd.a.g("SE_BankID_Verification", "Bank_ID_Selection", "Close", 0, 8, (Object) null);
        f0.M.postDelayed(new k(this), 25);
        return true;
    }

    public void y0(@NotNull View view) {
        super.y0(view);
        com.pokerstars.casinog.views.d.K(view, w1.L(y7.e().h("@bank-id-sign-up-style")));
    }

    /* access modifiers changed from: protected */
    public t6 z0() {
        return new b();
    }
}
