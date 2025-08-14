package de;

import ae.g4;
import ae.h2;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.m;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.fragments.a8;
import com.pokerstars.casinog.fragments.yc;
import com.pokerstars.mf.MfLobbyServiceExt;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.a3;
import com.pokerstars.mf.deeplinks.amelco.MfSportsLobbyServiceDelegate;
import com.pokerstars.mf.deeplinks.isp.MfIspLobbyServiceDelegate;
import com.pokerstars.mf.deeplinks.pse.MfPseLobbyServiceDelegate;
import com.pokerstars.mf.f4;
import com.pokerstars.mf.y7;
import com.pokerstars.mf.z2;
import com.pokerstars.mpsrv.Authentication;
import com.pokerstars.mpsrv.UserInfo;
import he.g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;
import ld.f0;
import ld.k1;
import ld.m1;
import org.jetbrains.annotations.NotNull;
import sk.m;

public final class u0 extends Fragment implements a8 {
    @NotNull
    private final m I = o.a(f.f25116l);
    private Authentication.Listener K;
    /* access modifiers changed from: private */
    public nf.e L;
    private MfPseLobbyServiceDelegate O;
    private boolean P;
    private MfIspLobbyServiceDelegate Q;
    private MfSportsLobbyServiceDelegate R;
    private boolean S;
    /* access modifiers changed from: private */
    public h2 T;

    static final class a extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        public static final a f25111l = new a();

        a() {
            super(0);
        }

        @NotNull
        public final String invoke() {
            return "SportsLobbyFragment initialized";
        }
    }

    public static final class b extends MfPseLobbyServiceDelegate {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ u0 f25112a;

        b(u0 u0Var) {
            this.f25112a = u0Var;
        }

        public void a() {
            this.f25112a.P0();
        }
    }

    public static final class c extends MfIspLobbyServiceDelegate {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ u0 f25113a;

        c(u0 u0Var) {
            this.f25113a = u0Var;
        }

        public void a() {
            this.f25113a.Q0();
        }
    }

    public static final class d extends MfSportsLobbyServiceDelegate {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ u0 f25114a;

        d(u0 u0Var) {
            this.f25114a = u0Var;
        }

        public void a() {
            this.f25114a.Q0();
        }

        public void d() {
            if (this.f25114a.S0()) {
                u0 u0Var = this.f25114a;
                u0Var.a1(false, u0Var.M0());
            }
            nf.e B0 = this.f25114a.L;
            if (B0 != null) {
                B0.O();
            }
        }
    }

    public static final class e extends Authentication.Listener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ u0 f25115a;

        e(u0 u0Var) {
            this.f25115a = u0Var;
        }

        public void onLogout(long j10) {
            boolean z10;
            ConstraintLayout constraintLayout;
            g4 g4Var;
            g4 g4Var2;
            ConstraintLayout constraintLayout2;
            super.onLogout(j10);
            h2 A0 = this.f25115a.T;
            if (A0 == null || (g4Var2 = A0.f19608c) == null || (constraintLayout2 = g4Var2.f19582f) == null || constraintLayout2.getVisibility() != 8) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (z10 && MfRAMService.R1().q3()) {
                h2 A02 = this.f25115a.T;
                if (A02 == null || (g4Var = A02.f19608c) == null) {
                    constraintLayout = null;
                } else {
                    constraintLayout = g4Var.f19582f;
                }
                if (constraintLayout != null) {
                    constraintLayout.setVisibility(0);
                }
                u0 u0Var = this.f25115a;
                u0Var.Y0(u0Var.S0());
            }
        }

        public void onUserInfoUpdated(long j10, @NotNull UserInfo userInfo) {
            g4 g4Var;
            g4 g4Var2;
            super.onUserInfoUpdated(j10, userInfo);
            ConstraintLayout constraintLayout = null;
            if (MfRAMService.R1().q3()) {
                h2 A0 = this.f25115a.T;
                if (!(A0 == null || (g4Var2 = A0.f19608c) == null)) {
                    constraintLayout = g4Var2.f19582f;
                }
                if (constraintLayout != null) {
                    constraintLayout.setVisibility(0);
                    return;
                }
                return;
            }
            if (this.f25115a.isAdded() && this.f25115a.S0()) {
                u0 u0Var = this.f25115a;
                u0Var.Z0(u0Var.M0());
                f4.f31157e.a().z("mfprefs_exchange_tab_selected", false);
            }
            h2 A02 = this.f25115a.T;
            if (!(A02 == null || (g4Var = A02.f19608c) == null)) {
                constraintLayout = g4Var.f19582f;
            }
            if (constraintLayout != null) {
                constraintLayout.setVisibility(8);
            }
        }
    }

    static final class f extends t implements Function0<Drawable> {

        /* renamed from: l  reason: collision with root package name */
        public static final f f25116l = new f();

        f() {
            super(0);
        }

        public final Drawable invoke() {
            return d0.a.b(f0.y0(), k1.bg_exchange_switch_selected);
        }
    }

    private final int J0() {
        if (N0().has("sport_exchange_deselected_color")) {
            return com.pokerstars.casinog.views.d.f30691a.c0(N0().get("sport_exchange_deselected_color"));
        }
        return Color.parseColor("#CDCDCD");
    }

    private final int K0() {
        if (N0().has("sport_exchange_selected_color")) {
            return com.pokerstars.casinog.views.d.f30691a.c0(N0().get("sport_exchange_selected_color"));
        }
        return Color.parseColor("#FFFFFF");
    }

    private final Drawable L0() {
        return (Drawable) this.I.getValue();
    }

    /* access modifiers changed from: private */
    public final Fragment M0() {
        if (MfRAMService.R1().x3()) {
            return new he.d().z0(getTag());
        }
        a3 a3Var = a3.f30956a;
        a3.v(a3Var, a3Var, com.pokerstars.mf.f.LOBBIES, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, a.f25111l, 6, (Object) null);
        return yc.M1("", z2.r("TXTCLI_Sports", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), "sn.sports");
    }

    private final JsonObject N0() {
        return y7.f("sport_exchange_style");
    }

    /* access modifiers changed from: private */
    public final void P0() {
        this.P = true;
        if (S0() || !MfRAMService.R1().q3()) {
            this.P = false;
            nf.e eVar = this.L;
            if (eVar != null) {
                eVar.y();
            }
        } else if (getLifecycle().b().isAtLeast(m.b.RESUMED)) {
            this.P = false;
            a1(true, new g().z0(getTag()));
        } else {
            this.P = true;
        }
    }

    /* access modifiers changed from: private */
    public final void Q0() {
        if (!S0() || !MfRAMService.R1().q3()) {
            this.S = false;
            nf.e eVar = this.L;
            if (eVar != null) {
                eVar.y();
                return;
            }
            return;
        }
        this.S = true;
        if (getLifecycle().b().isAtLeast(m.b.RESUMED)) {
            this.S = false;
            a1(false, M0());
            return;
        }
        this.S = true;
    }

    private final void R0() {
        boolean z10;
        Fragment fragment;
        if (com.pokerstars.mf.k1.LOAD_LOBBIES_WHEN_PRESENTED.off() || MfLobbyServiceExt.f30774a.i("sports")) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if (MfRAMService.R1().q3() && S0()) {
                fragment = new g().z0(getTag());
            } else if (MfRAMService.R1().x3()) {
                fragment = new he.d().z0(getTag());
            } else {
                fragment = M0();
            }
            Z0(fragment);
        }
    }

    /* access modifiers changed from: private */
    public final boolean S0() {
        return f4.k(f4.f31157e.a(), "mfprefs_exchange_tab_selected", false, 2, (Object) null);
    }

    public static /* synthetic */ void U0(u0 u0Var, String str, yc.e eVar, Integer num, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            num = null;
        }
        u0Var.T0(str, eVar, num);
    }

    /* access modifiers changed from: private */
    public static final void V0(u0 u0Var, View view) {
        if (u0Var.S0()) {
            u0Var.a1(false, u0Var.M0());
            sd.a.g("toggle", "tap", "sports", 0, 8, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public static final void W0(u0 u0Var, View view) {
        if (!u0Var.S0()) {
            u0Var.a1(true, new g().z0(u0Var.getTag()));
            sd.a.g("toggle", "tap", "exchange", 0, 8, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public final void Y0(boolean z10) {
        g4 g4Var;
        h2 h2Var = this.T;
        if (h2Var != null && (g4Var = h2Var.f19608c) != null) {
            if (z10) {
                g4Var.f19581e.setBackground((Drawable) null);
                g4Var.f19584h.setTextColor(J0());
                g4Var.f19580d.setColorFilter(J0());
                g4Var.f19578b.setBackground(L0());
                g4Var.f19583g.setTextColor(K0());
                g4Var.f19579c.setColorFilter(K0());
                return;
            }
            g4Var.f19581e.setBackground(L0());
            g4Var.f19584h.setTextColor(K0());
            g4Var.f19580d.setColorFilter(K0());
            g4Var.f19578b.setBackground((Drawable) null);
            g4Var.f19583g.setTextColor(J0());
            g4Var.f19579c.setColorFilter(J0());
        }
    }

    /* access modifiers changed from: private */
    public final void Z0(Fragment fragment) {
        this.L = (nf.e) fragment;
        getChildFragmentManager().q().q(m1.base_pse_container, fragment).h((String) null).j();
    }

    /* access modifiers changed from: private */
    public final void a1(boolean z10, Fragment fragment) {
        Y0(z10);
        Z0(fragment);
        f4.f31157e.a().z("mfprefs_exchange_tab_selected", z10);
    }

    public final void O0(boolean z10) {
        if (z10) {
            P0();
        } else {
            Q0();
        }
    }

    public final void T0(@NotNull String str, @NotNull yc.e eVar, Integer num) {
        nf.e eVar2 = this.L;
        if (eVar2 instanceof yc) {
            if (num == null) {
                ((yc) eVar2).N1(str, eVar);
            } else {
                ((yc) eVar2).O1(str, eVar, num.intValue());
            }
        }
    }

    public final void X0() {
        if (!S0()) {
            Z0(M0());
        }
    }

    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        h2 c10 = h2.c(layoutInflater, viewGroup, false);
        this.T = c10;
        return c10.b();
    }

    public void onDestroyView() {
        MfPseLobbyServiceDelegate mfPseLobbyServiceDelegate = this.O;
        if (mfPseLobbyServiceDelegate != null) {
            mfPseLobbyServiceDelegate.c();
        }
        this.O = null;
        MfIspLobbyServiceDelegate mfIspLobbyServiceDelegate = this.Q;
        if (mfIspLobbyServiceDelegate != null) {
            mfIspLobbyServiceDelegate.c();
        }
        this.Q = null;
        MfSportsLobbyServiceDelegate mfSportsLobbyServiceDelegate = this.R;
        if (mfSportsLobbyServiceDelegate != null) {
            mfSportsLobbyServiceDelegate.c();
        }
        this.R = null;
        Authentication.Listener listener = this.K;
        if (listener != null) {
            listener.delete();
        }
        this.K = null;
        MfSportsLobbyServiceDelegate mfSportsLobbyServiceDelegate2 = this.R;
        if (mfSportsLobbyServiceDelegate2 != null) {
            mfSportsLobbyServiceDelegate2.c();
        }
        this.R = null;
        this.T = null;
        super.onDestroyView();
    }

    public void onResume() {
        g4 g4Var;
        g4 g4Var2;
        super.onResume();
        if (com.pokerstars.mf.k1.LOAD_LOBBIES_WHEN_PRESENTED.on()) {
            MfLobbyServiceExt mfLobbyServiceExt = MfLobbyServiceExt.f30774a;
            if (!mfLobbyServiceExt.i("sports")) {
                mfLobbyServiceExt.k("sports");
                R0();
            }
        }
        if (this.P && MfRAMService.R1().q3()) {
            this.P = false;
            if (!S0()) {
                a1(true, new g().z0(getTag()));
            } else {
                nf.e eVar = this.L;
                if (eVar != null) {
                    eVar.y();
                }
            }
        }
        if (this.S) {
            this.S = false;
            if (S0()) {
                a1(false, M0());
            } else {
                nf.e eVar2 = this.L;
                if (eVar2 != null) {
                    eVar2.y();
                }
            }
        }
        ConstraintLayout constraintLayout = null;
        if (MfRAMService.R1().q3()) {
            h2 h2Var = this.T;
            if (!(h2Var == null || (g4Var2 = h2Var.f19608c) == null)) {
                constraintLayout = g4Var2.f19582f;
            }
            if (constraintLayout != null) {
                constraintLayout.setVisibility(0);
                return;
            }
            return;
        }
        if (S0()) {
            Z0(M0());
            f4.f31157e.a().z("mfprefs_exchange_tab_selected", false);
        }
        h2 h2Var2 = this.T;
        if (!(h2Var2 == null || (g4Var = h2Var2.f19608c) == null)) {
            constraintLayout = g4Var.f19582f;
        }
        if (constraintLayout != null) {
            constraintLayout.setVisibility(8);
        }
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        int i10;
        super.onViewCreated(view, bundle);
        this.O = new b(this);
        this.Q = new c(this);
        this.R = new d(this);
        this.K = new e(this);
        R0();
        Y0(S0());
        h2 h2Var = this.T;
        if (h2Var != null) {
            h2Var.f19608c.f19581e.setOnClickListener(new s0(this));
            h2Var.f19608c.f19578b.setOnClickListener(new t0(this));
            ConstraintLayout constraintLayout = h2Var.f19608c.f19582f;
            if (MfRAMService.R1().q3()) {
                i10 = 0;
            } else {
                i10 = 8;
            }
            constraintLayout.setVisibility(i10);
        }
        com.pokerstars.casinog.views.d.K(view, N0());
    }

    public void v0() {
        Fragment fragment = (Fragment) z.j0(getChildFragmentManager().A0());
        if (fragment instanceof a8) {
            ((a8) fragment).v0();
        }
    }
}
