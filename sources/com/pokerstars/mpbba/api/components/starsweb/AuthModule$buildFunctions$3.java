package com.pokerstars.mpbba.api.components.starsweb;

import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.p;
import org.jetbrains.annotations.NotNull;

/* synthetic */ class AuthModule$buildFunctions$3 extends p implements Function2<String, String[], Boolean> {
    AuthModule$buildFunctions$3(Object obj) {
        super(2, obj, AuthModule.class, WebComponentsConstants.RECONNECT, "reconnect(Ljava/lang/String;[Ljava/lang/String;)Z", 0);
    }

    @NotNull
    public final Boolean invoke(@NotNull String str, @NotNull String[] strArr) {
        return Boolean.valueOf(((AuthModule) this.receiver).reconnect(str, strArr));
    }
}
