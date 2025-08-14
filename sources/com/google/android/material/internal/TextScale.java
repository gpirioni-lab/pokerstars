package com.google.android.material.internal;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.transition.n;
import androidx.transition.u;
import java.util.Map;

public class TextScale extends n {
    private static final String PROPNAME_SCALE = "android:textscale:scale";

    private void captureValues(@NonNull u uVar) {
        View view = uVar.f7034b;
        if (view instanceof TextView) {
            uVar.f7033a.put(PROPNAME_SCALE, Float.valueOf(((TextView) view).getScaleX()));
        }
    }

    public void captureEndValues(@NonNull u uVar) {
        captureValues(uVar);
    }

    public void captureStartValues(@NonNull u uVar) {
        captureValues(uVar);
    }

    public Animator createAnimator(@NonNull ViewGroup viewGroup, @Nullable u uVar, @Nullable u uVar2) {
        float f10;
        if (uVar == null || uVar2 == null || !(uVar.f7034b instanceof TextView)) {
            return null;
        }
        View view = uVar2.f7034b;
        if (!(view instanceof TextView)) {
            return null;
        }
        final TextView textView = (TextView) view;
        Map<String, Object> map = uVar.f7033a;
        Map<String, Object> map2 = uVar2.f7033a;
        float f11 = 1.0f;
        if (map.get(PROPNAME_SCALE) != null) {
            f10 = ((Float) map.get(PROPNAME_SCALE)).floatValue();
        } else {
            f10 = 1.0f;
        }
        if (map2.get(PROPNAME_SCALE) != null) {
            f11 = ((Float) map2.get(PROPNAME_SCALE)).floatValue();
        }
        if (f10 == f11) {
            return null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{f10, f11});
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                textView.setScaleX(floatValue);
                textView.setScaleY(floatValue);
            }
        });
        return ofFloat;
    }
}
