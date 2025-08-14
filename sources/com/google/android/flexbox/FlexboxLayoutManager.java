package com.google.android.flexbox;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.m;
import androidx.recyclerview.widget.r;
import com.google.android.flexbox.FlexboxHelper;
import java.util.ArrayList;
import java.util.List;

public class FlexboxLayoutManager extends RecyclerView.p implements FlexContainer, RecyclerView.a0.b {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final boolean DEBUG = false;
    private static final String TAG = "FlexboxLayoutManager";
    private static final Rect TEMP_RECT = new Rect();
    private int mAlignItems;
    private AnchorInfo mAnchorInfo;
    private final Context mContext;
    private int mDirtyPosition;
    /* access modifiers changed from: private */
    public int mFlexDirection;
    /* access modifiers changed from: private */
    public List<FlexLine> mFlexLines;
    private FlexboxHelper.FlexLinesResult mFlexLinesResult;
    /* access modifiers changed from: private */
    public int mFlexWrap;
    /* access modifiers changed from: private */
    public final FlexboxHelper mFlexboxHelper;
    private boolean mFromBottomToTop;
    /* access modifiers changed from: private */
    public boolean mIsRtl;
    private int mJustifyContent;
    private int mLastHeight;
    private int mLastWidth;
    private LayoutState mLayoutState;
    private int mMaxLine;
    /* access modifiers changed from: private */
    public r mOrientationHelper;
    private View mParent;
    private SavedState mPendingSavedState;
    private int mPendingScrollPosition;
    private int mPendingScrollPositionOffset;
    private boolean mRecycleChildrenOnDetach;
    private RecyclerView.w mRecycler;
    private RecyclerView.b0 mState;
    /* access modifiers changed from: private */
    public r mSubOrientationHelper;
    private SparseArray<View> mViewCache;

    private class AnchorInfo {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        /* access modifiers changed from: private */
        public boolean mAssignedFromSavedState;
        /* access modifiers changed from: private */
        public int mCoordinate;
        /* access modifiers changed from: private */
        public int mFlexLinePosition;
        /* access modifiers changed from: private */
        public boolean mLayoutFromEnd;
        /* access modifiers changed from: private */
        public int mPerpendicularCoordinate;
        /* access modifiers changed from: private */
        public int mPosition;
        /* access modifiers changed from: private */
        public boolean mValid;

        private AnchorInfo() {
            this.mPerpendicularCoordinate = 0;
        }

        static /* synthetic */ int access$2412(AnchorInfo anchorInfo, int i10) {
            int i11 = anchorInfo.mPerpendicularCoordinate + i10;
            anchorInfo.mPerpendicularCoordinate = i11;
            return i11;
        }

        /* access modifiers changed from: private */
        public void assignCoordinateFromPadding() {
            int i10;
            int i11;
            if (FlexboxLayoutManager.this.isMainAxisDirectionHorizontal() || !FlexboxLayoutManager.this.mIsRtl) {
                if (this.mLayoutFromEnd) {
                    i10 = FlexboxLayoutManager.this.mOrientationHelper.i();
                } else {
                    i10 = FlexboxLayoutManager.this.mOrientationHelper.m();
                }
                this.mCoordinate = i10;
                return;
            }
            if (this.mLayoutFromEnd) {
                i11 = FlexboxLayoutManager.this.mOrientationHelper.i();
            } else {
                i11 = FlexboxLayoutManager.this.getWidth() - FlexboxLayoutManager.this.mOrientationHelper.m();
            }
            this.mCoordinate = i11;
        }

        /* access modifiers changed from: private */
        public void assignFromView(View view) {
            r rVar;
            if (FlexboxLayoutManager.this.mFlexWrap == 0) {
                rVar = FlexboxLayoutManager.this.mSubOrientationHelper;
            } else {
                rVar = FlexboxLayoutManager.this.mOrientationHelper;
            }
            if (FlexboxLayoutManager.this.isMainAxisDirectionHorizontal() || !FlexboxLayoutManager.this.mIsRtl) {
                if (this.mLayoutFromEnd) {
                    this.mCoordinate = rVar.d(view) + rVar.o();
                } else {
                    this.mCoordinate = rVar.g(view);
                }
            } else if (this.mLayoutFromEnd) {
                this.mCoordinate = rVar.g(view) + rVar.o();
            } else {
                this.mCoordinate = rVar.d(view);
            }
            this.mPosition = FlexboxLayoutManager.this.getPosition(view);
            int i10 = 0;
            this.mAssignedFromSavedState = false;
            int[] iArr = FlexboxLayoutManager.this.mFlexboxHelper.mIndexToFlexLine;
            int i11 = this.mPosition;
            if (i11 == -1) {
                i11 = 0;
            }
            int i12 = iArr[i11];
            if (i12 != -1) {
                i10 = i12;
            }
            this.mFlexLinePosition = i10;
            if (FlexboxLayoutManager.this.mFlexLines.size() > this.mFlexLinePosition) {
                this.mPosition = ((FlexLine) FlexboxLayoutManager.this.mFlexLines.get(this.mFlexLinePosition)).mFirstIndex;
            }
        }

        /* access modifiers changed from: private */
        public void reset() {
            this.mPosition = -1;
            this.mFlexLinePosition = -1;
            this.mCoordinate = Integer.MIN_VALUE;
            boolean z10 = false;
            this.mValid = false;
            this.mAssignedFromSavedState = false;
            if (FlexboxLayoutManager.this.isMainAxisDirectionHorizontal()) {
                if (FlexboxLayoutManager.this.mFlexWrap == 0) {
                    if (FlexboxLayoutManager.this.mFlexDirection == 1) {
                        z10 = true;
                    }
                    this.mLayoutFromEnd = z10;
                    return;
                }
                if (FlexboxLayoutManager.this.mFlexWrap == 2) {
                    z10 = true;
                }
                this.mLayoutFromEnd = z10;
            } else if (FlexboxLayoutManager.this.mFlexWrap == 0) {
                if (FlexboxLayoutManager.this.mFlexDirection == 3) {
                    z10 = true;
                }
                this.mLayoutFromEnd = z10;
            } else {
                if (FlexboxLayoutManager.this.mFlexWrap == 2) {
                    z10 = true;
                }
                this.mLayoutFromEnd = z10;
            }
        }

        @NonNull
        public String toString() {
            return "AnchorInfo{mPosition=" + this.mPosition + ", mFlexLinePosition=" + this.mFlexLinePosition + ", mCoordinate=" + this.mCoordinate + ", mPerpendicularCoordinate=" + this.mPerpendicularCoordinate + ", mLayoutFromEnd=" + this.mLayoutFromEnd + ", mValid=" + this.mValid + ", mAssignedFromSavedState=" + this.mAssignedFromSavedState + '}';
        }
    }

    private static class LayoutState {
        private static final int ITEM_DIRECTION_TAIL = 1;
        private static final int LAYOUT_END = 1;
        private static final int LAYOUT_START = -1;
        private static final int SCROLLING_OFFSET_NaN = Integer.MIN_VALUE;
        /* access modifiers changed from: private */
        public int mAvailable;
        /* access modifiers changed from: private */
        public int mFlexLinePosition;
        /* access modifiers changed from: private */
        public boolean mInfinite;
        /* access modifiers changed from: private */
        public int mItemDirection;
        /* access modifiers changed from: private */
        public int mLastScrollDelta;
        /* access modifiers changed from: private */
        public int mLayoutDirection;
        /* access modifiers changed from: private */
        public int mOffset;
        /* access modifiers changed from: private */
        public int mPosition;
        /* access modifiers changed from: private */
        public int mScrollingOffset;
        /* access modifiers changed from: private */
        public boolean mShouldRecycle;

        private LayoutState() {
            this.mItemDirection = 1;
            this.mLayoutDirection = 1;
        }

        static /* synthetic */ int access$1012(LayoutState layoutState, int i10) {
            int i11 = layoutState.mOffset + i10;
            layoutState.mOffset = i11;
            return i11;
        }

        static /* synthetic */ int access$1020(LayoutState layoutState, int i10) {
            int i11 = layoutState.mOffset - i10;
            layoutState.mOffset = i11;
            return i11;
        }

        static /* synthetic */ int access$1220(LayoutState layoutState, int i10) {
            int i11 = layoutState.mAvailable - i10;
            layoutState.mAvailable = i11;
            return i11;
        }

        static /* synthetic */ int access$1508(LayoutState layoutState) {
            int i10 = layoutState.mFlexLinePosition;
            layoutState.mFlexLinePosition = i10 + 1;
            return i10;
        }

        static /* synthetic */ int access$1510(LayoutState layoutState) {
            int i10 = layoutState.mFlexLinePosition;
            layoutState.mFlexLinePosition = i10 - 1;
            return i10;
        }

        static /* synthetic */ int access$1512(LayoutState layoutState, int i10) {
            int i11 = layoutState.mFlexLinePosition + i10;
            layoutState.mFlexLinePosition = i11;
            return i11;
        }

        static /* synthetic */ int access$2012(LayoutState layoutState, int i10) {
            int i11 = layoutState.mScrollingOffset + i10;
            layoutState.mScrollingOffset = i11;
            return i11;
        }

        static /* synthetic */ int access$2212(LayoutState layoutState, int i10) {
            int i11 = layoutState.mPosition + i10;
            layoutState.mPosition = i11;
            return i11;
        }

        static /* synthetic */ int access$2220(LayoutState layoutState, int i10) {
            int i11 = layoutState.mPosition - i10;
            layoutState.mPosition = i11;
            return i11;
        }

        /* access modifiers changed from: private */
        public boolean hasMore(RecyclerView.b0 b0Var, List<FlexLine> list) {
            int i10;
            int i11 = this.mPosition;
            if (i11 < 0 || i11 >= b0Var.b() || (i10 = this.mFlexLinePosition) < 0 || i10 >= list.size()) {
                return false;
            }
            return true;
        }

        @NonNull
        public String toString() {
            return "LayoutState{mAvailable=" + this.mAvailable + ", mFlexLinePosition=" + this.mFlexLinePosition + ", mPosition=" + this.mPosition + ", mOffset=" + this.mOffset + ", mScrollingOffset=" + this.mScrollingOffset + ", mLastScrollDelta=" + this.mLastScrollDelta + ", mItemDirection=" + this.mItemDirection + ", mLayoutDirection=" + this.mLayoutDirection + '}';
        }
    }

    public FlexboxLayoutManager(Context context) {
        this(context, 0, 1);
    }

    private boolean canViewBeRecycledFromEnd(View view, int i10) {
        if (isMainAxisDirectionHorizontal() || !this.mIsRtl) {
            if (this.mOrientationHelper.g(view) >= this.mOrientationHelper.h() - i10) {
                return true;
            }
            return false;
        } else if (this.mOrientationHelper.d(view) <= i10) {
            return true;
        } else {
            return false;
        }
    }

    private boolean canViewBeRecycledFromStart(View view, int i10) {
        if (isMainAxisDirectionHorizontal() || !this.mIsRtl) {
            if (this.mOrientationHelper.d(view) <= i10) {
                return true;
            }
            return false;
        } else if (this.mOrientationHelper.h() - this.mOrientationHelper.g(view) <= i10) {
            return true;
        } else {
            return false;
        }
    }

    private void clearFlexLines() {
        this.mFlexLines.clear();
        this.mAnchorInfo.reset();
        int unused = this.mAnchorInfo.mPerpendicularCoordinate = 0;
    }

    private int computeScrollExtent(RecyclerView.b0 b0Var) {
        if (getChildCount() == 0) {
            return 0;
        }
        int b10 = b0Var.b();
        ensureOrientationHelper();
        View findFirstReferenceChild = findFirstReferenceChild(b10);
        View findLastReferenceChild = findLastReferenceChild(b10);
        if (b0Var.b() == 0 || findFirstReferenceChild == null || findLastReferenceChild == null) {
            return 0;
        }
        return Math.min(this.mOrientationHelper.n(), this.mOrientationHelper.d(findLastReferenceChild) - this.mOrientationHelper.g(findFirstReferenceChild));
    }

    private int computeScrollOffset(RecyclerView.b0 b0Var) {
        if (getChildCount() == 0) {
            return 0;
        }
        int b10 = b0Var.b();
        View findFirstReferenceChild = findFirstReferenceChild(b10);
        View findLastReferenceChild = findLastReferenceChild(b10);
        if (!(b0Var.b() == 0 || findFirstReferenceChild == null || findLastReferenceChild == null)) {
            int position = getPosition(findFirstReferenceChild);
            int position2 = getPosition(findLastReferenceChild);
            int abs = Math.abs(this.mOrientationHelper.d(findLastReferenceChild) - this.mOrientationHelper.g(findFirstReferenceChild));
            int[] iArr = this.mFlexboxHelper.mIndexToFlexLine;
            int i10 = iArr[position];
            if (!(i10 == 0 || i10 == -1)) {
                return Math.round((((float) i10) * (((float) abs) / ((float) ((iArr[position2] - i10) + 1)))) + ((float) (this.mOrientationHelper.m() - this.mOrientationHelper.g(findFirstReferenceChild))));
            }
        }
        return 0;
    }

    private int computeScrollRange(RecyclerView.b0 b0Var) {
        if (getChildCount() == 0) {
            return 0;
        }
        int b10 = b0Var.b();
        View findFirstReferenceChild = findFirstReferenceChild(b10);
        View findLastReferenceChild = findLastReferenceChild(b10);
        if (b0Var.b() == 0 || findFirstReferenceChild == null || findLastReferenceChild == null) {
            return 0;
        }
        int findFirstVisibleItemPosition = findFirstVisibleItemPosition();
        return (int) ((((float) Math.abs(this.mOrientationHelper.d(findLastReferenceChild) - this.mOrientationHelper.g(findFirstReferenceChild))) / ((float) ((findLastVisibleItemPosition() - findFirstVisibleItemPosition) + 1))) * ((float) b0Var.b()));
    }

    private void ensureLayoutState() {
        if (this.mLayoutState == null) {
            this.mLayoutState = new LayoutState();
        }
    }

    private void ensureOrientationHelper() {
        if (this.mOrientationHelper == null) {
            if (isMainAxisDirectionHorizontal()) {
                if (this.mFlexWrap == 0) {
                    this.mOrientationHelper = r.a(this);
                    this.mSubOrientationHelper = r.c(this);
                    return;
                }
                this.mOrientationHelper = r.c(this);
                this.mSubOrientationHelper = r.a(this);
            } else if (this.mFlexWrap == 0) {
                this.mOrientationHelper = r.c(this);
                this.mSubOrientationHelper = r.a(this);
            } else {
                this.mOrientationHelper = r.a(this);
                this.mSubOrientationHelper = r.c(this);
            }
        }
    }

    private int fill(RecyclerView.w wVar, RecyclerView.b0 b0Var, LayoutState layoutState) {
        if (layoutState.mScrollingOffset != Integer.MIN_VALUE) {
            if (layoutState.mAvailable < 0) {
                LayoutState.access$2012(layoutState, layoutState.mAvailable);
            }
            recycleByLayoutState(wVar, layoutState);
        }
        int access$1200 = layoutState.mAvailable;
        int access$12002 = layoutState.mAvailable;
        int i10 = 0;
        boolean isMainAxisDirectionHorizontal = isMainAxisDirectionHorizontal();
        while (true) {
            if ((access$12002 > 0 || this.mLayoutState.mInfinite) && layoutState.hasMore(b0Var, this.mFlexLines)) {
                FlexLine flexLine = this.mFlexLines.get(layoutState.mFlexLinePosition);
                int unused = layoutState.mPosition = flexLine.mFirstIndex;
                i10 += layoutFlexLine(flexLine, layoutState);
                if (isMainAxisDirectionHorizontal || !this.mIsRtl) {
                    LayoutState.access$1012(layoutState, flexLine.getCrossSize() * layoutState.mLayoutDirection);
                } else {
                    LayoutState.access$1020(layoutState, flexLine.getCrossSize() * layoutState.mLayoutDirection);
                }
                access$12002 -= flexLine.getCrossSize();
            }
        }
        LayoutState.access$1220(layoutState, i10);
        if (layoutState.mScrollingOffset != Integer.MIN_VALUE) {
            LayoutState.access$2012(layoutState, i10);
            if (layoutState.mAvailable < 0) {
                LayoutState.access$2012(layoutState, layoutState.mAvailable);
            }
            recycleByLayoutState(wVar, layoutState);
        }
        return access$1200 - layoutState.mAvailable;
    }

    private View findFirstReferenceChild(int i10) {
        int i11;
        View findReferenceChild = findReferenceChild(0, getChildCount(), i10);
        if (findReferenceChild == null || (i11 = this.mFlexboxHelper.mIndexToFlexLine[getPosition(findReferenceChild)]) == -1) {
            return null;
        }
        return findFirstReferenceViewInLine(findReferenceChild, this.mFlexLines.get(i11));
    }

    private View findFirstReferenceViewInLine(View view, FlexLine flexLine) {
        boolean isMainAxisDirectionHorizontal = isMainAxisDirectionHorizontal();
        int i10 = flexLine.mItemCount;
        for (int i11 = 1; i11 < i10; i11++) {
            View childAt = getChildAt(i11);
            if (!(childAt == null || childAt.getVisibility() == 8)) {
                if (!this.mIsRtl || isMainAxisDirectionHorizontal) {
                    if (this.mOrientationHelper.g(view) <= this.mOrientationHelper.g(childAt)) {
                    }
                } else if (this.mOrientationHelper.d(view) >= this.mOrientationHelper.d(childAt)) {
                }
                view = childAt;
            }
        }
        return view;
    }

    private View findLastReferenceChild(int i10) {
        View findReferenceChild = findReferenceChild(getChildCount() - 1, -1, i10);
        if (findReferenceChild == null) {
            return null;
        }
        return findLastReferenceViewInLine(findReferenceChild, this.mFlexLines.get(this.mFlexboxHelper.mIndexToFlexLine[getPosition(findReferenceChild)]));
    }

    private View findLastReferenceViewInLine(View view, FlexLine flexLine) {
        boolean isMainAxisDirectionHorizontal = isMainAxisDirectionHorizontal();
        int childCount = (getChildCount() - flexLine.mItemCount) - 1;
        for (int childCount2 = getChildCount() - 2; childCount2 > childCount; childCount2--) {
            View childAt = getChildAt(childCount2);
            if (!(childAt == null || childAt.getVisibility() == 8)) {
                if (!this.mIsRtl || isMainAxisDirectionHorizontal) {
                    if (this.mOrientationHelper.d(view) >= this.mOrientationHelper.d(childAt)) {
                    }
                } else if (this.mOrientationHelper.g(view) <= this.mOrientationHelper.g(childAt)) {
                }
                view = childAt;
            }
        }
        return view;
    }

    private View findOneVisibleChild(int i10, int i11, boolean z10) {
        int i12;
        if (i11 > i10) {
            i12 = 1;
        } else {
            i12 = -1;
        }
        while (i10 != i11) {
            View childAt = getChildAt(i10);
            if (isViewVisible(childAt, z10)) {
                return childAt;
            }
            i10 += i12;
        }
        return null;
    }

    private View findReferenceChild(int i10, int i11, int i12) {
        int i13;
        int position;
        ensureOrientationHelper();
        ensureLayoutState();
        int m10 = this.mOrientationHelper.m();
        int i14 = this.mOrientationHelper.i();
        if (i11 > i10) {
            i13 = 1;
        } else {
            i13 = -1;
        }
        View view = null;
        View view2 = null;
        while (i10 != i11) {
            View childAt = getChildAt(i10);
            if (childAt != null && (position = getPosition(childAt)) >= 0 && position < i12) {
                if (((RecyclerView.q) childAt.getLayoutParams()).isItemRemoved()) {
                    if (view2 == null) {
                        view2 = childAt;
                    }
                } else if (this.mOrientationHelper.g(childAt) >= m10 && this.mOrientationHelper.d(childAt) <= i14) {
                    return childAt;
                } else {
                    if (view == null) {
                        view = childAt;
                    }
                }
            }
            i10 += i13;
        }
        if (view != null) {
            return view;
        }
        return view2;
    }

    private int fixLayoutEndGap(int i10, RecyclerView.w wVar, RecyclerView.b0 b0Var, boolean z10) {
        boolean z11;
        int i11;
        int i12;
        if (isMainAxisDirectionHorizontal() || !this.mIsRtl) {
            z11 = false;
        } else {
            z11 = true;
        }
        if (z11) {
            int m10 = i10 - this.mOrientationHelper.m();
            if (m10 <= 0) {
                return 0;
            }
            i11 = handleScrollingMainOrientation(m10, wVar, b0Var);
        } else {
            int i13 = this.mOrientationHelper.i() - i10;
            if (i13 <= 0) {
                return 0;
            }
            i11 = -handleScrollingMainOrientation(-i13, wVar, b0Var);
        }
        int i14 = i10 + i11;
        if (!z10 || (i12 = this.mOrientationHelper.i() - i14) <= 0) {
            return i11;
        }
        this.mOrientationHelper.r(i12);
        return i12 + i11;
    }

    private int fixLayoutStartGap(int i10, RecyclerView.w wVar, RecyclerView.b0 b0Var, boolean z10) {
        int i11;
        int m10;
        if (isMainAxisDirectionHorizontal() || !this.mIsRtl) {
            int m11 = i10 - this.mOrientationHelper.m();
            if (m11 <= 0) {
                return 0;
            }
            i11 = -handleScrollingMainOrientation(m11, wVar, b0Var);
        } else {
            int i12 = this.mOrientationHelper.i() - i10;
            if (i12 <= 0) {
                return 0;
            }
            i11 = handleScrollingMainOrientation(-i12, wVar, b0Var);
        }
        int i13 = i10 + i11;
        if (!z10 || (m10 = i13 - this.mOrientationHelper.m()) <= 0) {
            return i11;
        }
        this.mOrientationHelper.r(-m10);
        return i11 - m10;
    }

    private int getChildBottom(View view) {
        return getDecoratedBottom(view) + ((RecyclerView.q) view.getLayoutParams()).bottomMargin;
    }

    private View getChildClosestToStart() {
        return getChildAt(0);
    }

    private int getChildLeft(View view) {
        return getDecoratedLeft(view) - ((RecyclerView.q) view.getLayoutParams()).leftMargin;
    }

    private int getChildRight(View view) {
        return getDecoratedRight(view) + ((RecyclerView.q) view.getLayoutParams()).rightMargin;
    }

    private int getChildTop(View view) {
        return getDecoratedTop(view) - ((RecyclerView.q) view.getLayoutParams()).topMargin;
    }

    private int handleScrollingMainOrientation(int i10, RecyclerView.w wVar, RecyclerView.b0 b0Var) {
        boolean z10;
        if (getChildCount() == 0 || i10 == 0) {
            return 0;
        }
        ensureOrientationHelper();
        int i11 = 1;
        boolean unused = this.mLayoutState.mShouldRecycle = true;
        if (isMainAxisDirectionHorizontal() || !this.mIsRtl) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!z10 ? i10 <= 0 : i10 >= 0) {
            i11 = -1;
        }
        int abs = Math.abs(i10);
        updateLayoutState(i11, abs);
        int access$2000 = this.mLayoutState.mScrollingOffset + fill(wVar, b0Var, this.mLayoutState);
        if (access$2000 < 0) {
            return 0;
        }
        if (z10) {
            if (abs > access$2000) {
                i10 = (-i11) * access$2000;
            }
        } else if (abs > access$2000) {
            i10 = i11 * access$2000;
        }
        this.mOrientationHelper.r(-i10);
        int unused2 = this.mLayoutState.mLastScrollDelta = i10;
        return i10;
    }

    private int handleScrollingSubOrientation(int i10) {
        int i11;
        int i12;
        int access$2400;
        boolean z10 = false;
        if (getChildCount() == 0 || i10 == 0) {
            return 0;
        }
        ensureOrientationHelper();
        boolean isMainAxisDirectionHorizontal = isMainAxisDirectionHorizontal();
        View view = this.mParent;
        if (isMainAxisDirectionHorizontal) {
            i11 = view.getWidth();
        } else {
            i11 = view.getHeight();
        }
        if (isMainAxisDirectionHorizontal) {
            i12 = getWidth();
        } else {
            i12 = getHeight();
        }
        if (getLayoutDirection() == 1) {
            z10 = true;
        }
        if (z10) {
            int abs = Math.abs(i10);
            if (i10 < 0) {
                access$2400 = Math.min((i12 + this.mAnchorInfo.mPerpendicularCoordinate) - i11, abs);
            } else if (this.mAnchorInfo.mPerpendicularCoordinate + i10 <= 0) {
                return i10;
            } else {
                access$2400 = this.mAnchorInfo.mPerpendicularCoordinate;
            }
        } else if (i10 > 0) {
            return Math.min((i12 - this.mAnchorInfo.mPerpendicularCoordinate) - i11, i10);
        } else {
            if (this.mAnchorInfo.mPerpendicularCoordinate + i10 >= 0) {
                return i10;
            }
            access$2400 = this.mAnchorInfo.mPerpendicularCoordinate;
        }
        return -access$2400;
    }

    private static boolean isMeasurementUpToDate(int i10, int i11, int i12) {
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        if (i12 > 0 && i10 != i12) {
            return false;
        }
        if (mode != Integer.MIN_VALUE) {
            if (mode == 0) {
                return true;
            }
            if (mode == 1073741824 && size == i10) {
                return true;
            }
            return false;
        } else if (size >= i10) {
            return true;
        } else {
            return false;
        }
    }

    private boolean isViewVisible(View view, boolean z10) {
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int width = getWidth() - getPaddingRight();
        int height = getHeight() - getPaddingBottom();
        int childLeft = getChildLeft(view);
        int childTop = getChildTop(view);
        int childRight = getChildRight(view);
        int childBottom = getChildBottom(view);
        if (paddingLeft > childLeft || width < childRight) {
            z11 = false;
        } else {
            z11 = true;
        }
        if (childLeft >= width || childRight >= paddingLeft) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (paddingTop > childTop || height < childBottom) {
            z13 = false;
        } else {
            z13 = true;
        }
        if (childTop >= height || childBottom >= paddingTop) {
            z14 = true;
        } else {
            z14 = false;
        }
        if (z10) {
            if (!z11 || !z13) {
                return false;
            }
            return true;
        } else if (!z12 || !z14) {
            return false;
        } else {
            return true;
        }
    }

    private int layoutFlexLine(FlexLine flexLine, LayoutState layoutState) {
        if (isMainAxisDirectionHorizontal()) {
            return layoutFlexLineMainAxisHorizontal(flexLine, layoutState);
        }
        return layoutFlexLineMainAxisVertical(flexLine, layoutState);
    }

    /* JADX WARNING: Removed duplicated region for block: B:38:0x00ce  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private int layoutFlexLineMainAxisHorizontal(com.google.android.flexbox.FlexLine r22, com.google.android.flexbox.FlexboxLayoutManager.LayoutState r23) {
        /*
            r21 = this;
            r0 = r21
            r8 = r22
            int r1 = r21.getPaddingLeft()
            int r2 = r21.getPaddingRight()
            int r3 = r21.getWidth()
            int r4 = r23.mOffset
            int r5 = r23.mLayoutDirection
            r6 = -1
            if (r5 != r6) goto L_0x001e
            int r5 = r8.mCrossSize
            int r4 = r4 - r5
        L_0x001e:
            r9 = r4
            int r10 = r23.mPosition
            int r4 = r0.mJustifyContent
            r5 = 0
            r11 = 1
            if (r4 == 0) goto L_0x00ac
            if (r4 == r11) goto L_0x009e
            r6 = 2
            r7 = 1073741824(0x40000000, float:2.0)
            if (r4 == r6) goto L_0x008e
            r6 = 3
            if (r4 == r6) goto L_0x007b
            r6 = 4
            if (r4 == r6) goto L_0x0066
            r6 = 5
            if (r4 != r6) goto L_0x004d
            int r4 = r8.mItemCount
            if (r4 == 0) goto L_0x0046
            int r6 = r8.mMainSize
            int r6 = r3 - r6
            float r6 = (float) r6
            int r4 = r4 + r11
            float r4 = (float) r4
            float r6 = r6 / r4
            goto L_0x0047
        L_0x0046:
            r6 = 0
        L_0x0047:
            float r1 = (float) r1
            float r1 = r1 + r6
            int r3 = r3 - r2
            float r2 = (float) r3
            float r2 = r2 - r6
            goto L_0x00b0
        L_0x004d:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Invalid justifyContent is set: "
            r2.append(r3)
            int r3 = r0.mJustifyContent
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L_0x0066:
            int r4 = r8.mItemCount
            if (r4 == 0) goto L_0x0072
            int r6 = r8.mMainSize
            int r6 = r3 - r6
            float r6 = (float) r6
            float r4 = (float) r4
            float r6 = r6 / r4
            goto L_0x0073
        L_0x0072:
            r6 = 0
        L_0x0073:
            float r1 = (float) r1
            float r4 = r6 / r7
            float r1 = r1 + r4
            int r3 = r3 - r2
            float r2 = (float) r3
            float r2 = r2 - r4
            goto L_0x00b0
        L_0x007b:
            float r1 = (float) r1
            int r4 = r8.mItemCount
            if (r4 == r11) goto L_0x0083
            int r4 = r4 - r11
            float r4 = (float) r4
            goto L_0x0085
        L_0x0083:
            r4 = 1065353216(0x3f800000, float:1.0)
        L_0x0085:
            int r6 = r8.mMainSize
            int r6 = r3 - r6
            float r6 = (float) r6
            float r6 = r6 / r4
            int r3 = r3 - r2
            float r2 = (float) r3
            goto L_0x00b0
        L_0x008e:
            float r1 = (float) r1
            int r4 = r8.mMainSize
            int r6 = r3 - r4
            float r6 = (float) r6
            float r6 = r6 / r7
            float r1 = r1 + r6
            int r2 = r3 - r2
            float r2 = (float) r2
            int r3 = r3 - r4
            float r3 = (float) r3
            float r3 = r3 / r7
            float r2 = r2 - r3
            goto L_0x00af
        L_0x009e:
            int r4 = r8.mMainSize
            int r3 = r3 - r4
            int r3 = r3 + r2
            float r2 = (float) r3
            int r4 = r4 - r1
            float r1 = (float) r4
            r6 = 0
            r20 = r2
            r2 = r1
            r1 = r20
            goto L_0x00b0
        L_0x00ac:
            float r1 = (float) r1
            int r3 = r3 - r2
            float r2 = (float) r3
        L_0x00af:
            r6 = 0
        L_0x00b0:
            com.google.android.flexbox.FlexboxLayoutManager$AnchorInfo r3 = r0.mAnchorInfo
            int r3 = r3.mPerpendicularCoordinate
            float r3 = (float) r3
            float r1 = r1 - r3
            com.google.android.flexbox.FlexboxLayoutManager$AnchorInfo r3 = r0.mAnchorInfo
            int r3 = r3.mPerpendicularCoordinate
            float r3 = (float) r3
            float r2 = r2 - r3
            float r12 = java.lang.Math.max(r6, r5)
            r3 = 0
            int r13 = r22.getItemCount()
            r14 = r10
        L_0x00ca:
            int r4 = r10 + r13
            if (r14 >= r4) goto L_0x0197
            android.view.View r15 = r0.getFlexItemAt(r14)
            if (r15 != 0) goto L_0x00d6
            goto L_0x0192
        L_0x00d6:
            int r4 = r23.mLayoutDirection
            if (r4 != r11) goto L_0x00e5
            android.graphics.Rect r4 = TEMP_RECT
            r0.calculateItemDecorationsForChild(r15, r4)
            r0.addView(r15)
            goto L_0x00ef
        L_0x00e5:
            android.graphics.Rect r4 = TEMP_RECT
            r0.calculateItemDecorationsForChild(r15, r4)
            r0.addView(r15, r3)
            int r3 = r3 + 1
        L_0x00ef:
            r16 = r3
            com.google.android.flexbox.FlexboxHelper r3 = r0.mFlexboxHelper
            long[] r4 = r3.mMeasureSpecCache
            r5 = r4[r14]
            int r3 = r3.extractLowerInt(r5)
            com.google.android.flexbox.FlexboxHelper r4 = r0.mFlexboxHelper
            int r4 = r4.extractHigherInt(r5)
            android.view.ViewGroup$LayoutParams r5 = r15.getLayoutParams()
            r7 = r5
            com.google.android.flexbox.FlexboxLayoutManager$LayoutParams r7 = (com.google.android.flexbox.FlexboxLayoutManager.LayoutParams) r7
            boolean r5 = r0.shouldMeasureChild(r15, r3, r4, r7)
            if (r5 == 0) goto L_0x0111
            r15.measure(r3, r4)
        L_0x0111:
            int r3 = r7.leftMargin
            int r4 = r0.getLeftDecorationWidth(r15)
            int r3 = r3 + r4
            float r3 = (float) r3
            float r17 = r1 + r3
            int r1 = r7.rightMargin
            int r3 = r0.getRightDecorationWidth(r15)
            int r1 = r1 + r3
            float r1 = (float) r1
            float r18 = r2 - r1
            int r1 = r0.getTopDecorationHeight(r15)
            int r5 = r9 + r1
            boolean r1 = r0.mIsRtl
            if (r1 == 0) goto L_0x014f
            com.google.android.flexbox.FlexboxHelper r1 = r0.mFlexboxHelper
            int r2 = java.lang.Math.round(r18)
            int r3 = r15.getMeasuredWidth()
            int r4 = r2 - r3
            int r6 = java.lang.Math.round(r18)
            int r2 = r15.getMeasuredHeight()
            int r19 = r5 + r2
            r2 = r15
            r3 = r22
            r11 = r7
            r7 = r19
            r1.layoutSingleChildHorizontal(r2, r3, r4, r5, r6, r7)
            goto L_0x016c
        L_0x014f:
            r11 = r7
            com.google.android.flexbox.FlexboxHelper r1 = r0.mFlexboxHelper
            int r4 = java.lang.Math.round(r17)
            int r2 = java.lang.Math.round(r17)
            int r3 = r15.getMeasuredWidth()
            int r6 = r2 + r3
            int r2 = r15.getMeasuredHeight()
            int r7 = r5 + r2
            r2 = r15
            r3 = r22
            r1.layoutSingleChildHorizontal(r2, r3, r4, r5, r6, r7)
        L_0x016c:
            int r1 = r15.getMeasuredWidth()
            int r2 = r11.rightMargin
            int r1 = r1 + r2
            int r2 = r0.getRightDecorationWidth(r15)
            int r1 = r1 + r2
            float r1 = (float) r1
            float r1 = r1 + r12
            float r17 = r17 + r1
            int r1 = r15.getMeasuredWidth()
            int r2 = r11.leftMargin
            int r1 = r1 + r2
            int r2 = r0.getLeftDecorationWidth(r15)
            int r1 = r1 + r2
            float r1 = (float) r1
            float r1 = r1 + r12
            float r18 = r18 - r1
            r3 = r16
            r1 = r17
            r2 = r18
        L_0x0192:
            int r14 = r14 + 1
            r11 = 1
            goto L_0x00ca
        L_0x0197:
            com.google.android.flexbox.FlexboxLayoutManager$LayoutState r1 = r0.mLayoutState
            int r1 = r1.mLayoutDirection
            r2 = r23
            com.google.android.flexbox.FlexboxLayoutManager.LayoutState.access$1512(r2, r1)
            int r1 = r22.getCrossSize()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayoutManager.layoutFlexLineMainAxisHorizontal(com.google.android.flexbox.FlexLine, com.google.android.flexbox.FlexboxLayoutManager$LayoutState):int");
    }

    /* JADX WARNING: Removed duplicated region for block: B:38:0x00d4  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private int layoutFlexLineMainAxisVertical(com.google.android.flexbox.FlexLine r26, com.google.android.flexbox.FlexboxLayoutManager.LayoutState r27) {
        /*
            r25 = this;
            r0 = r25
            r9 = r26
            int r1 = r25.getPaddingTop()
            int r2 = r25.getPaddingBottom()
            int r3 = r25.getHeight()
            int r4 = r27.mOffset
            int r5 = r27.mOffset
            int r6 = r27.mLayoutDirection
            r7 = -1
            if (r6 != r7) goto L_0x0023
            int r6 = r9.mCrossSize
            int r4 = r4 - r6
            int r5 = r5 + r6
        L_0x0023:
            r10 = r4
            r11 = r5
            int r12 = r27.mPosition
            int r4 = r0.mJustifyContent
            r5 = 0
            r13 = 1
            if (r4 == 0) goto L_0x00b2
            if (r4 == r13) goto L_0x00a4
            r6 = 2
            r7 = 1073741824(0x40000000, float:2.0)
            if (r4 == r6) goto L_0x0094
            r6 = 3
            if (r4 == r6) goto L_0x0081
            r6 = 4
            if (r4 == r6) goto L_0x006c
            r6 = 5
            if (r4 != r6) goto L_0x0053
            int r4 = r9.mItemCount
            if (r4 == 0) goto L_0x004c
            int r6 = r9.mMainSize
            int r6 = r3 - r6
            float r6 = (float) r6
            int r4 = r4 + r13
            float r4 = (float) r4
            float r6 = r6 / r4
            goto L_0x004d
        L_0x004c:
            r6 = 0
        L_0x004d:
            float r1 = (float) r1
            float r1 = r1 + r6
            int r3 = r3 - r2
            float r2 = (float) r3
            float r2 = r2 - r6
            goto L_0x00b6
        L_0x0053:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Invalid justifyContent is set: "
            r2.append(r3)
            int r3 = r0.mJustifyContent
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L_0x006c:
            int r4 = r9.mItemCount
            if (r4 == 0) goto L_0x0078
            int r6 = r9.mMainSize
            int r6 = r3 - r6
            float r6 = (float) r6
            float r4 = (float) r4
            float r6 = r6 / r4
            goto L_0x0079
        L_0x0078:
            r6 = 0
        L_0x0079:
            float r1 = (float) r1
            float r4 = r6 / r7
            float r1 = r1 + r4
            int r3 = r3 - r2
            float r2 = (float) r3
            float r2 = r2 - r4
            goto L_0x00b6
        L_0x0081:
            float r1 = (float) r1
            int r4 = r9.mItemCount
            if (r4 == r13) goto L_0x0089
            int r4 = r4 - r13
            float r4 = (float) r4
            goto L_0x008b
        L_0x0089:
            r4 = 1065353216(0x3f800000, float:1.0)
        L_0x008b:
            int r6 = r9.mMainSize
            int r6 = r3 - r6
            float r6 = (float) r6
            float r6 = r6 / r4
            int r3 = r3 - r2
            float r2 = (float) r3
            goto L_0x00b6
        L_0x0094:
            float r1 = (float) r1
            int r4 = r9.mMainSize
            int r6 = r3 - r4
            float r6 = (float) r6
            float r6 = r6 / r7
            float r1 = r1 + r6
            int r2 = r3 - r2
            float r2 = (float) r2
            int r3 = r3 - r4
            float r3 = (float) r3
            float r3 = r3 / r7
            float r2 = r2 - r3
            goto L_0x00b5
        L_0x00a4:
            int r4 = r9.mMainSize
            int r3 = r3 - r4
            int r3 = r3 + r2
            float r2 = (float) r3
            int r4 = r4 - r1
            float r1 = (float) r4
            r6 = 0
            r24 = r2
            r2 = r1
            r1 = r24
            goto L_0x00b6
        L_0x00b2:
            float r1 = (float) r1
            int r3 = r3 - r2
            float r2 = (float) r3
        L_0x00b5:
            r6 = 0
        L_0x00b6:
            com.google.android.flexbox.FlexboxLayoutManager$AnchorInfo r3 = r0.mAnchorInfo
            int r3 = r3.mPerpendicularCoordinate
            float r3 = (float) r3
            float r1 = r1 - r3
            com.google.android.flexbox.FlexboxLayoutManager$AnchorInfo r3 = r0.mAnchorInfo
            int r3 = r3.mPerpendicularCoordinate
            float r3 = (float) r3
            float r2 = r2 - r3
            float r14 = java.lang.Math.max(r6, r5)
            r3 = 0
            int r15 = r26.getItemCount()
            r8 = r12
        L_0x00d0:
            int r4 = r12 + r15
            if (r8 >= r4) goto L_0x020b
            android.view.View r7 = r0.getFlexItemAt(r8)
            if (r7 != 0) goto L_0x00e2
            r23 = r8
            r17 = r14
            r22 = 1
            goto L_0x0204
        L_0x00e2:
            com.google.android.flexbox.FlexboxHelper r4 = r0.mFlexboxHelper
            long[] r5 = r4.mMeasureSpecCache
            r17 = r14
            r13 = r5[r8]
            int r4 = r4.extractLowerInt(r13)
            com.google.android.flexbox.FlexboxHelper r5 = r0.mFlexboxHelper
            int r5 = r5.extractHigherInt(r13)
            android.view.ViewGroup$LayoutParams r6 = r7.getLayoutParams()
            r13 = r6
            com.google.android.flexbox.FlexboxLayoutManager$LayoutParams r13 = (com.google.android.flexbox.FlexboxLayoutManager.LayoutParams) r13
            boolean r6 = r0.shouldMeasureChild(r7, r4, r5, r13)
            if (r6 == 0) goto L_0x0104
            r7.measure(r4, r5)
        L_0x0104:
            int r4 = r13.topMargin
            int r5 = r0.getTopDecorationHeight(r7)
            int r4 = r4 + r5
            float r4 = (float) r4
            float r14 = r1 + r4
            int r1 = r13.rightMargin
            int r4 = r0.getBottomDecorationHeight(r7)
            int r1 = r1 + r4
            float r1 = (float) r1
            float r18 = r2 - r1
            int r1 = r27.mLayoutDirection
            r6 = 1
            if (r1 != r6) goto L_0x0128
            android.graphics.Rect r1 = TEMP_RECT
            r0.calculateItemDecorationsForChild(r7, r1)
            r0.addView(r7)
            goto L_0x0132
        L_0x0128:
            android.graphics.Rect r1 = TEMP_RECT
            r0.calculateItemDecorationsForChild(r7, r1)
            r0.addView(r7, r3)
            int r3 = r3 + 1
        L_0x0132:
            r16 = r3
            int r1 = r0.getLeftDecorationWidth(r7)
            int r5 = r10 + r1
            int r1 = r0.getRightDecorationWidth(r7)
            int r19 = r11 - r1
            boolean r4 = r0.mIsRtl
            if (r4 == 0) goto L_0x0197
            boolean r1 = r0.mFromBottomToTop
            if (r1 == 0) goto L_0x0171
            com.google.android.flexbox.FlexboxHelper r1 = r0.mFlexboxHelper
            int r2 = r7.getMeasuredWidth()
            int r5 = r19 - r2
            int r2 = java.lang.Math.round(r18)
            int r3 = r7.getMeasuredHeight()
            int r20 = r2 - r3
            int r21 = java.lang.Math.round(r18)
            r2 = r7
            r3 = r26
            r22 = 1
            r6 = r20
            r20 = r7
            r7 = r19
            r23 = r8
            r8 = r21
            r1.layoutSingleChildVertical(r2, r3, r4, r5, r6, r7, r8)
            goto L_0x01dc
        L_0x0171:
            r20 = r7
            r23 = r8
            r22 = 1
            com.google.android.flexbox.FlexboxHelper r1 = r0.mFlexboxHelper
            int r2 = r20.getMeasuredWidth()
            int r5 = r19 - r2
            int r6 = java.lang.Math.round(r14)
            int r2 = java.lang.Math.round(r14)
            int r3 = r20.getMeasuredHeight()
            int r8 = r2 + r3
            r2 = r20
            r3 = r26
            r7 = r19
            r1.layoutSingleChildVertical(r2, r3, r4, r5, r6, r7, r8)
            goto L_0x01dc
        L_0x0197:
            r20 = r7
            r23 = r8
            r22 = 1
            boolean r1 = r0.mFromBottomToTop
            if (r1 == 0) goto L_0x01bf
            com.google.android.flexbox.FlexboxHelper r1 = r0.mFlexboxHelper
            int r2 = java.lang.Math.round(r18)
            int r3 = r20.getMeasuredHeight()
            int r6 = r2 - r3
            int r2 = r20.getMeasuredWidth()
            int r7 = r5 + r2
            int r8 = java.lang.Math.round(r18)
            r2 = r20
            r3 = r26
            r1.layoutSingleChildVertical(r2, r3, r4, r5, r6, r7, r8)
            goto L_0x01dc
        L_0x01bf:
            com.google.android.flexbox.FlexboxHelper r1 = r0.mFlexboxHelper
            int r6 = java.lang.Math.round(r14)
            int r2 = r20.getMeasuredWidth()
            int r7 = r5 + r2
            int r2 = java.lang.Math.round(r14)
            int r3 = r20.getMeasuredHeight()
            int r8 = r2 + r3
            r2 = r20
            r3 = r26
            r1.layoutSingleChildVertical(r2, r3, r4, r5, r6, r7, r8)
        L_0x01dc:
            int r1 = r20.getMeasuredHeight()
            int r2 = r13.topMargin
            int r1 = r1 + r2
            r2 = r20
            int r3 = r0.getBottomDecorationHeight(r2)
            int r1 = r1 + r3
            float r1 = (float) r1
            float r1 = r1 + r17
            float r14 = r14 + r1
            int r1 = r2.getMeasuredHeight()
            int r3 = r13.bottomMargin
            int r1 = r1 + r3
            int r2 = r0.getTopDecorationHeight(r2)
            int r1 = r1 + r2
            float r1 = (float) r1
            float r1 = r1 + r17
            float r18 = r18 - r1
            r1 = r14
            r3 = r16
            r2 = r18
        L_0x0204:
            int r8 = r23 + 1
            r14 = r17
            r13 = 1
            goto L_0x00d0
        L_0x020b:
            com.google.android.flexbox.FlexboxLayoutManager$LayoutState r1 = r0.mLayoutState
            int r1 = r1.mLayoutDirection
            r2 = r27
            com.google.android.flexbox.FlexboxLayoutManager.LayoutState.access$1512(r2, r1)
            int r1 = r26.getCrossSize()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayoutManager.layoutFlexLineMainAxisVertical(com.google.android.flexbox.FlexLine, com.google.android.flexbox.FlexboxLayoutManager$LayoutState):int");
    }

    private void recycleByLayoutState(RecyclerView.w wVar, LayoutState layoutState) {
        if (layoutState.mShouldRecycle) {
            if (layoutState.mLayoutDirection == -1) {
                recycleFlexLinesFromEnd(wVar, layoutState);
            } else {
                recycleFlexLinesFromStart(wVar, layoutState);
            }
        }
    }

    private void recycleChildren(RecyclerView.w wVar, int i10, int i11) {
        while (i11 >= i10) {
            removeAndRecycleViewAt(i11, wVar);
            i11--;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x000e, code lost:
        r1 = r0 - 1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void recycleFlexLinesFromEnd(androidx.recyclerview.widget.RecyclerView.w r8, com.google.android.flexbox.FlexboxLayoutManager.LayoutState r9) {
        /*
            r7 = this;
            int r0 = r9.mScrollingOffset
            if (r0 >= 0) goto L_0x0007
            return
        L_0x0007:
            int r0 = r7.getChildCount()
            if (r0 != 0) goto L_0x000e
            return
        L_0x000e:
            int r1 = r0 + -1
            android.view.View r2 = r7.getChildAt(r1)
            if (r2 != 0) goto L_0x0017
            return
        L_0x0017:
            com.google.android.flexbox.FlexboxHelper r3 = r7.mFlexboxHelper
            int[] r3 = r3.mIndexToFlexLine
            int r2 = r7.getPosition(r2)
            r2 = r3[r2]
            r3 = -1
            if (r2 != r3) goto L_0x0025
            return
        L_0x0025:
            java.util.List<com.google.android.flexbox.FlexLine> r3 = r7.mFlexLines
            java.lang.Object r3 = r3.get(r2)
            com.google.android.flexbox.FlexLine r3 = (com.google.android.flexbox.FlexLine) r3
            r4 = r1
        L_0x002e:
            if (r4 < 0) goto L_0x005f
            android.view.View r5 = r7.getChildAt(r4)
            if (r5 != 0) goto L_0x0037
            goto L_0x005c
        L_0x0037:
            int r6 = r9.mScrollingOffset
            boolean r6 = r7.canViewBeRecycledFromEnd(r5, r6)
            if (r6 == 0) goto L_0x005f
            int r6 = r3.mFirstIndex
            int r5 = r7.getPosition(r5)
            if (r6 != r5) goto L_0x005c
            if (r2 > 0) goto L_0x004d
            r0 = r4
            goto L_0x005f
        L_0x004d:
            int r0 = r9.mLayoutDirection
            int r2 = r2 + r0
            java.util.List<com.google.android.flexbox.FlexLine> r0 = r7.mFlexLines
            java.lang.Object r0 = r0.get(r2)
            com.google.android.flexbox.FlexLine r0 = (com.google.android.flexbox.FlexLine) r0
            r3 = r0
            r0 = r4
        L_0x005c:
            int r4 = r4 + -1
            goto L_0x002e
        L_0x005f:
            r7.recycleChildren(r8, r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayoutManager.recycleFlexLinesFromEnd(androidx.recyclerview.widget.RecyclerView$w, com.google.android.flexbox.FlexboxLayoutManager$LayoutState):void");
    }

    private void recycleFlexLinesFromStart(RecyclerView.w wVar, LayoutState layoutState) {
        int childCount;
        View childAt;
        if (layoutState.mScrollingOffset >= 0 && (childCount = getChildCount()) != 0 && (childAt = getChildAt(0)) != null) {
            int i10 = this.mFlexboxHelper.mIndexToFlexLine[getPosition(childAt)];
            int i11 = -1;
            if (i10 != -1) {
                FlexLine flexLine = this.mFlexLines.get(i10);
                int i12 = 0;
                while (true) {
                    if (i12 >= childCount) {
                        break;
                    }
                    View childAt2 = getChildAt(i12);
                    if (childAt2 != null) {
                        if (!canViewBeRecycledFromStart(childAt2, layoutState.mScrollingOffset)) {
                            break;
                        } else if (flexLine.mLastIndex != getPosition(childAt2)) {
                            continue;
                        } else if (i10 >= this.mFlexLines.size() - 1) {
                            i11 = i12;
                            break;
                        } else {
                            i10 += layoutState.mLayoutDirection;
                            flexLine = this.mFlexLines.get(i10);
                            i11 = i12;
                        }
                    }
                    i12++;
                }
                recycleChildren(wVar, 0, i11);
            }
        }
    }

    private void resolveInfiniteAmount() {
        int i10;
        boolean z10;
        if (isMainAxisDirectionHorizontal()) {
            i10 = getHeightMode();
        } else {
            i10 = getWidthMode();
        }
        LayoutState layoutState = this.mLayoutState;
        if (i10 == 0 || i10 == Integer.MIN_VALUE) {
            z10 = true;
        } else {
            z10 = false;
        }
        boolean unused = layoutState.mInfinite = z10;
    }

    private void resolveLayoutDirection() {
        boolean z10;
        boolean z11;
        boolean z12;
        int layoutDirection = getLayoutDirection();
        int i10 = this.mFlexDirection;
        boolean z13 = false;
        if (i10 == 0) {
            if (layoutDirection == 1) {
                z10 = true;
            } else {
                z10 = false;
            }
            this.mIsRtl = z10;
            if (this.mFlexWrap == 2) {
                z13 = true;
            }
            this.mFromBottomToTop = z13;
        } else if (i10 == 1) {
            if (layoutDirection != 1) {
                z11 = true;
            } else {
                z11 = false;
            }
            this.mIsRtl = z11;
            if (this.mFlexWrap == 2) {
                z13 = true;
            }
            this.mFromBottomToTop = z13;
        } else if (i10 == 2) {
            if (layoutDirection == 1) {
                z12 = true;
            } else {
                z12 = false;
            }
            this.mIsRtl = z12;
            if (this.mFlexWrap == 2) {
                this.mIsRtl = !z12;
            }
            this.mFromBottomToTop = false;
        } else if (i10 != 3) {
            this.mIsRtl = false;
            this.mFromBottomToTop = false;
        } else {
            if (layoutDirection == 1) {
                z13 = true;
            }
            this.mIsRtl = z13;
            if (this.mFlexWrap == 2) {
                this.mIsRtl = !z13;
            }
            this.mFromBottomToTop = true;
        }
    }

    private boolean shouldMeasureChild(View view, int i10, int i11, RecyclerView.q qVar) {
        if (view.isLayoutRequested() || !isMeasurementCacheEnabled() || !isMeasurementUpToDate(view.getWidth(), i10, qVar.width) || !isMeasurementUpToDate(view.getHeight(), i11, qVar.height)) {
            return true;
        }
        return false;
    }

    private boolean updateAnchorFromChildren(RecyclerView.b0 b0Var, AnchorInfo anchorInfo) {
        View view;
        int i10;
        boolean z10 = false;
        if (getChildCount() == 0) {
            return false;
        }
        if (anchorInfo.mLayoutFromEnd) {
            view = findLastReferenceChild(b0Var.b());
        } else {
            view = findFirstReferenceChild(b0Var.b());
        }
        if (view == null) {
            return false;
        }
        anchorInfo.assignFromView(view);
        if (!b0Var.e() && supportsPredictiveItemAnimations()) {
            if (this.mOrientationHelper.g(view) >= this.mOrientationHelper.i() || this.mOrientationHelper.d(view) < this.mOrientationHelper.m()) {
                z10 = true;
            }
            if (z10) {
                if (anchorInfo.mLayoutFromEnd) {
                    i10 = this.mOrientationHelper.i();
                } else {
                    i10 = this.mOrientationHelper.m();
                }
                int unused = anchorInfo.mCoordinate = i10;
            }
        }
        return true;
    }

    private boolean updateAnchorFromPendingState(RecyclerView.b0 b0Var, AnchorInfo anchorInfo, SavedState savedState) {
        int i10;
        View childAt;
        int i11;
        boolean z10 = false;
        if (!b0Var.e() && (i10 = this.mPendingScrollPosition) != -1) {
            if (i10 < 0 || i10 >= b0Var.b()) {
                this.mPendingScrollPosition = -1;
                this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
            } else {
                int unused = anchorInfo.mPosition = this.mPendingScrollPosition;
                int unused2 = anchorInfo.mFlexLinePosition = this.mFlexboxHelper.mIndexToFlexLine[anchorInfo.mPosition];
                SavedState savedState2 = this.mPendingSavedState;
                if (savedState2 != null && savedState2.hasValidAnchor(b0Var.b())) {
                    int unused3 = anchorInfo.mCoordinate = this.mOrientationHelper.m() + savedState.mAnchorOffset;
                    boolean unused4 = anchorInfo.mAssignedFromSavedState = true;
                    int unused5 = anchorInfo.mFlexLinePosition = -1;
                    return true;
                } else if (this.mPendingScrollPositionOffset == Integer.MIN_VALUE) {
                    View findViewByPosition = findViewByPosition(this.mPendingScrollPosition);
                    if (findViewByPosition == null) {
                        if (getChildCount() > 0 && (childAt = getChildAt(0)) != null) {
                            if (this.mPendingScrollPosition < getPosition(childAt)) {
                                z10 = true;
                            }
                            boolean unused6 = anchorInfo.mLayoutFromEnd = z10;
                        }
                        anchorInfo.assignCoordinateFromPadding();
                    } else if (this.mOrientationHelper.e(findViewByPosition) > this.mOrientationHelper.n()) {
                        anchorInfo.assignCoordinateFromPadding();
                        return true;
                    } else if (this.mOrientationHelper.g(findViewByPosition) - this.mOrientationHelper.m() < 0) {
                        int unused7 = anchorInfo.mCoordinate = this.mOrientationHelper.m();
                        boolean unused8 = anchorInfo.mLayoutFromEnd = false;
                        return true;
                    } else if (this.mOrientationHelper.i() - this.mOrientationHelper.d(findViewByPosition) < 0) {
                        int unused9 = anchorInfo.mCoordinate = this.mOrientationHelper.i();
                        boolean unused10 = anchorInfo.mLayoutFromEnd = true;
                        return true;
                    } else {
                        if (anchorInfo.mLayoutFromEnd) {
                            i11 = this.mOrientationHelper.d(findViewByPosition) + this.mOrientationHelper.o();
                        } else {
                            i11 = this.mOrientationHelper.g(findViewByPosition);
                        }
                        int unused11 = anchorInfo.mCoordinate = i11;
                    }
                    return true;
                } else {
                    if (isMainAxisDirectionHorizontal() || !this.mIsRtl) {
                        int unused12 = anchorInfo.mCoordinate = this.mOrientationHelper.m() + this.mPendingScrollPositionOffset;
                    } else {
                        int unused13 = anchorInfo.mCoordinate = this.mPendingScrollPositionOffset - this.mOrientationHelper.j();
                    }
                    return true;
                }
            }
        }
        return false;
    }

    private void updateAnchorInfoForLayout(RecyclerView.b0 b0Var, AnchorInfo anchorInfo) {
        if (!updateAnchorFromPendingState(b0Var, anchorInfo, this.mPendingSavedState) && !updateAnchorFromChildren(b0Var, anchorInfo)) {
            anchorInfo.assignCoordinateFromPadding();
            int unused = anchorInfo.mPosition = 0;
            int unused2 = anchorInfo.mFlexLinePosition = 0;
        }
    }

    private void updateDirtyPosition(int i10) {
        if (i10 < findLastVisibleItemPosition()) {
            int childCount = getChildCount();
            this.mFlexboxHelper.ensureMeasureSpecCache(childCount);
            this.mFlexboxHelper.ensureMeasuredSizeCache(childCount);
            this.mFlexboxHelper.ensureIndexToFlexLine(childCount);
            if (i10 < this.mFlexboxHelper.mIndexToFlexLine.length) {
                this.mDirtyPosition = i10;
                View childClosestToStart = getChildClosestToStart();
                if (childClosestToStart != null) {
                    this.mPendingScrollPosition = getPosition(childClosestToStart);
                    if (isMainAxisDirectionHorizontal() || !this.mIsRtl) {
                        this.mPendingScrollPositionOffset = this.mOrientationHelper.g(childClosestToStart) - this.mOrientationHelper.m();
                    } else {
                        this.mPendingScrollPositionOffset = this.mOrientationHelper.d(childClosestToStart) + this.mOrientationHelper.j();
                    }
                }
            }
        }
    }

    private void updateFlexLines(int i10) {
        int i11;
        int i12;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getWidth(), getWidthMode());
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getHeight(), getHeightMode());
        int width = getWidth();
        int height = getHeight();
        boolean z10 = true;
        if (isMainAxisDirectionHorizontal()) {
            int i13 = this.mLastWidth;
            if (i13 == Integer.MIN_VALUE || i13 == width) {
                z10 = false;
            }
            if (this.mLayoutState.mInfinite) {
                i11 = this.mContext.getResources().getDisplayMetrics().heightPixels;
            } else {
                i11 = this.mLayoutState.mAvailable;
            }
        } else {
            int i14 = this.mLastHeight;
            if (i14 == Integer.MIN_VALUE || i14 == height) {
                z10 = false;
            }
            if (this.mLayoutState.mInfinite) {
                i11 = this.mContext.getResources().getDisplayMetrics().widthPixels;
            } else {
                i11 = this.mLayoutState.mAvailable;
            }
        }
        int i15 = i11;
        this.mLastWidth = width;
        this.mLastHeight = height;
        int i16 = this.mDirtyPosition;
        if (i16 != -1 || (this.mPendingScrollPosition == -1 && !z10)) {
            if (i16 != -1) {
                i12 = Math.min(i16, this.mAnchorInfo.mPosition);
            } else {
                i12 = this.mAnchorInfo.mPosition;
            }
            int i17 = i12;
            this.mFlexLinesResult.reset();
            if (isMainAxisDirectionHorizontal()) {
                if (this.mFlexLines.size() > 0) {
                    this.mFlexboxHelper.clearFlexLines(this.mFlexLines, i17);
                    this.mFlexboxHelper.calculateFlexLines(this.mFlexLinesResult, makeMeasureSpec, makeMeasureSpec2, i15, i17, this.mAnchorInfo.mPosition, this.mFlexLines);
                } else {
                    this.mFlexboxHelper.ensureIndexToFlexLine(i10);
                    this.mFlexboxHelper.calculateHorizontalFlexLines(this.mFlexLinesResult, makeMeasureSpec, makeMeasureSpec2, i15, 0, this.mFlexLines);
                }
            } else if (this.mFlexLines.size() > 0) {
                this.mFlexboxHelper.clearFlexLines(this.mFlexLines, i17);
                this.mFlexboxHelper.calculateFlexLines(this.mFlexLinesResult, makeMeasureSpec2, makeMeasureSpec, i15, i17, this.mAnchorInfo.mPosition, this.mFlexLines);
            } else {
                this.mFlexboxHelper.ensureIndexToFlexLine(i10);
                this.mFlexboxHelper.calculateVerticalFlexLines(this.mFlexLinesResult, makeMeasureSpec, makeMeasureSpec2, i15, 0, this.mFlexLines);
            }
            this.mFlexLines = this.mFlexLinesResult.mFlexLines;
            this.mFlexboxHelper.determineMainSize(makeMeasureSpec, makeMeasureSpec2, i17);
            this.mFlexboxHelper.stretchViews(i17);
        } else if (!this.mAnchorInfo.mLayoutFromEnd) {
            this.mFlexLines.clear();
            this.mFlexLinesResult.reset();
            if (isMainAxisDirectionHorizontal()) {
                this.mFlexboxHelper.calculateHorizontalFlexLinesToIndex(this.mFlexLinesResult, makeMeasureSpec, makeMeasureSpec2, i15, this.mAnchorInfo.mPosition, this.mFlexLines);
            } else {
                this.mFlexboxHelper.calculateVerticalFlexLinesToIndex(this.mFlexLinesResult, makeMeasureSpec, makeMeasureSpec2, i15, this.mAnchorInfo.mPosition, this.mFlexLines);
            }
            this.mFlexLines = this.mFlexLinesResult.mFlexLines;
            this.mFlexboxHelper.determineMainSize(makeMeasureSpec, makeMeasureSpec2);
            this.mFlexboxHelper.stretchViews();
            AnchorInfo anchorInfo = this.mAnchorInfo;
            int unused = anchorInfo.mFlexLinePosition = this.mFlexboxHelper.mIndexToFlexLine[anchorInfo.mPosition];
            int unused2 = this.mLayoutState.mFlexLinePosition = this.mAnchorInfo.mFlexLinePosition;
        }
    }

    private void updateLayoutState(int i10, int i11) {
        boolean z10;
        int i12;
        int unused = this.mLayoutState.mLayoutDirection = i10;
        boolean isMainAxisDirectionHorizontal = isMainAxisDirectionHorizontal();
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getWidth(), getWidthMode());
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getHeight(), getHeightMode());
        if (isMainAxisDirectionHorizontal || !this.mIsRtl) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (i10 == 1) {
            View childAt = getChildAt(getChildCount() - 1);
            if (childAt != null) {
                int unused2 = this.mLayoutState.mOffset = this.mOrientationHelper.d(childAt);
                int position = getPosition(childAt);
                View findLastReferenceViewInLine = findLastReferenceViewInLine(childAt, this.mFlexLines.get(this.mFlexboxHelper.mIndexToFlexLine[position]));
                int unused3 = this.mLayoutState.mItemDirection = 1;
                LayoutState layoutState = this.mLayoutState;
                int unused4 = layoutState.mPosition = position + layoutState.mItemDirection;
                if (this.mFlexboxHelper.mIndexToFlexLine.length <= this.mLayoutState.mPosition) {
                    int unused5 = this.mLayoutState.mFlexLinePosition = -1;
                } else {
                    LayoutState layoutState2 = this.mLayoutState;
                    int unused6 = layoutState2.mFlexLinePosition = this.mFlexboxHelper.mIndexToFlexLine[layoutState2.mPosition];
                }
                if (z10) {
                    int unused7 = this.mLayoutState.mOffset = this.mOrientationHelper.g(findLastReferenceViewInLine);
                    int unused8 = this.mLayoutState.mScrollingOffset = (-this.mOrientationHelper.g(findLastReferenceViewInLine)) + this.mOrientationHelper.m();
                    LayoutState layoutState3 = this.mLayoutState;
                    int unused9 = layoutState3.mScrollingOffset = Math.max(layoutState3.mScrollingOffset, 0);
                } else {
                    int unused10 = this.mLayoutState.mOffset = this.mOrientationHelper.d(findLastReferenceViewInLine);
                    int unused11 = this.mLayoutState.mScrollingOffset = this.mOrientationHelper.d(findLastReferenceViewInLine) - this.mOrientationHelper.i();
                }
                if ((this.mLayoutState.mFlexLinePosition == -1 || this.mLayoutState.mFlexLinePosition > this.mFlexLines.size() - 1) && this.mLayoutState.mPosition <= getFlexItemCount()) {
                    int access$2000 = i11 - this.mLayoutState.mScrollingOffset;
                    this.mFlexLinesResult.reset();
                    if (access$2000 > 0) {
                        if (isMainAxisDirectionHorizontal) {
                            this.mFlexboxHelper.calculateHorizontalFlexLines(this.mFlexLinesResult, makeMeasureSpec, makeMeasureSpec2, access$2000, this.mLayoutState.mPosition, this.mFlexLines);
                        } else {
                            this.mFlexboxHelper.calculateVerticalFlexLines(this.mFlexLinesResult, makeMeasureSpec, makeMeasureSpec2, access$2000, this.mLayoutState.mPosition, this.mFlexLines);
                        }
                        this.mFlexboxHelper.determineMainSize(makeMeasureSpec, makeMeasureSpec2, this.mLayoutState.mPosition);
                        this.mFlexboxHelper.stretchViews(this.mLayoutState.mPosition);
                    }
                }
            } else {
                return;
            }
        } else {
            View childAt2 = getChildAt(0);
            if (childAt2 != null) {
                int unused12 = this.mLayoutState.mOffset = this.mOrientationHelper.g(childAt2);
                int position2 = getPosition(childAt2);
                View findFirstReferenceViewInLine = findFirstReferenceViewInLine(childAt2, this.mFlexLines.get(this.mFlexboxHelper.mIndexToFlexLine[position2]));
                int unused13 = this.mLayoutState.mItemDirection = 1;
                int i13 = this.mFlexboxHelper.mIndexToFlexLine[position2];
                if (i13 == -1) {
                    i13 = 0;
                }
                if (i13 > 0) {
                    int unused14 = this.mLayoutState.mPosition = position2 - this.mFlexLines.get(i13 - 1).getItemCount();
                } else {
                    int unused15 = this.mLayoutState.mPosition = -1;
                }
                LayoutState layoutState4 = this.mLayoutState;
                if (i13 > 0) {
                    i12 = i13 - 1;
                } else {
                    i12 = 0;
                }
                int unused16 = layoutState4.mFlexLinePosition = i12;
                if (z10) {
                    int unused17 = this.mLayoutState.mOffset = this.mOrientationHelper.d(findFirstReferenceViewInLine);
                    int unused18 = this.mLayoutState.mScrollingOffset = this.mOrientationHelper.d(findFirstReferenceViewInLine) - this.mOrientationHelper.i();
                    LayoutState layoutState5 = this.mLayoutState;
                    int unused19 = layoutState5.mScrollingOffset = Math.max(layoutState5.mScrollingOffset, 0);
                } else {
                    int unused20 = this.mLayoutState.mOffset = this.mOrientationHelper.g(findFirstReferenceViewInLine);
                    int unused21 = this.mLayoutState.mScrollingOffset = (-this.mOrientationHelper.g(findFirstReferenceViewInLine)) + this.mOrientationHelper.m();
                }
            } else {
                return;
            }
        }
        LayoutState layoutState6 = this.mLayoutState;
        int unused22 = layoutState6.mAvailable = i11 - layoutState6.mScrollingOffset;
    }

    private void updateLayoutStateToFillEnd(AnchorInfo anchorInfo, boolean z10, boolean z11) {
        if (z11) {
            resolveInfiniteAmount();
        } else {
            boolean unused = this.mLayoutState.mInfinite = false;
        }
        if (isMainAxisDirectionHorizontal() || !this.mIsRtl) {
            int unused2 = this.mLayoutState.mAvailable = this.mOrientationHelper.i() - anchorInfo.mCoordinate;
        } else {
            int unused3 = this.mLayoutState.mAvailable = anchorInfo.mCoordinate - getPaddingRight();
        }
        int unused4 = this.mLayoutState.mPosition = anchorInfo.mPosition;
        int unused5 = this.mLayoutState.mItemDirection = 1;
        int unused6 = this.mLayoutState.mLayoutDirection = 1;
        int unused7 = this.mLayoutState.mOffset = anchorInfo.mCoordinate;
        int unused8 = this.mLayoutState.mScrollingOffset = Integer.MIN_VALUE;
        int unused9 = this.mLayoutState.mFlexLinePosition = anchorInfo.mFlexLinePosition;
        if (z10 && this.mFlexLines.size() > 1 && anchorInfo.mFlexLinePosition >= 0 && anchorInfo.mFlexLinePosition < this.mFlexLines.size() - 1) {
            LayoutState.access$1508(this.mLayoutState);
            LayoutState.access$2212(this.mLayoutState, this.mFlexLines.get(anchorInfo.mFlexLinePosition).getItemCount());
        }
    }

    private void updateLayoutStateToFillStart(AnchorInfo anchorInfo, boolean z10, boolean z11) {
        if (z11) {
            resolveInfiniteAmount();
        } else {
            boolean unused = this.mLayoutState.mInfinite = false;
        }
        if (isMainAxisDirectionHorizontal() || !this.mIsRtl) {
            int unused2 = this.mLayoutState.mAvailable = anchorInfo.mCoordinate - this.mOrientationHelper.m();
        } else {
            int unused3 = this.mLayoutState.mAvailable = (this.mParent.getWidth() - anchorInfo.mCoordinate) - this.mOrientationHelper.m();
        }
        int unused4 = this.mLayoutState.mPosition = anchorInfo.mPosition;
        int unused5 = this.mLayoutState.mItemDirection = 1;
        int unused6 = this.mLayoutState.mLayoutDirection = -1;
        int unused7 = this.mLayoutState.mOffset = anchorInfo.mCoordinate;
        int unused8 = this.mLayoutState.mScrollingOffset = Integer.MIN_VALUE;
        int unused9 = this.mLayoutState.mFlexLinePosition = anchorInfo.mFlexLinePosition;
        if (z10 && anchorInfo.mFlexLinePosition > 0 && this.mFlexLines.size() > anchorInfo.mFlexLinePosition) {
            LayoutState.access$1510(this.mLayoutState);
            LayoutState.access$2220(this.mLayoutState, this.mFlexLines.get(anchorInfo.mFlexLinePosition).getItemCount());
        }
    }

    public boolean canScrollHorizontally() {
        int i10;
        if (this.mFlexWrap == 0) {
            return isMainAxisDirectionHorizontal();
        }
        if (isMainAxisDirectionHorizontal()) {
            int width = getWidth();
            View view = this.mParent;
            if (view != null) {
                i10 = view.getWidth();
            } else {
                i10 = 0;
            }
            if (width > i10) {
                return true;
            }
            return false;
        }
        return true;
    }

    public boolean canScrollVertically() {
        int i10;
        if (this.mFlexWrap == 0) {
            return !isMainAxisDirectionHorizontal();
        }
        if (isMainAxisDirectionHorizontal()) {
            return true;
        }
        int height = getHeight();
        View view = this.mParent;
        if (view != null) {
            i10 = view.getHeight();
        } else {
            i10 = 0;
        }
        if (height > i10) {
            return true;
        }
        return false;
    }

    public boolean checkLayoutParams(RecyclerView.q qVar) {
        return qVar instanceof LayoutParams;
    }

    public int computeHorizontalScrollExtent(@NonNull RecyclerView.b0 b0Var) {
        return computeScrollExtent(b0Var);
    }

    public int computeHorizontalScrollOffset(@NonNull RecyclerView.b0 b0Var) {
        return computeScrollOffset(b0Var);
    }

    public int computeHorizontalScrollRange(@NonNull RecyclerView.b0 b0Var) {
        return computeScrollRange(b0Var);
    }

    public PointF computeScrollVectorForPosition(int i10) {
        View childAt;
        int i11;
        if (getChildCount() == 0 || (childAt = getChildAt(0)) == null) {
            return null;
        }
        if (i10 < getPosition(childAt)) {
            i11 = -1;
        } else {
            i11 = 1;
        }
        if (isMainAxisDirectionHorizontal()) {
            return new PointF(0.0f, (float) i11);
        }
        return new PointF((float) i11, 0.0f);
    }

    public int computeVerticalScrollExtent(@NonNull RecyclerView.b0 b0Var) {
        return computeScrollExtent(b0Var);
    }

    public int computeVerticalScrollOffset(@NonNull RecyclerView.b0 b0Var) {
        return computeScrollOffset(b0Var);
    }

    public int computeVerticalScrollRange(@NonNull RecyclerView.b0 b0Var) {
        return computeScrollRange(b0Var);
    }

    public int findFirstCompletelyVisibleItemPosition() {
        View findOneVisibleChild = findOneVisibleChild(0, getChildCount(), true);
        if (findOneVisibleChild == null) {
            return -1;
        }
        return getPosition(findOneVisibleChild);
    }

    public int findFirstVisibleItemPosition() {
        View findOneVisibleChild = findOneVisibleChild(0, getChildCount(), false);
        if (findOneVisibleChild == null) {
            return -1;
        }
        return getPosition(findOneVisibleChild);
    }

    public int findLastCompletelyVisibleItemPosition() {
        View findOneVisibleChild = findOneVisibleChild(getChildCount() - 1, -1, true);
        if (findOneVisibleChild == null) {
            return -1;
        }
        return getPosition(findOneVisibleChild);
    }

    public int findLastVisibleItemPosition() {
        View findOneVisibleChild = findOneVisibleChild(getChildCount() - 1, -1, false);
        if (findOneVisibleChild == null) {
            return -1;
        }
        return getPosition(findOneVisibleChild);
    }

    public RecyclerView.q generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    public RecyclerView.q generateLayoutParams(Context context, AttributeSet attributeSet) {
        return new LayoutParams(context, attributeSet);
    }

    public int getAlignContent() {
        return 5;
    }

    public int getAlignItems() {
        return this.mAlignItems;
    }

    public int getChildHeightMeasureSpec(int i10, int i11, int i12) {
        return RecyclerView.p.getChildMeasureSpec(getHeight(), getHeightMode(), i11, i12, canScrollVertically());
    }

    public int getChildWidthMeasureSpec(int i10, int i11, int i12) {
        return RecyclerView.p.getChildMeasureSpec(getWidth(), getWidthMode(), i11, i12, canScrollHorizontally());
    }

    public int getDecorationLengthCrossAxis(View view) {
        int leftDecorationWidth;
        int rightDecorationWidth;
        if (isMainAxisDirectionHorizontal()) {
            leftDecorationWidth = getTopDecorationHeight(view);
            rightDecorationWidth = getBottomDecorationHeight(view);
        } else {
            leftDecorationWidth = getLeftDecorationWidth(view);
            rightDecorationWidth = getRightDecorationWidth(view);
        }
        return leftDecorationWidth + rightDecorationWidth;
    }

    public int getDecorationLengthMainAxis(View view, int i10, int i11) {
        int topDecorationHeight;
        int bottomDecorationHeight;
        if (isMainAxisDirectionHorizontal()) {
            topDecorationHeight = getLeftDecorationWidth(view);
            bottomDecorationHeight = getRightDecorationWidth(view);
        } else {
            topDecorationHeight = getTopDecorationHeight(view);
            bottomDecorationHeight = getBottomDecorationHeight(view);
        }
        return topDecorationHeight + bottomDecorationHeight;
    }

    public int getFlexDirection() {
        return this.mFlexDirection;
    }

    public View getFlexItemAt(int i10) {
        View view = this.mViewCache.get(i10);
        if (view != null) {
            return view;
        }
        return this.mRecycler.p(i10);
    }

    public int getFlexItemCount() {
        return this.mState.b();
    }

    @NonNull
    public List<FlexLine> getFlexLines() {
        ArrayList arrayList = new ArrayList(this.mFlexLines.size());
        int size = this.mFlexLines.size();
        for (int i10 = 0; i10 < size; i10++) {
            FlexLine flexLine = this.mFlexLines.get(i10);
            if (flexLine.getItemCount() != 0) {
                arrayList.add(flexLine);
            }
        }
        return arrayList;
    }

    public List<FlexLine> getFlexLinesInternal() {
        return this.mFlexLines;
    }

    public int getFlexWrap() {
        return this.mFlexWrap;
    }

    public int getJustifyContent() {
        return this.mJustifyContent;
    }

    public int getLargestMainSize() {
        if (this.mFlexLines.size() == 0) {
            return 0;
        }
        int i10 = Integer.MIN_VALUE;
        int size = this.mFlexLines.size();
        for (int i11 = 0; i11 < size; i11++) {
            i10 = Math.max(i10, this.mFlexLines.get(i11).mMainSize);
        }
        return i10;
    }

    public int getMaxLine() {
        return this.mMaxLine;
    }

    /* access modifiers changed from: package-private */
    public int getPositionToFlexLineIndex(int i10) {
        return this.mFlexboxHelper.mIndexToFlexLine[i10];
    }

    public boolean getRecycleChildrenOnDetach() {
        return this.mRecycleChildrenOnDetach;
    }

    public View getReorderedFlexItemAt(int i10) {
        return getFlexItemAt(i10);
    }

    public int getSumOfCrossSize() {
        int size = this.mFlexLines.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            i10 += this.mFlexLines.get(i11).mCrossSize;
        }
        return i10;
    }

    public boolean isAutoMeasureEnabled() {
        return true;
    }

    /* access modifiers changed from: package-private */
    public boolean isLayoutRtl() {
        return this.mIsRtl;
    }

    public boolean isMainAxisDirectionHorizontal() {
        int i10 = this.mFlexDirection;
        return i10 == 0 || i10 == 1;
    }

    public void onAdapterChanged(RecyclerView.h hVar, RecyclerView.h hVar2) {
        removeAllViews();
    }

    public void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        this.mParent = (View) recyclerView.getParent();
    }

    public void onDetachedFromWindow(RecyclerView recyclerView, RecyclerView.w wVar) {
        super.onDetachedFromWindow(recyclerView, wVar);
        if (this.mRecycleChildrenOnDetach) {
            removeAndRecycleAllViews(wVar);
            wVar.d();
        }
    }

    public void onItemsAdded(@NonNull RecyclerView recyclerView, int i10, int i11) {
        super.onItemsAdded(recyclerView, i10, i11);
        updateDirtyPosition(i10);
    }

    public void onItemsMoved(@NonNull RecyclerView recyclerView, int i10, int i11, int i12) {
        super.onItemsMoved(recyclerView, i10, i11, i12);
        updateDirtyPosition(Math.min(i10, i11));
    }

    public void onItemsRemoved(@NonNull RecyclerView recyclerView, int i10, int i11) {
        super.onItemsRemoved(recyclerView, i10, i11);
        updateDirtyPosition(i10);
    }

    public void onItemsUpdated(@NonNull RecyclerView recyclerView, int i10, int i11, Object obj) {
        super.onItemsUpdated(recyclerView, i10, i11, obj);
        updateDirtyPosition(i10);
    }

    public void onLayoutChildren(RecyclerView.w wVar, RecyclerView.b0 b0Var) {
        int i10;
        int i11;
        this.mRecycler = wVar;
        this.mState = b0Var;
        int b10 = b0Var.b();
        if (b10 != 0 || !b0Var.e()) {
            resolveLayoutDirection();
            ensureOrientationHelper();
            ensureLayoutState();
            this.mFlexboxHelper.ensureMeasureSpecCache(b10);
            this.mFlexboxHelper.ensureMeasuredSizeCache(b10);
            this.mFlexboxHelper.ensureIndexToFlexLine(b10);
            boolean unused = this.mLayoutState.mShouldRecycle = false;
            SavedState savedState = this.mPendingSavedState;
            if (savedState != null && savedState.hasValidAnchor(b10)) {
                this.mPendingScrollPosition = this.mPendingSavedState.mAnchorPosition;
            }
            if (!(this.mAnchorInfo.mValid && this.mPendingScrollPosition == -1 && this.mPendingSavedState == null)) {
                this.mAnchorInfo.reset();
                updateAnchorInfoForLayout(b0Var, this.mAnchorInfo);
                boolean unused2 = this.mAnchorInfo.mValid = true;
            }
            detachAndScrapAttachedViews(wVar);
            if (this.mAnchorInfo.mLayoutFromEnd) {
                updateLayoutStateToFillStart(this.mAnchorInfo, false, true);
            } else {
                updateLayoutStateToFillEnd(this.mAnchorInfo, false, true);
            }
            updateFlexLines(b10);
            fill(wVar, b0Var, this.mLayoutState);
            if (this.mAnchorInfo.mLayoutFromEnd) {
                i11 = this.mLayoutState.mOffset;
                updateLayoutStateToFillEnd(this.mAnchorInfo, true, false);
                fill(wVar, b0Var, this.mLayoutState);
                i10 = this.mLayoutState.mOffset;
            } else {
                i10 = this.mLayoutState.mOffset;
                updateLayoutStateToFillStart(this.mAnchorInfo, true, false);
                fill(wVar, b0Var, this.mLayoutState);
                i11 = this.mLayoutState.mOffset;
            }
            if (getChildCount() <= 0) {
                return;
            }
            if (this.mAnchorInfo.mLayoutFromEnd) {
                fixLayoutStartGap(i11 + fixLayoutEndGap(i10, wVar, b0Var, true), wVar, b0Var, false);
            } else {
                fixLayoutEndGap(i10 + fixLayoutStartGap(i11, wVar, b0Var, true), wVar, b0Var, false);
            }
        }
    }

    public void onLayoutCompleted(RecyclerView.b0 b0Var) {
        super.onLayoutCompleted(b0Var);
        this.mPendingSavedState = null;
        this.mPendingScrollPosition = -1;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        this.mDirtyPosition = -1;
        this.mAnchorInfo.reset();
        this.mViewCache.clear();
    }

    public void onNewFlexItemAdded(View view, int i10, int i11, FlexLine flexLine) {
        calculateItemDecorationsForChild(view, TEMP_RECT);
        if (isMainAxisDirectionHorizontal()) {
            int leftDecorationWidth = getLeftDecorationWidth(view) + getRightDecorationWidth(view);
            flexLine.mMainSize += leftDecorationWidth;
            flexLine.mDividerLengthInMainSize += leftDecorationWidth;
            return;
        }
        int topDecorationHeight = getTopDecorationHeight(view) + getBottomDecorationHeight(view);
        flexLine.mMainSize += topDecorationHeight;
        flexLine.mDividerLengthInMainSize += topDecorationHeight;
    }

    public void onNewFlexLineAdded(FlexLine flexLine) {
    }

    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            this.mPendingSavedState = (SavedState) parcelable;
            requestLayout();
        }
    }

    public Parcelable onSaveInstanceState() {
        if (this.mPendingSavedState != null) {
            return new SavedState(this.mPendingSavedState);
        }
        SavedState savedState = new SavedState();
        if (getChildCount() > 0) {
            View childClosestToStart = getChildClosestToStart();
            int unused = savedState.mAnchorPosition = getPosition(childClosestToStart);
            int unused2 = savedState.mAnchorOffset = this.mOrientationHelper.g(childClosestToStart) - this.mOrientationHelper.m();
        } else {
            savedState.invalidateAnchor();
        }
        return savedState;
    }

    public int scrollHorizontallyBy(int i10, RecyclerView.w wVar, RecyclerView.b0 b0Var) {
        if (!isMainAxisDirectionHorizontal() || this.mFlexWrap == 0) {
            int handleScrollingMainOrientation = handleScrollingMainOrientation(i10, wVar, b0Var);
            this.mViewCache.clear();
            return handleScrollingMainOrientation;
        }
        int handleScrollingSubOrientation = handleScrollingSubOrientation(i10);
        AnchorInfo.access$2412(this.mAnchorInfo, handleScrollingSubOrientation);
        this.mSubOrientationHelper.r(-handleScrollingSubOrientation);
        return handleScrollingSubOrientation;
    }

    public void scrollToPosition(int i10) {
        this.mPendingScrollPosition = i10;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        SavedState savedState = this.mPendingSavedState;
        if (savedState != null) {
            savedState.invalidateAnchor();
        }
        requestLayout();
    }

    public int scrollVerticallyBy(int i10, RecyclerView.w wVar, RecyclerView.b0 b0Var) {
        if (isMainAxisDirectionHorizontal() || (this.mFlexWrap == 0 && !isMainAxisDirectionHorizontal())) {
            int handleScrollingMainOrientation = handleScrollingMainOrientation(i10, wVar, b0Var);
            this.mViewCache.clear();
            return handleScrollingMainOrientation;
        }
        int handleScrollingSubOrientation = handleScrollingSubOrientation(i10);
        AnchorInfo.access$2412(this.mAnchorInfo, handleScrollingSubOrientation);
        this.mSubOrientationHelper.r(-handleScrollingSubOrientation);
        return handleScrollingSubOrientation;
    }

    public void setAlignContent(int i10) {
        throw new UnsupportedOperationException("Setting the alignContent in the FlexboxLayoutManager is not supported. Use FlexboxLayout if you need to use this attribute.");
    }

    public void setAlignItems(int i10) {
        int i11 = this.mAlignItems;
        if (i11 != i10) {
            if (i11 == 4 || i10 == 4) {
                removeAllViews();
                clearFlexLines();
            }
            this.mAlignItems = i10;
            requestLayout();
        }
    }

    public void setFlexDirection(int i10) {
        if (this.mFlexDirection != i10) {
            removeAllViews();
            this.mFlexDirection = i10;
            this.mOrientationHelper = null;
            this.mSubOrientationHelper = null;
            clearFlexLines();
            requestLayout();
        }
    }

    public void setFlexLines(List<FlexLine> list) {
        this.mFlexLines = list;
    }

    public void setFlexWrap(int i10) {
        if (i10 != 2) {
            int i11 = this.mFlexWrap;
            if (i11 != i10) {
                if (i11 == 0 || i10 == 0) {
                    removeAllViews();
                    clearFlexLines();
                }
                this.mFlexWrap = i10;
                this.mOrientationHelper = null;
                this.mSubOrientationHelper = null;
                requestLayout();
                return;
            }
            return;
        }
        throw new UnsupportedOperationException("wrap_reverse is not supported in FlexboxLayoutManager");
    }

    public void setJustifyContent(int i10) {
        if (this.mJustifyContent != i10) {
            this.mJustifyContent = i10;
            requestLayout();
        }
    }

    public void setMaxLine(int i10) {
        if (this.mMaxLine != i10) {
            this.mMaxLine = i10;
            requestLayout();
        }
    }

    public void setRecycleChildrenOnDetach(boolean z10) {
        this.mRecycleChildrenOnDetach = z10;
    }

    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.b0 b0Var, int i10) {
        m mVar = new m(recyclerView.getContext());
        mVar.setTargetPosition(i10);
        startSmoothScroll(mVar);
    }

    public void updateViewCache(int i10, View view) {
        this.mViewCache.put(i10, view);
    }

    private static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() {
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            public SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }
        };
        /* access modifiers changed from: private */
        public int mAnchorOffset;
        /* access modifiers changed from: private */
        public int mAnchorPosition;

        /* access modifiers changed from: private */
        public boolean hasValidAnchor(int i10) {
            int i11 = this.mAnchorPosition;
            return i11 >= 0 && i11 < i10;
        }

        /* access modifiers changed from: private */
        public void invalidateAnchor() {
            this.mAnchorPosition = -1;
        }

        public int describeContents() {
            return 0;
        }

        @NonNull
        public String toString() {
            return "SavedState{mAnchorPosition=" + this.mAnchorPosition + ", mAnchorOffset=" + this.mAnchorOffset + '}';
        }

        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.mAnchorPosition);
            parcel.writeInt(this.mAnchorOffset);
        }

        SavedState() {
        }

        private SavedState(Parcel parcel) {
            this.mAnchorPosition = parcel.readInt();
            this.mAnchorOffset = parcel.readInt();
        }

        private SavedState(SavedState savedState) {
            this.mAnchorPosition = savedState.mAnchorPosition;
            this.mAnchorOffset = savedState.mAnchorOffset;
        }
    }

    public FlexboxLayoutManager(Context context, int i10) {
        this(context, i10, 1);
    }

    public FlexboxLayoutManager(Context context, int i10, int i11) {
        this.mMaxLine = -1;
        this.mFlexLines = new ArrayList();
        this.mFlexboxHelper = new FlexboxHelper(this);
        this.mAnchorInfo = new AnchorInfo();
        this.mPendingScrollPosition = -1;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        this.mLastWidth = Integer.MIN_VALUE;
        this.mLastHeight = Integer.MIN_VALUE;
        this.mViewCache = new SparseArray<>();
        this.mDirtyPosition = -1;
        this.mFlexLinesResult = new FlexboxHelper.FlexLinesResult();
        setFlexDirection(i10);
        setFlexWrap(i11);
        setAlignItems(4);
        this.mContext = context;
    }

    public void onItemsUpdated(@NonNull RecyclerView recyclerView, int i10, int i11) {
        super.onItemsUpdated(recyclerView, i10, i11);
        updateDirtyPosition(i10);
    }

    public static class LayoutParams extends RecyclerView.q implements FlexItem {
        public static final Parcelable.Creator<LayoutParams> CREATOR = new Parcelable.Creator<LayoutParams>() {
            public LayoutParams createFromParcel(Parcel parcel) {
                return new LayoutParams(parcel);
            }

            public LayoutParams[] newArray(int i10) {
                return new LayoutParams[i10];
            }
        };
        private int mAlignSelf = -1;
        private float mFlexBasisPercent = -1.0f;
        private float mFlexGrow = 0.0f;
        private float mFlexShrink = 1.0f;
        private int mMaxHeight = FlexItem.MAX_SIZE;
        private int mMaxWidth = FlexItem.MAX_SIZE;
        private int mMinHeight;
        private int mMinWidth;
        private boolean mWrapBefore;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public int describeContents() {
            return 0;
        }

        public int getAlignSelf() {
            return this.mAlignSelf;
        }

        public float getFlexBasisPercent() {
            return this.mFlexBasisPercent;
        }

        public float getFlexGrow() {
            return this.mFlexGrow;
        }

        public float getFlexShrink() {
            return this.mFlexShrink;
        }

        public int getHeight() {
            return this.height;
        }

        public int getMarginBottom() {
            return this.bottomMargin;
        }

        public int getMarginLeft() {
            return this.leftMargin;
        }

        public int getMarginRight() {
            return this.rightMargin;
        }

        public int getMarginTop() {
            return this.topMargin;
        }

        public int getMaxHeight() {
            return this.mMaxHeight;
        }

        public int getMaxWidth() {
            return this.mMaxWidth;
        }

        public int getMinHeight() {
            return this.mMinHeight;
        }

        public int getMinWidth() {
            return this.mMinWidth;
        }

        public int getOrder() {
            return 1;
        }

        public int getWidth() {
            return this.width;
        }

        public boolean isWrapBefore() {
            return this.mWrapBefore;
        }

        public void setAlignSelf(int i10) {
            this.mAlignSelf = i10;
        }

        public void setFlexBasisPercent(float f10) {
            this.mFlexBasisPercent = f10;
        }

        public void setFlexGrow(float f10) {
            this.mFlexGrow = f10;
        }

        public void setFlexShrink(float f10) {
            this.mFlexShrink = f10;
        }

        public void setHeight(int i10) {
            this.height = i10;
        }

        public void setMaxHeight(int i10) {
            this.mMaxHeight = i10;
        }

        public void setMaxWidth(int i10) {
            this.mMaxWidth = i10;
        }

        public void setMinHeight(int i10) {
            this.mMinHeight = i10;
        }

        public void setMinWidth(int i10) {
            this.mMinWidth = i10;
        }

        public void setOrder(int i10) {
            throw new UnsupportedOperationException("Setting the order in the FlexboxLayoutManager is not supported. Use FlexboxLayout if you need to reorder using the attribute.");
        }

        public void setWidth(int i10) {
            this.width = i10;
        }

        public void setWrapBefore(boolean z10) {
            this.mWrapBefore = z10;
        }

        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeFloat(this.mFlexGrow);
            parcel.writeFloat(this.mFlexShrink);
            parcel.writeInt(this.mAlignSelf);
            parcel.writeFloat(this.mFlexBasisPercent);
            parcel.writeInt(this.mMinWidth);
            parcel.writeInt(this.mMinHeight);
            parcel.writeInt(this.mMaxWidth);
            parcel.writeInt(this.mMaxHeight);
            parcel.writeByte(this.mWrapBefore ? (byte) 1 : 0);
            parcel.writeInt(this.bottomMargin);
            parcel.writeInt(this.leftMargin);
            parcel.writeInt(this.rightMargin);
            parcel.writeInt(this.topMargin);
            parcel.writeInt(this.height);
            parcel.writeInt(this.width);
        }

        public LayoutParams(int i10, int i11) {
            super(i10, i11);
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public LayoutParams(RecyclerView.q qVar) {
            super(qVar);
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((RecyclerView.q) layoutParams);
            this.mFlexGrow = layoutParams.mFlexGrow;
            this.mFlexShrink = layoutParams.mFlexShrink;
            this.mAlignSelf = layoutParams.mAlignSelf;
            this.mFlexBasisPercent = layoutParams.mFlexBasisPercent;
            this.mMinWidth = layoutParams.mMinWidth;
            this.mMinHeight = layoutParams.mMinHeight;
            this.mMaxWidth = layoutParams.mMaxWidth;
            this.mMaxHeight = layoutParams.mMaxHeight;
            this.mWrapBefore = layoutParams.mWrapBefore;
        }

        protected LayoutParams(Parcel parcel) {
            super(-2, -2);
            this.mFlexGrow = parcel.readFloat();
            this.mFlexShrink = parcel.readFloat();
            this.mAlignSelf = parcel.readInt();
            this.mFlexBasisPercent = parcel.readFloat();
            this.mMinWidth = parcel.readInt();
            this.mMinHeight = parcel.readInt();
            this.mMaxWidth = parcel.readInt();
            this.mMaxHeight = parcel.readInt();
            this.mWrapBefore = parcel.readByte() != 0;
            this.bottomMargin = parcel.readInt();
            this.leftMargin = parcel.readInt();
            this.rightMargin = parcel.readInt();
            this.topMargin = parcel.readInt();
            this.height = parcel.readInt();
            this.width = parcel.readInt();
        }
    }

    public FlexboxLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        this.mMaxLine = -1;
        this.mFlexLines = new ArrayList();
        this.mFlexboxHelper = new FlexboxHelper(this);
        this.mAnchorInfo = new AnchorInfo();
        this.mPendingScrollPosition = -1;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        this.mLastWidth = Integer.MIN_VALUE;
        this.mLastHeight = Integer.MIN_VALUE;
        this.mViewCache = new SparseArray<>();
        this.mDirtyPosition = -1;
        this.mFlexLinesResult = new FlexboxHelper.FlexLinesResult();
        RecyclerView.p.d properties = RecyclerView.p.getProperties(context, attributeSet, i10, i11);
        int i12 = properties.f6255a;
        if (i12 != 0) {
            if (i12 == 1) {
                if (properties.f6257c) {
                    setFlexDirection(3);
                } else {
                    setFlexDirection(2);
                }
            }
        } else if (properties.f6257c) {
            setFlexDirection(1);
        } else {
            setFlexDirection(0);
        }
        setFlexWrap(1);
        setAlignItems(4);
        this.mContext = context;
    }
}
