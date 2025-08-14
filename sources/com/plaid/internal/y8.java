package com.plaid.internal;

import android.text.style.ClickableSpan;
import android.view.View;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalAction;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

public final class y8 extends ClickableSpan {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final Function1<Common$LocalAction, Unit> f23651a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final Common$LocalAction f23652b;

    public y8(@NotNull Function1<? super Common$LocalAction, Unit> function1, @NotNull Common$LocalAction common$LocalAction) {
        this.f23651a = function1;
        this.f23652b = common$LocalAction;
    }

    public void onClick(@NotNull View view) {
        this.f23651a.invoke(this.f23652b);
    }
}
