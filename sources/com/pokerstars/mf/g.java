package com.pokerstars.mf;

import com.pokerstars.mf.w;
import com.pokerstars.mpsrv.PYREnvironment;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tf.q;
import we.h;

public final class g extends w {
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    public static final g f31172p = new g();
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    public static final PYREnvironment f31173q = x(w.f31748c.e());

    private g() {
    }

    @NotNull
    public static final String v() {
        return s.C0(f31173q.name(), "PYRE_").toLowerCase(Locale.ROOT);
    }

    public static final boolean w() {
        w.a aVar = w.f31748c;
        return aVar.o() || aVar.n();
    }

    @NotNull
    public static final PYREnvironment x(@NotNull String str) {
        PYREnvironment pYREnvironment;
        PYREnvironment[] values = PYREnvironment.values();
        int length = values.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                pYREnvironment = null;
                break;
            }
            pYREnvironment = values[i10];
            String name = pYREnvironment.name();
            String upperCase = str.toUpperCase(Locale.ROOT);
            if (Intrinsics.a(name, "PYRE_" + upperCase)) {
                break;
            }
            i10++;
        }
        if (pYREnvironment != null) {
            return pYREnvironment;
        }
        h.w("Invalid environment", "MfAppConfig", str + " is not valid environment");
        return PYREnvironment.PYRE_PR;
    }

    public static final boolean y() {
        return !w.f31748c.n() && q.f39874p0.c().u();
    }
}
