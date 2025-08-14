package com.google.android.material.transition;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.transition.p0;
import androidx.transition.u;

public final class Hold extends p0 {
    @NonNull
    public Animator onAppear(@NonNull ViewGroup viewGroup, @NonNull View view, @Nullable u uVar, @Nullable u uVar2) {
        return ValueAnimator.ofFloat(new float[]{0.0f});
    }

    @NonNull
    public Animator onDisappear(@NonNull ViewGroup viewGroup, @NonNull View view, @Nullable u uVar, @Nullable u uVar2) {
        return ValueAnimator.ofFloat(new float[]{0.0f});
    }
}
