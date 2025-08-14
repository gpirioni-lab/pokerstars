package com.pokerstars.casinog.fragments;

import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.s;
import cf.o;
import com.pokerstars.casinog.fragments.g3;
import com.pokerstars.mf.MfAuthorizationServiceDelegate;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.w2;
import com.pokerstars.mf.y7;
import com.pokerstars.mpbba.api.FragmentDelegate;
import com.pokerstars.mpbba.api.NavigationBarDelegate;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpsrv.StarsRewardInfo;
import com.urbanairship.analytics.AccountEventTemplate;
import java.util.ArrayList;
import java.util.List;
import ld.m1;
import ld.o1;
import le.a0;
import le.b0;
import tf.q;
import we.g0;
import we.i2;
import ze.i;

public abstract class r extends q implements NavigationBarDelegate {
    private boolean O;
    private ViewTreeObserver.OnGlobalLayoutListener P;
    @Nullable
    private View Q;
    @Nullable
    private List<b0> R;
    private ArrayList<o> S = new ArrayList<>();
    private final MfAuthorizationServiceDelegate T = new a();
    private final w2 X = new b();
    boolean Y = false;

    class a extends MfAuthorizationServiceDelegate {
        a() {
        }

        public void c() {
            r.this.V0();
            r.this.W0(false);
        }
    }

    class b extends w2 {
        b() {
        }

        public void g(boolean z10) {
            if (!z10) {
                r.this.X0(true, false);
            }
        }
    }

    class c extends t6 {
        c() {
        }

        public void H(@NonNull String str) {
            r.this.U0();
            r.this.V0();
            r.this.W0(false);
        }

        public void J() {
            r.this.onLogout();
            r.this.W0(false);
        }

        public void K() {
            r.this.P0();
        }

        public void O(boolean z10) {
            r.this.Q0(z10);
        }

        public void P() {
            r.this.R0();
        }

        public void V(@NonNull StarsRewardInfo starsRewardInfo) {
            r.this.S0();
        }

        public void Z() {
            r.this.T0();
            r.this.W0(false);
        }

        public void n() {
            r.this.N0();
        }
    }

    class d implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f24394a;

        d(View view) {
            this.f24394a = view;
        }

        private void a(boolean z10) {
            boolean z11;
            LinearLayout linearLayout = (LinearLayout) this.f24394a.findViewById(m1.navbar_center_container);
            if (linearLayout != null && linearLayout.getChildCount() > 0) {
                boolean z12 = true;
                View childAt = linearLayout.getChildAt(linearLayout.getChildCount() - 1);
                if (childAt != null) {
                    View view = this.f24394a;
                    int i10 = m1.navbar_left_container;
                    LinearLayout linearLayout2 = (LinearLayout) view.findViewById(i10);
                    View view2 = this.f24394a;
                    int i11 = m1.navbar_right_container;
                    LinearLayout linearLayout3 = (LinearLayout) view2.findViewById(i11);
                    if (linearLayout2 != null && linearLayout3 != null) {
                        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
                        int marginStart = layoutParams.getMarginStart();
                        int marginEnd = layoutParams.getMarginEnd();
                        if (linearLayout.getLeft() - marginStart < linearLayout2.getRight()) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (linearLayout.getRight() - marginEnd <= linearLayout3.getLeft()) {
                            z12 = false;
                        }
                        if (!z11 && !z12) {
                            return;
                        }
                        if (!z11 || !z12) {
                            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) linearLayout.getLayoutParams();
                            layoutParams2.addRule(16, i11);
                            layoutParams2.addRule(17, i10);
                            linearLayout.setLayoutParams(layoutParams2);
                            if (uf.e.f40058a.h() && g0.D()) {
                                layoutParams.width = (int) (((float) layoutParams.width) * 0.9f);
                            }
                            if (layoutParams.leftMargin == 0 && layoutParams.rightMargin == 0) {
                                childAt.setVisibility(8);
                                return;
                            }
                            layoutParams.setMargins(0, 0, 0, 0);
                            childAt.setLayoutParams(layoutParams);
                            childAt.setVisibility(0);
                            if (z10) {
                                a(false);
                                return;
                            }
                            return;
                        }
                        childAt.setVisibility(8);
                    }
                }
            }
        }

        public void onGlobalLayout() {
            i2.p(this.f24394a, this);
            a(true);
        }
    }

    static /* synthetic */ class e {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f24396a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|6) */
        /* JADX WARNING: Code restructure failed: missing block: B:7:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        static {
            /*
                com.pokerstars.mpbba.api.FragmentDelegate$DrawerType[] r0 = com.pokerstars.mpbba.api.FragmentDelegate.DrawerType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f24396a = r0
                com.pokerstars.mpbba.api.FragmentDelegate$DrawerType r1 = com.pokerstars.mpbba.api.FragmentDelegate.DrawerType.LEFT     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f24396a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.pokerstars.mpbba.api.FragmentDelegate$DrawerType r1 = com.pokerstars.mpbba.api.FragmentDelegate.DrawerType.RIGHT     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.casinog.fragments.r.e.<clinit>():void");
        }
    }

    private void F0(@NonNull View view) {
        if (getActivity() != null) {
            d dVar = new d(view);
            this.P = dVar;
            i2.o(view, dVar);
        }
    }

    private View G0() {
        return H0(false, true);
    }

    private View H0(boolean z10, boolean z11) {
        List<b0> B1 = MfLobbyService.n1().B1(Boolean.valueOf(z11));
        if (!z10 && B1 != null && B1.equals(this.R)) {
            return this.Q;
        }
        this.R = B1;
        int i10 = 0;
        ViewGroup viewGroup = (ViewGroup) LayoutInflater.from(getActivity()).inflate(o1.lobby_actionbar_view, (ViewGroup) null, false);
        com.pokerstars.casinog.views.d.h((RelativeLayout) viewGroup.findViewById(m1.navbar_layout), w1.L(y7.e().h("navbar-layout-style")));
        this.S.clear();
        if (B1 != null) {
            while (i10 < B1.size() && i10 < viewGroup.getChildCount()) {
                b0 b0Var = B1.get(i10);
                ViewGroup viewGroup2 = (ViewGroup) viewGroup.getChildAt(i10);
                List<a0> b10 = b0Var.b();
                if (b0Var.g() && b10 != null) {
                    for (a0 next : b10) {
                        if (!(!next.g() || next.f() == null || next.c() == null)) {
                            o c10 = i.c(next.f(), next.c(), viewGroup2, this);
                            i.b(c10, next);
                            if (c10.itemView.getId() == -1) {
                                c10.itemView.setId(View.generateViewId());
                            }
                            viewGroup2.addView(c10.itemView);
                            this.S.add(c10);
                        }
                    }
                }
                i10++;
            }
        }
        F0(viewGroup);
        return viewGroup;
    }

    @Nullable
    private Fragment I0(@NonNull FragmentDelegate.DrawerType drawerType) {
        FragmentManager fragmentManager;
        if (!(getActivity() == null || (fragmentManager = getFragmentManager()) == null)) {
            int i10 = e.f24396a[drawerType.ordinal()];
            if (i10 != 1) {
                if (i10 == 2 && q.l().x()) {
                    Fragment m02 = fragmentManager.m0(m1.V);
                    if (m02 == null) {
                        return M0(AccountEventTemplate.ACCOUNT_EVENT_TEMPLATE);
                    }
                    return m02;
                }
            } else if (q.l().w()) {
                Fragment m03 = fragmentManager.m0(m1.T);
                if (m03 == null) {
                    return M0("mainBurger");
                }
                return m03;
            }
        }
        return null;
    }

    @NonNull
    private Fragment M0(@NonNull String str) {
        return g3.p1("", str, false, "", g3.i.NONE);
    }

    /* access modifiers changed from: private */
    public void V0() {
        O0();
    }

    /* access modifiers changed from: protected */
    public boolean J0(@NonNull FragmentDelegate.DrawerType drawerType) {
        return false;
    }

    /* access modifiers changed from: protected */
    public void K0(@Nullable View view) {
        boolean z10;
        xf.d.d(this, view, MfLobbyService.n1().N1());
        if (!q.l().e0() || !g0.E()) {
            z10 = false;
        } else {
            z10 = true;
        }
        xf.d.f(this, view, z10);
    }

    /* access modifiers changed from: protected */
    public boolean L0() {
        return this.O;
    }

    /* access modifiers changed from: protected */
    public void N0() {
    }

    /* access modifiers changed from: protected */
    public void O0() {
    }

    /* access modifiers changed from: protected */
    public void P0() {
    }

    /* access modifiers changed from: protected */
    public void Q0(boolean z10) {
    }

    /* access modifiers changed from: protected */
    public void R0() {
    }

    /* access modifiers changed from: protected */
    public void S0() {
    }

    /* access modifiers changed from: protected */
    public void T0() {
    }

    /* access modifiers changed from: protected */
    public void U0() {
    }

    /* access modifiers changed from: protected */
    public void W0(boolean z10) {
        X0(false, z10);
    }

    /* access modifiers changed from: protected */
    public void X0(boolean z10, boolean z11) {
        if (!this.O && isAdded()) {
            this.Q = H0(z10, z11);
            com.pokerstars.mf.g3.X(this, (Navigator.OnCompletedListener) null);
        }
    }

    @Nullable
    public Fragment getDrawerFragment(@NonNull FragmentDelegate.DrawerType drawerType) {
        if (J0(drawerType)) {
            return I0(drawerType);
        }
        return null;
    }

    @Nullable
    public List<View> getLeftButtons() {
        ArrayList arrayList;
        if (!this.O && this.Q == null) {
            this.Q = G0();
        }
        if (this.Q != null) {
            arrayList = new ArrayList();
        } else {
            arrayList = null;
        }
        if (arrayList != null) {
            arrayList.add(this.Q);
        }
        return arrayList;
    }

    @Nullable
    public NavigationBarDelegate getNavigationBarDelegate() {
        return this;
    }

    public /* synthetic */ List getRightButtons() {
        return com.pokerstars.mpbba.api.e.b(this);
    }

    public /* synthetic */ String getTitleText() {
        return com.pokerstars.mpbba.api.e.c(this);
    }

    public /* synthetic */ View getTitleView() {
        return com.pokerstars.mpbba.api.e.d(this);
    }

    public void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.R = null;
        if (this.Y != g0.d()) {
            MfLobbyService.n1().t2(false);
        }
        W0(true);
    }

    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.Y = g0.d();
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.O = arguments.getBoolean("secondary", false);
        }
    }

    public void onDestroy() {
        this.T.b();
        this.X.b();
        super.onDestroy();
    }

    public void onDestroyView() {
        super.onDestroyView();
        this.Q = null;
        this.R = null;
        i2.p((View) null, this.P);
        this.P = null;
    }

    /* access modifiers changed from: protected */
    public void onLogout() {
    }

    public boolean shouldClose() {
        DrawerLayout drawerLayout;
        s activity = getActivity();
        if (activity == null || (drawerLayout = (DrawerLayout) activity.findViewById(m1.U)) == null) {
            return true;
        }
        if (drawerLayout.isDrawerOpen(8388611)) {
            drawerLayout.closeDrawer(8388611);
            return false;
        } else if (!drawerLayout.isDrawerOpen(8388613)) {
            return true;
        } else {
            drawerLayout.closeDrawer(8388613);
            return false;
        }
    }

    /* access modifiers changed from: protected */
    @Nullable
    public t6 z0() {
        return new c();
    }
}
