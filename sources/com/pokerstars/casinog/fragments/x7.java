package com.pokerstars.casinog.fragments;

import ae.s1;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.s;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import ce.c0;
import com.google.android.material.R;
import com.google.android.material.bottomnavigation.BottomNavigationItemView;
import com.google.android.material.bottomnavigation.BottomNavigationMenuView;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.activities.GameRootActivity;
import com.pokerstars.casinog.fragments.c7;
import com.pokerstars.casinog.views.MfLinearLayoutManager;
import com.pokerstars.mf.MfAuthorizationServiceDelegate;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.b2;
import com.pokerstars.mf.c4;
import com.pokerstars.mf.f4;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.k1;
import com.pokerstars.mf.l1;
import com.pokerstars.mf.n1;
import com.pokerstars.mf.o8;
import com.pokerstars.mf.p8;
import com.pokerstars.mf.s9;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.v6;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.w2;
import com.pokerstars.mf.y6;
import com.pokerstars.mf.y7;
import com.pokerstars.mf.z;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.FragmentDelegate;
import com.pokerstars.mpbba.api.FragmentTagDelegate;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mppoker.GameManager;
import com.pokerstars.mppoker.HomeGamesProvider;
import com.pokerstars.mpsrv.Authentication;
import com.pokerstars.mpsrv.Error;
import com.pokerstars.mpsrv.PYRLoginAction;
import de.f0;
import de.h0;
import de.n0;
import de.o0;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import jf.a;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m0;
import ld.f1;
import ld.m1;
import le.a0;
import le.b0;
import le.n;
import nd.y;
import org.jetbrains.annotations.NotNull;
import pd.a;
import se.r0;
import tf.q;
import tf.r;
import vf.k0;
import we.e1;
import we.g0;
import we.i2;
import we.l;
import we.q0;
import we.x1;

public class x7 extends r implements BottomNavigationView.OnNavigationItemSelectedListener, k0.a, FragmentTagDelegate {
    @NotNull
    public static final b A0 = new b((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    public static WeakReference<x7> B0;
    /* access modifiers changed from: private */
    public static int C0;
    /* access modifiers changed from: private */
    @NotNull
    public static final l<Integer, String> D0 = new a();
    private Animation Z;

    /* renamed from: a0  reason: collision with root package name */
    private Animation f24710a0;

    /* renamed from: f0  reason: collision with root package name */
    private Animation f24711f0;

    /* renamed from: g0  reason: collision with root package name */
    private int f24712g0 = -1;

    /* renamed from: h0  reason: collision with root package name */
    private MfAuthorizationServiceDelegate f24713h0;

    /* renamed from: i0  reason: collision with root package name */
    private t6 f24714i0;

    /* renamed from: j0  reason: collision with root package name */
    private w2 f24715j0;

    /* renamed from: k0  reason: collision with root package name */
    private p8 f24716k0;
    @NotNull

    /* renamed from: l0  reason: collision with root package name */
    private WeakReference<FragmentDelegate> f24717l0 = new WeakReference<>((Object) null);

    /* renamed from: m0  reason: collision with root package name */
    private Authentication.Listener f24718m0;

    /* renamed from: n0  reason: collision with root package name */
    private s9 f24719n0;
    /* access modifiers changed from: private */

    /* renamed from: o0  reason: collision with root package name */
    public boolean f24720o0;

    /* renamed from: p0  reason: collision with root package name */
    private s1 f24721p0;

    /* renamed from: q0  reason: collision with root package name */
    private int f24722q0 = m1.timerOverlay;

    /* renamed from: r0  reason: collision with root package name */
    private int f24723r0 = m1.warningMessageOverlay;
    @NotNull

    /* renamed from: s0  reason: collision with root package name */
    private ViewPager2.i f24724s0 = new f(this);

    /* renamed from: t0  reason: collision with root package name */
    private int f24725t0;

    /* renamed from: u0  reason: collision with root package name */
    private boolean f24726u0;

    /* renamed from: v0  reason: collision with root package name */
    private boolean f24727v0;

    /* renamed from: w0  reason: collision with root package name */
    private final int f24728w0 = 7;

    /* renamed from: x0  reason: collision with root package name */
    private long f24729x0;
    /* access modifiers changed from: private */

    /* renamed from: y0  reason: collision with root package name */
    public boolean f24730y0 = true;

    /* renamed from: z0  reason: collision with root package name */
    private Runnable f24731z0;

    public static final class a extends l<Integer, String> {
        a() {
            String str;
            c(0, "sn.poker");
            c(1, "sn.poker-cash");
            c(2, "sn.poker-sng");
            c(3, "sn.poker-mtt");
            c(4, "sn.poker-launcher");
            c(5, "sn.poker.menu");
            if (q.f39874p0.c().C0()) {
                str = "sn.social-casino";
            } else {
                str = "sn.casino";
            }
            c(6, str);
            c(15, "sn.casino.lobbybar");
            c(7, "sn.mystars");
            c(8, "sn.sports");
            c(11, "sn.account");
            c(12, "sn.casinoraces");
            c(13, "sn.poker");
            c(14, "sn.livedealer");
            c(9, "sn.sports-a.z");
            c(10, "sn.sports-your.bets");
            c(16, "sn.promo.rewards");
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String a() {
            switch (b()) {
                case 5:
                case 13:
                    return "POKER_TAB";
                case 6:
                case 12:
                case 14:
                case 15:
                    return "CASINO_TAB";
                case 8:
                case 9:
                case 10:
                    return "SPORTS_TAB";
                default:
                    return "OTHER_TAB";
            }
        }

        public final int b() {
            return x7.C0;
        }

        @NotNull
        public final synchronized x7 c() {
            x7 x7Var;
            x7 x7Var2;
            WeakReference a12 = x7.B0;
            if (a12 != null) {
                x7Var = (x7) a12.get();
            } else {
                x7Var = null;
            }
            if (x7Var == null) {
                if (k1.NEW_LAYOUT.on()) {
                    x7Var2 = new m3();
                } else if (k1.DYNAMIC_TAB_BAR.on()) {
                    x7Var2 = new u7();
                } else {
                    x7Var2 = new x7();
                }
                x7.B0 = new WeakReference(x7Var);
            }
            return x7Var;
        }

        @NotNull
        public final l<Integer, String> d() {
            return x7.D0;
        }

        public final boolean e() {
            return Intrinsics.a("MfLobbyMainFragment", g3.o());
        }

        public final boolean f() {
            boolean z10;
            if (k1.FORCED_SHOW_RM_BALANCE.on()) {
                String a10 = a();
                if (Intrinsics.a(a10, "CASINO_TAB")) {
                    z10 = true;
                } else {
                    z10 = Intrinsics.a(a10, "SPORTS_TAB");
                }
                if (z10) {
                    return q.f39874p0.c() instanceof r;
                }
                if (!l1.i() || !MfRAMService.R1().P3()) {
                    return false;
                }
            } else if (!l1.i() || !MfRAMService.R1().P3()) {
                return false;
            }
            return true;
        }

        public final boolean g() {
            x7 x7Var;
            WeakReference a12 = x7.B0;
            if (a12 == null || (x7Var = (x7) a12.get()) == null) {
                return false;
            }
            return x7Var.isAdded();
        }

        public final boolean h() {
            x7 x7Var;
            WeakReference a12 = x7.B0;
            if (a12 == null || (x7Var = (x7) a12.get()) == null || !x7Var.isVisible() || x7Var.isRemoving()) {
                return false;
            }
            return true;
        }

        public final void i(int i10) {
            boolean z10;
            if (b() != i10) {
                z10 = true;
            } else {
                z10 = false;
            }
            x7.C0 = i10;
            if (z10 && k1.FORCED_SHOW_RM_BALANCE.on() && MfRAMService.R1().B3()) {
                MfLobbyService.n1().O2();
            }
        }
    }

    public static final class c extends y {

        /* renamed from: q  reason: collision with root package name */
        final /* synthetic */ x7 f24732q;

        /* renamed from: r  reason: collision with root package name */
        final /* synthetic */ s1 f24733r;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(x7 x7Var, s1 s1Var) {
            super(x7Var);
            this.f24732q = x7Var;
            this.f24733r = s1Var;
        }

        public boolean F(long j10) {
            int i10;
            int size = this.f24733r.f20163b.getMenu().size();
            for (int i11 = 0; i11 < size; i11++) {
                x7 x7Var = this.f24732q;
                MenuItem w12 = x7Var.w1(i11);
                if (w12 != null) {
                    i10 = w12.getItemId();
                } else {
                    i10 = -1;
                }
                if (j10 == ((long) x7Var.B1(i10).hashCode())) {
                    return true;
                }
            }
            return false;
        }

        @NotNull
        public Fragment G(int i10) {
            int i11;
            x7 x7Var = this.f24732q;
            MenuItem w12 = x7Var.w1(i10);
            if (w12 != null) {
                i11 = w12.getItemId();
            } else {
                i11 = -1;
            }
            return h0.f25008a.a(x7Var.B1(i11));
        }

        public int getItemCount() {
            int i10;
            if (this.f24733r.f20163b.findViewById(4) != null) {
                i10 = 1;
            } else {
                i10 = 0;
            }
            return this.f24733r.f20163b.getMenu().size() - i10;
        }

        public long getItemId(int i10) {
            x7 x7Var = this.f24732q;
            MenuItem w12 = x7Var.w1(i10);
            return (long) x7Var.B1(w12 != null ? w12.getItemId() : -1).hashCode();
        }
    }

    public static final class d implements a.e {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ s1 f24734a;

        d(s1 s1Var) {
            this.f24734a = s1Var;
        }

        public void a(int i10) {
            k0.e0(i10, false, 2, (Object) null);
            RecyclerView.h adapter = this.f24734a.f20174m.getAdapter();
            if (adapter != null) {
                adapter.notifyDataSetChanged();
            }
            c7.a aVar = c7.f23898j0;
            if (!aVar.b()) {
                g3.E(aVar.d(Integer.valueOf(i10)), GameRootActivity.class, Navigator.AnimationType.DEFAULT, (Navigator.OnCompletedListener) null);
            }
        }
    }

    public static final class e implements s9 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ x7 f24735a;

        e(x7 x7Var) {
            this.f24735a = x7Var;
        }

        public void c0() {
            this.f24735a.f24720o0 = true;
        }
    }

    public static final class f extends ViewPager2.i {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ x7 f24736a;

        f(x7 x7Var) {
            this.f24736a = x7Var;
        }

        public void onPageSelected(int i10) {
            ViewPager2 viewPager2;
            Long l10;
            s1 m12 = this.f24736a.m1();
            if (m12 != null && (viewPager2 = m12.f20170i) != null) {
                x7 x7Var = this.f24736a;
                FragmentManager childFragmentManager = x7Var.getChildFragmentManager();
                RecyclerView.h adapter = viewPager2.getAdapter();
                String str = null;
                if (adapter != null) {
                    l10 = Long.valueOf(adapter.getItemId(viewPager2.getCurrentItem()));
                } else {
                    l10 = null;
                }
                Fragment n02 = childFragmentManager.n0("f" + l10);
                FragmentDelegate fragmentDelegate = x7Var.o1().get();
                if ((n02 instanceof FragmentDelegate) && !Intrinsics.a(n02, fragmentDelegate)) {
                    if (fragmentDelegate != null) {
                        fragmentDelegate.onFragmentFocusChanged(false);
                    }
                    ((FragmentDelegate) n02).onFragmentFocusChanged(true);
                    if (n02 instanceof q) {
                        str = ((q) n02).i0();
                    }
                    if (str != null) {
                        sd.a.h(str);
                        if (!x7Var.f24730y0) {
                            sd.c.f28159a.C(str);
                        } else {
                            x7Var.f24730y0 = false;
                        }
                    }
                    x7Var.R1(new WeakReference(n02));
                }
            }
        }
    }

    public static final class g extends MfAuthorizationServiceDelegate {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ x7 f24737a;

        g(x7 x7Var) {
            this.f24737a = x7Var;
        }

        public void c() {
            this.f24737a.d2();
            this.f24737a.j1();
        }
    }

    public static final class h extends Authentication.Listener {

        public static final class a implements Navigator.OnCompletedListener {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ boolean f24738a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ m0<n1> f24739b;

            a(boolean z10, m0<n1> m0Var) {
                this.f24738a = z10;
                this.f24739b = m0Var;
            }

            public void onCompleted(@NotNull Navigator.ActionResult actionResult) {
                n1 n1Var;
                if (this.f24738a && (n1Var = (n1) this.f24739b.f39149a) != null) {
                    r0.y1(n1Var);
                }
            }
        }

        public static final class b implements Navigator.OnCompletedListener {
            b() {
            }

            public void onCompleted(@NotNull Navigator.ActionResult actionResult) {
                Authentication.resumeLogout();
            }
        }

        h() {
        }

        /* JADX WARNING: Code restructure failed: missing block: B:8:0x0018, code lost:
            if (r0 != null) goto L_0x001c;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void onSessionStatus(long r12, com.pokerstars.mpsrv.PYRRequestTrigger r14, @org.jetbrains.annotations.NotNull com.pokerstars.mpsrv.SessionStatus r15) {
            /*
                r11 = this;
                com.pokerstars.mpsrv.PYRRequestTrigger r0 = com.pokerstars.mpsrv.PYRRequestTrigger.PYRRTR_OnLogin
                r1 = 1
                r2 = 0
                if (r14 != r0) goto L_0x004f
                boolean r0 = se.r0.q0()
                if (r0 != 0) goto L_0x001b
                se.r0 r0 = se.r0.n0()
                if (r0 == 0) goto L_0x0017
                com.pokerstars.mf.n1 r0 = r0.w0()
                goto L_0x0018
            L_0x0017:
                r0 = r2
            L_0x0018:
                if (r0 == 0) goto L_0x001b
                goto L_0x001c
            L_0x001b:
                r1 = 0
            L_0x001c:
                kotlin.jvm.internal.m0 r0 = new kotlin.jvm.internal.m0
                r0.<init>()
                if (r1 == 0) goto L_0x0039
                se.r0 r3 = se.r0.n0()
                if (r3 == 0) goto L_0x002d
                com.pokerstars.mf.n1 r2 = r3.w0()
            L_0x002d:
                r0.f39149a = r2
                if (r2 != 0) goto L_0x0032
                goto L_0x0039
            L_0x0032:
                long r3 = java.lang.System.currentTimeMillis()
                r2.d(r3)
            L_0x0039:
                com.pokerstars.casinog.fragments.ac$a r5 = com.pokerstars.casinog.fragments.ac.S
                r8 = 0
                r9 = 4
                r10 = 0
                r6 = r15
                r7 = r14
                com.pokerstars.casinog.fragments.ac r2 = com.pokerstars.casinog.fragments.ac.a.b(r5, r6, r7, r8, r9, r10)
                com.pokerstars.mpbba.api.Navigator$AnimationType r3 = com.pokerstars.mpbba.api.Navigator.AnimationType.FADE_IN_OUT
                com.pokerstars.casinog.fragments.x7$h$a r4 = new com.pokerstars.casinog.fragments.x7$h$a
                r4.<init>(r1, r0)
                com.pokerstars.mf.g3.F(r2, r3, r4)
                goto L_0x0080
            L_0x004f:
                com.pokerstars.mpsrv.PYRRequestTrigger r0 = com.pokerstars.mpsrv.PYRRequestTrigger.PYRRTR_OnLogout
                if (r14 != r0) goto L_0x0069
                com.pokerstars.casinog.fragments.ac$a r3 = com.pokerstars.casinog.fragments.ac.S
                r6 = 0
                r7 = 4
                r8 = 0
                r4 = r15
                r5 = r14
                com.pokerstars.casinog.fragments.ac r0 = com.pokerstars.casinog.fragments.ac.a.b(r3, r4, r5, r6, r7, r8)
                com.pokerstars.mpbba.api.Navigator$AnimationType r1 = com.pokerstars.mpbba.api.Navigator.AnimationType.FADE_IN_OUT
                com.pokerstars.casinog.fragments.x7$h$b r2 = new com.pokerstars.casinog.fragments.x7$h$b
                r2.<init>()
                com.pokerstars.mf.g3.F(r0, r1, r2)
                goto L_0x0080
            L_0x0069:
                com.pokerstars.mpsrv.PYRRequestTrigger r0 = com.pokerstars.mpsrv.PYRRequestTrigger.PYRRTR_Explicit
                if (r14 != r0) goto L_0x0080
                com.pokerstars.casinog.fragments.c7$a r0 = com.pokerstars.casinog.fragments.c7.f23898j0
                boolean r0 = r0.b()
                if (r0 != 0) goto L_0x0080
                com.pokerstars.casinog.fragments.ac$a r0 = com.pokerstars.casinog.fragments.ac.S
                com.pokerstars.casinog.fragments.ac r0 = r0.a(r15, r14, r1)
                com.pokerstars.mpbba.api.Navigator$AnimationType r1 = com.pokerstars.mpbba.api.Navigator.AnimationType.FADE_IN_OUT
                com.pokerstars.mf.g3.F(r0, r1, r2)
            L_0x0080:
                super.onSessionStatus(r12, r14, r15)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.casinog.fragments.x7.h.onSessionStatus(long, com.pokerstars.mpsrv.PYRRequestTrigger, com.pokerstars.mpsrv.SessionStatus):void");
        }
    }

    public static final class i extends w2 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ x7 f24740a;

        i(x7 x7Var) {
            this.f24740a = x7Var;
        }

        public void g(boolean z10) {
            if (!z10) {
                this.f24740a.d2();
            }
            if (k1.CASINO_DISABLED.on()) {
                this.f24740a.O1();
            }
        }

        public void j() {
            if (Intrinsics.a(this.f24740a, g3.r()) && e1.f28649a.a()) {
                new c0(le.h0.f26881f.a()).U0();
            }
        }
    }

    public static final class j extends p8 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ x7 f24741a;

        j(x7 x7Var) {
            this.f24741a = x7Var;
        }

        public void c() {
            x7 x7Var = this.f24741a;
            x7Var.K0(x7Var.getView());
        }
    }

    public static final class k extends t6 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ x7 f24742a;

        k(x7 x7Var) {
            this.f24742a = x7Var;
        }

        /* access modifiers changed from: private */
        public static final void f0(x7 x7Var, BottomNavigationView bottomNavigationView) {
            if (x7Var.getView() != null) {
                bottomNavigationView.setSelectedItemId(bottomNavigationView.getMenu().getItem(0).getItemId());
            }
        }

        /* access modifiers changed from: private */
        public static final void g0(x7 x7Var, BottomNavigationView bottomNavigationView, int i10) {
            if (x7Var.getView() != null) {
                bottomNavigationView.setSelectedItemId(i10);
            }
        }

        public void H(@NotNull String str) {
            this.f24742a.G1();
            this.f24742a.d2();
            this.f24742a.F1();
        }

        public void I() {
            this.f24742a.T1(-1);
        }

        public void J() {
            BottomNavigationView bottomNavigationView;
            this.f24742a.G1();
            s1 m12 = this.f24742a.m1();
            if (m12 != null && (bottomNavigationView = m12.f20163b) != null) {
                bottomNavigationView.postDelayed(new z7(this.f24742a, bottomNavigationView), 400);
            }
        }

        public void U(int i10) {
            this.f24742a.a2(i10);
        }

        public void Z() {
            BottomNavigationView bottomNavigationView;
            if (-1 != this.f24742a.u1()) {
                int u12 = this.f24742a.u1();
                this.f24742a.T1(-1);
                s1 m12 = this.f24742a.m1();
                if (m12 != null && (bottomNavigationView = m12.f20163b) != null) {
                    bottomNavigationView.postDelayed(new y7(this.f24742a, bottomNavigationView, u12), 400);
                }
            }
        }

        public void b0(@NotNull Error error, @NotNull PYRLoginAction pYRLoginAction, @NotNull String str) {
            if (pYRLoginAction != PYRLoginAction.PYRLA_RequestPin && pYRLoginAction != PYRLoginAction.PYRLA_RequestPinTemp && pYRLoginAction != PYRLoginAction.PYRLA_RequestRSA && pYRLoginAction != PYRLoginAction.PYRLA_RequestRevalidation && pYRLoginAction != PYRLoginAction.PYRLA_RequestDateOfBirth) {
                this.f24742a.T1(-1);
            }
        }
    }

    /* access modifiers changed from: private */
    public final void F1() {
        HomeGamesProvider f10;
        if (MfRAMService.R1().P4() && (f10 = vf.e.f(vf.e.f40132a, (vf.c) null, 1, (Object) null)) != null) {
            f10.requestUserClubs();
        }
    }

    private final void I1() {
        View view;
        TextView textView;
        q.a aVar = q.f39874p0;
        if (aVar.c().T() && (view = getView()) != null && (textView = (TextView) view.findViewById(this.f24723r0)) != null) {
            textView.setVisibility(0);
            String V = aVar.c().V();
            if (V != null) {
                textView.setText(z2.r(V, (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            }
        }
    }

    public static final boolean J1() {
        return A0.g();
    }

    public static final boolean K1() {
        return A0.h();
    }

    /* access modifiers changed from: private */
    public final void O1() {
        ViewPager2 viewPager2;
        int i10;
        s1 s1Var = this.f24721p0;
        if (s1Var != null && (viewPager2 = s1Var.f20170i) != null) {
            int currentItem = viewPager2.getCurrentItem();
            RecyclerView.h adapter = viewPager2.getAdapter();
            if (adapter != null) {
                i10 = adapter.getItemCount();
            } else {
                i10 = 1;
            }
            if (currentItem < i10) {
                if (currentItem == 0) {
                    viewPager2.j(1, false);
                } else {
                    viewPager2.j(0, false);
                }
                viewPager2.j(currentItem, false);
            }
        }
    }

    private final void P1(long j10) {
        boolean z10;
        boolean z11;
        boolean z12;
        gf.l m10 = ff.a.f38392a.a().m();
        if (m10 != null && m10.a()) {
            boolean z13 = false;
            if (j10 <= 0 || !MfRAMService.R1().B3()) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (z10) {
                long realMoneyBalance = z.f31853c.o().getRealMoneyBalance();
                double d10 = ((double) realMoneyBalance) / ((double) j10);
                if (d10 > 1.0d) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (z11) {
                    if ((realMoneyBalance - j10) / ((long) 100) >= MfLobbyService.n1().L1()) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (!z12) {
                        if ((d10 - ((double) 1)) * ((double) 100) >= ((double) MfLobbyService.n1().J1())) {
                            z13 = true;
                        }
                        z12 = z13;
                    }
                    if (z12) {
                        m10.c(getContext(), getActivity());
                    }
                }
            }
            this.f24729x0 = 0;
        }
    }

    private final void Y1() {
        this.f24714i0 = new k(this);
    }

    /* access modifiers changed from: private */
    public static final void c2(m0 m0Var, BottomNavigationView bottomNavigationView) {
        Integer num = (Integer) m0Var.f39149a;
        if (num != null) {
            bottomNavigationView.setSelectedItemId(num.intValue());
        }
        bottomNavigationView.invalidate();
    }

    private final f0 n1() {
        T t10;
        Iterator<T> it = getChildFragmentManager().A0().iterator();
        while (true) {
            if (!it.hasNext()) {
                t10 = null;
                break;
            }
            t10 = it.next();
            if (((Fragment) t10) instanceof f0) {
                break;
            }
        }
        Fragment fragment = (Fragment) t10;
        if (fragment instanceof f0) {
            return (f0) fragment;
        }
        return null;
    }

    @NotNull
    public static final synchronized x7 p1() {
        x7 c10;
        synchronized (x7.class) {
            c10 = A0.c();
        }
        return c10;
    }

    private final String q1() {
        ViewPager2 viewPager2;
        FragmentStateAdapter fragmentStateAdapter;
        s1 s1Var = this.f24721p0;
        if (!(s1Var == null || (viewPager2 = s1Var.f20170i) == null)) {
            RecyclerView.h adapter = viewPager2.getAdapter();
            if (adapter instanceof FragmentStateAdapter) {
                fragmentStateAdapter = (FragmentStateAdapter) adapter;
            } else {
                fragmentStateAdapter = null;
            }
            if (fragmentStateAdapter != null) {
                Fragment n02 = getChildFragmentManager().n0("f" + fragmentStateAdapter.getItemId(viewPager2.getCurrentItem()));
                if (n02 == null) {
                    n02 = fragmentStateAdapter.G(viewPager2.getCurrentItem());
                }
                if (n02 instanceof o0) {
                    return ((o0) n02).F1();
                }
            }
        }
        return null;
    }

    public final int A1() {
        return this.f24725t0;
    }

    @NotNull
    public final String B1(int i10) {
        String a10 = D0.a(Integer.valueOf(i10));
        return a10 == null ? "" : a10;
    }

    public void C(int i10, @NotNull vf.b bVar, boolean z10) {
        RecyclerView recyclerView;
        FrameLayout frameLayout;
        s1 s1Var = this.f24721p0;
        if (s1Var != null && (recyclerView = s1Var.f20174m) != null) {
            RecyclerView.h adapter = recyclerView.getAdapter();
            if (adapter != null) {
                adapter.notifyDataSetChanged();
            }
            if (z10) {
                s1 s1Var2 = this.f24721p0;
                if (s1Var2 != null) {
                    frameLayout = s1Var2.f20173l;
                } else {
                    frameLayout = null;
                }
                if (frameLayout != null) {
                    frameLayout.setVisibility(8);
                }
            }
        }
    }

    public final boolean C1() {
        return this.f24727v0;
    }

    public void D(int i10, int i11, boolean z10) {
        k0.a.C0702a.o(this, i10, i11, z10);
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x003e A[ORIG_RETURN, RETURN, SYNTHETIC] */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String D1() {
        /*
            r3 = this;
            java.lang.String r0 = r3.q1()
            if (r0 == 0) goto L_0x003e
            int r1 = r0.hashCode()
            r2 = 197672966(0xbc84006, float:7.713353E-32)
            if (r1 == r2) goto L_0x0032
            r2 = 197678533(0xbc855c5, float:7.716625E-32)
            if (r1 == r2) goto L_0x0026
            r2 = 1832578554(0x6d3aedfa, float:3.6157442E27)
            if (r1 == r2) goto L_0x001a
            goto L_0x003e
        L_0x001a:
            java.lang.String r1 = "sn.poker-cash"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0023
            goto L_0x003e
        L_0x0023:
            java.lang.String r0 = "sn.wizard-cash-games"
            goto L_0x0040
        L_0x0026:
            java.lang.String r1 = "sn.poker-sng"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x002f
            goto L_0x003e
        L_0x002f:
            java.lang.String r0 = "sn.wizard-sit-n-go"
            goto L_0x0040
        L_0x0032:
            java.lang.String r1 = "sn.poker-mtt"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x003b
            goto L_0x003e
        L_0x003b:
            java.lang.String r0 = "sn.branded.lobby/search-mtt"
            goto L_0x0040
        L_0x003e:
            java.lang.String r0 = "sn.wizard"
        L_0x0040:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.casinog.fragments.x7.D1():java.lang.String");
    }

    public final boolean E1() {
        return vf.q.f40310c.x() || (k0.A().isEmpty() ^ true);
    }

    public void G() {
        k0.a.C0702a.b(this);
    }

    public final void G1() {
        TextView textView;
        int i10;
        if (q.f39874p0.c().Q()) {
            Runnable runnable = this.f24731z0;
            if (runnable != null) {
                xf.d.g().removeCallbacks(runnable);
            }
            this.f24731z0 = null;
            View view = getView();
            if (view != null && (textView = (TextView) view.findViewById(this.f24722q0)) != null) {
                if (xf.d.t() || xf.d.u() || xf.d.s()) {
                    Handler g10 = xf.d.g();
                    xf.e eVar = new xf.e(textView);
                    this.f24731z0 = eVar;
                    Unit unit = Unit.f39065a;
                    g10.post(eVar);
                    i10 = 0;
                } else {
                    i10 = 8;
                }
                textView.setVisibility(i10);
            }
        }
    }

    public void H1() {
        s1 s1Var = this.f24721p0;
        if (s1Var != null) {
            ViewPager2 viewPager2 = s1Var.f20170i;
            viewPager2.setUserInputEnabled(false);
            viewPager2.setAdapter(new c(this, s1Var));
            int i10 = this.f24728w0;
            if (i10 <= 0) {
                i10 = -1;
            }
            viewPager2.setOffscreenPageLimit(i10);
            viewPager2.g(this.f24724s0);
        }
    }

    public void J(long j10) {
        k0.a.C0702a.g(this, j10);
    }

    /* access modifiers changed from: protected */
    public boolean J0(@NotNull FragmentDelegate.DrawerType drawerType) {
        return l1.h();
    }

    public void K(long j10) {
        k0.a.C0702a.j(this, j10);
    }

    public void L() {
        k0.a.C0702a.p(this);
    }

    public final boolean L1() {
        int i10 = C0;
        return i10 == 5 || i10 == 6 || i10 == 14 || i10 == 15;
    }

    public final void M1() {
        y6.l("sn.mystars", y6.b.PUSHED, StyleConstants.StyleNames.PLATFORM_SCREEN_BIG_DIALOG_STYLE);
        this.f24726u0 = true;
    }

    public final void N1() {
        y6.l("sn.social-casino", y6.b.DIALOG, "@platform-social-casino-style");
        this.f24727v0 = true;
    }

    public void Q1(@NotNull String str) {
        BottomNavigationView bottomNavigationView;
        Integer b10 = D0.b(str);
        if (b10 != null) {
            s1 s1Var = this.f24721p0;
            if (s1Var != null) {
                bottomNavigationView = s1Var.f20163b;
            } else {
                bottomNavigationView = null;
            }
            if (bottomNavigationView != null) {
                bottomNavigationView.setSelectedItemId(b10.intValue());
            }
        }
    }

    public final void R1(@NotNull WeakReference<FragmentDelegate> weakReference) {
        this.f24717l0 = weakReference;
    }

    public void S() {
        k0.a.C0702a.n(this);
    }

    public void S1() {
        this.f24713h0 = new g(this);
        if (q.f39874p0.c().y()) {
            this.f24718m0 = new h();
        }
        this.f24715j0 = new i(this);
        this.f24716k0 = new j(this);
        if (k1.DYNAMIC_TAB_BAR.off()) {
            Y1();
        }
        if (k1.UNI_CLIENT.on() && !q0.d()) {
            o8.H();
        }
    }

    public void T(long j10, @NotNull GameManager.Message message) {
        k0.a.C0702a.y(this, j10, message);
    }

    public final void T1(int i10) {
        this.f24712g0 = i10;
    }

    /* access modifiers changed from: protected */
    public void U0() {
        this.f24729x0 = 0;
        K0(getView());
        if (k1.NPS.on()) {
            e1.f28649a.n();
        }
    }

    public final void U1(boolean z10) {
        this.f24726u0 = z10;
    }

    public void V(int i10) {
        k0.a.C0702a.v(this, i10);
    }

    public final void V1(int i10) {
        this.f24725t0 = i10;
    }

    public void W() {
        k0.a.C0702a.t(this);
    }

    public final void W1(t6 t6Var) {
        this.f24714i0 = t6Var;
    }

    public void X() {
        if (this.f24729x0 == 0) {
            this.f24729x0 = z.f31853c.o().getRealMoneyBalance();
        }
    }

    public final void X1(boolean z10) {
        this.f24727v0 = z10;
    }

    public void Z(int i10, boolean z10) {
        RecyclerView recyclerView;
        RecyclerView.h adapter;
        s1 s1Var = this.f24721p0;
        if (s1Var != null && (recyclerView = s1Var.f20174m) != null && (adapter = recyclerView.getAdapter()) != null) {
            adapter.notifyItemChanged(i10);
        }
    }

    public void Z1(boolean z10) {
        BottomNavigationView bottomNavigationView;
        int i10;
        s1 s1Var = this.f24721p0;
        if (s1Var != null && (bottomNavigationView = s1Var.f20163b) != null) {
            if (!z10 || 1 >= bottomNavigationView.getMenu().size()) {
                i10 = 4;
            } else {
                i10 = 0;
            }
            bottomNavigationView.setVisibility(i10);
        }
    }

    public void a2(int i10) {
        View view;
        s1 s1Var;
        BottomNavigationView bottomNavigationView;
        Menu menu;
        MenuItem findItem;
        int x12;
        BottomNavigationView bottomNavigationView2;
        Integer b10 = D0.b("sn.mystars");
        if (b10 != null) {
            int intValue = b10.intValue();
            s1 s1Var2 = this.f24721p0;
            int i11 = 0;
            if (s1Var2 == null || (bottomNavigationView2 = s1Var2.f20163b) == null) {
                view = null;
            } else {
                view = bottomNavigationView2.getChildAt(0);
            }
            if ((view instanceof BottomNavigationMenuView) && (s1Var = this.f24721p0) != null && (bottomNavigationView = s1Var.f20163b) != null && (menu = bottomNavigationView.getMenu()) != null && (findItem = menu.findItem(intValue)) != null && (x12 = x1(menu, findItem)) >= 0) {
                View childAt = ((BottomNavigationMenuView) view).getChildAt(x12);
                if (i10 <= 0) {
                    i11 = 8;
                }
                View findViewById = childAt.findViewById(m1.tab_item_badge);
                if (findViewById != null) {
                    findViewById.setVisibility(i11);
                }
            }
        }
    }

    public final void b2() {
        X0(false, true);
    }

    public void d0(@NotNull vf.b bVar, int i10) {
        k0.a.C0702a.i(this, bVar, i10);
    }

    public void d2() {
        s1 s1Var;
        BottomNavigationView bottomNavigationView;
        ViewPager2 viewPager2;
        RecyclerView.h adapter;
        String str;
        T t10;
        Fragment m02;
        le.r s10;
        String a10;
        MenuItem findItem;
        String str2;
        s activity = getActivity();
        if (activity != null && !activity.isFinishing() && !activity.isDestroyed() && (s1Var = this.f24721p0) != null && (bottomNavigationView = s1Var.f20163b) != null) {
            List<b0> S1 = MfLobbyService.n1().S1("pkr-lobby-menu");
            m0 m0Var = new m0();
            boolean z10 = false;
            int i10 = 0;
            for (b0 next : S1) {
                if (next.g()) {
                    List<a0> b10 = next.b();
                    if (b10 == null) {
                        b10 = r.j();
                    }
                    for (a0 next2 : b10) {
                        n a11 = next2.a();
                        MenuItem menuItem = null;
                        if (a11 != null) {
                            str = a11.c();
                        } else {
                            str = null;
                        }
                        if (we.j.d(str, new Object[0])) {
                            if (str != null) {
                                t10 = (Integer) D0.b(str);
                            } else {
                                t10 = null;
                            }
                            if (t10 != null) {
                                if (next2.g()) {
                                    if (bottomNavigationView.getMenu().size() > i10) {
                                        menuItem = bottomNavigationView.getMenu().getItem(i10);
                                    }
                                    if (menuItem == null || menuItem.getItemId() != t10.intValue() || !Intrinsics.a(menuItem.getTitle(), next2.d())) {
                                        if (menuItem != null) {
                                            if (bottomNavigationView.getSelectedItemId() == menuItem.getItemId()) {
                                                T t11 = (Integer) m0Var.f39149a;
                                                if (t11 == null) {
                                                    t11 = t10;
                                                }
                                                m0Var.f39149a = t11;
                                                int i11 = i10 + 1;
                                                if (i11 < bottomNavigationView.getMenu().size()) {
                                                    onNavigationItemSelected(bottomNavigationView.getMenu().getItem(i11));
                                                }
                                            }
                                            bottomNavigationView.getMenu().removeItem(menuItem.getItemId());
                                        }
                                        le.r s11 = next2.s();
                                        if (s11 == null || (str2 = s11.a()) == null) {
                                            str2 = "";
                                        }
                                        int m10 = we.o0.m(str2);
                                        if (bottomNavigationView.getMenu().size() < bottomNavigationView.getMaxItemCount()) {
                                            bottomNavigationView.getMenu().add(0, t10.intValue(), i10, next2.d()).setIcon(m10);
                                        }
                                        if (t10.intValue() == 4) {
                                            FragmentManager childFragmentManager = getChildFragmentManager();
                                            int i12 = m1.poker_tab_more;
                                            if (!(childFragmentManager.m0(i12) instanceof n0)) {
                                                getChildFragmentManager().q().q(i12, n0.f25059r0.a()).i();
                                            }
                                        }
                                        z10 = true;
                                    }
                                    if (!(!r.B("sn.sports", str, true) || !l1.g("poker") || (s10 = next2.s()) == null || (a10 = s10.a()) == null || (findItem = bottomNavigationView.getMenu().findItem(t10.intValue())) == null)) {
                                        findItem.setIcon(we.o0.n(a10));
                                    }
                                    i10++;
                                } else if (bottomNavigationView.getMenu().findItem(t10.intValue()) != null) {
                                    if (bottomNavigationView.getSelectedItemId() == t10.intValue()) {
                                        bottomNavigationView.setSelectedItemId(0);
                                    }
                                    bottomNavigationView.getMenu().removeItem(t10.intValue());
                                    if (t10.intValue() == 4 && (m02 = getChildFragmentManager().m0(m1.poker_tab_more)) != null) {
                                        getChildFragmentManager().q().p(m02).i();
                                    }
                                    z10 = true;
                                }
                            }
                        }
                    }
                }
            }
            if (z10) {
                s1 s1Var2 = this.f24721p0;
                if (!(s1Var2 == null || (viewPager2 = s1Var2.f20170i) == null || (adapter = viewPager2.getAdapter()) == null)) {
                    adapter.notifyDataSetChanged();
                }
                BottomNavigationMenuView bottomNavigationMenuView = (BottomNavigationMenuView) bottomNavigationView.getChildAt(0);
                int childCount = bottomNavigationMenuView.getChildCount();
                for (int i13 = 0; i13 < childCount; i13++) {
                    View findViewById = ((BottomNavigationItemView) bottomNavigationMenuView.getChildAt(i13)).findViewById(R.id.navigation_bar_item_large_label_view);
                    if (findViewById instanceof TextView) {
                        ((TextView) findViewById).setPadding(0, 0, 0, 0);
                    }
                }
                l1(MfRAMService.R1().E2());
                bottomNavigationView.post(new w7(m0Var, bottomNavigationView));
            }
        }
    }

    public final boolean e2() {
        return k1.CONTROL_CENTER.on();
    }

    @NotNull
    public String getUniqueCustomFragmentTag() {
        return "MfLobbyMainFragment";
    }

    public void h0(long j10) {
        k0.a.C0702a.r(this, j10);
    }

    @NotNull
    public String i0() {
        String i02;
        s1 s1Var = this.f24721p0;
        if (s1Var == null) {
            return l1.d();
        }
        if (m1.poker_tab_more == s1Var.f20171j.getCurrentView().getId()) {
            return "sn.poker-launcher";
        }
        if (s1Var.f20163b.getSelectedItemId() != 12) {
            return B1(s1Var.f20163b.getSelectedItemId());
        }
        f0 n12 = n1();
        if (n12 == null || (i02 = n12.i0()) == null) {
            return "sn.casinoraces.lobby";
        }
        return i02;
    }

    public void j0(@NotNull vf.b bVar) {
        k0.a.C0702a.m(this, bVar);
    }

    public final void j1() {
        gf.n n10;
        s activity = getActivity();
        if (activity != null) {
            f4 a10 = f4.f31157e.a();
            boolean j10 = a10.j("mfprefs_brand_migration_active_state", false);
            k1 k1Var = k1.BRAND_MIGRATION_ENABLED;
            if (j10 != k1Var.on()) {
                a10.z("mfprefs_brand_migration_active_state", k1Var.on());
                if (k1Var.on() && (n10 = ff.a.f38392a.a().n()) != null) {
                    n10.a(activity);
                }
            }
        }
    }

    public void k0() {
        k0.a.C0702a.w(this);
    }

    public void k1() {
        View view;
        View findViewById;
        BottomNavigationView bottomNavigationView;
        s1 s1Var = this.f24721p0;
        if (s1Var == null || (bottomNavigationView = s1Var.f20163b) == null) {
            view = null;
        } else {
            view = bottomNavigationView.getChildAt(0);
        }
        if (view instanceof BottomNavigationMenuView) {
            BottomNavigationMenuView bottomNavigationMenuView = (BottomNavigationMenuView) view;
            int childCount = bottomNavigationMenuView.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = bottomNavigationMenuView.getChildAt(i10);
                if ((childAt instanceof ViewGroup) && (findViewById = childAt.findViewById(m1.tab_item_badge)) != null) {
                    ((ViewGroup) childAt).removeView((ViewGroup) findViewById.getParent());
                }
            }
        }
    }

    /* JADX WARNING: type inference failed for: r1v6, types: [android.view.View] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void l1(int r7) {
        /*
            r6 = this;
            r6.k1()
            we.l<java.lang.Integer, java.lang.String> r0 = D0
            java.lang.String r1 = "sn.mystars"
            java.lang.Object r0 = r0.b(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L_0x006b
            int r0 = r0.intValue()
            ae.s1 r1 = r6.f24721p0
            r2 = 0
            if (r1 == 0) goto L_0x0021
            com.google.android.material.bottomnavigation.BottomNavigationView r1 = r1.f20163b
            if (r1 == 0) goto L_0x0021
            android.view.View r1 = r1.getChildAt(r2)
            goto L_0x0022
        L_0x0021:
            r1 = 0
        L_0x0022:
            boolean r3 = r1 instanceof com.google.android.material.bottomnavigation.BottomNavigationMenuView
            if (r3 == 0) goto L_0x006b
            ae.s1 r3 = r6.f24721p0
            if (r3 == 0) goto L_0x006b
            com.google.android.material.bottomnavigation.BottomNavigationView r3 = r3.f20163b
            if (r3 == 0) goto L_0x006b
            android.view.Menu r3 = r3.getMenu()
            if (r3 == 0) goto L_0x006b
            android.view.MenuItem r0 = r3.findItem(r0)
            if (r0 == 0) goto L_0x006b
            int r0 = r6.x1(r3, r0)
            android.content.Context r3 = r6.getContext()
            android.view.LayoutInflater r3 = android.view.LayoutInflater.from(r3)
            int r4 = ld.o1.tab_badge_item
            r5 = r1
            android.view.ViewGroup r5 = (android.view.ViewGroup) r5
            android.view.View r3 = r3.inflate(r4, r5, r2)
            if (r7 <= 0) goto L_0x0052
            goto L_0x0054
        L_0x0052:
            r2 = 8
        L_0x0054:
            int r7 = ld.m1.tab_item_badge
            android.view.View r7 = r3.findViewById(r7)
            if (r7 != 0) goto L_0x005d
            goto L_0x0060
        L_0x005d:
            r7.setVisibility(r2)
        L_0x0060:
            com.google.android.material.bottomnavigation.BottomNavigationMenuView r1 = (com.google.android.material.bottomnavigation.BottomNavigationMenuView) r1
            android.view.View r7 = r1.getChildAt(r0)
            com.google.android.material.bottomnavigation.BottomNavigationItemView r7 = (com.google.android.material.bottomnavigation.BottomNavigationItemView) r7
            r7.addView(r3)
        L_0x006b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.casinog.fragments.x7.l1(int):void");
    }

    /* access modifiers changed from: protected */
    public final s1 m1() {
        return this.f24721p0;
    }

    public void n0(@NotNull String str) {
        k0.a.C0702a.k(this, str);
    }

    public void o0() {
        k0.a.C0702a.a(this);
    }

    @NotNull
    public final WeakReference<FragmentDelegate> o1() {
        return this.f24717l0;
    }

    public void onConfigurationChanged(@NotNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        O1();
    }

    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        s1 c10 = s1.c(layoutInflater, viewGroup, false);
        this.f24721p0 = c10;
        return c10.b();
    }

    public void onDestroyView() {
        t6 t6Var = this.f24714i0;
        if (t6Var != null) {
            t6Var.b();
        }
        w2 w2Var = this.f24715j0;
        if (w2Var != null) {
            w2Var.b();
        }
        p8 p8Var = this.f24716k0;
        if (p8Var != null) {
            p8Var.a();
        }
        MfAuthorizationServiceDelegate mfAuthorizationServiceDelegate = this.f24713h0;
        if (mfAuthorizationServiceDelegate != null) {
            mfAuthorizationServiceDelegate.b();
        }
        k0.T(this);
        WeakReference<x7> weakReference = B0;
        if (weakReference != null) {
            weakReference.clear();
        }
        B0 = null;
        s1 s1Var = this.f24721p0;
        if (s1Var != null) {
            s1Var.f20170i.n(this.f24724s0);
            s1Var.f20170i.setAdapter((RecyclerView.h) null);
        }
        y7.e().n(this.f24719n0);
        this.f24719n0 = null;
        this.f24721p0 = null;
        super.onDestroyView();
    }

    public void onFocusChanged(@NotNull Fragment fragment, boolean z10) {
        k0.a.C0702a.d(this, fragment, z10);
        if (z10) {
            b2();
        }
    }

    public void onFragmentFocusChanged(boolean z10) {
        BottomNavigationView bottomNavigationView;
        super.onFragmentFocusChanged(z10);
        if (!(this instanceof u7)) {
            if (z10) {
                s1 s1Var = this.f24721p0;
                if (!(s1Var == null || (bottomNavigationView = s1Var.f20163b) == null)) {
                    A0.i(bottomNavigationView.getSelectedItemId());
                }
                W0(true);
            }
            FragmentDelegate fragmentDelegate = this.f24717l0.get();
            if (fragmentDelegate != null) {
                fragmentDelegate.onFragmentFocusChanged(z10);
            }
        }
    }

    /* access modifiers changed from: protected */
    public void onLogout() {
        K0(getView());
    }

    public boolean onNavigationItemSelected(@NotNull MenuItem menuItem) {
        boolean z10;
        y yVar;
        Fragment Y;
        s1 s1Var = this.f24721p0;
        if (s1Var != null) {
            this.f24725t0 = s1Var.f20163b.getSelectedItemId();
            A0.i(menuItem.getItemId());
            W0(true);
            if (this instanceof u7) {
                return false;
            }
            if (C0 == 4) {
                z10 = true;
            } else {
                z10 = false;
            }
            int id2 = s1Var.f20171j.getCurrentView().getId();
            int x12 = x1(s1Var.f20163b.getMenu(), menuItem);
            if (x12 < 0) {
                x12 = 0;
            }
            if (this.f24725t0 == C0) {
                RecyclerView.h adapter = s1Var.f20170i.getAdapter();
                if (adapter instanceof y) {
                    yVar = (y) adapter;
                } else {
                    yVar = null;
                }
                if (!(yVar == null || (Y = yVar.Y(x12)) == null || !(Y instanceof a8))) {
                    ((a8) Y).v0();
                }
            }
            if (z10 && id2 != m1.poker_tab_more) {
                s1Var.f20171j.setInAnimation(this.Z);
                s1Var.f20171j.setOutAnimation(this.f24711f0);
                s1Var.f20171j.showNext();
            } else if (!z10 && id2 == m1.poker_tab_more) {
                s1Var.f20170i.j(x12, false);
                s1Var.f20171j.setInAnimation(this.f24711f0);
                s1Var.f20171j.setOutAnimation(this.f24710a0);
                s1Var.f20171j.showPrevious();
            } else if (x12 == s1Var.f20170i.getCurrentItem() && !this.f24726u0 && !this.f24727v0) {
                return false;
            } else {
                v6 e10 = y6.d().e(B1(C0));
                if (e10 != null) {
                    if (e10.f(1) && !MfRAMService.R1().B3()) {
                        jf.l.R(jf.l.f38944o.a(), false, (a.C0674a) null, 2, (Object) null);
                        this.f24712g0 = menuItem.getItemId();
                        return false;
                    } else if (!e10.a()) {
                        return false;
                    }
                }
                if (C0 == 7 && g0.F()) {
                    M1();
                    return true;
                } else if (C0 != 6 || !q.f39874p0.c().C0()) {
                    s1Var.f20170i.j(x12, false);
                } else {
                    N1();
                    return true;
                }
            }
        }
        this.f24726u0 = false;
        this.f24727v0 = false;
        return true;
    }

    public void onResume() {
        ViewPager2 viewPager2;
        RecyclerView.h adapter;
        BottomNavigationView bottomNavigationView;
        super.onResume();
        ld.f0.A0().y1();
        if (this.f24726u0 || this.f24727v0) {
            s1 s1Var = this.f24721p0;
            if (s1Var != null) {
                bottomNavigationView = s1Var.f20163b;
            } else {
                bottomNavigationView = null;
            }
            if (bottomNavigationView != null) {
                bottomNavigationView.setSelectedItemId(this.f24725t0);
            }
        }
        if (e2()) {
            vf.q.q();
        }
        if (isVisible() && this.f24720o0) {
            this.f24720o0 = false;
            s1 s1Var2 = this.f24721p0;
            if (s1Var2 != null && (viewPager2 = s1Var2.f20170i) != null && (adapter = viewPager2.getAdapter()) != null) {
                adapter.notifyItemChanged(viewPager2.getCurrentItem());
            }
        }
    }

    public void onSaveInstanceState(@NotNull Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("saved_tab_id", C0);
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        int i10;
        RelativeLayout.LayoutParams layoutParams;
        super.onViewCreated(view, bundle);
        S1();
        x1.a();
        c4.f31038a.a();
        K0(view);
        s1 s1Var = this.f24721p0;
        if (s1Var != null) {
            if (q.f39874p0.c() instanceof tf.g) {
                this.f24722q0 = m1.timerOverlayCz;
                this.f24723r0 = m1.warningMessageOverlayCz;
                s1Var.f20166e.f19419b.setVisibility(8);
                s1Var.f20167f.f19466c.setVisibility(0);
            }
            if (g0.F()) {
                ViewGroup.LayoutParams layoutParams2 = s1Var.f20171j.getLayoutParams();
                if (layoutParams2 instanceof RelativeLayout.LayoutParams) {
                    layoutParams = (RelativeLayout.LayoutParams) layoutParams2;
                } else {
                    layoutParams = null;
                }
                if (layoutParams != null) {
                    layoutParams.addRule(2, s1Var.f20163b.getId());
                }
            }
            Context context = view.getContext();
            this.Z = AnimationUtils.loadAnimation(context, f1.slide_in_down);
            this.f24710a0 = AnimationUtils.loadAnimation(context, f1.slide_out_down);
            this.f24711f0 = AnimationUtils.loadAnimation(context, f1.slide_hold);
            RecyclerView recyclerView = s1Var.f20174m;
            new androidx.recyclerview.widget.n().b(recyclerView);
            recyclerView.setLayoutManager(new MfLinearLayoutManager(view.getContext(), 0, false));
            recyclerView.setAdapter(new pd.a(k0.A(), a.C0415a.GameButtonLobby, new d(s1Var)));
            H1();
            G1();
            I1();
            d2();
            k0.h(this);
            if (k0.f40255a.m(0) > 0) {
                RecyclerView.h adapter = s1Var.f20174m.getAdapter();
                if (adapter != null) {
                    adapter.notifyDataSetChanged();
                }
                s1Var.f20173l.setVisibility(0);
            }
            s1Var.f20163b.setOnNavigationItemSelectedListener(this);
            if (!(this instanceof u7)) {
                b bVar = A0;
                if (bundle != null) {
                    i10 = bundle.getInt("saved_tab_id");
                } else {
                    i10 = s1Var.f20163b.getSelectedItemId();
                }
                bVar.i(i10);
            }
        }
        g3.S(b2.k("with-top-padding-handling", false, false, 4, (Object) null));
        this.f24719n0 = new e(this);
        y7.e().d(this.f24719n0);
    }

    public void p0(long j10, @NotNull GameManager.Message message) {
        k0.a.C0702a.q(this, j10, message);
    }

    public final Animation r1() {
        return this.f24711f0;
    }

    public void s0() {
        k0.a.C0702a.x(this);
    }

    public final Animation s1() {
        return this.Z;
    }

    public void t0(boolean z10) {
        boolean z11;
        s1 s1Var;
        if (k0.f40255a.m(0) > 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11 && (s1Var = this.f24721p0) != null) {
            RecyclerView.h adapter = s1Var.f20174m.getAdapter();
            if (adapter != null) {
                adapter.notifyDataSetChanged();
            }
            s1Var.f20173l.setVisibility(0);
        }
        if (z10) {
            P1(this.f24729x0);
        }
    }

    public final Animation t1() {
        return this.f24710a0;
    }

    public final int u1() {
        return this.f24712g0;
    }

    /* access modifiers changed from: protected */
    public final int v1() {
        return this.f24728w0;
    }

    public void w0() {
        k0.a.C0702a.s(this);
    }

    public MenuItem w1(int i10) {
        BottomNavigationView bottomNavigationView;
        Menu menu;
        s1 s1Var = this.f24721p0;
        if (s1Var == null || (bottomNavigationView = s1Var.f20163b) == null || (menu = bottomNavigationView.getMenu()) == null) {
            return null;
        }
        return menu.getItem(i10);
    }

    public void x() {
        k0.a.C0702a.l(this);
    }

    public int x1(@NotNull Menu menu, @NotNull MenuItem menuItem) {
        int size = menu.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (Intrinsics.a(menuItem, menu.getItem(i10))) {
                return i10;
            }
        }
        return -1;
    }

    public void y0(@NotNull View view) {
        RecyclerView recyclerView;
        super.y0(view);
        s activity = getActivity();
        if (activity != null) {
            g0.f28667a.N(activity, view);
        }
        JsonObject L = w1.L(y7.e().h("main-lobby-style"));
        com.pokerstars.casinog.views.d.K(view, L);
        s1 s1Var = this.f24721p0;
        if (!(s1Var == null || (recyclerView = s1Var.f20174m) == null)) {
            i2.f(recyclerView);
            int[] g02 = com.pokerstars.casinog.views.d.g0(w1.O(w1.u(L, "runningTablesView").get("gap"), SessionDescription.SUPPORTED_SDP_VERSION));
            recyclerView.addItemDecoration(new qd.d(Arrays.copyOf(g02, g02.length)));
        }
        d2();
    }

    public final boolean y1() {
        return this.f24726u0;
    }

    public void z(int i10) {
        RecyclerView recyclerView;
        RecyclerView.h adapter;
        s1 s1Var = this.f24721p0;
        if (s1Var != null && (recyclerView = s1Var.f20174m) != null && (adapter = recyclerView.getAdapter()) != null) {
            adapter.notifyItemChanged(i10);
        }
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final ViewPager2.i z1() {
        return this.f24724s0;
    }
}
