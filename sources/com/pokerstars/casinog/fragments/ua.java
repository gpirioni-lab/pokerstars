package com.pokerstars.casinog.fragments;

import ae.q0;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.MfTableServiceDelegate;
import com.pokerstars.mf.b2;
import com.pokerstars.mf.b4;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.k1;
import com.pokerstars.mf.q3;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.x3;
import com.pokerstars.mf.y6;
import com.pokerstars.mf.y7;
import com.pokerstars.mpbba.api.FragmentDelegate;
import com.pokerstars.mpbba.api.Navigator;
import hf.i;
import hf.u0;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import ld.o1;
import le.a0;
import nd.c0;
import org.jetbrains.annotations.NotNull;
import sk.m;
import vf.k;
import we.g0;
import we.o0;

public final class ua extends e {
    @NotNull

    /* renamed from: p0  reason: collision with root package name */
    public static final a f24578p0 = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: g0  reason: collision with root package name */
    public q0 f24579g0;

    /* renamed from: h0  reason: collision with root package name */
    private Boolean f24580h0;

    /* renamed from: i0  reason: collision with root package name */
    private String f24581i0;

    /* renamed from: j0  reason: collision with root package name */
    private String f24582j0;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: k0  reason: collision with root package name */
    public WeakReference<FragmentDelegate> f24583k0 = new WeakReference<>((Object) null);

    /* renamed from: l0  reason: collision with root package name */
    private MfTableServiceDelegate f24584l0;
    @NotNull

    /* renamed from: m0  reason: collision with root package name */
    private final m f24585m0 = o.a(new c(this));
    @NotNull

    /* renamed from: n0  reason: collision with root package name */
    private e f24586n0 = new e(this);

    /* renamed from: o0  reason: collision with root package name */
    private final int f24587o0 = o1.fragment_category_poker;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final ua a(@NotNull String str, String str2, String str3) {
            ua uaVar = new ua();
            Bundle bundle = new Bundle();
            bundle.putString("ARG_CATEGORY_ID", str);
            bundle.putString("ARG_TITLE", str2);
            bundle.putString("ARG_STYLE_ID", str3);
            bundle.putBoolean("ARG_SHOW_IMAGE", true);
            uaVar.setArguments(bundle);
            return uaVar;
        }
    }

    public static final class b extends t6 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ua f24588a;

        b(ua uaVar) {
            this.f24588a = uaVar;
        }

        public void J() {
            super.J();
            if (k1.RESET_TO_LOBBY_ON_LOGOUT.off()) {
                g3.f(this.f24588a, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null);
            }
        }
    }

    static final class c extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ ua f24589l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(ua uaVar) {
            super(0);
            this.f24589l = uaVar;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:6:0x001d, code lost:
            r0 = kotlin.text.r.L((r8 = kotlin.text.r.L((r2 = r0.getString("ARG_CATEGORY_ID")), "poker-", "", false, 4, (java.lang.Object) null)), "pff-", "", false, 4, (java.lang.Object) null);
         */
        @org.jetbrains.annotations.NotNull
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.String invoke() {
            /*
                r14 = this;
                com.pokerstars.casinog.fragments.ua r0 = r14.f24589l
                android.os.Bundle r0 = r0.getArguments()
                if (r0 == 0) goto L_0x002a
                java.lang.String r1 = "ARG_CATEGORY_ID"
                java.lang.String r2 = r0.getString(r1)
                if (r2 == 0) goto L_0x002a
                r5 = 0
                r6 = 4
                r7 = 0
                java.lang.String r3 = "poker-"
                java.lang.String r4 = ""
                java.lang.String r8 = kotlin.text.r.L(r2, r3, r4, r5, r6, r7)
                if (r8 == 0) goto L_0x002a
                r11 = 0
                r12 = 4
                r13 = 0
                java.lang.String r9 = "pff-"
                java.lang.String r10 = ""
                java.lang.String r0 = kotlin.text.r.L(r8, r9, r10, r11, r12, r13)
                if (r0 != 0) goto L_0x002c
            L_0x002a:
                java.lang.String r0 = ""
            L_0x002c:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.casinog.fragments.ua.c.invoke():java.lang.String");
        }
    }

    public static final class d implements View.OnLayoutChangeListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TabLayout f24590a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ q0 f24591b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ boolean f24592c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ List<a0> f24593d;

        d(TabLayout tabLayout, q0 q0Var, boolean z10, List<? extends a0> list) {
            this.f24590a = tabLayout;
            this.f24591b = q0Var;
            this.f24592c = z10;
            this.f24593d = list;
        }

        public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            TabLayout.TabView tabView;
            String str;
            if (this.f24590a.getContext() != null) {
                TabLayout tabLayout = this.f24590a;
                q0 q0Var = this.f24591b;
                boolean z10 = this.f24592c;
                List<a0> list = this.f24593d;
                if (tabLayout.getTabCount() > 0) {
                    tabLayout.removeOnLayoutChangeListener(this);
                    int tabCount = tabLayout.getTabCount();
                    for (int i18 = 0; i18 < tabCount; i18++) {
                        TabLayout.Tab tabAt = q0Var.f20074h.getTabAt(i18);
                        if (!(tabAt == null || (tabView = tabAt.view) == null)) {
                            if (z10) {
                                str = "pkr-branded-menu-ept-info-item-style";
                            } else {
                                str = list.get(i18).c();
                            }
                            int childCount = tabView.getChildCount();
                            for (int i19 = 0; i19 < childCount; i19++) {
                                View childAt = tabView.getChildAt(i19);
                                if (childAt instanceof TextView) {
                                    TextView textView = (TextView) childAt;
                                    if (!Intrinsics.a(textView.getTag(), str)) {
                                        com.pokerstars.casinog.views.d.h(childAt, y7.f(str));
                                        textView.setTag(str);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public static final class e extends ViewPager2.i {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ua f24594a;

        e(ua uaVar) {
            this.f24594a = uaVar;
        }

        public void onPageSelected(int i10) {
            Button button;
            ViewPager2 viewPager2;
            RecyclerView.h adapter;
            int i11;
            q0 f12 = this.f24594a.f24579g0;
            if (f12 != null) {
                button = f12.f20069c;
            } else {
                button = null;
            }
            if (button != null) {
                if (2 == i10) {
                    i11 = 0;
                } else {
                    i11 = 8;
                }
                button.setVisibility(i11);
            }
            q0 f13 = this.f24594a.f24579g0;
            if (f13 != null && (viewPager2 = f13.f20076j) != null && (adapter = viewPager2.getAdapter()) != null) {
                ua uaVar = this.f24594a;
                Fragment Z = ((c0) adapter).Z(i10);
                FragmentDelegate fragmentDelegate = (FragmentDelegate) uaVar.f24583k0.get();
                if ((Z instanceof FragmentDelegate) && !Intrinsics.a(Z, fragmentDelegate)) {
                    if (fragmentDelegate != null) {
                        fragmentDelegate.onFragmentFocusChanged(false);
                    }
                    ((FragmentDelegate) Z).onFragmentFocusChanged(true);
                    uaVar.f24583k0 = new WeakReference(Z);
                }
            }
        }
    }

    private final String j1() {
        return (String) this.f24585m0.getValue();
    }

    private final void k1(List<? extends a0> list) {
        q0 q0Var;
        String str;
        boolean z10;
        boolean z11;
        boolean z12 = true;
        if (1 < list.size() && (q0Var = this.f24579g0) != null) {
            TabLayout tabLayout = q0Var.f20074h;
            tabLayout.setVisibility(0);
            Bundle arguments = getArguments();
            if (arguments != null) {
                str = arguments.getString("ARG_CATEGORY_ID");
            } else {
                str = null;
            }
            if (str == null || !str.equals("poker-mtteptprague")) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (!z10) {
                if (str == null || !str.equals("poker-mtteptsochi")) {
                    z11 = false;
                } else {
                    z11 = true;
                }
                if (!z11) {
                    z12 = false;
                }
            }
            new TabLayoutMediator(tabLayout, q0Var.f20076j, new ta(q0Var)).attach();
            tabLayout.addOnLayoutChangeListener(new d(tabLayout, q0Var, z12, list));
        }
    }

    /* access modifiers changed from: private */
    public static final void l1(q0 q0Var, TabLayout.Tab tab, int i10) {
        tab.setText((CharSequence) ((c0) q0Var.f20076j.getAdapter()).Y(i10));
    }

    /* JADX WARNING: Removed duplicated region for block: B:43:0x0099  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x0070 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final java.util.List<le.a0> m1(boolean r13, java.lang.String r14) {
        /*
            r12 = this;
            java.lang.String r0 = "mtt"
            boolean r14 = kotlin.jvm.internal.Intrinsics.a(r14, r0)
            if (r14 == 0) goto L_0x000b
            java.lang.String r14 = "pkr-branded-lobby-menu-mtt"
            goto L_0x000d
        L_0x000b:
            java.lang.String r14 = "pkr-branded-lobby-menu"
        L_0x000d:
            android.os.Bundle r0 = r12.getArguments()
            r1 = 0
            if (r0 == 0) goto L_0x001b
            java.lang.String r2 = "ARG_CATEGORY_ID"
            java.lang.String r0 = r0.getString(r2)
            goto L_0x001c
        L_0x001b:
            r0 = r1
        L_0x001c:
            java.lang.String r2 = "poker-homegames_all"
            boolean r2 = kotlin.jvm.internal.Intrinsics.a(r0, r2)
            if (r2 == 0) goto L_0x0027
            java.lang.String r14 = "pkr-branded-lobby-home-games-menu"
            goto L_0x003f
        L_0x0027:
            com.pokerstars.mf.k3$a r2 = com.pokerstars.mf.k3.f31309b
            boolean r2 = r2.c(r0)
            if (r2 == 0) goto L_0x003f
            ae.q0 r2 = r12.f24579g0
            if (r2 == 0) goto L_0x0036
            android.widget.ImageView r2 = r2.f20071e
            goto L_0x0037
        L_0x0036:
            r2 = r1
        L_0x0037:
            if (r2 != 0) goto L_0x003a
            goto L_0x003f
        L_0x003a:
            r3 = 8
            r2.setVisibility(r3)
        L_0x003f:
            com.pokerstars.mf.MfLobbyService r2 = com.pokerstars.mf.MfLobbyService.n1()
            java.util.List r14 = r2.S1(r14)
            int r2 = r14.size()
            if (r2 <= 0) goto L_0x013f
            r2 = 1
            r3 = 0
            if (r13 != 0) goto L_0x005a
            boolean r13 = com.pokerstars.mf.b2.x(r0)
            if (r13 == 0) goto L_0x0058
            goto L_0x005a
        L_0x0058:
            r13 = 0
            goto L_0x005b
        L_0x005a:
            r13 = 1
        L_0x005b:
            java.lang.Object r14 = r14.get(r3)
            le.b0 r14 = (le.b0) r14
            java.util.List r14 = r14.b()
            if (r14 == 0) goto L_0x013a
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r14 = r14.iterator()
        L_0x0070:
            boolean r5 = r14.hasNext()
            if (r5 == 0) goto L_0x009d
            java.lang.Object r5 = r14.next()
            r6 = r5
            le.a0 r6 = (le.a0) r6
            if (r13 == 0) goto L_0x0096
            le.n r6 = r6.a()
            if (r6 == 0) goto L_0x008a
            java.lang.String r6 = r6.c()
            goto L_0x008b
        L_0x008a:
            r6 = r1
        L_0x008b:
            java.lang.String r7 = "suggested"
            boolean r6 = kotlin.jvm.internal.Intrinsics.a(r6, r7)
            if (r6 != 0) goto L_0x0094
            goto L_0x0096
        L_0x0094:
            r6 = 0
            goto L_0x0097
        L_0x0096:
            r6 = 1
        L_0x0097:
            if (r6 == 0) goto L_0x0070
            r4.add(r5)
            goto L_0x0070
        L_0x009d:
            int r13 = r4.size()
            if (r13 != r2) goto L_0x0148
            if (r0 == 0) goto L_0x00af
            java.lang.String r13 = "poker-mtteptprague"
            boolean r13 = r0.equals(r13)
            if (r13 != r2) goto L_0x00af
            r13 = 1
            goto L_0x00b0
        L_0x00af:
            r13 = 0
        L_0x00b0:
            java.lang.String r14 = "TXTCLI_Info"
            java.lang.String r1 = "TXTCLI_Games"
            r5 = 2
            if (r13 == 0) goto L_0x00f1
            le.a0[] r13 = new le.a0[r5]
            java.lang.Object r0 = r4.get(r3)
            r4 = r0
            le.a0 r4 = (le.a0) r4
            java.lang.String r1 = com.pokerstars.mpsrv.Translation.translate(r1)
            r4.k(r1)
            kotlin.Unit r1 = kotlin.Unit.f39065a
            r13[r3] = r0
            le.a0 r0 = new le.a0
            r0.<init>()
            java.lang.String r14 = com.pokerstars.mpsrv.Translation.translate(r14)
            r0.k(r14)
            le.n r14 = new le.n
            r4 = 0
            r5 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 59
            r11 = 0
            java.lang.String r6 = "PAGE_ID_EPT_PRAGUE_INFO"
            r3 = r14
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11)
            r0.h(r14)
            r13[r2] = r0
            java.util.List r13 = kotlin.collections.r.m(r13)
            return r13
        L_0x00f1:
            if (r0 == 0) goto L_0x00fd
            java.lang.String r13 = "poker-mtteptsochi"
            boolean r13 = r0.equals(r13)
            if (r13 != r2) goto L_0x00fd
            r13 = 1
            goto L_0x00fe
        L_0x00fd:
            r13 = 0
        L_0x00fe:
            if (r13 == 0) goto L_0x0148
            le.a0[] r13 = new le.a0[r5]
            java.lang.Object r0 = r4.get(r3)
            r4 = r0
            le.a0 r4 = (le.a0) r4
            java.lang.String r1 = com.pokerstars.mpsrv.Translation.translate(r1)
            r4.k(r1)
            kotlin.Unit r1 = kotlin.Unit.f39065a
            r13[r3] = r0
            le.a0 r0 = new le.a0
            r0.<init>()
            java.lang.String r14 = com.pokerstars.mpsrv.Translation.translate(r14)
            r0.k(r14)
            le.n r14 = new le.n
            r4 = 0
            r5 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 59
            r11 = 0
            java.lang.String r6 = "PAGE_ID_EPT_SOCHI_INFO"
            r3 = r14
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11)
            r0.h(r14)
            r13[r2] = r0
            java.util.List r13 = kotlin.collections.r.m(r13)
            return r13
        L_0x013a:
            java.util.List r4 = kotlin.collections.r.j()
            goto L_0x0148
        L_0x013f:
            le.a0 r13 = new le.a0
            r13.<init>()
            java.util.List r4 = kotlin.collections.q.e(r13)
        L_0x0148:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.casinog.fragments.ua.m1(boolean, java.lang.String):java.util.List");
    }

    private final boolean n1() {
        String str;
        Bundle arguments = getArguments();
        if (arguments != null) {
            str = arguments.getString("ARG_CATEGORY_ID");
        } else {
            str = null;
        }
        if (Intrinsics.a("poker-mtteptprague", str) || Intrinsics.a("poker-mtteptsochi", str)) {
            return true;
        }
        return false;
    }

    @NotNull
    public static final ua o1(@NotNull String str, String str2, String str3) {
        return f24578p0.a(str, str2, str3);
    }

    /* access modifiers changed from: private */
    public static final void p1(ua uaVar, View view) {
        i.j().g(uaVar, u0.J("sn.join.club", y6.b.DIALOG));
    }

    /* access modifiers changed from: private */
    public static final void q1(q0 q0Var, AppBarLayout appBarLayout, AppBarLayout appBarLayout2, int i10) {
        ViewGroup.LayoutParams layoutParams = q0Var.f20076j.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = (appBarLayout.getResources().getDisplayMetrics().heightPixels - q0Var.f20068b.getHeight()) - i10;
        }
        q0Var.f20076j.requestLayout();
    }

    public int K0() {
        return this.f24587o0;
    }

    public int L0(String str) {
        if (g0.F()) {
            return o0.f28741a.g(str);
        }
        return o0.d(str);
    }

    /* access modifiers changed from: protected */
    public boolean M0() {
        boolean z10;
        k.a a10;
        String b10;
        if (j1().length() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10 || (a10 = k.f40241a.a(j1())) == null || (b10 = a10.b()) == null) {
            return false;
        }
        return b2.w(b10);
    }

    /* access modifiers changed from: protected */
    public void X0() {
        String str;
        k.a a10 = k.f40241a.a(j1());
        if (a10 != null) {
            str = a10.b();
        } else {
            str = null;
        }
        i.j().g((Fragment) null, u0.K("sn.poker-game-info", str, y6.b.MODAL));
    }

    @NotNull
    public String i0() {
        return "sn.gai.dontsend";
    }

    public final void i1(@NotNull String str, @NotNull String str2, @NotNull String str3, boolean z10) {
        boolean z11;
        String str4;
        if ((!Intrinsics.a(this.f24580h0, Boolean.FALSE) && !z10) || !Intrinsics.a(this.f24581i0, str) || !Intrinsics.a(this.f24582j0, str2)) {
            this.f24580h0 = Boolean.valueOf(z10);
            this.f24581i0 = str;
            this.f24582j0 = str2;
            N0(str2);
            if (str3.length() > 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            String str5 = null;
            if (z11) {
                e.P0(this, str3, false, 2, (Object) null);
            }
            List<a0> m12 = m1(z10, str);
            Bundle arguments = getArguments();
            if (arguments != null) {
                str4 = arguments.getString("ARG_CATEGORY_ID");
            } else {
                str4 = null;
            }
            q0 q0Var = this.f24579g0;
            if (!(q0Var == null || str4 == null)) {
                Bundle arguments2 = getArguments();
                if (arguments2 != null) {
                    str5 = arguments2.getString("ARG_STYLE_ID");
                }
                q0Var.f20076j.setAdapter(new c0(getChildFragmentManager(), getViewLifecycleOwner().getLifecycle(), m12, str5, str4));
                if (Intrinsics.a("poker-homegames_all", str4) && !vf.e.f40132a.g()) {
                    q0Var.f20076j.setCurrentItem(2);
                    q0Var.f20069c.setVisibility(0);
                }
                if (vf.e.f40132a.g() || Intrinsics.a(str4, "poker-mtteptprague") || Intrinsics.a(str4, "poker-mtteptsochi")) {
                    q0Var.f20076j.setCurrentItem(0);
                } else if (m12.size() > 2) {
                    q0Var.f20076j.setCurrentItem(2);
                }
            }
            k1(m12);
        }
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View onCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        this.f24579g0 = q0.a(onCreateView);
        return onCreateView;
    }

    public void onDestroyView() {
        ViewPager2 viewPager2;
        ViewPager2 viewPager22;
        MfTableServiceDelegate mfTableServiceDelegate = this.f24584l0;
        if (mfTableServiceDelegate != null) {
            mfTableServiceDelegate.b();
        }
        this.f24584l0 = null;
        q0 q0Var = this.f24579g0;
        if (!(q0Var == null || (viewPager22 = q0Var.f20076j) == null)) {
            viewPager22.n(this.f24586n0);
        }
        q0 q0Var2 = this.f24579g0;
        if (q0Var2 != null) {
            viewPager2 = q0Var2.f20076j;
        } else {
            viewPager2 = null;
        }
        if (viewPager2 != null) {
            viewPager2.setAdapter((RecyclerView.h) null);
        }
        this.f24579g0 = null;
        super.onDestroyView();
        this.f24580h0 = null;
        this.f24581i0 = null;
        this.f24582j0 = null;
    }

    public void onPause() {
        super.onPause();
        x3 x3Var = this.I;
        if (x3Var != null) {
            x3Var.E(false);
        }
    }

    public void onResume() {
        super.onResume();
        if (!MfRAMService.R1().B3()) {
            g3.h(this, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null, 4, (Object) null);
        }
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        String str;
        super.onViewCreated(view, bundle);
        q0 q0Var = this.f24579g0;
        if (q0Var != null) {
            String str2 = null;
            x3 x3Var = new x3(i0(), (b4) null, 2, (DefaultConstructorMarker) null);
            this.I = x3Var;
            x3Var.x(q0Var.f20073g, getLayoutInflater(), bundle);
            q3.a aVar = q3.f31551j;
            Bundle arguments = getArguments();
            String str3 = "";
            if (arguments == null || (str = arguments.getString("ARG_CATEGORY_ID")) == null) {
                str = str3;
            }
            q3 a10 = aVar.a(str);
            String c10 = a10.c();
            if (c10 == null) {
                c10 = str3;
            }
            String d10 = a10.d();
            if (d10 == null) {
                d10 = str3;
            }
            String i10 = a10.i();
            if (i10 != null) {
                str3 = i10;
            }
            i1(c10, d10, str3, true);
            x3 x3Var2 = this.I;
            if (x3Var2 != null) {
                x3Var2.E(false);
            }
            if (g0.F()) {
                q0Var.f20071e.setMaxHeight(g0.n().x / 4);
            }
            Bundle arguments2 = getArguments();
            if (arguments2 != null) {
                str2 = arguments2.getString("ARG_CATEGORY_ID");
            }
            if (Intrinsics.a("poker-homegames_all", str2)) {
                q0Var.f20069c.setOnClickListener(new ra(this));
                q0Var.f20076j.g(this.f24586n0);
            }
            if (c7.f23898j0.b()) {
                this.f24584l0 = new ag.t(this);
            }
            if (n1()) {
                AppBarLayout appBarLayout = q0Var.f20068b;
                appBarLayout.addOnOffsetChangedListener((AppBarLayout.OnOffsetChangedListener) new sa(q0Var, appBarLayout));
            }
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
        return new b(this);
    }
}
