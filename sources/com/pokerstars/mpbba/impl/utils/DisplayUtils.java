package com.pokerstars.mpbba.impl.utils;

import android.content.Context;
import android.graphics.Point;
import android.util.TypedValue;
import android.view.WindowManager;
import androidx.annotation.Nullable;

public class DisplayUtils {
    public static Point getRealScreenSize(Context context) {
        WindowManager windowManager;
        Point point = new Point();
        if (!(context == null || (windowManager = (WindowManager) context.getSystemService("window")) == null)) {
            windowManager.getDefaultDisplay().getRealSize(point);
        }
        return point;
    }

    public static Point getScreenSize(Context context) {
        WindowManager windowManager;
        Point point = new Point();
        if (!(context == null || (windowManager = (WindowManager) context.getSystemService("window")) == null)) {
            windowManager.getDefaultDisplay().getSize(point);
        }
        return point;
    }

    public static float webPointsToDp(@Nullable Context context, float f10) {
        if (context != null) {
            return (float) ((int) TypedValue.applyDimension(1, f10, context.getResources().getDisplayMetrics()));
        }
        return 0.0f;
    }
}
