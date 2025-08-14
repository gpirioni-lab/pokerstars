package com.google.android.gms.maps.model;

import androidx.annotation.NonNull;

public final class Dash extends PatternItem {
    public final float length;

    public Dash(float f10) {
        super(0, Float.valueOf(Math.max(f10, 0.0f)));
        this.length = Math.max(f10, 0.0f);
    }

    @NonNull
    public String toString() {
        float f10 = this.length;
        return "[Dash: length=" + f10 + "]";
    }
}
