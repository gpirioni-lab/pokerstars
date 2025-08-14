package com.pokerstars.casinog.fragments;

import ae.z0;
import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Point;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.s;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.views.SwipeMaterialCardView;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y7;
import com.pokerstars.mpbba.api.FragmentDelegate;
import com.pokerstars.mpbba.api.FragmentTagDelegate;
import com.pokerstars.mpbba.api.NavigationBarDelegate;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.api.e;
import com.pokerstars.mpbba.api.g;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ld.f0;
import ld.s1;
import org.jetbrains.annotations.NotNull;
import we.g0;
import we.k2;
import we.q0;
import we.q1;

public final class d1 extends p implements NavigationBarDelegate, FragmentDelegate, FragmentTagDelegate {
    @NotNull
    public static final b T = new b((DefaultConstructorMarker) null);
    private z0 K;
    @NotNull
    private String L = "";
    private String O;
    @NotNull
    private String P = "";
    /* access modifiers changed from: private */
    public Bundle Q;
    private boolean R;
    private boolean S;

    private final class a extends FragmentStateAdapter {

        /* renamed from: o  reason: collision with root package name */
        private final boolean f23936o;

        public a(@NotNull Fragment fragment, boolean z10) {
            super(fragment);
            this.f23936o = z10;
        }

        @NotNull
        public Fragment G(int i10) {
            if (i10 == 0) {
                f0 a10 = f0.f23997s0.a();
                a10.setArguments(d1.this.Q);
                return a10;
            }
            d0 a11 = d0.Q.a();
            a11.setArguments(d1.this.Q);
            return a11;
        }

        public int getItemCount() {
            return this.f23936o ? 2 : 1;
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final d1 a() {
            return new d1();
        }
    }

    public static final class c extends t6 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d1 f23938a;

        c(d1 d1Var) {
            this.f23938a = d1Var;
        }

        public void J() {
            this.f23938a.dismissAllowingStateLoss();
        }
    }

    public static final class d extends q1 {

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ d1 f23939f;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(d1 d1Var, Context context) {
            super(context);
            this.f23939f = d1Var;
        }

        public void c() {
            this.f23939f.dismiss();
        }
    }

    /* access modifiers changed from: private */
    public static final void F0(d1 d1Var) {
        g3.h(d1Var, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null, 4, (Object) null);
    }

    @NotNull
    public static final d1 G0() {
        return T.a();
    }

    /* access modifiers changed from: private */
    public static final void H0(View view) {
        k2.d();
    }

    /* access modifiers changed from: private */
    public static final void I0(d1 d1Var, View view) {
        d1Var.dismissAllowingStateLoss();
    }

    /* access modifiers changed from: private */
    public static final void J0(d1 d1Var, View view) {
        d1Var.K0(d1Var.L, d1Var.O);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x000d, code lost:
        if (r2 == true) goto L_0x0011;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void K0(java.lang.String r4, java.lang.String r5) {
        /*
            r3 = this;
            r0 = 1
            r1 = 0
            if (r5 == 0) goto L_0x0010
            int r2 = r5.length()
            if (r2 <= 0) goto L_0x000c
            r2 = 1
            goto L_0x000d
        L_0x000c:
            r2 = 0
        L_0x000d:
            if (r2 != r0) goto L_0x0010
            goto L_0x0011
        L_0x0010:
            r0 = 0
        L_0x0011:
            if (r0 == 0) goto L_0x0017
            com.pokerstars.mf.casinoraces.MfCasinoRacesProvider.o0(r5, r4)
            goto L_0x002c
        L_0x0017:
            com.pokerstars.mf.o3 r4 = com.pokerstars.mf.s1.p(r4)
            if (r4 == 0) goto L_0x002c
            vf.k0.Z()
            com.pokerstars.mf.n1 r5 = new com.pokerstars.mf.n1
            java.lang.String r0 = r3.getScreenName()
            r5.<init>(r4, r0)
            se.r0.y1(r5)
        L_0x002c:
            r3.dismissAllowingStateLoss()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.casinog.fragments.d1.K0(java.lang.String, java.lang.String):void");
    }

    public final void L0() {
        z0 z0Var = this.K;
        ViewPager2 viewPager2 = z0Var != null ? z0Var.f20387l : null;
        if (viewPager2 != null) {
            viewPager2.setCurrentItem(1);
        }
    }

    public final void M0() {
        z0 z0Var = this.K;
        ViewPager2 viewPager2 = z0Var != null ? z0Var.f20387l : null;
        if (viewPager2 != null) {
            viewPager2.setCurrentItem(0);
        }
    }

    public /* synthetic */ void computeMinimumSizes(Point point) {
        com.pokerstars.mpbba.api.b.a(this, point);
    }

    public void dismissAllowingStateLoss() {
        f0.M.postDelayed(new z0(this), 100);
    }

    public /* synthetic */ boolean forceDialogPresentationOfChildren() {
        return com.pokerstars.mpbba.api.b.b(this);
    }

    public /* synthetic */ Fragment getDrawerFragment(FragmentDelegate.DrawerType drawerType) {
        return com.pokerstars.mpbba.api.b.c(this, drawerType);
    }

    public /* synthetic */ List getLeftButtons() {
        return e.a(this);
    }

    public /* synthetic */ NavigationBarDelegate getNavigationBarDelegate() {
        return com.pokerstars.mpbba.api.b.d(this);
    }

    public /* synthetic */ float getRequestedMinimumHeightPercent() {
        return com.pokerstars.mpbba.api.b.e(this);
    }

    public /* synthetic */ float getRequestedMinimumWidthPercent() {
        return com.pokerstars.mpbba.api.b.f(this);
    }

    public /* synthetic */ List getRightButtons() {
        return e.b(this);
    }

    @NotNull
    public String getScreenName() {
        return "sn.casino.game.card";
    }

    public /* synthetic */ FragmentDelegate.ScreenOrientation getScreenOrientation() {
        return com.pokerstars.mpbba.api.b.g(this);
    }

    public /* synthetic */ Class getStateToFinishOnDismiss() {
        return g.a(this);
    }

    public /* synthetic */ String getStyleName() {
        return com.pokerstars.mpbba.api.b.h(this);
    }

    @NotNull
    public String getTitleText() {
        return "";
    }

    public /* synthetic */ View getTitleView() {
        return e.d(this);
    }

    @NotNull
    public String getUniqueCustomFragmentTag() {
        return "GamesDetailsFragment";
    }

    public /* synthetic */ boolean isTabBarVisible() {
        return com.pokerstars.mpbba.api.b.i(this);
    }

    public /* synthetic */ boolean onBackPressed() {
        return com.pokerstars.mpbba.api.b.j(this);
    }

    public void onCreate(Bundle bundle) {
        Window window;
        super.onCreate(bundle);
        s activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            window.setSoftInputMode(4);
        }
    }

    @NotNull
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog onCreateDialog = super.onCreateDialog(bundle);
        setCancelable(true);
        onCreateDialog.setCanceledOnTouchOutside(true);
        Window window = onCreateDialog.getWindow();
        if (window != null) {
            window.setBackgroundDrawableResource(17170445);
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes != null) {
                attributes.windowAnimations = s1.f26688e;
            }
        }
        return onCreateDialog;
    }

    @NotNull
    @SuppressLint({"ClickableViewAccessibility"})
    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        z0 c10 = z0.c(layoutInflater, viewGroup, false);
        this.K = c10;
        return c10.b();
    }

    public void onDestroyView() {
        this.K = null;
        if (this.R) {
            dismissAllowingStateLoss();
        }
        super.onDestroyView();
    }

    public void onDismiss(@NotNull DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        this.R = true;
    }

    public void onFragmentFocusChanged(boolean z10) {
        if (z10) {
            sd.a.h(getScreenName());
        }
    }

    public /* synthetic */ void onNavigationElementsUpdated() {
        com.pokerstars.mpbba.api.b.l(this);
    }

    public void onResume() {
        Window window;
        super.onResume();
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setLayout(-1, -1);
        }
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        float f10;
        String string;
        boolean z10;
        super.onViewCreated(view, bundle);
        z0 z0Var = this.K;
        if (z0Var != null) {
            Bundle arguments = getArguments();
            if (!(arguments == null || (string = arguments.getString("action-payload")) == null)) {
                JsonObject G = w1.G(string);
                this.O = w1.O(G.get("raceId"), "");
                this.L = w1.O(G.get("gameUUID"), "");
                this.P = w1.O(G.get("catId"), "");
                this.O = w1.O(G.get("raceId"), "");
                if (w1.I(G.get("hasMultiplier"), false) || w1.I(G.get("hasWilds"), false) || w1.I(G.get("hasFreeSpins"), false) || w1.I(G.get("hasBonusRound"), false)) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                this.S = z10;
            }
            SwipeMaterialCardView swipeMaterialCardView = z0Var.f20380e;
            swipeMaterialCardView.setSwipeListener(new d(this, swipeMaterialCardView.getContext()));
            z0Var.f20382g.setOnClickListener(new a1(this));
            this.Q = getArguments();
            RelativeLayout relativeLayout = z0Var.f20383h;
            relativeLayout.setOnClickListener(new b1(this));
            if (q0.d()) {
                f10 = 0.5f;
            } else {
                f10 = 1.0f;
            }
            relativeLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, 0, f10));
            RelativeLayout relativeLayout2 = z0Var.f20384i;
            if (q0.d()) {
                relativeLayout2.setVisibility(0);
                relativeLayout2.setOnClickListener(new c1());
            }
            a aVar = new a(this, true);
            ViewPager2 viewPager2 = z0Var.f20387l;
            viewPager2.setAdapter(aVar);
            viewPager2.setUserInputEnabled(this.S);
            com.pokerstars.casinog.views.d.K(z0Var.b(), w1.L(y7.e().h("@game-detail-style")));
        }
    }

    public void onViewStateRestored(Bundle bundle) {
        LinearLayout linearLayout;
        super.onViewStateRestored(bundle);
        this.R = false;
        z0 z0Var = this.K;
        if (z0Var != null && (linearLayout = z0Var.f20379d) != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) linearLayout.getLayoutParams();
            Context context = linearLayout.getContext();
            if (context != null) {
                if (g0.z()) {
                    marginLayoutParams.setMargins(0, g0.e(context, 32.0f), 0, 0);
                } else {
                    marginLayoutParams.setMargins(g0.e(context, 32.0f), 0, 0, 0);
                }
            }
            linearLayout.setLayoutParams(marginLayoutParams);
            linearLayout.postInvalidate();
        }
    }

    public /* synthetic */ boolean shouldClose() {
        return com.pokerstars.mpbba.api.b.m(this);
    }

    public /* synthetic */ boolean showBackButtonInsteadOfLeftDrawerIcon() {
        return com.pokerstars.mpbba.api.b.n(this);
    }

    public /* synthetic */ boolean showLeftBackButton() {
        return com.pokerstars.mpbba.api.b.o(this);
    }

    public /* synthetic */ boolean useParentForDeepLink() {
        return com.pokerstars.mpbba.api.b.p(this);
    }

    /* access modifiers changed from: protected */
    @NotNull
    public t6 y0() {
        return new c(this);
    }
}
