package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.List;

public class StaggeredGridLayoutManager extends RecyclerView.p implements RecyclerView.a0.b {

    /* renamed from: a  reason: collision with root package name */
    private int f6276a = -1;

    /* renamed from: b  reason: collision with root package name */
    f[] f6277b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    r f6278c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    r f6279d;

    /* renamed from: e  reason: collision with root package name */
    private int f6280e;

    /* renamed from: f  reason: collision with root package name */
    private int f6281f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    private final l f6282g;

    /* renamed from: h  reason: collision with root package name */
    boolean f6283h = false;

    /* renamed from: i  reason: collision with root package name */
    boolean f6284i = false;

    /* renamed from: j  reason: collision with root package name */
    private BitSet f6285j;

    /* renamed from: k  reason: collision with root package name */
    int f6286k = -1;

    /* renamed from: l  reason: collision with root package name */
    int f6287l = Integer.MIN_VALUE;

    /* renamed from: m  reason: collision with root package name */
    d f6288m = new d();

    /* renamed from: n  reason: collision with root package name */
    private int f6289n = 2;

    /* renamed from: o  reason: collision with root package name */
    private boolean f6290o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f6291p;

    /* renamed from: q  reason: collision with root package name */
    private e f6292q;

    /* renamed from: r  reason: collision with root package name */
    private int f6293r;

    /* renamed from: s  reason: collision with root package name */
    private final Rect f6294s = new Rect();

    /* renamed from: t  reason: collision with root package name */
    private final b f6295t = new b();

    /* renamed from: u  reason: collision with root package name */
    private boolean f6296u = false;

    /* renamed from: v  reason: collision with root package name */
    private boolean f6297v = true;

    /* renamed from: w  reason: collision with root package name */
    private int[] f6298w;

    /* renamed from: x  reason: collision with root package name */
    private final Runnable f6299x = new a();

    class a implements Runnable {
        a() {
        }

        public void run() {
            StaggeredGridLayoutManager.this.g();
        }
    }

    class b {

        /* renamed from: a  reason: collision with root package name */
        int f6301a;

        /* renamed from: b  reason: collision with root package name */
        int f6302b;

        /* renamed from: c  reason: collision with root package name */
        boolean f6303c;

        /* renamed from: d  reason: collision with root package name */
        boolean f6304d;

        /* renamed from: e  reason: collision with root package name */
        boolean f6305e;

        /* renamed from: f  reason: collision with root package name */
        int[] f6306f;

        b() {
            c();
        }

        /* access modifiers changed from: package-private */
        public void a() {
            int i10;
            if (this.f6303c) {
                i10 = StaggeredGridLayoutManager.this.f6278c.i();
            } else {
                i10 = StaggeredGridLayoutManager.this.f6278c.m();
            }
            this.f6302b = i10;
        }

        /* access modifiers changed from: package-private */
        public void b(int i10) {
            if (this.f6303c) {
                this.f6302b = StaggeredGridLayoutManager.this.f6278c.i() - i10;
            } else {
                this.f6302b = StaggeredGridLayoutManager.this.f6278c.m() + i10;
            }
        }

        /* access modifiers changed from: package-private */
        public void c() {
            this.f6301a = -1;
            this.f6302b = Integer.MIN_VALUE;
            this.f6303c = false;
            this.f6304d = false;
            this.f6305e = false;
            int[] iArr = this.f6306f;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
        }

        /* access modifiers changed from: package-private */
        public void d(f[] fVarArr) {
            int length = fVarArr.length;
            int[] iArr = this.f6306f;
            if (iArr == null || iArr.length < length) {
                this.f6306f = new int[StaggeredGridLayoutManager.this.f6277b.length];
            }
            for (int i10 = 0; i10 < length; i10++) {
                this.f6306f[i10] = fVarArr[i10].p(Integer.MIN_VALUE);
            }
        }
    }

    public static class c extends RecyclerView.q {

        /* renamed from: a  reason: collision with root package name */
        f f6308a;

        /* renamed from: b  reason: collision with root package name */
        boolean f6309b;

        public c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public boolean a() {
            return this.f6309b;
        }

        public void b(boolean z10) {
            this.f6309b = z10;
        }

        public c(int i10, int i11) {
            super(i10, i11);
        }

        public c(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }

        public c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    public static class e implements Parcelable {
        public static final Parcelable.Creator<e> CREATOR = new a();

        /* renamed from: a  reason: collision with root package name */
        int f6316a;

        /* renamed from: b  reason: collision with root package name */
        int f6317b;

        /* renamed from: c  reason: collision with root package name */
        int f6318c;

        /* renamed from: d  reason: collision with root package name */
        int[] f6319d;

        /* renamed from: e  reason: collision with root package name */
        int f6320e;

        /* renamed from: f  reason: collision with root package name */
        int[] f6321f;

        /* renamed from: g  reason: collision with root package name */
        List<d.a> f6322g;

        /* renamed from: h  reason: collision with root package name */
        boolean f6323h;

        /* renamed from: i  reason: collision with root package name */
        boolean f6324i;

        /* renamed from: j  reason: collision with root package name */
        boolean f6325j;

        class a implements Parcelable.Creator<e> {
            a() {
            }

            /* renamed from: a */
            public e createFromParcel(Parcel parcel) {
                return new e(parcel);
            }

            /* renamed from: b */
            public e[] newArray(int i10) {
                return new e[i10];
            }
        }

        public e() {
        }

        /* access modifiers changed from: package-private */
        public void a() {
            this.f6319d = null;
            this.f6318c = 0;
            this.f6316a = -1;
            this.f6317b = -1;
        }

        /* access modifiers changed from: package-private */
        public void b() {
            this.f6319d = null;
            this.f6318c = 0;
            this.f6320e = 0;
            this.f6321f = null;
            this.f6322g = null;
        }

        public int describeContents() {
            return 0;
        }

        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f6316a);
            parcel.writeInt(this.f6317b);
            parcel.writeInt(this.f6318c);
            if (this.f6318c > 0) {
                parcel.writeIntArray(this.f6319d);
            }
            parcel.writeInt(this.f6320e);
            if (this.f6320e > 0) {
                parcel.writeIntArray(this.f6321f);
            }
            parcel.writeInt(this.f6323h ? 1 : 0);
            parcel.writeInt(this.f6324i ? 1 : 0);
            parcel.writeInt(this.f6325j ? 1 : 0);
            parcel.writeList(this.f6322g);
        }

        e(Parcel parcel) {
            this.f6316a = parcel.readInt();
            this.f6317b = parcel.readInt();
            int readInt = parcel.readInt();
            this.f6318c = readInt;
            if (readInt > 0) {
                int[] iArr = new int[readInt];
                this.f6319d = iArr;
                parcel.readIntArray(iArr);
            }
            int readInt2 = parcel.readInt();
            this.f6320e = readInt2;
            if (readInt2 > 0) {
                int[] iArr2 = new int[readInt2];
                this.f6321f = iArr2;
                parcel.readIntArray(iArr2);
            }
            boolean z10 = false;
            this.f6323h = parcel.readInt() == 1;
            this.f6324i = parcel.readInt() == 1;
            this.f6325j = parcel.readInt() == 1 ? true : z10;
            this.f6322g = parcel.readArrayList(d.a.class.getClassLoader());
        }

        public e(e eVar) {
            this.f6318c = eVar.f6318c;
            this.f6316a = eVar.f6316a;
            this.f6317b = eVar.f6317b;
            this.f6319d = eVar.f6319d;
            this.f6320e = eVar.f6320e;
            this.f6321f = eVar.f6321f;
            this.f6323h = eVar.f6323h;
            this.f6324i = eVar.f6324i;
            this.f6325j = eVar.f6325j;
            this.f6322g = eVar.f6322g;
        }
    }

    class f {

        /* renamed from: a  reason: collision with root package name */
        ArrayList<View> f6326a = new ArrayList<>();

        /* renamed from: b  reason: collision with root package name */
        int f6327b = Integer.MIN_VALUE;

        /* renamed from: c  reason: collision with root package name */
        int f6328c = Integer.MIN_VALUE;

        /* renamed from: d  reason: collision with root package name */
        int f6329d = 0;

        /* renamed from: e  reason: collision with root package name */
        final int f6330e;

        f(int i10) {
            this.f6330e = i10;
        }

        /* access modifiers changed from: package-private */
        public void a(View view) {
            c n10 = n(view);
            n10.f6308a = this;
            this.f6326a.add(view);
            this.f6328c = Integer.MIN_VALUE;
            if (this.f6326a.size() == 1) {
                this.f6327b = Integer.MIN_VALUE;
            }
            if (n10.isItemRemoved() || n10.isItemChanged()) {
                this.f6329d += StaggeredGridLayoutManager.this.f6278c.e(view);
            }
        }

        /* access modifiers changed from: package-private */
        public void b(boolean z10, int i10) {
            int i11;
            if (z10) {
                i11 = l(Integer.MIN_VALUE);
            } else {
                i11 = p(Integer.MIN_VALUE);
            }
            e();
            if (i11 != Integer.MIN_VALUE) {
                if (z10 && i11 < StaggeredGridLayoutManager.this.f6278c.i()) {
                    return;
                }
                if (z10 || i11 <= StaggeredGridLayoutManager.this.f6278c.m()) {
                    if (i10 != Integer.MIN_VALUE) {
                        i11 += i10;
                    }
                    this.f6328c = i11;
                    this.f6327b = i11;
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void c() {
            d.a f10;
            ArrayList<View> arrayList = this.f6326a;
            View view = arrayList.get(arrayList.size() - 1);
            c n10 = n(view);
            this.f6328c = StaggeredGridLayoutManager.this.f6278c.d(view);
            if (n10.f6309b && (f10 = StaggeredGridLayoutManager.this.f6288m.f(n10.getViewLayoutPosition())) != null && f10.f6313b == 1) {
                this.f6328c += f10.a(this.f6330e);
            }
        }

        /* access modifiers changed from: package-private */
        public void d() {
            d.a f10;
            View view = this.f6326a.get(0);
            c n10 = n(view);
            this.f6327b = StaggeredGridLayoutManager.this.f6278c.g(view);
            if (n10.f6309b && (f10 = StaggeredGridLayoutManager.this.f6288m.f(n10.getViewLayoutPosition())) != null && f10.f6313b == -1) {
                this.f6327b -= f10.a(this.f6330e);
            }
        }

        /* access modifiers changed from: package-private */
        public void e() {
            this.f6326a.clear();
            q();
            this.f6329d = 0;
        }

        public int f() {
            if (StaggeredGridLayoutManager.this.f6283h) {
                return i(this.f6326a.size() - 1, -1, true);
            }
            return i(0, this.f6326a.size(), true);
        }

        public int g() {
            if (StaggeredGridLayoutManager.this.f6283h) {
                return i(0, this.f6326a.size(), true);
            }
            return i(this.f6326a.size() - 1, -1, true);
        }

        /* access modifiers changed from: package-private */
        public int h(int i10, int i11, boolean z10, boolean z11, boolean z12) {
            int i12;
            boolean z13;
            int m10 = StaggeredGridLayoutManager.this.f6278c.m();
            int i13 = StaggeredGridLayoutManager.this.f6278c.i();
            if (i11 > i10) {
                i12 = 1;
            } else {
                i12 = -1;
            }
            while (i10 != i11) {
                View view = this.f6326a.get(i10);
                int g10 = StaggeredGridLayoutManager.this.f6278c.g(view);
                int d10 = StaggeredGridLayoutManager.this.f6278c.d(view);
                boolean z14 = false;
                if (!z12 ? g10 >= i13 : g10 > i13) {
                    z13 = false;
                } else {
                    z13 = true;
                }
                if (!z12 ? d10 > m10 : d10 >= m10) {
                    z14 = true;
                }
                if (z13 && z14) {
                    if (!z10 || !z11) {
                        if (z11) {
                            return StaggeredGridLayoutManager.this.getPosition(view);
                        }
                        if (g10 < m10 || d10 > i13) {
                            return StaggeredGridLayoutManager.this.getPosition(view);
                        }
                    } else if (g10 >= m10 && d10 <= i13) {
                        return StaggeredGridLayoutManager.this.getPosition(view);
                    }
                }
                i10 += i12;
            }
            return -1;
        }

        /* access modifiers changed from: package-private */
        public int i(int i10, int i11, boolean z10) {
            return h(i10, i11, false, false, z10);
        }

        public int j() {
            return this.f6329d;
        }

        /* access modifiers changed from: package-private */
        public int k() {
            int i10 = this.f6328c;
            if (i10 != Integer.MIN_VALUE) {
                return i10;
            }
            c();
            return this.f6328c;
        }

        /* access modifiers changed from: package-private */
        public int l(int i10) {
            int i11 = this.f6328c;
            if (i11 != Integer.MIN_VALUE) {
                return i11;
            }
            if (this.f6326a.size() == 0) {
                return i10;
            }
            c();
            return this.f6328c;
        }

        public View m(int i10, int i11) {
            View view = null;
            if (i11 != -1) {
                int size = this.f6326a.size() - 1;
                while (size >= 0) {
                    View view2 = this.f6326a.get(size);
                    StaggeredGridLayoutManager staggeredGridLayoutManager = StaggeredGridLayoutManager.this;
                    if (staggeredGridLayoutManager.f6283h && staggeredGridLayoutManager.getPosition(view2) >= i10) {
                        break;
                    }
                    StaggeredGridLayoutManager staggeredGridLayoutManager2 = StaggeredGridLayoutManager.this;
                    if ((!staggeredGridLayoutManager2.f6283h && staggeredGridLayoutManager2.getPosition(view2) <= i10) || !view2.hasFocusable()) {
                        break;
                    }
                    size--;
                    view = view2;
                }
            } else {
                int size2 = this.f6326a.size();
                int i12 = 0;
                while (i12 < size2) {
                    View view3 = this.f6326a.get(i12);
                    StaggeredGridLayoutManager staggeredGridLayoutManager3 = StaggeredGridLayoutManager.this;
                    if (staggeredGridLayoutManager3.f6283h && staggeredGridLayoutManager3.getPosition(view3) <= i10) {
                        break;
                    }
                    StaggeredGridLayoutManager staggeredGridLayoutManager4 = StaggeredGridLayoutManager.this;
                    if ((!staggeredGridLayoutManager4.f6283h && staggeredGridLayoutManager4.getPosition(view3) >= i10) || !view3.hasFocusable()) {
                        break;
                    }
                    i12++;
                    view = view3;
                }
            }
            return view;
        }

        /* access modifiers changed from: package-private */
        public c n(View view) {
            return (c) view.getLayoutParams();
        }

        /* access modifiers changed from: package-private */
        public int o() {
            int i10 = this.f6327b;
            if (i10 != Integer.MIN_VALUE) {
                return i10;
            }
            d();
            return this.f6327b;
        }

        /* access modifiers changed from: package-private */
        public int p(int i10) {
            int i11 = this.f6327b;
            if (i11 != Integer.MIN_VALUE) {
                return i11;
            }
            if (this.f6326a.size() == 0) {
                return i10;
            }
            d();
            return this.f6327b;
        }

        /* access modifiers changed from: package-private */
        public void q() {
            this.f6327b = Integer.MIN_VALUE;
            this.f6328c = Integer.MIN_VALUE;
        }

        /* access modifiers changed from: package-private */
        public void r(int i10) {
            int i11 = this.f6327b;
            if (i11 != Integer.MIN_VALUE) {
                this.f6327b = i11 + i10;
            }
            int i12 = this.f6328c;
            if (i12 != Integer.MIN_VALUE) {
                this.f6328c = i12 + i10;
            }
        }

        /* access modifiers changed from: package-private */
        public void s() {
            int size = this.f6326a.size();
            View remove = this.f6326a.remove(size - 1);
            c n10 = n(remove);
            n10.f6308a = null;
            if (n10.isItemRemoved() || n10.isItemChanged()) {
                this.f6329d -= StaggeredGridLayoutManager.this.f6278c.e(remove);
            }
            if (size == 1) {
                this.f6327b = Integer.MIN_VALUE;
            }
            this.f6328c = Integer.MIN_VALUE;
        }

        /* access modifiers changed from: package-private */
        public void t() {
            View remove = this.f6326a.remove(0);
            c n10 = n(remove);
            n10.f6308a = null;
            if (this.f6326a.size() == 0) {
                this.f6328c = Integer.MIN_VALUE;
            }
            if (n10.isItemRemoved() || n10.isItemChanged()) {
                this.f6329d -= StaggeredGridLayoutManager.this.f6278c.e(remove);
            }
            this.f6327b = Integer.MIN_VALUE;
        }

        /* access modifiers changed from: package-private */
        public void u(View view) {
            c n10 = n(view);
            n10.f6308a = this;
            this.f6326a.add(0, view);
            this.f6327b = Integer.MIN_VALUE;
            if (this.f6326a.size() == 1) {
                this.f6328c = Integer.MIN_VALUE;
            }
            if (n10.isItemRemoved() || n10.isItemChanged()) {
                this.f6329d += StaggeredGridLayoutManager.this.f6278c.e(view);
            }
        }

        /* access modifiers changed from: package-private */
        public void v(int i10) {
            this.f6327b = i10;
            this.f6328c = i10;
        }
    }

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        RecyclerView.p.d properties = RecyclerView.p.getProperties(context, attributeSet, i10, i11);
        setOrientation(properties.f6255a);
        O(properties.f6256b);
        setReverseLayout(properties.f6257c);
        this.f6282g = new l();
        k();
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0025  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x003c  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0043 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0044  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void A(int r7, int r8, int r9) {
        /*
            r6 = this;
            boolean r0 = r6.f6284i
            if (r0 == 0) goto L_0x0009
            int r0 = r6.u()
            goto L_0x000d
        L_0x0009:
            int r0 = r6.t()
        L_0x000d:
            r1 = 8
            if (r9 != r1) goto L_0x001a
            if (r7 >= r8) goto L_0x0016
            int r2 = r8 + 1
            goto L_0x001c
        L_0x0016:
            int r2 = r7 + 1
            r3 = r8
            goto L_0x001d
        L_0x001a:
            int r2 = r7 + r8
        L_0x001c:
            r3 = r7
        L_0x001d:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$d r4 = r6.f6288m
            r4.h(r3)
            r4 = 1
            if (r9 == r4) goto L_0x003c
            r5 = 2
            if (r9 == r5) goto L_0x0036
            if (r9 == r1) goto L_0x002b
            goto L_0x0041
        L_0x002b:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$d r9 = r6.f6288m
            r9.k(r7, r4)
            androidx.recyclerview.widget.StaggeredGridLayoutManager$d r7 = r6.f6288m
            r7.j(r8, r4)
            goto L_0x0041
        L_0x0036:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$d r9 = r6.f6288m
            r9.k(r7, r8)
            goto L_0x0041
        L_0x003c:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$d r9 = r6.f6288m
            r9.j(r7, r8)
        L_0x0041:
            if (r2 > r0) goto L_0x0044
            return
        L_0x0044:
            boolean r7 = r6.f6284i
            if (r7 == 0) goto L_0x004d
            int r7 = r6.t()
            goto L_0x0051
        L_0x004d:
            int r7 = r6.u()
        L_0x0051:
            if (r3 > r7) goto L_0x0056
            r6.requestLayout()
        L_0x0056:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.A(int, int, int):void");
    }

    private void D(View view, int i10, int i11, boolean z10) {
        boolean z11;
        calculateItemDecorationsForChild(view, this.f6294s);
        c cVar = (c) view.getLayoutParams();
        int i12 = cVar.leftMargin;
        Rect rect = this.f6294s;
        int W = W(i10, i12 + rect.left, cVar.rightMargin + rect.right);
        int i13 = cVar.topMargin;
        Rect rect2 = this.f6294s;
        int W2 = W(i11, i13 + rect2.top, cVar.bottomMargin + rect2.bottom);
        if (z10) {
            z11 = shouldReMeasureChild(view, W, W2, cVar);
        } else {
            z11 = shouldMeasureChild(view, W, W2, cVar);
        }
        if (z11) {
            view.measure(W, W2);
        }
    }

    private void E(View view, c cVar, boolean z10) {
        if (cVar.f6309b) {
            if (this.f6280e == 1) {
                D(view, this.f6293r, RecyclerView.p.getChildMeasureSpec(getHeight(), getHeightMode(), getPaddingTop() + getPaddingBottom(), cVar.height, true), z10);
            } else {
                D(view, RecyclerView.p.getChildMeasureSpec(getWidth(), getWidthMode(), getPaddingLeft() + getPaddingRight(), cVar.width, true), this.f6293r, z10);
            }
        } else if (this.f6280e == 1) {
            D(view, RecyclerView.p.getChildMeasureSpec(this.f6281f, getWidthMode(), 0, cVar.width, false), RecyclerView.p.getChildMeasureSpec(getHeight(), getHeightMode(), getPaddingTop() + getPaddingBottom(), cVar.height, true), z10);
        } else {
            D(view, RecyclerView.p.getChildMeasureSpec(getWidth(), getWidthMode(), getPaddingLeft() + getPaddingRight(), cVar.width, true), RecyclerView.p.getChildMeasureSpec(this.f6281f, getHeightMode(), 0, cVar.height, false), z10);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:83:0x0157, code lost:
        if (g() != false) goto L_0x015b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void F(androidx.recyclerview.widget.RecyclerView.w r9, androidx.recyclerview.widget.RecyclerView.b0 r10, boolean r11) {
        /*
            r8 = this;
            androidx.recyclerview.widget.StaggeredGridLayoutManager$b r0 = r8.f6295t
            androidx.recyclerview.widget.StaggeredGridLayoutManager$e r1 = r8.f6292q
            r2 = -1
            if (r1 != 0) goto L_0x000b
            int r1 = r8.f6286k
            if (r1 == r2) goto L_0x0018
        L_0x000b:
            int r1 = r10.b()
            if (r1 != 0) goto L_0x0018
            r8.removeAndRecycleAllViews(r9)
            r0.c()
            return
        L_0x0018:
            boolean r1 = r0.f6305e
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L_0x0029
            int r1 = r8.f6286k
            if (r1 != r2) goto L_0x0029
            androidx.recyclerview.widget.StaggeredGridLayoutManager$e r1 = r8.f6292q
            if (r1 == 0) goto L_0x0027
            goto L_0x0029
        L_0x0027:
            r1 = 0
            goto L_0x002a
        L_0x0029:
            r1 = 1
        L_0x002a:
            if (r1 == 0) goto L_0x0043
            r0.c()
            androidx.recyclerview.widget.StaggeredGridLayoutManager$e r5 = r8.f6292q
            if (r5 == 0) goto L_0x0037
            r8.b(r0)
            goto L_0x003e
        L_0x0037:
            r8.resolveShouldLayoutReverse()
            boolean r5 = r8.f6284i
            r0.f6303c = r5
        L_0x003e:
            r8.S(r10, r0)
            r0.f6305e = r4
        L_0x0043:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$e r5 = r8.f6292q
            if (r5 != 0) goto L_0x0060
            int r5 = r8.f6286k
            if (r5 != r2) goto L_0x0060
            boolean r5 = r0.f6303c
            boolean r6 = r8.f6290o
            if (r5 != r6) goto L_0x0059
            boolean r5 = r8.isLayoutRTL()
            boolean r6 = r8.f6291p
            if (r5 == r6) goto L_0x0060
        L_0x0059:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$d r5 = r8.f6288m
            r5.b()
            r0.f6304d = r4
        L_0x0060:
            int r5 = r8.getChildCount()
            if (r5 <= 0) goto L_0x00c9
            androidx.recyclerview.widget.StaggeredGridLayoutManager$e r5 = r8.f6292q
            if (r5 == 0) goto L_0x006e
            int r5 = r5.f6318c
            if (r5 >= r4) goto L_0x00c9
        L_0x006e:
            boolean r5 = r0.f6304d
            if (r5 == 0) goto L_0x008e
            r1 = 0
        L_0x0073:
            int r5 = r8.f6276a
            if (r1 >= r5) goto L_0x00c9
            androidx.recyclerview.widget.StaggeredGridLayoutManager$f[] r5 = r8.f6277b
            r5 = r5[r1]
            r5.e()
            int r5 = r0.f6302b
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r5 == r6) goto L_0x008b
            androidx.recyclerview.widget.StaggeredGridLayoutManager$f[] r6 = r8.f6277b
            r6 = r6[r1]
            r6.v(r5)
        L_0x008b:
            int r1 = r1 + 1
            goto L_0x0073
        L_0x008e:
            if (r1 != 0) goto L_0x00af
            androidx.recyclerview.widget.StaggeredGridLayoutManager$b r1 = r8.f6295t
            int[] r1 = r1.f6306f
            if (r1 != 0) goto L_0x0097
            goto L_0x00af
        L_0x0097:
            r1 = 0
        L_0x0098:
            int r5 = r8.f6276a
            if (r1 >= r5) goto L_0x00c9
            androidx.recyclerview.widget.StaggeredGridLayoutManager$f[] r5 = r8.f6277b
            r5 = r5[r1]
            r5.e()
            androidx.recyclerview.widget.StaggeredGridLayoutManager$b r6 = r8.f6295t
            int[] r6 = r6.f6306f
            r6 = r6[r1]
            r5.v(r6)
            int r1 = r1 + 1
            goto L_0x0098
        L_0x00af:
            r1 = 0
        L_0x00b0:
            int r5 = r8.f6276a
            if (r1 >= r5) goto L_0x00c2
            androidx.recyclerview.widget.StaggeredGridLayoutManager$f[] r5 = r8.f6277b
            r5 = r5[r1]
            boolean r6 = r8.f6284i
            int r7 = r0.f6302b
            r5.b(r6, r7)
            int r1 = r1 + 1
            goto L_0x00b0
        L_0x00c2:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$b r1 = r8.f6295t
            androidx.recyclerview.widget.StaggeredGridLayoutManager$f[] r5 = r8.f6277b
            r1.d(r5)
        L_0x00c9:
            r8.detachAndScrapAttachedViews(r9)
            androidx.recyclerview.widget.l r1 = r8.f6282g
            r1.f6505a = r3
            r8.f6296u = r3
            androidx.recyclerview.widget.r r1 = r8.f6279d
            int r1 = r1.n()
            r8.U(r1)
            int r1 = r0.f6301a
            r8.T(r1, r10)
            boolean r1 = r0.f6303c
            if (r1 == 0) goto L_0x00fc
            r8.N(r2)
            androidx.recyclerview.widget.l r1 = r8.f6282g
            r8.l(r9, r1, r10)
            r8.N(r4)
            androidx.recyclerview.widget.l r1 = r8.f6282g
            int r2 = r0.f6301a
            int r5 = r1.f6508d
            int r2 = r2 + r5
            r1.f6507c = r2
            r8.l(r9, r1, r10)
            goto L_0x0113
        L_0x00fc:
            r8.N(r4)
            androidx.recyclerview.widget.l r1 = r8.f6282g
            r8.l(r9, r1, r10)
            r8.N(r2)
            androidx.recyclerview.widget.l r1 = r8.f6282g
            int r2 = r0.f6301a
            int r5 = r1.f6508d
            int r2 = r2 + r5
            r1.f6507c = r2
            r8.l(r9, r1, r10)
        L_0x0113:
            r8.M()
            int r1 = r8.getChildCount()
            if (r1 <= 0) goto L_0x012d
            boolean r1 = r8.f6284i
            if (r1 == 0) goto L_0x0127
            r8.r(r9, r10, r4)
            r8.s(r9, r10, r3)
            goto L_0x012d
        L_0x0127:
            r8.s(r9, r10, r4)
            r8.r(r9, r10, r3)
        L_0x012d:
            if (r11 == 0) goto L_0x015a
            boolean r11 = r10.e()
            if (r11 != 0) goto L_0x015a
            int r11 = r8.f6289n
            if (r11 == 0) goto L_0x014b
            int r11 = r8.getChildCount()
            if (r11 <= 0) goto L_0x014b
            boolean r11 = r8.f6296u
            if (r11 != 0) goto L_0x0149
            android.view.View r11 = r8.B()
            if (r11 == 0) goto L_0x014b
        L_0x0149:
            r11 = 1
            goto L_0x014c
        L_0x014b:
            r11 = 0
        L_0x014c:
            if (r11 == 0) goto L_0x015a
            java.lang.Runnable r11 = r8.f6299x
            r8.removeCallbacks(r11)
            boolean r11 = r8.g()
            if (r11 == 0) goto L_0x015a
            goto L_0x015b
        L_0x015a:
            r4 = 0
        L_0x015b:
            boolean r11 = r10.e()
            if (r11 == 0) goto L_0x0166
            androidx.recyclerview.widget.StaggeredGridLayoutManager$b r11 = r8.f6295t
            r11.c()
        L_0x0166:
            boolean r11 = r0.f6303c
            r8.f6290o = r11
            boolean r11 = r8.isLayoutRTL()
            r8.f6291p = r11
            if (r4 == 0) goto L_0x017a
            androidx.recyclerview.widget.StaggeredGridLayoutManager$b r11 = r8.f6295t
            r11.c()
            r8.F(r9, r10, r3)
        L_0x017a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.F(androidx.recyclerview.widget.RecyclerView$w, androidx.recyclerview.widget.RecyclerView$b0, boolean):void");
    }

    private boolean G(int i10) {
        boolean z10;
        boolean z11;
        boolean z12;
        if (this.f6280e == 0) {
            if (i10 == -1) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (z12 != this.f6284i) {
                return true;
            }
            return false;
        }
        if (i10 == -1) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10 == this.f6284i) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11 == isLayoutRTL()) {
            return true;
        }
        return false;
    }

    private void I(View view) {
        for (int i10 = this.f6276a - 1; i10 >= 0; i10--) {
            this.f6277b[i10].u(view);
        }
    }

    private void J(RecyclerView.w wVar, l lVar) {
        int i10;
        int i11;
        if (lVar.f6505a && !lVar.f6513i) {
            if (lVar.f6506b == 0) {
                if (lVar.f6509e == -1) {
                    K(wVar, lVar.f6511g);
                } else {
                    L(wVar, lVar.f6510f);
                }
            } else if (lVar.f6509e == -1) {
                int i12 = lVar.f6510f;
                int w10 = i12 - w(i12);
                if (w10 < 0) {
                    i11 = lVar.f6511g;
                } else {
                    i11 = lVar.f6511g - Math.min(w10, lVar.f6506b);
                }
                K(wVar, i11);
            } else {
                int x10 = x(lVar.f6511g) - lVar.f6511g;
                if (x10 < 0) {
                    i10 = lVar.f6510f;
                } else {
                    i10 = Math.min(x10, lVar.f6506b) + lVar.f6510f;
                }
                L(wVar, i10);
            }
        }
    }

    private void K(RecyclerView.w wVar, int i10) {
        int childCount = getChildCount() - 1;
        while (childCount >= 0) {
            View childAt = getChildAt(childCount);
            if (this.f6278c.g(childAt) >= i10 && this.f6278c.q(childAt) >= i10) {
                c cVar = (c) childAt.getLayoutParams();
                if (cVar.f6309b) {
                    int i11 = 0;
                    while (i11 < this.f6276a) {
                        if (this.f6277b[i11].f6326a.size() != 1) {
                            i11++;
                        } else {
                            return;
                        }
                    }
                    for (int i12 = 0; i12 < this.f6276a; i12++) {
                        this.f6277b[i12].s();
                    }
                } else if (cVar.f6308a.f6326a.size() != 1) {
                    cVar.f6308a.s();
                } else {
                    return;
                }
                removeAndRecycleView(childAt, wVar);
                childCount--;
            } else {
                return;
            }
        }
    }

    private void L(RecyclerView.w wVar, int i10) {
        while (getChildCount() > 0) {
            View childAt = getChildAt(0);
            if (this.f6278c.d(childAt) <= i10 && this.f6278c.p(childAt) <= i10) {
                c cVar = (c) childAt.getLayoutParams();
                if (cVar.f6309b) {
                    int i11 = 0;
                    while (i11 < this.f6276a) {
                        if (this.f6277b[i11].f6326a.size() != 1) {
                            i11++;
                        } else {
                            return;
                        }
                    }
                    for (int i12 = 0; i12 < this.f6276a; i12++) {
                        this.f6277b[i12].t();
                    }
                } else if (cVar.f6308a.f6326a.size() != 1) {
                    cVar.f6308a.t();
                } else {
                    return;
                }
                removeAndRecycleView(childAt, wVar);
            } else {
                return;
            }
        }
    }

    private void M() {
        if (this.f6279d.k() != 1073741824) {
            float f10 = 0.0f;
            int childCount = getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = getChildAt(i10);
                float e10 = (float) this.f6279d.e(childAt);
                if (e10 >= f10) {
                    if (((c) childAt.getLayoutParams()).a()) {
                        e10 = (e10 * 1.0f) / ((float) this.f6276a);
                    }
                    f10 = Math.max(f10, e10);
                }
            }
            int i11 = this.f6281f;
            int round = Math.round(f10 * ((float) this.f6276a));
            if (this.f6279d.k() == Integer.MIN_VALUE) {
                round = Math.min(round, this.f6279d.n());
            }
            U(round);
            if (this.f6281f != i11) {
                for (int i12 = 0; i12 < childCount; i12++) {
                    View childAt2 = getChildAt(i12);
                    c cVar = (c) childAt2.getLayoutParams();
                    if (!cVar.f6309b) {
                        if (!isLayoutRTL() || this.f6280e != 1) {
                            int i13 = cVar.f6308a.f6330e;
                            int i14 = this.f6281f * i13;
                            int i15 = i13 * i11;
                            if (this.f6280e == 1) {
                                childAt2.offsetLeftAndRight(i14 - i15);
                            } else {
                                childAt2.offsetTopAndBottom(i14 - i15);
                            }
                        } else {
                            int i16 = this.f6276a;
                            int i17 = cVar.f6308a.f6330e;
                            childAt2.offsetLeftAndRight(((-((i16 - 1) - i17)) * this.f6281f) - ((-((i16 - 1) - i17)) * i11));
                        }
                    }
                }
            }
        }
    }

    private void N(int i10) {
        boolean z10;
        l lVar = this.f6282g;
        lVar.f6509e = i10;
        boolean z11 = this.f6284i;
        int i11 = 1;
        if (i10 == -1) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z11 != z10) {
            i11 = -1;
        }
        lVar.f6508d = i11;
    }

    private void P(int i10, int i11) {
        for (int i12 = 0; i12 < this.f6276a; i12++) {
            if (!this.f6277b[i12].f6326a.isEmpty()) {
                V(this.f6277b[i12], i10, i11);
            }
        }
    }

    private boolean Q(RecyclerView.b0 b0Var, b bVar) {
        int i10;
        if (this.f6290o) {
            i10 = q(b0Var.b());
        } else {
            i10 = m(b0Var.b());
        }
        bVar.f6301a = i10;
        bVar.f6302b = Integer.MIN_VALUE;
        return true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0036  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x004d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void T(int r5, androidx.recyclerview.widget.RecyclerView.b0 r6) {
        /*
            r4 = this;
            androidx.recyclerview.widget.l r0 = r4.f6282g
            r1 = 0
            r0.f6506b = r1
            r0.f6507c = r5
            boolean r0 = r4.isSmoothScrolling()
            r2 = 1
            if (r0 == 0) goto L_0x002e
            int r6 = r6.c()
            r0 = -1
            if (r6 == r0) goto L_0x002e
            boolean r0 = r4.f6284i
            if (r6 >= r5) goto L_0x001b
            r5 = 1
            goto L_0x001c
        L_0x001b:
            r5 = 0
        L_0x001c:
            if (r0 != r5) goto L_0x0025
            androidx.recyclerview.widget.r r5 = r4.f6278c
            int r5 = r5.n()
            goto L_0x002f
        L_0x0025:
            androidx.recyclerview.widget.r r5 = r4.f6278c
            int r5 = r5.n()
            r6 = r5
            r5 = 0
            goto L_0x0030
        L_0x002e:
            r5 = 0
        L_0x002f:
            r6 = 0
        L_0x0030:
            boolean r0 = r4.getClipToPadding()
            if (r0 == 0) goto L_0x004d
            androidx.recyclerview.widget.l r0 = r4.f6282g
            androidx.recyclerview.widget.r r3 = r4.f6278c
            int r3 = r3.m()
            int r3 = r3 - r6
            r0.f6510f = r3
            androidx.recyclerview.widget.l r6 = r4.f6282g
            androidx.recyclerview.widget.r r0 = r4.f6278c
            int r0 = r0.i()
            int r0 = r0 + r5
            r6.f6511g = r0
            goto L_0x005d
        L_0x004d:
            androidx.recyclerview.widget.l r0 = r4.f6282g
            androidx.recyclerview.widget.r r3 = r4.f6278c
            int r3 = r3.h()
            int r3 = r3 + r5
            r0.f6511g = r3
            androidx.recyclerview.widget.l r5 = r4.f6282g
            int r6 = -r6
            r5.f6510f = r6
        L_0x005d:
            androidx.recyclerview.widget.l r5 = r4.f6282g
            r5.f6512h = r1
            r5.f6505a = r2
            androidx.recyclerview.widget.r r6 = r4.f6278c
            int r6 = r6.k()
            if (r6 != 0) goto L_0x0074
            androidx.recyclerview.widget.r r6 = r4.f6278c
            int r6 = r6.h()
            if (r6 != 0) goto L_0x0074
            r1 = 1
        L_0x0074:
            r5.f6513i = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.T(int, androidx.recyclerview.widget.RecyclerView$b0):void");
    }

    private void V(f fVar, int i10, int i11) {
        int j10 = fVar.j();
        if (i10 == -1) {
            if (fVar.o() + j10 <= i11) {
                this.f6285j.set(fVar.f6330e, false);
            }
        } else if (fVar.k() - j10 >= i11) {
            this.f6285j.set(fVar.f6330e, false);
        }
    }

    private int W(int i10, int i11, int i12) {
        if (i11 == 0 && i12 == 0) {
            return i10;
        }
        int mode = View.MeasureSpec.getMode(i10);
        if (mode == Integer.MIN_VALUE || mode == 1073741824) {
            return View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i10) - i11) - i12), mode);
        }
        return i10;
    }

    private void a(View view) {
        for (int i10 = this.f6276a - 1; i10 >= 0; i10--) {
            this.f6277b[i10].a(view);
        }
    }

    private void b(b bVar) {
        int i10;
        e eVar = this.f6292q;
        int i11 = eVar.f6318c;
        if (i11 > 0) {
            if (i11 == this.f6276a) {
                for (int i12 = 0; i12 < this.f6276a; i12++) {
                    this.f6277b[i12].e();
                    e eVar2 = this.f6292q;
                    int i13 = eVar2.f6319d[i12];
                    if (i13 != Integer.MIN_VALUE) {
                        if (eVar2.f6324i) {
                            i10 = this.f6278c.i();
                        } else {
                            i10 = this.f6278c.m();
                        }
                        i13 += i10;
                    }
                    this.f6277b[i12].v(i13);
                }
            } else {
                eVar.b();
                e eVar3 = this.f6292q;
                eVar3.f6316a = eVar3.f6317b;
            }
        }
        e eVar4 = this.f6292q;
        this.f6291p = eVar4.f6325j;
        setReverseLayout(eVar4.f6323h);
        resolveShouldLayoutReverse();
        e eVar5 = this.f6292q;
        int i14 = eVar5.f6316a;
        if (i14 != -1) {
            this.f6286k = i14;
            bVar.f6303c = eVar5.f6324i;
        } else {
            bVar.f6303c = this.f6284i;
        }
        if (eVar5.f6320e > 1) {
            d dVar = this.f6288m;
            dVar.f6310a = eVar5.f6321f;
            dVar.f6311b = eVar5.f6322g;
        }
    }

    private int computeScrollExtent(RecyclerView.b0 b0Var) {
        if (getChildCount() == 0) {
            return 0;
        }
        return u.a(b0Var, this.f6278c, o(!this.f6297v), n(!this.f6297v), this, this.f6297v);
    }

    private int computeScrollOffset(RecyclerView.b0 b0Var) {
        if (getChildCount() == 0) {
            return 0;
        }
        return u.b(b0Var, this.f6278c, o(!this.f6297v), n(!this.f6297v), this, this.f6297v, this.f6284i);
    }

    private int computeScrollRange(RecyclerView.b0 b0Var) {
        if (getChildCount() == 0) {
            return 0;
        }
        return u.c(b0Var, this.f6278c, o(!this.f6297v), n(!this.f6297v), this, this.f6297v);
    }

    private int convertFocusDirectionToLayoutDirection(int i10) {
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 17) {
                    if (i10 != 33) {
                        if (i10 != 66) {
                            if (i10 == 130 && this.f6280e == 1) {
                                return 1;
                            }
                            return Integer.MIN_VALUE;
                        } else if (this.f6280e == 0) {
                            return 1;
                        } else {
                            return Integer.MIN_VALUE;
                        }
                    } else if (this.f6280e == 1) {
                        return -1;
                    } else {
                        return Integer.MIN_VALUE;
                    }
                } else if (this.f6280e == 0) {
                    return -1;
                } else {
                    return Integer.MIN_VALUE;
                }
            } else if (this.f6280e != 1 && isLayoutRTL()) {
                return -1;
            } else {
                return 1;
            }
        } else if (this.f6280e != 1 && isLayoutRTL()) {
            return 1;
        } else {
            return -1;
        }
    }

    private void e(View view, c cVar, l lVar) {
        if (lVar.f6509e == 1) {
            if (cVar.f6309b) {
                a(view);
            } else {
                cVar.f6308a.a(view);
            }
        } else if (cVar.f6309b) {
            I(view);
        } else {
            cVar.f6308a.u(view);
        }
    }

    private int f(int i10) {
        boolean z10;
        if (getChildCount() != 0) {
            if (i10 < t()) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10 != this.f6284i) {
                return -1;
            }
            return 1;
        } else if (this.f6284i) {
            return 1;
        } else {
            return -1;
        }
    }

    private boolean h(f fVar) {
        if (this.f6284i) {
            if (fVar.k() < this.f6278c.i()) {
                ArrayList<View> arrayList = fVar.f6326a;
                return !fVar.n(arrayList.get(arrayList.size() - 1)).f6309b;
            }
        } else if (fVar.o() > this.f6278c.m()) {
            return !fVar.n(fVar.f6326a.get(0)).f6309b;
        }
        return false;
    }

    private d.a i(int i10) {
        d.a aVar = new d.a();
        aVar.f6314c = new int[this.f6276a];
        for (int i11 = 0; i11 < this.f6276a; i11++) {
            aVar.f6314c[i11] = i10 - this.f6277b[i11].l(i10);
        }
        return aVar;
    }

    private d.a j(int i10) {
        d.a aVar = new d.a();
        aVar.f6314c = new int[this.f6276a];
        for (int i11 = 0; i11 < this.f6276a; i11++) {
            aVar.f6314c[i11] = this.f6277b[i11].p(i10) - i10;
        }
        return aVar;
    }

    private void k() {
        this.f6278c = r.b(this, this.f6280e);
        this.f6279d = r.b(this, 1 - this.f6280e);
    }

    /* JADX WARNING: type inference failed for: r9v0 */
    /* JADX WARNING: type inference failed for: r9v1, types: [int, boolean] */
    /* JADX WARNING: type inference failed for: r9v5 */
    private int l(RecyclerView.w wVar, l lVar, RecyclerView.b0 b0Var) {
        int i10;
        int i11;
        int i12;
        boolean z10;
        f fVar;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        boolean z11;
        int i19;
        int i20;
        int i21;
        RecyclerView.w wVar2 = wVar;
        l lVar2 = lVar;
        ? r92 = 0;
        this.f6285j.set(0, this.f6276a, true);
        if (!this.f6282g.f6513i) {
            if (lVar2.f6509e == 1) {
                i21 = lVar2.f6511g + lVar2.f6506b;
            } else {
                i21 = lVar2.f6510f - lVar2.f6506b;
            }
            i10 = i21;
        } else if (lVar2.f6509e == 1) {
            i10 = Integer.MAX_VALUE;
        } else {
            i10 = Integer.MIN_VALUE;
        }
        P(lVar2.f6509e, i10);
        if (this.f6284i) {
            i11 = this.f6278c.i();
        } else {
            i11 = this.f6278c.m();
        }
        int i22 = i11;
        boolean z12 = false;
        while (lVar.a(b0Var) && (this.f6282g.f6513i || !this.f6285j.isEmpty())) {
            View b10 = lVar2.b(wVar2);
            c cVar = (c) b10.getLayoutParams();
            int viewLayoutPosition = cVar.getViewLayoutPosition();
            int g10 = this.f6288m.g(viewLayoutPosition);
            if (g10 == -1) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                if (cVar.f6309b) {
                    fVar = this.f6277b[r92];
                } else {
                    fVar = z(lVar2);
                }
                this.f6288m.n(viewLayoutPosition, fVar);
            } else {
                fVar = this.f6277b[g10];
            }
            f fVar2 = fVar;
            cVar.f6308a = fVar2;
            if (lVar2.f6509e == 1) {
                addView(b10);
            } else {
                addView(b10, r92);
            }
            E(b10, cVar, r92);
            if (lVar2.f6509e == 1) {
                if (cVar.f6309b) {
                    i20 = v(i22);
                } else {
                    i20 = fVar2.l(i22);
                }
                int e10 = this.f6278c.e(b10) + i20;
                if (z10 && cVar.f6309b) {
                    d.a i23 = i(i20);
                    i23.f6313b = -1;
                    i23.f6312a = viewLayoutPosition;
                    this.f6288m.a(i23);
                }
                i13 = e10;
                i14 = i20;
            } else {
                if (cVar.f6309b) {
                    i19 = y(i22);
                } else {
                    i19 = fVar2.p(i22);
                }
                i14 = i19 - this.f6278c.e(b10);
                if (z10 && cVar.f6309b) {
                    d.a j10 = j(i19);
                    j10.f6313b = 1;
                    j10.f6312a = viewLayoutPosition;
                    this.f6288m.a(j10);
                }
                i13 = i19;
            }
            if (cVar.f6309b && lVar2.f6508d == -1) {
                if (z10) {
                    this.f6296u = true;
                } else {
                    if (lVar2.f6509e == 1) {
                        z11 = c();
                    } else {
                        z11 = d();
                    }
                    if (!z11) {
                        d.a f10 = this.f6288m.f(viewLayoutPosition);
                        if (f10 != null) {
                            f10.f6315d = true;
                        }
                        this.f6296u = true;
                    }
                }
            }
            e(b10, cVar, lVar2);
            if (!isLayoutRTL() || this.f6280e != 1) {
                if (cVar.f6309b) {
                    i17 = this.f6279d.m();
                } else {
                    i17 = (fVar2.f6330e * this.f6281f) + this.f6279d.m();
                }
                i16 = i17;
                i15 = this.f6279d.e(b10) + i17;
            } else {
                if (cVar.f6309b) {
                    i18 = this.f6279d.i();
                } else {
                    i18 = this.f6279d.i() - (((this.f6276a - 1) - fVar2.f6330e) * this.f6281f);
                }
                i15 = i18;
                i16 = i18 - this.f6279d.e(b10);
            }
            if (this.f6280e == 1) {
                layoutDecoratedWithMargins(b10, i16, i14, i15, i13);
            } else {
                layoutDecoratedWithMargins(b10, i14, i16, i13, i15);
            }
            if (cVar.f6309b) {
                P(this.f6282g.f6509e, i10);
            } else {
                V(fVar2, this.f6282g.f6509e, i10);
            }
            J(wVar2, this.f6282g);
            if (this.f6282g.f6512h && b10.hasFocusable()) {
                if (cVar.f6309b) {
                    this.f6285j.clear();
                } else {
                    this.f6285j.set(fVar2.f6330e, false);
                    z12 = true;
                    r92 = 0;
                }
            }
            z12 = true;
            r92 = 0;
        }
        if (!z12) {
            J(wVar2, this.f6282g);
        }
        if (this.f6282g.f6509e == -1) {
            i12 = this.f6278c.m() - y(this.f6278c.m());
        } else {
            i12 = v(this.f6278c.i()) - this.f6278c.i();
        }
        if (i12 > 0) {
            return Math.min(lVar2.f6506b, i12);
        }
        return 0;
    }

    private int m(int i10) {
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            int position = getPosition(getChildAt(i11));
            if (position >= 0 && position < i10) {
                return position;
            }
        }
        return 0;
    }

    private int q(int i10) {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            int position = getPosition(getChildAt(childCount));
            if (position >= 0 && position < i10) {
                return position;
            }
        }
        return 0;
    }

    private void r(RecyclerView.w wVar, RecyclerView.b0 b0Var, boolean z10) {
        int i10;
        int v10 = v(Integer.MIN_VALUE);
        if (v10 != Integer.MIN_VALUE && (i10 = this.f6278c.i() - v10) > 0) {
            int i11 = i10 - (-scrollBy(-i10, wVar, b0Var));
            if (z10 && i11 > 0) {
                this.f6278c.r(i11);
            }
        }
    }

    private void resolveShouldLayoutReverse() {
        if (this.f6280e == 1 || !isLayoutRTL()) {
            this.f6284i = this.f6283h;
        } else {
            this.f6284i = !this.f6283h;
        }
    }

    private void s(RecyclerView.w wVar, RecyclerView.b0 b0Var, boolean z10) {
        int m10;
        int y10 = y(Integer.MAX_VALUE);
        if (y10 != Integer.MAX_VALUE && (m10 = y10 - this.f6278c.m()) > 0) {
            int scrollBy = m10 - scrollBy(m10, wVar, b0Var);
            if (z10 && scrollBy > 0) {
                this.f6278c.r(-scrollBy);
            }
        }
    }

    private int v(int i10) {
        int l10 = this.f6277b[0].l(i10);
        for (int i11 = 1; i11 < this.f6276a; i11++) {
            int l11 = this.f6277b[i11].l(i10);
            if (l11 > l10) {
                l10 = l11;
            }
        }
        return l10;
    }

    private int w(int i10) {
        int p10 = this.f6277b[0].p(i10);
        for (int i11 = 1; i11 < this.f6276a; i11++) {
            int p11 = this.f6277b[i11].p(i10);
            if (p11 > p10) {
                p10 = p11;
            }
        }
        return p10;
    }

    private int x(int i10) {
        int l10 = this.f6277b[0].l(i10);
        for (int i11 = 1; i11 < this.f6276a; i11++) {
            int l11 = this.f6277b[i11].l(i10);
            if (l11 < l10) {
                l10 = l11;
            }
        }
        return l10;
    }

    private int y(int i10) {
        int p10 = this.f6277b[0].p(i10);
        for (int i11 = 1; i11 < this.f6276a; i11++) {
            int p11 = this.f6277b[i11].p(i10);
            if (p11 < p10) {
                p10 = p11;
            }
        }
        return p10;
    }

    private f z(l lVar) {
        int i10;
        int i11;
        int i12 = -1;
        if (G(lVar.f6509e)) {
            i11 = this.f6276a - 1;
            i10 = -1;
        } else {
            i11 = 0;
            i12 = this.f6276a;
            i10 = 1;
        }
        f fVar = null;
        if (lVar.f6509e == 1) {
            int i13 = Integer.MAX_VALUE;
            int m10 = this.f6278c.m();
            while (i11 != i12) {
                f fVar2 = this.f6277b[i11];
                int l10 = fVar2.l(m10);
                if (l10 < i13) {
                    fVar = fVar2;
                    i13 = l10;
                }
                i11 += i10;
            }
            return fVar;
        }
        int i14 = Integer.MIN_VALUE;
        int i15 = this.f6278c.i();
        while (i11 != i12) {
            f fVar3 = this.f6277b[i11];
            int p10 = fVar3.p(i15);
            if (p10 > i14) {
                fVar = fVar3;
                i14 = p10;
            }
            i11 += i10;
        }
        return fVar;
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0074, code lost:
        if (r10 == r11) goto L_0x0088;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0086, code lost:
        if (r10 == r11) goto L_0x0088;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x008a, code lost:
        r10 = false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public android.view.View B() {
        /*
            r12 = this;
            int r0 = r12.getChildCount()
            r1 = 1
            int r0 = r0 - r1
            java.util.BitSet r2 = new java.util.BitSet
            int r3 = r12.f6276a
            r2.<init>(r3)
            int r3 = r12.f6276a
            r4 = 0
            r2.set(r4, r3, r1)
            int r3 = r12.f6280e
            r5 = -1
            if (r3 != r1) goto L_0x0020
            boolean r3 = r12.isLayoutRTL()
            if (r3 == 0) goto L_0x0020
            r3 = 1
            goto L_0x0021
        L_0x0020:
            r3 = -1
        L_0x0021:
            boolean r6 = r12.f6284i
            if (r6 == 0) goto L_0x0027
            r6 = -1
            goto L_0x002b
        L_0x0027:
            int r0 = r0 + 1
            r6 = r0
            r0 = 0
        L_0x002b:
            if (r0 >= r6) goto L_0x002e
            r5 = 1
        L_0x002e:
            if (r0 == r6) goto L_0x00ab
            android.view.View r7 = r12.getChildAt(r0)
            android.view.ViewGroup$LayoutParams r8 = r7.getLayoutParams()
            androidx.recyclerview.widget.StaggeredGridLayoutManager$c r8 = (androidx.recyclerview.widget.StaggeredGridLayoutManager.c) r8
            androidx.recyclerview.widget.StaggeredGridLayoutManager$f r9 = r8.f6308a
            int r9 = r9.f6330e
            boolean r9 = r2.get(r9)
            if (r9 == 0) goto L_0x0054
            androidx.recyclerview.widget.StaggeredGridLayoutManager$f r9 = r8.f6308a
            boolean r9 = r12.h(r9)
            if (r9 == 0) goto L_0x004d
            return r7
        L_0x004d:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$f r9 = r8.f6308a
            int r9 = r9.f6330e
            r2.clear(r9)
        L_0x0054:
            boolean r9 = r8.f6309b
            if (r9 == 0) goto L_0x0059
            goto L_0x00a9
        L_0x0059:
            int r9 = r0 + r5
            if (r9 == r6) goto L_0x00a9
            android.view.View r9 = r12.getChildAt(r9)
            boolean r10 = r12.f6284i
            if (r10 == 0) goto L_0x0077
            androidx.recyclerview.widget.r r10 = r12.f6278c
            int r10 = r10.d(r7)
            androidx.recyclerview.widget.r r11 = r12.f6278c
            int r11 = r11.d(r9)
            if (r10 >= r11) goto L_0x0074
            return r7
        L_0x0074:
            if (r10 != r11) goto L_0x008a
            goto L_0x0088
        L_0x0077:
            androidx.recyclerview.widget.r r10 = r12.f6278c
            int r10 = r10.g(r7)
            androidx.recyclerview.widget.r r11 = r12.f6278c
            int r11 = r11.g(r9)
            if (r10 <= r11) goto L_0x0086
            return r7
        L_0x0086:
            if (r10 != r11) goto L_0x008a
        L_0x0088:
            r10 = 1
            goto L_0x008b
        L_0x008a:
            r10 = 0
        L_0x008b:
            if (r10 == 0) goto L_0x00a9
            android.view.ViewGroup$LayoutParams r9 = r9.getLayoutParams()
            androidx.recyclerview.widget.StaggeredGridLayoutManager$c r9 = (androidx.recyclerview.widget.StaggeredGridLayoutManager.c) r9
            androidx.recyclerview.widget.StaggeredGridLayoutManager$f r8 = r8.f6308a
            int r8 = r8.f6330e
            androidx.recyclerview.widget.StaggeredGridLayoutManager$f r9 = r9.f6308a
            int r9 = r9.f6330e
            int r8 = r8 - r9
            if (r8 >= 0) goto L_0x00a0
            r8 = 1
            goto L_0x00a1
        L_0x00a0:
            r8 = 0
        L_0x00a1:
            if (r3 >= 0) goto L_0x00a5
            r9 = 1
            goto L_0x00a6
        L_0x00a5:
            r9 = 0
        L_0x00a6:
            if (r8 == r9) goto L_0x00a9
            return r7
        L_0x00a9:
            int r0 = r0 + r5
            goto L_0x002e
        L_0x00ab:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.B():android.view.View");
    }

    public void C() {
        this.f6288m.b();
        requestLayout();
    }

    /* access modifiers changed from: package-private */
    public void H(int i10, RecyclerView.b0 b0Var) {
        int i11;
        int i12;
        if (i10 > 0) {
            i12 = u();
            i11 = 1;
        } else {
            i12 = t();
            i11 = -1;
        }
        this.f6282g.f6505a = true;
        T(i12, b0Var);
        N(i11);
        l lVar = this.f6282g;
        lVar.f6507c = i12 + lVar.f6508d;
        lVar.f6506b = Math.abs(i10);
    }

    public void O(int i10) {
        assertNotInLayoutOrScroll((String) null);
        if (i10 != this.f6276a) {
            C();
            this.f6276a = i10;
            this.f6285j = new BitSet(this.f6276a);
            this.f6277b = new f[this.f6276a];
            for (int i11 = 0; i11 < this.f6276a; i11++) {
                this.f6277b[i11] = new f(i11);
            }
            requestLayout();
        }
    }

    /* access modifiers changed from: package-private */
    public boolean R(RecyclerView.b0 b0Var, b bVar) {
        int i10;
        int i11;
        int i12;
        boolean z10 = false;
        if (!b0Var.e() && (i10 = this.f6286k) != -1) {
            if (i10 < 0 || i10 >= b0Var.b()) {
                this.f6286k = -1;
                this.f6287l = Integer.MIN_VALUE;
            } else {
                e eVar = this.f6292q;
                if (eVar == null || eVar.f6316a == -1 || eVar.f6318c < 1) {
                    View findViewByPosition = findViewByPosition(this.f6286k);
                    if (findViewByPosition != null) {
                        if (this.f6284i) {
                            i11 = u();
                        } else {
                            i11 = t();
                        }
                        bVar.f6301a = i11;
                        if (this.f6287l != Integer.MIN_VALUE) {
                            if (bVar.f6303c) {
                                bVar.f6302b = (this.f6278c.i() - this.f6287l) - this.f6278c.d(findViewByPosition);
                            } else {
                                bVar.f6302b = (this.f6278c.m() + this.f6287l) - this.f6278c.g(findViewByPosition);
                            }
                            return true;
                        } else if (this.f6278c.e(findViewByPosition) > this.f6278c.n()) {
                            if (bVar.f6303c) {
                                i12 = this.f6278c.i();
                            } else {
                                i12 = this.f6278c.m();
                            }
                            bVar.f6302b = i12;
                            return true;
                        } else {
                            int g10 = this.f6278c.g(findViewByPosition) - this.f6278c.m();
                            if (g10 < 0) {
                                bVar.f6302b = -g10;
                                return true;
                            }
                            int i13 = this.f6278c.i() - this.f6278c.d(findViewByPosition);
                            if (i13 < 0) {
                                bVar.f6302b = i13;
                                return true;
                            }
                            bVar.f6302b = Integer.MIN_VALUE;
                        }
                    } else {
                        int i14 = this.f6286k;
                        bVar.f6301a = i14;
                        int i15 = this.f6287l;
                        if (i15 == Integer.MIN_VALUE) {
                            if (f(i14) == 1) {
                                z10 = true;
                            }
                            bVar.f6303c = z10;
                            bVar.a();
                        } else {
                            bVar.b(i15);
                        }
                        bVar.f6304d = true;
                    }
                } else {
                    bVar.f6302b = Integer.MIN_VALUE;
                    bVar.f6301a = this.f6286k;
                }
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: package-private */
    public void S(RecyclerView.b0 b0Var, b bVar) {
        if (!R(b0Var, bVar) && !Q(b0Var, bVar)) {
            bVar.a();
            bVar.f6301a = 0;
        }
    }

    /* access modifiers changed from: package-private */
    public void U(int i10) {
        this.f6281f = i10 / this.f6276a;
        this.f6293r = View.MeasureSpec.makeMeasureSpec(i10, this.f6279d.k());
    }

    public void assertNotInLayoutOrScroll(String str) {
        if (this.f6292q == null) {
            super.assertNotInLayoutOrScroll(str);
        }
    }

    /* access modifiers changed from: package-private */
    public boolean c() {
        int l10 = this.f6277b[0].l(Integer.MIN_VALUE);
        for (int i10 = 1; i10 < this.f6276a; i10++) {
            if (this.f6277b[i10].l(Integer.MIN_VALUE) != l10) {
                return false;
            }
        }
        return true;
    }

    public boolean canScrollHorizontally() {
        return this.f6280e == 0;
    }

    public boolean canScrollVertically() {
        return this.f6280e == 1;
    }

    public boolean checkLayoutParams(RecyclerView.q qVar) {
        return qVar instanceof c;
    }

    public void collectAdjacentPrefetchPositions(int i10, int i11, RecyclerView.b0 b0Var, RecyclerView.p.c cVar) {
        int i12;
        int i13;
        if (this.f6280e != 0) {
            i10 = i11;
        }
        if (getChildCount() != 0 && i10 != 0) {
            H(i10, b0Var);
            int[] iArr = this.f6298w;
            if (iArr == null || iArr.length < this.f6276a) {
                this.f6298w = new int[this.f6276a];
            }
            int i14 = 0;
            for (int i15 = 0; i15 < this.f6276a; i15++) {
                l lVar = this.f6282g;
                if (lVar.f6508d == -1) {
                    i13 = lVar.f6510f;
                    i12 = this.f6277b[i15].p(i13);
                } else {
                    i13 = this.f6277b[i15].l(lVar.f6511g);
                    i12 = this.f6282g.f6511g;
                }
                int i16 = i13 - i12;
                if (i16 >= 0) {
                    this.f6298w[i14] = i16;
                    i14++;
                }
            }
            Arrays.sort(this.f6298w, 0, i14);
            for (int i17 = 0; i17 < i14 && this.f6282g.a(b0Var); i17++) {
                cVar.a(this.f6282g.f6507c, this.f6298w[i17]);
                l lVar2 = this.f6282g;
                lVar2.f6507c += lVar2.f6508d;
            }
        }
    }

    public int computeHorizontalScrollExtent(RecyclerView.b0 b0Var) {
        return computeScrollExtent(b0Var);
    }

    public int computeHorizontalScrollOffset(RecyclerView.b0 b0Var) {
        return computeScrollOffset(b0Var);
    }

    public int computeHorizontalScrollRange(RecyclerView.b0 b0Var) {
        return computeScrollRange(b0Var);
    }

    public PointF computeScrollVectorForPosition(int i10) {
        int f10 = f(i10);
        PointF pointF = new PointF();
        if (f10 == 0) {
            return null;
        }
        if (this.f6280e == 0) {
            pointF.x = (float) f10;
            pointF.y = 0.0f;
        } else {
            pointF.x = 0.0f;
            pointF.y = (float) f10;
        }
        return pointF;
    }

    public int computeVerticalScrollExtent(RecyclerView.b0 b0Var) {
        return computeScrollExtent(b0Var);
    }

    public int computeVerticalScrollOffset(RecyclerView.b0 b0Var) {
        return computeScrollOffset(b0Var);
    }

    public int computeVerticalScrollRange(RecyclerView.b0 b0Var) {
        return computeScrollRange(b0Var);
    }

    /* access modifiers changed from: package-private */
    public boolean d() {
        int p10 = this.f6277b[0].p(Integer.MIN_VALUE);
        for (int i10 = 1; i10 < this.f6276a; i10++) {
            if (this.f6277b[i10].p(Integer.MIN_VALUE) != p10) {
                return false;
            }
        }
        return true;
    }

    /* access modifiers changed from: package-private */
    public boolean g() {
        int i10;
        int i11;
        int i12;
        if (getChildCount() == 0 || this.f6289n == 0 || !isAttachedToWindow()) {
            return false;
        }
        if (this.f6284i) {
            i11 = u();
            i10 = t();
        } else {
            i11 = t();
            i10 = u();
        }
        if (i11 == 0 && B() != null) {
            this.f6288m.b();
            requestSimpleAnimationsInNextLayout();
            requestLayout();
            return true;
        } else if (!this.f6296u) {
            return false;
        } else {
            if (this.f6284i) {
                i12 = -1;
            } else {
                i12 = 1;
            }
            int i13 = i10 + 1;
            d.a e10 = this.f6288m.e(i11, i13, i12, true);
            if (e10 == null) {
                this.f6296u = false;
                this.f6288m.d(i13);
                return false;
            }
            d.a e11 = this.f6288m.e(i11, e10.f6312a, i12 * -1, true);
            if (e11 == null) {
                this.f6288m.d(e10.f6312a);
            } else {
                this.f6288m.d(e11.f6312a + 1);
            }
            requestSimpleAnimationsInNextLayout();
            requestLayout();
            return true;
        }
    }

    public RecyclerView.q generateDefaultLayoutParams() {
        if (this.f6280e == 0) {
            return new c(-2, -1);
        }
        return new c(-1, -2);
    }

    public RecyclerView.q generateLayoutParams(Context context, AttributeSet attributeSet) {
        return new c(context, attributeSet);
    }

    public boolean isAutoMeasureEnabled() {
        return this.f6289n != 0;
    }

    /* access modifiers changed from: package-private */
    public boolean isLayoutRTL() {
        return getLayoutDirection() == 1;
    }

    /* access modifiers changed from: package-private */
    public View n(boolean z10) {
        int m10 = this.f6278c.m();
        int i10 = this.f6278c.i();
        View view = null;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            int g10 = this.f6278c.g(childAt);
            int d10 = this.f6278c.d(childAt);
            if (d10 > m10 && g10 < i10) {
                if (d10 <= i10 || !z10) {
                    return childAt;
                }
                if (view == null) {
                    view = childAt;
                }
            }
        }
        return view;
    }

    /* access modifiers changed from: package-private */
    public View o(boolean z10) {
        int m10 = this.f6278c.m();
        int i10 = this.f6278c.i();
        int childCount = getChildCount();
        View view = null;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            int g10 = this.f6278c.g(childAt);
            if (this.f6278c.d(childAt) > m10 && g10 < i10) {
                if (g10 >= m10 || !z10) {
                    return childAt;
                }
                if (view == null) {
                    view = childAt;
                }
            }
        }
        return view;
    }

    public void offsetChildrenHorizontal(int i10) {
        super.offsetChildrenHorizontal(i10);
        for (int i11 = 0; i11 < this.f6276a; i11++) {
            this.f6277b[i11].r(i10);
        }
    }

    public void offsetChildrenVertical(int i10) {
        super.offsetChildrenVertical(i10);
        for (int i11 = 0; i11 < this.f6276a; i11++) {
            this.f6277b[i11].r(i10);
        }
    }

    public void onAdapterChanged(@Nullable RecyclerView.h hVar, @Nullable RecyclerView.h hVar2) {
        this.f6288m.b();
        for (int i10 = 0; i10 < this.f6276a; i10++) {
            this.f6277b[i10].e();
        }
    }

    public void onDetachedFromWindow(RecyclerView recyclerView, RecyclerView.w wVar) {
        super.onDetachedFromWindow(recyclerView, wVar);
        removeCallbacks(this.f6299x);
        for (int i10 = 0; i10 < this.f6276a; i10++) {
            this.f6277b[i10].e();
        }
        recyclerView.requestLayout();
    }

    @Nullable
    public View onFocusSearchFailed(View view, int i10, RecyclerView.w wVar, RecyclerView.b0 b0Var) {
        View findContainingItemView;
        int i11;
        boolean z10;
        boolean z11;
        int i12;
        int i13;
        int i14;
        View m10;
        if (getChildCount() == 0 || (findContainingItemView = findContainingItemView(view)) == null) {
            return null;
        }
        resolveShouldLayoutReverse();
        int convertFocusDirectionToLayoutDirection = convertFocusDirectionToLayoutDirection(i10);
        if (convertFocusDirectionToLayoutDirection == Integer.MIN_VALUE) {
            return null;
        }
        c cVar = (c) findContainingItemView.getLayoutParams();
        boolean z12 = cVar.f6309b;
        f fVar = cVar.f6308a;
        if (convertFocusDirectionToLayoutDirection == 1) {
            i11 = u();
        } else {
            i11 = t();
        }
        T(i11, b0Var);
        N(convertFocusDirectionToLayoutDirection);
        l lVar = this.f6282g;
        lVar.f6507c = lVar.f6508d + i11;
        lVar.f6506b = (int) (((float) this.f6278c.n()) * 0.33333334f);
        l lVar2 = this.f6282g;
        lVar2.f6512h = true;
        lVar2.f6505a = false;
        l(wVar, lVar2, b0Var);
        this.f6290o = this.f6284i;
        if (!z12 && (m10 = fVar.m(i11, convertFocusDirectionToLayoutDirection)) != null && m10 != findContainingItemView) {
            return m10;
        }
        if (G(convertFocusDirectionToLayoutDirection)) {
            for (int i15 = this.f6276a - 1; i15 >= 0; i15--) {
                View m11 = this.f6277b[i15].m(i11, convertFocusDirectionToLayoutDirection);
                if (m11 != null && m11 != findContainingItemView) {
                    return m11;
                }
            }
        } else {
            for (int i16 = 0; i16 < this.f6276a; i16++) {
                View m12 = this.f6277b[i16].m(i11, convertFocusDirectionToLayoutDirection);
                if (m12 != null && m12 != findContainingItemView) {
                    return m12;
                }
            }
        }
        boolean z13 = !this.f6283h;
        if (convertFocusDirectionToLayoutDirection == -1) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z13 == z10) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (!z12) {
            if (z11) {
                i14 = fVar.f();
            } else {
                i14 = fVar.g();
            }
            View findViewByPosition = findViewByPosition(i14);
            if (!(findViewByPosition == null || findViewByPosition == findContainingItemView)) {
                return findViewByPosition;
            }
        }
        if (G(convertFocusDirectionToLayoutDirection)) {
            for (int i17 = this.f6276a - 1; i17 >= 0; i17--) {
                if (i17 != fVar.f6330e) {
                    if (z11) {
                        i13 = this.f6277b[i17].f();
                    } else {
                        i13 = this.f6277b[i17].g();
                    }
                    View findViewByPosition2 = findViewByPosition(i13);
                    if (!(findViewByPosition2 == null || findViewByPosition2 == findContainingItemView)) {
                        return findViewByPosition2;
                    }
                }
            }
        } else {
            for (int i18 = 0; i18 < this.f6276a; i18++) {
                if (z11) {
                    i12 = this.f6277b[i18].f();
                } else {
                    i12 = this.f6277b[i18].g();
                }
                View findViewByPosition3 = findViewByPosition(i12);
                if (findViewByPosition3 != null && findViewByPosition3 != findContainingItemView) {
                    return findViewByPosition3;
                }
            }
        }
        return null;
    }

    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (getChildCount() > 0) {
            View o10 = o(false);
            View n10 = n(false);
            if (o10 != null && n10 != null) {
                int position = getPosition(o10);
                int position2 = getPosition(n10);
                if (position < position2) {
                    accessibilityEvent.setFromIndex(position);
                    accessibilityEvent.setToIndex(position2);
                    return;
                }
                accessibilityEvent.setFromIndex(position2);
                accessibilityEvent.setToIndex(position);
            }
        }
    }

    public void onItemsAdded(RecyclerView recyclerView, int i10, int i11) {
        A(i10, i11, 1);
    }

    public void onItemsChanged(RecyclerView recyclerView) {
        this.f6288m.b();
        requestLayout();
    }

    public void onItemsMoved(RecyclerView recyclerView, int i10, int i11, int i12) {
        A(i10, i11, 8);
    }

    public void onItemsRemoved(RecyclerView recyclerView, int i10, int i11) {
        A(i10, i11, 2);
    }

    public void onItemsUpdated(RecyclerView recyclerView, int i10, int i11, Object obj) {
        A(i10, i11, 4);
    }

    public void onLayoutChildren(RecyclerView.w wVar, RecyclerView.b0 b0Var) {
        F(wVar, b0Var, true);
    }

    public void onLayoutCompleted(RecyclerView.b0 b0Var) {
        super.onLayoutCompleted(b0Var);
        this.f6286k = -1;
        this.f6287l = Integer.MIN_VALUE;
        this.f6292q = null;
        this.f6295t.c();
    }

    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof e) {
            e eVar = (e) parcelable;
            this.f6292q = eVar;
            if (this.f6286k != -1) {
                eVar.a();
                this.f6292q.b();
            }
            requestLayout();
        }
    }

    public Parcelable onSaveInstanceState() {
        int i10;
        int i11;
        int i12;
        int[] iArr;
        if (this.f6292q != null) {
            return new e(this.f6292q);
        }
        e eVar = new e();
        eVar.f6323h = this.f6283h;
        eVar.f6324i = this.f6290o;
        eVar.f6325j = this.f6291p;
        d dVar = this.f6288m;
        if (dVar == null || (iArr = dVar.f6310a) == null) {
            eVar.f6320e = 0;
        } else {
            eVar.f6321f = iArr;
            eVar.f6320e = iArr.length;
            eVar.f6322g = dVar.f6311b;
        }
        if (getChildCount() > 0) {
            if (this.f6290o) {
                i10 = u();
            } else {
                i10 = t();
            }
            eVar.f6316a = i10;
            eVar.f6317b = p();
            int i13 = this.f6276a;
            eVar.f6318c = i13;
            eVar.f6319d = new int[i13];
            for (int i14 = 0; i14 < this.f6276a; i14++) {
                if (this.f6290o) {
                    i11 = this.f6277b[i14].l(Integer.MIN_VALUE);
                    if (i11 != Integer.MIN_VALUE) {
                        i12 = this.f6278c.i();
                    } else {
                        eVar.f6319d[i14] = i11;
                    }
                } else {
                    i11 = this.f6277b[i14].p(Integer.MIN_VALUE);
                    if (i11 != Integer.MIN_VALUE) {
                        i12 = this.f6278c.m();
                    } else {
                        eVar.f6319d[i14] = i11;
                    }
                }
                i11 -= i12;
                eVar.f6319d[i14] = i11;
            }
        } else {
            eVar.f6316a = -1;
            eVar.f6317b = -1;
            eVar.f6318c = 0;
        }
        return eVar;
    }

    public void onScrollStateChanged(int i10) {
        if (i10 == 0) {
            g();
        }
    }

    /* access modifiers changed from: package-private */
    public int p() {
        View view;
        if (this.f6284i) {
            view = n(true);
        } else {
            view = o(true);
        }
        if (view == null) {
            return -1;
        }
        return getPosition(view);
    }

    /* access modifiers changed from: package-private */
    public int scrollBy(int i10, RecyclerView.w wVar, RecyclerView.b0 b0Var) {
        if (getChildCount() == 0 || i10 == 0) {
            return 0;
        }
        H(i10, b0Var);
        int l10 = l(wVar, this.f6282g, b0Var);
        if (this.f6282g.f6506b >= l10) {
            if (i10 < 0) {
                i10 = -l10;
            } else {
                i10 = l10;
            }
        }
        this.f6278c.r(-i10);
        this.f6290o = this.f6284i;
        l lVar = this.f6282g;
        lVar.f6506b = 0;
        J(wVar, lVar);
        return i10;
    }

    public int scrollHorizontallyBy(int i10, RecyclerView.w wVar, RecyclerView.b0 b0Var) {
        return scrollBy(i10, wVar, b0Var);
    }

    public void scrollToPosition(int i10) {
        e eVar = this.f6292q;
        if (!(eVar == null || eVar.f6316a == i10)) {
            eVar.a();
        }
        this.f6286k = i10;
        this.f6287l = Integer.MIN_VALUE;
        requestLayout();
    }

    public int scrollVerticallyBy(int i10, RecyclerView.w wVar, RecyclerView.b0 b0Var) {
        return scrollBy(i10, wVar, b0Var);
    }

    public void setMeasuredDimension(Rect rect, int i10, int i11) {
        int i12;
        int i13;
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        if (this.f6280e == 1) {
            i13 = RecyclerView.p.chooseSize(i11, rect.height() + paddingTop, getMinimumHeight());
            i12 = RecyclerView.p.chooseSize(i10, (this.f6281f * this.f6276a) + paddingLeft, getMinimumWidth());
        } else {
            i12 = RecyclerView.p.chooseSize(i10, rect.width() + paddingLeft, getMinimumWidth());
            i13 = RecyclerView.p.chooseSize(i11, (this.f6281f * this.f6276a) + paddingTop, getMinimumHeight());
        }
        setMeasuredDimension(i12, i13);
    }

    public void setOrientation(int i10) {
        if (i10 == 0 || i10 == 1) {
            assertNotInLayoutOrScroll((String) null);
            if (i10 != this.f6280e) {
                this.f6280e = i10;
                r rVar = this.f6278c;
                this.f6278c = this.f6279d;
                this.f6279d = rVar;
                requestLayout();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("invalid orientation.");
    }

    public void setReverseLayout(boolean z10) {
        assertNotInLayoutOrScroll((String) null);
        e eVar = this.f6292q;
        if (!(eVar == null || eVar.f6323h == z10)) {
            eVar.f6323h = z10;
        }
        this.f6283h = z10;
        requestLayout();
    }

    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.b0 b0Var, int i10) {
        m mVar = new m(recyclerView.getContext());
        mVar.setTargetPosition(i10);
        startSmoothScroll(mVar);
    }

    public boolean supportsPredictiveItemAnimations() {
        return this.f6292q == null;
    }

    /* access modifiers changed from: package-private */
    public int t() {
        if (getChildCount() == 0) {
            return 0;
        }
        return getPosition(getChildAt(0));
    }

    /* access modifiers changed from: package-private */
    public int u() {
        int childCount = getChildCount();
        if (childCount == 0) {
            return 0;
        }
        return getPosition(getChildAt(childCount - 1));
    }

    public RecyclerView.q generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new c((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new c(layoutParams);
    }

    static class d {

        /* renamed from: a  reason: collision with root package name */
        int[] f6310a;

        /* renamed from: b  reason: collision with root package name */
        List<a> f6311b;

        d() {
        }

        private int i(int i10) {
            if (this.f6311b == null) {
                return -1;
            }
            a f10 = f(i10);
            if (f10 != null) {
                this.f6311b.remove(f10);
            }
            int size = this.f6311b.size();
            int i11 = 0;
            while (true) {
                if (i11 >= size) {
                    i11 = -1;
                    break;
                } else if (this.f6311b.get(i11).f6312a >= i10) {
                    break;
                } else {
                    i11++;
                }
            }
            if (i11 == -1) {
                return -1;
            }
            this.f6311b.remove(i11);
            return this.f6311b.get(i11).f6312a;
        }

        private void l(int i10, int i11) {
            List<a> list = this.f6311b;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    a aVar = this.f6311b.get(size);
                    int i12 = aVar.f6312a;
                    if (i12 >= i10) {
                        aVar.f6312a = i12 + i11;
                    }
                }
            }
        }

        private void m(int i10, int i11) {
            List<a> list = this.f6311b;
            if (list != null) {
                int i12 = i10 + i11;
                for (int size = list.size() - 1; size >= 0; size--) {
                    a aVar = this.f6311b.get(size);
                    int i13 = aVar.f6312a;
                    if (i13 >= i10) {
                        if (i13 < i12) {
                            this.f6311b.remove(size);
                        } else {
                            aVar.f6312a = i13 - i11;
                        }
                    }
                }
            }
        }

        public void a(a aVar) {
            if (this.f6311b == null) {
                this.f6311b = new ArrayList();
            }
            int size = this.f6311b.size();
            for (int i10 = 0; i10 < size; i10++) {
                a aVar2 = this.f6311b.get(i10);
                if (aVar2.f6312a == aVar.f6312a) {
                    this.f6311b.remove(i10);
                }
                if (aVar2.f6312a >= aVar.f6312a) {
                    this.f6311b.add(i10, aVar);
                    return;
                }
            }
            this.f6311b.add(aVar);
        }

        /* access modifiers changed from: package-private */
        public void b() {
            int[] iArr = this.f6310a;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f6311b = null;
        }

        /* access modifiers changed from: package-private */
        public void c(int i10) {
            int[] iArr = this.f6310a;
            if (iArr == null) {
                int[] iArr2 = new int[(Math.max(i10, 10) + 1)];
                this.f6310a = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i10 >= iArr.length) {
                int[] iArr3 = new int[o(i10)];
                this.f6310a = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
                int[] iArr4 = this.f6310a;
                Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
            }
        }

        /* access modifiers changed from: package-private */
        public int d(int i10) {
            List<a> list = this.f6311b;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    if (this.f6311b.get(size).f6312a >= i10) {
                        this.f6311b.remove(size);
                    }
                }
            }
            return h(i10);
        }

        public a e(int i10, int i11, int i12, boolean z10) {
            List<a> list = this.f6311b;
            if (list == null) {
                return null;
            }
            int size = list.size();
            for (int i13 = 0; i13 < size; i13++) {
                a aVar = this.f6311b.get(i13);
                int i14 = aVar.f6312a;
                if (i14 >= i11) {
                    return null;
                }
                if (i14 >= i10 && (i12 == 0 || aVar.f6313b == i12 || (z10 && aVar.f6315d))) {
                    return aVar;
                }
            }
            return null;
        }

        public a f(int i10) {
            List<a> list = this.f6311b;
            if (list == null) {
                return null;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                a aVar = this.f6311b.get(size);
                if (aVar.f6312a == i10) {
                    return aVar;
                }
            }
            return null;
        }

        /* access modifiers changed from: package-private */
        public int g(int i10) {
            int[] iArr = this.f6310a;
            if (iArr == null || i10 >= iArr.length) {
                return -1;
            }
            return iArr[i10];
        }

        /* access modifiers changed from: package-private */
        public int h(int i10) {
            int[] iArr = this.f6310a;
            if (iArr == null || i10 >= iArr.length) {
                return -1;
            }
            int i11 = i(i10);
            if (i11 == -1) {
                int[] iArr2 = this.f6310a;
                Arrays.fill(iArr2, i10, iArr2.length, -1);
                return this.f6310a.length;
            }
            int min = Math.min(i11 + 1, this.f6310a.length);
            Arrays.fill(this.f6310a, i10, min, -1);
            return min;
        }

        /* access modifiers changed from: package-private */
        public void j(int i10, int i11) {
            int[] iArr = this.f6310a;
            if (iArr != null && i10 < iArr.length) {
                int i12 = i10 + i11;
                c(i12);
                int[] iArr2 = this.f6310a;
                System.arraycopy(iArr2, i10, iArr2, i12, (iArr2.length - i10) - i11);
                Arrays.fill(this.f6310a, i10, i12, -1);
                l(i10, i11);
            }
        }

        /* access modifiers changed from: package-private */
        public void k(int i10, int i11) {
            int[] iArr = this.f6310a;
            if (iArr != null && i10 < iArr.length) {
                int i12 = i10 + i11;
                c(i12);
                int[] iArr2 = this.f6310a;
                System.arraycopy(iArr2, i12, iArr2, i10, (iArr2.length - i10) - i11);
                int[] iArr3 = this.f6310a;
                Arrays.fill(iArr3, iArr3.length - i11, iArr3.length, -1);
                m(i10, i11);
            }
        }

        /* access modifiers changed from: package-private */
        public void n(int i10, f fVar) {
            c(i10);
            this.f6310a[i10] = fVar.f6330e;
        }

        /* access modifiers changed from: package-private */
        public int o(int i10) {
            int length = this.f6310a.length;
            while (length <= i10) {
                length *= 2;
            }
            return length;
        }

        @SuppressLint({"BanParcelableUsage"})
        static class a implements Parcelable {
            public static final Parcelable.Creator<a> CREATOR = new C0091a();

            /* renamed from: a  reason: collision with root package name */
            int f6312a;

            /* renamed from: b  reason: collision with root package name */
            int f6313b;

            /* renamed from: c  reason: collision with root package name */
            int[] f6314c;

            /* renamed from: d  reason: collision with root package name */
            boolean f6315d;

            /* renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$d$a$a  reason: collision with other inner class name */
            class C0091a implements Parcelable.Creator<a> {
                C0091a() {
                }

                /* renamed from: a */
                public a createFromParcel(Parcel parcel) {
                    return new a(parcel);
                }

                /* renamed from: b */
                public a[] newArray(int i10) {
                    return new a[i10];
                }
            }

            a(Parcel parcel) {
                this.f6312a = parcel.readInt();
                this.f6313b = parcel.readInt();
                this.f6315d = parcel.readInt() != 1 ? false : true;
                int readInt = parcel.readInt();
                if (readInt > 0) {
                    int[] iArr = new int[readInt];
                    this.f6314c = iArr;
                    parcel.readIntArray(iArr);
                }
            }

            /* access modifiers changed from: package-private */
            public int a(int i10) {
                int[] iArr = this.f6314c;
                if (iArr == null) {
                    return 0;
                }
                return iArr[i10];
            }

            public int describeContents() {
                return 0;
            }

            public String toString() {
                return "FullSpanItem{mPosition=" + this.f6312a + ", mGapDir=" + this.f6313b + ", mHasUnwantedGapAfter=" + this.f6315d + ", mGapPerSpan=" + Arrays.toString(this.f6314c) + '}';
            }

            public void writeToParcel(Parcel parcel, int i10) {
                parcel.writeInt(this.f6312a);
                parcel.writeInt(this.f6313b);
                parcel.writeInt(this.f6315d ? 1 : 0);
                int[] iArr = this.f6314c;
                if (iArr == null || iArr.length <= 0) {
                    parcel.writeInt(0);
                    return;
                }
                parcel.writeInt(iArr.length);
                parcel.writeIntArray(this.f6314c);
            }

            a() {
            }
        }
    }

    public StaggeredGridLayoutManager(int i10, int i11) {
        this.f6280e = i11;
        O(i10);
        this.f6282g = new l();
        k();
    }
}
