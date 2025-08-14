package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import androidx.annotation.NonNull;
import androidx.core.view.accessibility.l;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Arrays;

public class GridLayoutManager extends LinearLayoutManager {

    /* renamed from: a  reason: collision with root package name */
    boolean f6165a = false;

    /* renamed from: b  reason: collision with root package name */
    int f6166b = -1;

    /* renamed from: c  reason: collision with root package name */
    int[] f6167c;

    /* renamed from: d  reason: collision with root package name */
    View[] f6168d;

    /* renamed from: e  reason: collision with root package name */
    final SparseIntArray f6169e = new SparseIntArray();

    /* renamed from: f  reason: collision with root package name */
    final SparseIntArray f6170f = new SparseIntArray();

    /* renamed from: g  reason: collision with root package name */
    c f6171g = new a();

    /* renamed from: h  reason: collision with root package name */
    final Rect f6172h = new Rect();

    /* renamed from: i  reason: collision with root package name */
    private boolean f6173i;

    public static final class a extends c {
        public int e(int i10, int i11) {
            return i10 % i11;
        }

        public int f(int i10) {
            return 1;
        }
    }

    public static abstract class c {

        /* renamed from: a  reason: collision with root package name */
        final SparseIntArray f6176a = new SparseIntArray();

        /* renamed from: b  reason: collision with root package name */
        final SparseIntArray f6177b = new SparseIntArray();

        /* renamed from: c  reason: collision with root package name */
        private boolean f6178c = false;

        /* renamed from: d  reason: collision with root package name */
        private boolean f6179d = false;

        static int a(SparseIntArray sparseIntArray, int i10) {
            int size = sparseIntArray.size() - 1;
            int i11 = 0;
            while (i11 <= size) {
                int i12 = (i11 + size) >>> 1;
                if (sparseIntArray.keyAt(i12) < i10) {
                    i11 = i12 + 1;
                } else {
                    size = i12 - 1;
                }
            }
            int i13 = i11 - 1;
            if (i13 < 0 || i13 >= sparseIntArray.size()) {
                return -1;
            }
            return sparseIntArray.keyAt(i13);
        }

        /* access modifiers changed from: package-private */
        public int b(int i10, int i11) {
            if (!this.f6179d) {
                return d(i10, i11);
            }
            int i12 = this.f6177b.get(i10, -1);
            if (i12 != -1) {
                return i12;
            }
            int d10 = d(i10, i11);
            this.f6177b.put(i10, d10);
            return d10;
        }

        /* access modifiers changed from: package-private */
        public int c(int i10, int i11) {
            if (!this.f6178c) {
                return e(i10, i11);
            }
            int i12 = this.f6176a.get(i10, -1);
            if (i12 != -1) {
                return i12;
            }
            int e10 = e(i10, i11);
            this.f6176a.put(i10, e10);
            return e10;
        }

        /* JADX WARNING: Removed duplicated region for block: B:11:0x002d  */
        /* JADX WARNING: Removed duplicated region for block: B:19:0x0043  */
        /* JADX WARNING: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public int d(int r7, int r8) {
            /*
                r6 = this;
                boolean r0 = r6.f6179d
                r1 = 0
                if (r0 == 0) goto L_0x0024
                android.util.SparseIntArray r0 = r6.f6177b
                int r0 = a(r0, r7)
                r2 = -1
                if (r0 == r2) goto L_0x0024
                android.util.SparseIntArray r2 = r6.f6177b
                int r2 = r2.get(r0)
                int r3 = r0 + 1
                int r4 = r6.c(r0, r8)
                int r0 = r6.f(r0)
                int r4 = r4 + r0
                if (r4 != r8) goto L_0x0027
                int r2 = r2 + 1
                goto L_0x0026
            L_0x0024:
                r2 = 0
                r3 = 0
            L_0x0026:
                r4 = 0
            L_0x0027:
                int r0 = r6.f(r7)
            L_0x002b:
                if (r3 >= r7) goto L_0x0040
                int r5 = r6.f(r3)
                int r4 = r4 + r5
                if (r4 != r8) goto L_0x0038
                int r2 = r2 + 1
                r4 = 0
                goto L_0x003d
            L_0x0038:
                if (r4 <= r8) goto L_0x003d
                int r2 = r2 + 1
                r4 = r5
            L_0x003d:
                int r3 = r3 + 1
                goto L_0x002b
            L_0x0040:
                int r4 = r4 + r0
                if (r4 <= r8) goto L_0x0045
                int r2 = r2 + 1
            L_0x0045:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.c.d(int, int):int");
        }

        /* JADX WARNING: Removed duplicated region for block: B:10:0x0024  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public int e(int r6, int r7) {
            /*
                r5 = this;
                int r0 = r5.f(r6)
                r1 = 0
                if (r0 != r7) goto L_0x0008
                return r1
            L_0x0008:
                boolean r2 = r5.f6178c
                if (r2 == 0) goto L_0x0020
                android.util.SparseIntArray r2 = r5.f6176a
                int r2 = a(r2, r6)
                if (r2 < 0) goto L_0x0020
                android.util.SparseIntArray r3 = r5.f6176a
                int r3 = r3.get(r2)
                int r4 = r5.f(r2)
                int r3 = r3 + r4
                goto L_0x0030
            L_0x0020:
                r2 = 0
                r3 = 0
            L_0x0022:
                if (r2 >= r6) goto L_0x0033
                int r4 = r5.f(r2)
                int r3 = r3 + r4
                if (r3 != r7) goto L_0x002d
                r3 = 0
                goto L_0x0030
            L_0x002d:
                if (r3 <= r7) goto L_0x0030
                r3 = r4
            L_0x0030:
                int r2 = r2 + 1
                goto L_0x0022
            L_0x0033:
                int r0 = r0 + r3
                if (r0 > r7) goto L_0x0037
                return r3
            L_0x0037:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.c.e(int, int):int");
        }

        public abstract int f(int i10);

        public void g() {
            this.f6177b.clear();
        }

        public void h() {
            this.f6176a.clear();
        }
    }

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        r(RecyclerView.p.getProperties(context, attributeSet, i10, i11).f6256b);
    }

    private void a(RecyclerView.w wVar, RecyclerView.b0 b0Var, int i10, boolean z10) {
        int i11;
        int i12;
        int i13 = 0;
        int i14 = -1;
        if (z10) {
            i14 = i10;
            i12 = 0;
            i11 = 1;
        } else {
            i12 = i10 - 1;
            i11 = -1;
        }
        while (i12 != i14) {
            View view = this.f6168d[i12];
            b bVar = (b) view.getLayoutParams();
            int n10 = n(wVar, b0Var, getPosition(view));
            bVar.f6175b = n10;
            bVar.f6174a = i13;
            i13 += n10;
            i12 += i11;
        }
    }

    private void b() {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            b bVar = (b) getChildAt(i10).getLayoutParams();
            int viewLayoutPosition = bVar.getViewLayoutPosition();
            this.f6169e.put(viewLayoutPosition, bVar.b());
            this.f6170f.put(viewLayoutPosition, bVar.a());
        }
    }

    private void c(int i10) {
        this.f6167c = d(this.f6167c, this.f6166b, i10);
    }

    static int[] d(int[] iArr, int i10, int i11) {
        int i12;
        if (!(iArr != null && iArr.length == i10 + 1 && iArr[iArr.length - 1] == i11)) {
            iArr = new int[(i10 + 1)];
        }
        int i13 = 0;
        iArr[0] = 0;
        int i14 = i11 / i10;
        int i15 = i11 % i10;
        int i16 = 0;
        for (int i17 = 1; i17 <= i10; i17++) {
            i13 += i15;
            if (i13 <= 0 || i10 - i13 >= i15) {
                i12 = i14;
            } else {
                i12 = i14 + 1;
                i13 -= i10;
            }
            i16 += i12;
            iArr[i17] = i16;
        }
        return iArr;
    }

    private void e() {
        this.f6169e.clear();
        this.f6170f.clear();
    }

    private int f(RecyclerView.b0 b0Var) {
        int i10;
        if (!(getChildCount() == 0 || b0Var.b() == 0)) {
            ensureLayoutState();
            boolean isSmoothScrollbarEnabled = isSmoothScrollbarEnabled();
            View findFirstVisibleChildClosestToStart = findFirstVisibleChildClosestToStart(!isSmoothScrollbarEnabled, true);
            View findFirstVisibleChildClosestToEnd = findFirstVisibleChildClosestToEnd(!isSmoothScrollbarEnabled, true);
            if (!(findFirstVisibleChildClosestToStart == null || findFirstVisibleChildClosestToEnd == null)) {
                int b10 = this.f6171g.b(getPosition(findFirstVisibleChildClosestToStart), this.f6166b);
                int b11 = this.f6171g.b(getPosition(findFirstVisibleChildClosestToEnd), this.f6166b);
                int min = Math.min(b10, b11);
                int max = Math.max(b10, b11);
                int b12 = this.f6171g.b(b0Var.b() - 1, this.f6166b) + 1;
                if (this.mShouldReverseLayout) {
                    i10 = Math.max(0, (b12 - max) - 1);
                } else {
                    i10 = Math.max(0, min);
                }
                if (!isSmoothScrollbarEnabled) {
                    return i10;
                }
                return Math.round((((float) i10) * (((float) Math.abs(this.mOrientationHelper.d(findFirstVisibleChildClosestToEnd) - this.mOrientationHelper.g(findFirstVisibleChildClosestToStart))) / ((float) ((this.f6171g.b(getPosition(findFirstVisibleChildClosestToEnd), this.f6166b) - this.f6171g.b(getPosition(findFirstVisibleChildClosestToStart), this.f6166b)) + 1)))) + ((float) (this.mOrientationHelper.m() - this.mOrientationHelper.g(findFirstVisibleChildClosestToStart))));
            }
        }
        return 0;
    }

    private int g(RecyclerView.b0 b0Var) {
        if (!(getChildCount() == 0 || b0Var.b() == 0)) {
            ensureLayoutState();
            View findFirstVisibleChildClosestToStart = findFirstVisibleChildClosestToStart(!isSmoothScrollbarEnabled(), true);
            View findFirstVisibleChildClosestToEnd = findFirstVisibleChildClosestToEnd(!isSmoothScrollbarEnabled(), true);
            if (!(findFirstVisibleChildClosestToStart == null || findFirstVisibleChildClosestToEnd == null)) {
                if (!isSmoothScrollbarEnabled()) {
                    return this.f6171g.b(b0Var.b() - 1, this.f6166b) + 1;
                }
                int d10 = this.mOrientationHelper.d(findFirstVisibleChildClosestToEnd) - this.mOrientationHelper.g(findFirstVisibleChildClosestToStart);
                int b10 = this.f6171g.b(getPosition(findFirstVisibleChildClosestToStart), this.f6166b);
                return (int) ((((float) d10) / ((float) ((this.f6171g.b(getPosition(findFirstVisibleChildClosestToEnd), this.f6166b) - b10) + 1))) * ((float) (this.f6171g.b(b0Var.b() - 1, this.f6166b) + 1)));
            }
        }
        return 0;
    }

    private void h(RecyclerView.w wVar, RecyclerView.b0 b0Var, LinearLayoutManager.a aVar, int i10) {
        boolean z10;
        if (i10 == 1) {
            z10 = true;
        } else {
            z10 = false;
        }
        int m10 = m(wVar, b0Var, aVar.f6181b);
        if (z10) {
            while (m10 > 0) {
                int i11 = aVar.f6181b;
                if (i11 > 0) {
                    int i12 = i11 - 1;
                    aVar.f6181b = i12;
                    m10 = m(wVar, b0Var, i12);
                } else {
                    return;
                }
            }
            return;
        }
        int b10 = b0Var.b() - 1;
        int i13 = aVar.f6181b;
        while (i13 < b10) {
            int i14 = i13 + 1;
            int m11 = m(wVar, b0Var, i14);
            if (m11 <= m10) {
                break;
            }
            i13 = i14;
            m10 = m11;
        }
        aVar.f6181b = i13;
    }

    private void i() {
        View[] viewArr = this.f6168d;
        if (viewArr == null || viewArr.length != this.f6166b) {
            this.f6168d = new View[this.f6166b];
        }
    }

    private int l(RecyclerView.w wVar, RecyclerView.b0 b0Var, int i10) {
        if (!b0Var.e()) {
            return this.f6171g.b(i10, this.f6166b);
        }
        int g10 = wVar.g(i10);
        if (g10 != -1) {
            return this.f6171g.b(g10, this.f6166b);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. " + i10);
        return 0;
    }

    private int m(RecyclerView.w wVar, RecyclerView.b0 b0Var, int i10) {
        if (!b0Var.e()) {
            return this.f6171g.c(i10, this.f6166b);
        }
        int i11 = this.f6170f.get(i10, -1);
        if (i11 != -1) {
            return i11;
        }
        int g10 = wVar.g(i10);
        if (g10 != -1) {
            return this.f6171g.c(g10, this.f6166b);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i10);
        return 0;
    }

    private int n(RecyclerView.w wVar, RecyclerView.b0 b0Var, int i10) {
        if (!b0Var.e()) {
            return this.f6171g.f(i10);
        }
        int i11 = this.f6169e.get(i10, -1);
        if (i11 != -1) {
            return i11;
        }
        int g10 = wVar.g(i10);
        if (g10 != -1) {
            return this.f6171g.f(g10);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i10);
        return 1;
    }

    private void o(float f10, int i10) {
        c(Math.max(Math.round(f10 * ((float) this.f6166b)), i10));
    }

    private void p(View view, int i10, boolean z10) {
        int i11;
        int i12;
        b bVar = (b) view.getLayoutParams();
        Rect rect = bVar.mDecorInsets;
        int i13 = rect.top + rect.bottom + bVar.topMargin + bVar.bottomMargin;
        int i14 = rect.left + rect.right + bVar.leftMargin + bVar.rightMargin;
        int j10 = j(bVar.f6174a, bVar.f6175b);
        if (this.mOrientation == 1) {
            i11 = RecyclerView.p.getChildMeasureSpec(j10, i10, i14, bVar.width, false);
            i12 = RecyclerView.p.getChildMeasureSpec(this.mOrientationHelper.n(), getHeightMode(), i13, bVar.height, true);
        } else {
            int childMeasureSpec = RecyclerView.p.getChildMeasureSpec(j10, i10, i13, bVar.height, false);
            int childMeasureSpec2 = RecyclerView.p.getChildMeasureSpec(this.mOrientationHelper.n(), getWidthMode(), i14, bVar.width, true);
            i12 = childMeasureSpec;
            i11 = childMeasureSpec2;
        }
        q(view, i11, i12, z10);
    }

    private void q(View view, int i10, int i11, boolean z10) {
        boolean z11;
        RecyclerView.q qVar = (RecyclerView.q) view.getLayoutParams();
        if (z10) {
            z11 = shouldReMeasureChild(view, i10, i11, qVar);
        } else {
            z11 = shouldMeasureChild(view, i10, i11, qVar);
        }
        if (z11) {
            view.measure(i10, i11);
        }
    }

    private void t() {
        int i10;
        int i11;
        if (getOrientation() == 1) {
            i11 = getWidth() - getPaddingRight();
            i10 = getPaddingLeft();
        } else {
            i11 = getHeight() - getPaddingBottom();
            i10 = getPaddingTop();
        }
        c(i11 - i10);
    }

    public boolean checkLayoutParams(RecyclerView.q qVar) {
        return qVar instanceof b;
    }

    /* access modifiers changed from: package-private */
    public void collectPrefetchPositionsForLayoutState(RecyclerView.b0 b0Var, LinearLayoutManager.c cVar, RecyclerView.p.c cVar2) {
        int i10 = this.f6166b;
        for (int i11 = 0; i11 < this.f6166b && cVar.c(b0Var) && i10 > 0; i11++) {
            int i12 = cVar.f6192d;
            cVar2.a(i12, Math.max(0, cVar.f6195g));
            i10 -= this.f6171g.f(i12);
            cVar.f6192d += cVar.f6193e;
        }
    }

    public int computeHorizontalScrollOffset(RecyclerView.b0 b0Var) {
        if (this.f6173i) {
            return f(b0Var);
        }
        return super.computeHorizontalScrollOffset(b0Var);
    }

    public int computeHorizontalScrollRange(RecyclerView.b0 b0Var) {
        if (this.f6173i) {
            return g(b0Var);
        }
        return super.computeHorizontalScrollRange(b0Var);
    }

    public int computeVerticalScrollOffset(RecyclerView.b0 b0Var) {
        if (this.f6173i) {
            return f(b0Var);
        }
        return super.computeVerticalScrollOffset(b0Var);
    }

    public int computeVerticalScrollRange(RecyclerView.b0 b0Var) {
        if (this.f6173i) {
            return g(b0Var);
        }
        return super.computeVerticalScrollRange(b0Var);
    }

    /* access modifiers changed from: package-private */
    public View findReferenceChild(RecyclerView.w wVar, RecyclerView.b0 b0Var, boolean z10, boolean z11) {
        int i10;
        int childCount = getChildCount();
        int i11 = -1;
        int i12 = 1;
        if (z11) {
            i10 = getChildCount() - 1;
            i12 = -1;
        } else {
            i11 = childCount;
            i10 = 0;
        }
        int b10 = b0Var.b();
        ensureLayoutState();
        int m10 = this.mOrientationHelper.m();
        int i13 = this.mOrientationHelper.i();
        View view = null;
        View view2 = null;
        while (i10 != i11) {
            View childAt = getChildAt(i10);
            int position = getPosition(childAt);
            if (position >= 0 && position < b10 && m(wVar, b0Var, position) == 0) {
                if (((RecyclerView.q) childAt.getLayoutParams()).isItemRemoved()) {
                    if (view2 == null) {
                        view2 = childAt;
                    }
                } else if (this.mOrientationHelper.g(childAt) < i13 && this.mOrientationHelper.d(childAt) >= m10) {
                    return childAt;
                } else {
                    if (view == null) {
                        view = childAt;
                    }
                }
            }
            i10 += i12;
        }
        if (view != null) {
            return view;
        }
        return view2;
    }

    public RecyclerView.q generateDefaultLayoutParams() {
        if (this.mOrientation == 0) {
            return new b(-2, -1);
        }
        return new b(-1, -2);
    }

    public RecyclerView.q generateLayoutParams(Context context, AttributeSet attributeSet) {
        return new b(context, attributeSet);
    }

    public int getColumnCountForAccessibility(RecyclerView.w wVar, RecyclerView.b0 b0Var) {
        if (this.mOrientation == 1) {
            return this.f6166b;
        }
        if (b0Var.b() < 1) {
            return 0;
        }
        return l(wVar, b0Var, b0Var.b() - 1) + 1;
    }

    public int getRowCountForAccessibility(RecyclerView.w wVar, RecyclerView.b0 b0Var) {
        if (this.mOrientation == 0) {
            return this.f6166b;
        }
        if (b0Var.b() < 1) {
            return 0;
        }
        return l(wVar, b0Var, b0Var.b() - 1) + 1;
    }

    /* access modifiers changed from: package-private */
    public int j(int i10, int i11) {
        if (this.mOrientation != 1 || !isLayoutRTL()) {
            int[] iArr = this.f6167c;
            return iArr[i11 + i10] - iArr[i10];
        }
        int[] iArr2 = this.f6167c;
        int i12 = this.f6166b;
        return iArr2[i12 - i10] - iArr2[(i12 - i10) - i11];
    }

    public int k() {
        return this.f6166b;
    }

    /* access modifiers changed from: package-private */
    public void layoutChunk(RecyclerView.w wVar, RecyclerView.b0 b0Var, LinearLayoutManager.c cVar, LinearLayoutManager.b bVar) {
        boolean z10;
        int i10;
        boolean z11;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        View d10;
        RecyclerView.w wVar2 = wVar;
        RecyclerView.b0 b0Var2 = b0Var;
        LinearLayoutManager.c cVar2 = cVar;
        LinearLayoutManager.b bVar2 = bVar;
        int l10 = this.mOrientationHelper.l();
        boolean z12 = false;
        if (l10 != 1073741824) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (getChildCount() > 0) {
            i10 = this.f6167c[this.f6166b];
        } else {
            i10 = 0;
        }
        if (z10) {
            t();
        }
        if (cVar2.f6193e == 1) {
            z11 = true;
        } else {
            z11 = false;
        }
        int i21 = this.f6166b;
        if (!z11) {
            i21 = m(wVar2, b0Var2, cVar2.f6192d) + n(wVar2, b0Var2, cVar2.f6192d);
        }
        int i22 = 0;
        while (i22 < this.f6166b && cVar2.c(b0Var2) && i21 > 0) {
            int i23 = cVar2.f6192d;
            int n10 = n(wVar2, b0Var2, i23);
            if (n10 <= this.f6166b) {
                i21 -= n10;
                if (i21 < 0 || (d10 = cVar2.d(wVar2)) == null) {
                    break;
                }
                this.f6168d[i22] = d10;
                i22++;
            } else {
                throw new IllegalArgumentException("Item at position " + i23 + " requires " + n10 + " spans but GridLayoutManager has only " + this.f6166b + " spans.");
            }
        }
        if (i22 == 0) {
            bVar2.f6186b = true;
            return;
        }
        float f10 = 0.0f;
        a(wVar2, b0Var2, i22, z11);
        int i24 = 0;
        int i25 = 0;
        while (i24 < i22) {
            View view = this.f6168d[i24];
            if (cVar2.f6200l == null) {
                if (z11) {
                    addView(view);
                } else {
                    addView(view, z12);
                }
            } else if (z11) {
                addDisappearingView(view);
            } else {
                addDisappearingView(view, z12 ? 1 : 0);
            }
            calculateItemDecorationsForChild(view, this.f6172h);
            p(view, l10, z12);
            int e10 = this.mOrientationHelper.e(view);
            if (e10 > i25) {
                i25 = e10;
            }
            float f11 = (((float) this.mOrientationHelper.f(view)) * 1.0f) / ((float) ((b) view.getLayoutParams()).f6175b);
            if (f11 > f10) {
                f10 = f11;
            }
            i24++;
            z12 = false;
        }
        if (z10) {
            o(f10, i10);
            i25 = 0;
            for (int i26 = 0; i26 < i22; i26++) {
                View view2 = this.f6168d[i26];
                p(view2, 1073741824, true);
                int e11 = this.mOrientationHelper.e(view2);
                if (e11 > i25) {
                    i25 = e11;
                }
            }
        }
        for (int i27 = 0; i27 < i22; i27++) {
            View view3 = this.f6168d[i27];
            if (this.mOrientationHelper.e(view3) != i25) {
                b bVar3 = (b) view3.getLayoutParams();
                Rect rect = bVar3.mDecorInsets;
                int i28 = rect.top + rect.bottom + bVar3.topMargin + bVar3.bottomMargin;
                int i29 = rect.left + rect.right + bVar3.leftMargin + bVar3.rightMargin;
                int j10 = j(bVar3.f6174a, bVar3.f6175b);
                if (this.mOrientation == 1) {
                    i20 = RecyclerView.p.getChildMeasureSpec(j10, 1073741824, i29, bVar3.width, false);
                    i19 = View.MeasureSpec.makeMeasureSpec(i25 - i28, 1073741824);
                } else {
                    int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i25 - i29, 1073741824);
                    i19 = RecyclerView.p.getChildMeasureSpec(j10, 1073741824, i28, bVar3.height, false);
                    i20 = makeMeasureSpec;
                }
                q(view3, i20, i19, true);
            }
        }
        int i30 = 0;
        bVar2.f6185a = i25;
        if (this.mOrientation == 1) {
            if (cVar2.f6194f == -1) {
                i14 = cVar2.f6190b;
                i11 = i14 - i25;
            } else {
                int i31 = cVar2.f6190b;
                i11 = i31;
                i14 = i25 + i31;
            }
            i13 = 0;
            i12 = 0;
        } else if (cVar2.f6194f == -1) {
            int i32 = cVar2.f6190b;
            i12 = i32 - i25;
            i11 = 0;
            i13 = i32;
            i14 = 0;
        } else {
            int i33 = cVar2.f6190b;
            i13 = i25 + i33;
            i12 = i33;
            i14 = 0;
            i11 = 0;
        }
        while (i30 < i22) {
            View view4 = this.f6168d[i30];
            b bVar4 = (b) view4.getLayoutParams();
            if (this.mOrientation == 1) {
                if (isLayoutRTL()) {
                    int paddingLeft = getPaddingLeft() + this.f6167c[this.f6166b - bVar4.f6174a];
                    i18 = i14;
                    i17 = paddingLeft;
                    i16 = paddingLeft - this.mOrientationHelper.f(view4);
                } else {
                    int paddingLeft2 = getPaddingLeft() + this.f6167c[bVar4.f6174a];
                    i18 = i14;
                    i16 = paddingLeft2;
                    i17 = this.mOrientationHelper.f(view4) + paddingLeft2;
                }
                i15 = i11;
            } else {
                int paddingTop = getPaddingTop() + this.f6167c[bVar4.f6174a];
                i15 = paddingTop;
                i17 = i13;
                i16 = i12;
                i18 = this.mOrientationHelper.f(view4) + paddingTop;
            }
            layoutDecoratedWithMargins(view4, i16, i15, i17, i18);
            if (bVar4.isItemRemoved() || bVar4.isItemChanged()) {
                bVar2.f6187c = true;
            }
            bVar2.f6188d |= view4.hasFocusable();
            i30++;
            i14 = i18;
            i13 = i17;
            i12 = i16;
            i11 = i15;
        }
        Arrays.fill(this.f6168d, (Object) null);
    }

    /* access modifiers changed from: package-private */
    public void onAnchorReady(RecyclerView.w wVar, RecyclerView.b0 b0Var, LinearLayoutManager.a aVar, int i10) {
        super.onAnchorReady(wVar, b0Var, aVar, i10);
        t();
        if (b0Var.b() > 0 && !b0Var.e()) {
            h(wVar, b0Var, aVar, i10);
        }
        i();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:54:0x00d6, code lost:
        if (r13 == r7) goto L_0x00b0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x00f6, code lost:
        if (r13 == r11) goto L_0x00b8;
     */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x0107  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public android.view.View onFocusSearchFailed(android.view.View r24, int r25, androidx.recyclerview.widget.RecyclerView.w r26, androidx.recyclerview.widget.RecyclerView.b0 r27) {
        /*
            r23 = this;
            r0 = r23
            r1 = r26
            r2 = r27
            android.view.View r3 = r23.findContainingItemView(r24)
            r4 = 0
            if (r3 != 0) goto L_0x000e
            return r4
        L_0x000e:
            android.view.ViewGroup$LayoutParams r5 = r3.getLayoutParams()
            androidx.recyclerview.widget.GridLayoutManager$b r5 = (androidx.recyclerview.widget.GridLayoutManager.b) r5
            int r6 = r5.f6174a
            int r5 = r5.f6175b
            int r5 = r5 + r6
            android.view.View r7 = super.onFocusSearchFailed(r24, r25, r26, r27)
            if (r7 != 0) goto L_0x0020
            return r4
        L_0x0020:
            r7 = r25
            int r7 = r0.convertFocusDirectionToLayoutDirection(r7)
            r9 = 1
            if (r7 != r9) goto L_0x002b
            r7 = 1
            goto L_0x002c
        L_0x002b:
            r7 = 0
        L_0x002c:
            boolean r10 = r0.mShouldReverseLayout
            if (r7 == r10) goto L_0x0032
            r7 = 1
            goto L_0x0033
        L_0x0032:
            r7 = 0
        L_0x0033:
            r10 = -1
            if (r7 == 0) goto L_0x003e
            int r7 = r23.getChildCount()
            int r7 = r7 - r9
            r11 = -1
            r12 = -1
            goto L_0x0045
        L_0x003e:
            int r7 = r23.getChildCount()
            r11 = r7
            r7 = 0
            r12 = 1
        L_0x0045:
            int r13 = r0.mOrientation
            if (r13 != r9) goto L_0x0051
            boolean r13 = r23.isLayoutRTL()
            if (r13 == 0) goto L_0x0051
            r13 = 1
            goto L_0x0052
        L_0x0051:
            r13 = 0
        L_0x0052:
            int r14 = r0.l(r1, r2, r7)
            r10 = r7
            r8 = 0
            r15 = -1
            r16 = -1
            r17 = 0
            r7 = r4
        L_0x005e:
            if (r10 == r11) goto L_0x0149
            int r9 = r0.l(r1, r2, r10)
            android.view.View r1 = r0.getChildAt(r10)
            if (r1 != r3) goto L_0x006c
            goto L_0x0149
        L_0x006c:
            boolean r18 = r1.hasFocusable()
            if (r18 == 0) goto L_0x0086
            if (r9 == r14) goto L_0x0086
            if (r4 == 0) goto L_0x0078
            goto L_0x0149
        L_0x0078:
            r18 = r3
            r21 = r7
            r19 = r8
            r20 = r11
            r7 = r16
            r8 = r17
            goto L_0x0135
        L_0x0086:
            android.view.ViewGroup$LayoutParams r9 = r1.getLayoutParams()
            androidx.recyclerview.widget.GridLayoutManager$b r9 = (androidx.recyclerview.widget.GridLayoutManager.b) r9
            int r2 = r9.f6174a
            r18 = r3
            int r3 = r9.f6175b
            int r3 = r3 + r2
            boolean r19 = r1.hasFocusable()
            if (r19 == 0) goto L_0x009e
            if (r2 != r6) goto L_0x009e
            if (r3 != r5) goto L_0x009e
            return r1
        L_0x009e:
            boolean r19 = r1.hasFocusable()
            if (r19 == 0) goto L_0x00a6
            if (r4 == 0) goto L_0x00ae
        L_0x00a6:
            boolean r19 = r1.hasFocusable()
            if (r19 != 0) goto L_0x00ba
            if (r7 != 0) goto L_0x00ba
        L_0x00ae:
            r21 = r7
        L_0x00b0:
            r19 = r8
            r20 = r11
            r7 = r16
            r8 = r17
        L_0x00b8:
            r11 = 1
            goto L_0x0105
        L_0x00ba:
            int r19 = java.lang.Math.max(r2, r6)
            int r20 = java.lang.Math.min(r3, r5)
            r21 = r7
            int r7 = r20 - r19
            boolean r19 = r1.hasFocusable()
            if (r19 == 0) goto L_0x00d9
            if (r7 <= r8) goto L_0x00cf
        L_0x00ce:
            goto L_0x00b0
        L_0x00cf:
            if (r7 != r8) goto L_0x00fc
            if (r2 <= r15) goto L_0x00d5
            r7 = 1
            goto L_0x00d6
        L_0x00d5:
            r7 = 0
        L_0x00d6:
            if (r13 != r7) goto L_0x00fc
            goto L_0x00ce
        L_0x00d9:
            if (r4 != 0) goto L_0x00fc
            r19 = r8
            r20 = r11
            r8 = 0
            r11 = 1
            boolean r22 = r0.isViewPartiallyVisible(r1, r8, r11)
            if (r22 == 0) goto L_0x0100
            r8 = r17
            if (r7 <= r8) goto L_0x00ee
            r7 = r16
            goto L_0x0105
        L_0x00ee:
            if (r7 != r8) goto L_0x00f9
            r7 = r16
            if (r2 <= r7) goto L_0x00f5
            goto L_0x00f6
        L_0x00f5:
            r11 = 0
        L_0x00f6:
            if (r13 != r11) goto L_0x0104
            goto L_0x00b8
        L_0x00f9:
            r7 = r16
            goto L_0x0104
        L_0x00fc:
            r19 = r8
            r20 = r11
        L_0x0100:
            r7 = r16
            r8 = r17
        L_0x0104:
            r11 = 0
        L_0x0105:
            if (r11 == 0) goto L_0x0135
            boolean r11 = r1.hasFocusable()
            if (r11 == 0) goto L_0x0123
            int r4 = r9.f6174a
            int r3 = java.lang.Math.min(r3, r5)
            int r2 = java.lang.Math.max(r2, r6)
            int r2 = r3 - r2
            r15 = r4
            r16 = r7
            r17 = r8
            r7 = r21
            r4 = r1
            r8 = r2
            goto L_0x013d
        L_0x0123:
            int r7 = r9.f6174a
            int r3 = java.lang.Math.min(r3, r5)
            int r2 = java.lang.Math.max(r2, r6)
            int r17 = r3 - r2
            r16 = r7
            r8 = r19
            r7 = r1
            goto L_0x013d
        L_0x0135:
            r16 = r7
            r17 = r8
            r8 = r19
            r7 = r21
        L_0x013d:
            int r10 = r10 + r12
            r1 = r26
            r2 = r27
            r3 = r18
            r11 = r20
            r9 = 1
            goto L_0x005e
        L_0x0149:
            r21 = r7
            if (r4 == 0) goto L_0x014e
            goto L_0x0150
        L_0x014e:
            r4 = r21
        L_0x0150:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.onFocusSearchFailed(android.view.View, int, androidx.recyclerview.widget.RecyclerView$w, androidx.recyclerview.widget.RecyclerView$b0):android.view.View");
    }

    public void onInitializeAccessibilityNodeInfo(@NonNull RecyclerView.w wVar, @NonNull RecyclerView.b0 b0Var, @NonNull l lVar) {
        super.onInitializeAccessibilityNodeInfo(wVar, b0Var, lVar);
        lVar.b0(GridView.class.getName());
    }

    public void onInitializeAccessibilityNodeInfoForItem(RecyclerView.w wVar, RecyclerView.b0 b0Var, View view, l lVar) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof b)) {
            super.onInitializeAccessibilityNodeInfoForItem(view, lVar);
            return;
        }
        b bVar = (b) layoutParams;
        int l10 = l(wVar, b0Var, bVar.getViewLayoutPosition());
        if (this.mOrientation == 0) {
            lVar.e0(l.c.a(bVar.a(), bVar.b(), l10, 1, false, false));
            return;
        }
        lVar.e0(l.c.a(l10, 1, bVar.a(), bVar.b(), false, false));
    }

    public void onItemsAdded(RecyclerView recyclerView, int i10, int i11) {
        this.f6171g.h();
        this.f6171g.g();
    }

    public void onItemsChanged(RecyclerView recyclerView) {
        this.f6171g.h();
        this.f6171g.g();
    }

    public void onItemsMoved(RecyclerView recyclerView, int i10, int i11, int i12) {
        this.f6171g.h();
        this.f6171g.g();
    }

    public void onItemsRemoved(RecyclerView recyclerView, int i10, int i11) {
        this.f6171g.h();
        this.f6171g.g();
    }

    public void onItemsUpdated(RecyclerView recyclerView, int i10, int i11, Object obj) {
        this.f6171g.h();
        this.f6171g.g();
    }

    public void onLayoutChildren(RecyclerView.w wVar, RecyclerView.b0 b0Var) {
        if (b0Var.e()) {
            b();
        }
        super.onLayoutChildren(wVar, b0Var);
        e();
    }

    public void onLayoutCompleted(RecyclerView.b0 b0Var) {
        super.onLayoutCompleted(b0Var);
        this.f6165a = false;
    }

    public void r(int i10) {
        if (i10 != this.f6166b) {
            this.f6165a = true;
            if (i10 >= 1) {
                this.f6166b = i10;
                this.f6171g.h();
                requestLayout();
                return;
            }
            throw new IllegalArgumentException("Span count should be at least 1. Provided " + i10);
        }
    }

    public void s(c cVar) {
        this.f6171g = cVar;
    }

    public int scrollHorizontallyBy(int i10, RecyclerView.w wVar, RecyclerView.b0 b0Var) {
        t();
        i();
        return super.scrollHorizontallyBy(i10, wVar, b0Var);
    }

    public int scrollVerticallyBy(int i10, RecyclerView.w wVar, RecyclerView.b0 b0Var) {
        t();
        i();
        return super.scrollVerticallyBy(i10, wVar, b0Var);
    }

    public void setMeasuredDimension(Rect rect, int i10, int i11) {
        int i12;
        int i13;
        if (this.f6167c == null) {
            super.setMeasuredDimension(rect, i10, i11);
        }
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        if (this.mOrientation == 1) {
            i13 = RecyclerView.p.chooseSize(i11, rect.height() + paddingTop, getMinimumHeight());
            int[] iArr = this.f6167c;
            i12 = RecyclerView.p.chooseSize(i10, iArr[iArr.length - 1] + paddingLeft, getMinimumWidth());
        } else {
            i12 = RecyclerView.p.chooseSize(i10, rect.width() + paddingLeft, getMinimumWidth());
            int[] iArr2 = this.f6167c;
            i13 = RecyclerView.p.chooseSize(i11, iArr2[iArr2.length - 1] + paddingTop, getMinimumHeight());
        }
        setMeasuredDimension(i12, i13);
    }

    public void setStackFromEnd(boolean z10) {
        if (!z10) {
            super.setStackFromEnd(false);
            return;
        }
        throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
    }

    public boolean supportsPredictiveItemAnimations() {
        return this.mPendingSavedState == null && !this.f6165a;
    }

    public RecyclerView.q generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new b((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new b(layoutParams);
    }

    public static class b extends RecyclerView.q {

        /* renamed from: a  reason: collision with root package name */
        int f6174a = -1;

        /* renamed from: b  reason: collision with root package name */
        int f6175b = 0;

        public b(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public int a() {
            return this.f6174a;
        }

        public int b() {
            return this.f6175b;
        }

        public b(int i10, int i11) {
            super(i10, i11);
        }

        public b(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }

        public b(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    public GridLayoutManager(Context context, int i10) {
        super(context);
        r(i10);
    }

    public GridLayoutManager(Context context, int i10, int i11, boolean z10) {
        super(context, i11, z10);
        r(i10);
    }
}
