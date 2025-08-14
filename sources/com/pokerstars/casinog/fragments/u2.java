package com.pokerstars.casinog.fragments;

import ae.v1;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ListView;
import com.pokerstars.casinog.views.d;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.f4;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.m8;
import com.pokerstars.mf.o8;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y6;
import com.pokerstars.mf.y7;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.NavigationBarDelegate;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.api.e;
import com.pokerstars.mpsrv.PYRLicense;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import nd.v0;
import org.jetbrains.annotations.NotNull;
import tf.q;
import we.g0;

public final class u2 extends q implements NavigationBarDelegate {
    @NotNull
    public static final a R = new a((DefaultConstructorMarker) null);
    private m8 O;
    private v0 P;
    private v1 Q;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final u2 a() {
            return new u2();
        }
    }

    public static final class b extends o8.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ u2 f24561a;

        b(u2 u2Var) {
            this.f24561a = u2Var;
        }

        public void a(int i10, boolean z10) {
            g3.h(this.f24561a, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null, 4, (Object) null);
        }
    }

    @NotNull
    public static final u2 G0() {
        return R.a();
    }

    /* access modifiers changed from: private */
    public static final void H0(u2 u2Var, AdapterView adapterView, View view, int i10, long j10) {
        u2Var.I0(i10);
    }

    private final void I0(int i10) {
        Object obj;
        ListView listView;
        v1 v1Var = this.Q;
        m8 m8Var = null;
        if (v1Var == null || (listView = v1Var.f20262d) == null) {
            obj = null;
        } else {
            obj = listView.getItemAtPosition(i10);
        }
        if (obj instanceof m8) {
            m8Var = (m8) obj;
        }
        this.O = m8Var;
        MfRAMService.R1().w6(this.O);
        v0 v0Var = this.P;
        if (v0Var != null) {
            v0Var.notifyDataSetChanged();
        }
        dismiss();
    }

    private final void dismiss() {
        PYRLicense pYRLicense;
        String str;
        String o10 = f4.f31157e.a().h().o();
        q.a aVar = q.f39874p0;
        m8 m8Var = this.O;
        if (m8Var != null) {
            pYRLicense = m8Var.a();
        } else {
            pYRLicense = null;
        }
        q a10 = aVar.a(pYRLicense);
        if (a10 != null) {
            str = a10.o();
        } else {
            str = null;
        }
        if (str == null) {
            return;
        }
        if (!Intrinsics.a(o10, str)) {
            o8.L(str, new b(this), (Function0) null, false, 12, (Object) null);
            return;
        }
        o8.f31506c.A();
        g3.h(this, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null, 4, (Object) null);
    }

    @NotNull
    /* renamed from: F0 */
    public u2 getNavigationBarDelegate() {
        return this;
    }

    public /* synthetic */ List getLeftButtons() {
        return e.a(this);
    }

    public /* synthetic */ List getRightButtons() {
        return e.b(this);
    }

    public String getStyleName() {
        return g0.F() ? super.getStyleName() : "@platform-screen-full-screen";
    }

    @NotNull
    public String getTitleText() {
        return y6.f(i0());
    }

    public /* synthetic */ View getTitleView() {
        return e.d(this);
    }

    @NotNull
    public String i0() {
        return "sn.login.switch.user";
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        v1 c10 = v1.c(layoutInflater, viewGroup, false);
        this.Q = c10;
        return c10.b();
    }

    public void onDestroyView() {
        this.Q = null;
        super.onDestroyView();
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        v1 v1Var = this.Q;
        if (v1Var != null) {
            v1Var.f20261c.setVisibility(0);
            v1Var.f20261c.setText(z2.r("TXTMOB_Select_the_account_you_want_to_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            v0 v0Var = new v0(o8.f31506c.n());
            this.P = v0Var;
            v1Var.f20262d.setAdapter(v0Var);
            v1Var.f20262d.setOnItemClickListener(new t2(this));
            d.K(view, w1.L(y7.e().h("@sign-up-province-screen-style")));
        }
    }

    public boolean shouldClose() {
        return true;
    }

    /* access modifiers changed from: protected */
    public t6 z0() {
        return null;
    }
}
