package ie;

import ae.c2;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.s;
import androidx.fragment.app.s0;
import com.google.gson.JsonElement;
import com.pokerstars.casinog.fragments.q;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.k1;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y7;
import com.pokerstars.mpbba.api.Navigator;
import ie.a;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ld.g1;
import ld.j1;
import ld.m1;
import org.jetbrains.annotations.NotNull;
import sd.c;
import we.g0;

public final class d extends q {
    @NotNull
    public static final a P = new a((DefaultConstructorMarker) null);
    private c2 O;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String a(@NotNull String str) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry next : w1.u(MfLobbyService.n1().C0(), "dynamic_screens").entrySet()) {
                String z10 = w1.z((JsonElement) next.getValue(), "sn");
                if (z10 != null) {
                    linkedHashMap.put(z10, next.getKey());
                }
            }
            String str2 = (String) linkedHashMap.get(str);
            if (str2 == null) {
                return null;
            }
            return "pkr-" + str2;
        }

        @NotNull
        public final d b(@NotNull String str) {
            d dVar = new d();
            Bundle bundle = new Bundle();
            bundle.putString("ATTR_FIRST_PAYLOAD_KEY", str);
            dVar.setArguments(bundle);
            return dVar;
        }
    }

    public static final class b extends t6 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d f26246a;

        b(d dVar) {
            this.f26246a = dVar;
        }

        public void J() {
            if (k1.RESET_TO_LOBBY_ON_LOGOUT.off()) {
                g3.f(this.f26246a, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null);
            }
        }
    }

    @NotNull
    public static final d G0(@NotNull String str) {
        return P.b(str);
    }

    /* access modifiers changed from: private */
    public static final void H0(d dVar, View view) {
        c.f28159a.q("back");
        dVar.onBackPressed();
    }

    /* access modifiers changed from: private */
    public static final void I0(d dVar, View view) {
        c.f28159a.q("close");
        g3.f(dVar, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null);
    }

    public final void J0(@NotNull String str, @NotNull String str2, @NotNull re.b bVar) {
        AppCompatImageView appCompatImageView = null;
        getChildFragmentManager().q().t(g1.f26658c, g1.slide_out_left, g1.slide_in_right, g1.f26659f).q(m1.fragmentContainer, a.Q.a(str2, bVar, str)).h((String) null).i();
        c2 c2Var = this.O;
        if (c2Var != null) {
            appCompatImageView = c2Var.f19315b;
        }
        if (appCompatImageView != null) {
            appCompatImageView.setVisibility(0);
        }
    }

    @NotNull
    public String i0() {
        return "sn.gai.dontsend";
    }

    public boolean onBackPressed() {
        AppCompatImageView appCompatImageView;
        int u02 = getChildFragmentManager().u0();
        if (u02 == 1) {
            c2 c2Var = this.O;
            if (c2Var != null) {
                appCompatImageView = c2Var.f19315b;
            } else {
                appCompatImageView = null;
            }
            if (appCompatImageView != null) {
                appCompatImageView.setVisibility(4);
            }
        }
        if (u02 > 0) {
            getChildFragmentManager().i1();
            return true;
        }
        super.onBackPressed();
        return false;
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        c2 c10 = c2.c(layoutInflater, viewGroup, false);
        this.O = c10;
        return c10.b();
    }

    public void onDestroyView() {
        this.O = null;
        super.onDestroyView();
    }

    public void onFragmentFocusChanged(boolean z10) {
        View view;
        s activity;
        super.onFragmentFocusChanged(z10);
        if (z10 && (view = getView()) != null && (activity = getActivity()) != null) {
            g0.M(activity, view, j1.starsBlack, true);
        }
    }

    public void onSaveInstanceState(@NotNull Bundle bundle) {
        boolean z10;
        AppCompatImageView appCompatImageView;
        c2 c2Var = this.O;
        boolean z11 = true;
        if (c2Var == null || (appCompatImageView = c2Var.f19315b) == null || appCompatImageView.getVisibility() != 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        bundle.putBoolean("BACK_BUTTON_VISIBILITY_SAVED_STATE", z10);
        if (getChildFragmentManager().A0().size() <= 0) {
            z11 = false;
        }
        bundle.putBoolean("WIZARD_FRAGMENT_ADDED_SAVED_STATE", z11);
        super.onSaveInstanceState(bundle);
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        boolean z10;
        String str;
        super.onViewCreated(view, bundle);
        int i10 = 0;
        if (bundle != null) {
            z10 = bundle.getBoolean("WIZARD_FRAGMENT_ADDED_SAVED_STATE", false);
        } else {
            z10 = false;
        }
        c2 c2Var = this.O;
        if (c2Var != null) {
            c2Var.f19315b.setOnClickListener(new b(this));
            AppCompatImageView appCompatImageView = c2Var.f19315b;
            boolean z11 = true;
            if (bundle == null || !bundle.getBoolean("BACK_BUTTON_VISIBILITY_SAVED_STATE", false)) {
                z11 = false;
            }
            if (!z11) {
                i10 = 4;
            }
            appCompatImageView.setVisibility(i10);
            c2Var.f19316c.setOnClickListener(new c(this));
        }
        if (!z10) {
            Bundle arguments = getArguments();
            if (arguments == null || (str = arguments.getString("ATTR_FIRST_PAYLOAD_KEY")) == null) {
                str = "pkr-wizard";
            }
            String str2 = str;
            s0 s10 = getChildFragmentManager().q().s(g1.f26658c, g1.f26659f);
            s10.b(m1.fragmentContainer, a.C0380a.b(a.Q, str2, (re.b) null, (String) null, 6, (Object) null));
            s10.i();
        }
    }

    public boolean shouldClose() {
        return true;
    }

    public void y0(@NotNull View view) {
        super.y0(view);
        com.pokerstars.casinog.views.d.K(view, w1.L(y7.e().h("pkr-search-wizard-main")));
    }

    /* access modifiers changed from: protected */
    @NotNull
    public t6 z0() {
        return new b(this);
    }
}
