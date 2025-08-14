package com.pokerstars.mf;

import java.util.Map;
import org.jetbrains.annotations.NotNull;
import vf.l;
import we.g0;
import we.m;

public final class a8 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a8 f30976a = new a8();

    /* renamed from: b  reason: collision with root package name */
    private static int f30977b;

    /* renamed from: c  reason: collision with root package name */
    private static int f30978c;

    private a8() {
    }

    public final boolean a(int i10) {
        return m.a(f30977b, i10);
    }

    public final boolean b(int i10) {
        return m.a(f30978c, i10);
    }

    public final void c(int i10, boolean z10) {
        int i11;
        if (z10) {
            i11 = m.c(f30977b, i10);
        } else {
            i11 = m.b(f30977b, i10);
        }
        f30977b = i11;
    }

    public final void d(int i10, boolean z10) {
        int i11;
        if (z10) {
            i11 = m.c(f30978c, i10);
        } else {
            i11 = m.b(f30978c, i10);
        }
        f30978c = i11;
    }

    public final boolean e(int i10) {
        return g0.z() && a(i10) && !b(i10);
    }

    public final boolean f() {
        for (Map.Entry<String, Integer> value : l.f40271a.a().entrySet()) {
            if (e(((Number) value.getValue()).intValue())) {
                return true;
            }
        }
        return false;
    }
}
