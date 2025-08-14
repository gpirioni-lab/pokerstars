package com.pokerstars.casinog.fragments;

import android.graphics.Point;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.s;
import com.pokerstars.casinog.activities.AdaptiveDialogActivity;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.h4;
import com.pokerstars.mf.i4;
import com.pokerstars.mf.s9;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.x3;
import com.pokerstars.mf.y7;
import com.pokerstars.mf.z7;
import com.pokerstars.mpbba.api.FragmentDelegate;
import com.pokerstars.mpbba.api.NavigationBarDelegate;
import com.pokerstars.mpbba.api.b;
import com.pokerstars.mpbba.api.g;
import com.pokerstars.mpbba.api.utils.StateMachineHelperKt;
import java.lang.ref.WeakReference;
import ld.j1;
import org.jetbrains.annotations.NotNull;
import sf.e;
import we.g0;

public abstract class q extends Fragment implements FragmentDelegate, i4, z7 {
    protected x3 I;
    private t6 K;
    private s9 L;

    public static final class a implements s9 {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final WeakReference<q> f24354a;

        public a(@NotNull WeakReference<q> weakReference) {
            this.f24354a = weakReference;
        }

        public void c0() {
            View view;
            q qVar = this.f24354a.get();
            if (qVar != null && (view = qVar.getView()) != null) {
                qVar.y0(view);
            }
        }
    }

    private final void A0() {
        t6 t6Var = this.K;
        if (t6Var != null) {
            t6Var.b();
        }
        this.K = null;
    }

    private final boolean C0() {
        s activity = getActivity();
        AdaptiveDialogActivity adaptiveDialogActivity = activity instanceof AdaptiveDialogActivity ? (AdaptiveDialogActivity) activity : null;
        if (adaptiveDialogActivity != null) {
            return adaptiveDialogActivity.forceFullScreenPresentation();
        }
        return false;
    }

    public /* synthetic */ void B0() {
        h4.a(this);
    }

    public void D0(@NotNull View view, @NotNull s sVar) {
        if (!g3.u(this) || C0()) {
            g0.M(sVar, view, j1.lobby_tab_background, g0.d());
        } else {
            g0.M(sVar, view, j1.black, true);
        }
    }

    public /* synthetic */ void computeMinimumSizes(Point point) {
        b.a(this, point);
    }

    public /* synthetic */ boolean forceDialogPresentationOfChildren() {
        return b.b(this);
    }

    public /* synthetic */ Fragment getDrawerFragment(FragmentDelegate.DrawerType drawerType) {
        return b.c(this, drawerType);
    }

    public /* synthetic */ NavigationBarDelegate getNavigationBarDelegate() {
        return b.d(this);
    }

    public /* synthetic */ float getRequestedMinimumHeightPercent() {
        return b.e(this);
    }

    public /* synthetic */ float getRequestedMinimumWidthPercent() {
        return b.f(this);
    }

    @NotNull
    public String getScreenName() {
        return i0();
    }

    @NotNull
    public FragmentDelegate.ScreenOrientation getScreenOrientation() {
        return g0.s();
    }

    public /* synthetic */ Class getStateToFinishOnDismiss() {
        return g.a(this);
    }

    public String getStyleName() {
        return e.g(getArguments(), "@wide-screen-dialog");
    }

    public /* synthetic */ boolean isTabBarVisible() {
        return b.i(this);
    }

    public /* synthetic */ boolean onBackPressed() {
        return b.j(this);
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        y7.e().q(g0.d());
        StateMachineHelperKt.registerStateFinishOnDismiss(this);
    }

    public void onDestroyView() {
        x3 x3Var = this.I;
        if (x3Var != null) {
            x3Var.z();
        }
        x3 x3Var2 = this.I;
        if (x3Var2 != null) {
            x3Var2.y();
        }
        y7.e().n(this.L);
        this.L = null;
        A0();
        super.onDestroyView();
    }

    public void onFragmentFocusChanged(boolean z10) {
        x3 x3Var = this.I;
        if (x3Var != null) {
            x3Var.B(z10);
        }
        x3 x3Var2 = this.I;
        if (x3Var2 != null) {
            x3Var2.I(!z10);
        }
    }

    public /* synthetic */ void onNavigationElementsUpdated() {
        b.l(this);
    }

    public void onPause() {
        x3 x3Var = this.I;
        if (x3Var != null) {
            x3Var.I(true);
        }
        super.onPause();
    }

    public void onResume() {
        super.onResume();
        x3 x3Var = this.I;
        if (x3Var != null) {
            x3Var.I(false);
        }
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (this.K == null) {
            this.K = z0();
        }
        if (this.L == null) {
            this.L = new a(new WeakReference(this));
        }
        y7.e().d(this.L);
        y0(view);
    }

    public boolean shouldClose() {
        return false;
    }

    public /* synthetic */ boolean showBackButtonInsteadOfLeftDrawerIcon() {
        return b.n(this);
    }

    public /* synthetic */ boolean showLeftBackButton() {
        return b.o(this);
    }

    public /* synthetic */ boolean useParentForDeepLink() {
        return b.p(this);
    }

    public void y0(@NotNull View view) {
        s activity = getActivity();
        if (activity != null) {
            D0(view, activity);
        }
    }

    /* access modifiers changed from: protected */
    public abstract t6 z0();
}
