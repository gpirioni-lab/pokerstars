package ce;

import ae.v0;
import android.graphics.Point;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.pokerstars.casinog.fragments.o;
import com.pokerstars.casinog.views.d;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y7;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.FragmentDelegate;
import com.pokerstars.mpbba.api.NavigationBarDelegate;
import com.pokerstars.mpbba.api.b;
import com.pokerstars.mpbba.api.g;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import hf.i;
import hf.u0;
import org.jetbrains.annotations.NotNull;
import sd.c;
import we.g0;

public final class n extends o implements FragmentDelegate {
    private v0 O;

    /* access modifiers changed from: private */
    public static final void H0(n nVar, View view) {
        c.f28159a.q("explorePokerStars");
        nVar.dismiss();
    }

    /* access modifiers changed from: private */
    public static final void I0(n nVar, View view) {
        c.f28159a.q(WebComponentsConstants.DEPOSIT);
        i.j().g((Fragment) null, u0.I("sn.deposit"));
        nVar.dismiss();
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
        return "sn.r2d.rmf-congratulations";
    }

    public /* synthetic */ FragmentDelegate.ScreenOrientation getScreenOrientation() {
        return b.g(this);
    }

    public /* synthetic */ Class getStateToFinishOnDismiss() {
        return g.a(this);
    }

    public /* synthetic */ String getStyleName() {
        return b.h(this);
    }

    public /* synthetic */ boolean isTabBarVisible() {
        return b.i(this);
    }

    public /* synthetic */ boolean onBackPressed() {
        return b.j(this);
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        v0 c10 = v0.c(layoutInflater, viewGroup, false);
        this.O = c10;
        return c10.b();
    }

    public void onDestroyView() {
        this.O = null;
        super.onDestroyView();
    }

    public /* synthetic */ void onFragmentFocusChanged(boolean z10) {
        b.k(this, z10);
    }

    public /* synthetic */ void onNavigationElementsUpdated() {
        b.l(this);
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        int i10;
        super.onViewCreated(view, bundle);
        c.f28159a.C("sn.r2d.rmf-congratulations");
        v0 v0Var = this.O;
        if (v0Var != null) {
            ImageView imageView = v0Var.f20255d;
            if (!g0.E()) {
                i10 = 0;
            } else {
                i10 = 8;
            }
            imageView.setVisibility(i10);
            v0Var.f20258g.setText(z2.r("TXTMOB_Congratulations_2", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            TextView textView = v0Var.f20257f;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(z2.r("TXTWCL_You_have_successfully_created__ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            sb2.append(' ');
            sb2.append(z2.r("TXTWCL_Make_your_first_deposit_and_cl_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            textView.setText(sb2);
            Button button = v0Var.f20253b;
            button.setText(z2.r("TXTCLI_Explore_PokerStars", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            button.setOnClickListener(new l(this));
            Button button2 = v0Var.f20254c;
            button2.setText(z2.r("TXTCLI_Deposit", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            button2.setOnClickListener(new m(this));
        }
    }

    public /* synthetic */ boolean shouldClose() {
        return b.m(this);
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

    public void z0(@NotNull View view) {
        d.K(view, w1.L(y7.e().h("@r2d-rmf-congratulations-style")));
    }
}
