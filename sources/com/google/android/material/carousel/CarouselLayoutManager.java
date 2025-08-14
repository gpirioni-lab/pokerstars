package com.google.android.material.carousel;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.graphics.d;
import androidx.core.util.i;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.m;
import com.google.android.material.R;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.carousel.KeylineState;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import v1.a;

public class CarouselLayoutManager extends RecyclerView.p implements Carousel {
    private static final String TAG = "CarouselLayoutManager";
    @NonNull
    private CarouselStrategy carouselStrategy;
    private int currentFillStartPosition = 0;
    @Nullable
    private KeylineState currentKeylineState;
    private final DebugItemDecoration debugItemDecoration = new DebugItemDecoration();
    /* access modifiers changed from: private */
    public int horizontalScrollOffset;
    private boolean isDebuggingEnabled = false;
    /* access modifiers changed from: private */
    @Nullable
    public KeylineStateList keylineStateList;
    private int maxHorizontalScroll;
    private int minHorizontalScroll;

    private static final class ChildCalculations {
        View child;
        float locOffset;
        KeylineRange range;

        ChildCalculations(View view, float f10, KeylineRange keylineRange) {
            this.child = view;
            this.locOffset = f10;
            this.range = keylineRange;
        }
    }

    private static class DebugItemDecoration extends RecyclerView.o {
        private List<KeylineState.Keyline> keylines = Collections.unmodifiableList(new ArrayList());
        private final Paint linePaint;

        DebugItemDecoration() {
            Paint paint = new Paint();
            this.linePaint = paint;
            paint.setStrokeWidth(5.0f);
            paint.setColor(-65281);
        }

        public void onDrawOver(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.b0 b0Var) {
            super.onDrawOver(canvas, recyclerView, b0Var);
            this.linePaint.setStrokeWidth(recyclerView.getResources().getDimension(R.dimen.m3_carousel_debug_keyline_width));
            for (KeylineState.Keyline next : this.keylines) {
                this.linePaint.setColor(d.c(-65281, -16776961, next.mask));
                canvas.drawLine(next.locOffset, (float) ((CarouselLayoutManager) recyclerView.getLayoutManager()).getParentTop(), next.locOffset, (float) ((CarouselLayoutManager) recyclerView.getLayoutManager()).getParentBottom(), this.linePaint);
            }
        }

        /* access modifiers changed from: package-private */
        public void setKeylines(List<KeylineState.Keyline> list) {
            this.keylines = Collections.unmodifiableList(list);
        }
    }

    private static class KeylineRange {
        final KeylineState.Keyline left;
        final KeylineState.Keyline right;

        KeylineRange(KeylineState.Keyline keyline, KeylineState.Keyline keyline2) {
            boolean z10;
            if (keyline.loc <= keyline2.loc) {
                z10 = true;
            } else {
                z10 = false;
            }
            i.a(z10);
            this.left = keyline;
            this.right = keyline2;
        }
    }

    public CarouselLayoutManager() {
        setCarouselStrategy(new MultiBrowseCarouselStrategy());
    }

    private void addAndLayoutView(View view, int i10, float f10) {
        float itemSize = this.currentKeylineState.getItemSize() / 2.0f;
        addView(view, i10);
        layoutDecoratedWithMargins(view, (int) (f10 - itemSize), getParentTop(), (int) (f10 + itemSize), getParentBottom());
    }

    private int addEnd(int i10, int i11) {
        return isLayoutRtl() ? i10 - i11 : i10 + i11;
    }

    private int addStart(int i10, int i11) {
        return isLayoutRtl() ? i10 + i11 : i10 - i11;
    }

    private void addViewsEnd(RecyclerView.w wVar, RecyclerView.b0 b0Var, int i10) {
        int calculateChildStartForFill = calculateChildStartForFill(i10);
        while (i10 < b0Var.b()) {
            ChildCalculations makeChildCalculations = makeChildCalculations(wVar, (float) calculateChildStartForFill, i10);
            if (!isLocOffsetOutOfFillBoundsEnd(makeChildCalculations.locOffset, makeChildCalculations.range)) {
                calculateChildStartForFill = addEnd(calculateChildStartForFill, (int) this.currentKeylineState.getItemSize());
                if (!isLocOffsetOutOfFillBoundsStart(makeChildCalculations.locOffset, makeChildCalculations.range)) {
                    addAndLayoutView(makeChildCalculations.child, -1, makeChildCalculations.locOffset);
                }
                i10++;
            } else {
                return;
            }
        }
    }

    private void addViewsStart(RecyclerView.w wVar, int i10) {
        int calculateChildStartForFill = calculateChildStartForFill(i10);
        while (i10 >= 0) {
            ChildCalculations makeChildCalculations = makeChildCalculations(wVar, (float) calculateChildStartForFill, i10);
            if (!isLocOffsetOutOfFillBoundsStart(makeChildCalculations.locOffset, makeChildCalculations.range)) {
                calculateChildStartForFill = addStart(calculateChildStartForFill, (int) this.currentKeylineState.getItemSize());
                if (!isLocOffsetOutOfFillBoundsEnd(makeChildCalculations.locOffset, makeChildCalculations.range)) {
                    addAndLayoutView(makeChildCalculations.child, 0, makeChildCalculations.locOffset);
                }
                i10--;
            } else {
                return;
            }
        }
    }

    private float calculateChildOffsetCenterForLocation(View view, float f10, KeylineRange keylineRange) {
        KeylineState.Keyline keyline = keylineRange.left;
        float f11 = keyline.locOffset;
        KeylineState.Keyline keyline2 = keylineRange.right;
        float lerp = AnimationUtils.lerp(f11, keyline2.locOffset, keyline.loc, keyline2.loc, f10);
        if (keylineRange.right != this.currentKeylineState.getFirstKeyline() && keylineRange.left != this.currentKeylineState.getLastKeyline()) {
            return lerp;
        }
        RecyclerView.q qVar = (RecyclerView.q) view.getLayoutParams();
        float itemSize = ((float) (qVar.rightMargin + qVar.leftMargin)) / this.currentKeylineState.getItemSize();
        KeylineState.Keyline keyline3 = keylineRange.right;
        return lerp + ((f10 - keyline3.loc) * ((1.0f - keyline3.mask) + itemSize));
    }

    private int calculateChildStartForFill(int i10) {
        return addEnd((int) ((float) (getParentStart() - this.horizontalScrollOffset)), (int) (this.currentKeylineState.getItemSize() * ((float) i10)));
    }

    private int calculateEndHorizontalScroll(RecyclerView.b0 b0Var, KeylineStateList keylineStateList2) {
        KeylineState keylineState;
        KeylineState.Keyline keyline;
        float f10;
        boolean isLayoutRtl = isLayoutRtl();
        if (isLayoutRtl) {
            keylineState = keylineStateList2.getLeftState();
        } else {
            keylineState = keylineStateList2.getRightState();
        }
        if (isLayoutRtl) {
            keyline = keylineState.getFirstFocalKeyline();
        } else {
            keyline = keylineState.getLastFocalKeyline();
        }
        float b10 = (((float) (b0Var.b() - 1)) * keylineState.getItemSize()) + ((float) getPaddingEnd());
        if (isLayoutRtl) {
            f10 = -1.0f;
        } else {
            f10 = 1.0f;
        }
        float f11 = b10 * f10;
        float parentStart = keyline.loc - ((float) getParentStart());
        float parentEnd = ((float) getParentEnd()) - keyline.loc;
        if (Math.abs(parentStart) > Math.abs(f11)) {
            return 0;
        }
        return (int) ((f11 - parentStart) + parentEnd);
    }

    private static int calculateShouldHorizontallyScrollBy(int i10, int i11, int i12, int i13) {
        int i14 = i11 + i10;
        return i14 < i12 ? i12 - i11 : i14 > i13 ? i13 - i11 : i10;
    }

    private int calculateStartHorizontalScroll(KeylineStateList keylineStateList2) {
        KeylineState keylineState;
        KeylineState.Keyline keyline;
        int i10;
        boolean isLayoutRtl = isLayoutRtl();
        if (isLayoutRtl) {
            keylineState = keylineStateList2.getRightState();
        } else {
            keylineState = keylineStateList2.getLeftState();
        }
        if (isLayoutRtl) {
            keyline = keylineState.getLastFocalKeyline();
        } else {
            keyline = keylineState.getFirstFocalKeyline();
        }
        int paddingStart = getPaddingStart();
        if (isLayoutRtl) {
            i10 = 1;
        } else {
            i10 = -1;
        }
        return (int) ((((float) (paddingStart * i10)) + ((float) getParentStart())) - ((float) addStart((int) keyline.loc, (int) (keylineState.getItemSize() / 2.0f))));
    }

    private void fill(RecyclerView.w wVar, RecyclerView.b0 b0Var) {
        removeAndRecycleOutOfBoundsViews(wVar);
        if (getChildCount() == 0) {
            addViewsStart(wVar, this.currentFillStartPosition - 1);
            addViewsEnd(wVar, b0Var, this.currentFillStartPosition);
        } else {
            int position = getPosition(getChildAt(0));
            int position2 = getPosition(getChildAt(getChildCount() - 1));
            addViewsStart(wVar, position - 1);
            addViewsEnd(wVar, b0Var, position2 + 1);
        }
        validateChildOrderIfDebugging();
    }

    private float getDecoratedCenterXWithMargins(View view) {
        Rect rect = new Rect();
        super.getDecoratedBoundsWithMargins(view, rect);
        return (float) rect.centerX();
    }

    private float getMaskedItemSizeForLocOffset(float f10, KeylineRange keylineRange) {
        KeylineState.Keyline keyline = keylineRange.left;
        float f11 = keyline.maskedItemSize;
        KeylineState.Keyline keyline2 = keylineRange.right;
        return AnimationUtils.lerp(f11, keyline2.maskedItemSize, keyline.locOffset, keyline2.locOffset, f10);
    }

    /* access modifiers changed from: private */
    public int getParentBottom() {
        return getHeight() - getPaddingBottom();
    }

    private int getParentEnd() {
        if (isLayoutRtl()) {
            return 0;
        }
        return getWidth();
    }

    private int getParentStart() {
        if (isLayoutRtl()) {
            return getWidth();
        }
        return 0;
    }

    /* access modifiers changed from: private */
    public int getParentTop() {
        return getPaddingTop();
    }

    /* access modifiers changed from: private */
    public int getScrollOffsetForPosition(KeylineState keylineState, int i10) {
        if (isLayoutRtl()) {
            return (int) (((((float) getContainerWidth()) - keylineState.getLastFocalKeyline().loc) - (((float) i10) * keylineState.getItemSize())) - (keylineState.getItemSize() / 2.0f));
        }
        return (int) (((((float) i10) * keylineState.getItemSize()) - keylineState.getFirstFocalKeyline().loc) + (keylineState.getItemSize() / 2.0f));
    }

    private static KeylineRange getSurroundingKeylineRange(List<KeylineState.Keyline> list, float f10, boolean z10) {
        float f11;
        float f12 = Float.MAX_VALUE;
        float f13 = Float.MAX_VALUE;
        float f14 = Float.MAX_VALUE;
        float f15 = -3.4028235E38f;
        int i10 = -1;
        int i11 = -1;
        int i12 = -1;
        int i13 = -1;
        for (int i14 = 0; i14 < list.size(); i14++) {
            KeylineState.Keyline keyline = list.get(i14);
            if (z10) {
                f11 = keyline.locOffset;
            } else {
                f11 = keyline.loc;
            }
            float abs = Math.abs(f11 - f10);
            if (f11 <= f10 && abs <= f12) {
                i10 = i14;
                f12 = abs;
            }
            if (f11 > f10 && abs <= f13) {
                i12 = i14;
                f13 = abs;
            }
            if (f11 <= f14) {
                i11 = i14;
                f14 = f11;
            }
            if (f11 > f15) {
                i13 = i14;
                f15 = f11;
            }
        }
        if (i10 == -1) {
            i10 = i11;
        }
        if (i12 == -1) {
            i12 = i13;
        }
        return new KeylineRange(list.get(i10), list.get(i12));
    }

    private boolean isLayoutRtl() {
        return getLayoutDirection() == 1;
    }

    private boolean isLocOffsetOutOfFillBoundsEnd(float f10, KeylineRange keylineRange) {
        int addStart = addStart((int) f10, (int) (getMaskedItemSizeForLocOffset(f10, keylineRange) / 2.0f));
        if (isLayoutRtl()) {
            if (addStart < 0) {
                return true;
            }
        } else if (addStart > getContainerWidth()) {
            return true;
        }
        return false;
    }

    private boolean isLocOffsetOutOfFillBoundsStart(float f10, KeylineRange keylineRange) {
        int addEnd = addEnd((int) f10, (int) (getMaskedItemSizeForLocOffset(f10, keylineRange) / 2.0f));
        if (isLayoutRtl()) {
            if (addEnd > getContainerWidth()) {
                return true;
            }
        } else if (addEnd < 0) {
            return true;
        }
        return false;
    }

    private void logChildrenIfDebugging() {
        if (this.isDebuggingEnabled && Log.isLoggable(TAG, 3)) {
            Log.d(TAG, "internal representation of views on the screen");
            for (int i10 = 0; i10 < getChildCount(); i10++) {
                View childAt = getChildAt(i10);
                float decoratedCenterXWithMargins = getDecoratedCenterXWithMargins(childAt);
                Log.d(TAG, "item position " + getPosition(childAt) + ", center:" + decoratedCenterXWithMargins + ", child index:" + i10);
            }
            Log.d(TAG, "==============");
        }
    }

    private ChildCalculations makeChildCalculations(RecyclerView.w wVar, float f10, int i10) {
        View p10 = wVar.p(i10);
        measureChildWithMargins(p10, 0, 0);
        float addEnd = (float) addEnd((int) f10, (int) (this.currentKeylineState.getItemSize() / 2.0f));
        KeylineRange surroundingKeylineRange = getSurroundingKeylineRange(this.currentKeylineState.getKeylines(), addEnd, false);
        float calculateChildOffsetCenterForLocation = calculateChildOffsetCenterForLocation(p10, addEnd, surroundingKeylineRange);
        updateChildMaskForLocation(p10, addEnd, surroundingKeylineRange);
        return new ChildCalculations(p10, calculateChildOffsetCenterForLocation, surroundingKeylineRange);
    }

    private void offsetChildLeftAndRight(View view, float f10, float f11, Rect rect) {
        float addEnd = (float) addEnd((int) f10, (int) f11);
        KeylineRange surroundingKeylineRange = getSurroundingKeylineRange(this.currentKeylineState.getKeylines(), addEnd, false);
        float calculateChildOffsetCenterForLocation = calculateChildOffsetCenterForLocation(view, addEnd, surroundingKeylineRange);
        updateChildMaskForLocation(view, addEnd, surroundingKeylineRange);
        super.getDecoratedBoundsWithMargins(view, rect);
        view.offsetLeftAndRight((int) (calculateChildOffsetCenterForLocation - (((float) rect.left) + f11)));
    }

    private void removeAndRecycleOutOfBoundsViews(RecyclerView.w wVar) {
        while (getChildCount() > 0) {
            View childAt = getChildAt(0);
            float decoratedCenterXWithMargins = getDecoratedCenterXWithMargins(childAt);
            if (!isLocOffsetOutOfFillBoundsStart(decoratedCenterXWithMargins, getSurroundingKeylineRange(this.currentKeylineState.getKeylines(), decoratedCenterXWithMargins, true))) {
                break;
            }
            removeAndRecycleView(childAt, wVar);
        }
        while (getChildCount() - 1 >= 0) {
            View childAt2 = getChildAt(getChildCount() - 1);
            float decoratedCenterXWithMargins2 = getDecoratedCenterXWithMargins(childAt2);
            if (isLocOffsetOutOfFillBoundsEnd(decoratedCenterXWithMargins2, getSurroundingKeylineRange(this.currentKeylineState.getKeylines(), decoratedCenterXWithMargins2, true))) {
                removeAndRecycleView(childAt2, wVar);
            } else {
                return;
            }
        }
    }

    private int scrollBy(int i10, RecyclerView.w wVar, RecyclerView.b0 b0Var) {
        if (getChildCount() == 0 || i10 == 0) {
            return 0;
        }
        int calculateShouldHorizontallyScrollBy = calculateShouldHorizontallyScrollBy(i10, this.horizontalScrollOffset, this.minHorizontalScroll, this.maxHorizontalScroll);
        this.horizontalScrollOffset += calculateShouldHorizontallyScrollBy;
        updateCurrentKeylineStateForScrollOffset();
        float itemSize = this.currentKeylineState.getItemSize() / 2.0f;
        int calculateChildStartForFill = calculateChildStartForFill(getPosition(getChildAt(0)));
        Rect rect = new Rect();
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            offsetChildLeftAndRight(getChildAt(i11), (float) calculateChildStartForFill, itemSize, rect);
            calculateChildStartForFill = addEnd(calculateChildStartForFill, (int) this.currentKeylineState.getItemSize());
        }
        fill(wVar, b0Var);
        return calculateShouldHorizontallyScrollBy;
    }

    private void updateChildMaskForLocation(View view, float f10, KeylineRange keylineRange) {
        if (view instanceof Maskable) {
            KeylineState.Keyline keyline = keylineRange.left;
            float f11 = keyline.mask;
            KeylineState.Keyline keyline2 = keylineRange.right;
            ((Maskable) view).setMaskXPercentage(AnimationUtils.lerp(f11, keyline2.mask, keyline.loc, keyline2.loc, f10));
        }
    }

    private void updateCurrentKeylineStateForScrollOffset() {
        KeylineState keylineState;
        int i10 = this.maxHorizontalScroll;
        int i11 = this.minHorizontalScroll;
        if (i10 <= i11) {
            if (isLayoutRtl()) {
                keylineState = this.keylineStateList.getRightState();
            } else {
                keylineState = this.keylineStateList.getLeftState();
            }
            this.currentKeylineState = keylineState;
        } else {
            this.currentKeylineState = this.keylineStateList.getShiftedState((float) this.horizontalScrollOffset, (float) i11, (float) i10);
        }
        this.debugItemDecoration.setKeylines(this.currentKeylineState.getKeylines());
    }

    private void validateChildOrderIfDebugging() {
        if (this.isDebuggingEnabled && getChildCount() >= 1) {
            int i10 = 0;
            while (i10 < getChildCount() - 1) {
                int position = getPosition(getChildAt(i10));
                int i11 = i10 + 1;
                int position2 = getPosition(getChildAt(i11));
                if (position <= position2) {
                    i10 = i11;
                } else {
                    logChildrenIfDebugging();
                    throw new IllegalStateException("Detected invalid child order. Child at index [" + i10 + "] had adapter position [" + position + "] and child at index [" + i11 + "] had adapter position [" + position2 + "].");
                }
            }
        }
    }

    public boolean canScrollHorizontally() {
        return true;
    }

    public int computeHorizontalScrollExtent(@NonNull RecyclerView.b0 b0Var) {
        return (int) this.keylineStateList.getDefaultState().getItemSize();
    }

    public int computeHorizontalScrollOffset(@NonNull RecyclerView.b0 b0Var) {
        return this.horizontalScrollOffset;
    }

    public int computeHorizontalScrollRange(@NonNull RecyclerView.b0 b0Var) {
        return this.maxHorizontalScroll - this.minHorizontalScroll;
    }

    public RecyclerView.q generateDefaultLayoutParams() {
        return new RecyclerView.q(-2, -2);
    }

    public int getContainerWidth() {
        return getWidth();
    }

    public void getDecoratedBoundsWithMargins(@NonNull View view, @NonNull Rect rect) {
        super.getDecoratedBoundsWithMargins(view, rect);
        float centerX = (float) rect.centerX();
        float width = (((float) rect.width()) - getMaskedItemSizeForLocOffset(centerX, getSurroundingKeylineRange(this.currentKeylineState.getKeylines(), centerX, true))) / 2.0f;
        rect.set((int) (((float) rect.left) + width), rect.top, (int) (((float) rect.right) - width), rect.bottom);
    }

    public void measureChildWithMargins(@NonNull View view, int i10, int i11) {
        float f10;
        if (view instanceof Maskable) {
            RecyclerView.q qVar = (RecyclerView.q) view.getLayoutParams();
            Rect rect = new Rect();
            calculateItemDecorationsForChild(view, rect);
            int i12 = i10 + rect.left + rect.right;
            int i13 = i11 + rect.top + rect.bottom;
            KeylineStateList keylineStateList2 = this.keylineStateList;
            if (keylineStateList2 != null) {
                f10 = keylineStateList2.getDefaultState().getItemSize();
            } else {
                f10 = (float) qVar.width;
            }
            view.measure(RecyclerView.p.getChildMeasureSpec(getWidth(), getWidthMode(), getPaddingLeft() + getPaddingRight() + qVar.leftMargin + qVar.rightMargin + i12, (int) f10, canScrollHorizontally()), RecyclerView.p.getChildMeasureSpec(getHeight(), getHeightMode(), getPaddingTop() + getPaddingBottom() + qVar.topMargin + qVar.bottomMargin + i13, qVar.height, canScrollVertically()));
            return;
        }
        throw new IllegalStateException("All children of a RecyclerView using CarouselLayoutManager must use MaskableFrameLayout as their root ViewGroup.");
    }

    public void onInitializeAccessibilityEvent(@NonNull AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (getChildCount() > 0) {
            accessibilityEvent.setFromIndex(getPosition(getChildAt(0)));
            accessibilityEvent.setToIndex(getPosition(getChildAt(getChildCount() - 1)));
        }
    }

    public void onLayoutChildren(RecyclerView.w wVar, RecyclerView.b0 b0Var) {
        boolean z10;
        int i10;
        if (b0Var.b() <= 0) {
            removeAndRecycleAllViews(wVar);
            this.currentFillStartPosition = 0;
            return;
        }
        boolean isLayoutRtl = isLayoutRtl();
        if (this.keylineStateList == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            View p10 = wVar.p(0);
            measureChildWithMargins(p10, 0, 0);
            KeylineState onFirstChildMeasuredWithMargins = this.carouselStrategy.onFirstChildMeasuredWithMargins(this, p10);
            if (isLayoutRtl) {
                onFirstChildMeasuredWithMargins = KeylineState.reverse(onFirstChildMeasuredWithMargins);
            }
            this.keylineStateList = KeylineStateList.from(this, onFirstChildMeasuredWithMargins);
        }
        int calculateStartHorizontalScroll = calculateStartHorizontalScroll(this.keylineStateList);
        int calculateEndHorizontalScroll = calculateEndHorizontalScroll(b0Var, this.keylineStateList);
        if (isLayoutRtl) {
            i10 = calculateEndHorizontalScroll;
        } else {
            i10 = calculateStartHorizontalScroll;
        }
        this.minHorizontalScroll = i10;
        if (isLayoutRtl) {
            calculateEndHorizontalScroll = calculateStartHorizontalScroll;
        }
        this.maxHorizontalScroll = calculateEndHorizontalScroll;
        if (z10) {
            this.horizontalScrollOffset = calculateStartHorizontalScroll;
        } else {
            int i11 = this.horizontalScrollOffset;
            this.horizontalScrollOffset = i11 + calculateShouldHorizontallyScrollBy(0, i11, i10, calculateEndHorizontalScroll);
        }
        this.currentFillStartPosition = a.b(this.currentFillStartPosition, 0, b0Var.b());
        updateCurrentKeylineStateForScrollOffset();
        detachAndScrapAttachedViews(wVar);
        fill(wVar, b0Var);
    }

    public void onLayoutCompleted(RecyclerView.b0 b0Var) {
        super.onLayoutCompleted(b0Var);
        if (getChildCount() == 0) {
            this.currentFillStartPosition = 0;
        } else {
            this.currentFillStartPosition = getPosition(getChildAt(0));
        }
        validateChildOrderIfDebugging();
    }

    public boolean requestChildRectangleOnScreen(@NonNull RecyclerView recyclerView, @NonNull View view, @NonNull Rect rect, boolean z10, boolean z11) {
        KeylineStateList keylineStateList2 = this.keylineStateList;
        if (keylineStateList2 == null) {
            return false;
        }
        int scrollOffsetForPosition = getScrollOffsetForPosition(keylineStateList2.getDefaultState(), getPosition(view)) - this.horizontalScrollOffset;
        if (z11 || scrollOffsetForPosition == 0) {
            return false;
        }
        recyclerView.scrollBy(scrollOffsetForPosition, 0);
        return true;
    }

    public int scrollHorizontallyBy(int i10, RecyclerView.w wVar, RecyclerView.b0 b0Var) {
        if (canScrollHorizontally()) {
            return scrollBy(i10, wVar, b0Var);
        }
        return 0;
    }

    public void scrollToPosition(int i10) {
        KeylineStateList keylineStateList2 = this.keylineStateList;
        if (keylineStateList2 != null) {
            this.horizontalScrollOffset = getScrollOffsetForPosition(keylineStateList2.getDefaultState(), i10);
            this.currentFillStartPosition = a.b(i10, 0, Math.max(0, getItemCount() - 1));
            updateCurrentKeylineStateForScrollOffset();
            requestLayout();
        }
    }

    public void setCarouselStrategy(@NonNull CarouselStrategy carouselStrategy2) {
        this.carouselStrategy = carouselStrategy2;
        this.keylineStateList = null;
        requestLayout();
    }

    public void setDebuggingEnabled(@NonNull RecyclerView recyclerView, boolean z10) {
        this.isDebuggingEnabled = z10;
        recyclerView.removeItemDecoration(this.debugItemDecoration);
        if (z10) {
            recyclerView.addItemDecoration(this.debugItemDecoration);
        }
        recyclerView.invalidateItemDecorations();
    }

    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.b0 b0Var, int i10) {
        AnonymousClass1 r22 = new m(recyclerView.getContext()) {
            public int calculateDxToMakeVisible(View view, int i10) {
                CarouselLayoutManager carouselLayoutManager = CarouselLayoutManager.this;
                return (int) (((float) CarouselLayoutManager.this.horizontalScrollOffset) - ((float) carouselLayoutManager.getScrollOffsetForPosition(carouselLayoutManager.keylineStateList.getDefaultState(), CarouselLayoutManager.this.getPosition(view))));
            }

            @Nullable
            public PointF computeScrollVectorForPosition(int i10) {
                if (CarouselLayoutManager.this.keylineStateList == null) {
                    return null;
                }
                CarouselLayoutManager carouselLayoutManager = CarouselLayoutManager.this;
                return new PointF(((float) carouselLayoutManager.getScrollOffsetForPosition(carouselLayoutManager.keylineStateList.getDefaultState(), i10)) - ((float) CarouselLayoutManager.this.horizontalScrollOffset), 0.0f);
            }
        };
        r22.setTargetPosition(i10);
        startSmoothScroll(r22);
    }
}
