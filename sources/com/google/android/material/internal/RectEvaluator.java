package com.google.android.material.internal;

import android.animation.TypeEvaluator;
import android.graphics.Rect;
import androidx.annotation.NonNull;

public class RectEvaluator implements TypeEvaluator<Rect> {
    private final Rect rect;

    public RectEvaluator(@NonNull Rect rect2) {
        this.rect = rect2;
    }

    public Rect evaluate(float f10, @NonNull Rect rect2, @NonNull Rect rect3) {
        int i10 = rect2.left;
        int i11 = i10 + ((int) (((float) (rect3.left - i10)) * f10));
        int i12 = rect2.top;
        int i13 = i12 + ((int) (((float) (rect3.top - i12)) * f10));
        int i14 = rect2.right;
        int i15 = rect2.bottom;
        int i16 = i15 + ((int) (((float) (rect3.bottom - i15)) * f10));
        this.rect.set(i11, i13, i14 + ((int) (((float) (rect3.right - i14)) * f10)), i16);
        return this.rect;
    }
}
