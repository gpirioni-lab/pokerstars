package com.pokerstars.mpbba.api.components.starsweb;

import com.pokerstars.mpsrv.Authentication;
import java.util.Map;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import sk.y;

public final class MinimalAuthModule extends BaseStarsWebModule {
    public void buildFunctions(@NotNull Map<String, Function2<String, String[], Boolean>> map) {
        super.buildFunctions(map);
        map.putAll(n0.k(y.a("logout", new MinimalAuthModule$buildFunctions$1(this))));
    }

    /* access modifiers changed from: protected */
    public final boolean logout(@NotNull String str, @NotNull String[] strArr) {
        Authentication.requestLogout(false);
        return true;
    }

    @NotNull
    public String objectName() {
        return ModelNames.auth;
    }
}
