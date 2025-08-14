package androidx.constraintlayout.widget;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import m1.e;
import okhttp3.internal.http2.Http2Connection;
import p1.d;
import p1.e;
import p1.f;
import p1.h;
import p1.k;
import p1.l;
import q1.b;

public class ConstraintLayout extends ViewGroup {
    private static final boolean DEBUG = false;
    private static final boolean DEBUG_DRAW_CONSTRAINTS = false;
    public static final int DESIGN_INFO_ID = 0;
    private static final boolean MEASURE = false;
    private static final boolean OPTIMIZE_HEIGHT_CHANGE = false;
    private static final String TAG = "ConstraintLayout";
    private static final boolean USE_CONSTRAINTS_HELPER = true;
    public static final String VERSION = "ConstraintLayout-2.1.4";
    private static j sSharedValues;
    SparseArray<View> mChildrenByIds = new SparseArray<>();
    /* access modifiers changed from: private */
    public ArrayList<b> mConstraintHelpers = new ArrayList<>(4);
    protected c mConstraintLayoutSpec = null;
    private d mConstraintSet = null;
    private int mConstraintSetId = -1;
    private f mConstraintsChangedListener;
    private HashMap<String, Integer> mDesignIds = new HashMap<>();
    protected boolean mDirtyHierarchy = true;
    private int mLastMeasureHeight = -1;
    int mLastMeasureHeightMode = 0;
    int mLastMeasureHeightSize = -1;
    private int mLastMeasureWidth = -1;
    int mLastMeasureWidthMode = 0;
    int mLastMeasureWidthSize = -1;
    protected f mLayoutWidget = new f();
    private int mMaxHeight = Integer.MAX_VALUE;
    private int mMaxWidth = Integer.MAX_VALUE;
    c mMeasurer = new c(this);
    private e mMetrics;
    private int mMinHeight = 0;
    private int mMinWidth = 0;
    private int mOnMeasureHeightMeasureSpec = 0;
    private int mOnMeasureWidthMeasureSpec = 0;
    /* access modifiers changed from: private */
    public int mOptimizationLevel = 257;
    private SparseArray<p1.e> mTempMapIdToWidget = new SparseArray<>();

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f3642a;

        /* JADX WARNING: Can't wrap try/catch for region: R(8:0|1|2|3|4|5|6|(3:7|8|10)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        static {
            /*
                p1.e$b[] r0 = p1.e.b.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f3642a = r0
                p1.e$b r1 = p1.e.b.FIXED     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f3642a     // Catch:{ NoSuchFieldError -> 0x001d }
                p1.e$b r1 = p1.e.b.WRAP_CONTENT     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f3642a     // Catch:{ NoSuchFieldError -> 0x0028 }
                p1.e$b r1 = p1.e.b.MATCH_PARENT     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f3642a     // Catch:{ NoSuchFieldError -> 0x0033 }
                p1.e$b r1 = p1.e.b.MATCH_CONSTRAINT     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.a.<clinit>():void");
        }
    }

    class c implements b.C0191b {

        /* renamed from: a  reason: collision with root package name */
        ConstraintLayout f3693a;

        /* renamed from: b  reason: collision with root package name */
        int f3694b;

        /* renamed from: c  reason: collision with root package name */
        int f3695c;

        /* renamed from: d  reason: collision with root package name */
        int f3696d;

        /* renamed from: e  reason: collision with root package name */
        int f3697e;

        /* renamed from: f  reason: collision with root package name */
        int f3698f;

        /* renamed from: g  reason: collision with root package name */
        int f3699g;

        public c(ConstraintLayout constraintLayout) {
            this.f3693a = constraintLayout;
        }

        private boolean d(int i10, int i11, int i12) {
            if (i10 == i11) {
                return true;
            }
            int mode = View.MeasureSpec.getMode(i10);
            View.MeasureSpec.getSize(i10);
            int mode2 = View.MeasureSpec.getMode(i11);
            int size = View.MeasureSpec.getSize(i11);
            if (mode2 != 1073741824) {
                return false;
            }
            if ((mode == Integer.MIN_VALUE || mode == 0) && i12 == size) {
                return true;
            }
            return false;
        }

        public final void a() {
            int childCount = this.f3693a.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = this.f3693a.getChildAt(i10);
                if (childAt instanceof g) {
                    ((g) childAt).a(this.f3693a);
                }
            }
            int size = this.f3693a.mConstraintHelpers.size();
            if (size > 0) {
                for (int i11 = 0; i11 < size; i11++) {
                    ((b) this.f3693a.mConstraintHelpers.get(i11)).q(this.f3693a);
                }
            }
        }

        @SuppressLint({"WrongCall"})
        public final void b(p1.e eVar, b.a aVar) {
            int i10;
            int i11;
            boolean z10;
            boolean z11;
            boolean z12;
            boolean z13;
            boolean z14;
            boolean z15;
            int i12;
            int i13;
            int i14;
            int i15;
            boolean z16;
            boolean z17;
            int i16;
            int i17;
            boolean z18;
            boolean z19;
            boolean z20;
            boolean z21;
            boolean z22;
            boolean z23;
            boolean z24;
            p1.e eVar2 = eVar;
            b.a aVar2 = aVar;
            if (eVar2 != null) {
                if (eVar.V() == 8 && !eVar.j0()) {
                    aVar2.f13786e = 0;
                    aVar2.f13787f = 0;
                    aVar2.f13788g = 0;
                } else if (eVar.K() != null) {
                    e.b bVar = aVar2.f13782a;
                    e.b bVar2 = aVar2.f13783b;
                    int i18 = aVar2.f13784c;
                    int i19 = aVar2.f13785d;
                    int i20 = this.f3694b + this.f3695c;
                    int i21 = this.f3696d;
                    View view = (View) eVar.s();
                    int[] iArr = a.f3642a;
                    int i22 = iArr[bVar.ordinal()];
                    if (i22 == 1) {
                        i10 = View.MeasureSpec.makeMeasureSpec(i18, 1073741824);
                    } else if (i22 == 2) {
                        i10 = ViewGroup.getChildMeasureSpec(this.f3698f, i21, -2);
                    } else if (i22 == 3) {
                        i10 = ViewGroup.getChildMeasureSpec(this.f3698f, i21 + eVar.B(), -1);
                    } else if (i22 != 4) {
                        i10 = 0;
                    } else {
                        i10 = ViewGroup.getChildMeasureSpec(this.f3698f, i21, -2);
                        if (eVar2.f13438w == 1) {
                            z22 = true;
                        } else {
                            z22 = false;
                        }
                        int i23 = aVar2.f13791j;
                        if (i23 == b.a.f13780l || i23 == b.a.f13781m) {
                            if (view.getMeasuredHeight() == eVar.x()) {
                                z23 = true;
                            } else {
                                z23 = false;
                            }
                            if (aVar2.f13791j == b.a.f13781m || !z22 || ((z22 && z23) || (view instanceof g) || eVar.n0())) {
                                z24 = true;
                            } else {
                                z24 = false;
                            }
                            if (z24) {
                                i10 = View.MeasureSpec.makeMeasureSpec(eVar.W(), 1073741824);
                            }
                        }
                    }
                    int i24 = iArr[bVar2.ordinal()];
                    if (i24 == 1) {
                        i11 = View.MeasureSpec.makeMeasureSpec(i19, 1073741824);
                    } else if (i24 == 2) {
                        i11 = ViewGroup.getChildMeasureSpec(this.f3699g, i20, -2);
                    } else if (i24 == 3) {
                        i11 = ViewGroup.getChildMeasureSpec(this.f3699g, i20 + eVar.U(), -1);
                    } else if (i24 != 4) {
                        i11 = 0;
                    } else {
                        i11 = ViewGroup.getChildMeasureSpec(this.f3699g, i20, -2);
                        if (eVar2.f13440x == 1) {
                            z19 = true;
                        } else {
                            z19 = false;
                        }
                        int i25 = aVar2.f13791j;
                        if (i25 == b.a.f13780l || i25 == b.a.f13781m) {
                            if (view.getMeasuredWidth() == eVar.W()) {
                                z20 = true;
                            } else {
                                z20 = false;
                            }
                            if (aVar2.f13791j == b.a.f13781m || !z19 || ((z19 && z20) || (view instanceof g) || eVar.o0())) {
                                z21 = true;
                            } else {
                                z21 = false;
                            }
                            if (z21) {
                                i11 = View.MeasureSpec.makeMeasureSpec(eVar.x(), 1073741824);
                            }
                        }
                    }
                    f fVar = (f) eVar.K();
                    if (fVar != null && k.b(ConstraintLayout.this.mOptimizationLevel, 256) && view.getMeasuredWidth() == eVar.W() && view.getMeasuredWidth() < fVar.W() && view.getMeasuredHeight() == eVar.x() && view.getMeasuredHeight() < fVar.x() && view.getBaseline() == eVar.p() && !eVar.m0()) {
                        if (!d(eVar.C(), i10, eVar.W()) || !d(eVar.D(), i11, eVar.x())) {
                            z18 = false;
                        } else {
                            z18 = true;
                        }
                        if (z18) {
                            aVar2.f13786e = eVar.W();
                            aVar2.f13787f = eVar.x();
                            aVar2.f13788g = eVar.p();
                            return;
                        }
                    }
                    e.b bVar3 = e.b.MATCH_CONSTRAINT;
                    if (bVar == bVar3) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (bVar2 == bVar3) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    e.b bVar4 = e.b.MATCH_PARENT;
                    if (bVar2 == bVar4 || bVar2 == e.b.FIXED) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (bVar == bVar4 || bVar == e.b.FIXED) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if (!z10 || eVar2.f13401d0 <= 0.0f) {
                        z14 = false;
                    } else {
                        z14 = true;
                    }
                    if (!z11 || eVar2.f13401d0 <= 0.0f) {
                        z15 = false;
                    } else {
                        z15 = true;
                    }
                    if (view != null) {
                        b bVar5 = (b) view.getLayoutParams();
                        int i26 = aVar2.f13791j;
                        if (i26 == b.a.f13780l || i26 == b.a.f13781m || !z10 || eVar2.f13438w != 0 || !z11 || eVar2.f13440x != 0) {
                            if (!(view instanceof l) || !(eVar2 instanceof l)) {
                                view.measure(i10, i11);
                            } else {
                                ((l) view).u((l) eVar2, i10, i11);
                            }
                            eVar2.V0(i10, i11);
                            int measuredWidth = view.getMeasuredWidth();
                            int measuredHeight = view.getMeasuredHeight();
                            i13 = view.getBaseline();
                            int i27 = eVar2.f13444z;
                            if (i27 > 0) {
                                i12 = Math.max(i27, measuredWidth);
                            } else {
                                i12 = measuredWidth;
                            }
                            int i28 = eVar2.A;
                            if (i28 > 0) {
                                i12 = Math.min(i28, i12);
                            }
                            int i29 = eVar2.C;
                            if (i29 > 0) {
                                i14 = Math.max(i29, measuredHeight);
                                i16 = i10;
                            } else {
                                i16 = i10;
                                i14 = measuredHeight;
                            }
                            int i30 = eVar2.D;
                            if (i30 > 0) {
                                i14 = Math.min(i30, i14);
                            }
                            if (!k.b(ConstraintLayout.this.mOptimizationLevel, 1)) {
                                if (z14 && z12) {
                                    i12 = (int) ((((float) i14) * eVar2.f13401d0) + 0.5f);
                                } else if (z15 && z13) {
                                    i14 = (int) ((((float) i12) / eVar2.f13401d0) + 0.5f);
                                }
                            }
                            if (!(measuredWidth == i12 && measuredHeight == i14)) {
                                if (measuredWidth != i12) {
                                    i17 = View.MeasureSpec.makeMeasureSpec(i12, 1073741824);
                                } else {
                                    i17 = i16;
                                }
                                if (measuredHeight != i14) {
                                    i11 = View.MeasureSpec.makeMeasureSpec(i14, 1073741824);
                                }
                                view.measure(i17, i11);
                                eVar2.V0(i17, i11);
                                i12 = view.getMeasuredWidth();
                                i14 = view.getMeasuredHeight();
                                i13 = view.getBaseline();
                            }
                            i15 = -1;
                        } else {
                            i15 = -1;
                            i14 = 0;
                            i13 = 0;
                            i12 = 0;
                        }
                        if (i13 != i15) {
                            z16 = true;
                        } else {
                            z16 = false;
                        }
                        if (i12 == aVar2.f13784c && i14 == aVar2.f13785d) {
                            z17 = false;
                        } else {
                            z17 = true;
                        }
                        aVar2.f13790i = z17;
                        if (bVar5.f3656g0) {
                            z16 = true;
                        }
                        if (!(!z16 || i13 == -1 || eVar.p() == i13)) {
                            aVar2.f13790i = true;
                        }
                        aVar2.f13786e = i12;
                        aVar2.f13787f = i14;
                        aVar2.f13789h = z16;
                        aVar2.f13788g = i13;
                    }
                }
            }
        }

        public void c(int i10, int i11, int i12, int i13, int i14, int i15) {
            this.f3694b = i12;
            this.f3695c = i13;
            this.f3696d = i14;
            this.f3697e = i15;
            this.f3698f = i10;
            this.f3699g = i11;
        }
    }

    public ConstraintLayout(@NonNull Context context) {
        super(context);
        init((AttributeSet) null, 0, 0);
    }

    private int getPaddingWidth() {
        int max = Math.max(0, getPaddingLeft()) + Math.max(0, getPaddingRight());
        int max2 = Math.max(0, getPaddingStart()) + Math.max(0, getPaddingEnd());
        if (max2 > 0) {
            return max2;
        }
        return max;
    }

    public static j getSharedValues() {
        if (sSharedValues == null) {
            sSharedValues = new j();
        }
        return sSharedValues;
    }

    private final p1.e getTargetWidget(int i10) {
        if (i10 == 0) {
            return this.mLayoutWidget;
        }
        View view = this.mChildrenByIds.get(i10);
        if (view == null && (view = findViewById(i10)) != null && view != this && view.getParent() == this) {
            onViewAdded(view);
        }
        if (view == this) {
            return this.mLayoutWidget;
        }
        if (view == null) {
            return null;
        }
        return ((b) view.getLayoutParams()).f3686v0;
    }

    private void init(AttributeSet attributeSet, int i10, int i11) {
        this.mLayoutWidget.B0(this);
        this.mLayoutWidget.W1(this.mMeasurer);
        this.mChildrenByIds.put(getId(), this);
        this.mConstraintSet = null;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, i.f4012n1, i10, i11);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i12 = 0; i12 < indexCount; i12++) {
                int index = obtainStyledAttributes.getIndex(i12);
                if (index == i.f4132x1) {
                    this.mMinWidth = obtainStyledAttributes.getDimensionPixelOffset(index, this.mMinWidth);
                } else if (index == i.f4144y1) {
                    this.mMinHeight = obtainStyledAttributes.getDimensionPixelOffset(index, this.mMinHeight);
                } else if (index == i.f4108v1) {
                    this.mMaxWidth = obtainStyledAttributes.getDimensionPixelOffset(index, this.mMaxWidth);
                } else if (index == i.f4120w1) {
                    this.mMaxHeight = obtainStyledAttributes.getDimensionPixelOffset(index, this.mMaxHeight);
                } else if (index == i.f3930g3) {
                    this.mOptimizationLevel = obtainStyledAttributes.getInt(index, this.mOptimizationLevel);
                } else if (index == i.f3869b2) {
                    int resourceId = obtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            parseLayoutDescription(resourceId);
                        } catch (Resources.NotFoundException unused) {
                            this.mConstraintLayoutSpec = null;
                        }
                    }
                } else if (index == i.F1) {
                    int resourceId2 = obtainStyledAttributes.getResourceId(index, 0);
                    try {
                        d dVar = new d();
                        this.mConstraintSet = dVar;
                        dVar.x(getContext(), resourceId2);
                    } catch (Resources.NotFoundException unused2) {
                        this.mConstraintSet = null;
                    }
                    this.mConstraintSetId = resourceId2;
                }
            }
            obtainStyledAttributes.recycle();
        }
        this.mLayoutWidget.X1(this.mOptimizationLevel);
    }

    private void markHierarchyDirty() {
        this.mDirtyHierarchy = true;
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
    }

    private void setChildrenConstraints() {
        boolean isInEditMode = isInEditMode();
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            p1.e viewWidget = getViewWidget(getChildAt(i10));
            if (viewWidget != null) {
                viewWidget.t0();
            }
        }
        if (isInEditMode) {
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                try {
                    String resourceName = getResources().getResourceName(childAt.getId());
                    setDesignInformation(0, resourceName, Integer.valueOf(childAt.getId()));
                    int indexOf = resourceName.indexOf(47);
                    if (indexOf != -1) {
                        resourceName = resourceName.substring(indexOf + 1);
                    }
                    getTargetWidget(childAt.getId()).C0(resourceName);
                } catch (Resources.NotFoundException unused) {
                }
            }
        }
        if (this.mConstraintSetId != -1) {
            for (int i12 = 0; i12 < childCount; i12++) {
                View childAt2 = getChildAt(i12);
                if (childAt2.getId() == this.mConstraintSetId && (childAt2 instanceof e)) {
                    this.mConstraintSet = ((e) childAt2).getConstraintSet();
                }
            }
        }
        d dVar = this.mConstraintSet;
        if (dVar != null) {
            dVar.j(this, true);
        }
        this.mLayoutWidget.u1();
        int size = this.mConstraintHelpers.size();
        if (size > 0) {
            for (int i13 = 0; i13 < size; i13++) {
                this.mConstraintHelpers.get(i13).s(this);
            }
        }
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt3 = getChildAt(i14);
            if (childAt3 instanceof g) {
                ((g) childAt3).b(this);
            }
        }
        this.mTempMapIdToWidget.clear();
        this.mTempMapIdToWidget.put(0, this.mLayoutWidget);
        this.mTempMapIdToWidget.put(getId(), this.mLayoutWidget);
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt4 = getChildAt(i15);
            this.mTempMapIdToWidget.put(childAt4.getId(), getViewWidget(childAt4));
        }
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt5 = getChildAt(i16);
            p1.e viewWidget2 = getViewWidget(childAt5);
            if (viewWidget2 != null) {
                this.mLayoutWidget.a(viewWidget2);
                applyConstraintsFromLayoutParams(isInEditMode, childAt5, viewWidget2, (b) childAt5.getLayoutParams(), this.mTempMapIdToWidget);
            }
        }
    }

    private void setWidgetBaseline(p1.e eVar, b bVar, SparseArray<p1.e> sparseArray, int i10, d.b bVar2) {
        View view = this.mChildrenByIds.get(i10);
        p1.e eVar2 = sparseArray.get(i10);
        if (eVar2 != null && view != null && (view.getLayoutParams() instanceof b)) {
            bVar.f3656g0 = true;
            d.b bVar3 = d.b.BASELINE;
            if (bVar2 == bVar3) {
                b bVar4 = (b) view.getLayoutParams();
                bVar4.f3656g0 = true;
                bVar4.f3686v0.K0(true);
            }
            eVar.o(bVar3).b(eVar2.o(bVar2), bVar.D, bVar.C, true);
            eVar.K0(true);
            eVar.o(d.b.TOP).q();
            eVar.o(d.b.BOTTOM).q();
        }
    }

    private boolean updateHierarchy() {
        int childCount = getChildCount();
        boolean z10 = false;
        int i10 = 0;
        while (true) {
            if (i10 >= childCount) {
                break;
            } else if (getChildAt(i10).isLayoutRequested()) {
                z10 = true;
                break;
            } else {
                i10++;
            }
        }
        if (z10) {
            setChildrenConstraints();
        }
        return z10;
    }

    /* access modifiers changed from: protected */
    public void applyConstraintsFromLayoutParams(boolean z10, View view, p1.e eVar, b bVar, SparseArray<p1.e> sparseArray) {
        int i10;
        p1.e eVar2;
        p1.e eVar3;
        p1.e eVar4;
        p1.e eVar5;
        View view2 = view;
        p1.e eVar6 = eVar;
        b bVar2 = bVar;
        SparseArray<p1.e> sparseArray2 = sparseArray;
        bVar.b();
        bVar2.f3688w0 = false;
        eVar6.j1(view.getVisibility());
        if (bVar2.f3662j0) {
            eVar6.T0(true);
            eVar6.j1(8);
        }
        eVar6.B0(view2);
        if (view2 instanceof b) {
            ((b) view2).o(eVar6, this.mLayoutWidget.Q1());
        }
        if (bVar2.f3658h0) {
            h hVar = (h) eVar6;
            int i11 = bVar2.f3680s0;
            int i12 = bVar2.f3682t0;
            float f10 = bVar2.f3684u0;
            if (f10 != -1.0f) {
                hVar.z1(f10);
            } else if (i11 != -1) {
                hVar.x1(i11);
            } else if (i12 != -1) {
                hVar.y1(i12);
            }
        } else {
            int i13 = bVar2.f3666l0;
            int i14 = bVar2.f3668m0;
            int i15 = bVar2.f3670n0;
            int i16 = bVar2.f3672o0;
            int i17 = bVar2.f3674p0;
            int i18 = bVar2.f3676q0;
            float f11 = bVar2.f3678r0;
            int i19 = bVar2.f3673p;
            if (i19 != -1) {
                p1.e eVar7 = sparseArray2.get(i19);
                if (eVar7 != null) {
                    eVar6.l(eVar7, bVar2.f3677r, bVar2.f3675q);
                }
            } else {
                if (i13 != -1) {
                    p1.e eVar8 = sparseArray2.get(i13);
                    if (eVar8 != null) {
                        d.b bVar3 = d.b.LEFT;
                        eVar.e0(bVar3, eVar8, bVar3, bVar2.leftMargin, i17);
                    }
                } else if (!(i14 == -1 || (eVar5 = sparseArray2.get(i14)) == null)) {
                    eVar.e0(d.b.LEFT, eVar5, d.b.RIGHT, bVar2.leftMargin, i17);
                }
                if (i15 != -1) {
                    p1.e eVar9 = sparseArray2.get(i15);
                    if (eVar9 != null) {
                        eVar.e0(d.b.RIGHT, eVar9, d.b.LEFT, bVar2.rightMargin, i18);
                    }
                } else if (!(i16 == -1 || (eVar4 = sparseArray2.get(i16)) == null)) {
                    d.b bVar4 = d.b.RIGHT;
                    eVar.e0(bVar4, eVar4, bVar4, bVar2.rightMargin, i18);
                }
                int i20 = bVar2.f3659i;
                if (i20 != -1) {
                    p1.e eVar10 = sparseArray2.get(i20);
                    if (eVar10 != null) {
                        d.b bVar5 = d.b.TOP;
                        eVar.e0(bVar5, eVar10, bVar5, bVar2.topMargin, bVar2.f3689x);
                    }
                } else {
                    int i21 = bVar2.f3661j;
                    if (!(i21 == -1 || (eVar3 = sparseArray2.get(i21)) == null)) {
                        eVar.e0(d.b.TOP, eVar3, d.b.BOTTOM, bVar2.topMargin, bVar2.f3689x);
                    }
                }
                int i22 = bVar2.f3663k;
                if (i22 != -1) {
                    p1.e eVar11 = sparseArray2.get(i22);
                    if (eVar11 != null) {
                        eVar.e0(d.b.BOTTOM, eVar11, d.b.TOP, bVar2.bottomMargin, bVar2.f3691z);
                    }
                } else {
                    int i23 = bVar2.f3665l;
                    if (!(i23 == -1 || (eVar2 = sparseArray2.get(i23)) == null)) {
                        d.b bVar6 = d.b.BOTTOM;
                        eVar.e0(bVar6, eVar2, bVar6, bVar2.bottomMargin, bVar2.f3691z);
                    }
                }
                int i24 = bVar2.f3667m;
                if (i24 != -1) {
                    setWidgetBaseline(eVar, bVar, sparseArray, i24, d.b.BASELINE);
                } else {
                    int i25 = bVar2.f3669n;
                    if (i25 != -1) {
                        setWidgetBaseline(eVar, bVar, sparseArray, i25, d.b.TOP);
                    } else {
                        int i26 = bVar2.f3671o;
                        if (i26 != -1) {
                            setWidgetBaseline(eVar, bVar, sparseArray, i26, d.b.BOTTOM);
                        }
                    }
                }
                if (f11 >= 0.0f) {
                    eVar6.M0(f11);
                }
                float f12 = bVar2.H;
                if (f12 >= 0.0f) {
                    eVar6.d1(f12);
                }
            }
            if (z10 && !((i10 = bVar2.X) == -1 && bVar2.Y == -1)) {
                eVar6.b1(i10, bVar2.Y);
            }
            if (bVar2.f3652e0) {
                eVar6.P0(e.b.FIXED);
                eVar6.k1(bVar2.width);
                if (bVar2.width == -2) {
                    eVar6.P0(e.b.WRAP_CONTENT);
                }
            } else if (bVar2.width == -1) {
                if (bVar2.f3644a0) {
                    eVar6.P0(e.b.MATCH_CONSTRAINT);
                } else {
                    eVar6.P0(e.b.MATCH_PARENT);
                }
                eVar6.o(d.b.LEFT).f13390g = bVar2.leftMargin;
                eVar6.o(d.b.RIGHT).f13390g = bVar2.rightMargin;
            } else {
                eVar6.P0(e.b.MATCH_CONSTRAINT);
                eVar6.k1(0);
            }
            if (bVar2.f3654f0) {
                eVar6.g1(e.b.FIXED);
                eVar6.L0(bVar2.height);
                if (bVar2.height == -2) {
                    eVar6.g1(e.b.WRAP_CONTENT);
                }
            } else if (bVar2.height == -1) {
                if (bVar2.f3646b0) {
                    eVar6.g1(e.b.MATCH_CONSTRAINT);
                } else {
                    eVar6.g1(e.b.MATCH_PARENT);
                }
                eVar6.o(d.b.TOP).f13390g = bVar2.topMargin;
                eVar6.o(d.b.BOTTOM).f13390g = bVar2.bottomMargin;
            } else {
                eVar6.g1(e.b.MATCH_CONSTRAINT);
                eVar6.L0(0);
            }
            eVar6.D0(bVar2.I);
            eVar6.R0(bVar2.L);
            eVar6.i1(bVar2.M);
            eVar6.N0(bVar2.N);
            eVar6.e1(bVar2.O);
            eVar6.l1(bVar2.f3650d0);
            eVar6.Q0(bVar2.P, bVar2.R, bVar2.T, bVar2.V);
            eVar6.h1(bVar2.Q, bVar2.S, bVar2.U, bVar2.W);
        }
    }

    /* access modifiers changed from: protected */
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof b;
    }

    /* access modifiers changed from: protected */
    public void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList<b> arrayList = this.mConstraintHelpers;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i10 = 0; i10 < size; i10++) {
                this.mConstraintHelpers.get(i10).r(this);
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            float width = (float) getWidth();
            float height = (float) getHeight();
            int childCount = getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                if (!(childAt.getVisibility() == 8 || (tag = childAt.getTag()) == null || !(tag instanceof String))) {
                    String[] split = ((String) tag).split(",");
                    if (split.length == 4) {
                        int parseInt = Integer.parseInt(split[0]);
                        int parseInt2 = Integer.parseInt(split[1]);
                        int parseInt3 = Integer.parseInt(split[2]);
                        int i12 = (int) ((((float) parseInt) / 1080.0f) * width);
                        int i13 = (int) ((((float) parseInt2) / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f10 = (float) i12;
                        float f11 = (float) (i12 + ((int) ((((float) parseInt3) / 1080.0f) * width)));
                        Canvas canvas2 = canvas;
                        float f12 = (float) i13;
                        float f13 = f10;
                        float f14 = f10;
                        float f15 = f12;
                        Paint paint2 = paint;
                        float f16 = f11;
                        Paint paint3 = paint2;
                        canvas2.drawLine(f13, f15, f16, f12, paint3);
                        float parseInt4 = (float) (i13 + ((int) ((((float) Integer.parseInt(split[3])) / 1920.0f) * height)));
                        float f17 = f11;
                        float f18 = parseInt4;
                        canvas2.drawLine(f17, f15, f16, f18, paint3);
                        float f19 = parseInt4;
                        float f20 = f14;
                        canvas2.drawLine(f17, f19, f20, f18, paint3);
                        float f21 = f14;
                        canvas2.drawLine(f21, f19, f20, f12, paint3);
                        Paint paint4 = paint2;
                        paint4.setColor(-16711936);
                        Paint paint5 = paint4;
                        float f22 = f11;
                        Paint paint6 = paint5;
                        canvas2.drawLine(f21, f12, f22, parseInt4, paint6);
                        canvas2.drawLine(f21, parseInt4, f22, f12, paint6);
                    }
                }
            }
        }
    }

    public void fillMetrics(m1.e eVar) {
        this.mLayoutWidget.I1(eVar);
    }

    public void forceLayout() {
        markHierarchyDirty();
        super.forceLayout();
    }

    public Object getDesignInformation(int i10, Object obj) {
        if (i10 != 0 || !(obj instanceof String)) {
            return null;
        }
        String str = (String) obj;
        HashMap<String, Integer> hashMap = this.mDesignIds;
        if (hashMap == null || !hashMap.containsKey(str)) {
            return null;
        }
        return this.mDesignIds.get(str);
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

    public int getOptimizationLevel() {
        return this.mLayoutWidget.K1();
    }

    public String getSceneString() {
        int id2;
        StringBuilder sb2 = new StringBuilder();
        if (this.mLayoutWidget.f13422o == null) {
            int id3 = getId();
            if (id3 != -1) {
                this.mLayoutWidget.f13422o = getContext().getResources().getResourceEntryName(id3);
            } else {
                this.mLayoutWidget.f13422o = "parent";
            }
        }
        if (this.mLayoutWidget.t() == null) {
            f fVar = this.mLayoutWidget;
            fVar.C0(fVar.f13422o);
            Log.v(TAG, " setDebugName " + this.mLayoutWidget.t());
        }
        Iterator<p1.e> it = this.mLayoutWidget.r1().iterator();
        while (it.hasNext()) {
            p1.e next = it.next();
            View view = (View) next.s();
            if (view != null) {
                if (next.f13422o == null && (id2 = view.getId()) != -1) {
                    next.f13422o = getContext().getResources().getResourceEntryName(id2);
                }
                if (next.t() == null) {
                    next.C0(next.f13422o);
                    Log.v(TAG, " setDebugName " + next.t());
                }
            }
        }
        this.mLayoutWidget.O(sb2);
        return sb2.toString();
    }

    public View getViewById(int i10) {
        return this.mChildrenByIds.get(i10);
    }

    public final p1.e getViewWidget(View view) {
        if (view == this) {
            return this.mLayoutWidget;
        }
        if (view == null) {
            return null;
        }
        if (view.getLayoutParams() instanceof b) {
            return ((b) view.getLayoutParams()).f3686v0;
        }
        view.setLayoutParams(generateLayoutParams(view.getLayoutParams()));
        if (view.getLayoutParams() instanceof b) {
            return ((b) view.getLayoutParams()).f3686v0;
        }
        return null;
    }

    /* access modifiers changed from: protected */
    public boolean isRtl() {
        boolean z10;
        if ((getContext().getApplicationInfo().flags & 4194304) != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10 || 1 != getLayoutDirection()) {
            return false;
        }
        return true;
    }

    public void loadLayoutDescription(int i10) {
        if (i10 != 0) {
            try {
                this.mConstraintLayoutSpec = new c(getContext(), this, i10);
            } catch (Resources.NotFoundException unused) {
                this.mConstraintLayoutSpec = null;
            }
        } else {
            this.mConstraintLayoutSpec = null;
        }
    }

    /* access modifiers changed from: protected */
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        View content;
        int childCount = getChildCount();
        boolean isInEditMode = isInEditMode();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            b bVar = (b) childAt.getLayoutParams();
            p1.e eVar = bVar.f3686v0;
            if ((childAt.getVisibility() != 8 || bVar.f3658h0 || bVar.f3660i0 || bVar.f3664k0 || isInEditMode) && !bVar.f3662j0) {
                int X = eVar.X();
                int Y = eVar.Y();
                int W = eVar.W() + X;
                int x10 = eVar.x() + Y;
                childAt.layout(X, Y, W, x10);
                if ((childAt instanceof g) && (content = ((g) childAt).getContent()) != null) {
                    content.setVisibility(0);
                    content.layout(X, Y, W, x10);
                }
            }
        }
        int size = this.mConstraintHelpers.size();
        if (size > 0) {
            for (int i15 = 0; i15 < size; i15++) {
                this.mConstraintHelpers.get(i15).p(this);
            }
        }
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        if (this.mOnMeasureWidthMeasureSpec == i10) {
            int i12 = this.mOnMeasureHeightMeasureSpec;
        }
        if (!this.mDirtyHierarchy) {
            int childCount = getChildCount();
            int i13 = 0;
            while (true) {
                if (i13 >= childCount) {
                    break;
                } else if (getChildAt(i13).isLayoutRequested()) {
                    this.mDirtyHierarchy = true;
                    break;
                } else {
                    i13++;
                }
            }
        }
        boolean z10 = this.mDirtyHierarchy;
        this.mOnMeasureWidthMeasureSpec = i10;
        this.mOnMeasureHeightMeasureSpec = i11;
        this.mLayoutWidget.Z1(isRtl());
        if (this.mDirtyHierarchy) {
            this.mDirtyHierarchy = false;
            if (updateHierarchy()) {
                this.mLayoutWidget.b2();
            }
        }
        resolveSystem(this.mLayoutWidget, this.mOptimizationLevel, i10, i11);
        resolveMeasuredDimension(i10, i11, this.mLayoutWidget.W(), this.mLayoutWidget.x(), this.mLayoutWidget.R1(), this.mLayoutWidget.P1());
    }

    public void onViewAdded(View view) {
        super.onViewAdded(view);
        p1.e viewWidget = getViewWidget(view);
        if ((view instanceof Guideline) && !(viewWidget instanceof h)) {
            b bVar = (b) view.getLayoutParams();
            h hVar = new h();
            bVar.f3686v0 = hVar;
            bVar.f3658h0 = true;
            hVar.A1(bVar.Z);
        }
        if (view instanceof b) {
            b bVar2 = (b) view;
            bVar2.t();
            ((b) view.getLayoutParams()).f3660i0 = true;
            if (!this.mConstraintHelpers.contains(bVar2)) {
                this.mConstraintHelpers.add(bVar2);
            }
        }
        this.mChildrenByIds.put(view.getId(), view);
        this.mDirtyHierarchy = true;
    }

    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.mChildrenByIds.remove(view.getId());
        this.mLayoutWidget.t1(getViewWidget(view));
        this.mConstraintHelpers.remove(view);
        this.mDirtyHierarchy = true;
    }

    /* access modifiers changed from: protected */
    public void parseLayoutDescription(int i10) {
        this.mConstraintLayoutSpec = new c(getContext(), this, i10);
    }

    public void requestLayout() {
        markHierarchyDirty();
        super.requestLayout();
    }

    /* access modifiers changed from: protected */
    public void resolveMeasuredDimension(int i10, int i11, int i12, int i13, boolean z10, boolean z11) {
        c cVar = this.mMeasurer;
        int i14 = cVar.f3697e;
        int resolveSizeAndState = View.resolveSizeAndState(i12 + cVar.f3696d, i10, 0);
        int resolveSizeAndState2 = View.resolveSizeAndState(i13 + i14, i11, 0);
        int i15 = resolveSizeAndState & FlexItem.MAX_SIZE;
        int i16 = resolveSizeAndState2 & FlexItem.MAX_SIZE;
        int min = Math.min(this.mMaxWidth, i15);
        int min2 = Math.min(this.mMaxHeight, i16);
        if (z10) {
            min |= Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE;
        }
        if (z11) {
            min2 |= Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE;
        }
        setMeasuredDimension(min, min2);
        this.mLastMeasureWidth = min;
        this.mLastMeasureHeight = min2;
    }

    /* access modifiers changed from: protected */
    public void resolveSystem(f fVar, int i10, int i11, int i12) {
        int i13;
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        int mode2 = View.MeasureSpec.getMode(i12);
        int size2 = View.MeasureSpec.getSize(i12);
        int max = Math.max(0, getPaddingTop());
        int max2 = Math.max(0, getPaddingBottom());
        int i14 = max + max2;
        int paddingWidth = getPaddingWidth();
        this.mMeasurer.c(i11, i12, max, max2, paddingWidth, i14);
        int max3 = Math.max(0, getPaddingStart());
        int max4 = Math.max(0, getPaddingEnd());
        if (max3 <= 0 && max4 <= 0) {
            i13 = Math.max(0, getPaddingLeft());
        } else if (isRtl()) {
            i13 = max4;
        } else {
            i13 = max3;
        }
        int i15 = size - paddingWidth;
        int i16 = size2 - i14;
        setSelfDimensionBehaviour(fVar, mode, i15, mode2, i16);
        fVar.S1(i10, mode, i15, mode2, i16, this.mLastMeasureWidth, this.mLastMeasureHeight, i13, max);
    }

    public void setConstraintSet(d dVar) {
        this.mConstraintSet = dVar;
    }

    public void setDesignInformation(int i10, Object obj, Object obj2) {
        if (i10 == 0 && (obj instanceof String) && (obj2 instanceof Integer)) {
            if (this.mDesignIds == null) {
                this.mDesignIds = new HashMap<>();
            }
            String str = (String) obj;
            int indexOf = str.indexOf("/");
            if (indexOf != -1) {
                str = str.substring(indexOf + 1);
            }
            this.mDesignIds.put(str, Integer.valueOf(((Integer) obj2).intValue()));
        }
    }

    public void setId(int i10) {
        this.mChildrenByIds.remove(getId());
        super.setId(i10);
        this.mChildrenByIds.put(getId(), this);
    }

    public void setMaxHeight(int i10) {
        if (i10 != this.mMaxHeight) {
            this.mMaxHeight = i10;
            requestLayout();
        }
    }

    public void setMaxWidth(int i10) {
        if (i10 != this.mMaxWidth) {
            this.mMaxWidth = i10;
            requestLayout();
        }
    }

    public void setMinHeight(int i10) {
        if (i10 != this.mMinHeight) {
            this.mMinHeight = i10;
            requestLayout();
        }
    }

    public void setMinWidth(int i10) {
        if (i10 != this.mMinWidth) {
            this.mMinWidth = i10;
            requestLayout();
        }
    }

    public void setOnConstraintsChanged(f fVar) {
        c cVar = this.mConstraintLayoutSpec;
        if (cVar != null) {
            cVar.c(fVar);
        }
    }

    public void setOptimizationLevel(int i10) {
        this.mOptimizationLevel = i10;
        this.mLayoutWidget.X1(i10);
    }

    /* access modifiers changed from: protected */
    public void setSelfDimensionBehaviour(f fVar, int i10, int i11, int i12, int i13) {
        e.b bVar;
        c cVar = this.mMeasurer;
        int i14 = cVar.f3697e;
        int i15 = cVar.f3696d;
        e.b bVar2 = e.b.FIXED;
        int childCount = getChildCount();
        if (i10 != Integer.MIN_VALUE) {
            if (i10 == 0) {
                bVar = e.b.WRAP_CONTENT;
                if (childCount == 0) {
                    i11 = Math.max(0, this.mMinWidth);
                }
            } else if (i10 != 1073741824) {
                bVar = bVar2;
            } else {
                i11 = Math.min(this.mMaxWidth - i15, i11);
                bVar = bVar2;
            }
            i11 = 0;
        } else {
            bVar = e.b.WRAP_CONTENT;
            if (childCount == 0) {
                i11 = Math.max(0, this.mMinWidth);
            }
        }
        if (i12 != Integer.MIN_VALUE) {
            if (i12 == 0) {
                bVar2 = e.b.WRAP_CONTENT;
                if (childCount == 0) {
                    i13 = Math.max(0, this.mMinHeight);
                }
            } else if (i12 == 1073741824) {
                i13 = Math.min(this.mMaxHeight - i14, i13);
            }
            i13 = 0;
        } else {
            bVar2 = e.b.WRAP_CONTENT;
            if (childCount == 0) {
                i13 = Math.max(0, this.mMinHeight);
            }
        }
        if (!(i11 == fVar.W() && i13 == fVar.x())) {
            fVar.O1();
        }
        fVar.m1(0);
        fVar.n1(0);
        fVar.X0(this.mMaxWidth - i15);
        fVar.W0(this.mMaxHeight - i14);
        fVar.a1(0);
        fVar.Z0(0);
        fVar.P0(bVar);
        fVar.k1(i11);
        fVar.g1(bVar2);
        fVar.L0(i13);
        fVar.a1(this.mMinWidth - i15);
        fVar.Z0(this.mMinHeight - i14);
    }

    public void setState(int i10, int i11, int i12) {
        c cVar = this.mConstraintLayoutSpec;
        if (cVar != null) {
            cVar.d(i10, (float) i11, (float) i12);
        }
    }

    public boolean shouldDelayChildPressedState() {
        return false;
    }

    /* access modifiers changed from: protected */
    public b generateDefaultLayoutParams() {
        return new b(-2, -2);
    }

    public b generateLayoutParams(AttributeSet attributeSet) {
        return new b(getContext(), attributeSet);
    }

    /* access modifiers changed from: protected */
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new b(layoutParams);
    }

    public ConstraintLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        init(attributeSet, 0, 0);
    }

    public ConstraintLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        init(attributeSet, i10, 0);
    }

    @TargetApi(21)
    public ConstraintLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        init(attributeSet, i10, i11);
    }

    public static class b extends ViewGroup.MarginLayoutParams {
        public int A = Integer.MIN_VALUE;
        public int B = Integer.MIN_VALUE;
        public int C = Integer.MIN_VALUE;
        public int D = 0;
        boolean E = true;
        boolean F = true;
        public float G = 0.5f;
        public float H = 0.5f;
        public String I = null;
        float J = 0.0f;
        int K = 1;
        public float L = -1.0f;
        public float M = -1.0f;
        public int N = 0;
        public int O = 0;
        public int P = 0;
        public int Q = 0;
        public int R = 0;
        public int S = 0;
        public int T = 0;
        public int U = 0;
        public float V = 1.0f;
        public float W = 1.0f;
        public int X = -1;
        public int Y = -1;
        public int Z = -1;

        /* renamed from: a  reason: collision with root package name */
        public int f3643a = -1;

        /* renamed from: a0  reason: collision with root package name */
        public boolean f3644a0 = false;

        /* renamed from: b  reason: collision with root package name */
        public int f3645b = -1;

        /* renamed from: b0  reason: collision with root package name */
        public boolean f3646b0 = false;

        /* renamed from: c  reason: collision with root package name */
        public float f3647c = -1.0f;

        /* renamed from: c0  reason: collision with root package name */
        public String f3648c0 = null;

        /* renamed from: d  reason: collision with root package name */
        public boolean f3649d = true;

        /* renamed from: d0  reason: collision with root package name */
        public int f3650d0 = 0;

        /* renamed from: e  reason: collision with root package name */
        public int f3651e = -1;

        /* renamed from: e0  reason: collision with root package name */
        boolean f3652e0 = true;

        /* renamed from: f  reason: collision with root package name */
        public int f3653f = -1;

        /* renamed from: f0  reason: collision with root package name */
        boolean f3654f0 = true;

        /* renamed from: g  reason: collision with root package name */
        public int f3655g = -1;

        /* renamed from: g0  reason: collision with root package name */
        boolean f3656g0 = false;

        /* renamed from: h  reason: collision with root package name */
        public int f3657h = -1;

        /* renamed from: h0  reason: collision with root package name */
        boolean f3658h0 = false;

        /* renamed from: i  reason: collision with root package name */
        public int f3659i = -1;

        /* renamed from: i0  reason: collision with root package name */
        boolean f3660i0 = false;

        /* renamed from: j  reason: collision with root package name */
        public int f3661j = -1;

        /* renamed from: j0  reason: collision with root package name */
        boolean f3662j0 = false;

        /* renamed from: k  reason: collision with root package name */
        public int f3663k = -1;

        /* renamed from: k0  reason: collision with root package name */
        boolean f3664k0 = false;

        /* renamed from: l  reason: collision with root package name */
        public int f3665l = -1;

        /* renamed from: l0  reason: collision with root package name */
        int f3666l0 = -1;

        /* renamed from: m  reason: collision with root package name */
        public int f3667m = -1;

        /* renamed from: m0  reason: collision with root package name */
        int f3668m0 = -1;

        /* renamed from: n  reason: collision with root package name */
        public int f3669n = -1;

        /* renamed from: n0  reason: collision with root package name */
        int f3670n0 = -1;

        /* renamed from: o  reason: collision with root package name */
        public int f3671o = -1;

        /* renamed from: o0  reason: collision with root package name */
        int f3672o0 = -1;

        /* renamed from: p  reason: collision with root package name */
        public int f3673p = -1;

        /* renamed from: p0  reason: collision with root package name */
        int f3674p0 = Integer.MIN_VALUE;

        /* renamed from: q  reason: collision with root package name */
        public int f3675q = 0;

        /* renamed from: q0  reason: collision with root package name */
        int f3676q0 = Integer.MIN_VALUE;

        /* renamed from: r  reason: collision with root package name */
        public float f3677r = 0.0f;

        /* renamed from: r0  reason: collision with root package name */
        float f3678r0 = 0.5f;

        /* renamed from: s  reason: collision with root package name */
        public int f3679s = -1;

        /* renamed from: s0  reason: collision with root package name */
        int f3680s0;

        /* renamed from: t  reason: collision with root package name */
        public int f3681t = -1;

        /* renamed from: t0  reason: collision with root package name */
        int f3682t0;

        /* renamed from: u  reason: collision with root package name */
        public int f3683u = -1;

        /* renamed from: u0  reason: collision with root package name */
        float f3684u0;

        /* renamed from: v  reason: collision with root package name */
        public int f3685v = -1;

        /* renamed from: v0  reason: collision with root package name */
        p1.e f3686v0 = new p1.e();

        /* renamed from: w  reason: collision with root package name */
        public int f3687w = Integer.MIN_VALUE;

        /* renamed from: w0  reason: collision with root package name */
        public boolean f3688w0 = false;

        /* renamed from: x  reason: collision with root package name */
        public int f3689x = Integer.MIN_VALUE;

        /* renamed from: y  reason: collision with root package name */
        public int f3690y = Integer.MIN_VALUE;

        /* renamed from: z  reason: collision with root package name */
        public int f3691z = Integer.MIN_VALUE;

        private static class a {

            /* renamed from: a  reason: collision with root package name */
            public static final SparseIntArray f3692a;

            static {
                SparseIntArray sparseIntArray = new SparseIntArray();
                f3692a = sparseIntArray;
                sparseIntArray.append(i.R2, 64);
                sparseIntArray.append(i.f4097u2, 65);
                sparseIntArray.append(i.D2, 8);
                sparseIntArray.append(i.E2, 9);
                sparseIntArray.append(i.G2, 10);
                sparseIntArray.append(i.H2, 11);
                sparseIntArray.append(i.N2, 12);
                sparseIntArray.append(i.M2, 13);
                sparseIntArray.append(i.f3977k2, 14);
                sparseIntArray.append(i.f3965j2, 15);
                sparseIntArray.append(i.f3917f2, 16);
                sparseIntArray.append(i.f3941h2, 52);
                sparseIntArray.append(i.f3929g2, 53);
                sparseIntArray.append(i.f3989l2, 2);
                sparseIntArray.append(i.f4013n2, 3);
                sparseIntArray.append(i.f4001m2, 4);
                sparseIntArray.append(i.W2, 49);
                sparseIntArray.append(i.X2, 50);
                sparseIntArray.append(i.f4061r2, 5);
                sparseIntArray.append(i.f4073s2, 6);
                sparseIntArray.append(i.f4085t2, 7);
                sparseIntArray.append(i.f3857a2, 67);
                sparseIntArray.append(i.f4024o1, 1);
                sparseIntArray.append(i.I2, 17);
                sparseIntArray.append(i.J2, 18);
                sparseIntArray.append(i.f4049q2, 19);
                sparseIntArray.append(i.f4037p2, 20);
                sparseIntArray.append(i.f3870b3, 21);
                sparseIntArray.append(i.f3906e3, 22);
                sparseIntArray.append(i.f3882c3, 23);
                sparseIntArray.append(i.Z2, 24);
                sparseIntArray.append(i.f3894d3, 25);
                sparseIntArray.append(i.f3858a3, 26);
                sparseIntArray.append(i.Y2, 55);
                sparseIntArray.append(i.f3918f3, 54);
                sparseIntArray.append(i.f4157z2, 29);
                sparseIntArray.append(i.O2, 30);
                sparseIntArray.append(i.f4025o2, 44);
                sparseIntArray.append(i.B2, 45);
                sparseIntArray.append(i.Q2, 46);
                sparseIntArray.append(i.A2, 47);
                sparseIntArray.append(i.P2, 48);
                sparseIntArray.append(i.f3893d2, 27);
                sparseIntArray.append(i.f3881c2, 28);
                sparseIntArray.append(i.S2, 31);
                sparseIntArray.append(i.f4109v2, 32);
                sparseIntArray.append(i.U2, 33);
                sparseIntArray.append(i.T2, 34);
                sparseIntArray.append(i.V2, 35);
                sparseIntArray.append(i.f4133x2, 36);
                sparseIntArray.append(i.f4121w2, 37);
                sparseIntArray.append(i.f4145y2, 38);
                sparseIntArray.append(i.C2, 39);
                sparseIntArray.append(i.L2, 40);
                sparseIntArray.append(i.F2, 41);
                sparseIntArray.append(i.f3953i2, 42);
                sparseIntArray.append(i.f3905e2, 43);
                sparseIntArray.append(i.K2, 51);
                sparseIntArray.append(i.f3942h3, 66);
            }
        }

        public b(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i.f4012n1);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                int i11 = a.f3692a.get(index);
                switch (i11) {
                    case 1:
                        this.Z = obtainStyledAttributes.getInt(index, this.Z);
                        break;
                    case 2:
                        int resourceId = obtainStyledAttributes.getResourceId(index, this.f3673p);
                        this.f3673p = resourceId;
                        if (resourceId != -1) {
                            break;
                        } else {
                            this.f3673p = obtainStyledAttributes.getInt(index, -1);
                            break;
                        }
                    case 3:
                        this.f3675q = obtainStyledAttributes.getDimensionPixelSize(index, this.f3675q);
                        break;
                    case 4:
                        float f10 = obtainStyledAttributes.getFloat(index, this.f3677r) % 360.0f;
                        this.f3677r = f10;
                        if (f10 >= 0.0f) {
                            break;
                        } else {
                            this.f3677r = (360.0f - f10) % 360.0f;
                            break;
                        }
                    case 5:
                        this.f3643a = obtainStyledAttributes.getDimensionPixelOffset(index, this.f3643a);
                        break;
                    case 6:
                        this.f3645b = obtainStyledAttributes.getDimensionPixelOffset(index, this.f3645b);
                        break;
                    case 7:
                        this.f3647c = obtainStyledAttributes.getFloat(index, this.f3647c);
                        break;
                    case 8:
                        int resourceId2 = obtainStyledAttributes.getResourceId(index, this.f3651e);
                        this.f3651e = resourceId2;
                        if (resourceId2 != -1) {
                            break;
                        } else {
                            this.f3651e = obtainStyledAttributes.getInt(index, -1);
                            break;
                        }
                    case 9:
                        int resourceId3 = obtainStyledAttributes.getResourceId(index, this.f3653f);
                        this.f3653f = resourceId3;
                        if (resourceId3 != -1) {
                            break;
                        } else {
                            this.f3653f = obtainStyledAttributes.getInt(index, -1);
                            break;
                        }
                    case 10:
                        int resourceId4 = obtainStyledAttributes.getResourceId(index, this.f3655g);
                        this.f3655g = resourceId4;
                        if (resourceId4 != -1) {
                            break;
                        } else {
                            this.f3655g = obtainStyledAttributes.getInt(index, -1);
                            break;
                        }
                    case 11:
                        int resourceId5 = obtainStyledAttributes.getResourceId(index, this.f3657h);
                        this.f3657h = resourceId5;
                        if (resourceId5 != -1) {
                            break;
                        } else {
                            this.f3657h = obtainStyledAttributes.getInt(index, -1);
                            break;
                        }
                    case 12:
                        int resourceId6 = obtainStyledAttributes.getResourceId(index, this.f3659i);
                        this.f3659i = resourceId6;
                        if (resourceId6 != -1) {
                            break;
                        } else {
                            this.f3659i = obtainStyledAttributes.getInt(index, -1);
                            break;
                        }
                    case 13:
                        int resourceId7 = obtainStyledAttributes.getResourceId(index, this.f3661j);
                        this.f3661j = resourceId7;
                        if (resourceId7 != -1) {
                            break;
                        } else {
                            this.f3661j = obtainStyledAttributes.getInt(index, -1);
                            break;
                        }
                    case 14:
                        int resourceId8 = obtainStyledAttributes.getResourceId(index, this.f3663k);
                        this.f3663k = resourceId8;
                        if (resourceId8 != -1) {
                            break;
                        } else {
                            this.f3663k = obtainStyledAttributes.getInt(index, -1);
                            break;
                        }
                    case 15:
                        int resourceId9 = obtainStyledAttributes.getResourceId(index, this.f3665l);
                        this.f3665l = resourceId9;
                        if (resourceId9 != -1) {
                            break;
                        } else {
                            this.f3665l = obtainStyledAttributes.getInt(index, -1);
                            break;
                        }
                    case 16:
                        int resourceId10 = obtainStyledAttributes.getResourceId(index, this.f3667m);
                        this.f3667m = resourceId10;
                        if (resourceId10 != -1) {
                            break;
                        } else {
                            this.f3667m = obtainStyledAttributes.getInt(index, -1);
                            break;
                        }
                    case 17:
                        int resourceId11 = obtainStyledAttributes.getResourceId(index, this.f3679s);
                        this.f3679s = resourceId11;
                        if (resourceId11 != -1) {
                            break;
                        } else {
                            this.f3679s = obtainStyledAttributes.getInt(index, -1);
                            break;
                        }
                    case 18:
                        int resourceId12 = obtainStyledAttributes.getResourceId(index, this.f3681t);
                        this.f3681t = resourceId12;
                        if (resourceId12 != -1) {
                            break;
                        } else {
                            this.f3681t = obtainStyledAttributes.getInt(index, -1);
                            break;
                        }
                    case 19:
                        int resourceId13 = obtainStyledAttributes.getResourceId(index, this.f3683u);
                        this.f3683u = resourceId13;
                        if (resourceId13 != -1) {
                            break;
                        } else {
                            this.f3683u = obtainStyledAttributes.getInt(index, -1);
                            break;
                        }
                    case 20:
                        int resourceId14 = obtainStyledAttributes.getResourceId(index, this.f3685v);
                        this.f3685v = resourceId14;
                        if (resourceId14 != -1) {
                            break;
                        } else {
                            this.f3685v = obtainStyledAttributes.getInt(index, -1);
                            break;
                        }
                    case 21:
                        this.f3687w = obtainStyledAttributes.getDimensionPixelSize(index, this.f3687w);
                        break;
                    case 22:
                        this.f3689x = obtainStyledAttributes.getDimensionPixelSize(index, this.f3689x);
                        break;
                    case 23:
                        this.f3690y = obtainStyledAttributes.getDimensionPixelSize(index, this.f3690y);
                        break;
                    case 24:
                        this.f3691z = obtainStyledAttributes.getDimensionPixelSize(index, this.f3691z);
                        break;
                    case 25:
                        this.A = obtainStyledAttributes.getDimensionPixelSize(index, this.A);
                        break;
                    case 26:
                        this.B = obtainStyledAttributes.getDimensionPixelSize(index, this.B);
                        break;
                    case 27:
                        this.f3644a0 = obtainStyledAttributes.getBoolean(index, this.f3644a0);
                        break;
                    case 28:
                        this.f3646b0 = obtainStyledAttributes.getBoolean(index, this.f3646b0);
                        break;
                    case 29:
                        this.G = obtainStyledAttributes.getFloat(index, this.G);
                        break;
                    case 30:
                        this.H = obtainStyledAttributes.getFloat(index, this.H);
                        break;
                    case 31:
                        int i12 = obtainStyledAttributes.getInt(index, 0);
                        this.P = i12;
                        if (i12 != 1) {
                            break;
                        } else {
                            Log.e(ConstraintLayout.TAG, "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead.");
                            break;
                        }
                    case 32:
                        int i13 = obtainStyledAttributes.getInt(index, 0);
                        this.Q = i13;
                        if (i13 != 1) {
                            break;
                        } else {
                            Log.e(ConstraintLayout.TAG, "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead.");
                            break;
                        }
                    case 33:
                        try {
                            this.R = obtainStyledAttributes.getDimensionPixelSize(index, this.R);
                            break;
                        } catch (Exception unused) {
                            if (obtainStyledAttributes.getInt(index, this.R) != -2) {
                                break;
                            } else {
                                this.R = -2;
                                break;
                            }
                        }
                    case 34:
                        try {
                            this.T = obtainStyledAttributes.getDimensionPixelSize(index, this.T);
                            break;
                        } catch (Exception unused2) {
                            if (obtainStyledAttributes.getInt(index, this.T) != -2) {
                                break;
                            } else {
                                this.T = -2;
                                break;
                            }
                        }
                    case 35:
                        this.V = Math.max(0.0f, obtainStyledAttributes.getFloat(index, this.V));
                        this.P = 2;
                        break;
                    case 36:
                        try {
                            this.S = obtainStyledAttributes.getDimensionPixelSize(index, this.S);
                            break;
                        } catch (Exception unused3) {
                            if (obtainStyledAttributes.getInt(index, this.S) != -2) {
                                break;
                            } else {
                                this.S = -2;
                                break;
                            }
                        }
                    case 37:
                        try {
                            this.U = obtainStyledAttributes.getDimensionPixelSize(index, this.U);
                            break;
                        } catch (Exception unused4) {
                            if (obtainStyledAttributes.getInt(index, this.U) != -2) {
                                break;
                            } else {
                                this.U = -2;
                                break;
                            }
                        }
                    case 38:
                        this.W = Math.max(0.0f, obtainStyledAttributes.getFloat(index, this.W));
                        this.Q = 2;
                        break;
                    default:
                        switch (i11) {
                            case 44:
                                d.C(this, obtainStyledAttributes.getString(index));
                                break;
                            case 45:
                                this.L = obtainStyledAttributes.getFloat(index, this.L);
                                break;
                            case 46:
                                this.M = obtainStyledAttributes.getFloat(index, this.M);
                                break;
                            case 47:
                                this.N = obtainStyledAttributes.getInt(index, 0);
                                break;
                            case 48:
                                this.O = obtainStyledAttributes.getInt(index, 0);
                                break;
                            case 49:
                                this.X = obtainStyledAttributes.getDimensionPixelOffset(index, this.X);
                                break;
                            case 50:
                                this.Y = obtainStyledAttributes.getDimensionPixelOffset(index, this.Y);
                                break;
                            case 51:
                                this.f3648c0 = obtainStyledAttributes.getString(index);
                                break;
                            case 52:
                                int resourceId15 = obtainStyledAttributes.getResourceId(index, this.f3669n);
                                this.f3669n = resourceId15;
                                if (resourceId15 != -1) {
                                    break;
                                } else {
                                    this.f3669n = obtainStyledAttributes.getInt(index, -1);
                                    break;
                                }
                            case 53:
                                int resourceId16 = obtainStyledAttributes.getResourceId(index, this.f3671o);
                                this.f3671o = resourceId16;
                                if (resourceId16 != -1) {
                                    break;
                                } else {
                                    this.f3671o = obtainStyledAttributes.getInt(index, -1);
                                    break;
                                }
                            case 54:
                                this.D = obtainStyledAttributes.getDimensionPixelSize(index, this.D);
                                break;
                            case 55:
                                this.C = obtainStyledAttributes.getDimensionPixelSize(index, this.C);
                                break;
                            default:
                                switch (i11) {
                                    case 64:
                                        d.A(this, obtainStyledAttributes, index, 0);
                                        this.E = true;
                                        break;
                                    case 65:
                                        d.A(this, obtainStyledAttributes, index, 1);
                                        this.F = true;
                                        break;
                                    case 66:
                                        this.f3650d0 = obtainStyledAttributes.getInt(index, this.f3650d0);
                                        break;
                                    case 67:
                                        this.f3649d = obtainStyledAttributes.getBoolean(index, this.f3649d);
                                        break;
                                }
                        }
                }
            }
            obtainStyledAttributes.recycle();
            b();
        }

        public String a() {
            return this.f3648c0;
        }

        public void b() {
            this.f3658h0 = false;
            this.f3652e0 = true;
            this.f3654f0 = true;
            int i10 = this.width;
            if (i10 == -2 && this.f3644a0) {
                this.f3652e0 = false;
                if (this.P == 0) {
                    this.P = 1;
                }
            }
            int i11 = this.height;
            if (i11 == -2 && this.f3646b0) {
                this.f3654f0 = false;
                if (this.Q == 0) {
                    this.Q = 1;
                }
            }
            if (i10 == 0 || i10 == -1) {
                this.f3652e0 = false;
                if (i10 == 0 && this.P == 1) {
                    this.width = -2;
                    this.f3644a0 = true;
                }
            }
            if (i11 == 0 || i11 == -1) {
                this.f3654f0 = false;
                if (i11 == 0 && this.Q == 1) {
                    this.height = -2;
                    this.f3646b0 = true;
                }
            }
            if (this.f3647c != -1.0f || this.f3643a != -1 || this.f3645b != -1) {
                this.f3658h0 = true;
                this.f3652e0 = true;
                this.f3654f0 = true;
                if (!(this.f3686v0 instanceof h)) {
                    this.f3686v0 = new h();
                }
                ((h) this.f3686v0).A1(this.Z);
            }
        }

        /* JADX WARNING: Removed duplicated region for block: B:15:0x004a  */
        /* JADX WARNING: Removed duplicated region for block: B:18:0x0051  */
        /* JADX WARNING: Removed duplicated region for block: B:21:0x0058  */
        /* JADX WARNING: Removed duplicated region for block: B:24:0x005e  */
        /* JADX WARNING: Removed duplicated region for block: B:27:0x0064  */
        /* JADX WARNING: Removed duplicated region for block: B:36:0x007a  */
        /* JADX WARNING: Removed duplicated region for block: B:37:0x0082  */
        @android.annotation.TargetApi(17)
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void resolveLayoutDirection(int r11) {
            /*
                r10 = this;
                int r0 = r10.leftMargin
                int r1 = r10.rightMargin
                super.resolveLayoutDirection(r11)
                int r11 = r10.getLayoutDirection()
                r2 = 0
                r3 = 1
                if (r3 != r11) goto L_0x0011
                r11 = 1
                goto L_0x0012
            L_0x0011:
                r11 = 0
            L_0x0012:
                r4 = -1
                r10.f3670n0 = r4
                r10.f3672o0 = r4
                r10.f3666l0 = r4
                r10.f3668m0 = r4
                int r5 = r10.f3687w
                r10.f3674p0 = r5
                int r5 = r10.f3690y
                r10.f3676q0 = r5
                float r5 = r10.G
                r10.f3678r0 = r5
                int r6 = r10.f3643a
                r10.f3680s0 = r6
                int r7 = r10.f3645b
                r10.f3682t0 = r7
                float r8 = r10.f3647c
                r10.f3684u0 = r8
                r9 = -2147483648(0xffffffff80000000, float:-0.0)
                if (r11 == 0) goto L_0x0094
                int r11 = r10.f3679s
                if (r11 == r4) goto L_0x003f
                r10.f3670n0 = r11
            L_0x003d:
                r2 = 1
                goto L_0x0046
            L_0x003f:
                int r11 = r10.f3681t
                if (r11 == r4) goto L_0x0046
                r10.f3672o0 = r11
                goto L_0x003d
            L_0x0046:
                int r11 = r10.f3683u
                if (r11 == r4) goto L_0x004d
                r10.f3668m0 = r11
                r2 = 1
            L_0x004d:
                int r11 = r10.f3685v
                if (r11 == r4) goto L_0x0054
                r10.f3666l0 = r11
                r2 = 1
            L_0x0054:
                int r11 = r10.A
                if (r11 == r9) goto L_0x005a
                r10.f3676q0 = r11
            L_0x005a:
                int r11 = r10.B
                if (r11 == r9) goto L_0x0060
                r10.f3674p0 = r11
            L_0x0060:
                r11 = 1065353216(0x3f800000, float:1.0)
                if (r2 == 0) goto L_0x0068
                float r2 = r11 - r5
                r10.f3678r0 = r2
            L_0x0068:
                boolean r2 = r10.f3658h0
                if (r2 == 0) goto L_0x00b8
                int r2 = r10.Z
                if (r2 != r3) goto L_0x00b8
                boolean r2 = r10.f3649d
                if (r2 == 0) goto L_0x00b8
                r2 = -1082130432(0xffffffffbf800000, float:-1.0)
                int r3 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
                if (r3 == 0) goto L_0x0082
                float r11 = r11 - r8
                r10.f3684u0 = r11
                r10.f3680s0 = r4
                r10.f3682t0 = r4
                goto L_0x00b8
            L_0x0082:
                if (r6 == r4) goto L_0x008b
                r10.f3682t0 = r6
                r10.f3680s0 = r4
                r10.f3684u0 = r2
                goto L_0x00b8
            L_0x008b:
                if (r7 == r4) goto L_0x00b8
                r10.f3680s0 = r7
                r10.f3682t0 = r4
                r10.f3684u0 = r2
                goto L_0x00b8
            L_0x0094:
                int r11 = r10.f3679s
                if (r11 == r4) goto L_0x009a
                r10.f3668m0 = r11
            L_0x009a:
                int r11 = r10.f3681t
                if (r11 == r4) goto L_0x00a0
                r10.f3666l0 = r11
            L_0x00a0:
                int r11 = r10.f3683u
                if (r11 == r4) goto L_0x00a6
                r10.f3670n0 = r11
            L_0x00a6:
                int r11 = r10.f3685v
                if (r11 == r4) goto L_0x00ac
                r10.f3672o0 = r11
            L_0x00ac:
                int r11 = r10.A
                if (r11 == r9) goto L_0x00b2
                r10.f3674p0 = r11
            L_0x00b2:
                int r11 = r10.B
                if (r11 == r9) goto L_0x00b8
                r10.f3676q0 = r11
            L_0x00b8:
                int r11 = r10.f3683u
                if (r11 != r4) goto L_0x0102
                int r11 = r10.f3685v
                if (r11 != r4) goto L_0x0102
                int r11 = r10.f3681t
                if (r11 != r4) goto L_0x0102
                int r11 = r10.f3679s
                if (r11 != r4) goto L_0x0102
                int r11 = r10.f3655g
                if (r11 == r4) goto L_0x00d7
                r10.f3670n0 = r11
                int r11 = r10.rightMargin
                if (r11 > 0) goto L_0x00e5
                if (r1 <= 0) goto L_0x00e5
                r10.rightMargin = r1
                goto L_0x00e5
            L_0x00d7:
                int r11 = r10.f3657h
                if (r11 == r4) goto L_0x00e5
                r10.f3672o0 = r11
                int r11 = r10.rightMargin
                if (r11 > 0) goto L_0x00e5
                if (r1 <= 0) goto L_0x00e5
                r10.rightMargin = r1
            L_0x00e5:
                int r11 = r10.f3651e
                if (r11 == r4) goto L_0x00f4
                r10.f3666l0 = r11
                int r11 = r10.leftMargin
                if (r11 > 0) goto L_0x0102
                if (r0 <= 0) goto L_0x0102
                r10.leftMargin = r0
                goto L_0x0102
            L_0x00f4:
                int r11 = r10.f3653f
                if (r11 == r4) goto L_0x0102
                r10.f3668m0 = r11
                int r11 = r10.leftMargin
                if (r11 > 0) goto L_0x0102
                if (r0 <= 0) goto L_0x0102
                r10.leftMargin = r0
            L_0x0102:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.b.resolveLayoutDirection(int):void");
        }

        public b(int i10, int i11) {
            super(i10, i11);
        }

        public b(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }
}
