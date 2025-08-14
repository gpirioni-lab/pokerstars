package com.pokerstars.mpbba.api.utils;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.util.Pair;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.annotation.Nullable;

public class ViewUtils {
    public static Pair<Integer, Integer> getMeasurements(View view, int i10, int i11) {
        view.measure(i10, i11);
        return new Pair<>(Integer.valueOf(view.getMeasuredWidth()), Integer.valueOf(view.getMeasuredHeight()));
    }

    @Nullable
    public static Bitmap getViewBitmap(View view) {
        int i10;
        int i11;
        if (view == null) {
            return null;
        }
        if (view.getWidth() <= 0 || view.getHeight() <= 0) {
            Pair<Integer, Integer> measurements = getMeasurements(view, 0, 0);
            int intValue = ((Integer) measurements.first).intValue();
            int intValue2 = ((Integer) measurements.second).intValue();
            if (intValue > 0 && intValue2 > 0) {
                view.measure(View.MeasureSpec.makeMeasureSpec(intValue, 1073741824), View.MeasureSpec.makeMeasureSpec(intValue2, 1073741824));
            }
            view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
            i11 = view.getMeasuredWidth();
            i10 = view.getMeasuredHeight();
        } else {
            i11 = view.getWidth();
            i10 = view.getHeight();
        }
        Bitmap createBitmap = Bitmap.createBitmap(i11, i10, Bitmap.Config.ARGB_8888);
        view.draw(new Canvas(createBitmap));
        return createBitmap;
    }

    public static boolean safeAddOnGlobalLayoutListener(@Nullable View view, @Nullable ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        ViewTreeObserver safeViewTreeObserver = safeViewTreeObserver(view);
        if (safeViewTreeObserver == null || onGlobalLayoutListener == null) {
            return false;
        }
        safeViewTreeObserver.addOnGlobalLayoutListener(onGlobalLayoutListener);
        return true;
    }

    public static boolean safeRemoveOnGlobalLayoutListener(@Nullable View view, @Nullable ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        ViewTreeObserver safeViewTreeObserver = safeViewTreeObserver(view);
        if (safeViewTreeObserver == null || onGlobalLayoutListener == null) {
            return false;
        }
        safeViewTreeObserver.removeOnGlobalLayoutListener(onGlobalLayoutListener);
        return true;
    }

    @Nullable
    public static ViewTreeObserver safeViewTreeObserver(@Nullable View view) {
        if (view == null) {
            return null;
        }
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            return viewTreeObserver;
        }
        return null;
    }
}
