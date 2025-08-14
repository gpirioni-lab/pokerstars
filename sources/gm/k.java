package gm;

import cm.h;
import im.q;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.error.j;
import kotlin.reflect.jvm.internal.impl.types.g0;
import kotlin.reflect.jvm.internal.impl.types.h0;
import kotlin.reflect.jvm.internal.impl.types.o0;
import lm.a;
import org.jetbrains.annotations.NotNull;
import ym.r;

public final class k implements r {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final k f41683a = new k();

    private k() {
    }

    @NotNull
    public g0 a(@NotNull q qVar, @NotNull String str, @NotNull o0 o0Var, @NotNull o0 o0Var2) {
        if (!Intrinsics.a(str, "kotlin.jvm.PlatformType")) {
            return kotlin.reflect.jvm.internal.impl.types.error.k.d(j.ERROR_FLEXIBLE_TYPE, str, o0Var.toString(), o0Var2.toString());
        } else if (qVar.s(a.f43636g)) {
            return new h(o0Var, o0Var2);
        } else {
            return h0.d(o0Var, o0Var2);
        }
    }
}
