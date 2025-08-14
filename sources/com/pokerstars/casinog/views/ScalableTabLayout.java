package com.pokerstars.casinog.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.tabs.TabLayout;
import org.jetbrains.annotations.NotNull;

public final class ScalableTabLayout extends TabLayout {
    public ScalableTabLayout(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        ViewGroup viewGroup = (ViewGroup) getChildAt(0);
        int childCount = viewGroup.getChildCount();
        if (childCount > 0) {
            int size = View.MeasureSpec.getSize(i10);
            int i12 = size / childCount;
            int i13 = size % childCount;
            int childCount2 = viewGroup.getChildCount();
            for (int i14 = 0; i14 < childCount2; i14++) {
                View childAt = viewGroup.getChildAt(i14);
                if (i13 > 0) {
                    childAt.setMinimumWidth(i12 + 1);
                    i13--;
                } else {
                    childAt.setMinimumWidth(i12);
                }
            }
        }
        super.onMeasure(i10, i11);
    }
}
