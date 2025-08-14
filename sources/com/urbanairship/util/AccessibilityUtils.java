package com.urbanairship.util;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.core.view.accessibility.l;
import androidx.core.view.accessibility.o;
import androidx.core.view.n0;

public final class AccessibilityUtils {
    private AccessibilityUtils() {
    }

    public static void setClickActionLabel(@NonNull View view, @NonNull String str) {
        n0.r0(view, l.a.f4698i, str, (o) null);
    }

    public static void setClickActionLabel(@NonNull View view, int i10) {
        setClickActionLabel(view, view.getResources().getString(i10));
    }
}
