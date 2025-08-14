package com.plaid.internal;

import androidx.lifecycle.u0;
import androidx.lifecycle.x0;
import androidx.lifecycle.y0;
import kotlin.jvm.functions.Function1;
import o2.a;
import org.jetbrains.annotations.NotNull;

public final class ph implements x0.b {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final Function1<xa, nh> f23131a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final xa f23132b;

    public ph(@NotNull Function1<? super xa, ? extends nh> function1, @NotNull xa xaVar) {
        this.f23131a = function1;
        this.f23132b = xaVar;
    }

    public <T extends u0> T create(@NotNull Class<T> cls) {
        return (u0) this.f23131a.invoke(this.f23132b);
    }

    @NotNull
    public /* bridge */ /* synthetic */ u0 create(@NotNull Class cls, @NotNull a aVar) {
        return y0.b(this, cls, aVar);
    }
}
