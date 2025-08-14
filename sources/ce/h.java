package ce;

import ae.t0;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.s;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.views.d;
import com.pokerstars.mf.s9;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y6;
import com.pokerstars.mf.y7;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.NavigationBarDelegate;
import com.pokerstars.mpbba.api.e;
import com.pokerstars.mpbba.api.utils.NoSelectionLinkMovementMethod;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import hf.i;
import hf.u0;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import ld.j1;
import org.jetbrains.annotations.NotNull;
import we.g0;
import we.m0;

public final class h extends c implements NavigationBarDelegate, s9 {
    @NotNull
    public static final a L = new a((DefaultConstructorMarker) null);
    private t0 K;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final h a() {
            return new h();
        }
    }

    static final class b extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ h f20760l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(h hVar) {
            super(0);
            this.f20760l = hVar;
        }

        public final void invoke() {
            i.j().I(this.f20760l, "sn.privacypolicy");
        }
    }

    static final class c extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ h f20761l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(h hVar) {
            super(0);
            this.f20761l = hVar;
        }

        public final void invoke() {
            JsonObject J = u0.J("sn.menu-responsible-gaming", y6.b.WIDE_DIALOG);
            i.j().g(this.f20761l, J);
        }
    }

    @NotNull
    public static final h B0() {
        return L.a();
    }

    /* access modifiers changed from: private */
    public static final void C0(h hVar, View view) {
        i.j().g(hVar, u0.K("sn.contact.support", "cs-close-account", y6.b.OVERLAY));
    }

    /* access modifiers changed from: private */
    public static final void D0(h hVar, View view) {
        hVar.dismissAllowingStateLoss();
    }

    public void c0() {
        ConstraintLayout b10;
        JsonObject L2 = w1.L(y7.e().h("@close-account-info-screen-style"));
        t0 t0Var = this.K;
        if (t0Var != null && (b10 = t0Var.b()) != null) {
            d.K(b10, L2);
            s activity = getActivity();
            if (activity != null) {
                g0.M(activity, b10, j1.lobby_tab_background, g0.d());
            }
        }
    }

    public /* synthetic */ List getLeftButtons() {
        return e.a(this);
    }

    public /* synthetic */ List getRightButtons() {
        return e.b(this);
    }

    public /* synthetic */ String getTitleText() {
        return e.c(this);
    }

    public /* synthetic */ View getTitleView() {
        return e.d(this);
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        t0 c10 = t0.c(layoutInflater, viewGroup, false);
        this.K = c10;
        return c10.b();
    }

    public void onDestroyView() {
        this.K = null;
        y7.e().n(this);
        super.onDestroyView();
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        t0 t0Var = this.K;
        if (t0Var != null) {
            TextView textView = t0Var.f20192d;
            m0 m0Var = m0.f28724a;
            textView.setText(m0Var.f(this, z2.r("TXTMOB_Once_your_account_is_closedX_y_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null) + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + z2.r("TXTMOB_We_will_retain_your_personal_d_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null) + "\n" + z2.r("TXTMOB_If_you_want_to_reopen_your_acc_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), new b(this)));
            TextView textView2 = t0Var.f20192d;
            NoSelectionLinkMovementMethod.Companion companion = NoSelectionLinkMovementMethod.Companion;
            textView2.setMovementMethod(companion.getInstance());
            t0Var.f20194f.setText(m0Var.f(this, z2.r("TXTMOB_If_you_want_to_take_a_time_out_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), new c(this)));
            t0Var.f20194f.setMovementMethod(companion.getInstance());
            t0Var.f20190b.setOnClickListener(new f(this));
            t0Var.f20193e.setOnClickListener(new g(this));
        }
        c0();
        y7.e().d(this);
    }
}
