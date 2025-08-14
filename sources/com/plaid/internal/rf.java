package com.plaid.internal;

import android.widget.TextView;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;

public final class rf {
    public static final void a(@NotNull TextView textView, String str) {
        Unit unit;
        if (str == null) {
            unit = null;
        } else {
            textView.setVisibility(0);
            textView.setText(str);
            unit = Unit.f39065a;
        }
        if (unit == null) {
            textView.setVisibility(8);
        }
    }
}
