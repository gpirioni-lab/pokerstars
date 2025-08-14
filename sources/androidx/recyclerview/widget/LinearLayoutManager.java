package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class LinearLayoutManager extends RecyclerView.p implements RecyclerView.a0.b {
    static final boolean DEBUG = false;
    public static final int HORIZONTAL = 0;
    public static final int INVALID_OFFSET = Integer.MIN_VALUE;
    private static final float MAX_SCROLL_FACTOR = 0.33333334f;
    private static final String TAG = "LinearLayoutManager";
    public static final int VERTICAL = 1;
    final a mAnchorInfo;
    private int mInitialPrefetchItemCount;
    private boolean mLastStackFromEnd;
    private final b mLayoutChunkResult;
    private c mLayoutState;
    int mOrientation;
    r mOrientationHelper;
    d mPendingSavedState;
    int mPendingScrollPosition;
    int mPendingScrollPositionOffset;
    private boolean mRecycleChildrenOnDetach;
    private int[] mReusableIntPair;
    private boolean mReverseLayout;
    boolean mShouldReverseLayout;
    private boolean mSmoothScrollbarEnabled;
    private boolean mStackFromEnd;

    static class a {

        /* renamed from: a  reason: collision with root package name */
        r f6180a;

        /* renamed from: b  reason: collision with root package name */
        int f6181b;

        /* renamed from: c  reason: collision with root package name */
        int f6182c;

        /* renamed from: d  reason: collision with root package name */
        boolean f6183d;

        /* renamed from: e  reason: collision with root package name */
        boolean f6184e;

        a() {
            e();
        }

        /* access modifiers changed from: package-private */
        public void a() {
            int i10;
            if (this.f6183d) {
                i10 = this.f6180a.i();
            } else {
                i10 = this.f6180a.m();
            }
            this.f6182c = i10;
        }

        public void b(View view, int i10) {
            if (this.f6183d) {
                this.f6182c = this.f6180a.d(view) + this.f6180a.o();
            } else {
                this.f6182c = this.f6180a.g(view);
            }
            this.f6181b = i10;
        }

        public void c(View view, int i10) {
            int o10 = this.f6180a.o();
            if (o10 >= 0) {
                b(view, i10);
                return;
            }
            this.f6181b = i10;
            if (this.f6183d) {
                int i11 = (this.f6180a.i() - o10) - this.f6180a.d(view);
                this.f6182c = this.f6180a.i() - i11;
                if (i11 > 0) {
                    int e10 = this.f6182c - this.f6180a.e(view);
                    int m10 = this.f6180a.m();
                    int min = e10 - (m10 + Math.min(this.f6180a.g(view) - m10, 0));
                    if (min < 0) {
                        this.f6182c += Math.min(i11, -min);
                        return;
                    }
                    return;
                }
                return;
            }
            int g10 = this.f6180a.g(view);
            int m11 = g10 - this.f6180a.m();
            this.f6182c = g10;
            if (m11 > 0) {
                int i12 = (this.f6180a.i() - Math.min(0, (this.f6180a.i() - o10) - this.f6180a.d(view))) - (g10 + this.f6180a.e(view));
                if (i12 < 0) {
                    this.f6182c -= Math.min(m11, -i12);
                }
            }
        }

        /* access modifiers changed from: package-private */
        public boolean d(View view, RecyclerView.b0 b0Var) {
            RecyclerView.q qVar = (RecyclerView.q) view.getLayoutParams();
            if (qVar.isItemRemoved() || qVar.getViewLayoutPosition() < 0 || qVar.getViewLayoutPosition() >= b0Var.b()) {
                return false;
            }
            return true;
        }

        /* access modifiers changed from: package-private */
        public void e() {
            this.f6181b = -1;
            this.f6182c = Integer.MIN_VALUE;
            this.f6183d = false;
            this.f6184e = false;
        }

        public String toString() {
            return "AnchorInfo{mPosition=" + this.f6181b + ", mCoordinate=" + this.f6182c + ", mLayoutFromEnd=" + this.f6183d + ", mValid=" + this.f6184e + '}';
        }
    }

    protected static class b {

        /* renamed from: a  reason: collision with root package name */
        public int f6185a;

        /* renamed from: b  reason: collision with root package name */
        public boolean f6186b;

        /* renamed from: c  reason: collision with root package name */
        public boolean f6187c;

        /* renamed from: d  reason: collision with root package name */
        public boolean f6188d;

        protected b() {
        }

        /* access modifiers changed from: package-private */
        public void a() {
            this.f6185a = 0;
            this.f6186b = false;
            this.f6187c = false;
            this.f6188d = false;
        }
    }

    static class c {

        /* renamed from: a  reason: collision with root package name */
        boolean f6189a = true;

        /* renamed from: b  reason: collision with root package name */
        int f6190b;

        /* renamed from: c  reason: collision with root package name */
        int f6191c;

        /* renamed from: d  reason: collision with root package name */
        int f6192d;

        /* renamed from: e  reason: collision with root package name */
        int f6193e;

        /* renamed from: f  reason: collision with root package name */
        int f6194f;

        /* renamed from: g  reason: collision with root package name */
        int f6195g;

        /* renamed from: h  reason: collision with root package name */
        int f6196h = 0;

        /* renamed from: i  reason: collision with root package name */
        int f6197i = 0;

        /* renamed from: j  reason: collision with root package name */
        boolean f6198j = false;

        /* renamed from: k  reason: collision with root package name */
        int f6199k;

        /* renamed from: l  reason: collision with root package name */
        List<RecyclerView.f0> f6200l = null;

        /* renamed from: m  reason: collision with root package name */
        boolean f6201m;

        c() {
        }

        private View e() {
            int size = this.f6200l.size();
            for (int i10 = 0; i10 < size; i10++) {
                View view = this.f6200l.get(i10).itemView;
                RecyclerView.q qVar = (RecyclerView.q) view.getLayoutParams();
                if (!qVar.isItemRemoved() && this.f6192d == qVar.getViewLayoutPosition()) {
                    b(view);
                    return view;
                }
            }
            return null;
        }

        public void a() {
            b((View) null);
        }

        public void b(View view) {
            View f10 = f(view);
            if (f10 == null) {
                this.f6192d = -1;
            } else {
                this.f6192d = ((RecyclerView.q) f10.getLayoutParams()).getViewLayoutPosition();
            }
        }

        /* access modifiers changed from: package-private */
        public boolean c(RecyclerView.b0 b0Var) {
            int i10 = this.f6192d;
            return i10 >= 0 && i10 < b0Var.b();
        }

        /* access modifiers changed from: package-private */
        public View d(RecyclerView.w wVar) {
            if (this.f6200l != null) {
                return e();
            }
            View p10 = wVar.p(this.f6192d);
            this.f6192d += this.f6193e;
            return p10;
        }

        public View f(View view) {
            int viewLayoutPosition;
            int size = this.f6200l.size();
            View view2 = null;
            int i10 = Integer.MAX_VALUE;
            for (int i11 = 0; i11 < size; i11++) {
                View view3 = this.f6200l.get(i11).itemView;
                RecyclerView.q qVar = (RecyclerView.q) view3.getLayoutParams();
                if (view3 != view && !qVar.isItemRemoved() && (viewLayoutPosition = (qVar.getViewLayoutPosition() - this.f6192d) * this.f6193e) >= 0 && viewLayoutPosition < i10) {
                    view2 = view3;
                    if (viewLayoutPosition == 0) {
                        break;
                    }
                    i10 = viewLayoutPosition;
                }
            }
            return view2;
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    public static class d implements Parcelable {
        public static final Parcelable.Creator<d> CREATOR = new a();

        /* renamed from: a  reason: collision with root package name */
        int f6202a;

        /* renamed from: b  reason: collision with root package name */
        int f6203b;

        /* renamed from: c  reason: collision with root package name */
        boolean f6204c;

        class a implements Parcelable.Creator<d> {
            a() {
            }

            /* renamed from: a */
            public d createFromParcel(Parcel parcel) {
                return new d(parcel);
            }

            /* renamed from: b */
            public d[] newArray(int i10) {
                return new d[i10];
            }
        }

        public d() {
        }

        /* access modifiers changed from: package-private */
        public boolean a() {
            return this.f6202a >= 0;
        }

        /* access modifiers changed from: package-private */
        public void b() {
            this.f6202a = -1;
        }

        public int describeContents() {
            return 0;
        }

        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f6202a);
            parcel.writeInt(this.f6203b);
            parcel.writeInt(this.f6204c ? 1 : 0);
        }

        d(Parcel parcel) {
            this.f6202a = parcel.readInt();
            this.f6203b = parcel.readInt();
            this.f6204c = parcel.readInt() != 1 ? false : true;
        }

        @SuppressLint({"UnknownNullness"})
        public d(d dVar) {
            this.f6202a = dVar.f6202a;
            this.f6203b = dVar.f6203b;
            this.f6204c = dVar.f6204c;
        }
    }

    public LinearLayoutManager(@SuppressLint({"UnknownNullness"}) Context context) {
        this(context, 1, false);
    }

    private int computeScrollExtent(RecyclerView.b0 b0Var) {
        if (getChildCount() == 0) {
            return 0;
        }
        ensureLayoutState();
        r rVar = this.mOrientationHelper;
        View findFirstVisibleChildClosestToStart = findFirstVisibleChildClosestToStart(!this.mSmoothScrollbarEnabled, true);
        return u.a(b0Var, rVar, findFirstVisibleChildClosestToStart, findFirstVisibleChildClosestToEnd(!this.mSmoothScrollbarEnabled, true), this, this.mSmoothScrollbarEnabled);
    }

    private int computeScrollOffset(RecyclerView.b0 b0Var) {
        if (getChildCount() == 0) {
            return 0;
        }
        ensureLayoutState();
        r rVar = this.mOrientationHelper;
        View findFirstVisibleChildClosestToStart = findFirstVisibleChildClosestToStart(!this.mSmoothScrollbarEnabled, true);
        return u.b(b0Var, rVar, findFirstVisibleChildClosestToStart, findFirstVisibleChildClosestToEnd(!this.mSmoothScrollbarEnabled, true), this, this.mSmoothScrollbarEnabled, this.mShouldReverseLayout);
    }

    private int computeScrollRange(RecyclerView.b0 b0Var) {
        if (getChildCount() == 0) {
            return 0;
        }
        ensureLayoutState();
        r rVar = this.mOrientationHelper;
        View findFirstVisibleChildClosestToStart = findFirstVisibleChildClosestToStart(!this.mSmoothScrollbarEnabled, true);
        return u.c(b0Var, rVar, findFirstVisibleChildClosestToStart, findFirstVisibleChildClosestToEnd(!this.mSmoothScrollbarEnabled, true), this, this.mSmoothScrollbarEnabled);
    }

    private View findFirstPartiallyOrCompletelyInvisibleChild() {
        return findOnePartiallyOrCompletelyInvisibleChild(0, getChildCount());
    }

    private View findLastPartiallyOrCompletelyInvisibleChild() {
        return findOnePartiallyOrCompletelyInvisibleChild(getChildCount() - 1, -1);
    }

    private View findPartiallyOrCompletelyInvisibleChildClosestToEnd() {
        if (this.mShouldReverseLayout) {
            return findFirstPartiallyOrCompletelyInvisibleChild();
        }
        return findLastPartiallyOrCompletelyInvisibleChild();
    }

    private View findPartiallyOrCompletelyInvisibleChildClosestToStart() {
        if (this.mShouldReverseLayout) {
            return findLastPartiallyOrCompletelyInvisibleChild();
        }
        return findFirstPartiallyOrCompletelyInvisibleChild();
    }

    private int fixLayoutEndGap(int i10, RecyclerView.w wVar, RecyclerView.b0 b0Var, boolean z10) {
        int i11;
        int i12 = this.mOrientationHelper.i() - i10;
        if (i12 <= 0) {
            return 0;
        }
        int i13 = -scrollBy(-i12, wVar, b0Var);
        int i14 = i10 + i13;
        if (!z10 || (i11 = this.mOrientationHelper.i() - i14) <= 0) {
            return i13;
        }
        this.mOrientationHelper.r(i11);
        return i11 + i13;
    }

    private int fixLayoutStartGap(int i10, RecyclerView.w wVar, RecyclerView.b0 b0Var, boolean z10) {
        int m10;
        int m11 = i10 - this.mOrientationHelper.m();
        if (m11 <= 0) {
            return 0;
        }
        int i11 = -scrollBy(m11, wVar, b0Var);
        int i12 = i10 + i11;
        if (!z10 || (m10 = i12 - this.mOrientationHelper.m()) <= 0) {
            return i11;
        }
        this.mOrientationHelper.r(-m10);
        return i11 - m10;
    }

    private View getChildClosestToEnd() {
        return getChildAt(this.mShouldReverseLayout ? 0 : getChildCount() - 1);
    }

    private View getChildClosestToStart() {
        return getChildAt(this.mShouldReverseLayout ? getChildCount() - 1 : 0);
    }

    private void layoutForPredictiveAnimations(RecyclerView.w wVar, RecyclerView.b0 b0Var, int i10, int i11) {
        boolean z10;
        RecyclerView.w wVar2 = wVar;
        RecyclerView.b0 b0Var2 = b0Var;
        if (b0Var.g() && getChildCount() != 0 && !b0Var.e() && supportsPredictiveItemAnimations()) {
            List<RecyclerView.f0> l10 = wVar.l();
            int size = l10.size();
            int position = getPosition(getChildAt(0));
            int i12 = 0;
            int i13 = 0;
            for (int i14 = 0; i14 < size; i14++) {
                RecyclerView.f0 f0Var = l10.get(i14);
                if (!f0Var.isRemoved()) {
                    char c10 = 1;
                    if (f0Var.getLayoutPosition() < position) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (z10 != this.mShouldReverseLayout) {
                        c10 = 65535;
                    }
                    if (c10 == 65535) {
                        i12 += this.mOrientationHelper.e(f0Var.itemView);
                    } else {
                        i13 += this.mOrientationHelper.e(f0Var.itemView);
                    }
                }
            }
            this.mLayoutState.f6200l = l10;
            if (i12 > 0) {
                updateLayoutStateToFillStart(getPosition(getChildClosestToStart()), i10);
                c cVar = this.mLayoutState;
                cVar.f6196h = i12;
                cVar.f6191c = 0;
                cVar.a();
                fill(wVar2, this.mLayoutState, b0Var2, false);
            }
            if (i13 > 0) {
                updateLayoutStateToFillEnd(getPosition(getChildClosestToEnd()), i11);
                c cVar2 = this.mLayoutState;
                cVar2.f6196h = i13;
                cVar2.f6191c = 0;
                cVar2.a();
                fill(wVar2, this.mLayoutState, b0Var2, false);
            }
            this.mLayoutState.f6200l = null;
        }
    }

    private void logChildren() {
        Log.d(TAG, "internal representation of views on the screen");
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            Log.d(TAG, "item " + getPosition(childAt) + ", coord:" + this.mOrientationHelper.g(childAt));
        }
        Log.d(TAG, "==============");
    }

    private void recycleByLayoutState(RecyclerView.w wVar, c cVar) {
        if (cVar.f6189a && !cVar.f6201m) {
            int i10 = cVar.f6195g;
            int i11 = cVar.f6197i;
            if (cVar.f6194f == -1) {
                recycleViewsFromEnd(wVar, i10, i11);
            } else {
                recycleViewsFromStart(wVar, i10, i11);
            }
        }
    }

    private void recycleChildren(RecyclerView.w wVar, int i10, int i11) {
        if (i10 != i11) {
            if (i11 > i10) {
                for (int i12 = i11 - 1; i12 >= i10; i12--) {
                    removeAndRecycleViewAt(i12, wVar);
                }
                return;
            }
            while (i10 > i11) {
                removeAndRecycleViewAt(i10, wVar);
                i10--;
            }
        }
    }

    private void recycleViewsFromEnd(RecyclerView.w wVar, int i10, int i11) {
        int childCount = getChildCount();
        if (i10 >= 0) {
            int h10 = (this.mOrientationHelper.h() - i10) + i11;
            if (this.mShouldReverseLayout) {
                for (int i12 = 0; i12 < childCount; i12++) {
                    View childAt = getChildAt(i12);
                    if (this.mOrientationHelper.g(childAt) < h10 || this.mOrientationHelper.q(childAt) < h10) {
                        recycleChildren(wVar, 0, i12);
                        return;
                    }
                }
                return;
            }
            int i13 = childCount - 1;
            for (int i14 = i13; i14 >= 0; i14--) {
                View childAt2 = getChildAt(i14);
                if (this.mOrientationHelper.g(childAt2) < h10 || this.mOrientationHelper.q(childAt2) < h10) {
                    recycleChildren(wVar, i13, i14);
                    return;
                }
            }
        }
    }

    private void recycleViewsFromStart(RecyclerView.w wVar, int i10, int i11) {
        if (i10 >= 0) {
            int i12 = i10 - i11;
            int childCount = getChildCount();
            if (this.mShouldReverseLayout) {
                int i13 = childCount - 1;
                for (int i14 = i13; i14 >= 0; i14--) {
                    View childAt = getChildAt(i14);
                    if (this.mOrientationHelper.d(childAt) > i12 || this.mOrientationHelper.p(childAt) > i12) {
                        recycleChildren(wVar, i13, i14);
                        return;
                    }
                }
                return;
            }
            for (int i15 = 0; i15 < childCount; i15++) {
                View childAt2 = getChildAt(i15);
                if (this.mOrientationHelper.d(childAt2) > i12 || this.mOrientationHelper.p(childAt2) > i12) {
                    recycleChildren(wVar, 0, i15);
                    return;
                }
            }
        }
    }

    private void resolveShouldLayoutReverse() {
        if (this.mOrientation == 1 || !isLayoutRTL()) {
            this.mShouldReverseLayout = this.mReverseLayout;
        } else {
            this.mShouldReverseLayout = !this.mReverseLayout;
        }
    }

    private boolean updateAnchorFromChildren(RecyclerView.w wVar, RecyclerView.b0 b0Var, a aVar) {
        View findReferenceChild;
        boolean z10;
        boolean z11 = false;
        if (getChildCount() == 0) {
            return false;
        }
        View focusedChild = getFocusedChild();
        if (focusedChild == null || !aVar.d(focusedChild, b0Var)) {
            boolean z12 = this.mLastStackFromEnd;
            boolean z13 = this.mStackFromEnd;
            if (z12 != z13 || (findReferenceChild = findReferenceChild(wVar, b0Var, aVar.f6183d, z13)) == null) {
                return false;
            }
            aVar.b(findReferenceChild, getPosition(findReferenceChild));
            if (!b0Var.e() && supportsPredictiveItemAnimations()) {
                int g10 = this.mOrientationHelper.g(findReferenceChild);
                int d10 = this.mOrientationHelper.d(findReferenceChild);
                int m10 = this.mOrientationHelper.m();
                int i10 = this.mOrientationHelper.i();
                if (d10 > m10 || g10 >= m10) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (g10 >= i10 && d10 > i10) {
                    z11 = true;
                }
                if (z10 || z11) {
                    if (aVar.f6183d) {
                        m10 = i10;
                    }
                    aVar.f6182c = m10;
                }
            }
            return true;
        }
        aVar.c(focusedChild, getPosition(focusedChild));
        return true;
    }

    private boolean updateAnchorFromPendingData(RecyclerView.b0 b0Var, a aVar) {
        int i10;
        boolean z10;
        int i11;
        boolean z11 = false;
        if (!b0Var.e() && (i10 = this.mPendingScrollPosition) != -1) {
            if (i10 < 0 || i10 >= b0Var.b()) {
                this.mPendingScrollPosition = -1;
                this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
            } else {
                aVar.f6181b = this.mPendingScrollPosition;
                d dVar = this.mPendingSavedState;
                if (dVar != null && dVar.a()) {
                    boolean z12 = this.mPendingSavedState.f6204c;
                    aVar.f6183d = z12;
                    if (z12) {
                        aVar.f6182c = this.mOrientationHelper.i() - this.mPendingSavedState.f6203b;
                    } else {
                        aVar.f6182c = this.mOrientationHelper.m() + this.mPendingSavedState.f6203b;
                    }
                    return true;
                } else if (this.mPendingScrollPositionOffset == Integer.MIN_VALUE) {
                    View findViewByPosition = findViewByPosition(this.mPendingScrollPosition);
                    if (findViewByPosition == null) {
                        if (getChildCount() > 0) {
                            if (this.mPendingScrollPosition < getPosition(getChildAt(0))) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if (z10 == this.mShouldReverseLayout) {
                                z11 = true;
                            }
                            aVar.f6183d = z11;
                        }
                        aVar.a();
                    } else if (this.mOrientationHelper.e(findViewByPosition) > this.mOrientationHelper.n()) {
                        aVar.a();
                        return true;
                    } else if (this.mOrientationHelper.g(findViewByPosition) - this.mOrientationHelper.m() < 0) {
                        aVar.f6182c = this.mOrientationHelper.m();
                        aVar.f6183d = false;
                        return true;
                    } else if (this.mOrientationHelper.i() - this.mOrientationHelper.d(findViewByPosition) < 0) {
                        aVar.f6182c = this.mOrientationHelper.i();
                        aVar.f6183d = true;
                        return true;
                    } else {
                        if (aVar.f6183d) {
                            i11 = this.mOrientationHelper.d(findViewByPosition) + this.mOrientationHelper.o();
                        } else {
                            i11 = this.mOrientationHelper.g(findViewByPosition);
                        }
                        aVar.f6182c = i11;
                    }
                    return true;
                } else {
                    boolean z13 = this.mShouldReverseLayout;
                    aVar.f6183d = z13;
                    if (z13) {
                        aVar.f6182c = this.mOrientationHelper.i() - this.mPendingScrollPositionOffset;
                    } else {
                        aVar.f6182c = this.mOrientationHelper.m() + this.mPendingScrollPositionOffset;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    private void updateAnchorInfoForLayout(RecyclerView.w wVar, RecyclerView.b0 b0Var, a aVar) {
        int i10;
        if (!updateAnchorFromPendingData(b0Var, aVar) && !updateAnchorFromChildren(wVar, b0Var, aVar)) {
            aVar.a();
            if (this.mStackFromEnd) {
                i10 = b0Var.b() - 1;
            } else {
                i10 = 0;
            }
            aVar.f6181b = i10;
        }
    }

    private void updateLayoutState(int i10, int i11, boolean z10, RecyclerView.b0 b0Var) {
        int i12;
        int i13;
        this.mLayoutState.f6201m = resolveIsInfinite();
        this.mLayoutState.f6194f = i10;
        int[] iArr = this.mReusableIntPair;
        boolean z11 = false;
        iArr[0] = 0;
        int i14 = 1;
        iArr[1] = 0;
        calculateExtraLayoutSpace(b0Var, iArr);
        int max = Math.max(0, this.mReusableIntPair[0]);
        int max2 = Math.max(0, this.mReusableIntPair[1]);
        if (i10 == 1) {
            z11 = true;
        }
        c cVar = this.mLayoutState;
        if (z11) {
            i12 = max2;
        } else {
            i12 = max;
        }
        cVar.f6196h = i12;
        if (!z11) {
            max = max2;
        }
        cVar.f6197i = max;
        if (z11) {
            cVar.f6196h = i12 + this.mOrientationHelper.j();
            View childClosestToEnd = getChildClosestToEnd();
            c cVar2 = this.mLayoutState;
            if (this.mShouldReverseLayout) {
                i14 = -1;
            }
            cVar2.f6193e = i14;
            int position = getPosition(childClosestToEnd);
            c cVar3 = this.mLayoutState;
            cVar2.f6192d = position + cVar3.f6193e;
            cVar3.f6190b = this.mOrientationHelper.d(childClosestToEnd);
            i13 = this.mOrientationHelper.d(childClosestToEnd) - this.mOrientationHelper.i();
        } else {
            View childClosestToStart = getChildClosestToStart();
            this.mLayoutState.f6196h += this.mOrientationHelper.m();
            c cVar4 = this.mLayoutState;
            if (!this.mShouldReverseLayout) {
                i14 = -1;
            }
            cVar4.f6193e = i14;
            int position2 = getPosition(childClosestToStart);
            c cVar5 = this.mLayoutState;
            cVar4.f6192d = position2 + cVar5.f6193e;
            cVar5.f6190b = this.mOrientationHelper.g(childClosestToStart);
            i13 = (-this.mOrientationHelper.g(childClosestToStart)) + this.mOrientationHelper.m();
        }
        c cVar6 = this.mLayoutState;
        cVar6.f6191c = i11;
        if (z10) {
            cVar6.f6191c = i11 - i13;
        }
        cVar6.f6195g = i13;
    }

    private void updateLayoutStateToFillEnd(a aVar) {
        updateLayoutStateToFillEnd(aVar.f6181b, aVar.f6182c);
    }

    private void updateLayoutStateToFillStart(a aVar) {
        updateLayoutStateToFillStart(aVar.f6181b, aVar.f6182c);
    }

    @SuppressLint({"UnknownNullness"})
    public void assertNotInLayoutOrScroll(String str) {
        if (this.mPendingSavedState == null) {
            super.assertNotInLayoutOrScroll(str);
        }
    }

    /* access modifiers changed from: protected */
    public void calculateExtraLayoutSpace(@NonNull RecyclerView.b0 b0Var, @NonNull int[] iArr) {
        int i10;
        int extraLayoutSpace = getExtraLayoutSpace(b0Var);
        if (this.mLayoutState.f6194f == -1) {
            i10 = 0;
        } else {
            i10 = extraLayoutSpace;
            extraLayoutSpace = 0;
        }
        iArr[0] = extraLayoutSpace;
        iArr[1] = i10;
    }

    public boolean canScrollHorizontally() {
        return this.mOrientation == 0;
    }

    public boolean canScrollVertically() {
        return this.mOrientation == 1;
    }

    @SuppressLint({"UnknownNullness"})
    public void collectAdjacentPrefetchPositions(int i10, int i11, RecyclerView.b0 b0Var, RecyclerView.p.c cVar) {
        int i12;
        if (this.mOrientation != 0) {
            i10 = i11;
        }
        if (getChildCount() != 0 && i10 != 0) {
            ensureLayoutState();
            if (i10 > 0) {
                i12 = 1;
            } else {
                i12 = -1;
            }
            updateLayoutState(i12, Math.abs(i10), true, b0Var);
            collectPrefetchPositionsForLayoutState(b0Var, this.mLayoutState, cVar);
        }
    }

    @SuppressLint({"UnknownNullness"})
    public void collectInitialPrefetchPositions(int i10, RecyclerView.p.c cVar) {
        boolean z10;
        int i11;
        d dVar = this.mPendingSavedState;
        int i12 = -1;
        if (dVar == null || !dVar.a()) {
            resolveShouldLayoutReverse();
            z10 = this.mShouldReverseLayout;
            i11 = this.mPendingScrollPosition;
            if (i11 == -1) {
                if (z10) {
                    i11 = i10 - 1;
                } else {
                    i11 = 0;
                }
            }
        } else {
            d dVar2 = this.mPendingSavedState;
            z10 = dVar2.f6204c;
            i11 = dVar2.f6202a;
        }
        if (!z10) {
            i12 = 1;
        }
        for (int i13 = 0; i13 < this.mInitialPrefetchItemCount && i11 >= 0 && i11 < i10; i13++) {
            cVar.a(i11, 0);
            i11 += i12;
        }
    }

    /* access modifiers changed from: package-private */
    public void collectPrefetchPositionsForLayoutState(RecyclerView.b0 b0Var, c cVar, RecyclerView.p.c cVar2) {
        int i10 = cVar.f6192d;
        if (i10 >= 0 && i10 < b0Var.b()) {
            cVar2.a(i10, Math.max(0, cVar.f6195g));
        }
    }

    @SuppressLint({"UnknownNullness"})
    public int computeHorizontalScrollExtent(RecyclerView.b0 b0Var) {
        return computeScrollExtent(b0Var);
    }

    @SuppressLint({"UnknownNullness"})
    public int computeHorizontalScrollOffset(RecyclerView.b0 b0Var) {
        return computeScrollOffset(b0Var);
    }

    @SuppressLint({"UnknownNullness"})
    public int computeHorizontalScrollRange(RecyclerView.b0 b0Var) {
        return computeScrollRange(b0Var);
    }

    @SuppressLint({"UnknownNullness"})
    public PointF computeScrollVectorForPosition(int i10) {
        if (getChildCount() == 0) {
            return null;
        }
        boolean z10 = false;
        int i11 = 1;
        if (i10 < getPosition(getChildAt(0))) {
            z10 = true;
        }
        if (z10 != this.mShouldReverseLayout) {
            i11 = -1;
        }
        if (this.mOrientation == 0) {
            return new PointF((float) i11, 0.0f);
        }
        return new PointF(0.0f, (float) i11);
    }

    @SuppressLint({"UnknownNullness"})
    public int computeVerticalScrollExtent(RecyclerView.b0 b0Var) {
        return computeScrollExtent(b0Var);
    }

    @SuppressLint({"UnknownNullness"})
    public int computeVerticalScrollOffset(RecyclerView.b0 b0Var) {
        return computeScrollOffset(b0Var);
    }

    @SuppressLint({"UnknownNullness"})
    public int computeVerticalScrollRange(RecyclerView.b0 b0Var) {
        return computeScrollRange(b0Var);
    }

    /* access modifiers changed from: package-private */
    public int convertFocusDirectionToLayoutDirection(int i10) {
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 17) {
                    if (i10 != 33) {
                        if (i10 != 66) {
                            if (i10 == 130 && this.mOrientation == 1) {
                                return 1;
                            }
                            return Integer.MIN_VALUE;
                        } else if (this.mOrientation == 0) {
                            return 1;
                        } else {
                            return Integer.MIN_VALUE;
                        }
                    } else if (this.mOrientation == 1) {
                        return -1;
                    } else {
                        return Integer.MIN_VALUE;
                    }
                } else if (this.mOrientation == 0) {
                    return -1;
                } else {
                    return Integer.MIN_VALUE;
                }
            } else if (this.mOrientation != 1 && isLayoutRTL()) {
                return -1;
            } else {
                return 1;
            }
        } else if (this.mOrientation != 1 && isLayoutRTL()) {
            return 1;
        } else {
            return -1;
        }
    }

    /* access modifiers changed from: package-private */
    public c createLayoutState() {
        return new c();
    }

    /* access modifiers changed from: package-private */
    public void ensureLayoutState() {
        if (this.mLayoutState == null) {
            this.mLayoutState = createLayoutState();
        }
    }

    /* access modifiers changed from: package-private */
    public int fill(RecyclerView.w wVar, c cVar, RecyclerView.b0 b0Var, boolean z10) {
        int i10 = cVar.f6191c;
        int i11 = cVar.f6195g;
        if (i11 != Integer.MIN_VALUE) {
            if (i10 < 0) {
                cVar.f6195g = i11 + i10;
            }
            recycleByLayoutState(wVar, cVar);
        }
        int i12 = cVar.f6191c + cVar.f6196h;
        b bVar = this.mLayoutChunkResult;
        while (true) {
            if ((!cVar.f6201m && i12 <= 0) || !cVar.c(b0Var)) {
                break;
            }
            bVar.a();
            layoutChunk(wVar, b0Var, cVar, bVar);
            if (!bVar.f6186b) {
                cVar.f6190b += bVar.f6185a * cVar.f6194f;
                if (!bVar.f6187c || cVar.f6200l != null || !b0Var.e()) {
                    int i13 = cVar.f6191c;
                    int i14 = bVar.f6185a;
                    cVar.f6191c = i13 - i14;
                    i12 -= i14;
                }
                int i15 = cVar.f6195g;
                if (i15 != Integer.MIN_VALUE) {
                    int i16 = i15 + bVar.f6185a;
                    cVar.f6195g = i16;
                    int i17 = cVar.f6191c;
                    if (i17 < 0) {
                        cVar.f6195g = i16 + i17;
                    }
                    recycleByLayoutState(wVar, cVar);
                }
                if (z10 && bVar.f6188d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i10 - cVar.f6191c;
    }

    public int findFirstCompletelyVisibleItemPosition() {
        View findOneVisibleChild = findOneVisibleChild(0, getChildCount(), true, false);
        if (findOneVisibleChild == null) {
            return -1;
        }
        return getPosition(findOneVisibleChild);
    }

    /* access modifiers changed from: package-private */
    public View findFirstVisibleChildClosestToEnd(boolean z10, boolean z11) {
        if (this.mShouldReverseLayout) {
            return findOneVisibleChild(0, getChildCount(), z10, z11);
        }
        return findOneVisibleChild(getChildCount() - 1, -1, z10, z11);
    }

    /* access modifiers changed from: package-private */
    public View findFirstVisibleChildClosestToStart(boolean z10, boolean z11) {
        if (this.mShouldReverseLayout) {
            return findOneVisibleChild(getChildCount() - 1, -1, z10, z11);
        }
        return findOneVisibleChild(0, getChildCount(), z10, z11);
    }

    public int findFirstVisibleItemPosition() {
        View findOneVisibleChild = findOneVisibleChild(0, getChildCount(), false, true);
        if (findOneVisibleChild == null) {
            return -1;
        }
        return getPosition(findOneVisibleChild);
    }

    public int findLastCompletelyVisibleItemPosition() {
        View findOneVisibleChild = findOneVisibleChild(getChildCount() - 1, -1, true, false);
        if (findOneVisibleChild == null) {
            return -1;
        }
        return getPosition(findOneVisibleChild);
    }

    public int findLastVisibleItemPosition() {
        View findOneVisibleChild = findOneVisibleChild(getChildCount() - 1, -1, false, true);
        if (findOneVisibleChild == null) {
            return -1;
        }
        return getPosition(findOneVisibleChild);
    }

    /* access modifiers changed from: package-private */
    public View findOnePartiallyOrCompletelyInvisibleChild(int i10, int i11) {
        char c10;
        int i12;
        int i13;
        ensureLayoutState();
        if (i11 > i10) {
            c10 = 1;
        } else if (i11 < i10) {
            c10 = 65535;
        } else {
            c10 = 0;
        }
        if (c10 == 0) {
            return getChildAt(i10);
        }
        if (this.mOrientationHelper.g(getChildAt(i10)) < this.mOrientationHelper.m()) {
            i13 = 16644;
            i12 = 16388;
        } else {
            i13 = 4161;
            i12 = 4097;
        }
        if (this.mOrientation == 0) {
            return this.mHorizontalBoundCheck.a(i10, i11, i13, i12);
        }
        return this.mVerticalBoundCheck.a(i10, i11, i13, i12);
    }

    /* access modifiers changed from: package-private */
    public View findOneVisibleChild(int i10, int i11, boolean z10, boolean z11) {
        int i12;
        ensureLayoutState();
        int i13 = 320;
        if (z10) {
            i12 = 24579;
        } else {
            i12 = 320;
        }
        if (!z11) {
            i13 = 0;
        }
        if (this.mOrientation == 0) {
            return this.mHorizontalBoundCheck.a(i10, i11, i12, i13);
        }
        return this.mVerticalBoundCheck.a(i10, i11, i12, i13);
    }

    /* access modifiers changed from: package-private */
    public View findReferenceChild(RecyclerView.w wVar, RecyclerView.b0 b0Var, boolean z10, boolean z11) {
        int i10;
        int i11;
        boolean z12;
        boolean z13;
        ensureLayoutState();
        int childCount = getChildCount();
        int i12 = -1;
        if (z11) {
            i11 = getChildCount() - 1;
            i10 = -1;
        } else {
            i12 = childCount;
            i11 = 0;
            i10 = 1;
        }
        int b10 = b0Var.b();
        int m10 = this.mOrientationHelper.m();
        int i13 = this.mOrientationHelper.i();
        View view = null;
        View view2 = null;
        View view3 = null;
        while (i11 != i12) {
            View childAt = getChildAt(i11);
            int position = getPosition(childAt);
            int g10 = this.mOrientationHelper.g(childAt);
            int d10 = this.mOrientationHelper.d(childAt);
            if (position >= 0 && position < b10) {
                if (!((RecyclerView.q) childAt.getLayoutParams()).isItemRemoved()) {
                    if (d10 > m10 || g10 >= m10) {
                        z12 = false;
                    } else {
                        z12 = true;
                    }
                    if (g10 < i13 || d10 <= i13) {
                        z13 = false;
                    } else {
                        z13 = true;
                    }
                    if (!z12 && !z13) {
                        return childAt;
                    }
                    if (z10) {
                        if (!z13) {
                            if (view != null) {
                            }
                            view = childAt;
                        }
                    } else if (!z12) {
                        if (view != null) {
                        }
                        view = childAt;
                    }
                    view2 = childAt;
                } else if (view3 == null) {
                    view3 = childAt;
                }
            }
            i11 += i10;
        }
        if (view != null) {
            return view;
        }
        if (view2 != null) {
            return view2;
        }
        return view3;
    }

    @SuppressLint({"UnknownNullness"})
    public View findViewByPosition(int i10) {
        int childCount = getChildCount();
        if (childCount == 0) {
            return null;
        }
        int position = i10 - getPosition(getChildAt(0));
        if (position >= 0 && position < childCount) {
            View childAt = getChildAt(position);
            if (getPosition(childAt) == i10) {
                return childAt;
            }
        }
        return super.findViewByPosition(i10);
    }

    @SuppressLint({"UnknownNullness"})
    public RecyclerView.q generateDefaultLayoutParams() {
        return new RecyclerView.q(-2, -2);
    }

    /* access modifiers changed from: protected */
    @Deprecated
    public int getExtraLayoutSpace(RecyclerView.b0 b0Var) {
        if (b0Var.d()) {
            return this.mOrientationHelper.n();
        }
        return 0;
    }

    public int getInitialPrefetchItemCount() {
        return this.mInitialPrefetchItemCount;
    }

    public int getOrientation() {
        return this.mOrientation;
    }

    public boolean getRecycleChildrenOnDetach() {
        return this.mRecycleChildrenOnDetach;
    }

    public boolean getReverseLayout() {
        return this.mReverseLayout;
    }

    public boolean getStackFromEnd() {
        return this.mStackFromEnd;
    }

    public boolean isAutoMeasureEnabled() {
        return true;
    }

    /* access modifiers changed from: protected */
    public boolean isLayoutRTL() {
        return getLayoutDirection() == 1;
    }

    public boolean isSmoothScrollbarEnabled() {
        return this.mSmoothScrollbarEnabled;
    }

    /* access modifiers changed from: package-private */
    public void layoutChunk(RecyclerView.w wVar, RecyclerView.b0 b0Var, c cVar, b bVar) {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        boolean z10;
        boolean z11;
        View d10 = cVar.d(wVar);
        if (d10 == null) {
            bVar.f6186b = true;
            return;
        }
        RecyclerView.q qVar = (RecyclerView.q) d10.getLayoutParams();
        if (cVar.f6200l == null) {
            boolean z12 = this.mShouldReverseLayout;
            if (cVar.f6194f == -1) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z12 == z11) {
                addView(d10);
            } else {
                addView(d10, 0);
            }
        } else {
            boolean z13 = this.mShouldReverseLayout;
            if (cVar.f6194f == -1) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z13 == z10) {
                addDisappearingView(d10);
            } else {
                addDisappearingView(d10, 0);
            }
        }
        measureChildWithMargins(d10, 0, 0);
        bVar.f6185a = this.mOrientationHelper.e(d10);
        if (this.mOrientation == 1) {
            if (isLayoutRTL()) {
                i14 = getWidth() - getPaddingRight();
                i13 = i14 - this.mOrientationHelper.f(d10);
            } else {
                i13 = getPaddingLeft();
                i14 = this.mOrientationHelper.f(d10) + i13;
            }
            if (cVar.f6194f == -1) {
                int i15 = cVar.f6190b;
                i10 = i15;
                i11 = i14;
                i12 = i15 - bVar.f6185a;
            } else {
                int i16 = cVar.f6190b;
                i12 = i16;
                i11 = i14;
                i10 = bVar.f6185a + i16;
            }
        } else {
            int paddingTop = getPaddingTop();
            int f10 = this.mOrientationHelper.f(d10) + paddingTop;
            if (cVar.f6194f == -1) {
                int i17 = cVar.f6190b;
                i11 = i17;
                i12 = paddingTop;
                i10 = f10;
                i13 = i17 - bVar.f6185a;
            } else {
                int i18 = cVar.f6190b;
                i12 = paddingTop;
                i11 = bVar.f6185a + i18;
                i10 = f10;
                i13 = i18;
            }
        }
        layoutDecoratedWithMargins(d10, i13, i12, i11, i10);
        if (qVar.isItemRemoved() || qVar.isItemChanged()) {
            bVar.f6187c = true;
        }
        bVar.f6188d = d10.hasFocusable();
    }

    /* access modifiers changed from: package-private */
    public void onAnchorReady(RecyclerView.w wVar, RecyclerView.b0 b0Var, a aVar, int i10) {
    }

    @SuppressLint({"UnknownNullness"})
    public void onDetachedFromWindow(RecyclerView recyclerView, RecyclerView.w wVar) {
        super.onDetachedFromWindow(recyclerView, wVar);
        if (this.mRecycleChildrenOnDetach) {
            removeAndRecycleAllViews(wVar);
            wVar.d();
        }
    }

    @SuppressLint({"UnknownNullness"})
    public View onFocusSearchFailed(View view, int i10, RecyclerView.w wVar, RecyclerView.b0 b0Var) {
        int convertFocusDirectionToLayoutDirection;
        View view2;
        View view3;
        resolveShouldLayoutReverse();
        if (getChildCount() == 0 || (convertFocusDirectionToLayoutDirection = convertFocusDirectionToLayoutDirection(i10)) == Integer.MIN_VALUE) {
            return null;
        }
        ensureLayoutState();
        updateLayoutState(convertFocusDirectionToLayoutDirection, (int) (((float) this.mOrientationHelper.n()) * MAX_SCROLL_FACTOR), false, b0Var);
        c cVar = this.mLayoutState;
        cVar.f6195g = Integer.MIN_VALUE;
        cVar.f6189a = false;
        fill(wVar, cVar, b0Var, true);
        if (convertFocusDirectionToLayoutDirection == -1) {
            view2 = findPartiallyOrCompletelyInvisibleChildClosestToStart();
        } else {
            view2 = findPartiallyOrCompletelyInvisibleChildClosestToEnd();
        }
        if (convertFocusDirectionToLayoutDirection == -1) {
            view3 = getChildClosestToStart();
        } else {
            view3 = getChildClosestToEnd();
        }
        if (!view3.hasFocusable()) {
            return view2;
        }
        if (view2 == null) {
            return null;
        }
        return view3;
    }

    @SuppressLint({"UnknownNullness"})
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (getChildCount() > 0) {
            accessibilityEvent.setFromIndex(findFirstVisibleItemPosition());
            accessibilityEvent.setToIndex(findLastVisibleItemPosition());
        }
    }

    @SuppressLint({"UnknownNullness"})
    public void onLayoutChildren(RecyclerView.w wVar, RecyclerView.b0 b0Var) {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        View findViewByPosition;
        int i17;
        int i18;
        int i19 = -1;
        if (!(this.mPendingSavedState == null && this.mPendingScrollPosition == -1) && b0Var.b() == 0) {
            removeAndRecycleAllViews(wVar);
            return;
        }
        d dVar = this.mPendingSavedState;
        if (dVar != null && dVar.a()) {
            this.mPendingScrollPosition = this.mPendingSavedState.f6202a;
        }
        ensureLayoutState();
        this.mLayoutState.f6189a = false;
        resolveShouldLayoutReverse();
        View focusedChild = getFocusedChild();
        a aVar = this.mAnchorInfo;
        if (!aVar.f6184e || this.mPendingScrollPosition != -1 || this.mPendingSavedState != null) {
            aVar.e();
            a aVar2 = this.mAnchorInfo;
            aVar2.f6183d = this.mShouldReverseLayout ^ this.mStackFromEnd;
            updateAnchorInfoForLayout(wVar, b0Var, aVar2);
            this.mAnchorInfo.f6184e = true;
        } else if (focusedChild != null && (this.mOrientationHelper.g(focusedChild) >= this.mOrientationHelper.i() || this.mOrientationHelper.d(focusedChild) <= this.mOrientationHelper.m())) {
            this.mAnchorInfo.c(focusedChild, getPosition(focusedChild));
        }
        c cVar = this.mLayoutState;
        if (cVar.f6199k >= 0) {
            i10 = 1;
        } else {
            i10 = -1;
        }
        cVar.f6194f = i10;
        int[] iArr = this.mReusableIntPair;
        iArr[0] = 0;
        iArr[1] = 0;
        calculateExtraLayoutSpace(b0Var, iArr);
        int max = Math.max(0, this.mReusableIntPair[0]) + this.mOrientationHelper.m();
        int max2 = Math.max(0, this.mReusableIntPair[1]) + this.mOrientationHelper.j();
        if (!(!b0Var.e() || (i16 = this.mPendingScrollPosition) == -1 || this.mPendingScrollPositionOffset == Integer.MIN_VALUE || (findViewByPosition = findViewByPosition(i16)) == null)) {
            if (this.mShouldReverseLayout) {
                i17 = this.mOrientationHelper.i() - this.mOrientationHelper.d(findViewByPosition);
                i18 = this.mPendingScrollPositionOffset;
            } else {
                i18 = this.mOrientationHelper.g(findViewByPosition) - this.mOrientationHelper.m();
                i17 = this.mPendingScrollPositionOffset;
            }
            int i20 = i17 - i18;
            if (i20 > 0) {
                max += i20;
            } else {
                max2 -= i20;
            }
        }
        a aVar3 = this.mAnchorInfo;
        if (!aVar3.f6183d ? !this.mShouldReverseLayout : this.mShouldReverseLayout) {
            i19 = 1;
        }
        onAnchorReady(wVar, b0Var, aVar3, i19);
        detachAndScrapAttachedViews(wVar);
        this.mLayoutState.f6201m = resolveIsInfinite();
        this.mLayoutState.f6198j = b0Var.e();
        this.mLayoutState.f6197i = 0;
        a aVar4 = this.mAnchorInfo;
        if (aVar4.f6183d) {
            updateLayoutStateToFillStart(aVar4);
            c cVar2 = this.mLayoutState;
            cVar2.f6196h = max;
            fill(wVar, cVar2, b0Var, false);
            c cVar3 = this.mLayoutState;
            i12 = cVar3.f6190b;
            int i21 = cVar3.f6192d;
            int i22 = cVar3.f6191c;
            if (i22 > 0) {
                max2 += i22;
            }
            updateLayoutStateToFillEnd(this.mAnchorInfo);
            c cVar4 = this.mLayoutState;
            cVar4.f6196h = max2;
            cVar4.f6192d += cVar4.f6193e;
            fill(wVar, cVar4, b0Var, false);
            c cVar5 = this.mLayoutState;
            i11 = cVar5.f6190b;
            int i23 = cVar5.f6191c;
            if (i23 > 0) {
                updateLayoutStateToFillStart(i21, i12);
                c cVar6 = this.mLayoutState;
                cVar6.f6196h = i23;
                fill(wVar, cVar6, b0Var, false);
                i12 = this.mLayoutState.f6190b;
            }
        } else {
            updateLayoutStateToFillEnd(aVar4);
            c cVar7 = this.mLayoutState;
            cVar7.f6196h = max2;
            fill(wVar, cVar7, b0Var, false);
            c cVar8 = this.mLayoutState;
            i11 = cVar8.f6190b;
            int i24 = cVar8.f6192d;
            int i25 = cVar8.f6191c;
            if (i25 > 0) {
                max += i25;
            }
            updateLayoutStateToFillStart(this.mAnchorInfo);
            c cVar9 = this.mLayoutState;
            cVar9.f6196h = max;
            cVar9.f6192d += cVar9.f6193e;
            fill(wVar, cVar9, b0Var, false);
            c cVar10 = this.mLayoutState;
            i12 = cVar10.f6190b;
            int i26 = cVar10.f6191c;
            if (i26 > 0) {
                updateLayoutStateToFillEnd(i24, i11);
                c cVar11 = this.mLayoutState;
                cVar11.f6196h = i26;
                fill(wVar, cVar11, b0Var, false);
                i11 = this.mLayoutState.f6190b;
            }
        }
        if (getChildCount() > 0) {
            if (this.mShouldReverseLayout ^ this.mStackFromEnd) {
                int fixLayoutEndGap = fixLayoutEndGap(i11, wVar, b0Var, true);
                i14 = i12 + fixLayoutEndGap;
                i13 = i11 + fixLayoutEndGap;
                i15 = fixLayoutStartGap(i14, wVar, b0Var, false);
            } else {
                int fixLayoutStartGap = fixLayoutStartGap(i12, wVar, b0Var, true);
                i14 = i12 + fixLayoutStartGap;
                i13 = i11 + fixLayoutStartGap;
                i15 = fixLayoutEndGap(i13, wVar, b0Var, false);
            }
            i12 = i14 + i15;
            i11 = i13 + i15;
        }
        layoutForPredictiveAnimations(wVar, b0Var, i12, i11);
        if (!b0Var.e()) {
            this.mOrientationHelper.s();
        } else {
            this.mAnchorInfo.e();
        }
        this.mLastStackFromEnd = this.mStackFromEnd;
    }

    @SuppressLint({"UnknownNullness"})
    public void onLayoutCompleted(RecyclerView.b0 b0Var) {
        super.onLayoutCompleted(b0Var);
        this.mPendingSavedState = null;
        this.mPendingScrollPosition = -1;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        this.mAnchorInfo.e();
    }

    @SuppressLint({"UnknownNullness"})
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof d) {
            d dVar = (d) parcelable;
            this.mPendingSavedState = dVar;
            if (this.mPendingScrollPosition != -1) {
                dVar.b();
            }
            requestLayout();
        }
    }

    @SuppressLint({"UnknownNullness"})
    public Parcelable onSaveInstanceState() {
        if (this.mPendingSavedState != null) {
            return new d(this.mPendingSavedState);
        }
        d dVar = new d();
        if (getChildCount() > 0) {
            ensureLayoutState();
            boolean z10 = this.mLastStackFromEnd ^ this.mShouldReverseLayout;
            dVar.f6204c = z10;
            if (z10) {
                View childClosestToEnd = getChildClosestToEnd();
                dVar.f6203b = this.mOrientationHelper.i() - this.mOrientationHelper.d(childClosestToEnd);
                dVar.f6202a = getPosition(childClosestToEnd);
            } else {
                View childClosestToStart = getChildClosestToStart();
                dVar.f6202a = getPosition(childClosestToStart);
                dVar.f6203b = this.mOrientationHelper.g(childClosestToStart) - this.mOrientationHelper.m();
            }
        } else {
            dVar.b();
        }
        return dVar;
    }

    public void prepareForDrop(@NonNull View view, @NonNull View view2, int i10, int i11) {
        char c10;
        assertNotInLayoutOrScroll("Cannot drop a view during a scroll or layout calculation");
        ensureLayoutState();
        resolveShouldLayoutReverse();
        int position = getPosition(view);
        int position2 = getPosition(view2);
        if (position < position2) {
            c10 = 1;
        } else {
            c10 = 65535;
        }
        if (this.mShouldReverseLayout) {
            if (c10 == 1) {
                scrollToPositionWithOffset(position2, this.mOrientationHelper.i() - (this.mOrientationHelper.g(view2) + this.mOrientationHelper.e(view)));
            } else {
                scrollToPositionWithOffset(position2, this.mOrientationHelper.i() - this.mOrientationHelper.d(view2));
            }
        } else if (c10 == 65535) {
            scrollToPositionWithOffset(position2, this.mOrientationHelper.g(view2));
        } else {
            scrollToPositionWithOffset(position2, this.mOrientationHelper.d(view2) - this.mOrientationHelper.e(view));
        }
    }

    /* access modifiers changed from: package-private */
    public boolean resolveIsInfinite() {
        if (this.mOrientationHelper.k() == 0 && this.mOrientationHelper.h() == 0) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: package-private */
    public int scrollBy(int i10, RecyclerView.w wVar, RecyclerView.b0 b0Var) {
        int i11;
        if (getChildCount() == 0 || i10 == 0) {
            return 0;
        }
        ensureLayoutState();
        this.mLayoutState.f6189a = true;
        if (i10 > 0) {
            i11 = 1;
        } else {
            i11 = -1;
        }
        int abs = Math.abs(i10);
        updateLayoutState(i11, abs, true, b0Var);
        c cVar = this.mLayoutState;
        int fill = cVar.f6195g + fill(wVar, cVar, b0Var, false);
        if (fill < 0) {
            return 0;
        }
        if (abs > fill) {
            i10 = i11 * fill;
        }
        this.mOrientationHelper.r(-i10);
        this.mLayoutState.f6199k = i10;
        return i10;
    }

    @SuppressLint({"UnknownNullness"})
    public int scrollHorizontallyBy(int i10, RecyclerView.w wVar, RecyclerView.b0 b0Var) {
        if (this.mOrientation == 1) {
            return 0;
        }
        return scrollBy(i10, wVar, b0Var);
    }

    public void scrollToPosition(int i10) {
        this.mPendingScrollPosition = i10;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        d dVar = this.mPendingSavedState;
        if (dVar != null) {
            dVar.b();
        }
        requestLayout();
    }

    public void scrollToPositionWithOffset(int i10, int i11) {
        this.mPendingScrollPosition = i10;
        this.mPendingScrollPositionOffset = i11;
        d dVar = this.mPendingSavedState;
        if (dVar != null) {
            dVar.b();
        }
        requestLayout();
    }

    @SuppressLint({"UnknownNullness"})
    public int scrollVerticallyBy(int i10, RecyclerView.w wVar, RecyclerView.b0 b0Var) {
        if (this.mOrientation == 0) {
            return 0;
        }
        return scrollBy(i10, wVar, b0Var);
    }

    public void setInitialPrefetchItemCount(int i10) {
        this.mInitialPrefetchItemCount = i10;
    }

    public void setOrientation(int i10) {
        if (i10 == 0 || i10 == 1) {
            assertNotInLayoutOrScroll((String) null);
            if (i10 != this.mOrientation || this.mOrientationHelper == null) {
                r b10 = r.b(this, i10);
                this.mOrientationHelper = b10;
                this.mAnchorInfo.f6180a = b10;
                this.mOrientation = i10;
                requestLayout();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("invalid orientation:" + i10);
    }

    public void setRecycleChildrenOnDetach(boolean z10) {
        this.mRecycleChildrenOnDetach = z10;
    }

    public void setReverseLayout(boolean z10) {
        assertNotInLayoutOrScroll((String) null);
        if (z10 != this.mReverseLayout) {
            this.mReverseLayout = z10;
            requestLayout();
        }
    }

    public void setSmoothScrollbarEnabled(boolean z10) {
        this.mSmoothScrollbarEnabled = z10;
    }

    public void setStackFromEnd(boolean z10) {
        assertNotInLayoutOrScroll((String) null);
        if (this.mStackFromEnd != z10) {
            this.mStackFromEnd = z10;
            requestLayout();
        }
    }

    /* access modifiers changed from: package-private */
    public boolean shouldMeasureTwice() {
        if (getHeightMode() == 1073741824 || getWidthMode() == 1073741824 || !hasFlexibleChildInBothOrientations()) {
            return false;
        }
        return true;
    }

    @SuppressLint({"UnknownNullness"})
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.b0 b0Var, int i10) {
        m mVar = new m(recyclerView.getContext());
        mVar.setTargetPosition(i10);
        startSmoothScroll(mVar);
    }

    public boolean supportsPredictiveItemAnimations() {
        return this.mPendingSavedState == null && this.mLastStackFromEnd == this.mStackFromEnd;
    }

    /* access modifiers changed from: package-private */
    public void validateChildOrder() {
        Log.d(TAG, "validating child count " + getChildCount());
        boolean z10 = true;
        if (getChildCount() >= 1) {
            int position = getPosition(getChildAt(0));
            int g10 = this.mOrientationHelper.g(getChildAt(0));
            if (this.mShouldReverseLayout) {
                int i10 = 1;
                while (i10 < getChildCount()) {
                    View childAt = getChildAt(i10);
                    int position2 = getPosition(childAt);
                    int g11 = this.mOrientationHelper.g(childAt);
                    if (position2 < position) {
                        logChildren();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("detected invalid position. loc invalid? ");
                        if (g11 >= g10) {
                            z10 = false;
                        }
                        sb2.append(z10);
                        throw new RuntimeException(sb2.toString());
                    } else if (g11 <= g10) {
                        i10++;
                    } else {
                        logChildren();
                        throw new RuntimeException("detected invalid location");
                    }
                }
                return;
            }
            int i11 = 1;
            while (i11 < getChildCount()) {
                View childAt2 = getChildAt(i11);
                int position3 = getPosition(childAt2);
                int g12 = this.mOrientationHelper.g(childAt2);
                if (position3 < position) {
                    logChildren();
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append("detected invalid position. loc invalid? ");
                    if (g12 >= g10) {
                        z10 = false;
                    }
                    sb3.append(z10);
                    throw new RuntimeException(sb3.toString());
                } else if (g12 >= g10) {
                    i11++;
                } else {
                    logChildren();
                    throw new RuntimeException("detected invalid location");
                }
            }
        }
    }

    public LinearLayoutManager(@SuppressLint({"UnknownNullness"}) Context context, int i10, boolean z10) {
        this.mOrientation = 1;
        this.mReverseLayout = false;
        this.mShouldReverseLayout = false;
        this.mStackFromEnd = false;
        this.mSmoothScrollbarEnabled = true;
        this.mPendingScrollPosition = -1;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        this.mPendingSavedState = null;
        this.mAnchorInfo = new a();
        this.mLayoutChunkResult = new b();
        this.mInitialPrefetchItemCount = 2;
        this.mReusableIntPair = new int[2];
        setOrientation(i10);
        setReverseLayout(z10);
    }

    private void updateLayoutStateToFillEnd(int i10, int i11) {
        this.mLayoutState.f6191c = this.mOrientationHelper.i() - i11;
        c cVar = this.mLayoutState;
        cVar.f6193e = this.mShouldReverseLayout ? -1 : 1;
        cVar.f6192d = i10;
        cVar.f6194f = 1;
        cVar.f6190b = i11;
        cVar.f6195g = Integer.MIN_VALUE;
    }

    private void updateLayoutStateToFillStart(int i10, int i11) {
        this.mLayoutState.f6191c = i11 - this.mOrientationHelper.m();
        c cVar = this.mLayoutState;
        cVar.f6192d = i10;
        cVar.f6193e = this.mShouldReverseLayout ? 1 : -1;
        cVar.f6194f = -1;
        cVar.f6190b = i11;
        cVar.f6195g = Integer.MIN_VALUE;
    }

    @SuppressLint({"UnknownNullness"})
    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        this.mOrientation = 1;
        this.mReverseLayout = false;
        this.mShouldReverseLayout = false;
        this.mStackFromEnd = false;
        this.mSmoothScrollbarEnabled = true;
        this.mPendingScrollPosition = -1;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        this.mPendingSavedState = null;
        this.mAnchorInfo = new a();
        this.mLayoutChunkResult = new b();
        this.mInitialPrefetchItemCount = 2;
        this.mReusableIntPair = new int[2];
        RecyclerView.p.d properties = RecyclerView.p.getProperties(context, attributeSet, i10, i11);
        setOrientation(properties.f6255a);
        setReverseLayout(properties.f6257c);
        setStackFromEnd(properties.f6258d);
    }
}
