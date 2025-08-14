package com.google.android.material.sidesheet;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;

abstract class SheetDelegate {
    SheetDelegate() {
    }

    /* access modifiers changed from: package-private */
    public abstract int calculateInnerMargin(@NonNull ViewGroup.MarginLayoutParams marginLayoutParams);

    /* access modifiers changed from: package-private */
    public abstract float calculateSlideOffset(int i10);

    /* access modifiers changed from: package-private */
    public abstract int calculateTargetStateOnViewReleased(@NonNull View view, float f10, float f11);

    /* access modifiers changed from: package-private */
    public abstract int getExpandedOffset();

    /* access modifiers changed from: package-private */
    public abstract int getHiddenOffset();

    /* access modifiers changed from: package-private */
    public abstract <V extends View> int getOuterEdge(@NonNull V v10);

    /* access modifiers changed from: package-private */
    public abstract int getSheetEdge();

    /* access modifiers changed from: package-private */
    public abstract boolean isSettling(View view, int i10, boolean z10);

    /* access modifiers changed from: package-private */
    public abstract boolean shouldHide(@NonNull View view, float f10);

    /* access modifiers changed from: package-private */
    public abstract void updateCoplanarSiblingLayoutParams(@NonNull ViewGroup.MarginLayoutParams marginLayoutParams, int i10, int i11);
}
