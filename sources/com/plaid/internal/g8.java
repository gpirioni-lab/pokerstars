package com.plaid.internal;

import androidx.lifecycle.u0;
import androidx.lifecycle.x0;
import androidx.lifecycle.y0;
import o2.a;
import org.jetbrains.annotations.NotNull;

public final class g8 implements x0.b {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final d8 f22210a;

    public g8(@NotNull d8 d8Var) {
        this.f22210a = d8Var;
    }

    public <T extends u0> T create(@NotNull Class<T> cls) {
        return new f8(this.f22210a);
    }

    @NotNull
    public /* bridge */ /* synthetic */ u0 create(@NotNull Class cls, @NotNull a aVar) {
        return y0.b(this, cls, aVar);
    }
}
