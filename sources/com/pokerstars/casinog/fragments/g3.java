package com.pokerstars.casinog.fragments;

import ag.t;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.s;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.gson.JsonElement;
import com.pokerstars.casinog.views.MfLinearLayoutManager;
import com.pokerstars.mf.MfCashierServiceDelegate;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.MfPreferencesDelegate;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.MfTableServiceDelegate;
import com.pokerstars.mf.a3;
import com.pokerstars.mf.d1;
import com.pokerstars.mf.poker.MfPokerSettingsDelegate;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.v1;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.w2;
import com.pokerstars.mf.y7;
import com.pokerstars.mf.z;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.FragmentDelegate;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mppoker.Lobby;
import com.pokerstars.mppoker.PKRTimeBankTriggerOption;
import com.pokerstars.mpsrv.Authorization;
import com.pokerstars.mpsrv.BalanceInfo;
import com.pokerstars.mpsrv.BalanceInfoEx;
import com.pokerstars.mpsrv.RefillPlayMoneyInfo;
import com.pokerstars.mpsrv.RefillPlayMoneyResult;
import java.math.BigInteger;
import java.util.List;
import ld.k1;
import ld.m1;
import ld.o1;
import le.a0;
import le.b0;
import nd.x;
import se.r0;
import we.g0;
import we.j;
import we.p1;

public class g3 extends r implements a8 {
    private String Z;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: a0  reason: collision with root package name */
    public String f24055a0;

    /* renamed from: f0  reason: collision with root package name */
    private boolean f24056f0;

    /* renamed from: g0  reason: collision with root package name */
    private boolean f24057g0 = true;

    /* renamed from: h0  reason: collision with root package name */
    private RecyclerView f24058h0;

    /* renamed from: i0  reason: collision with root package name */
    private ImageView f24059i0;

    /* renamed from: j0  reason: collision with root package name */
    private x f24060j0;

    /* renamed from: k0  reason: collision with root package name */
    private i f24061k0 = i.NONE;

    /* renamed from: l0  reason: collision with root package name */
    private long f24062l0 = 0;
    /* access modifiers changed from: private */

    /* renamed from: m0  reason: collision with root package name */
    public boolean f24063m0 = true;
    @Nullable

    /* renamed from: n0  reason: collision with root package name */
    private MfTableServiceDelegate f24064n0;
    @Nullable

    /* renamed from: o0  reason: collision with root package name */
    private MfPokerSettingsDelegate f24065o0;
    @Nullable

    /* renamed from: p0  reason: collision with root package name */
    private t6 f24066p0;
    @Nullable

    /* renamed from: q0  reason: collision with root package name */
    private w2 f24067q0;
    @Nullable

    /* renamed from: r0  reason: collision with root package name */
    private MfPreferencesDelegate f24068r0;
    @Nullable

    /* renamed from: s0  reason: collision with root package name */
    private MfCashierServiceDelegate f24069s0;
    @Nullable

    /* renamed from: t0  reason: collision with root package name */
    private Authorization.Listener f24070t0;

    class a extends MfLinearLayoutManager {
        a(Context context) {
            super(context);
        }

        public boolean supportsPredictiveItemAnimations() {
            return false;
        }
    }

    class b extends MfPreferencesDelegate {
        b() {
        }

        public void c(@NonNull String str) {
            if ("sn.odds".equals(g3.this.i0()) && str.equals("mfprefs_odds_visible")) {
                g3.this.u1();
            }
        }
    }

    class c extends MfCashierServiceDelegate {
        c() {
        }

        public void c(@NonNull BalanceInfoEx balanceInfoEx) {
            g3.this.u1();
        }

        public void d(@NonNull BalanceInfo balanceInfo) {
            g3.this.u1();
        }

        public void f(boolean z10) {
            g3.this.u1();
        }

        public void g(int i10, @NonNull String str, @NonNull String str2) {
            g3.this.u1();
        }

        public void h(int i10, @NonNull String str, @NonNull String str2) {
            g3.this.u1();
        }

        public void j(boolean z10) {
            g3.this.u1();
        }

        public void k(int i10, @NonNull String str, @NonNull String str2) {
            g3.this.u1();
        }

        public void l(@NonNull String str, @NonNull String str2) {
            g3.this.u1();
        }

        public void o(boolean z10) {
            g3.this.u1();
        }

        public void p(@NonNull BigInteger bigInteger, @NonNull String str, @NonNull String str2) {
            g3.this.u1();
        }

        public void r(@NonNull RefillPlayMoneyInfo refillPlayMoneyInfo) {
            g3.this.u1();
        }

        public void s(@NonNull RefillPlayMoneyResult refillPlayMoneyResult) {
            g3.this.u1();
        }
    }

    class d extends w2 {
        d() {
        }

        public void d() {
            g3.this.u1();
        }

        public void g(boolean z10) {
            g3.this.u1();
        }
    }

    class e extends t {
        e(Fragment fragment) {
            super(fragment);
        }

        public void D(int i10, int i11, boolean z10) {
            g3.this.u1();
        }

        public void W() {
            g3.this.u1();
        }

        public void c() {
            g3.this.i1();
        }

        public void k0() {
            g3.this.u1();
        }
    }

    class f extends MfPokerSettingsDelegate {
        f() {
        }

        public void f() {
            g3.this.u1();
        }

        public void g(@NonNull PKRTimeBankTriggerOption pKRTimeBankTriggerOption) {
            g3.this.u1();
        }
    }

    class g extends t6 {
        g() {
        }

        public void H(@NonNull String str) {
            g3.this.f24063m0 = true;
        }

        public void Y() {
            g3.this.u1();
        }
    }

    class h extends Authorization.Listener {
        h() {
        }

        public void onFeatureListChanged() {
            String str;
            if (v1.c("Loyalty_Mobile_MyRewards", false)) {
                str = "mystars_categorized";
            } else {
                str = "mystarsV2";
            }
            if (!str.equals(g3.this.f24055a0)) {
                g3.this.f24055a0 = str;
                g3.this.u1();
            }
            super.onFeatureListChanged();
        }
    }

    public enum i {
        GRA(k1.tag_gra_en),
        MGA(k1.tag_mga_en),
        NONE(-1);
        
        final int resource;

        private i(int i10) {
            this.resource = i10;
        }
    }

    private void g1() {
        if (this.f24068r0 == null) {
            this.f24068r0 = new b();
        }
        if (this.f24069s0 == null) {
            this.f24069s0 = new c();
        }
        if (this.f24067q0 == null) {
            this.f24067q0 = new d();
        }
        if (MfRAMService.R1().P4()) {
            if (this.f24064n0 == null) {
                this.f24064n0 = new e(this);
            }
            if (this.f24065o0 == null) {
                this.f24065o0 = new f();
                if (l1()) {
                    this.f24066p0 = new g();
                }
            }
            if (this.f24070t0 == null && l1()) {
                this.f24070t0 = new h();
            }
        }
    }

    private void h1() {
        w2 w2Var = this.f24067q0;
        if (w2Var != null) {
            w2Var.b();
            this.f24067q0 = null;
        }
        MfCashierServiceDelegate mfCashierServiceDelegate = this.f24069s0;
        if (mfCashierServiceDelegate != null) {
            mfCashierServiceDelegate.b();
            this.f24069s0 = null;
        }
        MfPreferencesDelegate mfPreferencesDelegate = this.f24068r0;
        if (mfPreferencesDelegate != null) {
            mfPreferencesDelegate.b();
            this.f24068r0 = null;
        }
        MfTableServiceDelegate mfTableServiceDelegate = this.f24064n0;
        if (mfTableServiceDelegate != null) {
            mfTableServiceDelegate.b();
            this.f24064n0 = null;
        }
        MfPokerSettingsDelegate mfPokerSettingsDelegate = this.f24065o0;
        if (mfPokerSettingsDelegate != null) {
            mfPokerSettingsDelegate.b();
            this.f24065o0 = null;
        }
        t6 t6Var = this.f24066p0;
        if (t6Var != null) {
            t6Var.b();
            this.f24066p0 = null;
        }
        Authorization.Listener listener = this.f24070t0;
        if (listener != null) {
            listener.delete();
            this.f24070t0 = null;
        }
    }

    /* access modifiers changed from: private */
    public void i1() {
        if (L0() || (g0.F() && com.pokerstars.mf.g3.u(this))) {
            a3.f30956a.t(this, com.pokerstars.mf.f.LOBBIES, new f3(this));
            com.pokerstars.mf.g3.f(this, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null);
        }
    }

    private boolean l1() {
        String str = this.f24055a0;
        if (str == null) {
            return false;
        }
        str.hashCode();
        if (str.equals("mystarsV2") || str.equals("mystars_categorized")) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String m1() {
        return "Mf - dismiss secondary screen, or in case of tablets the primary popup @ " + this;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String n1(String str) {
        return "Mf - gaiScreen Name not defined @ " + str;
    }

    @NonNull
    public static g3 p1(@NonNull String str, @NonNull String str2, boolean z10, @NonNull String str3, @NonNull i iVar) {
        return q1(str, str2, z10, str3, iVar, false, (String) null);
    }

    @NonNull
    public static g3 q1(@NonNull String str, @NonNull String str2, boolean z10, @NonNull String str3, @NonNull i iVar, boolean z11, @Nullable String str4) {
        g3 g3Var = new g3();
        Bundle bundle = new Bundle();
        bundle.putString("title_tag", str);
        bundle.putString("lobby_tag", str2);
        bundle.putBoolean("secondary", z10);
        bundle.putBoolean("show_regulatory_icons", z11);
        bundle.putString("target", str4);
        if (!p1.u(str3) && !str2.equalsIgnoreCase("gameBurger") && !str2.equalsIgnoreCase("mainBurger")) {
            a3.f30956a.P(g3.class, com.pokerstars.mf.f.LOBBIES, new e3(str2));
        }
        bundle.putString("gai_screen_name", str3);
        bundle.putString("display_flag", iVar.name());
        g3Var.setArguments(bundle);
        return g3Var;
    }

    /* access modifiers changed from: private */
    /* renamed from: r1 */
    public void o1(@NonNull String str) {
        int i10 = 0;
        while (i10 < this.f24060j0.getItemCount()) {
            a0 G = this.f24060j0.G(i10);
            if (G == null || !str.equals(w1.z(G.n(), "d"))) {
                i10++;
            } else {
                RecyclerView recyclerView = this.f24058h0;
                if (recyclerView != null) {
                    recyclerView.smoothScrollToPosition(i10);
                    return;
                }
                return;
            }
        }
    }

    private void s1() {
        if (l1() && System.currentTimeMillis() - ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS > this.f24062l0) {
            this.f24062l0 = System.currentTimeMillis();
            if (MfRAMService.R1().P4()) {
                Lobby.requestTournamentTickets();
            }
            if (MfRAMService.R1().x3() && v1.c("Visibility_MyStars_FreeBets", false)) {
                z.D();
            }
            t1();
        }
    }

    private void t1() {
        x xVar = this.f24060j0;
        if (xVar != null && this.f24063m0) {
            this.f24063m0 = false;
            xVar.notifyDataSetChanged();
        }
    }

    /* access modifiers changed from: private */
    public void u1() {
        ImageView imageView;
        if (!isResumed()) {
            this.f24057g0 = true;
        } else if (this.f24058h0 != null) {
            List<b0> S1 = MfLobbyService.n1().S1(this.f24055a0);
            x xVar = this.f24060j0;
            if (xVar == null) {
                Fragment parentFragment = getParentFragment();
                if (parentFragment == null) {
                    parentFragment = this;
                }
                x xVar2 = new x(S1, parentFragment);
                this.f24060j0 = xVar2;
                this.f24058h0.setAdapter(xVar2);
            } else {
                xVar.L(S1);
            }
            if (this.f24061k0 == i.NONE || (imageView = this.f24059i0) == null) {
                ImageView imageView2 = this.f24059i0;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                    return;
                }
                return;
            }
            imageView.setVisibility(0);
            this.f24059i0.setImageResource(this.f24061k0.resource);
        }
    }

    public void D0(@NonNull View view, @NonNull s sVar) {
        String str = this.f24055a0;
        if (str == null || !str.equalsIgnoreCase("gameBurger")) {
            super.D0(view, sVar);
        }
    }

    /* access modifiers changed from: protected */
    public boolean J0(@NonNull FragmentDelegate.DrawerType drawerType) {
        return isTabBarVisible();
    }

    /* access modifiers changed from: protected */
    public void K0(@Nullable View view) {
        if (this.f24056f0) {
            super.K0(view);
        }
    }

    /* access modifiers changed from: protected */
    public void N0() {
        super.N0();
        u1();
    }

    /* access modifiers changed from: protected */
    public void O0() {
        super.O0();
        u1();
    }

    /* access modifiers changed from: protected */
    public void P0() {
        super.P0();
        u1();
    }

    /* access modifiers changed from: protected */
    public void Q0(boolean z10) {
        super.Q0(z10);
        u1();
    }

    /* access modifiers changed from: protected */
    public void R0() {
        super.R0();
        u1();
    }

    /* access modifiers changed from: protected */
    public void S0() {
        super.S0();
        u1();
    }

    /* access modifiers changed from: protected */
    public void T0() {
        super.T0();
        u1();
        r0.n0().I1(MfRAMService.R1().X1() - 1);
    }

    /* access modifiers changed from: protected */
    public void U0() {
        K0(getView());
        u1();
    }

    @Nullable
    public List<View> getLeftButtons() {
        if (g0.F()) {
            return null;
        }
        return super.getLeftButtons();
    }

    @Nullable
    public String getTitleText() {
        String n10 = z2.n(this.Z);
        if (p1.u(n10)) {
            return n10;
        }
        return this.Z;
    }

    @NonNull
    public String i0() {
        String str;
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments.getString("gai_screen_name", "sn.gai.dontsend");
        }
        if (getParentFragment() != null) {
            str = getParentFragment().getClass().getName();
        } else {
            str = "";
        }
        d1.f(new IllegalArgumentException("Arguments bundle for LobbyScreenFragment is null, parent is ".concat(str)));
        return "sn.gai.dontsend";
    }

    public boolean isTabBarVisible() {
        return !L0();
    }

    public boolean j1() {
        if (this.f24055a0 == null) {
            return false;
        }
        String str = "sn." + this.f24055a0;
        str.hashCode();
        if (str.equals("sn.settings") || str.equals("sn.menu-responsible-gaming")) {
            return true;
        }
        return false;
    }

    public boolean k1() {
        if (this.f24055a0 == null) {
            return false;
        }
        return ("sn." + this.f24055a0).equals("sn.menu-login-security");
    }

    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (j.e(arguments) && arguments != null) {
            this.Z = arguments.getString("title_tag");
            this.f24055a0 = arguments.getString("lobby_tag");
            this.f24056f0 = arguments.getBoolean("show_regulatory_icons");
            this.f24061k0 = i.valueOf(arguments.getString("display_flag", i.NONE.name()));
        }
        if (getActivity() != null) {
            com.pokerstars.mf.t.u().m(getActivity());
        }
    }

    @NonNull
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View inflate = layoutInflater.inflate(o1.fragment_lobbyscreen_list, viewGroup, false);
        JsonElement h10 = y7.e().h("@lobby-screen-" + this.f24055a0 + "-style");
        if (!w1.D(h10)) {
            h10 = y7.e().h("lobby-screen-default-style");
        }
        com.pokerstars.casinog.views.d.K(inflate, w1.L(h10));
        K0(inflate);
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(m1.list);
        this.f24058h0 = recyclerView;
        recyclerView.setTag("list." + i0());
        this.f24059i0 = (ImageView) inflate.findViewById(m1.licenseFlag);
        RecyclerView recyclerView2 = this.f24058h0;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(new a(getActivity()));
        }
        this.f24060j0 = null;
        u1();
        MfRAMService.R1().R5();
        return inflate;
    }

    public void onDestroyView() {
        h1();
        super.onDestroyView();
    }

    public void onFragmentFocusChanged(boolean z10) {
        super.onFragmentFocusChanged(z10);
        if (z10) {
            s1();
        }
    }

    /* access modifiers changed from: protected */
    public void onLogout() {
        K0(getView());
        u1();
        i1();
    }

    public void onResume() {
        super.onResume();
        s1();
        if (this.f24057g0) {
            this.f24057g0 = false;
            u1();
        }
    }

    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        String string;
        Window window;
        super.onViewCreated(view, bundle);
        s activity = getActivity();
        if (!(activity == null || (window = activity.getWindow()) == null)) {
            window.setBackgroundDrawableResource(17301673);
        }
        Bundle arguments = getArguments();
        if (!(arguments == null || (string = arguments.getString("target")) == null)) {
            arguments.remove("target");
            this.f24058h0.postDelayed(new d3(this, string), (long) getResources().getInteger(17694721));
        }
        g1();
    }

    public boolean shouldClose() {
        return getParentFragment() != null || super.shouldClose();
    }

    public void v0() {
        RecyclerView recyclerView = this.f24058h0;
        if (recyclerView != null) {
            recyclerView.smoothScrollToPosition(0);
        }
    }
}
