package com.plaid.internal;

import kotlin.Unit;
import kotlin.coroutines.d;
import org.jetbrains.annotations.NotNull;

public final class sg implements ie, vh {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final d9 f23283a;

    public sg(@NotNull d9 d9Var) {
        this.f23283a = d9Var;
    }

    public Object a(@NotNull d<? super String> dVar) {
        return this.f23283a.a("webview_fallback_id_state", "webview_fallback_id", dVar);
    }

    public Object b(@NotNull d<? super Unit> dVar) {
        Object a10 = this.f23283a.a("webview_fallback_id_state", dVar);
        return a10 == d.f() ? a10 : Unit.f39065a;
    }

    public Object a(@NotNull String str, @NotNull d<? super Unit> dVar) {
        Object a10 = this.f23283a.a("webview_fallback_id_state", "webview_fallback_id", str, dVar);
        return a10 == d.f() ? a10 : Unit.f39065a;
    }
}
