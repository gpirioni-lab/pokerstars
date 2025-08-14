package com.google.android.material.sidesheet;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.customview.widget.c;

final class RightSheetDelegate extends SheetDelegate {
    final SideSheetBehavior<? extends View> sheetBehavior;

    RightSheetDelegate(@NonNull SideSheetBehavior<? extends View> sideSheetBehavior) {
        this.sheetBehavior = sideSheetBehavior;
    }

    private boolean isReleasedCloseToOriginEdge(@NonNull View view) {
        return view.getLeft() > (getHiddenOffset() - getExpandedOffset()) / 2;
    }

    private boolean isSwipeSignificant(float f10, float f11) {
        if (!SheetUtils.isSwipeMostlyHorizontal(f10, f11) || f11 <= ((float) this.sheetBehavior.getSignificantVelocityThreshold())) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: package-private */
    public int calculateInnerMargin(@NonNull ViewGroup.MarginLayoutParams marginLayoutParams) {
        return marginLayoutParams.rightMargin;
    }

    /* access modifiers changed from: package-private */
    public float calculateSlideOffset(int i10) {
        float hiddenOffset = (float) getHiddenOffset();
        return (hiddenOffset - ((float) i10)) / (hiddenOffset - ((float) getExpandedOffset()));
    }

    /* access modifiers changed from: package-private */
    public int calculateTargetStateOnViewReleased(@NonNull View view, float f10, float f11) {
        if (f10 >= 0.0f) {
            if (shouldHide(view, f10)) {
                if (isSwipeSignificant(f10, f11) || isReleasedCloseToOriginEdge(view)) {
                    return 5;
                }
            } else if (f10 != 0.0f && SheetUtils.isSwipeMostlyHorizontal(f10, f11)) {
                return 5;
            } else {
                int left = view.getLeft();
                if (Math.abs(left - getExpandedOffset()) < Math.abs(left - getHiddenOffset())) {
                    return 3;
                }
                return 5;
            }
        }
        return 3;
    }

    /* access modifiers changed from: package-private */
    public int getExpandedOffset() {
        return Math.max(0, (getHiddenOffset() - this.sheetBehavior.getChildWidth()) - this.sheetBehavior.getInnerMargin());
    }

    /* access modifiers changed from: package-private */
    public int getHiddenOffset() {
        return this.sheetBehavior.getParentWidth();
    }

    /* access modifiers changed from: package-private */
    public <V extends View> int getOuterEdge(@NonNull V v10) {
        return v10.getLeft() - this.sheetBehavior.getInnerMargin();
    }

    /* access modifiers changed from: package-private */
    public int getSheetEdge() {
        return 0;
    }

    /* access modifiers changed from: package-private */
    public boolean isSettling(View view, int i10, boolean z10) {
        int outerEdgeOffsetForState = this.sheetBehavior.getOuterEdgeOffsetForState(i10);
        c viewDragHelper = this.sheetBehavior.getViewDragHelper();
        if (viewDragHelper == null || (!z10 ? !viewDragHelper.Q(view, outerEdgeOffsetForState, view.getTop()) : !viewDragHelper.O(outerEdgeOffsetForState, view.getTop()))) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: package-private */
    public boolean shouldHide(@NonNull View view, float f10) {
        if (Math.abs(((float) view.getRight()) + (f10 * this.sheetBehavior.getHideFriction())) > this.sheetBehavior.getHideThreshold()) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: package-private */
    public void updateCoplanarSiblingLayoutParams(@NonNull ViewGroup.MarginLayoutParams marginLayoutParams, int i10, int i11) {
        int parentWidth = this.sheetBehavior.getParentWidth();
        if (i10 <= parentWidth) {
            marginLayoutParams.rightMargin = parentWidth - i10;
        }
    }
}
