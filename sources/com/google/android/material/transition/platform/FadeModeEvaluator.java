package com.google.android.material.transition.platform;

import androidx.annotation.RequiresApi;

@RequiresApi
interface FadeModeEvaluator {
    FadeModeResult evaluate(float f10, float f11, float f12, float f13);
}
