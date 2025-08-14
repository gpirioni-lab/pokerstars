package com.pokerstars.mpbba.api.components.starsweb;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.p;
import org.jetbrains.annotations.NotNull;

/* synthetic */ class AppModule$buildFunctions$9 extends p implements Function2<String, String[], Boolean> {
    AppModule$buildFunctions$9(Object obj) {
        super(2, obj, AppModule.class, "setDepositBonusVisibility", "setDepositBonusVisibility(Ljava/lang/String;[Ljava/lang/String;)Z", 0);
    }

    @NotNull
    public final Boolean invoke(@NotNull String str, @NotNull String[] strArr) {
        return Boolean.valueOf(((AppModule) this.receiver).setDepositBonusVisibility(str, strArr));
    }
}
