package com.google.android.material.carousel;

import android.view.View;
import androidx.annotation.NonNull;

public abstract class CarouselStrategy {
    static float getChildMaskPercentage(float f10, float f11, float f12) {
        return 1.0f - ((f10 - f12) / (f11 - f12));
    }

    /* access modifiers changed from: package-private */
    public abstract KeylineState onFirstChildMeasuredWithMargins(@NonNull Carousel carousel, @NonNull View view);
}
