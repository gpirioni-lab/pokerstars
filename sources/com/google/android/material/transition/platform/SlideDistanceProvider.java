package com.google.android.material.transition.platform;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.view.n0;
import com.google.android.material.R;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@RequiresApi
public final class SlideDistanceProvider implements VisibilityAnimatorProvider {
    private static final int DEFAULT_DISTANCE = -1;
    private int slideDistance = -1;
    private int slideEdge;

    @Retention(RetentionPolicy.SOURCE)
    public @interface GravityFlag {
    }

    public SlideDistanceProvider(int i10) {
        this.slideEdge = i10;
    }

    private static Animator createTranslationAppearAnimator(View view, View view2, int i10, int i11) {
        float f10;
        float f11;
        float translationX = view2.getTranslationX();
        float translationY = view2.getTranslationY();
        if (i10 == 3) {
            return createTranslationXAnimator(view2, ((float) i11) + translationX, translationX, translationX);
        }
        if (i10 == 5) {
            return createTranslationXAnimator(view2, translationX - ((float) i11), translationX, translationX);
        }
        if (i10 == 48) {
            return createTranslationYAnimator(view2, translationY - ((float) i11), translationY, translationY);
        }
        if (i10 == 80) {
            return createTranslationYAnimator(view2, ((float) i11) + translationY, translationY, translationY);
        }
        if (i10 == 8388611) {
            if (isRtl(view)) {
                f10 = ((float) i11) + translationX;
            } else {
                f10 = translationX - ((float) i11);
            }
            return createTranslationXAnimator(view2, f10, translationX, translationX);
        } else if (i10 == 8388613) {
            if (isRtl(view)) {
                f11 = translationX - ((float) i11);
            } else {
                f11 = ((float) i11) + translationX;
            }
            return createTranslationXAnimator(view2, f11, translationX, translationX);
        } else {
            throw new IllegalArgumentException("Invalid slide direction: " + i10);
        }
    }

    private static Animator createTranslationDisappearAnimator(View view, View view2, int i10, int i11) {
        float f10;
        float f11;
        float translationX = view2.getTranslationX();
        float translationY = view2.getTranslationY();
        if (i10 == 3) {
            return createTranslationXAnimator(view2, translationX, translationX - ((float) i11), translationX);
        }
        if (i10 == 5) {
            return createTranslationXAnimator(view2, translationX, ((float) i11) + translationX, translationX);
        }
        if (i10 == 48) {
            return createTranslationYAnimator(view2, translationY, ((float) i11) + translationY, translationY);
        }
        if (i10 == 80) {
            return createTranslationYAnimator(view2, translationY, translationY - ((float) i11), translationY);
        }
        if (i10 == 8388611) {
            if (isRtl(view)) {
                f10 = translationX - ((float) i11);
            } else {
                f10 = ((float) i11) + translationX;
            }
            return createTranslationXAnimator(view2, translationX, f10, translationX);
        } else if (i10 == 8388613) {
            if (isRtl(view)) {
                f11 = ((float) i11) + translationX;
            } else {
                f11 = translationX - ((float) i11);
            }
            return createTranslationXAnimator(view2, translationX, f11, translationX);
        } else {
            throw new IllegalArgumentException("Invalid slide direction: " + i10);
        }
    }

    private static Animator createTranslationXAnimator(final View view, float f10, float f11, final float f12) {
        ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.TRANSLATION_X, new float[]{f10, f11})});
        ofPropertyValuesHolder.addListener(new AnimatorListenerAdapter() {
            public void onAnimationEnd(Animator animator) {
                view.setTranslationX(f12);
            }
        });
        return ofPropertyValuesHolder;
    }

    private static Animator createTranslationYAnimator(final View view, float f10, float f11, final float f12) {
        ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.TRANSLATION_Y, new float[]{f10, f11})});
        ofPropertyValuesHolder.addListener(new AnimatorListenerAdapter() {
            public void onAnimationEnd(Animator animator) {
                view.setTranslationY(f12);
            }
        });
        return ofPropertyValuesHolder;
    }

    private int getSlideDistanceOrDefault(Context context) {
        int i10 = this.slideDistance;
        if (i10 != -1) {
            return i10;
        }
        return context.getResources().getDimensionPixelSize(R.dimen.mtrl_transition_shared_axis_slide_distance);
    }

    private static boolean isRtl(View view) {
        return n0.F(view) == 1;
    }

    @Nullable
    public Animator createAppear(@NonNull ViewGroup viewGroup, @NonNull View view) {
        return createTranslationAppearAnimator(viewGroup, view, this.slideEdge, getSlideDistanceOrDefault(view.getContext()));
    }

    @Nullable
    public Animator createDisappear(@NonNull ViewGroup viewGroup, @NonNull View view) {
        return createTranslationDisappearAnimator(viewGroup, view, this.slideEdge, getSlideDistanceOrDefault(view.getContext()));
    }

    public int getSlideDistance() {
        return this.slideDistance;
    }

    public int getSlideEdge() {
        return this.slideEdge;
    }

    public void setSlideDistance(int i10) {
        if (i10 >= 0) {
            this.slideDistance = i10;
            return;
        }
        throw new IllegalArgumentException("Slide distance must be positive. If attempting to reverse the direction of the slide, use setSlideEdge(int) instead.");
    }

    public void setSlideEdge(int i10) {
        this.slideEdge = i10;
    }
}
