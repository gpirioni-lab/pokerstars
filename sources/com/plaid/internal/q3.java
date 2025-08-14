package com.plaid.internal;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class q3 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final kd f23155a;

    public q3(@NotNull kd kdVar) {
        this.f23155a = kdVar;
    }

    @NotNull
    public final o3 a(@NotNull p3<?> p3Var) {
        return a(p3Var.f23020a);
    }

    @NotNull
    public final o3 a(String str) {
        if (Intrinsics.a(str, df.class.getSimpleName())) {
            return new df(this.f23155a);
        }
        throw new IllegalArgumentException(Intrinsics.i("Unknown crash api class: ", str));
    }
}
