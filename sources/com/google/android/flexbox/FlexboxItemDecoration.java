package com.google.android.flexbox;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class FlexboxItemDecoration extends RecyclerView.o {
    public static final int BOTH = 3;
    public static final int HORIZONTAL = 1;
    private static final int[] LIST_DIVIDER_ATTRS = {16843284};
    public static final int VERTICAL = 2;
    private Drawable mDrawable;
    private int mOrientation;

    public FlexboxItemDecoration(Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(LIST_DIVIDER_ATTRS);
        this.mDrawable = obtainStyledAttributes.getDrawable(0);
        obtainStyledAttributes.recycle();
        setOrientation(3);
    }

    private void drawHorizontalDecorations(Canvas canvas, RecyclerView recyclerView) {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        if (needsHorizontalDecoration()) {
            FlexboxLayoutManager flexboxLayoutManager = (FlexboxLayoutManager) recyclerView.getLayoutManager();
            int flexDirection = flexboxLayoutManager.getFlexDirection();
            int left = recyclerView.getLeft() - recyclerView.getPaddingLeft();
            int right = recyclerView.getRight() + recyclerView.getPaddingRight();
            int childCount = recyclerView.getChildCount();
            for (int i17 = 0; i17 < childCount; i17++) {
                View childAt = recyclerView.getChildAt(i17);
                RecyclerView.q qVar = (RecyclerView.q) childAt.getLayoutParams();
                if (flexDirection == 3) {
                    i11 = childAt.getBottom() + qVar.bottomMargin;
                    i10 = this.mDrawable.getIntrinsicHeight() + i11;
                } else {
                    i10 = childAt.getTop() - qVar.topMargin;
                    i11 = i10 - this.mDrawable.getIntrinsicHeight();
                }
                if (!flexboxLayoutManager.isMainAxisDirectionHorizontal()) {
                    i14 = childAt.getLeft() - qVar.leftMargin;
                    i16 = childAt.getRight();
                    i15 = qVar.rightMargin;
                } else if (flexboxLayoutManager.isLayoutRtl()) {
                    i12 = Math.min(childAt.getRight() + qVar.rightMargin + this.mDrawable.getIntrinsicWidth(), right);
                    i13 = childAt.getLeft() - qVar.leftMargin;
                    this.mDrawable.setBounds(i13, i11, i12, i10);
                    this.mDrawable.draw(canvas);
                } else {
                    i14 = Math.max((childAt.getLeft() - qVar.leftMargin) - this.mDrawable.getIntrinsicWidth(), left);
                    i16 = childAt.getRight();
                    i15 = qVar.rightMargin;
                }
                int i18 = i14;
                i12 = i16 + i15;
                i13 = i18;
                this.mDrawable.setBounds(i13, i11, i12, i10);
                this.mDrawable.draw(canvas);
            }
        }
    }

    private void drawVerticalDecorations(Canvas canvas, RecyclerView recyclerView) {
        int i10;
        int i11;
        int i12;
        int i13;
        int bottom;
        int i14;
        if (needsVerticalDecoration()) {
            FlexboxLayoutManager flexboxLayoutManager = (FlexboxLayoutManager) recyclerView.getLayoutManager();
            int top = recyclerView.getTop() - recyclerView.getPaddingTop();
            int bottom2 = recyclerView.getBottom() + recyclerView.getPaddingBottom();
            int childCount = recyclerView.getChildCount();
            int flexDirection = flexboxLayoutManager.getFlexDirection();
            for (int i15 = 0; i15 < childCount; i15++) {
                View childAt = recyclerView.getChildAt(i15);
                RecyclerView.q qVar = (RecyclerView.q) childAt.getLayoutParams();
                if (flexboxLayoutManager.isLayoutRtl()) {
                    i11 = childAt.getRight() + qVar.rightMargin;
                    i10 = this.mDrawable.getIntrinsicWidth() + i11;
                } else {
                    i10 = childAt.getLeft() - qVar.leftMargin;
                    i11 = i10 - this.mDrawable.getIntrinsicWidth();
                }
                if (flexboxLayoutManager.isMainAxisDirectionHorizontal()) {
                    i12 = childAt.getTop() - qVar.topMargin;
                    bottom = childAt.getBottom();
                    i14 = qVar.bottomMargin;
                } else if (flexDirection == 3) {
                    int min = Math.min(childAt.getBottom() + qVar.bottomMargin + this.mDrawable.getIntrinsicHeight(), bottom2);
                    i12 = childAt.getTop() - qVar.topMargin;
                    i13 = min;
                    this.mDrawable.setBounds(i11, i12, i10, i13);
                    this.mDrawable.draw(canvas);
                } else {
                    i12 = Math.max((childAt.getTop() - qVar.topMargin) - this.mDrawable.getIntrinsicHeight(), top);
                    bottom = childAt.getBottom();
                    i14 = qVar.bottomMargin;
                }
                i13 = bottom + i14;
                this.mDrawable.setBounds(i11, i12, i10, i13);
                this.mDrawable.draw(canvas);
            }
        }
    }

    private boolean isFirstItemInLine(int i10, List<FlexLine> list, FlexboxLayoutManager flexboxLayoutManager) {
        int positionToFlexLineIndex = flexboxLayoutManager.getPositionToFlexLineIndex(i10);
        if ((positionToFlexLineIndex != -1 && positionToFlexLineIndex < flexboxLayoutManager.getFlexLinesInternal().size() && flexboxLayoutManager.getFlexLinesInternal().get(positionToFlexLineIndex).mFirstIndex == i10) || i10 == 0) {
            return true;
        }
        if (list.size() != 0 && list.get(list.size() - 1).mLastIndex == i10 - 1) {
            return true;
        }
        return false;
    }

    private boolean needsHorizontalDecoration() {
        return (this.mOrientation & 1) > 0;
    }

    private boolean needsVerticalDecoration() {
        return (this.mOrientation & 2) > 0;
    }

    private void setOffsetAlongCrossAxis(Rect rect, int i10, FlexboxLayoutManager flexboxLayoutManager, List<FlexLine> list) {
        if (list.size() != 0 && flexboxLayoutManager.getPositionToFlexLineIndex(i10) != 0) {
            if (flexboxLayoutManager.isMainAxisDirectionHorizontal()) {
                if (!needsHorizontalDecoration()) {
                    rect.top = 0;
                    rect.bottom = 0;
                    return;
                }
                rect.top = this.mDrawable.getIntrinsicHeight();
                rect.bottom = 0;
            } else if (needsVerticalDecoration()) {
                if (flexboxLayoutManager.isLayoutRtl()) {
                    rect.right = this.mDrawable.getIntrinsicWidth();
                    rect.left = 0;
                    return;
                }
                rect.left = this.mDrawable.getIntrinsicWidth();
                rect.right = 0;
            }
        }
    }

    private void setOffsetAlongMainAxis(Rect rect, int i10, FlexboxLayoutManager flexboxLayoutManager, List<FlexLine> list, int i11) {
        if (!isFirstItemInLine(i10, list, flexboxLayoutManager)) {
            if (flexboxLayoutManager.isMainAxisDirectionHorizontal()) {
                if (!needsVerticalDecoration()) {
                    rect.left = 0;
                    rect.right = 0;
                } else if (flexboxLayoutManager.isLayoutRtl()) {
                    rect.right = this.mDrawable.getIntrinsicWidth();
                    rect.left = 0;
                } else {
                    rect.left = this.mDrawable.getIntrinsicWidth();
                    rect.right = 0;
                }
            } else if (!needsHorizontalDecoration()) {
                rect.top = 0;
                rect.bottom = 0;
            } else if (i11 == 3) {
                rect.bottom = this.mDrawable.getIntrinsicHeight();
                rect.top = 0;
            } else {
                rect.top = this.mDrawable.getIntrinsicHeight();
                rect.bottom = 0;
            }
        }
    }

    public void getItemOffsets(@NonNull Rect rect, @NonNull View view, RecyclerView recyclerView, @NonNull RecyclerView.b0 b0Var) {
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        if (childAdapterPosition != 0) {
            if (needsHorizontalDecoration() || needsVerticalDecoration()) {
                FlexboxLayoutManager flexboxLayoutManager = (FlexboxLayoutManager) recyclerView.getLayoutManager();
                List<FlexLine> flexLines = flexboxLayoutManager.getFlexLines();
                setOffsetAlongMainAxis(rect, childAdapterPosition, flexboxLayoutManager, flexLines, flexboxLayoutManager.getFlexDirection());
                setOffsetAlongCrossAxis(rect, childAdapterPosition, flexboxLayoutManager, flexLines);
                return;
            }
            rect.set(0, 0, 0, 0);
        }
    }

    public void onDraw(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.b0 b0Var) {
        drawHorizontalDecorations(canvas, recyclerView);
        drawVerticalDecorations(canvas, recyclerView);
    }

    public void setDrawable(Drawable drawable) {
        if (drawable != null) {
            this.mDrawable = drawable;
            return;
        }
        throw new IllegalArgumentException("Drawable cannot be null.");
    }

    public void setOrientation(int i10) {
        this.mOrientation = i10;
    }
}
