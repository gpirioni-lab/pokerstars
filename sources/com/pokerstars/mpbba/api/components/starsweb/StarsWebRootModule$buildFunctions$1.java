package com.pokerstars.mpbba.api.components.starsweb;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.p;
import org.jetbrains.annotations.NotNull;

/* synthetic */ class StarsWebRootModule$buildFunctions$1 extends p implements Function2<String, String[], Boolean> {
    StarsWebRootModule$buildFunctions$1(Object obj) {
        super(2, obj, StarsWebRootModule.class, "setWebViewSize", "setWebViewSize(Ljava/lang/String;[Ljava/lang/String;)Z", 0);
    }

    @NotNull
    public final Boolean invoke(@NotNull String str, @NotNull String[] strArr) {
        return Boolean.valueOf(((StarsWebRootModule) this.receiver).setWebViewSize(str, strArr));
    }
}
