package com.pokerstars.casinog.views;

import ae.t2;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import ze.t;

public final class MfInfoLabelView extends FrameLayout {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final t2 f30589a = t2.b(LayoutInflater.from(getContext()), this, true);

    public MfInfoLabelView(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* access modifiers changed from: private */
    public static final void c(Function0 function0, View view) {
        function0.invoke();
    }

    public final void b(@NotNull String str, @NotNull Function0<Unit> function0) {
        t2 t2Var = this.f30589a;
        t2Var.f20202d.setText(str);
        t2Var.f20200b.setOnClickListener(new t(function0));
    }
}
