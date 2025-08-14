package com.plaid.internal;

import androidx.lifecycle.u0;
import androidx.lifecycle.x0;
import androidx.lifecycle.y0;
import o2.a;
import org.jetbrains.annotations.NotNull;

public final class x8 implements x0.b {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final t8 f23609a;

    public x8(@NotNull t8 t8Var) {
        this.f23609a = t8Var;
    }

    public <T extends u0> T create(@NotNull Class<T> cls) {
        if (cls.isAssignableFrom(w8.class)) {
            return new w8(this.f23609a);
        }
        throw new u7("Unsupported ViewModel");
    }

    @NotNull
    public /* bridge */ /* synthetic */ u0 create(@NotNull Class cls, @NotNull a aVar) {
        return y0.b(this, cls, aVar);
    }
}
