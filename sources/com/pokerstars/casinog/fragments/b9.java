package com.pokerstars.casinog.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.s;
import com.pokerstars.mf.x3;
import com.pokerstars.mf.y6;
import com.pokerstars.mf.z7;
import com.pokerstars.mpbba.R;
import com.pokerstars.mpbba.api.NavigationBarDelegate;
import com.pokerstars.mpbba.api.components.WebCashier2Fragment;
import com.pokerstars.mpbba.api.components.WebComponentsEnums;
import com.pokerstars.mpbba.api.e;
import com.pokerstars.mpbba.impl.activities.BaseActivityImpl;
import com.pokerstars.mpbba.impl.components.BaseWebScreen;
import java.util.List;
import ld.j1;
import ld.k1;
import tf.q;
import we.b2;
import we.g0;
import we.j;
import we.p1;

public class b9 extends WebCashier2Fragment implements z7 {
    private static final String L = b2.a();
    private final NavigationBarDelegate I = new a();
    protected x3 K;

    class a implements NavigationBarDelegate {
        a() {
        }

        public /* synthetic */ List getLeftButtons() {
            return e.a(this);
        }

        public /* synthetic */ List getRightButtons() {
            return e.b(this);
        }

        @NonNull
        public String getTitleText() {
            return q.l() instanceof tf.e ? "" : y6.f(b9.this.i0());
        }

        public /* synthetic */ View getTitleView() {
            return e.d(this);
        }
    }

    static /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f23879a;

        /* JADX WARNING: Can't wrap try/catch for region: R(14:0|1|2|3|4|5|6|7|8|9|10|11|12|14) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.pokerstars.mpbba.api.components.WebComponentsEnums$WebCashierMode[] r0 = com.pokerstars.mpbba.api.components.WebComponentsEnums.WebCashierMode.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f23879a = r0
                com.pokerstars.mpbba.api.components.WebComponentsEnums$WebCashierMode r1 = com.pokerstars.mpbba.api.components.WebComponentsEnums.WebCashierMode.HOME     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f23879a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.pokerstars.mpbba.api.components.WebComponentsEnums$WebCashierMode r1 = com.pokerstars.mpbba.api.components.WebComponentsEnums.WebCashierMode.DEPOSIT     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f23879a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.pokerstars.mpbba.api.components.WebComponentsEnums$WebCashierMode r1 = com.pokerstars.mpbba.api.components.WebComponentsEnums.WebCashierMode.CASHOUT     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f23879a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.pokerstars.mpbba.api.components.WebComponentsEnums$WebCashierMode r1 = com.pokerstars.mpbba.api.components.WebComponentsEnums.WebCashierMode.BALANCES     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f23879a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.pokerstars.mpbba.api.components.WebComponentsEnums$WebCashierMode r1 = com.pokerstars.mpbba.api.components.WebComponentsEnums.WebCashierMode.HISTORY     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f23879a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.pokerstars.mpbba.api.components.WebComponentsEnums$WebCashierMode r1 = com.pokerstars.mpbba.api.components.WebComponentsEnums.WebCashierMode.MANAGE_CURRENCIES     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.casinog.fragments.b9.b.<clinit>():void");
        }
    }

    private void F0(boolean z10, @Nullable String str) {
        boolean z11;
        Bundle y02 = y0();
        if (y02 == null) {
            y02 = new Bundle();
        }
        String str2 = L;
        if (z10 || (q.l() instanceof tf.e)) {
            z11 = true;
        } else {
            z11 = false;
        }
        y02.putBoolean(str2, z11);
        if (p1.u(str)) {
            y02.putString(BaseWebScreen.STYLE_NAME, str);
        }
        setArguments(y02);
    }

    private Bundle y0() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments;
        }
        return new Bundle();
    }

    public b9 A0(boolean z10, @Nullable String str) {
        super.initBalances();
        F0(z10, str);
        return this;
    }

    public b9 B0(boolean z10, @Nullable String str) {
        super.initCashout();
        F0(z10, str);
        return this;
    }

    public b9 C0(boolean z10, @Nullable String str) {
        super.initDeposit();
        F0(z10, str);
        return this;
    }

    public b9 D0(boolean z10, @Nullable String str) {
        super.initHome();
        F0(z10, str);
        return this;
    }

    public b9 E0(@NonNull String str, boolean z10, @Nullable String str2) {
        super.initUrl(str);
        F0(z10, str2);
        return this;
    }

    /* access modifiers changed from: protected */
    public void createOverlayCloseButton(@NonNull ViewGroup viewGroup) {
        if (com.pokerstars.mf.b2.i("cashier_close_button_for_redirected_screens", false)) {
            s activity = getActivity();
            if (activity instanceof BaseActivityImpl) {
                View createRightBackButton = ((BaseActivityImpl) activity).createRightBackButton();
                int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.overlay_right_button_padding);
                createRightBackButton.setPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
                if (createRightBackButton instanceof ImageView) {
                    ((ImageView) createRightBackButton).setImageDrawable(d0.a.b(activity, k1.ic_btn_close_onblack_selector));
                }
                viewGroup.addView(createRightBackButton);
            }
        }
    }

    public NavigationBarDelegate getNavigationBarDelegate() {
        if (z0()) {
            return this.I;
        }
        return null;
    }

    public String getStyleName() {
        String str = null;
        if (getArguments() != null) {
            str = getArguments().getString(BaseWebScreen.STYLE_NAME, (String) null);
        }
        if (p1.u(str)) {
            return str;
        }
        if (g0.F()) {
            return "@wide-screen-dialog";
        }
        return super.getStyleName();
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public String i0() {
        Bundle arguments = getArguments();
        if (!j.e(arguments) || arguments == null) {
            return "sn.gai.dontsend";
        }
        return arguments.getString(y6.f31842a, "sn.gai.dontsend");
    }

    /* access modifiers changed from: protected */
    public void initImpl(@NonNull WebComponentsEnums.WebCashierMode webCashierMode, @Nullable String str) {
        String str2;
        super.initImpl(webCashierMode, str);
        int i10 = b.f23879a[webCashierMode.ordinal()];
        if (i10 == 2) {
            str2 = "sn.deposit";
        } else if (i10 == 3) {
            str2 = "sn.cashout";
        } else if (i10 == 4) {
            str2 = "sn.balances";
        } else if (i10 == 5) {
            str2 = "sn.transaction-history";
        } else if (i10 != 6) {
            str2 = "sn.cashier";
        } else {
            str2 = "sn.manage-currencies";
        }
        Bundle y02 = y0();
        y02.putString(y6.f31842a, str2);
        setArguments(y02);
    }

    public boolean isTabBarVisible() {
        return false;
    }

    @NonNull
    public View onCreateView(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        x3 x3Var = new x3(i0());
        this.K = x3Var;
        return x3Var.x(super.onCreateView(layoutInflater, viewGroup, bundle), layoutInflater, bundle);
    }

    public void onDestroyView() {
        x3 x3Var = this.K;
        if (x3Var != null) {
            x3Var.y();
        }
        super.onDestroyView();
    }

    public void onFragmentFocusChanged(boolean z10) {
        if (j.e(this.K)) {
            this.K.B(z10);
        }
        if (z10) {
            sd.a.h(i0());
            s activity = getActivity();
            View view = getView();
            if (activity != null && view != null) {
                g0.M(activity, view, j1.nav_transparent_dark, true);
            }
        }
    }

    public void onPause() {
        super.onPause();
        this.K.E(false);
    }

    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (j.e(this.K)) {
            this.K.D(getActivity());
        }
    }

    public boolean shouldClose() {
        return true;
    }

    public void showLoadingViewVisible(boolean z10) {
        if (!z10) {
            super.showLoadingViewVisible(false);
        }
        this.K.E(z10);
    }

    public boolean z0() {
        Bundle arguments = getArguments();
        if (arguments == null || !arguments.getBoolean(L)) {
            return false;
        }
        return true;
    }
}
