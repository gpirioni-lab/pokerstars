package com.pokerstars.casinog.views;

import ae.f0;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import org.jetbrains.annotations.NotNull;
import we.i;

public final class MfErrorView extends FrameLayout {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final f0 f30585a = f0.b(LayoutInflater.from(getContext()), this, true);

    public MfErrorView(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public final void a() {
        i.f28681a.c(this);
    }

    public final void b(String str) {
        this.f30585a.f19453d.setText(str);
        boolean z10 = false;
        if (str != null && str.length() > 0) {
            z10 = true;
        }
        if (z10) {
            i.f28681a.b(this);
        } else {
            a();
        }
    }
}
