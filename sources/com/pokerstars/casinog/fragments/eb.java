package com.pokerstars.casinog.fragments;

import ae.q0;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowInsets$Type;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.a1;
import com.pokerstars.mf.b2;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.g9;
import com.pokerstars.mf.k1;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y6;
import com.pokerstars.mf.y7;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.FragmentTagDelegate;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpsrv.Error;
import com.pokerstars.mpsrv.PYRWebTokenType;
import com.pokerstars.mpsrv.Translation;
import hf.i;
import hf.u0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import ld.o1;
import org.jetbrains.annotations.NotNull;
import sk.m;
import vf.f0;
import vf.q;
import we.g0;
import we.o0;

public final class eb extends e implements FragmentTagDelegate {
    @NotNull

    /* renamed from: k0  reason: collision with root package name */
    public static final b f23980k0 = new b((DefaultConstructorMarker) null);

    /* renamed from: g0  reason: collision with root package name */
    private q0 f23981g0;

    /* renamed from: h0  reason: collision with root package name */
    private final int f23982h0 = o1.fragment_category_poker;
    @NotNull

    /* renamed from: i0  reason: collision with root package name */
    private final a f23983i0 = ((a) w1.j(MfLobbyService.n1().H1(), a.class));

    /* renamed from: j0  reason: collision with root package name */
    private int f23984j0;

    public final class a {
        @SerializedName("promo_url")

        /* renamed from: a  reason: collision with root package name */
        private final String f23985a;

        public final String a() {
            return this.f23985a;
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final eb a() {
            eb ebVar = new eb();
            Bundle bundle = new Bundle();
            bundle.putString("ARG_TITLE", ebVar.g1());
            bundle.putBoolean("ARG_SHOW_IMAGE", true);
            ebVar.setArguments(bundle);
            return ebVar;
        }
    }

    public static final class c extends t6 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ eb f23986a;

        c(eb ebVar) {
            this.f23986a = ebVar;
        }

        public void J() {
            if (k1.RESET_TO_LOBBY_ON_LOGOUT.off()) {
                g3.h(this.f23986a, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null, 4, (Object) null);
            }
        }
    }

    public static final class d extends FragmentStateAdapter {
        @NotNull

        /* renamed from: o  reason: collision with root package name */
        private final m f23987o = o.a(a.f23989l);

        /* renamed from: p  reason: collision with root package name */
        final /* synthetic */ eb f23988p;

        static final class a extends t implements Function0<fe> {

            /* renamed from: l  reason: collision with root package name */
            public static final a f23989l = new a();

            /* renamed from: com.pokerstars.casinog.fragments.eb$d$a$a  reason: collision with other inner class name */
            public static final class C0343a implements a1 {

                /* renamed from: a  reason: collision with root package name */
                final /* synthetic */ fe f23990a;

                C0343a(fe feVar) {
                    this.f23990a = feVar;
                }

                public void a(Object obj, Object obj2, Error error) {
                    if (g9.o(error, obj2)) {
                        String valueOf = String.valueOf(obj2);
                        Bundle arguments = this.f23990a.getArguments();
                        if (arguments != null) {
                            arguments.putString(fe.f24025s0, valueOf);
                        }
                        fe feVar = this.f23990a;
                        feVar.f24034g0 = valueOf;
                        feVar.t1(valueOf);
                    }
                }
            }

            a() {
                super(0);
            }

            @NotNull
            /* renamed from: b */
            public final fe invoke() {
                fe a10 = w5.f24686z0.a("", Translation.translate("TXTCLI_Info"), "sn.progressive-plus-kick-off-info");
                String z10 = w1.z(MfLobbyService.n1().t0(), "ppp-info-resolver-tag");
                if (z10 != null) {
                    g9.n().z(z10, PYRWebTokenType.PYRT_None, true, new C0343a(a10));
                }
                return a10;
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(eb ebVar, FragmentManager fragmentManager, androidx.lifecycle.m mVar) {
            super(fragmentManager, mVar);
            this.f23988p = ebVar;
        }

        private final fe Y() {
            return (fe) this.f23987o.getValue();
        }

        @NotNull
        public Fragment G(int i10) {
            if (i10 == 0) {
                return new PokerProgressiveListFragment();
            }
            if (i10 != 1) {
                return Y();
            }
            if (this.f23988p.i1() || !g0.F()) {
                return new PokerProgressiveStatsFragment();
            }
            return Y();
        }

        public int getItemCount() {
            return (g0.F() ? 2 : 3) - (this.f23988p.i1() ? 1 : 0);
        }
    }

    /* access modifiers changed from: private */
    public final String g1() {
        return z2.r(f0.f40194a.g(), (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
    }

    private final int h1() {
        int i10;
        WindowInsets a10;
        if (this.f23984j0 <= 0) {
            int i11 = Build.VERSION.SDK_INT;
            if (i11 >= 30) {
                i10 = requireActivity().getWindowManager().getCurrentWindowMetrics().getWindowInsets().getInsetsIgnoringVisibility(WindowInsets$Type.statusBars()).top;
            } else if (i11 >= 23) {
                View view = getView();
                if (view == null || (a10 = view.getRootWindowInsets()) == null) {
                    i10 = 0;
                } else {
                    i10 = a10.getStableInsetTop();
                }
            } else {
                i10 = g0.e(ld.f0.y0(), 24.0f);
            }
            this.f23984j0 = i10;
        }
        return this.f23984j0;
    }

    /* access modifiers changed from: private */
    public final boolean i1() {
        return k1.KICK_OFF_INFO_BUTTON.on();
    }

    private final void j1() {
        d dVar = new d(this, getChildFragmentManager(), getViewLifecycleOwner().getLifecycle());
        q0 q0Var = this.f23981g0;
        if (q0Var != null) {
            q0Var.f20076j.setAdapter(dVar);
            if (dVar.getItemCount() > 1) {
                q0Var.f20074h.setVisibility(0);
                new TabLayoutMediator(q0Var.f20074h, q0Var.f20076j, new db(this)).attach();
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void k1(eb ebVar, TabLayout.Tab tab, int i10) {
        String str;
        if (i10 != 0) {
            String str2 = "TXTCLI_Info";
            if (i10 != 1) {
                str = Translation.translate(str2);
            } else {
                if (!g0.F()) {
                    str2 = "TXTCLI_Stats";
                }
                str = z2.r(str2, (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
            }
        } else if (g0.F()) {
            str = z2.r("TXTCLI_Games", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
        } else {
            str = ebVar.g1();
        }
        tab.setText((CharSequence) str);
    }

    @NotNull
    public static final eb l1() {
        return f23980k0.a();
    }

    /* access modifiers changed from: private */
    public static final void m1(eb ebVar, AppBarLayout appBarLayout, AppBarLayout appBarLayout2, int i10) {
        ViewPager2 viewPager2;
        q0 q0Var = ebVar.f23981g0;
        if (q0Var != null && (viewPager2 = q0Var.f20076j) != null) {
            ViewGroup.LayoutParams layoutParams = viewPager2.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = ((viewPager2.getResources().getDisplayMetrics().heightPixels - appBarLayout.getHeight()) - i10) - ebVar.h1();
            }
            viewPager2.requestLayout();
        }
    }

    public int K0() {
        return this.f23982h0;
    }

    public int L0(String str) {
        return o0.b();
    }

    /* access modifiers changed from: protected */
    public boolean M0() {
        return i1() && b2.w("poker-progressive");
    }

    /* access modifiers changed from: protected */
    public void X0() {
        String str;
        if (b2.h("withPPPKickOffPromoImages")) {
            str = "poker-progressive-kick-off";
        } else {
            str = "poker-progressive";
        }
        JsonObject K = u0.K("sn.poker-game-info", str, y6.b.PUSHED);
        String n22 = MfLobbyService.n1().n2();
        int m22 = MfLobbyService.n1().m2();
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("target", n22);
        jsonObject.addProperty("players", (Number) Integer.valueOf(m22));
        K.add("ngData", jsonObject);
        i.j().g((Fragment) null, K);
    }

    public String getUniqueCustomFragmentTag() {
        return "PokerProgressiveFragment";
    }

    @NotNull
    public String i0() {
        return "sn.poker-progressive";
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View onCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        this.f23981g0 = q0.a(onCreateView);
        return onCreateView;
    }

    public void onDestroy() {
        super.onDestroy();
        q.f40310c.o();
    }

    public void onDestroyView() {
        this.f23981g0 = null;
        super.onDestroyView();
    }

    public void onResume() {
        super.onResume();
        if (!MfRAMService.R1().B3()) {
            g3.h(this, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null, 4, (Object) null);
        }
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        q0 q0Var;
        AppBarLayout appBarLayout;
        ImageView imageView;
        super.onViewCreated(view, bundle);
        if (g0.F()) {
            q0 q0Var2 = this.f23981g0;
            if (q0Var2 != null) {
                imageView = q0Var2.f20071e;
            } else {
                imageView = null;
            }
            if (imageView != null) {
                imageView.setMaxHeight(g0.n().x / 4);
            }
        }
        String a10 = this.f23983i0.a();
        if (a10 != null) {
            N0(a10);
        }
        j1();
        if (!i1() && (q0Var = this.f23981g0) != null && (appBarLayout = q0Var.f20068b) != null) {
            appBarLayout.addOnOffsetChangedListener((AppBarLayout.OnOffsetChangedListener) new cb(this, appBarLayout));
        }
    }

    public boolean shouldClose() {
        return true;
    }

    public void y0(@NotNull View view) {
        super.y0(view);
        com.pokerstars.casinog.views.d.K(view, w1.L(y7.e().h("poker-category-style")));
    }

    /* access modifiers changed from: protected */
    @NotNull
    public t6 z0() {
        return new c(this);
    }
}
