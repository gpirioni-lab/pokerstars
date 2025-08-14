package com.google.android.material.slider;

import androidx.annotation.NonNull;

public interface BaseOnSliderTouchListener<S> {
    void onStartTrackingTouch(@NonNull S s10);

    void onStopTrackingTouch(@NonNull S s10);
}
