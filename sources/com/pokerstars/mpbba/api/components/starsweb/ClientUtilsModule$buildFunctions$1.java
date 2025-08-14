package com.pokerstars.mpbba.api.components.starsweb;

import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.p;
import org.jetbrains.annotations.NotNull;

/* synthetic */ class ClientUtilsModule$buildFunctions$1 extends p implements Function2<String, String[], Boolean> {
    ClientUtilsModule$buildFunctions$1(Object obj) {
        super(2, obj, ClientUtilsModule.class, FirebaseAnalytics.Event.SHARE, "share(Ljava/lang/String;[Ljava/lang/String;)Z", 0);
    }

    @NotNull
    public final Boolean invoke(@NotNull String str, @NotNull String[] strArr) {
        return Boolean.valueOf(((ClientUtilsModule) this.receiver).share(str, strArr));
    }
}
