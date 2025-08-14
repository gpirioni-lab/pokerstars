package com.pokerstars.mpbba.api.components.starsweb;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.p;
import org.jetbrains.annotations.NotNull;

/* synthetic */ class AppModule$buildFunctions$2 extends p implements Function2<String, String[], Boolean> {
    AppModule$buildFunctions$2(Object obj) {
        super(2, obj, AppModule.class, "registerFallbackUrlForScheme", "registerFallbackUrlForScheme(Ljava/lang/String;[Ljava/lang/String;)Z", 0);
    }

    @NotNull
    public final Boolean invoke(@NotNull String str, @NotNull String[] strArr) {
        return Boolean.valueOf(((AppModule) this.receiver).registerFallbackUrlForScheme(str, strArr));
    }
}
