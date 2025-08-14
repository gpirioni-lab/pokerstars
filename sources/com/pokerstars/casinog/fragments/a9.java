package com.pokerstars.casinog.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.pokerstars.mf.h4;
import com.pokerstars.mf.i4;
import com.pokerstars.mf.x3;
import com.pokerstars.mf.y6;
import com.pokerstars.mf.z7;
import com.pokerstars.mpbba.api.NavigationBarDelegate;
import com.pokerstars.mpbba.api.components.WebBonusesFragment;
import com.pokerstars.mpbba.api.components.WebComponentsEnums;
import com.pokerstars.mpbba.impl.components.BaseWebScreen;
import java.math.BigInteger;
import java.util.List;
import sf.e;
import we.h;
import we.j;

public class a9 extends WebBonusesFragment implements z7, i4, NavigationBarDelegate {
    protected x3 I;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f23856a;

        /* JADX WARNING: Can't wrap try/catch for region: R(14:0|1|2|3|4|5|6|7|8|9|10|11|12|14) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.pokerstars.mpbba.api.components.WebComponentsEnums$WebBonusesMode[] r0 = com.pokerstars.mpbba.api.components.WebComponentsEnums.WebBonusesMode.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f23856a = r0
                com.pokerstars.mpbba.api.components.WebComponentsEnums$WebBonusesMode r1 = com.pokerstars.mpbba.api.components.WebComponentsEnums.WebBonusesMode.INSTANT_BONUSES     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f23856a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.pokerstars.mpbba.api.components.WebComponentsEnums$WebBonusesMode r1 = com.pokerstars.mpbba.api.components.WebComponentsEnums.WebBonusesMode.RELEASE_BONUSES     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f23856a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.pokerstars.mpbba.api.components.WebComponentsEnums$WebBonusesMode r1 = com.pokerstars.mpbba.api.components.WebComponentsEnums.WebBonusesMode.MINI_GAMES_TICKETS     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f23856a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.pokerstars.mpbba.api.components.WebComponentsEnums$WebBonusesMode r1 = com.pokerstars.mpbba.api.components.WebComponentsEnums.WebBonusesMode.FREE_SPINS_BONUSES     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f23856a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.pokerstars.mpbba.api.components.WebComponentsEnums$WebBonusesMode r1 = com.pokerstars.mpbba.api.components.WebComponentsEnums.WebBonusesMode.SPORTS_BONUS_CASH     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f23856a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.pokerstars.mpbba.api.components.WebComponentsEnums$WebBonusesMode r1 = com.pokerstars.mpbba.api.components.WebComponentsEnums.WebBonusesMode.SPORTS_FREE_BETS     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.casinog.fragments.a9.a.<clinit>():void");
        }
    }

    public a9 A0(WebComponentsEnums.WebBonusesMode webBonusesMode, BigInteger bigInteger, y6.b bVar) {
        initImpl(webBonusesMode, bigInteger);
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        arguments.putString(y6.f31843b, bVar.f31848id);
        arguments.putString(BaseWebScreen.STYLE_NAME, e.g(getArguments(), ""));
        setArguments(arguments);
        return this;
    }

    public /* synthetic */ List getLeftButtons() {
        return com.pokerstars.mpbba.api.e.a(this);
    }

    public NavigationBarDelegate getNavigationBarDelegate() {
        return this;
    }

    public /* synthetic */ List getRightButtons() {
        return com.pokerstars.mpbba.api.e.b(this);
    }

    public String getStyleName() {
        return y6.g(super.getStyleName(), e.f(getArguments()), e.g(getArguments(), ""));
    }

    @Nullable
    public String getTitleText() {
        return y6.f(i0());
    }

    public /* synthetic */ View getTitleView() {
        return com.pokerstars.mpbba.api.e.d(this);
    }

    @NonNull
    public String i0() {
        Bundle arguments = getArguments();
        if (j.e(arguments)) {
            return arguments.getString(y6.f31842a);
        }
        return "sn.gai.dontsend";
    }

    /* access modifiers changed from: protected */
    public void initImpl(WebComponentsEnums.WebBonusesMode webBonusesMode, BigInteger bigInteger) {
        String str;
        super.initImpl(webBonusesMode, bigInteger);
        switch (a.f23856a[webBonusesMode.ordinal()]) {
            case 1:
                break;
            case 2:
                str = "sn.release.bonus";
                break;
            case 3:
                str = "sn.instant.mgtickets";
                break;
            case 4:
                str = "sn.instant.spins";
                break;
            case 5:
                str = "sn.sports.bonus.cash";
                break;
            case 6:
                str = "sn.sports.freebets";
                break;
            default:
                String name = getClass().getName();
                h.w("WebBonusMode is not handled !!! Check this web web bonuses mode:  ", name, "webBonusesMode=" + webBonusesMode.getTag());
                break;
        }
        str = "sn.instant.bonus";
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        arguments.putString(y6.f31842a, str);
        setArguments(arguments);
    }

    public boolean isTabBarVisible() {
        return false;
    }

    @NonNull
    public View onCreateView(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        x3 x3Var = new x3(i0());
        this.I = x3Var;
        return x3Var.x(super.onCreateView(layoutInflater, viewGroup, bundle), layoutInflater, bundle);
    }

    public void onDestroyView() {
        x3 x3Var = this.I;
        if (x3Var != null) {
            x3Var.y();
        }
        super.onDestroyView();
    }

    public void onFragmentFocusChanged(boolean z10) {
        if (j.e(this.I)) {
            this.I.B(z10);
        }
        if (z10) {
            z0();
        }
    }

    public void onPause() {
        super.onPause();
        this.I.E(false);
    }

    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (j.e(this.I)) {
            this.I.D(getActivity());
        }
    }

    public void showLoadingViewVisible(boolean z10) {
        if (!z10) {
            super.showLoadingViewVisible(false);
        }
        if (j.e(this.I)) {
            this.I.E(z10);
        }
    }

    public /* synthetic */ void z0() {
        h4.a(this);
    }
}
