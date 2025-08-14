package com.pokerstars.casinog.fragments;

import ae.s1;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.fragments.x7;
import com.pokerstars.casinog.fragments.yc;
import com.pokerstars.casinog.views.MfBottomBarContainer;
import com.pokerstars.mf.MfPreferencesDelegate;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.f4;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.k1;
import com.pokerstars.mf.l1;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.v1;
import com.pokerstars.mf.v6;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y6;
import com.pokerstars.mf.y7;
import com.pokerstars.mf.z;
import com.pokerstars.mpbba.api.FragmentDelegate;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.impl.utils.Notifications;
import com.pokerstars.mpsrv.Error;
import com.pokerstars.mpsrv.PYRLoginAction;
import de.h0;
import de.u0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import jf.a;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import ld.f0;
import ld.m1;
import ld.o1;
import le.a0;
import le.n;
import nd.y;
import org.jetbrains.annotations.NotNull;
import tf.q;
import we.g0;
import we.l;
import ze.x0;

public final class u7 extends x7 implements yc.e {
    @NotNull
    public static final a N0 = new a((DefaultConstructorMarker) null);
    private static boolean O0;
    private x0 E0;
    /* access modifiers changed from: private */
    public boolean F0;
    /* access modifiers changed from: private */
    public boolean G0;
    /* access modifiers changed from: private */
    public boolean H0;
    private int I0;
    private MfPreferencesDelegate J0;
    @NotNull
    private final Notifications.Listener K0 = new q7(this);
    private boolean L0;
    private long M0;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static final class b implements x0.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f24567a;

        b(View view) {
            this.f24567a = view;
        }

        public void a(boolean z10) {
            f4.f31157e.a().z("mfprefs_was_promo_tooltip_shown", true);
            if (z10) {
                this.f24567a.performClick();
            }
        }

        public void b() {
        }
    }

    public static final class c extends y {

        /* renamed from: q  reason: collision with root package name */
        final /* synthetic */ s1 f24568q;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(u7 u7Var, s1 s1Var) {
            super(u7Var);
            this.f24568q = s1Var;
        }

        public boolean F(long j10) {
            boolean z10;
            ArrayList<MfBottomBarContainer.a> childViews = this.f24568q.f20164c.getChildViews();
            if (!(childViews instanceof Collection) || !childViews.isEmpty()) {
                for (MfBottomBarContainer.a e10 : childViews) {
                    if (e10.e() == j10) {
                        z10 = true;
                        continue;
                    } else {
                        z10 = false;
                        continue;
                    }
                    if (z10) {
                        return true;
                    }
                }
            }
            return false;
        }

        @NotNull
        public Fragment G(int i10) {
            String str;
            h0 h0Var = h0.f25008a;
            n a10 = this.f24568q.f20164c.getChildViews().get(i10).a();
            if (a10 == null || (str = a10.c()) == null) {
                str = "";
            }
            return h0Var.a(str);
        }

        public int getItemCount() {
            return this.f24568q.f20164c.getChildViews().size();
        }

        public long getItemId(int i10) {
            return this.f24568q.f20164c.getChildViews().get(i10).e();
        }
    }

    public static final class d extends MfPreferencesDelegate {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ u7 f24569a;

        d(u7 u7Var) {
            this.f24569a = u7Var;
        }

        public void c(@NotNull String str) {
            if (Intrinsics.a("mfprefs_exchange_tab_selected", str)) {
                this.f24569a.d2();
            }
        }
    }

    public static final class e implements Navigator.OnCompletedListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ u7 f24570a;

        e(u7 u7Var) {
            this.f24570a = u7Var;
        }

        public void onCompleted(@NotNull Navigator.ActionResult actionResult) {
            this.f24570a.Q1("sn.promo.rewards");
        }
    }

    public static final class f extends t6 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ u7 f24571a;

        f(u7 u7Var) {
            this.f24571a = u7Var;
        }

        /* access modifiers changed from: private */
        public static final void e0(u7 u7Var, MfBottomBarContainer mfBottomBarContainer, int i10) {
            a0 i11;
            if (u7Var.getView() != null && (i11 = mfBottomBarContainer.i(i10)) != null) {
                boolean unused = u7Var.w2(i11);
            }
        }

        public void H(@NotNull String str) {
            this.f24571a.G1();
            this.f24571a.d2();
        }

        public void I() {
            s1 m12;
            MfBottomBarContainer mfBottomBarContainer;
            this.f24571a.T1(-1);
            if ((this.f24571a.G0 || this.f24571a.H0) && (m12 = this.f24571a.m1()) != null && (mfBottomBarContainer = m12.f20164c) != null) {
                mfBottomBarContainer.i(this.f24571a.A1());
            }
        }

        public void J() {
            MfBottomBarContainer mfBottomBarContainer;
            String str;
            int i10;
            ViewPager2 viewPager2;
            this.f24571a.G1();
            s1 m12 = this.f24571a.m1();
            if (m12 != null && (mfBottomBarContainer = m12.f20164c) != null) {
                u7 u7Var = this.f24571a;
                if (u7Var.getView() != null) {
                    x7.b bVar = x7.A0;
                    l<Integer, String> d10 = bVar.d();
                    n a10 = mfBottomBarContainer.getChildViews().get(0).a();
                    if (a10 == null || (str = a10.c()) == null) {
                        str = "";
                    }
                    Integer b10 = d10.b(str);
                    if (b10 != null) {
                        i10 = b10.intValue();
                    } else {
                        i10 = -1;
                    }
                    if (i10 != -1) {
                        mfBottomBarContainer.i(i10);
                        bVar.i(i10);
                        s1 m13 = u7Var.m1();
                        if (!(m13 == null || (viewPager2 = m13.f20170i) == null)) {
                            viewPager2.j(0, false);
                        }
                        u7Var.F0 = false;
                    }
                }
            }
        }

        public void U(int i10) {
            MfBottomBarContainer mfBottomBarContainer;
            s1 m12 = this.f24571a.m1();
            if (m12 != null && (mfBottomBarContainer = m12.f20164c) != null) {
                mfBottomBarContainer.j(i10 > 0 ? 0 : 8);
            }
        }

        public void Z() {
            MfBottomBarContainer mfBottomBarContainer;
            if (-1 != this.f24571a.u1()) {
                int u12 = this.f24571a.u1();
                this.f24571a.T1(-1);
                s1 m12 = this.f24571a.m1();
                if (m12 != null && (mfBottomBarContainer = m12.f20164c) != null) {
                    mfBottomBarContainer.postDelayed(new v7(this.f24571a, mfBottomBarContainer, u12), 200);
                }
            }
        }

        public void b0(@NotNull Error error, @NotNull PYRLoginAction pYRLoginAction, @NotNull String str) {
            if (pYRLoginAction != PYRLoginAction.PYRLA_RequestPin && pYRLoginAction != PYRLoginAction.PYRLA_RequestPinTemp && pYRLoginAction != PYRLoginAction.PYRLA_RequestRSA && pYRLoginAction != PYRLoginAction.PYRLA_RequestRevalidation && pYRLoginAction != PYRLoginAction.PYRLA_RequestDateOfBirth) {
                this.f24571a.T1(-1);
            }
        }
    }

    static final class g extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ u7 f24572l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ a0 f24573m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        g(u7 u7Var, a0 a0Var) {
            super(0);
            this.f24572l = u7Var;
            this.f24573m = a0Var;
        }

        public final void invoke() {
            u7.p2(this.f24572l, this.f24573m, false, 2, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public static final void A2(u7 u7Var, Bundle bundle, Fragment fragment) {
        Fragment m10 = g3.m();
        Unit unit = null;
        if (m10 != null) {
            if (!g3.u(m10)) {
                g3.l(m10, (Navigator.AnimationType) null, new e(u7Var), 2, (Object) null);
            } else {
                u7Var.Q1("sn.promo.rewards");
            }
            unit = Unit.f39065a;
        }
        if (unit == null) {
            u7Var.Q1("sn.promo.rewards");
        }
    }

    private final boolean C2(a0 a0Var, boolean z10) {
        String str;
        String str2;
        MfBottomBarContainer mfBottomBarContainer;
        String str3;
        boolean z11;
        MfBottomBarContainer mfBottomBarContainer2;
        ArrayList<MfBottomBarContainer.a> childViews;
        String str4;
        int i10;
        s1 m12;
        ViewPager2 viewPager2;
        n a10 = a0Var.a();
        T t10 = null;
        if (a10 != null) {
            str = a10.e();
        } else {
            str = null;
        }
        if (str == null) {
            return false;
        }
        s1 m13 = m1();
        int i11 = -1;
        String str5 = "";
        int i12 = 8;
        if (!(m13 == null || (mfBottomBarContainer2 = m13.f20164c) == null || (childViews = mfBottomBarContainer2.getChildViews()) == null)) {
            int i13 = 0;
            for (T next : childViews) {
                int i14 = i13 + 1;
                if (i13 < 0) {
                    r.t();
                }
                n a11 = ((MfBottomBarContainer.a) next).a();
                if (a11 == null || (str4 = a11.c()) == null) {
                    str4 = str5;
                }
                Integer b10 = x7.A0.d().b(str4);
                if (b10 != null) {
                    i10 = b10.intValue();
                } else {
                    i10 = -1;
                }
                if (!(i10 != 8 || (m12 = m1()) == null || (viewPager2 = m12.f20170i) == null)) {
                    viewPager2.j(i13, false);
                }
                i13 = i14;
            }
        }
        n a12 = a0Var.a();
        if (a12 != null) {
            str2 = a12.e();
        } else {
            str2 = null;
        }
        Iterator<T> it = getChildFragmentManager().A0().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            T next2 = it.next();
            if (((Fragment) next2) instanceof u0) {
                t10 = next2;
                break;
            }
        }
        Fragment fragment = (Fragment) t10;
        if (fragment instanceof u0) {
            n a13 = a0Var.a();
            if (a13 == null || (str3 = a13.c()) == null) {
                str3 = str5;
            }
            x7.b bVar = x7.A0;
            Integer b11 = bVar.d().b(str3);
            if (b11 != null) {
                i11 = b11.intValue();
            }
            if (i11 == bVar.b()) {
                z11 = true;
            } else {
                z11 = false;
            }
            bVar.i(i11);
            if (str2 != null) {
                int hashCode = str2.hashCode();
                if (hashCode != 94765) {
                    if (hashCode != 3208415) {
                        if (hashCode == 292734685 && str2.equals("your.bets")) {
                            sd.a.h(B1(8) + "." + str2);
                            this.I0 = bVar.b();
                            if (z10) {
                                u0.U0((u0) fragment, str2, this, (Integer) null, 4, (Object) null);
                            }
                        }
                    } else if (str2.equals("home")) {
                        if (!v1.h()) {
                            sd.a.h(B1(8));
                        }
                        if (z10) {
                            u0 u0Var = (u0) fragment;
                            if (!z11 || !k1.SPORTS_SECOND_TAP.on()) {
                                i12 = this.I0;
                            }
                            u0Var.T0(str2, this, Integer.valueOf(i12));
                        }
                        return false;
                    }
                } else if (str2.equals("a.z")) {
                    sd.a.h(B1(8) + "." + str2);
                    this.I0 = bVar.b();
                    if (z10) {
                        u0.U0((u0) fragment, str2, this, (Integer) null, 4, (Object) null);
                    }
                }
            }
        }
        s1 m14 = m1();
        if (!(m14 == null || (mfBottomBarContainer = m14.f20164c) == null)) {
            String d10 = a0Var.d();
            if (d10 != null) {
                str5 = d10;
            }
            mfBottomBarContainer.setItemSelected(str5);
        }
        return true;
    }

    /* access modifiers changed from: private */
    public static final void D2(MfBottomBarContainer mfBottomBarContainer) {
        mfBottomBarContainer.invalidate();
    }

    private final void o2(a0 a0Var, boolean z10) {
        String str;
        int i10;
        int A1 = A1();
        x7.b bVar = x7.A0;
        if (!(A1 == bVar.b() || bVar.b() == 7)) {
            V1(bVar.b());
        }
        this.F0 = C2(a0Var, z10);
        n a10 = a0Var.a();
        if (a10 == null || (str = a10.c()) == null) {
            str = "";
        }
        Integer b10 = bVar.d().b(str);
        if (b10 != null) {
            i10 = b10.intValue();
        } else {
            i10 = -1;
        }
        bVar.i(i10);
        W0(true);
        if (!this.F0) {
            w2(a0Var);
        }
    }

    static /* synthetic */ void p2(u7 u7Var, a0 a0Var, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        u7Var.o2(a0Var, z10);
    }

    private final void q2() {
        MfBottomBarContainer mfBottomBarContainer;
        View view = null;
        if (!f4.k(f4.f31157e.a(), "mfprefs_was_promo_tooltip_shown", false, 2, (Object) null) && !k1.PROMOTION_AND_REWARDS_COACH_MARK.off() && this.E0 == null) {
            s1 m12 = m1();
            if (!(m12 == null || (mfBottomBarContainer = m12.f20164c) == null)) {
                view = mfBottomBarContainer.g(16);
            }
            JsonObject L = w1.L(y7.e().h("promo-rewards-popup-dialog-style"));
            if (view != null) {
                x0.a f10 = new x0.a(requireContext(), view).g(48).j().i(o1.promo_rewards_tooltip_popup_layout).e().f();
                f10.k(L);
                f10.h(new b(view));
                x0 a10 = f10.a();
                this.E0 = a10;
                if (a10 != null) {
                    a10.r();
                }
            }
        }
    }

    public static /* synthetic */ boolean s2(u7 u7Var, Integer num, a0 a0Var, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = null;
        }
        if ((i10 & 2) != 0) {
            a0Var = null;
        }
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        return u7Var.r2(num, a0Var, z10);
    }

    private final int t2(int i10) {
        switch (i10) {
            case 5:
            case 13:
                return m1.tab_poker;
            case 6:
            case 15:
                return m1.tab_casino;
            case 7:
                return m1.tab_ice;
            case 8:
                return m1.tab_sports;
            case 9:
                return m1.tab_sports_a_z;
            case 10:
                return m1.tab_sports_bets;
            case 11:
                return m1.tab_account;
            case 16:
                return m1.tab_pnr;
            default:
                return View.generateViewId();
        }
    }

    private final void v2(boolean z10) {
        s1 m12 = m1();
        if (m12 == null) {
            return;
        }
        if (z10) {
            m12.f20164c.setVisibility(0);
            m12.f20163b.setVisibility(4);
            return;
        }
        m12.f20164c.setVisibility(8);
        m12.f20163b.setVisibility(8);
    }

    /* access modifiers changed from: private */
    public final boolean w2(a0 a0Var) {
        boolean z10;
        boolean z11;
        String str;
        boolean z12;
        y yVar;
        Fragment Y;
        x7.b bVar = x7.A0;
        if (bVar.b() == 7 || bVar.b() == 16) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.G0 = z10;
        if (!q.f39874p0.c().C0() || bVar.b() != 6) {
            z11 = false;
        } else {
            z11 = true;
        }
        this.H0 = z11;
        sd.c cVar = sd.c.f28159a;
        n a10 = a0Var.a();
        if (a10 == null || (str = a10.c()) == null) {
            str = "";
        }
        cVar.E(str);
        d2();
        s1 m12 = m1();
        if (m12 != null) {
            if (bVar.b() == 4) {
                z12 = true;
            } else {
                z12 = false;
            }
            int id2 = m12.f20171j.getCurrentView().getId();
            int i10 = 0;
            int i11 = 0;
            for (T next : m12.f20164c.getChildViews()) {
                int i12 = i10 + 1;
                if (i10 < 0) {
                    r.t();
                }
                if (Intrinsics.a(a0Var.d(), ((MfBottomBarContainer.a) next).d())) {
                    i11 = i10;
                }
                i10 = i12;
            }
            int A1 = A1();
            x7.b bVar2 = x7.A0;
            if (A1 == bVar2.b()) {
                RecyclerView.h adapter = m12.f20170i.getAdapter();
                if (adapter instanceof y) {
                    yVar = (y) adapter;
                } else {
                    yVar = null;
                }
                if (!(yVar == null || (Y = yVar.Y(i11)) == null || !(Y instanceof a8))) {
                    ((a8) Y).v0();
                }
            }
            m12.f20164c.i(bVar2.b());
            if (z12 && id2 != m1.poker_tab_more) {
                m12.f20171j.setInAnimation(s1());
                m12.f20171j.setOutAnimation(r1());
                m12.f20171j.showNext();
            } else if (!z12 && id2 == m1.poker_tab_more) {
                m12.f20170i.j(i11, false);
                m12.f20171j.setInAnimation(r1());
                m12.f20171j.setOutAnimation(t1());
                m12.f20171j.showPrevious();
            } else if (i11 == m12.f20170i.getCurrentItem() && !y1()) {
                return false;
            } else {
                v6 e10 = y6.d().e(B1(bVar2.b()));
                if (e10 != null) {
                    if (e10.f(1) && !MfRAMService.R1().B3()) {
                        jf.l.R(jf.l.f38944o.a(), false, (a.C0674a) null, 2, (Object) null);
                        T1(bVar2.b());
                        return false;
                    } else if (!e10.a()) {
                        return false;
                    }
                }
                if (bVar2.b() == 7 && g0.F()) {
                    M1();
                    return true;
                } else if (bVar2.b() != 6 || !q.f39874p0.c().C0()) {
                    m12.f20170i.j(i11, false);
                } else {
                    N1();
                    return true;
                }
            }
        }
        U1(false);
        X1(false);
        return true;
    }

    /* access modifiers changed from: private */
    public static final void x2(boolean z10, u7 u7Var) {
        if (z10) {
            u7Var.q2();
            return;
        }
        x0 x0Var = u7Var.E0;
        if (x0Var != null) {
            x0Var.i();
        }
        u7Var.E0 = null;
    }

    /* access modifiers changed from: private */
    public static final void y2(s1 s1Var) {
        x7.A0.i(8);
        s1Var.f20164c.i(8);
    }

    /* access modifiers changed from: private */
    public static final void z2(u7 u7Var, View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        u7Var.L0 = false;
    }

    public final void B2() {
        String str;
        int i10;
        y yVar;
        Fragment Y;
        s1 m12 = m1();
        if (m12 != null) {
            int i11 = 0;
            for (T next : m12.f20164c.getChildViews()) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    r.t();
                }
                n a10 = ((MfBottomBarContainer.a) next).a();
                if (a10 == null || (str = a10.c()) == null) {
                    str = "";
                }
                Integer b10 = x7.A0.d().b(str);
                if (b10 != null) {
                    i10 = b10.intValue();
                } else {
                    i10 = -1;
                }
                if (i10 == 8) {
                    RecyclerView.h adapter = m12.f20170i.getAdapter();
                    if (adapter instanceof y) {
                        yVar = (y) adapter;
                    } else {
                        yVar = null;
                    }
                    if (!(yVar == null || (Y = yVar.Y(i11)) == null || !(Y instanceof u0))) {
                        ((u0) Y).X0();
                    }
                }
                i11 = i12;
            }
        }
    }

    public void E() {
        s1 m12 = m1();
        if (m12 != null) {
            f0.M.postDelayed(new t7(m12), 400);
        }
    }

    public void Q1(@NotNull String str) {
        Integer b10 = x7.A0.d().b(str);
        if (b10 != null) {
            s2(this, b10, (a0) null, false, 2, (Object) null);
        }
    }

    public void S1() {
        super.S1();
        W1(new f(this));
    }

    public void Z1(boolean z10) {
        MfBottomBarContainer mfBottomBarContainer;
        int i10;
        s1 m12 = m1();
        if (!(m12 == null || (mfBottomBarContainer = m12.f20164c) == null)) {
            if (z10) {
                i10 = 0;
            } else {
                i10 = 8;
            }
            mfBottomBarContainer.setVisibility(i10);
        }
        super.Z1(z10);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:87:0x018e, code lost:
        if (kotlin.jvm.internal.Intrinsics.a(((com.pokerstars.casinog.views.MfBottomBarContainer.a) r3.get(r8)).d(), r10.d()) == false) goto L_0x0172;
     */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x016b  */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x019b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void d2() {
        /*
            r18 = this;
            r0 = r18
            boolean r1 = r0.L0
            if (r1 == 0) goto L_0x0014
            long r1 = java.lang.System.currentTimeMillis()
            long r3 = r0.M0
            long r1 = r1 - r3
            r3 = 500(0x1f4, double:2.47E-321)
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 >= 0) goto L_0x0014
            return
        L_0x0014:
            androidx.fragment.app.s r1 = r18.getActivity()
            if (r1 == 0) goto L_0x026e
            boolean r2 = r1.isFinishing()
            if (r2 != 0) goto L_0x026e
            boolean r1 = r1.isDestroyed()
            if (r1 != 0) goto L_0x026e
            ae.s1 r1 = r18.m1()
            if (r1 == 0) goto L_0x026e
            com.pokerstars.casinog.views.MfBottomBarContainer r1 = r1.f20164c
            if (r1 == 0) goto L_0x026e
            r2 = 1
            r0.L0 = r2
            long r3 = java.lang.System.currentTimeMillis()
            r0.M0 = r3
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.ArrayList r4 = r1.getChildViews()
            r3.addAll(r4)
            r1.removeAllViews()
            com.pokerstars.mf.MfLobbyService r4 = com.pokerstars.mf.MfLobbyService.n1()
            java.lang.String r5 = "pkr-lobby-menu"
            java.util.List r4 = r4.S1(r5)
            java.util.Iterator r4 = r4.iterator()
            r5 = 0
            r6 = 1
            r7 = 0
            r8 = 0
        L_0x005a:
            boolean r9 = r4.hasNext()
            if (r9 == 0) goto L_0x01c9
            java.lang.Object r9 = r4.next()
            le.b0 r9 = (le.b0) r9
            boolean r10 = r9.g()
            if (r10 == 0) goto L_0x005a
            java.util.List r9 = r9.b()
            if (r9 != 0) goto L_0x0076
            java.util.List r9 = kotlin.collections.r.j()
        L_0x0076:
            java.util.Iterator r9 = r9.iterator()
        L_0x007a:
            boolean r10 = r9.hasNext()
            if (r10 == 0) goto L_0x005a
            java.lang.Object r10 = r9.next()
            le.a0 r10 = (le.a0) r10
            le.n r11 = r10.a()
            r12 = 0
            if (r11 == 0) goto L_0x0092
            java.lang.String r11 = r11.c()
            goto L_0x0093
        L_0x0092:
            r11 = r12
        L_0x0093:
            java.lang.Object[] r13 = new java.lang.Object[r5]
            boolean r13 = we.j.d(r11, r13)
            if (r13 == 0) goto L_0x01c1
            if (r11 == 0) goto L_0x00aa
            com.pokerstars.casinog.fragments.x7$b r13 = com.pokerstars.casinog.fragments.x7.A0
            we.l r13 = r13.d()
            java.lang.Object r11 = r13.b(r11)
            java.lang.Integer r11 = (java.lang.Integer) r11
            goto L_0x00ab
        L_0x00aa:
            r11 = r12
        L_0x00ab:
            if (r11 == 0) goto L_0x01c1
            le.n r13 = r10.a()
            if (r13 == 0) goto L_0x00b8
            boolean r13 = r13.b()
            goto L_0x00b9
        L_0x00b8:
            r13 = 0
        L_0x00b9:
            boolean r14 = r10.g()
            if (r14 == 0) goto L_0x01c1
            if (r13 != 0) goto L_0x01c1
            java.util.ArrayList r13 = r1.getChildViews()
            int r13 = r13.size()
            if (r13 > r8) goto L_0x00cd
            r13 = r12
            goto L_0x00d7
        L_0x00cd:
            java.util.ArrayList r13 = r1.getChildViews()
            java.lang.Object r13 = r13.get(r8)
            com.pokerstars.casinog.views.MfBottomBarContainer$a r13 = (com.pokerstars.casinog.views.MfBottomBarContainer.a) r13
        L_0x00d7:
            if (r13 == 0) goto L_0x00ed
            java.lang.String r13 = r13.d()
            java.lang.String r14 = r10.d()
            boolean r13 = kotlin.jvm.internal.Intrinsics.a(r13, r14)
            if (r13 != 0) goto L_0x00e8
            goto L_0x00ed
        L_0x00e8:
            r16 = r4
            r4 = 1
            goto L_0x01be
        L_0x00ed:
            boolean r13 = r1.f(r10)
            if (r13 != 0) goto L_0x0191
            com.pokerstars.casinog.fragments.x7$b r13 = com.pokerstars.casinog.fragments.x7.A0
            we.l r14 = r13.d()
            le.n r15 = r10.a()
            if (r15 == 0) goto L_0x0105
            java.lang.String r15 = r15.c()
            if (r15 != 0) goto L_0x0107
        L_0x0105:
            java.lang.String r15 = ""
        L_0x0107:
            java.lang.Object r14 = r14.b(r15)
            java.lang.Integer r14 = (java.lang.Integer) r14
            if (r14 == 0) goto L_0x0114
            int r14 = r14.intValue()
            goto L_0x0115
        L_0x0114:
            r14 = -1
        L_0x0115:
            int r13 = r13.b()
            if (r13 != r14) goto L_0x011d
            r13 = 1
            goto L_0x011e
        L_0x011d:
            r13 = 0
        L_0x011e:
            if (r13 == 0) goto L_0x0121
            r6 = 0
        L_0x0121:
            com.pokerstars.casinog.views.MfBottomBarContainer$a$a r15 = com.pokerstars.casinog.views.MfBottomBarContainer.a.A
            com.pokerstars.casinog.fragments.u7$g r2 = new com.pokerstars.casinog.fragments.u7$g
            r2.<init>(r0, r10)
            com.pokerstars.casinog.views.MfBottomBarContainer$a r2 = r15.a(r14, r10, r2, r13)
            r15 = 9
            if (r14 == r15) goto L_0x0144
            r15 = 10
            if (r14 == r15) goto L_0x0144
            int r12 = r0.t2(r14)
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            r1.d(r2, r12)
            r16 = r4
            r17 = r6
            goto L_0x0167
        L_0x0144:
            com.pokerstars.mf.f4$b r15 = com.pokerstars.mf.f4.f31157e
            com.pokerstars.mf.f4 r15 = r15.a()
            r16 = r4
            r4 = 2
            r17 = r6
            java.lang.String r6 = "mfprefs_exchange_tab_selected"
            boolean r4 = com.pokerstars.mf.f4.k(r15, r6, r5, r4, r12)
            if (r4 != 0) goto L_0x0163
            int r4 = r0.t2(r14)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r1.d(r2, r4)
            goto L_0x0167
        L_0x0163:
            if (r13 == 0) goto L_0x0167
            r6 = 1
            goto L_0x0169
        L_0x0167:
            r6 = r17
        L_0x0169:
            if (r7 != 0) goto L_0x0193
            int r2 = r3.size()
            if (r8 < r2) goto L_0x0174
            r4 = 1
        L_0x0172:
            r7 = 1
            goto L_0x0194
        L_0x0174:
            boolean r2 = r3.isEmpty()
            r4 = 1
            r2 = r2 ^ r4
            if (r2 == 0) goto L_0x0194
            java.lang.Object r2 = r3.get(r8)
            com.pokerstars.casinog.views.MfBottomBarContainer$a r2 = (com.pokerstars.casinog.views.MfBottomBarContainer.a) r2
            java.lang.String r2 = r2.d()
            java.lang.String r10 = r10.d()
            boolean r2 = kotlin.jvm.internal.Intrinsics.a(r2, r10)
            if (r2 != 0) goto L_0x0194
            goto L_0x0172
        L_0x0191:
            r16 = r4
        L_0x0193:
            r4 = 1
        L_0x0194:
            r2 = 4
            int r10 = r11.intValue()
            if (r10 != r2) goto L_0x01be
            androidx.fragment.app.FragmentManager r2 = r18.getChildFragmentManager()
            int r10 = ld.m1.poker_tab_more
            androidx.fragment.app.Fragment r2 = r2.m0(r10)
            boolean r2 = r2 instanceof de.n0
            if (r2 != 0) goto L_0x01be
            de.n0$a r2 = de.n0.f25059r0
            de.n0 r2 = r2.a()
            androidx.fragment.app.FragmentManager r11 = r18.getChildFragmentManager()
            androidx.fragment.app.s0 r11 = r11.q()
            androidx.fragment.app.s0 r2 = r11.q(r10, r2)
            r2.i()
        L_0x01be:
            int r8 = r8 + 1
            goto L_0x01c4
        L_0x01c1:
            r16 = r4
            r4 = 1
        L_0x01c4:
            r4 = r16
            r2 = 1
            goto L_0x007a
        L_0x01c9:
            r4 = 1
            if (r6 == 0) goto L_0x01e8
            com.pokerstars.casinog.fragments.x7$b r2 = com.pokerstars.casinog.fragments.x7.A0
            boolean r6 = com.pokerstars.mf.l1.h()
            if (r6 == 0) goto L_0x01d6
            r6 = 6
            goto L_0x01e1
        L_0x01d6:
            boolean r6 = com.pokerstars.mf.l1.j()
            if (r6 == 0) goto L_0x01df
            r6 = 8
            goto L_0x01e1
        L_0x01df:
            r6 = 13
        L_0x01e1:
            r2.i(r6)
            r1.h()
            r7 = 1
        L_0x01e8:
            int r2 = r3.size()
            java.util.ArrayList r3 = r1.getChildViews()
            int r3 = r3.size()
            if (r2 == r3) goto L_0x01f7
            r7 = 1
        L_0x01f7:
            if (r7 == 0) goto L_0x025f
            com.pokerstars.mf.MfRAMService r2 = com.pokerstars.mf.MfRAMService.R1()
            int r2 = r2.E2()
            r0.l1(r2)
            java.util.ArrayList r2 = r1.getChildViews()
            java.util.Iterator r2 = r2.iterator()
            r3 = 0
        L_0x020d:
            boolean r6 = r2.hasNext()
            if (r6 == 0) goto L_0x0257
            java.lang.Object r6 = r2.next()
            int r7 = r3 + 1
            if (r3 >= 0) goto L_0x021e
            kotlin.collections.r.t()
        L_0x021e:
            com.pokerstars.casinog.views.MfBottomBarContainer$a r6 = (com.pokerstars.casinog.views.MfBottomBarContainer.a) r6
            java.lang.Integer r6 = r6.E()
            com.pokerstars.casinog.fragments.x7$b r8 = com.pokerstars.casinog.fragments.x7.A0
            int r8 = r8.b()
            if (r6 != 0) goto L_0x022d
            goto L_0x0255
        L_0x022d:
            int r6 = r6.intValue()
            if (r6 != r8) goto L_0x0255
            ae.s1 r6 = r18.m1()
            if (r6 == 0) goto L_0x0245
            androidx.viewpager2.widget.ViewPager2 r6 = r6.f20170i
            if (r6 == 0) goto L_0x0245
            int r6 = r6.getCurrentItem()
            if (r6 != r3) goto L_0x0245
            r6 = 1
            goto L_0x0246
        L_0x0245:
            r6 = 0
        L_0x0246:
            if (r6 != 0) goto L_0x0255
            ae.s1 r6 = r18.m1()
            if (r6 == 0) goto L_0x0255
            androidx.viewpager2.widget.ViewPager2 r6 = r6.f20170i
            if (r6 == 0) goto L_0x0255
            r6.j(r3, r5)
        L_0x0255:
            r3 = r7
            goto L_0x020d
        L_0x0257:
            com.pokerstars.casinog.fragments.p7 r2 = new com.pokerstars.casinog.fragments.p7
            r2.<init>(r1)
            r1.post(r2)
        L_0x025f:
            boolean r2 = we.g0.D()
            if (r2 == 0) goto L_0x026e
            boolean r2 = com.pokerstars.mf.l1.i()
            if (r2 == 0) goto L_0x026e
            r1.k()
        L_0x026e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.casinog.fragments.u7.d2():void");
    }

    @NotNull
    public String getScreenName() {
        MfBottomBarContainer mfBottomBarContainer;
        x7.b bVar = x7.A0;
        if (bVar.b() != 0) {
            s1 m12 = m1();
            if (m12 != null) {
                mfBottomBarContainer = m12.f20164c;
            } else {
                mfBottomBarContainer = null;
            }
            if (mfBottomBarContainer != null) {
                return B1(bVar.b());
            }
        }
        return super.i0();
    }

    public void k1() {
        MfBottomBarContainer mfBottomBarContainer;
        s1 m12 = m1();
        if (m12 != null && (mfBottomBarContainer = m12.f20164c) != null) {
            mfBottomBarContainer.j(4);
        }
    }

    public void l1(int i10) {
        MfBottomBarContainer mfBottomBarContainer;
        int i11;
        k1();
        s1 m12 = m1();
        if (m12 != null && (mfBottomBarContainer = m12.f20164c) != null) {
            if (i10 > 0) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            mfBottomBarContainer.j(i11);
        }
    }

    public void onAttachFragment(@NotNull Fragment fragment) {
        super.onAttachFragment(fragment);
        if ((fragment instanceof h0.b) && O0) {
            d2();
            O0 = false;
        }
    }

    public void onConfigurationChanged(@NotNull Configuration configuration) {
        x0 x0Var = this.E0;
        if (x0Var != null) {
            x0Var.i();
        }
        this.E0 = null;
        q2();
        super.onConfigurationChanged(configuration);
    }

    public void onCreate(Bundle bundle) {
        int i10;
        super.onCreate(bundle);
        x7.b bVar = x7.A0;
        if (bundle != null) {
            i10 = bundle.getInt("saved_tab_id");
        } else if (l1.h()) {
            i10 = 6;
        } else if (l1.i()) {
            i10 = 5;
        } else if (l1.j()) {
            i10 = 8;
        } else {
            i10 = 0;
        }
        bVar.i(i10);
        V1(bVar.b());
        MfBottomBarContainer.f30567e.b(bVar.b());
    }

    public void onDestroyView() {
        ViewPager2 viewPager2;
        s1 m12 = m1();
        if (!(m12 == null || (viewPager2 = m12.f20170i) == null)) {
            viewPager2.n(z1());
        }
        MfPreferencesDelegate mfPreferencesDelegate = this.J0;
        if (mfPreferencesDelegate != null) {
            mfPreferencesDelegate.b();
        }
        this.J0 = null;
        x0 x0Var = this.E0;
        if (x0Var != null) {
            x0Var.i();
        }
        this.E0 = null;
        Notifications.removeListener(Notifications.NotificationType.PNR_NAVIGATION, this.K0);
        super.onDestroyView();
    }

    public void onFragmentFocusChanged(boolean z10) {
        super.onFragmentFocusChanged(z10);
        if (z10) {
            s1 m12 = m1();
            if (!(m12 == null || m12.f20164c == null)) {
                MfBottomBarContainer.b bVar = MfBottomBarContainer.f30567e;
                if (bVar.a() != 0) {
                    x7.A0.i(bVar.a());
                }
            }
            d2();
        }
        f0.M.postDelayed(new r7(z10, this), 500);
        FragmentDelegate fragmentDelegate = o1().get();
        if (fragmentDelegate != null) {
            fragmentDelegate.onFragmentFocusChanged(z10);
        }
    }

    public void onResume() {
        MfBottomBarContainer mfBottomBarContainer;
        super.onResume();
        f0.A0().y1();
        if (y1() || C1()) {
            s1 m12 = m1();
            if (!(m12 == null || (mfBottomBarContainer = m12.f20164c) == null)) {
                mfBottomBarContainer.i(A1());
            }
            x7.A0.i(A1());
            U1(false);
            X1(false);
            b2();
        }
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        y yVar;
        super.onViewCreated(view, bundle);
        z.H();
        s1 m12 = m1();
        if (m12 != null) {
            m12.f20163b.setVisibility(4);
            boolean z10 = false;
            m12.f20164c.setVisibility(0);
            m12.f20164c.addOnLayoutChangeListener(new s7(this));
            m12.f20170i.setAdapter(new c(this, m12));
            m12.f20170i.g(z1());
            this.J0 = new d(this);
            RecyclerView.h adapter = m12.f20170i.getAdapter();
            if (adapter instanceof y) {
                yVar = (y) adapter;
            } else {
                yVar = null;
            }
            if (yVar != null) {
                if (yVar.getItemCount() > 1) {
                    z10 = true;
                }
                v2(z10);
            }
        }
        Notifications.addListener(Notifications.NotificationType.PNR_NAVIGATION, this.K0);
    }

    /* JADX WARNING: Removed duplicated region for block: B:25:0x0046 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean r2(java.lang.Integer r8, le.a0 r9, boolean r10) {
        /*
            r7 = this;
            ae.s1 r0 = r7.m1()
            r1 = 1
            r2 = 0
            r3 = 0
            if (r0 == 0) goto L_0x0049
            com.pokerstars.casinog.views.MfBottomBarContainer r0 = r0.f20164c
            if (r0 == 0) goto L_0x0049
            java.util.ArrayList r0 = r0.getChildViews()
            if (r0 == 0) goto L_0x0049
            java.util.Iterator r0 = r0.iterator()
        L_0x0017:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto L_0x0047
            java.lang.Object r4 = r0.next()
            r5 = r4
            com.pokerstars.casinog.views.MfBottomBarContainer$a r5 = (com.pokerstars.casinog.views.MfBottomBarContainer.a) r5
            java.lang.Integer r6 = r5.E()
            boolean r6 = kotlin.jvm.internal.Intrinsics.a(r6, r8)
            if (r6 != 0) goto L_0x0043
            java.lang.String r5 = r5.d()
            if (r9 == 0) goto L_0x0039
            java.lang.String r6 = r9.d()
            goto L_0x003a
        L_0x0039:
            r6 = r3
        L_0x003a:
            boolean r5 = kotlin.jvm.internal.Intrinsics.a(r5, r6)
            if (r5 == 0) goto L_0x0041
            goto L_0x0043
        L_0x0041:
            r5 = 0
            goto L_0x0044
        L_0x0043:
            r5 = 1
        L_0x0044:
            if (r5 == 0) goto L_0x0017
            r3 = r4
        L_0x0047:
            com.pokerstars.casinog.views.MfBottomBarContainer$a r3 = (com.pokerstars.casinog.views.MfBottomBarContainer.a) r3
        L_0x0049:
            if (r3 == 0) goto L_0x004f
            r7.o2(r3, r10)
            goto L_0x0050
        L_0x004f:
            r1 = 0
        L_0x0050:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.casinog.fragments.u7.r2(java.lang.Integer, le.a0, boolean):boolean");
    }

    public final void u2(boolean z10) {
        ViewPager2 viewPager2;
        y yVar;
        Fragment Y;
        s1 m12 = m1();
        if (m12 != null && (viewPager2 = m12.f20170i) != null) {
            RecyclerView.h adapter = viewPager2.getAdapter();
            if (adapter instanceof y) {
                yVar = (y) adapter;
            } else {
                yVar = null;
            }
            if (yVar != null && (Y = yVar.Y(viewPager2.getCurrentItem())) != null && (Y instanceof u0)) {
                ((u0) Y).O0(z10);
            }
        }
    }
}
