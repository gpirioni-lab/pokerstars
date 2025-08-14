package com.pokerstars.casinog.views;

import android.content.Context;
import android.util.AttributeSet;
import com.pokerstars.mf.k1;
import l4.j;
import l4.w0;
import org.jetbrains.annotations.NotNull;

public final class MfLottieAnimationView extends j {
    public MfLottieAnimationView(@NotNull Context context, @NotNull AttributeSet attributeSet) {
        super(context, attributeSet);
        if (k1.DEVICE_IN_LOTTIE_SOFTWARE_RENDERING_LIST.on()) {
            setRenderMode(w0.SOFTWARE);
        }
    }
}
