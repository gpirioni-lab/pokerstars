package com.pokerstars.mppoker.impl;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import com.pokerstars.mppoker.R;

public class HorizontalMenuSelectorView extends FrameLayout {
    public static final int UNDERLINE_ANIMATION_DURATION = 400;
    private LinearLayout itemsContainer;
    private View selectedItemUnderlineView;

    public HorizontalMenuSelectorView(Context context) {
        this(context, (AttributeSet) null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$animateSelectedItem$0(ValueAnimator valueAnimator) {
        int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        ViewGroup.LayoutParams layoutParams = this.selectedItemUnderlineView.getLayoutParams();
        layoutParams.width = intValue;
        this.selectedItemUnderlineView.setLayoutParams(layoutParams);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$setSelectedItem$1(View view, boolean z10) {
        int i10;
        if (this.itemsContainer.indexOfChild(view) >= 0) {
            int measuredWidth = view.getMeasuredWidth();
            View view2 = this.selectedItemUnderlineView;
            if (measuredWidth > 0) {
                i10 = 0;
            } else {
                i10 = 8;
            }
            view2.setVisibility(i10);
            float x10 = view.getX();
            if (z10) {
                animateSelectedItem(measuredWidth, x10);
            } else {
                updateUnderlinePosition(measuredWidth, x10);
            }
        }
    }

    private void updateUnderlinePosition(int i10, float f10) {
        ViewGroup.LayoutParams layoutParams = this.selectedItemUnderlineView.getLayoutParams();
        layoutParams.width = i10;
        this.selectedItemUnderlineView.setLayoutParams(layoutParams);
        this.selectedItemUnderlineView.setTranslationX(f10);
    }

    public void addItem(View view, float f10) {
        this.itemsContainer.addView(view);
        ((LinearLayout.LayoutParams) view.getLayoutParams()).weight = f10;
    }

    public void animateSelectedItem(int i10, float f10) {
        float translationX = this.selectedItemUnderlineView.getTranslationX();
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.selectedItemUnderlineView, "translationX", new float[]{translationX, f10});
        ValueAnimator ofInt = ValueAnimator.ofInt(new int[]{this.selectedItemUnderlineView.getLayoutParams().width, i10});
        ofInt.addUpdateListener(new w0(this));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(new Animator[]{ofFloat, ofInt});
        animatorSet.setDuration(400);
        animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
        animatorSet.start();
    }

    public ViewGroup getContainer() {
        return this.itemsContainer;
    }

    public int indexOfItem(View view) {
        return this.itemsContainer.indexOfChild(view);
    }

    /* access modifiers changed from: protected */
    public void onFinishInflate() {
        super.onFinishInflate();
        this.itemsContainer = (LinearLayout) findViewById(R.id.horizontal_menu_items_container);
        this.selectedItemUnderlineView = findViewById(R.id.horizontal_menu_selected_item_underline);
    }

    public void setPadding(int i10, int i11, int i12, int i13) {
        this.itemsContainer.setPadding(i10, i11, i12, i13);
    }

    public void setSelectedItem(int i10) {
        if (i10 < this.itemsContainer.getChildCount()) {
            setSelectedItem(this.itemsContainer.getChildAt(i10), false);
        }
    }

    public void setUnderlineColor(int i10) {
        this.selectedItemUnderlineView.setBackgroundColor(i10);
    }

    public void setWeightSum(float f10) {
        this.itemsContainer.setWeightSum(f10);
    }

    public HorizontalMenuSelectorView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public HorizontalMenuSelectorView(Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }

    public void setSelectedItem(View view, boolean z10) {
        this.selectedItemUnderlineView.post(new x0(this, view, z10));
    }
}
