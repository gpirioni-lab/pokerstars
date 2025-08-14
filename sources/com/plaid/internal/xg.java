package com.plaid.internal;

import androidx.lifecycle.u0;
import androidx.lifecycle.x0;
import androidx.lifecycle.y0;
import o2.a;
import org.jetbrains.annotations.NotNull;

public final class xg implements x0.b {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final og f23633a;

    public xg(@NotNull og ogVar) {
        this.f23633a = ogVar;
    }

    public <T extends u0> T create(@NotNull Class<T> cls) {
        if (cls.isAssignableFrom(vg.class)) {
            return new vg(this.f23633a);
        }
        throw new u7("Unsupported ViewModel");
    }

    @NotNull
    public /* bridge */ /* synthetic */ u0 create(@NotNull Class cls, @NotNull a aVar) {
        return y0.b(this, cls, aVar);
    }
}
