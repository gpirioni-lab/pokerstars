package com.pokerstars.mf;

import com.pokerstars.mpbba.api.PlatformApplication;
import com.pokerstars.mpsrv.Authorization;
import org.jetbrains.annotations.NotNull;

public final class v1 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final v1 f31736a = new v1();

    private v1() {
    }

    public static final boolean a() {
        return c("ng-debug-casino-games", false);
    }

    public static final boolean b() {
        return !c("ng-casino-auto-refresh-disabled", false);
    }

    public static final boolean c(@NotNull String str, boolean z10) {
        boolean z11;
        if (PlatformApplication.getInstance().isStarted()) {
            z11 = Authorization.isFeatureVisible(str, z10);
        } else {
            z11 = false;
        }
        j1.d(z11, "HSP:" + str);
        return z11;
    }

    public static /* synthetic */ boolean d(String str, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return c(str, z10);
    }

    public static final boolean e() {
        return c("ng_isp_enabled", false);
    }

    public static final boolean f() {
        return c("Visibility_MyStars_BonusCash", false);
    }

    public static final boolean g() {
        return c("PromoExp_PromotionsAndRewards", false);
    }

    public static final boolean h() {
        return c("EnableExchange", false);
    }

    public static final boolean i() {
        return c("ng-native-close-box-sotd-enabled", false);
    }

    public static final boolean j() {
        return c("StarsWebHelp", false);
    }

    public static final boolean k() {
        return c("verify-doc", false);
    }

    public static final boolean l() {
        return c("ng-block-vulnerable-players", false);
    }

    public static final boolean m() {
        return c("ng_power_path", false);
    }
}
