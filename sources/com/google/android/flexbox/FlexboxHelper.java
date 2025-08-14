package com.google.android.flexbox;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.view.h;
import androidx.core.widget.d;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

class FlexboxHelper {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int INITIAL_CAPACITY = 10;
    private static final long MEASURE_SPEC_WIDTH_MASK = 4294967295L;
    private boolean[] mChildrenFrozen;
    private final FlexContainer mFlexContainer;
    @Nullable
    int[] mIndexToFlexLine;
    @Nullable
    long[] mMeasureSpecCache;
    @Nullable
    private long[] mMeasuredSizeCache;

    static class FlexLinesResult {
        int mChildState;
        List<FlexLine> mFlexLines;

        FlexLinesResult() {
        }

        /* access modifiers changed from: package-private */
        public void reset() {
            this.mFlexLines = null;
            this.mChildState = 0;
        }
    }

    private static class Order implements Comparable<Order> {
        int index;
        int order;

        private Order() {
        }

        @NonNull
        public String toString() {
            return "Order{order=" + this.order + ", index=" + this.index + '}';
        }

        public int compareTo(@NonNull Order order2) {
            int i10 = this.order;
            int i11 = order2.order;
            if (i10 != i11) {
                return i10 - i11;
            }
            return this.index - order2.index;
        }
    }

    FlexboxHelper(FlexContainer flexContainer) {
        this.mFlexContainer = flexContainer;
    }

    private void addFlexLine(List<FlexLine> list, FlexLine flexLine, int i10, int i11) {
        flexLine.mSumCrossSizeBefore = i11;
        this.mFlexContainer.onNewFlexLineAdded(flexLine);
        flexLine.mLastIndex = i10;
        list.add(flexLine);
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x002d  */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x0032  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0040  */
    /* JADX WARNING: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void checkSizeConstraints(android.view.View r7, int r8) {
        /*
            r6 = this;
            android.view.ViewGroup$LayoutParams r0 = r7.getLayoutParams()
            com.google.android.flexbox.FlexItem r0 = (com.google.android.flexbox.FlexItem) r0
            int r1 = r7.getMeasuredWidth()
            int r2 = r7.getMeasuredHeight()
            int r3 = r0.getMinWidth()
            r4 = 1
            if (r1 >= r3) goto L_0x001b
            int r1 = r0.getMinWidth()
        L_0x0019:
            r3 = 1
            goto L_0x0027
        L_0x001b:
            int r3 = r0.getMaxWidth()
            if (r1 <= r3) goto L_0x0026
            int r1 = r0.getMaxWidth()
            goto L_0x0019
        L_0x0026:
            r3 = 0
        L_0x0027:
            int r5 = r0.getMinHeight()
            if (r2 >= r5) goto L_0x0032
            int r2 = r0.getMinHeight()
            goto L_0x003e
        L_0x0032:
            int r5 = r0.getMaxHeight()
            if (r2 <= r5) goto L_0x003d
            int r2 = r0.getMaxHeight()
            goto L_0x003e
        L_0x003d:
            r4 = r3
        L_0x003e:
            if (r4 == 0) goto L_0x0055
            r0 = 1073741824(0x40000000, float:2.0)
            int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r0)
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r0)
            r7.measure(r1, r0)
            r6.updateMeasureCache(r8, r1, r0, r7)
            com.google.android.flexbox.FlexContainer r0 = r6.mFlexContainer
            r0.updateViewCache(r8, r7)
        L_0x0055:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxHelper.checkSizeConstraints(android.view.View, int):void");
    }

    private List<FlexLine> constructFlexLinesForAlignContentCenter(List<FlexLine> list, int i10, int i11) {
        ArrayList arrayList = new ArrayList();
        FlexLine flexLine = new FlexLine();
        flexLine.mCrossSize = (i10 - i11) / 2;
        int size = list.size();
        for (int i12 = 0; i12 < size; i12++) {
            if (i12 == 0) {
                arrayList.add(flexLine);
            }
            arrayList.add(list.get(i12));
            if (i12 == list.size() - 1) {
                arrayList.add(flexLine);
            }
        }
        return arrayList;
    }

    @NonNull
    private List<Order> createOrders(int i10) {
        ArrayList arrayList = new ArrayList(i10);
        for (int i11 = 0; i11 < i10; i11++) {
            Order order = new Order();
            order.order = ((FlexItem) this.mFlexContainer.getFlexItemAt(i11).getLayoutParams()).getOrder();
            order.index = i11;
            arrayList.add(order);
        }
        return arrayList;
    }

    private void ensureChildrenFrozen(int i10) {
        boolean[] zArr = this.mChildrenFrozen;
        if (zArr == null) {
            this.mChildrenFrozen = new boolean[Math.max(i10, 10)];
        } else if (zArr.length < i10) {
            this.mChildrenFrozen = new boolean[Math.max(zArr.length * 2, i10)];
        } else {
            Arrays.fill(zArr, false);
        }
    }

    private void evaluateMinimumSizeForCompoundButton(CompoundButton compoundButton) {
        int i10;
        FlexItem flexItem = (FlexItem) compoundButton.getLayoutParams();
        int minWidth = flexItem.getMinWidth();
        int minHeight = flexItem.getMinHeight();
        Drawable a10 = d.a(compoundButton);
        int i11 = 0;
        if (a10 == null) {
            i10 = 0;
        } else {
            i10 = a10.getMinimumWidth();
        }
        if (a10 != null) {
            i11 = a10.getMinimumHeight();
        }
        if (minWidth == -1) {
            minWidth = i10;
        }
        flexItem.setMinWidth(minWidth);
        if (minHeight == -1) {
            minHeight = i11;
        }
        flexItem.setMinHeight(minHeight);
    }

    private void expandFlexItems(int i10, int i11, FlexLine flexLine, int i12, int i13, boolean z10) {
        int i14;
        int i15;
        int i16;
        double d10;
        int i17;
        double d11;
        FlexLine flexLine2 = flexLine;
        int i18 = i12;
        float f10 = flexLine2.mTotalFlexGrow;
        float f11 = 0.0f;
        if (f10 > 0.0f && i18 >= (i14 = flexLine2.mMainSize)) {
            float f12 = ((float) (i18 - i14)) / f10;
            flexLine2.mMainSize = i13 + flexLine2.mDividerLengthInMainSize;
            if (!z10) {
                flexLine2.mCrossSize = Integer.MIN_VALUE;
            }
            int i19 = 0;
            boolean z11 = false;
            int i20 = 0;
            float f13 = 0.0f;
            while (i19 < flexLine2.mItemCount) {
                int i21 = flexLine2.mFirstIndex + i19;
                View reorderedFlexItemAt = this.mFlexContainer.getReorderedFlexItemAt(i21);
                if (reorderedFlexItemAt == null || reorderedFlexItemAt.getVisibility() == 8) {
                    int i22 = i11;
                    i15 = i14;
                } else {
                    FlexItem flexItem = (FlexItem) reorderedFlexItemAt.getLayoutParams();
                    int flexDirection = this.mFlexContainer.getFlexDirection();
                    if (flexDirection == 0 || flexDirection == 1) {
                        int i23 = i14;
                        int i24 = i10;
                        int measuredWidth = reorderedFlexItemAt.getMeasuredWidth();
                        long[] jArr = this.mMeasuredSizeCache;
                        if (jArr != null) {
                            measuredWidth = extractLowerInt(jArr[i21]);
                        }
                        int measuredHeight = reorderedFlexItemAt.getMeasuredHeight();
                        long[] jArr2 = this.mMeasuredSizeCache;
                        i15 = i23;
                        if (jArr2 != null) {
                            measuredHeight = extractHigherInt(jArr2[i21]);
                        }
                        if (this.mChildrenFrozen[i21] || flexItem.getFlexGrow() <= 0.0f) {
                            int i25 = i11;
                        } else {
                            float flexGrow = ((float) measuredWidth) + (flexItem.getFlexGrow() * f12);
                            if (i19 == flexLine2.mItemCount - 1) {
                                flexGrow += f13;
                                f13 = 0.0f;
                            }
                            int round = Math.round(flexGrow);
                            if (round > flexItem.getMaxWidth()) {
                                round = flexItem.getMaxWidth();
                                this.mChildrenFrozen[i21] = true;
                                flexLine2.mTotalFlexGrow -= flexItem.getFlexGrow();
                                z11 = true;
                            } else {
                                f13 += flexGrow - ((float) round);
                                double d12 = (double) f13;
                                if (d12 > 1.0d) {
                                    round++;
                                    d10 = d12 - 1.0d;
                                } else if (d12 < -1.0d) {
                                    round--;
                                    d10 = d12 + 1.0d;
                                }
                                f13 = (float) d10;
                            }
                            int childHeightMeasureSpecInternal = getChildHeightMeasureSpecInternal(i11, flexItem, flexLine2.mSumCrossSizeBefore);
                            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(round, 1073741824);
                            reorderedFlexItemAt.measure(makeMeasureSpec, childHeightMeasureSpecInternal);
                            int measuredWidth2 = reorderedFlexItemAt.getMeasuredWidth();
                            int measuredHeight2 = reorderedFlexItemAt.getMeasuredHeight();
                            updateMeasureCache(i21, makeMeasureSpec, childHeightMeasureSpecInternal, reorderedFlexItemAt);
                            this.mFlexContainer.updateViewCache(i21, reorderedFlexItemAt);
                            measuredWidth = measuredWidth2;
                            measuredHeight = measuredHeight2;
                        }
                        int max = Math.max(i20, measuredHeight + flexItem.getMarginTop() + flexItem.getMarginBottom() + this.mFlexContainer.getDecorationLengthCrossAxis(reorderedFlexItemAt));
                        flexLine2.mMainSize += measuredWidth + flexItem.getMarginLeft() + flexItem.getMarginRight();
                        i16 = max;
                    } else {
                        int measuredHeight3 = reorderedFlexItemAt.getMeasuredHeight();
                        long[] jArr3 = this.mMeasuredSizeCache;
                        if (jArr3 != null) {
                            measuredHeight3 = extractHigherInt(jArr3[i21]);
                        }
                        int measuredWidth3 = reorderedFlexItemAt.getMeasuredWidth();
                        long[] jArr4 = this.mMeasuredSizeCache;
                        if (jArr4 != null) {
                            measuredWidth3 = extractLowerInt(jArr4[i21]);
                        }
                        if (this.mChildrenFrozen[i21] || flexItem.getFlexGrow() <= f11) {
                            i17 = i14;
                            int i26 = i10;
                        } else {
                            float flexGrow2 = ((float) measuredHeight3) + (flexItem.getFlexGrow() * f12);
                            if (i19 == flexLine2.mItemCount - 1) {
                                flexGrow2 += f13;
                                f13 = 0.0f;
                            }
                            int round2 = Math.round(flexGrow2);
                            if (round2 > flexItem.getMaxHeight()) {
                                round2 = flexItem.getMaxHeight();
                                this.mChildrenFrozen[i21] = true;
                                flexLine2.mTotalFlexGrow -= flexItem.getFlexGrow();
                                i17 = i14;
                                z11 = true;
                            } else {
                                f13 += flexGrow2 - ((float) round2);
                                i17 = i14;
                                double d13 = (double) f13;
                                if (d13 > 1.0d) {
                                    round2++;
                                    d11 = d13 - 1.0d;
                                } else if (d13 < -1.0d) {
                                    round2--;
                                    d11 = d13 + 1.0d;
                                }
                                f13 = (float) d11;
                            }
                            int childWidthMeasureSpecInternal = getChildWidthMeasureSpecInternal(i10, flexItem, flexLine2.mSumCrossSizeBefore);
                            int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(round2, 1073741824);
                            reorderedFlexItemAt.measure(childWidthMeasureSpecInternal, makeMeasureSpec2);
                            measuredWidth3 = reorderedFlexItemAt.getMeasuredWidth();
                            int measuredHeight4 = reorderedFlexItemAt.getMeasuredHeight();
                            updateMeasureCache(i21, childWidthMeasureSpecInternal, makeMeasureSpec2, reorderedFlexItemAt);
                            this.mFlexContainer.updateViewCache(i21, reorderedFlexItemAt);
                            measuredHeight3 = measuredHeight4;
                        }
                        i16 = Math.max(i20, measuredWidth3 + flexItem.getMarginLeft() + flexItem.getMarginRight() + this.mFlexContainer.getDecorationLengthCrossAxis(reorderedFlexItemAt));
                        flexLine2.mMainSize += measuredHeight3 + flexItem.getMarginTop() + flexItem.getMarginBottom();
                        int i27 = i11;
                        i15 = i17;
                    }
                    flexLine2.mCrossSize = Math.max(flexLine2.mCrossSize, i16);
                    i20 = i16;
                }
                i19++;
                i14 = i15;
                f11 = 0.0f;
            }
            int i28 = i11;
            int i29 = i14;
            if (z11 && i29 != flexLine2.mMainSize) {
                expandFlexItems(i10, i11, flexLine, i12, i13, true);
            }
        }
    }

    private int getChildHeightMeasureSpecInternal(int i10, FlexItem flexItem, int i11) {
        FlexContainer flexContainer = this.mFlexContainer;
        int childHeightMeasureSpec = flexContainer.getChildHeightMeasureSpec(i10, flexContainer.getPaddingTop() + this.mFlexContainer.getPaddingBottom() + flexItem.getMarginTop() + flexItem.getMarginBottom() + i11, flexItem.getHeight());
        int size = View.MeasureSpec.getSize(childHeightMeasureSpec);
        if (size > flexItem.getMaxHeight()) {
            return View.MeasureSpec.makeMeasureSpec(flexItem.getMaxHeight(), View.MeasureSpec.getMode(childHeightMeasureSpec));
        }
        if (size < flexItem.getMinHeight()) {
            return View.MeasureSpec.makeMeasureSpec(flexItem.getMinHeight(), View.MeasureSpec.getMode(childHeightMeasureSpec));
        }
        return childHeightMeasureSpec;
    }

    private int getChildWidthMeasureSpecInternal(int i10, FlexItem flexItem, int i11) {
        FlexContainer flexContainer = this.mFlexContainer;
        int childWidthMeasureSpec = flexContainer.getChildWidthMeasureSpec(i10, flexContainer.getPaddingLeft() + this.mFlexContainer.getPaddingRight() + flexItem.getMarginLeft() + flexItem.getMarginRight() + i11, flexItem.getWidth());
        int size = View.MeasureSpec.getSize(childWidthMeasureSpec);
        if (size > flexItem.getMaxWidth()) {
            return View.MeasureSpec.makeMeasureSpec(flexItem.getMaxWidth(), View.MeasureSpec.getMode(childWidthMeasureSpec));
        }
        if (size < flexItem.getMinWidth()) {
            return View.MeasureSpec.makeMeasureSpec(flexItem.getMinWidth(), View.MeasureSpec.getMode(childWidthMeasureSpec));
        }
        return childWidthMeasureSpec;
    }

    private int getFlexItemMarginEndCross(FlexItem flexItem, boolean z10) {
        if (z10) {
            return flexItem.getMarginBottom();
        }
        return flexItem.getMarginRight();
    }

    private int getFlexItemMarginEndMain(FlexItem flexItem, boolean z10) {
        if (z10) {
            return flexItem.getMarginRight();
        }
        return flexItem.getMarginBottom();
    }

    private int getFlexItemMarginStartCross(FlexItem flexItem, boolean z10) {
        if (z10) {
            return flexItem.getMarginTop();
        }
        return flexItem.getMarginLeft();
    }

    private int getFlexItemMarginStartMain(FlexItem flexItem, boolean z10) {
        if (z10) {
            return flexItem.getMarginLeft();
        }
        return flexItem.getMarginTop();
    }

    private int getFlexItemSizeCross(FlexItem flexItem, boolean z10) {
        if (z10) {
            return flexItem.getHeight();
        }
        return flexItem.getWidth();
    }

    private int getFlexItemSizeMain(FlexItem flexItem, boolean z10) {
        if (z10) {
            return flexItem.getWidth();
        }
        return flexItem.getHeight();
    }

    private int getPaddingEndCross(boolean z10) {
        if (z10) {
            return this.mFlexContainer.getPaddingBottom();
        }
        return this.mFlexContainer.getPaddingEnd();
    }

    private int getPaddingEndMain(boolean z10) {
        if (z10) {
            return this.mFlexContainer.getPaddingEnd();
        }
        return this.mFlexContainer.getPaddingBottom();
    }

    private int getPaddingStartCross(boolean z10) {
        if (z10) {
            return this.mFlexContainer.getPaddingTop();
        }
        return this.mFlexContainer.getPaddingStart();
    }

    private int getPaddingStartMain(boolean z10) {
        if (z10) {
            return this.mFlexContainer.getPaddingStart();
        }
        return this.mFlexContainer.getPaddingTop();
    }

    private int getViewMeasuredSizeCross(View view, boolean z10) {
        if (z10) {
            return view.getMeasuredHeight();
        }
        return view.getMeasuredWidth();
    }

    private int getViewMeasuredSizeMain(View view, boolean z10) {
        if (z10) {
            return view.getMeasuredWidth();
        }
        return view.getMeasuredHeight();
    }

    private boolean isLastFlexItem(int i10, int i11, FlexLine flexLine) {
        return i10 == i11 - 1 && flexLine.getItemCountNotGone() != 0;
    }

    private boolean isWrapRequired(View view, int i10, int i11, int i12, int i13, FlexItem flexItem, int i14, int i15, int i16) {
        if (this.mFlexContainer.getFlexWrap() == 0) {
            return false;
        }
        if (flexItem.isWrapBefore()) {
            return true;
        }
        if (i10 == 0) {
            return false;
        }
        int maxLine = this.mFlexContainer.getMaxLine();
        if (maxLine != -1 && maxLine <= i16 + 1) {
            return false;
        }
        int decorationLengthMainAxis = this.mFlexContainer.getDecorationLengthMainAxis(view, i14, i15);
        if (decorationLengthMainAxis > 0) {
            i13 += decorationLengthMainAxis;
        }
        if (i11 < i12 + i13) {
            return true;
        }
        return false;
    }

    private void shrinkFlexItems(int i10, int i11, FlexLine flexLine, int i12, int i13, boolean z10) {
        int i14;
        int i15;
        int i16;
        int i17;
        FlexLine flexLine2 = flexLine;
        int i18 = i12;
        int i19 = flexLine2.mMainSize;
        float f10 = flexLine2.mTotalFlexShrink;
        float f11 = 0.0f;
        if (f10 > 0.0f && i18 <= i19) {
            float f12 = ((float) (i19 - i18)) / f10;
            flexLine2.mMainSize = i13 + flexLine2.mDividerLengthInMainSize;
            if (!z10) {
                flexLine2.mCrossSize = Integer.MIN_VALUE;
            }
            int i20 = 0;
            boolean z11 = false;
            int i21 = 0;
            float f13 = 0.0f;
            while (i20 < flexLine2.mItemCount) {
                int i22 = flexLine2.mFirstIndex + i20;
                View reorderedFlexItemAt = this.mFlexContainer.getReorderedFlexItemAt(i22);
                if (reorderedFlexItemAt == null || reorderedFlexItemAt.getVisibility() == 8) {
                    int i23 = i11;
                    i15 = i19;
                    i14 = i20;
                } else {
                    FlexItem flexItem = (FlexItem) reorderedFlexItemAt.getLayoutParams();
                    int flexDirection = this.mFlexContainer.getFlexDirection();
                    if (flexDirection == 0 || flexDirection == 1) {
                        i15 = i19;
                        int i24 = i20;
                        int i25 = i10;
                        int measuredWidth = reorderedFlexItemAt.getMeasuredWidth();
                        long[] jArr = this.mMeasuredSizeCache;
                        if (jArr != null) {
                            measuredWidth = extractLowerInt(jArr[i22]);
                        }
                        int measuredHeight = reorderedFlexItemAt.getMeasuredHeight();
                        long[] jArr2 = this.mMeasuredSizeCache;
                        int i26 = i24;
                        if (jArr2 != null) {
                            measuredHeight = extractHigherInt(jArr2[i22]);
                        }
                        if (this.mChildrenFrozen[i22] || flexItem.getFlexShrink() <= 0.0f) {
                            int i27 = i11;
                            i17 = i26;
                        } else {
                            float flexShrink = ((float) measuredWidth) - (flexItem.getFlexShrink() * f12);
                            i17 = i26;
                            if (i17 == flexLine2.mItemCount - 1) {
                                flexShrink += f13;
                                f13 = 0.0f;
                            }
                            int round = Math.round(flexShrink);
                            if (round < flexItem.getMinWidth()) {
                                round = flexItem.getMinWidth();
                                this.mChildrenFrozen[i22] = true;
                                flexLine2.mTotalFlexShrink -= flexItem.getFlexShrink();
                                z11 = true;
                            } else {
                                f13 += flexShrink - ((float) round);
                                double d10 = (double) f13;
                                if (d10 > 1.0d) {
                                    round++;
                                    f13 -= 1.0f;
                                } else if (d10 < -1.0d) {
                                    round--;
                                    f13 += 1.0f;
                                }
                            }
                            int childHeightMeasureSpecInternal = getChildHeightMeasureSpecInternal(i11, flexItem, flexLine2.mSumCrossSizeBefore);
                            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(round, 1073741824);
                            reorderedFlexItemAt.measure(makeMeasureSpec, childHeightMeasureSpecInternal);
                            int measuredWidth2 = reorderedFlexItemAt.getMeasuredWidth();
                            int measuredHeight2 = reorderedFlexItemAt.getMeasuredHeight();
                            updateMeasureCache(i22, makeMeasureSpec, childHeightMeasureSpecInternal, reorderedFlexItemAt);
                            this.mFlexContainer.updateViewCache(i22, reorderedFlexItemAt);
                            measuredWidth = measuredWidth2;
                            measuredHeight = measuredHeight2;
                        }
                        int max = Math.max(i21, measuredHeight + flexItem.getMarginTop() + flexItem.getMarginBottom() + this.mFlexContainer.getDecorationLengthCrossAxis(reorderedFlexItemAt));
                        flexLine2.mMainSize += measuredWidth + flexItem.getMarginLeft() + flexItem.getMarginRight();
                        i16 = max;
                    } else {
                        int measuredHeight3 = reorderedFlexItemAt.getMeasuredHeight();
                        long[] jArr3 = this.mMeasuredSizeCache;
                        if (jArr3 != null) {
                            measuredHeight3 = extractHigherInt(jArr3[i22]);
                        }
                        int measuredWidth3 = reorderedFlexItemAt.getMeasuredWidth();
                        long[] jArr4 = this.mMeasuredSizeCache;
                        if (jArr4 != null) {
                            measuredWidth3 = extractLowerInt(jArr4[i22]);
                        }
                        if (this.mChildrenFrozen[i22] || flexItem.getFlexShrink() <= f11) {
                            i15 = i19;
                            i14 = i20;
                            int i28 = i10;
                        } else {
                            float flexShrink2 = ((float) measuredHeight3) - (flexItem.getFlexShrink() * f12);
                            if (i20 == flexLine2.mItemCount - 1) {
                                flexShrink2 += f13;
                                f13 = 0.0f;
                            }
                            int round2 = Math.round(flexShrink2);
                            if (round2 < flexItem.getMinHeight()) {
                                round2 = flexItem.getMinHeight();
                                this.mChildrenFrozen[i22] = true;
                                flexLine2.mTotalFlexShrink -= flexItem.getFlexShrink();
                                i15 = i19;
                                i14 = i20;
                                z11 = true;
                            } else {
                                f13 += flexShrink2 - ((float) round2);
                                i15 = i19;
                                i14 = i20;
                                double d11 = (double) f13;
                                if (d11 > 1.0d) {
                                    round2++;
                                    f13 -= 1.0f;
                                } else if (d11 < -1.0d) {
                                    round2--;
                                    f13 += 1.0f;
                                }
                            }
                            int childWidthMeasureSpecInternal = getChildWidthMeasureSpecInternal(i10, flexItem, flexLine2.mSumCrossSizeBefore);
                            int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(round2, 1073741824);
                            reorderedFlexItemAt.measure(childWidthMeasureSpecInternal, makeMeasureSpec2);
                            measuredWidth3 = reorderedFlexItemAt.getMeasuredWidth();
                            int measuredHeight4 = reorderedFlexItemAt.getMeasuredHeight();
                            updateMeasureCache(i22, childWidthMeasureSpecInternal, makeMeasureSpec2, reorderedFlexItemAt);
                            this.mFlexContainer.updateViewCache(i22, reorderedFlexItemAt);
                            measuredHeight3 = measuredHeight4;
                        }
                        i16 = Math.max(i21, measuredWidth3 + flexItem.getMarginLeft() + flexItem.getMarginRight() + this.mFlexContainer.getDecorationLengthCrossAxis(reorderedFlexItemAt));
                        flexLine2.mMainSize += measuredHeight3 + flexItem.getMarginTop() + flexItem.getMarginBottom();
                        int i29 = i11;
                    }
                    flexLine2.mCrossSize = Math.max(flexLine2.mCrossSize, i16);
                    i21 = i16;
                }
                i20 = i14 + 1;
                i19 = i15;
                f11 = 0.0f;
            }
            int i30 = i11;
            int i31 = i19;
            if (z11 && i31 != flexLine2.mMainSize) {
                shrinkFlexItems(i10, i11, flexLine, i12, i13, true);
            }
        }
    }

    private int[] sortOrdersIntoReorderedIndices(int i10, List<Order> list, SparseIntArray sparseIntArray) {
        Collections.sort(list);
        sparseIntArray.clear();
        int[] iArr = new int[i10];
        int i11 = 0;
        for (Order next : list) {
            int i12 = next.index;
            iArr[i11] = i12;
            sparseIntArray.append(i12, next.order);
            i11++;
        }
        return iArr;
    }

    private void stretchViewHorizontally(View view, int i10, int i11) {
        int i12;
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int min = Math.min(Math.max(((i10 - flexItem.getMarginLeft()) - flexItem.getMarginRight()) - this.mFlexContainer.getDecorationLengthCrossAxis(view), flexItem.getMinWidth()), flexItem.getMaxWidth());
        long[] jArr = this.mMeasuredSizeCache;
        if (jArr != null) {
            i12 = extractHigherInt(jArr[i11]);
        } else {
            i12 = view.getMeasuredHeight();
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i12, 1073741824);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(min, 1073741824);
        view.measure(makeMeasureSpec2, makeMeasureSpec);
        updateMeasureCache(i11, makeMeasureSpec2, makeMeasureSpec, view);
        this.mFlexContainer.updateViewCache(i11, view);
    }

    private void stretchViewVertically(View view, int i10, int i11) {
        int i12;
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int min = Math.min(Math.max(((i10 - flexItem.getMarginTop()) - flexItem.getMarginBottom()) - this.mFlexContainer.getDecorationLengthCrossAxis(view), flexItem.getMinHeight()), flexItem.getMaxHeight());
        long[] jArr = this.mMeasuredSizeCache;
        if (jArr != null) {
            i12 = extractLowerInt(jArr[i11]);
        } else {
            i12 = view.getMeasuredWidth();
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i12, 1073741824);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(min, 1073741824);
        view.measure(makeMeasureSpec, makeMeasureSpec2);
        updateMeasureCache(i11, makeMeasureSpec, makeMeasureSpec2, view);
        this.mFlexContainer.updateViewCache(i11, view);
    }

    private void updateMeasureCache(int i10, int i11, int i12, View view) {
        long[] jArr = this.mMeasureSpecCache;
        if (jArr != null) {
            jArr[i10] = makeCombinedLong(i11, i12);
        }
        long[] jArr2 = this.mMeasuredSizeCache;
        if (jArr2 != null) {
            jArr2[i10] = makeCombinedLong(view.getMeasuredWidth(), view.getMeasuredHeight());
        }
    }

    /* access modifiers changed from: package-private */
    public void calculateFlexLines(FlexLinesResult flexLinesResult, int i10, int i11, int i12, int i13, int i14, @Nullable List<FlexLine> list) {
        ArrayList arrayList;
        boolean z10;
        int i15;
        int i16;
        FlexLinesResult flexLinesResult2;
        int i17;
        int i18;
        List<FlexLine> list2;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        View view;
        int i25;
        boolean z11;
        boolean z12;
        int i26;
        int i27;
        FlexLine flexLine;
        FlexLinesResult flexLinesResult3 = flexLinesResult;
        int i28 = i10;
        int i29 = i11;
        int i30 = i14;
        boolean isMainAxisDirectionHorizontal = this.mFlexContainer.isMainAxisDirectionHorizontal();
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        if (list == null) {
            arrayList = new ArrayList();
        } else {
            arrayList = list;
        }
        flexLinesResult3.mFlexLines = arrayList;
        if (i30 == -1) {
            z10 = true;
        } else {
            z10 = false;
        }
        int paddingStartMain = getPaddingStartMain(isMainAxisDirectionHorizontal);
        int paddingEndMain = getPaddingEndMain(isMainAxisDirectionHorizontal);
        int paddingStartCross = getPaddingStartCross(isMainAxisDirectionHorizontal);
        int paddingEndCross = getPaddingEndCross(isMainAxisDirectionHorizontal);
        FlexLine flexLine2 = new FlexLine();
        int i31 = i13;
        flexLine2.mFirstIndex = i31;
        int i32 = paddingEndMain + paddingStartMain;
        flexLine2.mMainSize = i32;
        int flexItemCount = this.mFlexContainer.getFlexItemCount();
        boolean z13 = z10;
        int i33 = 0;
        int i34 = 0;
        int i35 = 0;
        int i36 = Integer.MIN_VALUE;
        while (true) {
            if (i15 >= flexItemCount) {
                i16 = i34;
                flexLinesResult2 = flexLinesResult;
                break;
            }
            View reorderedFlexItemAt = this.mFlexContainer.getReorderedFlexItemAt(i15);
            if (reorderedFlexItemAt == null) {
                if (isLastFlexItem(i15, flexItemCount, flexLine2)) {
                    addFlexLine(arrayList, flexLine2, i15, i33);
                }
            } else if (reorderedFlexItemAt.getVisibility() == 8) {
                flexLine2.mGoneItemCount++;
                flexLine2.mItemCount++;
                if (isLastFlexItem(i15, flexItemCount, flexLine2)) {
                    addFlexLine(arrayList, flexLine2, i15, i33);
                }
            } else {
                if (reorderedFlexItemAt instanceof CompoundButton) {
                    evaluateMinimumSizeForCompoundButton((CompoundButton) reorderedFlexItemAt);
                }
                FlexItem flexItem = (FlexItem) reorderedFlexItemAt.getLayoutParams();
                int i37 = flexItemCount;
                if (flexItem.getAlignSelf() == 4) {
                    flexLine2.mIndicesAlignSelfStretch.add(Integer.valueOf(i15));
                }
                int flexItemSizeMain = getFlexItemSizeMain(flexItem, isMainAxisDirectionHorizontal);
                if (flexItem.getFlexBasisPercent() != -1.0f && mode == 1073741824) {
                    flexItemSizeMain = Math.round(((float) size) * flexItem.getFlexBasisPercent());
                }
                if (isMainAxisDirectionHorizontal) {
                    int childWidthMeasureSpec = this.mFlexContainer.getChildWidthMeasureSpec(i28, i32 + getFlexItemMarginStartMain(flexItem, true) + getFlexItemMarginEndMain(flexItem, true), flexItemSizeMain);
                    i18 = size;
                    i17 = mode;
                    int childHeightMeasureSpec = this.mFlexContainer.getChildHeightMeasureSpec(i29, paddingStartCross + paddingEndCross + getFlexItemMarginStartCross(flexItem, true) + getFlexItemMarginEndCross(flexItem, true) + i33, getFlexItemSizeCross(flexItem, true));
                    reorderedFlexItemAt.measure(childWidthMeasureSpec, childHeightMeasureSpec);
                    updateMeasureCache(i15, childWidthMeasureSpec, childHeightMeasureSpec, reorderedFlexItemAt);
                    i23 = childWidthMeasureSpec;
                } else {
                    i18 = size;
                    i17 = mode;
                    int childWidthMeasureSpec2 = this.mFlexContainer.getChildWidthMeasureSpec(i29, paddingStartCross + paddingEndCross + getFlexItemMarginStartCross(flexItem, false) + getFlexItemMarginEndCross(flexItem, false) + i33, getFlexItemSizeCross(flexItem, false));
                    int childHeightMeasureSpec2 = this.mFlexContainer.getChildHeightMeasureSpec(i28, getFlexItemMarginStartMain(flexItem, false) + i32 + getFlexItemMarginEndMain(flexItem, false), flexItemSizeMain);
                    reorderedFlexItemAt.measure(childWidthMeasureSpec2, childHeightMeasureSpec2);
                    updateMeasureCache(i15, childWidthMeasureSpec2, childHeightMeasureSpec2, reorderedFlexItemAt);
                    i23 = childHeightMeasureSpec2;
                }
                this.mFlexContainer.updateViewCache(i15, reorderedFlexItemAt);
                checkSizeConstraints(reorderedFlexItemAt, i15);
                i34 = View.combineMeasuredStates(i34, reorderedFlexItemAt.getMeasuredState());
                int i38 = i33;
                int i39 = i37;
                FlexLine flexLine3 = flexLine2;
                int i40 = i32;
                View view2 = reorderedFlexItemAt;
                int i41 = i15;
                View view3 = view2;
                list2 = arrayList;
                int i42 = i41;
                int i43 = i23;
                if (isWrapRequired(reorderedFlexItemAt, i17, i18, flexLine2.mMainSize, getFlexItemMarginEndMain(flexItem, isMainAxisDirectionHorizontal) + getViewMeasuredSizeMain(reorderedFlexItemAt, isMainAxisDirectionHorizontal) + getFlexItemMarginStartMain(flexItem, isMainAxisDirectionHorizontal), flexItem, i41, i35, arrayList.size())) {
                    if (flexLine3.getItemCountNotGone() > 0) {
                        if (i42 > 0) {
                            i27 = i42 - 1;
                            flexLine = flexLine3;
                        } else {
                            flexLine = flexLine3;
                            i27 = 0;
                        }
                        addFlexLine(list2, flexLine, i27, i38);
                        i33 = flexLine.mCrossSize + i38;
                    } else {
                        i33 = i38;
                    }
                    if (!isMainAxisDirectionHorizontal) {
                        i21 = i11;
                        view = view3;
                        i15 = i42;
                        int i44 = i43;
                        if (flexItem.getWidth() == -1) {
                            FlexContainer flexContainer = this.mFlexContainer;
                            view.measure(flexContainer.getChildWidthMeasureSpec(i21, flexContainer.getPaddingLeft() + this.mFlexContainer.getPaddingRight() + flexItem.getMarginLeft() + flexItem.getMarginRight() + i33, flexItem.getWidth()), i44);
                            checkSizeConstraints(view, i15);
                        }
                    } else if (flexItem.getHeight() == -1) {
                        FlexContainer flexContainer2 = this.mFlexContainer;
                        i21 = i11;
                        i15 = i42;
                        view = view3;
                        view.measure(i43, flexContainer2.getChildHeightMeasureSpec(i21, flexContainer2.getPaddingTop() + this.mFlexContainer.getPaddingBottom() + flexItem.getMarginTop() + flexItem.getMarginBottom() + i33, flexItem.getHeight()));
                        checkSizeConstraints(view, i15);
                    } else {
                        i21 = i11;
                        view = view3;
                        i15 = i42;
                    }
                    flexLine2 = new FlexLine();
                    flexLine2.mItemCount = 1;
                    i20 = i40;
                    flexLine2.mMainSize = i20;
                    flexLine2.mFirstIndex = i15;
                    i25 = 0;
                    i24 = Integer.MIN_VALUE;
                } else {
                    i21 = i11;
                    view = view3;
                    i15 = i42;
                    flexLine2 = flexLine3;
                    i20 = i40;
                    flexLine2.mItemCount++;
                    i25 = i35 + 1;
                    i33 = i38;
                    i24 = i36;
                }
                boolean z14 = flexLine2.mAnyItemsHaveFlexGrow;
                if (flexItem.getFlexGrow() != 0.0f) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                flexLine2.mAnyItemsHaveFlexGrow = z14 | z11;
                boolean z15 = flexLine2.mAnyItemsHaveFlexShrink;
                if (flexItem.getFlexShrink() != 0.0f) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                flexLine2.mAnyItemsHaveFlexShrink = z15 | z12;
                int[] iArr = this.mIndexToFlexLine;
                if (iArr != null) {
                    iArr[i15] = list2.size();
                }
                flexLine2.mMainSize += getViewMeasuredSizeMain(view, isMainAxisDirectionHorizontal) + getFlexItemMarginStartMain(flexItem, isMainAxisDirectionHorizontal) + getFlexItemMarginEndMain(flexItem, isMainAxisDirectionHorizontal);
                flexLine2.mTotalFlexGrow += flexItem.getFlexGrow();
                flexLine2.mTotalFlexShrink += flexItem.getFlexShrink();
                this.mFlexContainer.onNewFlexItemAdded(view, i15, i25, flexLine2);
                int max = Math.max(i24, getViewMeasuredSizeCross(view, isMainAxisDirectionHorizontal) + getFlexItemMarginStartCross(flexItem, isMainAxisDirectionHorizontal) + getFlexItemMarginEndCross(flexItem, isMainAxisDirectionHorizontal) + this.mFlexContainer.getDecorationLengthCrossAxis(view));
                flexLine2.mCrossSize = Math.max(flexLine2.mCrossSize, max);
                if (isMainAxisDirectionHorizontal) {
                    if (this.mFlexContainer.getFlexWrap() != 2) {
                        flexLine2.mMaxBaseline = Math.max(flexLine2.mMaxBaseline, view.getBaseline() + flexItem.getMarginTop());
                    } else {
                        flexLine2.mMaxBaseline = Math.max(flexLine2.mMaxBaseline, (view.getMeasuredHeight() - view.getBaseline()) + flexItem.getMarginBottom());
                    }
                }
                i22 = i37;
                if (isLastFlexItem(i15, i22, flexLine2)) {
                    addFlexLine(list2, flexLine2, i15, i33);
                    i33 += flexLine2.mCrossSize;
                }
                i19 = i14;
                if (i19 != -1 && list2.size() > 0) {
                    if (list2.get(list2.size() - 1).mLastIndex >= i19 && i15 >= i19 && !z13) {
                        i33 = -flexLine2.getCrossSize();
                        i26 = i12;
                        z13 = true;
                        if (i33 <= i26 && z13) {
                            flexLinesResult2 = flexLinesResult;
                            i16 = i34;
                            break;
                        }
                        i35 = i25;
                        i36 = max;
                        i31 = i15 + 1;
                        FlexLinesResult flexLinesResult4 = flexLinesResult;
                        i28 = i10;
                        flexItemCount = i22;
                        i29 = i21;
                        i32 = i20;
                        arrayList = list2;
                        mode = i17;
                        i30 = i19;
                        size = i18;
                    }
                }
                i26 = i12;
                if (i33 <= i26) {
                }
                i35 = i25;
                i36 = max;
                i31 = i15 + 1;
                FlexLinesResult flexLinesResult42 = flexLinesResult;
                i28 = i10;
                flexItemCount = i22;
                i29 = i21;
                i32 = i20;
                arrayList = list2;
                mode = i17;
                i30 = i19;
                size = i18;
            }
            int i45 = i12;
            i18 = size;
            i17 = mode;
            i21 = i29;
            i19 = i30;
            list2 = arrayList;
            i20 = i32;
            i22 = flexItemCount;
            i31 = i15 + 1;
            FlexLinesResult flexLinesResult422 = flexLinesResult;
            i28 = i10;
            flexItemCount = i22;
            i29 = i21;
            i32 = i20;
            arrayList = list2;
            mode = i17;
            i30 = i19;
            size = i18;
        }
        flexLinesResult2.mChildState = i16;
    }

    /* access modifiers changed from: package-private */
    public void calculateHorizontalFlexLines(FlexLinesResult flexLinesResult, int i10, int i11) {
        calculateFlexLines(flexLinesResult, i10, i11, Integer.MAX_VALUE, 0, -1, (List<FlexLine>) null);
    }

    /* access modifiers changed from: package-private */
    public void calculateHorizontalFlexLinesToIndex(FlexLinesResult flexLinesResult, int i10, int i11, int i12, int i13, List<FlexLine> list) {
        calculateFlexLines(flexLinesResult, i10, i11, i12, 0, i13, list);
    }

    /* access modifiers changed from: package-private */
    public void calculateVerticalFlexLines(FlexLinesResult flexLinesResult, int i10, int i11) {
        calculateFlexLines(flexLinesResult, i11, i10, Integer.MAX_VALUE, 0, -1, (List<FlexLine>) null);
    }

    /* access modifiers changed from: package-private */
    public void calculateVerticalFlexLinesToIndex(FlexLinesResult flexLinesResult, int i10, int i11, int i12, int i13, List<FlexLine> list) {
        calculateFlexLines(flexLinesResult, i11, i10, i12, 0, i13, list);
    }

    /* access modifiers changed from: package-private */
    public void clearFlexLines(List<FlexLine> list, int i10) {
        int i11 = this.mIndexToFlexLine[i10];
        if (i11 == -1) {
            i11 = 0;
        }
        if (list.size() > i11) {
            list.subList(i11, list.size()).clear();
        }
        int[] iArr = this.mIndexToFlexLine;
        int length = iArr.length - 1;
        if (i10 > length) {
            Arrays.fill(iArr, -1);
        } else {
            Arrays.fill(iArr, i10, length, -1);
        }
        long[] jArr = this.mMeasureSpecCache;
        int length2 = jArr.length - 1;
        if (i10 > length2) {
            Arrays.fill(jArr, 0);
        } else {
            Arrays.fill(jArr, i10, length2, 0);
        }
    }

    /* access modifiers changed from: package-private */
    public int[] createReorderedIndices(View view, int i10, ViewGroup.LayoutParams layoutParams, SparseIntArray sparseIntArray) {
        int flexItemCount = this.mFlexContainer.getFlexItemCount();
        List<Order> createOrders = createOrders(flexItemCount);
        Order order = new Order();
        if (view == null || !(layoutParams instanceof FlexItem)) {
            order.order = 1;
        } else {
            order.order = ((FlexItem) layoutParams).getOrder();
        }
        if (i10 == -1 || i10 == flexItemCount) {
            order.index = flexItemCount;
        } else if (i10 < this.mFlexContainer.getFlexItemCount()) {
            order.index = i10;
            while (i10 < flexItemCount) {
                createOrders.get(i10).index++;
                i10++;
            }
        } else {
            order.index = flexItemCount;
        }
        createOrders.add(order);
        return sortOrdersIntoReorderedIndices(flexItemCount + 1, createOrders, sparseIntArray);
    }

    /* access modifiers changed from: package-private */
    public void determineCrossSize(int i10, int i11, int i12) {
        int i13;
        int i14;
        int flexDirection = this.mFlexContainer.getFlexDirection();
        if (flexDirection == 0 || flexDirection == 1) {
            int mode = View.MeasureSpec.getMode(i11);
            int size = View.MeasureSpec.getSize(i11);
            i13 = mode;
            i14 = size;
        } else if (flexDirection == 2 || flexDirection == 3) {
            i13 = View.MeasureSpec.getMode(i10);
            i14 = View.MeasureSpec.getSize(i10);
        } else {
            throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
        }
        List<FlexLine> flexLinesInternal = this.mFlexContainer.getFlexLinesInternal();
        if (i13 == 1073741824) {
            int sumOfCrossSize = this.mFlexContainer.getSumOfCrossSize() + i12;
            int i15 = 0;
            if (flexLinesInternal.size() == 1) {
                flexLinesInternal.get(0).mCrossSize = i14 - i12;
            } else if (flexLinesInternal.size() >= 2) {
                int alignContent = this.mFlexContainer.getAlignContent();
                if (alignContent == 1) {
                    int i16 = i14 - sumOfCrossSize;
                    FlexLine flexLine = new FlexLine();
                    flexLine.mCrossSize = i16;
                    flexLinesInternal.add(0, flexLine);
                } else if (alignContent == 2) {
                    this.mFlexContainer.setFlexLines(constructFlexLinesForAlignContentCenter(flexLinesInternal, i14, sumOfCrossSize));
                } else if (alignContent != 3) {
                    if (alignContent != 4) {
                        if (alignContent == 5 && sumOfCrossSize < i14) {
                            float size2 = ((float) (i14 - sumOfCrossSize)) / ((float) flexLinesInternal.size());
                            int size3 = flexLinesInternal.size();
                            float f10 = 0.0f;
                            while (i15 < size3) {
                                FlexLine flexLine2 = flexLinesInternal.get(i15);
                                float f11 = ((float) flexLine2.mCrossSize) + size2;
                                if (i15 == flexLinesInternal.size() - 1) {
                                    f11 += f10;
                                    f10 = 0.0f;
                                }
                                int round = Math.round(f11);
                                f10 += f11 - ((float) round);
                                if (f10 > 1.0f) {
                                    round++;
                                    f10 -= 1.0f;
                                } else if (f10 < -1.0f) {
                                    round--;
                                    f10 += 1.0f;
                                }
                                flexLine2.mCrossSize = round;
                                i15++;
                            }
                        }
                    } else if (sumOfCrossSize >= i14) {
                        this.mFlexContainer.setFlexLines(constructFlexLinesForAlignContentCenter(flexLinesInternal, i14, sumOfCrossSize));
                    } else {
                        int size4 = (i14 - sumOfCrossSize) / (flexLinesInternal.size() * 2);
                        ArrayList arrayList = new ArrayList();
                        FlexLine flexLine3 = new FlexLine();
                        flexLine3.mCrossSize = size4;
                        for (FlexLine add : flexLinesInternal) {
                            arrayList.add(flexLine3);
                            arrayList.add(add);
                            arrayList.add(flexLine3);
                        }
                        this.mFlexContainer.setFlexLines(arrayList);
                    }
                } else if (sumOfCrossSize < i14) {
                    float size5 = ((float) (i14 - sumOfCrossSize)) / ((float) (flexLinesInternal.size() - 1));
                    ArrayList arrayList2 = new ArrayList();
                    int size6 = flexLinesInternal.size();
                    float f12 = 0.0f;
                    while (i15 < size6) {
                        arrayList2.add(flexLinesInternal.get(i15));
                        if (i15 != flexLinesInternal.size() - 1) {
                            FlexLine flexLine4 = new FlexLine();
                            if (i15 == flexLinesInternal.size() - 2) {
                                flexLine4.mCrossSize = Math.round(f12 + size5);
                                f12 = 0.0f;
                            } else {
                                flexLine4.mCrossSize = Math.round(size5);
                            }
                            int i17 = flexLine4.mCrossSize;
                            f12 += size5 - ((float) i17);
                            if (f12 > 1.0f) {
                                flexLine4.mCrossSize = i17 + 1;
                                f12 -= 1.0f;
                            } else if (f12 < -1.0f) {
                                flexLine4.mCrossSize = i17 - 1;
                                f12 += 1.0f;
                            }
                            arrayList2.add(flexLine4);
                        }
                        i15++;
                    }
                    this.mFlexContainer.setFlexLines(arrayList2);
                }
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void determineMainSize(int i10, int i11) {
        determineMainSize(i10, i11, 0);
    }

    /* access modifiers changed from: package-private */
    public void ensureIndexToFlexLine(int i10) {
        int[] iArr = this.mIndexToFlexLine;
        if (iArr == null) {
            this.mIndexToFlexLine = new int[Math.max(i10, 10)];
        } else if (iArr.length < i10) {
            this.mIndexToFlexLine = Arrays.copyOf(this.mIndexToFlexLine, Math.max(iArr.length * 2, i10));
        }
    }

    /* access modifiers changed from: package-private */
    public void ensureMeasureSpecCache(int i10) {
        long[] jArr = this.mMeasureSpecCache;
        if (jArr == null) {
            this.mMeasureSpecCache = new long[Math.max(i10, 10)];
        } else if (jArr.length < i10) {
            this.mMeasureSpecCache = Arrays.copyOf(this.mMeasureSpecCache, Math.max(jArr.length * 2, i10));
        }
    }

    /* access modifiers changed from: package-private */
    public void ensureMeasuredSizeCache(int i10) {
        long[] jArr = this.mMeasuredSizeCache;
        if (jArr == null) {
            this.mMeasuredSizeCache = new long[Math.max(i10, 10)];
        } else if (jArr.length < i10) {
            this.mMeasuredSizeCache = Arrays.copyOf(this.mMeasuredSizeCache, Math.max(jArr.length * 2, i10));
        }
    }

    /* access modifiers changed from: package-private */
    public int extractHigherInt(long j10) {
        return (int) (j10 >> 32);
    }

    /* access modifiers changed from: package-private */
    public int extractLowerInt(long j10) {
        return (int) j10;
    }

    /* access modifiers changed from: package-private */
    public boolean isOrderChangedFromLastMeasurement(SparseIntArray sparseIntArray) {
        int flexItemCount = this.mFlexContainer.getFlexItemCount();
        if (sparseIntArray.size() != flexItemCount) {
            return true;
        }
        for (int i10 = 0; i10 < flexItemCount; i10++) {
            View flexItemAt = this.mFlexContainer.getFlexItemAt(i10);
            if (flexItemAt != null && ((FlexItem) flexItemAt.getLayoutParams()).getOrder() != sparseIntArray.get(i10)) {
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: package-private */
    public void layoutSingleChildHorizontal(View view, FlexLine flexLine, int i10, int i11, int i12, int i13) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int alignItems = this.mFlexContainer.getAlignItems();
        if (flexItem.getAlignSelf() != -1) {
            alignItems = flexItem.getAlignSelf();
        }
        int i14 = flexLine.mCrossSize;
        if (alignItems != 0) {
            if (alignItems != 1) {
                if (alignItems == 2) {
                    int measuredHeight = (((i14 - view.getMeasuredHeight()) + flexItem.getMarginTop()) - flexItem.getMarginBottom()) / 2;
                    if (this.mFlexContainer.getFlexWrap() != 2) {
                        int i15 = i11 + measuredHeight;
                        view.layout(i10, i15, i12, view.getMeasuredHeight() + i15);
                        return;
                    }
                    int i16 = i11 - measuredHeight;
                    view.layout(i10, i16, i12, view.getMeasuredHeight() + i16);
                    return;
                } else if (alignItems != 3) {
                    if (alignItems != 4) {
                        return;
                    }
                } else if (this.mFlexContainer.getFlexWrap() != 2) {
                    int max = Math.max(flexLine.mMaxBaseline - view.getBaseline(), flexItem.getMarginTop());
                    view.layout(i10, i11 + max, i12, i13 + max);
                    return;
                } else {
                    int max2 = Math.max((flexLine.mMaxBaseline - view.getMeasuredHeight()) + view.getBaseline(), flexItem.getMarginBottom());
                    view.layout(i10, i11 - max2, i12, i13 - max2);
                    return;
                }
            } else if (this.mFlexContainer.getFlexWrap() != 2) {
                int i17 = i11 + i14;
                view.layout(i10, (i17 - view.getMeasuredHeight()) - flexItem.getMarginBottom(), i12, i17 - flexItem.getMarginBottom());
                return;
            } else {
                view.layout(i10, (i11 - i14) + view.getMeasuredHeight() + flexItem.getMarginTop(), i12, (i13 - i14) + view.getMeasuredHeight() + flexItem.getMarginTop());
                return;
            }
        }
        if (this.mFlexContainer.getFlexWrap() != 2) {
            view.layout(i10, i11 + flexItem.getMarginTop(), i12, i13 + flexItem.getMarginTop());
        } else {
            view.layout(i10, i11 - flexItem.getMarginBottom(), i12, i13 - flexItem.getMarginBottom());
        }
    }

    /* access modifiers changed from: package-private */
    public void layoutSingleChildVertical(View view, FlexLine flexLine, boolean z10, int i10, int i11, int i12, int i13) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int alignItems = this.mFlexContainer.getAlignItems();
        if (flexItem.getAlignSelf() != -1) {
            alignItems = flexItem.getAlignSelf();
        }
        int i14 = flexLine.mCrossSize;
        if (alignItems != 0) {
            if (alignItems != 1) {
                if (alignItems == 2) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                    int measuredWidth = (((i14 - view.getMeasuredWidth()) + h.b(marginLayoutParams)) - h.a(marginLayoutParams)) / 2;
                    if (!z10) {
                        view.layout(i10 + measuredWidth, i11, i12 + measuredWidth, i13);
                        return;
                    } else {
                        view.layout(i10 - measuredWidth, i11, i12 - measuredWidth, i13);
                        return;
                    }
                } else if (!(alignItems == 3 || alignItems == 4)) {
                    return;
                }
            } else if (!z10) {
                view.layout(((i10 + i14) - view.getMeasuredWidth()) - flexItem.getMarginRight(), i11, ((i12 + i14) - view.getMeasuredWidth()) - flexItem.getMarginRight(), i13);
                return;
            } else {
                view.layout((i10 - i14) + view.getMeasuredWidth() + flexItem.getMarginLeft(), i11, (i12 - i14) + view.getMeasuredWidth() + flexItem.getMarginLeft(), i13);
                return;
            }
        }
        if (!z10) {
            view.layout(i10 + flexItem.getMarginLeft(), i11, i12 + flexItem.getMarginLeft(), i13);
        } else {
            view.layout(i10 - flexItem.getMarginRight(), i11, i12 - flexItem.getMarginRight(), i13);
        }
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public long makeCombinedLong(int i10, int i11) {
        return (((long) i10) & 4294967295L) | (((long) i11) << 32);
    }

    /* access modifiers changed from: package-private */
    public void stretchViews() {
        stretchViews(0);
    }

    /* access modifiers changed from: package-private */
    public void calculateHorizontalFlexLines(FlexLinesResult flexLinesResult, int i10, int i11, int i12, int i13, @Nullable List<FlexLine> list) {
        calculateFlexLines(flexLinesResult, i10, i11, i12, i13, -1, list);
    }

    /* access modifiers changed from: package-private */
    public void calculateVerticalFlexLines(FlexLinesResult flexLinesResult, int i10, int i11, int i12, int i13, @Nullable List<FlexLine> list) {
        calculateFlexLines(flexLinesResult, i11, i10, i12, i13, -1, list);
    }

    /* access modifiers changed from: package-private */
    public void determineMainSize(int i10, int i11, int i12) {
        int i13;
        int i14;
        int i15;
        ensureChildrenFrozen(this.mFlexContainer.getFlexItemCount());
        if (i12 < this.mFlexContainer.getFlexItemCount()) {
            int flexDirection = this.mFlexContainer.getFlexDirection();
            int flexDirection2 = this.mFlexContainer.getFlexDirection();
            if (flexDirection2 == 0 || flexDirection2 == 1) {
                int mode = View.MeasureSpec.getMode(i10);
                int size = View.MeasureSpec.getSize(i10);
                int largestMainSize = this.mFlexContainer.getLargestMainSize();
                if (mode != 1073741824) {
                    size = Math.min(largestMainSize, size);
                }
                i15 = this.mFlexContainer.getPaddingLeft();
                i13 = this.mFlexContainer.getPaddingRight();
            } else if (flexDirection2 == 2 || flexDirection2 == 3) {
                int mode2 = View.MeasureSpec.getMode(i11);
                i14 = View.MeasureSpec.getSize(i11);
                if (mode2 != 1073741824) {
                    i14 = this.mFlexContainer.getLargestMainSize();
                }
                i15 = this.mFlexContainer.getPaddingTop();
                i13 = this.mFlexContainer.getPaddingBottom();
            } else {
                throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
            }
            int i16 = i15 + i13;
            int i17 = 0;
            int[] iArr = this.mIndexToFlexLine;
            if (iArr != null) {
                i17 = iArr[i12];
            }
            List<FlexLine> flexLinesInternal = this.mFlexContainer.getFlexLinesInternal();
            int size2 = flexLinesInternal.size();
            for (int i18 = i17; i18 < size2; i18++) {
                FlexLine flexLine = flexLinesInternal.get(i18);
                int i19 = flexLine.mMainSize;
                if (i19 < i14 && flexLine.mAnyItemsHaveFlexGrow) {
                    expandFlexItems(i10, i11, flexLine, i14, i16, false);
                } else if (i19 > i14 && flexLine.mAnyItemsHaveFlexShrink) {
                    shrinkFlexItems(i10, i11, flexLine, i14, i16, false);
                }
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void stretchViews(int i10) {
        View reorderedFlexItemAt;
        int i11 = i10;
        if (i11 < this.mFlexContainer.getFlexItemCount()) {
            int flexDirection = this.mFlexContainer.getFlexDirection();
            if (this.mFlexContainer.getAlignItems() == 4) {
                int[] iArr = this.mIndexToFlexLine;
                List<FlexLine> flexLinesInternal = this.mFlexContainer.getFlexLinesInternal();
                int size = flexLinesInternal.size();
                for (int i12 = iArr != null ? iArr[i11] : 0; i12 < size; i12++) {
                    FlexLine flexLine = flexLinesInternal.get(i12);
                    int i13 = flexLine.mItemCount;
                    for (int i14 = 0; i14 < i13; i14++) {
                        int i15 = flexLine.mFirstIndex + i14;
                        if (!(i14 >= this.mFlexContainer.getFlexItemCount() || (reorderedFlexItemAt = this.mFlexContainer.getReorderedFlexItemAt(i15)) == null || reorderedFlexItemAt.getVisibility() == 8)) {
                            FlexItem flexItem = (FlexItem) reorderedFlexItemAt.getLayoutParams();
                            if (flexItem.getAlignSelf() == -1 || flexItem.getAlignSelf() == 4) {
                                if (flexDirection == 0 || flexDirection == 1) {
                                    stretchViewVertically(reorderedFlexItemAt, flexLine.mCrossSize, i15);
                                } else if (flexDirection == 2 || flexDirection == 3) {
                                    stretchViewHorizontally(reorderedFlexItemAt, flexLine.mCrossSize, i15);
                                } else {
                                    throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
                                }
                            }
                        }
                    }
                }
                return;
            }
            for (FlexLine next : this.mFlexContainer.getFlexLinesInternal()) {
                Iterator<Integer> it = next.mIndicesAlignSelfStretch.iterator();
                while (true) {
                    if (it.hasNext()) {
                        Integer next2 = it.next();
                        View reorderedFlexItemAt2 = this.mFlexContainer.getReorderedFlexItemAt(next2.intValue());
                        if (flexDirection == 0 || flexDirection == 1) {
                            stretchViewVertically(reorderedFlexItemAt2, next.mCrossSize, next2.intValue());
                        } else if (flexDirection == 2 || flexDirection == 3) {
                            stretchViewHorizontally(reorderedFlexItemAt2, next.mCrossSize, next2.intValue());
                        } else {
                            throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
                        }
                    }
                }
            }
        }
    }

    /* access modifiers changed from: package-private */
    public int[] createReorderedIndices(SparseIntArray sparseIntArray) {
        int flexItemCount = this.mFlexContainer.getFlexItemCount();
        return sortOrdersIntoReorderedIndices(flexItemCount, createOrders(flexItemCount), sparseIntArray);
    }
}
