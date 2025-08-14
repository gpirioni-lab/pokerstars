package com.plaid.internal;

import androidx.lifecycle.u0;
import androidx.lifecycle.x0;
import androidx.lifecycle.y0;
import o2.a;
import org.jetbrains.annotations.NotNull;

public final class ga implements x0.b {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final ea f22211a;

    public ga(@NotNull ea eaVar) {
        this.f22211a = eaVar;
    }

    public <T extends u0> T create(@NotNull Class<T> cls) {
        if (cls.isAssignableFrom(ma.class)) {
            return new ma(this.f22211a);
        }
        throw new u7("Unsupported ViewModel");
    }

    @NotNull
    public /* bridge */ /* synthetic */ u0 create(@NotNull Class cls, @NotNull a aVar) {
        return y0.b(this, cls, aVar);
    }
}
