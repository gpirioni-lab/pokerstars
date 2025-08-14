package com.google.android.material.internal;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Build;
import android.view.Window;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.graphics.d;
import androidx.core.view.t2;
import com.google.android.material.color.MaterialColors;

public class EdgeToEdgeUtils {
    private static final int EDGE_TO_EDGE_BAR_ALPHA = 128;

    private EdgeToEdgeUtils() {
    }

    public static void applyEdgeToEdge(@NonNull Window window, boolean z10) {
        applyEdgeToEdge(window, z10, (Integer) null, (Integer) null);
    }

    @TargetApi(21)
    private static int getNavigationBarColor(Context context, boolean z10) {
        if (z10 && Build.VERSION.SDK_INT < 27) {
            return d.k(MaterialColors.getColor(context, 16843858, -16777216), 128);
        }
        if (z10) {
            return 0;
        }
        return MaterialColors.getColor(context, 16843858, -16777216);
    }

    @TargetApi(21)
    private static int getStatusBarColor(Context context, boolean z10) {
        if (z10 && Build.VERSION.SDK_INT < 23) {
            return d.k(MaterialColors.getColor(context, 16843857, -16777216), 128);
        }
        if (z10) {
            return 0;
        }
        return MaterialColors.getColor(context, 16843857, -16777216);
    }

    private static boolean isUsingLightSystemBar(int i10, boolean z10) {
        return MaterialColors.isColorLight(i10) || (i10 == 0 && z10);
    }

    public static void setLightNavigationBar(@NonNull Window window, boolean z10) {
        t2.a(window, window.getDecorView()).c(z10);
    }

    public static void setLightStatusBar(@NonNull Window window, boolean z10) {
        t2.a(window, window.getDecorView()).d(z10);
    }

    public static void applyEdgeToEdge(@NonNull Window window, boolean z10, @Nullable Integer num, @Nullable Integer num2) {
        boolean z11 = false;
        boolean z12 = num == null || num.intValue() == 0;
        if (num2 == null || num2.intValue() == 0) {
            z11 = true;
        }
        if (z12 || z11) {
            int color = MaterialColors.getColor(window.getContext(), 16842801, -16777216);
            if (z12) {
                num = Integer.valueOf(color);
            }
            if (z11) {
                num2 = Integer.valueOf(color);
            }
        }
        t2.b(window, !z10);
        int statusBarColor = getStatusBarColor(window.getContext(), z10);
        int navigationBarColor = getNavigationBarColor(window.getContext(), z10);
        window.setStatusBarColor(statusBarColor);
        window.setNavigationBarColor(navigationBarColor);
        setLightStatusBar(window, isUsingLightSystemBar(statusBarColor, MaterialColors.isColorLight(num.intValue())));
        setLightNavigationBar(window, isUsingLightSystemBar(navigationBarColor, MaterialColors.isColorLight(num2.intValue())));
    }
}
