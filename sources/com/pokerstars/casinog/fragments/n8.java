package com.pokerstars.casinog.fragments;

import ae.k1;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.pokerstars.casinog.views.d;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y7;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.NavigationBarDelegate;
import com.pokerstars.mpbba.api.e;
import com.pokerstars.mpsrv.Authentication;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ld.m1;
import org.jetbrains.annotations.NotNull;

public final class n8 extends q implements NavigationBarDelegate {
    @NotNull
    public static final a P = new a((DefaultConstructorMarker) null);
    private k1 O;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final n8 a() {
            return new n8();
        }
    }

    @NotNull
    public static final n8 F0() {
        return P.a();
    }

    /* access modifiers changed from: private */
    public static final void G0(k1 k1Var, View view) {
        Authentication.revalidateUserSMS(String.valueOf(k1Var.f19764g.getText()));
    }

    public /* synthetic */ List getLeftButtons() {
        return e.a(this);
    }

    public NavigationBarDelegate getNavigationBarDelegate() {
        return this;
    }

    public /* synthetic */ List getRightButtons() {
        return e.b(this);
    }

    public String getTitleText() {
        return z2.r("TXTCLI_Enter_SMS_Validation_Code", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
    }

    public /* synthetic */ View getTitleView() {
        return e.d(this);
    }

    @NotNull
    public String i0() {
        return "sn.revalidation.sms";
    }

    public boolean isTabBarVisible() {
        return false;
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        k1 c10 = k1.c(layoutInflater, viewGroup, false);
        this.O = c10;
        return c10.b();
    }

    public void onDestroyView() {
        this.O = null;
        super.onDestroyView();
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        k1 k1Var = this.O;
        if (k1Var != null) {
            k1Var.f19763f.setText(z2.r("TXTCLI_Confirm_security_codeX_which_w_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            k1Var.f19759b.setText(z2.r("TXTCLI_Proceed", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            k1Var.f19764g.setHintText(z2.r("TXTCLI_SMS_Validation", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            k1Var.f19759b.setOnClickListener(new m8(k1Var));
        }
    }

    public boolean shouldClose() {
        return true;
    }

    public void y0(@NotNull View view) {
        super.y0(view);
        d.L(view.findViewById(m1.mainLayout), w1.L(y7.e().h("revalidation-secondary-style")), false);
    }

    /* access modifiers changed from: protected */
    public t6 z0() {
        return null;
    }
}
