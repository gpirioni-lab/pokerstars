package com.pokerstars.mppoker.impl;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.view.View;
import androidx.annotation.NonNull;
import com.pokerstars.mppoker.R;

public class AnimationHelper {
    public static void animateVerticalSlidingView(@NonNull final View view, boolean z10) {
        int i10;
        Context context = view.getContext();
        if (z10) {
            i10 = R.animator.mppoker_slide_in_up;
        } else {
            i10 = R.animator.mppoker_slide_out_down;
        }
        Animator loadAnimator = AnimatorInflater.loadAnimator(context, i10);
        loadAnimator.setTarget(view);
        if (z10) {
            view.setVisibility(0);
        } else {
            loadAnimator.addListener(new AnimatorListenerAdapter() {
                public void onAnimationEnd(Animator animator) {
                    view.setVisibility(8);
                }
            });
        }
        loadAnimator.start();
    }
}
