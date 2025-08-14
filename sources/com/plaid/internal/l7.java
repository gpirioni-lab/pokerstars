package com.plaid.internal;

import androidx.lifecycle.u0;
import androidx.lifecycle.x0;
import androidx.lifecycle.y0;
import o2.a;
import org.jetbrains.annotations.NotNull;

public final class l7 implements x0.b {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final h7 f22682a;

    public l7(@NotNull h7 h7Var) {
        this.f22682a = h7Var;
    }

    public <T extends u0> T create(@NotNull Class<T> cls) {
        return new j7(this.f22682a);
    }

    @NotNull
    public /* bridge */ /* synthetic */ u0 create(@NotNull Class cls, @NotNull a aVar) {
        return y0.b(this, cls, aVar);
    }
}
