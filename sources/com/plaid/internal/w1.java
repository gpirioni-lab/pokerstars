package com.plaid.internal;

import android.text.style.ClickableSpan;
import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

public final class w1 extends ClickableSpan {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final Function1<Object, Unit> f23510a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final Object f23511b;

    public w1(@NotNull Function1<Object, Unit> function1, @NotNull Object obj) {
        this.f23510a = function1;
        this.f23511b = obj;
    }

    public void onClick(@NotNull View view) {
        this.f23510a.invoke(this.f23511b);
    }
}
