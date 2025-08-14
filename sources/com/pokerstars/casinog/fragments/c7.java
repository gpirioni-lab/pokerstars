package com.pokerstars.casinog.fragments;

import ae.j1;
import android.content.Context;
import android.database.ContentObserver;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.s0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.fragments.g3;
import com.pokerstars.casinog.views.MfLinearLayoutManager;
import com.pokerstars.casinog.views.MfTableRewardsWidgetView;
import com.pokerstars.casinog.views.TableViewHost;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.a8;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.h0;
import com.pokerstars.mf.k1;
import com.pokerstars.mf.l1;
import com.pokerstars.mf.o3;
import com.pokerstars.mf.s1;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y6;
import com.pokerstars.mf.y7;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.FragmentDelegate;
import com.pokerstars.mpbba.api.FragmentTagDelegate;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.api.components.MessageBoxFragment;
import com.pokerstars.mpbba.api.utils.UrlUtils;
import com.pokerstars.mppoker.GameManager;
import com.pokerstars.mppoker.PKRSideGameType;
import com.pokerstars.mppoker.PKRTableBuyInType;
import com.pokerstars.mpsrv.Authentication;
import com.pokerstars.mpsrv.MiniGameInfo;
import com.pokerstars.mpsrv.PYRRequestTrigger;
import com.pokerstars.mpsrv.SessionStatus;
import com.pokerstars.mpsrv.StarsRewardInfo;
import com.pokerstars.mpsrv.Translation;
import com.pokerstars.mpsrv.mpsrvConstants;
import hf.u0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import ld.f0;
import ld.f1;
import ld.m1;
import ld.o1;
import nd.s;
import org.jetbrains.annotations.NotNull;
import pd.a;
import tf.q;
import vf.b;
import vf.i0;
import vf.k0;
import vf.r0;
import we.g0;
import ze.x0;

public final class c7 extends q implements k0.a, FragmentTagDelegate {
    @NotNull

    /* renamed from: j0  reason: collision with root package name */
    public static final a f23898j0 = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: k0  reason: collision with root package name */
    public static WeakReference<c7> f23899k0;
    /* access modifiers changed from: private */

    /* renamed from: l0  reason: collision with root package name */
    public static boolean f23900l0 = true;
    private final boolean O;
    /* access modifiers changed from: private */
    public s P;
    private final boolean Q;
    private final boolean R;
    private DrawerLayout.e S;
    private ViewPager2.i T;
    /* access modifiers changed from: private */
    public int X;
    /* access modifiers changed from: private */
    public boolean Y;
    private View Z;

    /* renamed from: a0  reason: collision with root package name */
    private Authentication.Listener f23901a0;
    /* access modifiers changed from: private */

    /* renamed from: f0  reason: collision with root package name */
    public j1 f23902f0;

    /* renamed from: g0  reason: collision with root package name */
    private FragmentDelegate.ScreenOrientation f23903g0;

    /* renamed from: h0  reason: collision with root package name */
    private Fragment f23904h0;
    @NotNull

    /* renamed from: i0  reason: collision with root package name */
    private final ContentObserver f23905i0;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ c7 e(a aVar, Integer num, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                num = null;
            }
            return aVar.d(num);
        }

        public final synchronized c7 a() {
            WeakReference i12;
            i12 = c7.f23899k0;
            return i12 != null ? (c7) i12.get() : null;
        }

        public final boolean b() {
            return g3.W("MfGameRootFragment");
        }

        @NotNull
        public final c7 c() {
            return e(this, (Integer) null, 1, (Object) null);
        }

        @NotNull
        public final c7 d(Integer num) {
            c7 c7Var = new c7();
            if (num != null) {
                int intValue = num.intValue();
                Bundle bundle = new Bundle();
                bundle.putInt("ARG_SELECTED_ITEM", intValue);
                c7Var.setArguments(bundle);
            }
            c7.f23899k0 = new WeakReference(c7Var);
            return c7Var;
        }

        public final void f(boolean z10) {
            c7.f23900l0 = z10;
        }
    }

    public static final class b implements DrawerLayout.e {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ j1 f23906a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Runnable f23907b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ c7 f23908c;

        b(j1 j1Var, Runnable runnable, c7 c7Var) {
            this.f23906a = j1Var;
            this.f23907b = runnable;
            this.f23908c = c7Var;
        }

        public void a(@NotNull View view) {
        }

        /* JADX WARNING: Code restructure failed: missing block: B:2:0x0014, code lost:
            r0 = r2.f23908c;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void b(@org.jetbrains.annotations.NotNull android.view.View r3) {
            /*
                r2 = this;
                ae.j1 r3 = r2.f23906a
                androidx.drawerlayout.widget.DrawerLayout r3 = r3.f19694t
                r3.removeDrawerListener(r2)
                java.lang.Runnable r3 = r2.f23907b
                r3.run()
                com.pokerstars.casinog.fragments.c7 r3 = r2.f23908c
                android.view.View r3 = r3.getView()
                if (r3 == 0) goto L_0x001f
                com.pokerstars.casinog.fragments.c7 r0 = r2.f23908c
                androidx.fragment.app.s r1 = r0.getActivity()
                if (r1 == 0) goto L_0x001f
                r0.D0(r3, r1)
            L_0x001f:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.casinog.fragments.c7.b.b(android.view.View):void");
        }

        public void c(int i10) {
        }

        public void d(@NotNull View view, float f10) {
        }
    }

    public static final class c extends t6 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c7 f23909a;

        c(c7 c7Var) {
            this.f23909a = c7Var;
        }

        /* access modifiers changed from: private */
        public static final void e0(c7 c7Var) {
            ViewPager2 viewPager2;
            s j12;
            j1 h12 = c7Var.f23902f0;
            if (h12 != null && (viewPager2 = h12.f19695u) != null && (j12 = c7Var.P) != null) {
                j12.Y(viewPager2.getCurrentItem());
            }
        }

        public void D(Object obj) {
            c7 c7Var = this.f23909a;
            c7Var.y1(new d7(c7Var));
            this.f23909a.F1();
        }

        public void F(long j10) {
            this.f23909a.J2(j10);
        }

        public void V(@NotNull StarsRewardInfo starsRewardInfo) {
            this.f23909a.w2(starsRewardInfo);
        }
    }

    public static final class d implements Navigator.OnCompletedListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c7 f23910a;

        d(c7 c7Var) {
            this.f23910a = c7Var;
        }

        public void onCompleted(@NotNull Navigator.ActionResult actionResult) {
            c7.f23898j0.f(true);
            k0.Q(this.f23910a.Y);
        }
    }

    public static final class e extends ViewPager2.i {

        /* renamed from: a  reason: collision with root package name */
        private final float f23911a = 0.5f;

        /* renamed from: b  reason: collision with root package name */
        private boolean f23912b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f23913c;

        /* renamed from: d  reason: collision with root package name */
        private int f23914d = -1;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ c7 f23915e;

        e(c7 c7Var) {
            this.f23915e = c7Var;
        }

        public void onPageScrollStateChanged(int i10) {
            ViewPager2 viewPager2;
            j1 h12 = this.f23915e.f23902f0;
            if (h12 != null && (viewPager2 = h12.f19695u) != null) {
                c7 c7Var = this.f23915e;
                boolean z10 = this.f23912b;
                if (!z10 && i10 == 1) {
                    this.f23914d = viewPager2.getCurrentItem();
                    this.f23912b = true;
                    this.f23913c = true;
                } else if (z10 && i10 == 0) {
                    this.f23912b = false;
                    if (this.f23914d == viewPager2.getCurrentItem()) {
                        c7Var.S1(viewPager2.getCurrentItem());
                    }
                }
            }
        }

        public void onPageScrolled(int i10, float f10, int i11) {
            boolean z10;
            int i12;
            s j12;
            if (this.f23913c) {
                if (f10 == 0.0f) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (!z10) {
                    if (this.f23911a > f10) {
                        i12 = this.f23914d + 1;
                    } else {
                        i12 = this.f23914d - 1;
                    }
                    if (i12 >= 0 && this.f23914d >= 0 && i12 < k0.A().size() && (j12 = this.f23915e.P) != null) {
                        j12.d0(i12, true);
                    }
                }
                this.f23913c = false;
            }
        }

        public void onPageSelected(int i10) {
            this.f23915e.X = i10;
            k0.e0(i10, false, 2, (Object) null);
            this.f23915e.S1(i10);
        }
    }

    public static final class f extends Authentication.Listener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c7 f23916a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ j1 f23917b;

        f(c7 c7Var, j1 j1Var) {
            this.f23916a = c7Var;
            this.f23917b = j1Var;
        }

        public void onSessionStatus(long j10, PYRRequestTrigger pYRRequestTrigger, @NotNull SessionStatus sessionStatus) {
            if (pYRRequestTrigger == PYRRequestTrigger.PYRRTR_Explicit) {
                this.f23916a.A2(this.f23917b.f19689o, sessionStatus);
            }
            super.onSessionStatus(j10, pYRRequestTrigger, sessionStatus);
        }
    }

    public static final class g implements a.e {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c7 f23918a;

        g(c7 c7Var) {
            this.f23918a = c7Var;
        }

        public void a(int i10) {
            k0.e0(i10, false, 2, (Object) null);
            this.f23918a.F1();
        }
    }

    public static final class h implements DrawerLayout.e {

        /* renamed from: a  reason: collision with root package name */
        private int f23919a = -1;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ c7 f23920b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ j1 f23921c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ View f23922d;

        h(c7 c7Var, j1 j1Var, View view) {
            this.f23920b = c7Var;
            this.f23921c = j1Var;
            this.f23922d = view;
        }

        public void a(@NotNull View view) {
        }

        public void b(@NotNull View view) {
        }

        public void c(int i10) {
            DrawerLayout drawerLayout;
            androidx.fragment.app.s activity;
            j1 h12 = this.f23920b.f23902f0;
            if (h12 != null && (drawerLayout = h12.f19694t) != null) {
                j1 j1Var = this.f23921c;
                View view = this.f23922d;
                c7 c7Var = this.f23920b;
                boolean isDrawerOpen = drawerLayout.isDrawerOpen((View) j1Var.f19700z);
                if (!isDrawerOpen && (activity = c7Var.getActivity()) != null) {
                    c7Var.D0(view, activity);
                }
                if (!isDrawerOpen && (i10 == 1 || (this.f23919a != 1 && i10 == 2))) {
                    c7Var.getChildFragmentManager().q().q(m1.menuDrawer, g3.p1("", "gameBurger", false, "", g3.i.NONE)).j();
                }
                this.f23919a = i10;
            }
        }

        public void d(@NotNull View view, float f10) {
        }
    }

    public static final class i implements View.OnLayoutChangeListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c7 f23923a;

        public i(c7 c7Var) {
            this.f23923a = c7Var;
        }

        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            if (new Rect(i10, i11, i12, i13).width() != new Rect(i14, i15, i16, i17).width()) {
                this.f23923a.C1();
            }
        }
    }

    public static final class j extends ContentObserver {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c7 f23924a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        j(c7 c7Var, Handler handler) {
            super(handler);
            this.f23924a = c7Var;
        }

        public void onChange(boolean z10) {
            if (this.f23924a.H1()) {
                this.f23924a.q2();
            } else {
                this.f23924a.o2();
            }
            super.onChange(z10);
        }
    }

    static final class k extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        public static final k f23925l = new k();

        k() {
            super(0);
        }

        public final void invoke() {
            uf.e.f40058a.i();
        }
    }

    static final class l extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        public static final l f23926l = new l();

        l() {
            super(0);
        }

        public final void invoke() {
            uf.e.f40058a.i();
        }
    }

    static final class m extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        public static final m f23927l = new m();

        m() {
            super(0);
        }

        public final void invoke() {
            uf.e.f40058a.i();
        }
    }

    static final class n extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        public static final n f23928l = new n();

        n() {
            super(0);
        }

        public final void invoke() {
            uf.e.f40058a.i();
        }
    }

    public static final class o implements x0.b {
        o() {
        }

        public void a(boolean z10) {
            c7.f23898j0.f(false);
        }

        public void b() {
        }
    }

    public c7() {
        boolean z10;
        if (!g0.D() || (!g0.E() && !g0.f28667a.C())) {
            z10 = false;
        } else {
            z10 = true;
        }
        this.O = z10;
        this.Q = k1.TABLE_SMOOTH_SCROLL.on();
        this.R = k1.TABLE_SWIPE.on();
        this.f23905i0 = new j(this, new Handler(Looper.getMainLooper()));
    }

    private final void A1(Bundle bundle) {
        j1 j1Var = this.f23902f0;
        if (j1Var != null) {
            j1Var.f19676b.setSelected(w1(bundle, "btn_add_game_is_selected"));
            j1Var.f19678d.setSelected(w1(bundle, "btn_casino_is_selected"));
            j1Var.f19690p.setSelected(w1(bundle, "btn_sports_is_selected"));
            j1Var.f19679e.setSelected(w1(bundle, "btn_casino_is_selected"));
            j1Var.f19691q.setSelected(w1(bundle, "btn_sports_is_selected"));
            j1Var.f19686l.setSelected(w1(bundle, "btn_poker_is_selected"));
            j1Var.f19687m.setSelected(w1(bundle, "btn_poker_is_selected"));
            j1Var.f19689o.setSelected(w1(bundle, "btn_session_summary_is_selected"));
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00a9  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void A2(android.view.View r19, com.pokerstars.mpsrv.SessionStatus r20) {
        /*
            r18 = this;
            r0 = r18
            r1 = r19
            boolean r2 = r19.isSelected()
            r3 = 0
            if (r2 == 0) goto L_0x0016
            r1.setSelected(r3)
            r18.F1()
            r18.K1()
            goto L_0x00b7
        L_0x0016:
            androidx.fragment.app.FragmentManager r2 = r18.getChildFragmentManager()
            androidx.fragment.app.s0 r2 = r2.q()
            int r4 = ld.f1.slide_in_down
            int r5 = ld.f1.slide_out_down
            r2.s(r4, r5)
            r4 = 0
            r5 = 1
            B1(r0, r4, r5, r4)
            int r6 = r19.getId()
            int r7 = ld.m1.btnAddGame
            java.lang.String r8 = "sn.sports-mini"
            java.lang.String r9 = "sn.casino-launcher"
            java.lang.String r10 = "sn.custom-launcher"
            java.lang.String r11 = "sn.ingame-mini-launcher"
            if (r6 != r7) goto L_0x004b
            boolean r3 = com.pokerstars.mf.l1.h()
            if (r3 == 0) goto L_0x0041
            goto L_0x0042
        L_0x0041:
            r9 = r10
        L_0x0042:
            de.h0 r3 = de.h0.f25008a
            androidx.fragment.app.Fragment r4 = r3.a(r9)
        L_0x0048:
            r8 = r11
            goto L_0x00a7
        L_0x004b:
            int r7 = ld.m1.btnCasino
            if (r6 != r7) goto L_0x0051
        L_0x004f:
            r7 = 1
            goto L_0x0057
        L_0x0051:
            int r7 = ld.m1.btnCasinoSmall
            if (r6 != r7) goto L_0x0056
            goto L_0x004f
        L_0x0056:
            r7 = 0
        L_0x0057:
            if (r7 == 0) goto L_0x0060
            de.h0 r3 = de.h0.f25008a
            androidx.fragment.app.Fragment r4 = r3.a(r9)
            goto L_0x0048
        L_0x0060:
            int r7 = ld.m1.btnSports
            if (r6 != r7) goto L_0x0066
        L_0x0064:
            r7 = 1
            goto L_0x006c
        L_0x0066:
            int r7 = ld.m1.btnSportsSmall
            if (r6 != r7) goto L_0x006b
            goto L_0x0064
        L_0x006b:
            r7 = 0
        L_0x006c:
            if (r7 == 0) goto L_0x007d
            androidx.fragment.app.Fragment r3 = r0.f23904h0
            if (r3 != 0) goto L_0x007a
            de.h0 r3 = de.h0.f25008a
            androidx.fragment.app.Fragment r3 = r3.a(r8)
            r0.f23904h0 = r3
        L_0x007a:
            androidx.fragment.app.Fragment r4 = r0.f23904h0
            goto L_0x00a7
        L_0x007d:
            int r7 = ld.m1.btnPoker
            if (r6 != r7) goto L_0x0083
        L_0x0081:
            r3 = 1
            goto L_0x0088
        L_0x0083:
            int r7 = ld.m1.btnPokerSmall
            if (r6 != r7) goto L_0x0088
            goto L_0x0081
        L_0x0088:
            if (r3 == 0) goto L_0x0091
            de.h0 r3 = de.h0.f25008a
            androidx.fragment.app.Fragment r4 = r3.a(r10)
            goto L_0x0048
        L_0x0091:
            int r3 = ld.m1.btnSessionSummary
            if (r6 != r3) goto L_0x0048
            if (r20 == 0) goto L_0x0048
            com.pokerstars.casinog.fragments.ac$a r12 = com.pokerstars.casinog.fragments.ac.S
            r14 = 0
            r15 = 0
            r16 = 6
            r17 = 0
            r13 = r20
            com.pokerstars.casinog.fragments.ac r3 = com.pokerstars.casinog.fragments.ac.a.b(r12, r13, r14, r15, r16, r17)
            r4 = r3
            goto L_0x0048
        L_0x00a7:
            if (r4 == 0) goto L_0x00b4
            r1.setSelected(r5)
            sd.a.h(r8)
            int r1 = ld.m1.contentOverlayContainer
            r2.q(r1, r4)
        L_0x00b4:
            r2.j()
        L_0x00b7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.casinog.fragments.c7.A2(android.view.View, com.pokerstars.mpsrv.SessionStatus):void");
    }

    static /* synthetic */ void B1(c7 c7Var, Bundle bundle, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bundle = null;
        }
        c7Var.A1(bundle);
    }

    static /* synthetic */ void B2(c7 c7Var, View view, SessionStatus sessionStatus, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            sessionStatus = null;
        }
        c7Var.A2(view, sessionStatus);
    }

    /* access modifiers changed from: private */
    public final void C1() {
        int i10;
        boolean z10;
        j1 j1Var = this.f23902f0;
        if (j1Var != null) {
            int width = j1Var.C.getWidth();
            int height = j1Var.C.getHeight();
            if (width != 0 && height != 0) {
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(height, Integer.MIN_VALUE);
                boolean z11 = false;
                for (String str : MfLobbyService.n1().n0()) {
                    View findViewById = j1Var.C.findViewById(getResources().getIdentifier(str, TtmlNode.ATTR_ID, f0.y0().getPackageName()));
                    if (findViewById != null) {
                        Integer num = vf.l.f40271a.a().get(str);
                        if (num != null) {
                            i10 = num.intValue();
                        } else {
                            i10 = -1;
                        }
                        int i11 = 8;
                        a8 a8Var = a8.f30976a;
                        if (a8Var.a(i10)) {
                            findViewById.measure(0, makeMeasureSpec);
                            int measuredWidth = findViewById.getMeasuredWidth();
                            if (width >= measuredWidth) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            a8Var.d(i10, z10);
                            if (z10) {
                                width -= measuredWidth;
                                i11 = 0;
                            }
                        }
                        if (i11 != findViewById.getVisibility()) {
                            findViewById.setVisibility(i11);
                            z11 = true;
                        }
                    }
                }
                if (z11) {
                    L2();
                    k0.P();
                }
            }
        }
    }

    private final void C2() {
        View view = getView();
        if (view != null && (view instanceof ViewGroup) && this.Z == null) {
            ViewGroup viewGroup = (ViewGroup) view;
            View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(o1.game_launcher_progress, viewGroup, false);
            this.Z = inflate;
            viewGroup.addView(inflate);
        }
    }

    public static final synchronized c7 D1() {
        c7 a10;
        synchronized (c7.class) {
            a10 = f23898j0.a();
        }
        return a10;
    }

    private final void D2(View view, int i10) {
        JsonObject L = w1.L(y7.e().h("panic-popup-dialog-style"));
        x0.a c10 = new x0.a(requireContext(), view).g(i10).d().c();
        c10.k(L);
        c10.h(new o());
        c10.a().r();
    }

    private final void E1(JsonObject jsonObject) {
        JsonObject jsonObject2 = jsonObject;
        j1 j1Var = this.f23902f0;
        if (j1Var != null) {
            JsonObject u10 = w1.u(jsonObject2, "btnPanicPortrait");
            JsonObject u11 = w1.u(jsonObject2, "btnPanic");
            boolean p10 = w1.p(u10, "reverse", false);
            g0.P(j1Var.f19684j, j1Var.F, m1.panicBodyLayout, m1.txtPanic, m1.btnPanic, w1.p(u11, "reverse", false));
            g0.P(j1Var.f19685k, j1Var.G, m1.panicPortraitBodyLayout, m1.txtPanicPortrait, m1.btnPanicPortrait, p10);
        }
    }

    private final void E2() {
        hf.i.j().J("sn.session-summary");
    }

    private final void F2() {
        ImageView imageView;
        j1 j1Var = this.f23902f0;
        if (j1Var != null && (imageView = j1Var.f19676b) != null) {
            int i10 = 0;
            if (!l1.h() ? !i0.f40201a.c() : !i0.f40201a.a()) {
                i10 = 8;
            }
            imageView.setVisibility(i10);
        }
    }

    private final void G1() {
        View view;
        View view2 = getView();
        if (view2 != null && (view2 instanceof ViewGroup) && (view = this.Z) != null) {
            ((ViewGroup) view2).removeView(view);
            this.Z = null;
        }
    }

    private final void G2() {
        F2();
        K2();
        R2();
        I2(this, false, 1, (Object) null);
        Q2();
        N2();
        M2();
        O2();
    }

    /* access modifiers changed from: private */
    public final boolean H1() {
        return Settings.System.getInt(f0.y0().getContentResolver(), "accelerometer_rotation", 0) == 1;
    }

    private final void H2(boolean z10) {
        boolean z11;
        boolean z12;
        boolean z13;
        j1 j1Var = this.f23902f0;
        if (j1Var != null) {
            boolean b10 = a8.f30976a.b(2048);
            boolean e10 = i0.f40201a.e();
            boolean z14 = true;
            if (b10 || !e10) {
                z11 = false;
            } else {
                z11 = true;
            }
            if (z10 || this.O || (g0.z() && MfRAMService.R1().V6())) {
                z12 = true;
            } else {
                z12 = false;
            }
            Button button = j1Var.f19678d;
            if (!e10 || z12) {
                z13 = false;
            } else {
                z13 = true;
            }
            x1(2048, button, z13);
            ImageButton imageButton = j1Var.f19679e;
            if (!e10 || !z12) {
                z14 = false;
            }
            x1(1024, imageButton, z14);
            if (z11) {
                com.pokerstars.casinog.views.d.h(j1Var.f19678d, y7.g("@game_root_style", "btnCasino"));
            }
        }
    }

    private final boolean I1(View view) {
        if (view != null) {
            return view.isSelected();
        }
        return false;
    }

    static /* synthetic */ void I2(c7 c7Var, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        c7Var.H2(z10);
    }

    public static final boolean J1() {
        return f23898j0.b();
    }

    /* access modifiers changed from: private */
    public final void J2(long j10) {
        ImageButton imageButton;
        String str;
        j1 j1Var = this.f23902f0;
        if (j1Var != null) {
            imageButton = j1Var.f19680f;
        } else {
            imageButton = null;
        }
        if (j10 == 0) {
            str = "btnChallenges";
        } else {
            str = "btnChallengesNudge";
        }
        com.pokerstars.casinog.views.d.h(imageButton, y7.g("@game_root_style", str));
    }

    private final void K1() {
        int i10;
        String str;
        int i11 = this.X;
        s sVar = this.P;
        if (sVar != null) {
            i10 = sVar.getItemCount();
        } else {
            i10 = 0;
        }
        if (i11 < i10) {
            str = L1(this);
        } else {
            str = "sn.gai.dontsend";
        }
        sd.a.h(str);
    }

    private final void K2() {
        j1 j1Var = this.f23902f0;
        if (j1Var != null) {
            x1(4, j1Var.f19680f, i0.f40201a.f());
        }
    }

    private static final String L1(c7 c7Var) {
        e7 e7Var;
        s sVar = c7Var.P;
        if (sVar != null) {
            e7Var = sVar.Z(c7Var.X);
        } else {
            e7Var = null;
        }
        if (e7Var instanceof r5) {
            return ((r5) e7Var).i0();
        }
        if (e7Var instanceof d8) {
            return ((d8) e7Var).i0();
        }
        if (e7Var instanceof z5) {
            return "sn.the-deal";
        }
        return "sn.gai.dontsend";
    }

    private final void L2() {
        MfLobbyService.n1().g3("gameBurger");
    }

    @NotNull
    public static final c7 M1() {
        return f23898j0.c();
    }

    private final void M2() {
        j1 j1Var = this.f23902f0;
        if (j1Var != null) {
            x1(1, j1Var.A, i0.f40201a.g());
        }
    }

    @NotNull
    public static final c7 N1(Integer num) {
        return f23898j0.d(num);
    }

    private final void N2() {
        boolean z10;
        j1 j1Var = this.f23902f0;
        if (j1Var != null) {
            boolean h10 = i0.f40201a.h();
            Button button = j1Var.f19686l;
            boolean z11 = true;
            if (!h10 || this.O) {
                z10 = false;
            } else {
                z10 = true;
            }
            x1(128, button, z10);
            ImageButton imageButton = j1Var.f19687m;
            if (!h10 || !this.O) {
                z11 = false;
            }
            x1(64, imageButton, z11);
        }
    }

    /* access modifiers changed from: private */
    public static final void O1(RecyclerView recyclerView, int i10) {
        RecyclerView.h adapter = recyclerView.getAdapter();
        if (adapter != null) {
            adapter.notifyItemChanged(i10);
        }
    }

    private final void O2() {
        j1 j1Var = this.f23902f0;
        if (j1Var != null) {
            x1(4096, j1Var.f19689o, i0.f40201a.i());
        }
    }

    /* access modifiers changed from: private */
    public static final void P1(RecyclerView recyclerView, int i10) {
        RecyclerView.h adapter = recyclerView.getAdapter();
        if (adapter != null) {
            adapter.notifyItemChanged(i10);
        }
    }

    private final void P2() {
        vf.b w10;
        PKRSideGameType pKRSideGameType;
        if (MfRAMService.R1().T0() && l1.i() && (w10 = k0.w()) != null) {
            b.a k10 = w10.k();
            ImageView imageView = null;
            if (k10 != null) {
                pKRSideGameType = k10.a();
            } else {
                pKRSideGameType = null;
            }
            boolean u10 = w10.u(pKRSideGameType);
            j1 j1Var = this.f23902f0;
            if (j1Var != null) {
                imageView = j1Var.H;
            }
            x1(32, imageView, u10);
            H2(true);
        }
    }

    /* access modifiers changed from: private */
    public static final void Q1(RecyclerView recyclerView, int i10) {
        RecyclerView.h adapter = recyclerView.getAdapter();
        if (adapter != null) {
            adapter.notifyItemInserted(i10);
        }
    }

    private final void Q2() {
        boolean z10;
        j1 j1Var = this.f23902f0;
        if (j1Var != null) {
            boolean j10 = i0.f40201a.j();
            Button button = j1Var.f19690p;
            boolean z11 = true;
            if (!j10 || this.O) {
                z10 = false;
            } else {
                z10 = true;
            }
            x1(512, button, z10);
            ImageButton imageButton = j1Var.f19691q;
            if (!j10 || !this.O) {
                z11 = false;
            }
            x1(256, imageButton, z11);
        }
    }

    private final void R1() {
        vf.b w10 = k0.w();
        if (w10 != null && w10.w()) {
            F1();
            GameManager.sideGameToggle(Long.parseLong(w10.f()));
        }
    }

    private final void R2() {
        j1 j1Var = this.f23902f0;
        if (j1Var != null) {
            x1(8, j1Var.f19692r, i0.f40201a.k());
        }
    }

    /* access modifiers changed from: private */
    public final void S1(int i10) {
        RecyclerView recyclerView;
        s sVar;
        q2();
        P2();
        boolean z10 = false;
        I2(this, false, 1, (Object) null);
        int size = k0.A().size();
        for (int i11 = 0; i11 < size; i11++) {
            if (!(i11 == i10 || (sVar = this.P) == null)) {
                sVar.d0(i11, false);
            }
        }
        s sVar2 = this.P;
        if (sVar2 != null) {
            sVar2.d0(i10, true);
        }
        s sVar3 = this.P;
        if (sVar3 != null) {
            sVar3.e0(i10);
        }
        j1 j1Var = this.f23902f0;
        if (!(j1Var == null || (recyclerView = j1Var.f19681g) == null)) {
            recyclerView.post(new a6(recyclerView));
        }
        k0 k0Var = k0.f40255a;
        s sVar4 = this.P;
        if (sVar4 != null && sVar4.a0(i10)) {
            z10 = true;
        }
        k0Var.f0(z10);
        x2(this, (StarsRewardInfo) null, 1, (Object) null);
        L2();
    }

    private final void S2() {
        boolean z10;
        int i10;
        int i11;
        j1 j1Var = this.f23902f0;
        if (j1Var != null) {
            boolean z11 = true;
            int i12 = 0;
            if (!g0.z() || !g0.D()) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (!z10 || MfRAMService.R1().V6()) {
                z11 = false;
            }
            ConstraintLayout constraintLayout = j1Var.f19698x;
            if (z11) {
                i10 = 8;
            } else {
                i10 = 0;
            }
            constraintLayout.setVisibility(i10);
            ImageButton imageButton = j1Var.f19683i;
            if (z11) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            imageButton.setVisibility(i11);
            uf.e eVar = uf.e.f40058a;
            if (!eVar.h() || !eVar.d().c() || !z11) {
                i12 = 8;
            }
            j1Var.f19685k.setVisibility(i12);
            j1Var.G.setVisibility(i12);
        }
    }

    /* access modifiers changed from: private */
    public static final void T1(RecyclerView recyclerView) {
        RecyclerView.h adapter = recyclerView.getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
    }

    /* access modifiers changed from: private */
    public static final void U1(j1 j1Var, View view) {
        j1Var.f19694t.openDrawer((View) j1Var.f19700z);
    }

    /* access modifiers changed from: private */
    public static final void V1(j1 j1Var, View view) {
        j1Var.f19694t.openDrawer((View) j1Var.f19700z);
    }

    /* access modifiers changed from: private */
    public static final void W1(c7 c7Var, ImageView imageView, View view) {
        B2(c7Var, imageView, (SessionStatus) null, 2, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void X1(c7 c7Var, Button button, View view) {
        c7Var.m2(true);
        button.setClickable(false);
        button.postDelayed(new r6(button), 500);
    }

    /* access modifiers changed from: private */
    public static final void Y1(Button button) {
        button.setClickable(true);
    }

    /* access modifiers changed from: private */
    public static final void Z1(c7 c7Var, Button button, View view) {
        c7Var.m2(false);
        button.setClickable(false);
        button.postDelayed(new s6(button), 500);
    }

    /* access modifiers changed from: private */
    public static final void a2(Button button) {
        button.setClickable(true);
    }

    /* access modifiers changed from: private */
    public static final void b2(c7 c7Var, ImageButton imageButton, View view) {
        B2(c7Var, imageButton, (SessionStatus) null, 2, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void c2(c7 c7Var, Button button, View view) {
        B2(c7Var, button, (SessionStatus) null, 2, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void d2(c7 c7Var, ImageButton imageButton, View view) {
        B2(c7Var, imageButton, (SessionStatus) null, 2, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void e2(c7 c7Var, Button button, View view) {
        B2(c7Var, button, (SessionStatus) null, 2, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void f2(c7 c7Var, ImageButton imageButton, View view) {
        B2(c7Var, imageButton, (SessionStatus) null, 2, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void g2(c7 c7Var, Button button, View view) {
        B2(c7Var, button, (SessionStatus) null, 2, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void h2(c7 c7Var, ImageButton imageButton, View view) {
        if (view.isSelected()) {
            B2(c7Var, imageButton, (SessionStatus) null, 2, (Object) null);
        } else {
            c7Var.E2();
        }
    }

    /* access modifiers changed from: private */
    public static final void i2(c7 c7Var, View view) {
        c7Var.z2();
    }

    /* access modifiers changed from: private */
    public static final void j2(View view) {
        k0.u((MiniGameInfo) null);
    }

    /* access modifiers changed from: private */
    public static final void k2(c7 c7Var, View view) {
        c7Var.R1();
    }

    /* access modifiers changed from: private */
    public static final void l2(j1 j1Var) {
        RecyclerView.h adapter = j1Var.f19681g.getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
    }

    private final void m2(boolean z10) {
        String str;
        String str2;
        String str3;
        boolean z11 = z10;
        long y10 = k0.f40255a.y();
        if (y10 != 0) {
            r0 r0Var = r0.f40477a;
            if (z11) {
                str = r0Var.y1();
            } else {
                str = r0Var.q();
            }
            String str4 = str;
            r0 r0Var2 = r0.f40477a;
            if (z11) {
                str2 = r0Var2.E1();
            } else {
                str2 = r0Var2.t();
            }
            String str5 = str2;
            if (z11) {
                str3 = "TXTMOB_Would_you_like_to_rebuy_N0_chi_ELL";
            } else {
                str3 = "TXTMOB_Would_you_like_to_add_N0_chips_ELL";
            }
            String r10 = z2.r(str3, str4, str5, (String) null, (String) null, (String) null, 56, (Object) null);
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(r10);
            ArrayList arrayList2 = new ArrayList(2);
            MessageBoxFragment.AlertScreenButton alertScreenButton = new MessageBoxFragment.AlertScreenButton(z2.r("TXTCLI_Confirm", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), "confirm", new t6(z11, y10));
            MessageBoxFragment.AlertScreenButton alertScreenButton2 = new MessageBoxFragment.AlertScreenButton(z2.f31909a.b(), mpsrvConstants.PYRBEButtonNameCancel, (Runnable) null);
            arrayList2.add(alertScreenButton);
            arrayList2.add(alertScreenButton2);
            com.pokerstars.mf.g3.z(j7.g1(new j7(), arrayList, arrayList2, (String) null, 0, (Runnable) null, (List) null, 0, (PKRTableBuyInType) null, (String) null, (String) null, 816, (Object) null), this, Navigator.AnimationType.FADE_IN_OUT, (Navigator.OnCompletedListener) null);
            return;
        }
    }

    /* access modifiers changed from: private */
    public static final void n2(boolean z10, long j10) {
        if (z10) {
            GameManager.rebuy(j10);
        } else {
            GameManager.addOn(j10);
        }
    }

    /* access modifiers changed from: private */
    public final void o2() {
        vf.b w10;
        if (g0.D() && !H1() && getScreenOrientation() == FragmentDelegate.ScreenOrientation.SENSOR && (w10 = k0.w()) != null) {
            if (w10.s() || (w10.w() && MfRAMService.R1().V6() && GameManager.isPortraitThemeSupported(w10.h()))) {
                com.pokerstars.mf.g3.Q(new y6(this), (Navigator.OnCompletedListener) null, 2, (Object) null);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void p2(c7 c7Var) {
        androidx.fragment.app.s activity = c7Var.getActivity();
        if (activity != null) {
            activity.setRequestedOrientation(activity.getResources().getConfiguration().orientation);
        }
    }

    /* access modifiers changed from: private */
    public final void q2() {
        com.pokerstars.mf.g3.Q(new x6(this), (Navigator.OnCompletedListener) null, 2, (Object) null);
        o2();
    }

    /* access modifiers changed from: private */
    public static final void r2(c7 c7Var) {
        c7Var.f23903g0 = k0.f40255a.n();
        androidx.fragment.app.s activity = c7Var.getActivity();
        if (activity != null) {
            activity.setRequestedOrientation(g0.f28667a.c(c7Var.getScreenOrientation()));
        }
    }

    private final void s2() {
        j1 j1Var = this.f23902f0;
        if (j1Var == null) {
            return;
        }
        if (uf.e.f40058a.d().a()) {
            sf.e.o(j1Var.f19684j, k.f23925l);
            sf.e.o(j1Var.f19685k, l.f23926l);
            sf.e.o(j1Var.F, m.f23927l);
            sf.e.o(j1Var.G, n.f23928l);
            return;
        }
        o6 o6Var = new o6();
        j1Var.f19684j.setOnClickListener(o6Var);
        j1Var.f19685k.setOnClickListener(o6Var);
        j1Var.F.setOnClickListener(new p6(this, j1Var));
        j1Var.G.setOnClickListener(new q6(this, j1Var));
    }

    /* access modifiers changed from: private */
    public static final void t2(View view) {
        uf.e.f40058a.i();
    }

    /* access modifiers changed from: private */
    public static final void u2(c7 c7Var, j1 j1Var, View view) {
        c7Var.D2(j1Var.F, 80);
    }

    private final void v1(vf.b bVar) {
        String d10;
        o3 p10;
        float f10;
        boolean z10;
        j1 j1Var;
        LinearLayout linearLayout;
        j1 j1Var2;
        ImageButton imageButton;
        com.pokerstars.mf.m1 g10 = bVar.g();
        if (g10 != null && (d10 = g10.d()) != null && (p10 = s1.p(d10)) != null) {
            boolean z11 = true;
            float d02 = (float) MfLobbyService.n1().d0(true, p10);
            if (!bVar.s() || g0.F() || !g0.z() || !MfRAMService.R1().a3() || !h0.f31202a.o()) {
                f10 = 0.0f;
            } else {
                JsonObject L = w1.L(y7.e().h("pkr-sotd-ingame-style"));
                d02 = w1.q(L, "sotd_burger_margin_left", 4.0f);
                f10 = w1.q(L, "sotd_burger_margin_top", 15.0f);
            }
            if (d02 == 0.0f) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10 && (j1Var2 = this.f23902f0) != null && (imageButton = j1Var2.f19683i) != null && (imageButton.getLayoutParams() instanceof LinearLayout.LayoutParams)) {
                int e10 = g0.e(imageButton.getContext(), d02);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) imageButton.getLayoutParams();
                layoutParams.setMarginStart(e10);
                imageButton.setLayoutParams(layoutParams);
                imageButton.postInvalidate();
            }
            if (f10 != 0.0f) {
                z11 = false;
            }
            if (!z11 && (j1Var = this.f23902f0) != null && (linearLayout = j1Var.E) != null && (linearLayout.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
                int e11 = g0.e(linearLayout.getContext(), f10);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) linearLayout.getLayoutParams();
                marginLayoutParams.setMargins(0, e11, 0, 0);
                linearLayout.setLayoutParams(marginLayoutParams);
                linearLayout.postInvalidate();
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void v2(c7 c7Var, j1 j1Var, View view) {
        c7Var.D2(j1Var.G, 80);
    }

    private final boolean w1(Bundle bundle, String str) {
        if (bundle != null) {
            return bundle.getBoolean(str, false);
        }
        return false;
    }

    /* access modifiers changed from: private */
    public final void w2(StarsRewardInfo starsRewardInfo) {
        j1 j1Var;
        MfTableRewardsWidgetView mfTableRewardsWidgetView;
        boolean z10;
        vf.b w10 = k0.w();
        if (w10 != null && (j1Var = this.f23902f0) != null && (mfTableRewardsWidgetView = j1Var.f19696v) != null) {
            mfTableRewardsWidgetView.f(starsRewardInfo);
            if (mfTableRewardsWidgetView.getVisibility() == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            x1(16, mfTableRewardsWidgetView, z10);
            a8.f30976a.d(16, z10);
            j0(w10);
        }
    }

    private final void x1(int i10, View view, boolean z10) {
        int i11;
        a8.f30976a.c(i10, z10);
        if (view != null) {
            if (z10) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            view.setVisibility(i11);
        }
    }

    static /* synthetic */ void x2(c7 c7Var, StarsRewardInfo starsRewardInfo, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            starsRewardInfo = null;
        }
        c7Var.w2(starsRewardInfo);
    }

    private final void y2(int i10, float f10) {
        if (i10 >= 0 && i10 < k0.A().size()) {
            vf.b bVar = k0.A().get(i10);
            if (bVar.w()) {
                GameManager.setSoundVolume(Long.parseLong(bVar.f()), f10);
            }
        }
    }

    public static /* synthetic */ boolean z1(c7 c7Var, Runnable runnable, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            runnable = null;
        }
        return c7Var.y1(runnable);
    }

    private final void z2() {
        hf.i.j().J("sn.ice");
    }

    public void C(int i10, @NotNull vf.b bVar, boolean z10) {
        this.Y = z10;
        if (!z10 || com.pokerstars.mf.g3.W("GamesControlCenter")) {
            G2();
        } else {
            dismiss();
        }
    }

    public void D(int i10, int i11, boolean z10) {
        ViewPager2 viewPager2;
        j1 j1Var = this.f23902f0;
        if (j1Var != null && (viewPager2 = j1Var.f19695u) != null) {
            if (i10 == i11) {
                S1(i11);
            } else {
                y2(i10, 0.0f);
                s sVar = this.P;
                if (sVar != null) {
                    sVar.notifyDataSetChanged();
                }
                viewPager2.j(i11, this.Q);
            }
            L2();
            y2(i11, 1.0f);
            if (z10) {
                F1();
            }
        }
    }

    public void D0(@NotNull View view, @NotNull androidx.fragment.app.s sVar) {
        g0.M(sVar, view, ld.j1.black, true);
    }

    public final boolean F1() {
        androidx.fragment.app.s activity;
        G1();
        Fragment m02 = getChildFragmentManager().m0(m1.contentOverlayContainer);
        if (m02 == null) {
            return false;
        }
        s0 q10 = getChildFragmentManager().q();
        q10.s(f1.slide_in_down, f1.slide_out_down);
        q10.p(m02);
        q10.j();
        B1(this, (Bundle) null, 1, (Object) null);
        View view = getView();
        if (!(view == null || (activity = getActivity()) == null)) {
            D0(view, activity);
        }
        return true;
    }

    public void G() {
        ImageButton imageButton;
        j1 j1Var = this.f23902f0;
        if (j1Var != null && (imageButton = j1Var.f19679e) != null) {
            B2(this, imageButton, (SessionStatus) null, 2, (Object) null);
        }
    }

    public void J(long j10) {
        Long s10;
        vf.b w10 = k0.w();
        if (w10 != null && w10.w() && (s10 = q.s(w10.f())) != null && s10.longValue() == j10) {
            L2();
        }
    }

    public void K(long j10) {
        k0.a.C0702a.j(this, j10);
    }

    public void L() {
        C2();
    }

    public void S() {
        y6.b bVar;
        if (g0.D()) {
            bVar = y6.b.PUSHED;
        } else {
            bVar = y6.b.DIALOG;
        }
        hf.i.j().g((Fragment) null, u0.J(q.f39874p0.c().U(), bVar));
    }

    public void T(long j10, @NotNull GameManager.Message message) {
        k0.a.C0702a.y(this, j10, message);
    }

    public void V(int i10) {
        s sVar = this.P;
        if (sVar != null) {
            sVar.c0(i10);
        }
    }

    public void W() {
        k0.a.C0702a.t(this);
    }

    public void X() {
        ViewPager2 viewPager2;
        RecyclerView.h adapter;
        j1 j1Var = this.f23902f0;
        if (j1Var != null && (viewPager2 = j1Var.f19695u) != null && (adapter = viewPager2.getAdapter()) != null) {
            adapter.notifyItemChanged(0);
        }
    }

    public void Z(int i10, boolean z10) {
        RecyclerView recyclerView;
        j1 j1Var = this.f23902f0;
        if (j1Var != null && (recyclerView = j1Var.f19681g) != null) {
            recyclerView.post(new u6(recyclerView, i10));
        }
    }

    public void d0(@NotNull vf.b bVar, int i10) {
        RecyclerView recyclerView;
        j1 j1Var = this.f23902f0;
        if (!(j1Var == null || (recyclerView = j1Var.f19681g) == null)) {
            recyclerView.post(new l6(recyclerView, i10));
        }
        q2();
        G2();
        C2();
    }

    public final void dismiss() {
        Fragment m02 = getChildFragmentManager().m0(m1.menuDrawer);
        if (m02 != null) {
            getChildFragmentManager().q().p(m02).j();
        }
        com.pokerstars.mf.g3.f(this, Navigator.AnimationType.SYMMETRIC, new d(this));
    }

    @NotNull
    public FragmentDelegate.ScreenOrientation getScreenOrientation() {
        FragmentDelegate.ScreenOrientation screenOrientation = this.f23903g0;
        if (screenOrientation != null) {
            return screenOrientation;
        }
        if (g0.D()) {
            return FragmentDelegate.ScreenOrientation.SENSOR;
        }
        return g0.s();
    }

    @NotNull
    public String getUniqueCustomFragmentTag() {
        return "MfGameRootFragment";
    }

    public void h0(long j10) {
        vf.b w10 = k0.w();
        if (w10 != null && w10.w() && j10 == Long.parseLong(w10.f())) {
            P2();
        }
    }

    @NotNull
    public String i0() {
        return "sn.gai.dontsend";
    }

    public void j0(@NotNull vf.b bVar) {
        long j10;
        int i10;
        boolean w10 = bVar.w();
        if (w10) {
            j10 = Long.parseLong(bVar.f());
        } else {
            j10 = 0;
        }
        j1 j1Var = this.f23902f0;
        if (j1Var != null) {
            Button button = j1Var.f19688n;
            int i11 = 0;
            if (!w10 || !GameManager.isRebuyOpen(j10)) {
                i10 = 8;
            } else {
                i10 = 0;
            }
            button.setVisibility(i10);
            Button button2 = j1Var.f19677c;
            if (!w10 || !GameManager.isAddOnOpen(j10)) {
                i11 = 8;
            }
            button2.setVisibility(i11);
        }
    }

    public void k0() {
        k0.a.C0702a.w(this);
    }

    public void n0(@NotNull String str) {
        nf.d.f39372a.t(UrlUtils.safeParseUri("MfGameRootFragment", str), this);
    }

    public void o0() {
        dismiss();
    }

    public void onAttach(@NotNull Context context) {
        c7 c7Var;
        Window window;
        super.onAttach(context);
        q2();
        int color = androidx.core.content.a.getColor(context, ld.j1.starsBlack);
        androidx.fragment.app.s activity = getActivity();
        if (!(activity == null || (window = activity.getWindow()) == null)) {
            window.setNavigationBarColor(color);
            window.setStatusBarColor(color);
            View view = getView();
            if (view != null) {
                g0.I(view, window);
            }
        }
        WeakReference<c7> weakReference = f23899k0;
        if (weakReference != null) {
            c7Var = weakReference.get();
        } else {
            c7Var = null;
        }
        if (c7Var == null) {
            f23899k0 = new WeakReference<>(this);
        }
    }

    public boolean onBackPressed() {
        ViewPager2 viewPager2;
        s sVar;
        if (!z1(this, (Runnable) null, 1, (Object) null) && !F1()) {
            if (k1.BACK_TO_LOBBY.on()) {
                dismiss();
            } else {
                j1 j1Var = this.f23902f0;
                if (!(j1Var == null || (viewPager2 = j1Var.f19695u) == null || (sVar = this.P) == null)) {
                    sVar.Y(viewPager2.getCurrentItem());
                }
            }
        }
        return true;
    }

    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        j1 c10 = j1.c(layoutInflater, viewGroup, false);
        this.f23902f0 = c10;
        return c10.b();
    }

    public void onDestroyView() {
        ViewPager2 viewPager2;
        ViewPager2 viewPager22;
        j1 j1Var;
        DrawerLayout drawerLayout;
        f0.y0().getContentResolver().unregisterContentObserver(this.f23905i0);
        k0.T(this);
        DrawerLayout.e eVar = this.S;
        if (!(eVar == null || (j1Var = this.f23902f0) == null || (drawerLayout = j1Var.f19694t) == null)) {
            drawerLayout.removeDrawerListener(eVar);
        }
        this.S = null;
        ViewPager2.i iVar = this.T;
        if (iVar != null) {
            j1 j1Var2 = this.f23902f0;
            if (!(j1Var2 == null || (viewPager22 = j1Var2.f19695u) == null)) {
                viewPager22.n(iVar);
            }
            this.T = null;
        }
        j1 j1Var3 = this.f23902f0;
        if (!(j1Var3 == null || (viewPager2 = j1Var3.f19695u) == null)) {
            viewPager2.setAdapter((RecyclerView.h) null);
        }
        this.P = null;
        Authentication.Listener listener = this.f23901a0;
        if (listener != null) {
            listener.delete();
        }
        this.f23901a0 = null;
        this.f23902f0 = null;
        super.onDestroyView();
    }

    public void onDetach() {
        this.f23904h0 = null;
        WeakReference<c7> weakReference = f23899k0;
        if (weakReference != null) {
            weakReference.clear();
        }
        f23899k0 = null;
        super.onDetach();
    }

    public void onFocusChanged(@NotNull Fragment fragment, boolean z10) {
        k0.a.C0702a.d(this, fragment, z10);
    }

    public void onPause() {
        super.onPause();
        G1();
    }

    public void onResume() {
        super.onResume();
        s sVar = this.P;
        if (sVar != null) {
            sVar.b0();
        }
        G2();
        J2(MfRAMService.R1().O1());
        if (k0.A().size() == 0) {
            dismiss();
        }
    }

    public void onSaveInstanceState(@NotNull Bundle bundle) {
        boolean z10;
        boolean z11;
        boolean z12;
        super.onSaveInstanceState(bundle);
        j1 j1Var = this.f23902f0;
        if (j1Var != null) {
            bundle.putInt("current_item_position", k0.f40255a.x());
            bundle.putBoolean("btn_add_game_is_selected", I1(j1Var.f19676b));
            boolean z13 = false;
            if (I1(j1Var.f19678d) || I1(j1Var.f19679e)) {
                z10 = true;
            } else {
                z10 = false;
            }
            bundle.putBoolean("btn_casino_is_selected", z10);
            if (I1(j1Var.f19690p) || I1(j1Var.f19691q)) {
                z11 = true;
            } else {
                z11 = false;
            }
            bundle.putBoolean("btn_sports_is_selected", z11);
            if (I1(j1Var.f19686l) || I1(j1Var.f19687m)) {
                z12 = true;
            } else {
                z12 = false;
            }
            bundle.putBoolean("btn_poker_is_selected", z12);
            if (I1(j1Var.f19686l) || I1(j1Var.f19689o)) {
                z13 = true;
            }
            bundle.putBoolean("btn_session_summary_is_selected", z13);
        }
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        LinearLayout linearLayout;
        Bundle arguments;
        boolean z10;
        vf.b w10;
        super.onViewCreated(view, bundle);
        if (g0.D()) {
            f0.y0().getContentResolver().registerContentObserver(Settings.System.getUriFor("accelerometer_rotation"), true, this.f23905i0);
        }
        j1 j1Var = this.f23902f0;
        if (j1Var != null) {
            j1Var.f19695u.setUserInputEnabled(false);
            j1Var.D.setPager(j1Var.f19695u);
            if (k0.A().size() == 0 || !MfRAMService.R1().B3()) {
                dismiss();
                return;
            }
            this.P = new s(getChildFragmentManager(), getViewLifecycleOwner().getLifecycle(), getTag());
            this.T = new e(this);
            ViewPager2 viewPager2 = j1Var.f19695u;
            int d10 = i0.f40201a.d() - 1;
            if (d10 <= 0) {
                d10 = -1;
            }
            viewPager2.setOffscreenPageLimit(d10);
            viewPager2.setAdapter(this.P);
            ViewPager2.i iVar = this.T;
            if (iVar != null) {
                viewPager2.g(iVar);
            }
            TableViewHost tableViewHost = j1Var.D;
            tableViewHost.setSwipeEnabled(this.R);
            if (this.R) {
                tableViewHost.setTableSwipeThreshold(MfLobbyService.n1().v3());
                tableViewHost.setTableSwipeVelocityThreshold(MfLobbyService.n1().w3());
            }
            RecyclerView recyclerView = j1Var.f19681g;
            recyclerView.setLayoutManager(new MfLinearLayoutManager(view.getContext(), 0, false));
            recyclerView.setItemAnimator((RecyclerView.m) null);
            recyclerView.setAdapter(new pd.a(k0.A(), a.C0415a.GameButtonTable, new g(this)));
            recyclerView.addItemDecoration(new qd.d(20, 0, 0, 0));
            h hVar = new h(this, j1Var, view);
            j1Var.f19694t.addDrawerListener(hVar);
            this.S = hVar;
            j1Var.f19682h.setOnClickListener(new z6(j1Var));
            ImageButton imageButton = j1Var.f19683i;
            if (k0.A().size() == 1) {
                v1(k0.A().get(0));
            }
            imageButton.setOnClickListener(new e6(j1Var));
            ImageView imageView = j1Var.f19676b;
            imageView.setOnClickListener(new f6(this, imageView));
            Button button = j1Var.f19688n;
            button.setOnClickListener(new g6(this, button));
            Button button2 = j1Var.f19677c;
            button2.setOnClickListener(new h6(this, button2));
            ImageButton imageButton2 = j1Var.f19679e;
            imageButton2.setOnClickListener(new i6(this, imageButton2));
            Button button3 = j1Var.f19678d;
            button3.setOnClickListener(new j6(this, button3));
            ImageButton imageButton3 = j1Var.f19691q;
            imageButton3.setOnClickListener(new k6(this, imageButton3));
            Button button4 = j1Var.f19690p;
            button4.setOnClickListener(new m6(this, button4));
            ImageButton imageButton4 = j1Var.f19687m;
            imageButton4.setOnClickListener(new n6(this, imageButton4));
            Button button5 = j1Var.f19686l;
            button5.setOnClickListener(new a7(this, button5));
            ImageButton imageButton5 = j1Var.f19689o;
            imageButton5.setOnClickListener(new b7(this, imageButton5));
            j1Var.f19680f.setOnClickListener(new b6(this));
            j1Var.f19692r.setOnClickListener(new c6());
            if (MfRAMService.R1().T0() && l1.i()) {
                j1Var.H.setOnClickListener(new d6(this));
            }
            s2();
            S2();
            JsonObject L = w1.L(y7.e().h("game_root_style"));
            com.pokerstars.casinog.views.d.K(view, L);
            E1(L);
            G2();
            J2(MfRAMService.R1().O1());
            if (r0.l2() == null && (arguments = getArguments()) != null) {
                int i10 = arguments.getInt("ARG_SELECTED_ITEM", -1);
                if (i10 < 0 || i10 >= k0.A().size()) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (z10 && (w10 = k0.w()) != null) {
                    vf.b bVar = k0.A().get(i10);
                    if (w10.w() && bVar.y()) {
                        r0.t3(GameManager.getGameTournamentDesc(Long.parseLong(bVar.f())));
                    }
                }
            }
            k0.h(this);
            x2(this, (StarsRewardInfo) null, 1, (Object) null);
            String translate = Translation.translate("TXTCLI_24h_Lockout");
            j1Var.F.setText(translate);
            j1Var.G.setText(translate);
            uf.e eVar = uf.e.f40058a;
            if (eVar.h() && !eVar.g() && f23900l0 && eVar.d().c()) {
                D2(j1Var.F, 80);
                D2(j1Var.G, 80);
            }
            if (g0.z() && MfRAMService.R1().V6() && (linearLayout = j1Var.C) != null) {
                linearLayout.addOnLayoutChangeListener(new i(this));
            }
            if (bundle != null) {
                int i11 = bundle.getInt("current_item_position");
                D(i11, i11, false);
            }
            if (q.f39874p0.c().y()) {
                this.f23901a0 = new f(this, j1Var);
            }
        }
        A1(bundle);
    }

    public void onViewStateRestored(Bundle bundle) {
        super.onViewStateRestored(bundle);
        j1 j1Var = this.f23902f0;
        if (j1Var != null) {
            int i10 = this.X;
            k0 k0Var = k0.f40255a;
            if (i10 != k0Var.x()) {
                j1Var.f19695u.j(k0Var.x(), false);
            }
            x2(this, (StarsRewardInfo) null, 1, (Object) null);
            j1Var.f19681g.post(new v6(j1Var));
        }
    }

    public void p0(long j10, @NotNull GameManager.Message message) {
        k0.a.C0702a.q(this, j10, message);
    }

    public void s0() {
        F1();
    }

    public void t0(boolean z10) {
        k0.a.C0702a.u(this, z10);
    }

    public void w0() {
        ImageButton imageButton;
        j1 j1Var = this.f23902f0;
        if (j1Var != null && (imageButton = j1Var.f19691q) != null) {
            B2(this, imageButton, (SessionStatus) null, 2, (Object) null);
        }
    }

    public void x() {
        ImageButton imageButton;
        j1 j1Var = this.f23902f0;
        if (j1Var != null && (imageButton = j1Var.f19687m) != null) {
            B2(this, imageButton, (SessionStatus) null, 2, (Object) null);
        }
    }

    public final boolean y1(Runnable runnable) {
        j1 j1Var = this.f23902f0;
        if (j1Var == null || !j1Var.f19694t.isDrawerOpen((View) j1Var.f19700z)) {
            return false;
        }
        if (runnable != null) {
            j1Var.f19694t.addDrawerListener(new b(j1Var, runnable, this));
        }
        j1Var.f19694t.closeDrawer((View) j1Var.f19700z);
        return true;
    }

    public void z(int i10) {
        RecyclerView recyclerView;
        j1 j1Var = this.f23902f0;
        if (j1Var != null && (recyclerView = j1Var.f19681g) != null) {
            recyclerView.post(new w6(recyclerView, i10));
        }
    }

    /* access modifiers changed from: protected */
    @NotNull
    public t6 z0() {
        return new c(this);
    }
}
