package androidx.core.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.AnimationUtils;
import android.widget.EdgeEffect;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import android.widget.ScrollView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import androidx.core.view.accessibility.l;
import androidx.core.view.accessibility.n;
import androidx.core.view.c0;
import androidx.core.view.d0;
import androidx.core.view.f0;
import androidx.core.view.g0;
import androidx.core.view.n0;
import com.plaid.internal.f;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.util.ArrayList;

public class NestedScrollView extends FrameLayout implements f0, c0 {
    private static final float B = ((float) (Math.log(0.78d) / Math.log(0.9d)));
    private static final a C = new a();
    private static final int[] D = {16843130};
    private c A;

    /* renamed from: a  reason: collision with root package name */
    private final float f4889a;

    /* renamed from: b  reason: collision with root package name */
    private long f4890b;

    /* renamed from: c  reason: collision with root package name */
    private final Rect f4891c;

    /* renamed from: d  reason: collision with root package name */
    private OverScroller f4892d;
    @VisibleForTesting
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public EdgeEffect f4893e;
    @VisibleForTesting
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public EdgeEffect f4894f;

    /* renamed from: g  reason: collision with root package name */
    private int f4895g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f4896h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f4897i;

    /* renamed from: j  reason: collision with root package name */
    private View f4898j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f4899k;

    /* renamed from: l  reason: collision with root package name */
    private VelocityTracker f4900l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f4901m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f4902n;

    /* renamed from: o  reason: collision with root package name */
    private int f4903o;

    /* renamed from: p  reason: collision with root package name */
    private int f4904p;

    /* renamed from: q  reason: collision with root package name */
    private int f4905q;

    /* renamed from: r  reason: collision with root package name */
    private int f4906r;

    /* renamed from: s  reason: collision with root package name */
    private final int[] f4907s;

    /* renamed from: t  reason: collision with root package name */
    private final int[] f4908t;

    /* renamed from: u  reason: collision with root package name */
    private int f4909u;

    /* renamed from: v  reason: collision with root package name */
    private int f4910v;

    /* renamed from: w  reason: collision with root package name */
    private d f4911w;

    /* renamed from: x  reason: collision with root package name */
    private final g0 f4912x;

    /* renamed from: y  reason: collision with root package name */
    private final d0 f4913y;

    /* renamed from: z  reason: collision with root package name */
    private float f4914z;

    static class a extends androidx.core.view.a {
        a() {
        }

        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            boolean z10;
            super.onInitializeAccessibilityEvent(view, accessibilityEvent);
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            accessibilityEvent.setClassName(ScrollView.class.getName());
            if (nestedScrollView.getScrollRange() > 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            accessibilityEvent.setScrollable(z10);
            accessibilityEvent.setScrollX(nestedScrollView.getScrollX());
            accessibilityEvent.setScrollY(nestedScrollView.getScrollY());
            n.a(accessibilityEvent, nestedScrollView.getScrollX());
            n.b(accessibilityEvent, nestedScrollView.getScrollRange());
        }

        public void onInitializeAccessibilityNodeInfo(View view, l lVar) {
            int scrollRange;
            super.onInitializeAccessibilityNodeInfo(view, lVar);
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            lVar.b0(ScrollView.class.getName());
            if (nestedScrollView.isEnabled() && (scrollRange = nestedScrollView.getScrollRange()) > 0) {
                lVar.w0(true);
                if (nestedScrollView.getScrollY() > 0) {
                    lVar.b(l.a.f4707r);
                    lVar.b(l.a.C);
                }
                if (nestedScrollView.getScrollY() < scrollRange) {
                    lVar.b(l.a.f4706q);
                    lVar.b(l.a.E);
                }
            }
        }

        public boolean performAccessibilityAction(View view, int i10, Bundle bundle) {
            if (super.performAccessibilityAction(view, i10, bundle)) {
                return true;
            }
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            if (!nestedScrollView.isEnabled()) {
                return false;
            }
            int height = nestedScrollView.getHeight();
            Rect rect = new Rect();
            if (nestedScrollView.getMatrix().isIdentity() && nestedScrollView.getGlobalVisibleRect(rect)) {
                height = rect.height();
            }
            if (i10 != 4096) {
                if (i10 == 8192 || i10 == 16908344) {
                    int max = Math.max(nestedScrollView.getScrollY() - ((height - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), 0);
                    if (max == nestedScrollView.getScrollY()) {
                        return false;
                    }
                    nestedScrollView.N(0, max, true);
                    return true;
                } else if (i10 != 16908346) {
                    return false;
                }
            }
            int min = Math.min(nestedScrollView.getScrollY() + ((height - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), nestedScrollView.getScrollRange());
            if (min == nestedScrollView.getScrollY()) {
                return false;
            }
            nestedScrollView.N(0, min, true);
            return true;
        }
    }

    @RequiresApi
    static class b {
        static boolean a(ViewGroup viewGroup) {
            return viewGroup.getClipToPadding();
        }
    }

    public interface c {
        void a(@NonNull NestedScrollView nestedScrollView, int i10, int i11, int i12, int i13);
    }

    static class d extends View.BaseSavedState {
        public static final Parcelable.Creator<d> CREATOR = new a();

        /* renamed from: a  reason: collision with root package name */
        public int f4915a;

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

        d(Parcelable parcelable) {
            super(parcelable);
        }

        @NonNull
        public String toString() {
            return "HorizontalScrollView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " scrollPosition=" + this.f4915a + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
        }

        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f4915a);
        }

        d(Parcel parcel) {
            super(parcel);
            this.f4915a = parcel.readInt();
        }
    }

    public NestedScrollView(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    private void A(MotionEvent motionEvent) {
        int i10;
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f4906r) {
            if (actionIndex == 0) {
                i10 = 1;
            } else {
                i10 = 0;
            }
            this.f4895g = (int) motionEvent.getY(i10);
            this.f4906r = motionEvent.getPointerId(i10);
            VelocityTracker velocityTracker = this.f4900l;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    private void D() {
        VelocityTracker velocityTracker = this.f4900l;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f4900l = null;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0061  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private int E(int r4, float r5) {
        /*
            r3 = this;
            int r0 = r3.getWidth()
            float r0 = (float) r0
            float r5 = r5 / r0
            float r4 = (float) r4
            int r0 = r3.getHeight()
            float r0 = (float) r0
            float r4 = r4 / r0
            android.widget.EdgeEffect r0 = r3.f4893e
            float r0 = androidx.core.widget.h.b(r0)
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 == 0) goto L_0x0031
            android.widget.EdgeEffect r0 = r3.f4893e
            float r4 = -r4
            float r4 = androidx.core.widget.h.d(r0, r4, r5)
            float r4 = -r4
            android.widget.EdgeEffect r5 = r3.f4893e
            float r5 = androidx.core.widget.h.b(r5)
            int r5 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r5 != 0) goto L_0x002f
            android.widget.EdgeEffect r5 = r3.f4893e
            r5.onRelease()
        L_0x002f:
            r1 = r4
            goto L_0x0054
        L_0x0031:
            android.widget.EdgeEffect r0 = r3.f4894f
            float r0 = androidx.core.widget.h.b(r0)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 == 0) goto L_0x0054
            android.widget.EdgeEffect r0 = r3.f4894f
            r2 = 1065353216(0x3f800000, float:1.0)
            float r2 = r2 - r5
            float r4 = androidx.core.widget.h.d(r0, r4, r2)
            android.widget.EdgeEffect r5 = r3.f4894f
            float r5 = androidx.core.widget.h.b(r5)
            int r5 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r5 != 0) goto L_0x002f
            android.widget.EdgeEffect r5 = r3.f4894f
            r5.onRelease()
            goto L_0x002f
        L_0x0054:
            int r4 = r3.getHeight()
            float r4 = (float) r4
            float r1 = r1 * r4
            int r4 = java.lang.Math.round(r1)
            if (r4 == 0) goto L_0x0064
            r3.invalidate()
        L_0x0064:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.widget.NestedScrollView.E(int, float):int");
    }

    private void F(boolean z10) {
        if (z10) {
            O(2, 1);
        } else {
            Q(1);
        }
        this.f4910v = getScrollY();
        n0.m0(this);
    }

    private boolean G(int i10, int i11, int i12) {
        boolean z10;
        int i13;
        int height = getHeight();
        int scrollY = getScrollY();
        int i14 = height + scrollY;
        boolean z11 = false;
        if (i10 == 33) {
            z10 = true;
        } else {
            z10 = false;
        }
        View n10 = n(z10, i11, i12);
        if (n10 == null) {
            n10 = this;
        }
        if (i11 < scrollY || i12 > i14) {
            if (z10) {
                i13 = i11 - scrollY;
            } else {
                i13 = i12 - i14;
            }
            j(i13);
            z11 = true;
        }
        if (n10 != findFocus()) {
            n10.requestFocus(i10);
        }
        return z11;
    }

    private void H(View view) {
        view.getDrawingRect(this.f4891c);
        offsetDescendantRectToMyCoords(view, this.f4891c);
        int f10 = f(this.f4891c);
        if (f10 != 0) {
            scrollBy(0, f10);
        }
    }

    private boolean I(Rect rect, boolean z10) {
        boolean z11;
        int f10 = f(rect);
        if (f10 != 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            if (z10) {
                scrollBy(0, f10);
            } else {
                K(0, f10);
            }
        }
        return z11;
    }

    private boolean J(@NonNull EdgeEffect edgeEffect, int i10) {
        if (i10 > 0) {
            return true;
        }
        if (q(-i10) < h.b(edgeEffect) * ((float) getHeight())) {
            return true;
        }
        return false;
    }

    private void L(int i10, int i11, int i12, boolean z10) {
        if (getChildCount() != 0) {
            if (AnimationUtils.currentAnimationTimeMillis() - this.f4890b > 250) {
                View childAt = getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                int scrollY = getScrollY();
                OverScroller overScroller = this.f4892d;
                int scrollX = getScrollX();
                overScroller.startScroll(scrollX, scrollY, 0, Math.max(0, Math.min(i11 + scrollY, Math.max(0, ((childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin) - ((getHeight() - getPaddingTop()) - getPaddingBottom())))) - scrollY, i12);
                F(z10);
            } else {
                if (!this.f4892d.isFinished()) {
                    a();
                }
                scrollBy(i10, i11);
            }
            this.f4890b = AnimationUtils.currentAnimationTimeMillis();
        }
    }

    private boolean P(MotionEvent motionEvent) {
        boolean z10;
        if (h.b(this.f4893e) != 0.0f) {
            h.d(this.f4893e, 0.0f, motionEvent.getX() / ((float) getWidth()));
            z10 = true;
        } else {
            z10 = false;
        }
        if (h.b(this.f4894f) == 0.0f) {
            return z10;
        }
        h.d(this.f4894f, 0.0f, 1.0f - (motionEvent.getX() / ((float) getWidth())));
        return true;
    }

    private void a() {
        this.f4892d.abortAnimation();
        Q(1);
    }

    private boolean c() {
        int overScrollMode = getOverScrollMode();
        if (overScrollMode == 0) {
            return true;
        }
        if (overScrollMode != 1 || getScrollRange() <= 0) {
            return false;
        }
        return true;
    }

    private boolean d() {
        if (getChildCount() <= 0) {
            return false;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        if (childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin > (getHeight() - getPaddingTop()) - getPaddingBottom()) {
            return true;
        }
        return false;
    }

    private static int e(int i10, int i11, int i12) {
        if (i11 >= i12 || i10 < 0) {
            return 0;
        }
        return i11 + i10 > i12 ? i12 - i11 : i10;
    }

    private float getVerticalScrollFactorCompat() {
        if (this.f4914z == 0.0f) {
            TypedValue typedValue = new TypedValue();
            Context context = getContext();
            if (context.getTheme().resolveAttribute(16842829, typedValue, true)) {
                this.f4914z = typedValue.getDimension(context.getResources().getDisplayMetrics());
            } else {
                throw new IllegalStateException("Expected theme to define listPreferredItemHeight.");
            }
        }
        return this.f4914z;
    }

    private void j(int i10) {
        if (i10 == 0) {
            return;
        }
        if (this.f4902n) {
            K(0, i10);
        } else {
            scrollBy(0, i10);
        }
    }

    private boolean k(int i10) {
        if (h.b(this.f4893e) != 0.0f) {
            if (J(this.f4893e, i10)) {
                this.f4893e.onAbsorb(i10);
            } else {
                o(-i10);
            }
        } else if (h.b(this.f4894f) == 0.0f) {
            return false;
        } else {
            int i11 = -i10;
            if (J(this.f4894f, i11)) {
                this.f4894f.onAbsorb(i11);
            } else {
                o(i11);
            }
        }
        return true;
    }

    private void l() {
        this.f4899k = false;
        D();
        Q(0);
        this.f4893e.onRelease();
        this.f4894f.onRelease();
    }

    private View n(boolean z10, int i10, int i11) {
        boolean z11;
        boolean z12;
        ArrayList<View> focusables = getFocusables(2);
        int size = focusables.size();
        View view = null;
        boolean z13 = false;
        for (int i12 = 0; i12 < size; i12++) {
            View view2 = focusables.get(i12);
            int top = view2.getTop();
            int bottom = view2.getBottom();
            if (i10 < bottom && top < i11) {
                if (i10 >= top || bottom >= i11) {
                    z11 = false;
                } else {
                    z11 = true;
                }
                if (view == null) {
                    view = view2;
                    z13 = z11;
                } else {
                    if ((!z10 || top >= view.getTop()) && (z10 || bottom <= view.getBottom())) {
                        z12 = false;
                    } else {
                        z12 = true;
                    }
                    if (z13) {
                        if (z11) {
                            if (!z12) {
                            }
                        }
                    } else if (z11) {
                        view = view2;
                        z13 = true;
                    } else if (!z12) {
                    }
                    view = view2;
                }
            }
        }
        return view;
    }

    private float q(int i10) {
        double log = Math.log((double) ((((float) Math.abs(i10)) * 0.35f) / (this.f4889a * 0.015f)));
        float f10 = B;
        return (float) (((double) (this.f4889a * 0.015f)) * Math.exp((((double) f10) / (((double) f10) - 1.0d)) * log));
    }

    private boolean s(int i10, int i11) {
        if (getChildCount() <= 0) {
            return false;
        }
        int scrollY = getScrollY();
        View childAt = getChildAt(0);
        if (i11 < childAt.getTop() - scrollY || i11 >= childAt.getBottom() - scrollY || i10 < childAt.getLeft() || i10 >= childAt.getRight()) {
            return false;
        }
        return true;
    }

    private void t() {
        VelocityTracker velocityTracker = this.f4900l;
        if (velocityTracker == null) {
            this.f4900l = VelocityTracker.obtain();
        } else {
            velocityTracker.clear();
        }
    }

    private void u() {
        this.f4892d = new OverScroller(getContext());
        setFocusable(true);
        setDescendantFocusability(262144);
        setWillNotDraw(false);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.f4903o = viewConfiguration.getScaledTouchSlop();
        this.f4904p = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f4905q = viewConfiguration.getScaledMaximumFlingVelocity();
    }

    private void v() {
        if (this.f4900l == null) {
            this.f4900l = VelocityTracker.obtain();
        }
    }

    private boolean w(View view) {
        return !y(view, 0, getHeight());
    }

    private static boolean x(View view, View view2) {
        if (view == view2) {
            return true;
        }
        ViewParent parent = view.getParent();
        if (!(parent instanceof ViewGroup) || !x((View) parent, view2)) {
            return false;
        }
        return true;
    }

    private boolean y(View view, int i10, int i11) {
        view.getDrawingRect(this.f4891c);
        offsetDescendantRectToMyCoords(view, this.f4891c);
        if (this.f4891c.bottom + i10 < getScrollY() || this.f4891c.top - i10 > getScrollY() + i11) {
            return false;
        }
        return true;
    }

    private void z(int i10, int i11, @Nullable int[] iArr) {
        int scrollY = getScrollY();
        scrollBy(0, i10);
        int scrollY2 = getScrollY() - scrollY;
        if (iArr != null) {
            iArr[1] = iArr[1] + scrollY2;
        }
        this.f4913y.e(0, scrollY2, 0, i10 - scrollY2, (int[]) null, i11, iArr);
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0057  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x005a  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x0083 A[ADDED_TO_REGION] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean B(int r13, int r14, int r15, int r16, int r17, int r18, int r19, int r20, boolean r21) {
        /*
            r12 = this;
            r0 = r12
            int r1 = r12.getOverScrollMode()
            int r2 = r12.computeHorizontalScrollRange()
            int r3 = r12.computeHorizontalScrollExtent()
            r4 = 0
            r5 = 1
            if (r2 <= r3) goto L_0x0013
            r2 = 1
            goto L_0x0014
        L_0x0013:
            r2 = 0
        L_0x0014:
            int r3 = r12.computeVerticalScrollRange()
            int r6 = r12.computeVerticalScrollExtent()
            if (r3 <= r6) goto L_0x0020
            r3 = 1
            goto L_0x0021
        L_0x0020:
            r3 = 0
        L_0x0021:
            if (r1 == 0) goto L_0x002a
            if (r1 != r5) goto L_0x0028
            if (r2 == 0) goto L_0x0028
            goto L_0x002a
        L_0x0028:
            r2 = 0
            goto L_0x002b
        L_0x002a:
            r2 = 1
        L_0x002b:
            if (r1 == 0) goto L_0x0034
            if (r1 != r5) goto L_0x0032
            if (r3 == 0) goto L_0x0032
            goto L_0x0034
        L_0x0032:
            r1 = 0
            goto L_0x0035
        L_0x0034:
            r1 = 1
        L_0x0035:
            int r3 = r15 + r13
            if (r2 != 0) goto L_0x003b
            r2 = 0
            goto L_0x003d
        L_0x003b:
            r2 = r19
        L_0x003d:
            int r6 = r16 + r14
            if (r1 != 0) goto L_0x0043
            r1 = 0
            goto L_0x0045
        L_0x0043:
            r1 = r20
        L_0x0045:
            int r7 = -r2
            int r2 = r2 + r17
            int r8 = -r1
            int r1 = r1 + r18
            if (r3 <= r2) goto L_0x0050
            r3 = r2
        L_0x004e:
            r2 = 1
            goto L_0x0055
        L_0x0050:
            if (r3 >= r7) goto L_0x0054
            r3 = r7
            goto L_0x004e
        L_0x0054:
            r2 = 0
        L_0x0055:
            if (r6 <= r1) goto L_0x005a
            r6 = r1
        L_0x0058:
            r1 = 1
            goto L_0x005f
        L_0x005a:
            if (r6 >= r8) goto L_0x005e
            r6 = r8
            goto L_0x0058
        L_0x005e:
            r1 = 0
        L_0x005f:
            if (r1 == 0) goto L_0x007e
            boolean r7 = r12.r(r5)
            if (r7 != 0) goto L_0x007e
            android.widget.OverScroller r7 = r0.f4892d
            r8 = 0
            r9 = 0
            r10 = 0
            int r11 = r12.getScrollRange()
            r13 = r7
            r14 = r3
            r15 = r6
            r16 = r8
            r17 = r9
            r18 = r10
            r19 = r11
            r13.springBack(r14, r15, r16, r17, r18, r19)
        L_0x007e:
            r12.onOverScrolled(r3, r6, r2, r1)
            if (r2 != 0) goto L_0x0085
            if (r1 == 0) goto L_0x0086
        L_0x0085:
            r4 = 1
        L_0x0086:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.widget.NestedScrollView.B(int, int, int, int, int, int, int, int, boolean):boolean");
    }

    public boolean C(int i10) {
        boolean z10;
        if (i10 == 130) {
            z10 = true;
        } else {
            z10 = false;
        }
        int height = getHeight();
        if (z10) {
            this.f4891c.top = getScrollY() + height;
            int childCount = getChildCount();
            if (childCount > 0) {
                View childAt = getChildAt(childCount - 1);
                int bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin + getPaddingBottom();
                Rect rect = this.f4891c;
                if (rect.top + height > bottom) {
                    rect.top = bottom - height;
                }
            }
        } else {
            this.f4891c.top = getScrollY() - height;
            Rect rect2 = this.f4891c;
            if (rect2.top < 0) {
                rect2.top = 0;
            }
        }
        Rect rect3 = this.f4891c;
        int i11 = rect3.top;
        int i12 = height + i11;
        rect3.bottom = i12;
        return G(i10, i11, i12);
    }

    public final void K(int i10, int i11) {
        L(i10, i11, f.SDK_ASSET_ILLUSTRATION_PLAID_OVERLAY_ROUTING_NUMBER_SEARCH_VALUE, false);
    }

    /* access modifiers changed from: package-private */
    public void M(int i10, int i11, int i12, boolean z10) {
        L(i10 - getScrollX(), i11 - getScrollY(), i12, z10);
    }

    /* access modifiers changed from: package-private */
    public void N(int i10, int i11, boolean z10) {
        M(i10, i11, f.SDK_ASSET_ILLUSTRATION_PLAID_OVERLAY_ROUTING_NUMBER_SEARCH_VALUE, z10);
    }

    public boolean O(int i10, int i11) {
        return this.f4913y.q(i10, i11);
    }

    public void Q(int i10) {
        this.f4913y.s(i10);
    }

    public void addView(@NonNull View view) {
        if (getChildCount() <= 0) {
            super.addView(view);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    public boolean b(int i10) {
        View findFocus = findFocus();
        if (findFocus == this) {
            findFocus = null;
        }
        View findNextFocus = FocusFinder.getInstance().findNextFocus(this, findFocus, i10);
        int maxScrollAmount = getMaxScrollAmount();
        if (findNextFocus == null || !y(findNextFocus, maxScrollAmount, getHeight())) {
            if (i10 == 33 && getScrollY() < maxScrollAmount) {
                maxScrollAmount = getScrollY();
            } else if (i10 == 130 && getChildCount() > 0) {
                View childAt = getChildAt(0);
                maxScrollAmount = Math.min((childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin) - ((getScrollY() + getHeight()) - getPaddingBottom()), maxScrollAmount);
            }
            if (maxScrollAmount == 0) {
                return false;
            }
            if (i10 != 130) {
                maxScrollAmount = -maxScrollAmount;
            }
            j(maxScrollAmount);
        } else {
            findNextFocus.getDrawingRect(this.f4891c);
            offsetDescendantRectToMyCoords(findNextFocus, this.f4891c);
            j(f(this.f4891c));
            findNextFocus.requestFocus(i10);
        }
        if (findFocus == null || !findFocus.isFocused() || !w(findFocus)) {
            return true;
        }
        int descendantFocusability = getDescendantFocusability();
        setDescendantFocusability(131072);
        requestFocus();
        setDescendantFocusability(descendantFocusability);
        return true;
    }

    public int computeHorizontalScrollExtent() {
        return super.computeHorizontalScrollExtent();
    }

    public int computeHorizontalScrollOffset() {
        return super.computeHorizontalScrollOffset();
    }

    public int computeHorizontalScrollRange() {
        return super.computeHorizontalScrollRange();
    }

    public void computeScroll() {
        if (!this.f4892d.isFinished()) {
            this.f4892d.computeScrollOffset();
            int currY = this.f4892d.getCurrY();
            int g10 = g(currY - this.f4910v);
            this.f4910v = currY;
            int[] iArr = this.f4908t;
            boolean z10 = false;
            iArr[1] = 0;
            h(0, g10, iArr, (int[]) null, 1);
            int i10 = g10 - this.f4908t[1];
            int scrollRange = getScrollRange();
            if (i10 != 0) {
                int scrollY = getScrollY();
                B(0, i10, getScrollX(), scrollY, 0, scrollRange, 0, 0, false);
                int scrollY2 = getScrollY() - scrollY;
                int i11 = i10 - scrollY2;
                int[] iArr2 = this.f4908t;
                iArr2[1] = 0;
                i(0, scrollY2, 0, i11, this.f4907s, 1, iArr2);
                i10 = i11 - this.f4908t[1];
            }
            if (i10 != 0) {
                int overScrollMode = getOverScrollMode();
                if (overScrollMode == 0 || (overScrollMode == 1 && scrollRange > 0)) {
                    z10 = true;
                }
                if (z10) {
                    if (i10 < 0) {
                        if (this.f4893e.isFinished()) {
                            this.f4893e.onAbsorb((int) this.f4892d.getCurrVelocity());
                        }
                    } else if (this.f4894f.isFinished()) {
                        this.f4894f.onAbsorb((int) this.f4892d.getCurrVelocity());
                    }
                }
                a();
            }
            if (!this.f4892d.isFinished()) {
                n0.m0(this);
            } else {
                Q(1);
            }
        }
    }

    public int computeVerticalScrollExtent() {
        return super.computeVerticalScrollExtent();
    }

    public int computeVerticalScrollOffset() {
        return Math.max(0, super.computeVerticalScrollOffset());
    }

    public int computeVerticalScrollRange() {
        int childCount = getChildCount();
        int height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (childCount == 0) {
            return height;
        }
        View childAt = getChildAt(0);
        int bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
        int scrollY = getScrollY();
        int max = Math.max(0, bottom - height);
        if (scrollY < 0) {
            return bottom - scrollY;
        }
        if (scrollY > max) {
            return bottom + (scrollY - max);
        }
        return bottom;
    }

    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || m(keyEvent);
    }

    public boolean dispatchNestedFling(float f10, float f11, boolean z10) {
        return this.f4913y.a(f10, f11, z10);
    }

    public boolean dispatchNestedPreFling(float f10, float f11) {
        return this.f4913y.b(f10, f11);
    }

    public boolean dispatchNestedPreScroll(int i10, int i11, @Nullable int[] iArr, @Nullable int[] iArr2) {
        return h(i10, i11, iArr, iArr2, 0);
    }

    public boolean dispatchNestedScroll(int i10, int i11, int i12, int i13, @Nullable int[] iArr) {
        return this.f4913y.f(i10, i11, i12, i13, iArr);
    }

    public void draw(@NonNull Canvas canvas) {
        int i10;
        super.draw(canvas);
        int scrollY = getScrollY();
        int i11 = 0;
        if (!this.f4893e.isFinished()) {
            int save = canvas.save();
            int width = getWidth();
            int height = getHeight();
            int min = Math.min(0, scrollY);
            if (b.a(this)) {
                width -= getPaddingLeft() + getPaddingRight();
                i10 = getPaddingLeft() + 0;
            } else {
                i10 = 0;
            }
            if (b.a(this)) {
                height -= getPaddingTop() + getPaddingBottom();
                min += getPaddingTop();
            }
            canvas.translate((float) i10, (float) min);
            this.f4893e.setSize(width, height);
            if (this.f4893e.draw(canvas)) {
                n0.m0(this);
            }
            canvas.restoreToCount(save);
        }
        if (!this.f4894f.isFinished()) {
            int save2 = canvas.save();
            int width2 = getWidth();
            int height2 = getHeight();
            int max = Math.max(getScrollRange(), scrollY) + height2;
            if (b.a(this)) {
                width2 -= getPaddingLeft() + getPaddingRight();
                i11 = 0 + getPaddingLeft();
            }
            if (b.a(this)) {
                height2 -= getPaddingTop() + getPaddingBottom();
                max -= getPaddingBottom();
            }
            canvas.translate((float) (i11 - width2), (float) max);
            canvas.rotate(180.0f, (float) width2, 0.0f);
            this.f4894f.setSize(width2, height2);
            if (this.f4894f.draw(canvas)) {
                n0.m0(this);
            }
            canvas.restoreToCount(save2);
        }
    }

    /* access modifiers changed from: protected */
    public int f(Rect rect) {
        int i10;
        int i11;
        int i12;
        if (getChildCount() == 0) {
            return 0;
        }
        int height = getHeight();
        int scrollY = getScrollY();
        int i13 = scrollY + height;
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        if (rect.top > 0) {
            scrollY += verticalFadingEdgeLength;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        if (rect.bottom < childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin) {
            i10 = i13 - verticalFadingEdgeLength;
        } else {
            i10 = i13;
        }
        int i14 = rect.bottom;
        if (i14 > i10 && rect.top > scrollY) {
            if (rect.height() > height) {
                i12 = rect.top - scrollY;
            } else {
                i12 = rect.bottom - i10;
            }
            return Math.min(i12 + 0, (childAt.getBottom() + layoutParams.bottomMargin) - i13);
        } else if (rect.top >= scrollY || i14 >= i10) {
            return 0;
        } else {
            if (rect.height() > height) {
                i11 = 0 - (i10 - rect.bottom);
            } else {
                i11 = 0 - (scrollY - rect.top);
            }
            return Math.max(i11, -getScrollY());
        }
    }

    /* access modifiers changed from: package-private */
    public int g(int i10) {
        int height = getHeight();
        if (i10 > 0 && h.b(this.f4893e) != 0.0f) {
            int round = Math.round((((float) (-height)) / 4.0f) * h.d(this.f4893e, (((float) (-i10)) * 4.0f) / ((float) height), 0.5f));
            if (round != i10) {
                this.f4893e.finish();
            }
            return i10 - round;
        } else if (i10 >= 0 || h.b(this.f4894f) == 0.0f) {
            return i10;
        } else {
            float f10 = (float) height;
            int round2 = Math.round((f10 / 4.0f) * h.d(this.f4894f, (((float) i10) * 4.0f) / f10, 0.5f));
            if (round2 != i10) {
                this.f4894f.finish();
            }
            return i10 - round2;
        }
    }

    /* access modifiers changed from: protected */
    public float getBottomFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        View childAt = getChildAt(0);
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int bottom = ((childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin) - getScrollY()) - (getHeight() - getPaddingBottom());
        if (bottom < verticalFadingEdgeLength) {
            return ((float) bottom) / ((float) verticalFadingEdgeLength);
        }
        return 1.0f;
    }

    public int getMaxScrollAmount() {
        return (int) (((float) getHeight()) * 0.5f);
    }

    public int getNestedScrollAxes() {
        return this.f4912x.a();
    }

    /* access modifiers changed from: package-private */
    public int getScrollRange() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        return Math.max(0, ((childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin) - ((getHeight() - getPaddingTop()) - getPaddingBottom()));
    }

    /* access modifiers changed from: protected */
    public float getTopFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int scrollY = getScrollY();
        if (scrollY < verticalFadingEdgeLength) {
            return ((float) scrollY) / ((float) verticalFadingEdgeLength);
        }
        return 1.0f;
    }

    public boolean h(int i10, int i11, @Nullable int[] iArr, @Nullable int[] iArr2, int i12) {
        return this.f4913y.d(i10, i11, iArr, iArr2, i12);
    }

    public boolean hasNestedScrollingParent() {
        return r(0);
    }

    public void i(int i10, int i11, int i12, int i13, @Nullable int[] iArr, int i14, @NonNull int[] iArr2) {
        this.f4913y.e(i10, i11, i12, i13, iArr, i14, iArr2);
    }

    public boolean isNestedScrollingEnabled() {
        return this.f4913y.m();
    }

    public boolean m(@NonNull KeyEvent keyEvent) {
        this.f4891c.setEmpty();
        int i10 = 130;
        if (!d()) {
            if (!isFocused() || keyEvent.getKeyCode() == 4) {
                return false;
            }
            View findFocus = findFocus();
            if (findFocus == this) {
                findFocus = null;
            }
            View findNextFocus = FocusFinder.getInstance().findNextFocus(this, findFocus, 130);
            if (findNextFocus == null || findNextFocus == this || !findNextFocus.requestFocus(130)) {
                return false;
            }
            return true;
        } else if (keyEvent.getAction() != 0) {
            return false;
        } else {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 19) {
                if (keyCode != 20) {
                    if (keyCode != 62) {
                        return false;
                    }
                    if (keyEvent.isShiftPressed()) {
                        i10 = 33;
                    }
                    C(i10);
                    return false;
                } else if (!keyEvent.isAltPressed()) {
                    return b(130);
                } else {
                    return p(130);
                }
            } else if (!keyEvent.isAltPressed()) {
                return b(33);
            } else {
                return p(33);
            }
        }
    }

    /* access modifiers changed from: protected */
    public void measureChild(@NonNull View view, int i10, int i11) {
        view.measure(ViewGroup.getChildMeasureSpec(i10, getPaddingLeft() + getPaddingRight(), view.getLayoutParams().width), View.MeasureSpec.makeMeasureSpec(0, 0));
    }

    /* access modifiers changed from: protected */
    public void measureChildWithMargins(View view, int i10, int i11, int i12, int i13) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i10, getPaddingLeft() + getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i11, marginLayoutParams.width), View.MeasureSpec.makeMeasureSpec(marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, 0));
    }

    public void o(int i10) {
        if (getChildCount() > 0) {
            this.f4892d.fling(getScrollX(), getScrollY(), 0, i10, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE, 0, 0);
            F(true);
        }
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f4897i = false;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v0, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v2, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v3, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v3, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v4, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v5, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v5, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v8, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v14, resolved type: boolean} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00a0  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00a8 A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean onGenericMotionEvent(@androidx.annotation.NonNull android.view.MotionEvent r9) {
        /*
            r8 = this;
            int r0 = r9.getAction()
            r1 = 0
            r2 = 8
            if (r0 != r2) goto L_0x00a9
            boolean r0 = r8.f4899k
            if (r0 != 0) goto L_0x00a9
            r0 = 2
            boolean r0 = androidx.core.view.b0.a(r9, r0)
            r2 = 0
            if (r0 == 0) goto L_0x001c
            r0 = 9
            float r0 = r9.getAxisValue(r0)
            goto L_0x002c
        L_0x001c:
            r0 = 4194304(0x400000, float:5.877472E-39)
            boolean r0 = androidx.core.view.b0.a(r9, r0)
            if (r0 == 0) goto L_0x002b
            r0 = 26
            float r0 = r9.getAxisValue(r0)
            goto L_0x002c
        L_0x002b:
            r0 = 0
        L_0x002c:
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 == 0) goto L_0x00a9
            float r2 = r8.getVerticalScrollFactorCompat()
            float r0 = r0 * r2
            int r0 = (int) r0
            int r2 = r8.getScrollRange()
            int r3 = r8.getScrollY()
            int r0 = r3 - r0
            r4 = 1056964608(0x3f000000, float:0.5)
            r5 = 8194(0x2002, float:1.1482E-41)
            r6 = 1
            if (r0 >= 0) goto L_0x0070
            boolean r2 = r8.c()
            if (r2 == 0) goto L_0x0056
            boolean r9 = androidx.core.view.b0.a(r9, r5)
            if (r9 != 0) goto L_0x0056
            r9 = 1
            goto L_0x0057
        L_0x0056:
            r9 = 0
        L_0x0057:
            if (r9 == 0) goto L_0x009d
            android.widget.EdgeEffect r9 = r8.f4893e
            float r0 = (float) r0
            float r0 = -r0
            int r2 = r8.getHeight()
            float r2 = (float) r2
            float r0 = r0 / r2
            androidx.core.widget.h.d(r9, r0, r4)
            android.widget.EdgeEffect r9 = r8.f4893e
            r9.onRelease()
            r8.invalidate()
            r9 = 1
            goto L_0x009e
        L_0x0070:
            if (r0 <= r2) goto L_0x009c
            boolean r7 = r8.c()
            if (r7 == 0) goto L_0x0080
            boolean r9 = androidx.core.view.b0.a(r9, r5)
            if (r9 != 0) goto L_0x0080
            r9 = 1
            goto L_0x0081
        L_0x0080:
            r9 = 0
        L_0x0081:
            if (r9 == 0) goto L_0x0099
            android.widget.EdgeEffect r9 = r8.f4894f
            int r0 = r0 - r2
            float r0 = (float) r0
            int r1 = r8.getHeight()
            float r1 = (float) r1
            float r0 = r0 / r1
            androidx.core.widget.h.d(r9, r0, r4)
            android.widget.EdgeEffect r9 = r8.f4894f
            r9.onRelease()
            r8.invalidate()
            r1 = 1
        L_0x0099:
            r9 = r1
            r1 = r2
            goto L_0x009e
        L_0x009c:
            r1 = r0
        L_0x009d:
            r9 = 0
        L_0x009e:
            if (r1 == r3) goto L_0x00a8
            int r9 = r8.getScrollX()
            super.scrollTo(r9, r1)
            return r6
        L_0x00a8:
            return r9
        L_0x00a9:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.widget.NestedScrollView.onGenericMotionEvent(android.view.MotionEvent):boolean");
    }

    public boolean onInterceptTouchEvent(@NonNull MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        boolean z10 = true;
        if (action == 2 && this.f4899k) {
            return true;
        }
        int i10 = action & 255;
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 == 2) {
                    int i11 = this.f4906r;
                    if (i11 != -1) {
                        int findPointerIndex = motionEvent.findPointerIndex(i11);
                        if (findPointerIndex == -1) {
                            Log.e("NestedScrollView", "Invalid pointerId=" + i11 + " in onInterceptTouchEvent");
                        } else {
                            int y10 = (int) motionEvent.getY(findPointerIndex);
                            if (Math.abs(y10 - this.f4895g) > this.f4903o && (2 & getNestedScrollAxes()) == 0) {
                                this.f4899k = true;
                                this.f4895g = y10;
                                v();
                                this.f4900l.addMovement(motionEvent);
                                this.f4909u = 0;
                                ViewParent parent = getParent();
                                if (parent != null) {
                                    parent.requestDisallowInterceptTouchEvent(true);
                                }
                            }
                        }
                    }
                } else if (i10 != 3) {
                    if (i10 == 6) {
                        A(motionEvent);
                    }
                }
            }
            this.f4899k = false;
            this.f4906r = -1;
            D();
            if (this.f4892d.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                n0.m0(this);
            }
            Q(0);
        } else {
            int y11 = (int) motionEvent.getY();
            if (!s((int) motionEvent.getX(), y11)) {
                if (!P(motionEvent) && this.f4892d.isFinished()) {
                    z10 = false;
                }
                this.f4899k = z10;
                D();
            } else {
                this.f4895g = y11;
                this.f4906r = motionEvent.getPointerId(0);
                t();
                this.f4900l.addMovement(motionEvent);
                this.f4892d.computeScrollOffset();
                if (!P(motionEvent) && this.f4892d.isFinished()) {
                    z10 = false;
                }
                this.f4899k = z10;
                O(2, 0);
            }
        }
        return this.f4899k;
    }

    /* access modifiers changed from: protected */
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        int i14 = 0;
        this.f4896h = false;
        View view = this.f4898j;
        if (view != null && x(view, this)) {
            H(this.f4898j);
        }
        this.f4898j = null;
        if (!this.f4897i) {
            if (this.f4911w != null) {
                scrollTo(getScrollX(), this.f4911w.f4915a);
                this.f4911w = null;
            }
            if (getChildCount() > 0) {
                View childAt = getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                i14 = childAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            }
            int paddingTop = ((i13 - i11) - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            int e10 = e(scrollY, paddingTop, i14);
            if (e10 != scrollY) {
                scrollTo(getScrollX(), e10);
            }
        }
        scrollTo(getScrollX(), getScrollY());
        this.f4897i = true;
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (this.f4901m && View.MeasureSpec.getMode(i11) != 0 && getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int measuredHeight2 = (((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom()) - layoutParams.topMargin) - layoutParams.bottomMargin;
            if (measuredHeight < measuredHeight2) {
                childAt.measure(ViewGroup.getChildMeasureSpec(i10, getPaddingLeft() + getPaddingRight() + layoutParams.leftMargin + layoutParams.rightMargin, layoutParams.width), View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824));
            }
        }
    }

    public boolean onNestedFling(@NonNull View view, float f10, float f11, boolean z10) {
        if (z10) {
            return false;
        }
        dispatchNestedFling(0.0f, f11, true);
        o((int) f11);
        return true;
    }

    public boolean onNestedPreFling(@NonNull View view, float f10, float f11) {
        return dispatchNestedPreFling(f10, f11);
    }

    public void onNestedPreScroll(@NonNull View view, int i10, int i11, @NonNull int[] iArr, int i12) {
        h(i10, i11, iArr, (int[]) null, i12);
    }

    public void onNestedScroll(@NonNull View view, int i10, int i11, int i12, int i13, int i14, @NonNull int[] iArr) {
        z(i13, i14, iArr);
    }

    public void onNestedScrollAccepted(@NonNull View view, @NonNull View view2, int i10, int i11) {
        this.f4912x.c(view, view2, i10, i11);
        O(2, i11);
    }

    /* access modifiers changed from: protected */
    public void onOverScrolled(int i10, int i11, boolean z10, boolean z11) {
        super.scrollTo(i10, i11);
    }

    /* access modifiers changed from: protected */
    public boolean onRequestFocusInDescendants(int i10, Rect rect) {
        View view;
        if (i10 == 2) {
            i10 = 130;
        } else if (i10 == 1) {
            i10 = 33;
        }
        if (rect == null) {
            view = FocusFinder.getInstance().findNextFocus(this, (View) null, i10);
        } else {
            view = FocusFinder.getInstance().findNextFocusFromRect(this, rect, i10);
        }
        if (view != null && !w(view)) {
            return view.requestFocus(i10, rect);
        }
        return false;
    }

    /* access modifiers changed from: protected */
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof d)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        d dVar = (d) parcelable;
        super.onRestoreInstanceState(dVar.getSuperState());
        this.f4911w = dVar;
        requestLayout();
    }

    /* access modifiers changed from: protected */
    @NonNull
    public Parcelable onSaveInstanceState() {
        d dVar = new d(super.onSaveInstanceState());
        dVar.f4915a = getScrollY();
        return dVar;
    }

    /* access modifiers changed from: protected */
    public void onScrollChanged(int i10, int i11, int i12, int i13) {
        super.onScrollChanged(i10, i11, i12, i13);
        c cVar = this.A;
        if (cVar != null) {
            cVar.a(this, i10, i11, i12, i13);
        }
    }

    /* access modifiers changed from: protected */
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        View findFocus = findFocus();
        if (findFocus != null && this != findFocus && y(findFocus, 0, i13)) {
            findFocus.getDrawingRect(this.f4891c);
            offsetDescendantRectToMyCoords(findFocus, this.f4891c);
            j(f(this.f4891c));
        }
    }

    public boolean onStartNestedScroll(@NonNull View view, @NonNull View view2, int i10) {
        return onStartNestedScroll(view, view2, i10, 0);
    }

    public boolean onStartNestedScroll(@NonNull View view, @NonNull View view2, int i10, int i11) {
        return (i10 & 2) != 0;
    }

    public void onStopNestedScroll(@NonNull View view, int i10) {
        this.f4912x.e(view, i10);
        Q(i10);
    }

    /* JADX WARNING: Removed duplicated region for block: B:74:0x01d6  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean onTouchEvent(@androidx.annotation.NonNull android.view.MotionEvent r24) {
        /*
            r23 = this;
            r10 = r23
            r11 = r24
            r23.v()
            int r0 = r24.getActionMasked()
            r12 = 0
            if (r0 != 0) goto L_0x0010
            r10.f4909u = r12
        L_0x0010:
            android.view.MotionEvent r13 = android.view.MotionEvent.obtain(r24)
            int r1 = r10.f4909u
            float r1 = (float) r1
            r2 = 0
            r13.offsetLocation(r2, r1)
            r1 = 2
            r14 = 1
            if (r0 == 0) goto L_0x022e
            r3 = -1
            if (r0 == r14) goto L_0x01dd
            if (r0 == r1) goto L_0x0082
            r1 = 3
            if (r0 == r1) goto L_0x0054
            r1 = 5
            if (r0 == r1) goto L_0x0041
            r1 = 6
            if (r0 == r1) goto L_0x002f
            goto L_0x025d
        L_0x002f:
            r23.A(r24)
            int r0 = r10.f4906r
            int r0 = r11.findPointerIndex(r0)
            float r0 = r11.getY(r0)
            int r0 = (int) r0
            r10.f4895g = r0
            goto L_0x025d
        L_0x0041:
            int r0 = r24.getActionIndex()
            float r1 = r11.getY(r0)
            int r1 = (int) r1
            r10.f4895g = r1
            int r0 = r11.getPointerId(r0)
            r10.f4906r = r0
            goto L_0x025d
        L_0x0054:
            boolean r0 = r10.f4899k
            if (r0 == 0) goto L_0x007b
            int r0 = r23.getChildCount()
            if (r0 <= 0) goto L_0x007b
            android.widget.OverScroller r15 = r10.f4892d
            int r16 = r23.getScrollX()
            int r17 = r23.getScrollY()
            r18 = 0
            r19 = 0
            r20 = 0
            int r21 = r23.getScrollRange()
            boolean r0 = r15.springBack(r16, r17, r18, r19, r20, r21)
            if (r0 == 0) goto L_0x007b
            androidx.core.view.n0.m0(r23)
        L_0x007b:
            r10.f4906r = r3
            r23.l()
            goto L_0x025d
        L_0x0082:
            int r0 = r10.f4906r
            int r15 = r11.findPointerIndex(r0)
            if (r15 != r3) goto L_0x00a9
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Invalid pointerId="
            r0.append(r1)
            int r1 = r10.f4906r
            r0.append(r1)
            java.lang.String r1 = " in onTouchEvent"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "NestedScrollView"
            android.util.Log.e(r1, r0)
            goto L_0x025d
        L_0x00a9:
            float r0 = r11.getY(r15)
            int r6 = (int) r0
            int r0 = r10.f4895g
            int r0 = r0 - r6
            float r1 = r11.getX(r15)
            int r1 = r10.E(r0, r1)
            int r0 = r0 - r1
            boolean r1 = r10.f4899k
            if (r1 != 0) goto L_0x00da
            int r1 = java.lang.Math.abs(r0)
            int r2 = r10.f4903o
            if (r1 <= r2) goto L_0x00da
            android.view.ViewParent r1 = r23.getParent()
            if (r1 == 0) goto L_0x00cf
            r1.requestDisallowInterceptTouchEvent(r14)
        L_0x00cf:
            r10.f4899k = r14
            if (r0 <= 0) goto L_0x00d7
            int r1 = r10.f4903o
            int r0 = r0 - r1
            goto L_0x00da
        L_0x00d7:
            int r1 = r10.f4903o
            int r0 = r0 + r1
        L_0x00da:
            r7 = r0
            boolean r0 = r10.f4899k
            if (r0 == 0) goto L_0x025d
            r1 = 0
            int[] r3 = r10.f4908t
            int[] r4 = r10.f4907s
            r5 = 0
            r0 = r23
            r2 = r7
            boolean r0 = r0.h(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x00fc
            int[] r0 = r10.f4908t
            r0 = r0[r14]
            int r7 = r7 - r0
            int r0 = r10.f4909u
            int[] r1 = r10.f4907s
            r1 = r1[r14]
            int r0 = r0 + r1
            r10.f4909u = r0
        L_0x00fc:
            r16 = r7
            int[] r0 = r10.f4907s
            r0 = r0[r14]
            int r6 = r6 - r0
            r10.f4895g = r6
            int r17 = r23.getScrollY()
            int r9 = r23.getScrollRange()
            int r0 = r23.getOverScrollMode()
            if (r0 == 0) goto L_0x011b
            if (r0 != r14) goto L_0x0118
            if (r9 <= 0) goto L_0x0118
            goto L_0x011b
        L_0x0118:
            r18 = 0
            goto L_0x011d
        L_0x011b:
            r18 = 1
        L_0x011d:
            r1 = 0
            r3 = 0
            int r4 = r23.getScrollY()
            r5 = 0
            r7 = 0
            r8 = 0
            r19 = 1
            r0 = r23
            r2 = r16
            r6 = r9
            r22 = r9
            r9 = r19
            boolean r0 = r0.B(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            if (r0 == 0) goto L_0x013f
            boolean r0 = r10.r(r12)
            if (r0 != 0) goto L_0x013f
            r8 = 1
            goto L_0x0140
        L_0x013f:
            r8 = 0
        L_0x0140:
            int r0 = r23.getScrollY()
            int r2 = r0 - r17
            int r4 = r16 - r2
            int[] r7 = r10.f4908t
            r7[r14] = r12
            r1 = 0
            r3 = 0
            int[] r5 = r10.f4907s
            r6 = 0
            r0 = r23
            r0.i(r1, r2, r3, r4, r5, r6, r7)
            int r0 = r10.f4895g
            int[] r1 = r10.f4907s
            r1 = r1[r14]
            int r0 = r0 - r1
            r10.f4895g = r0
            int r0 = r10.f4909u
            int r0 = r0 + r1
            r10.f4909u = r0
            if (r18 == 0) goto L_0x01d3
            int[] r0 = r10.f4908t
            r0 = r0[r14]
            int r0 = r16 - r0
            int r1 = r17 + r0
            if (r1 >= 0) goto L_0x0195
            android.widget.EdgeEffect r1 = r10.f4893e
            int r0 = -r0
            float r0 = (float) r0
            int r2 = r23.getHeight()
            float r2 = (float) r2
            float r0 = r0 / r2
            float r2 = r11.getX(r15)
            int r3 = r23.getWidth()
            float r3 = (float) r3
            float r2 = r2 / r3
            androidx.core.widget.h.d(r1, r0, r2)
            android.widget.EdgeEffect r0 = r10.f4894f
            boolean r0 = r0.isFinished()
            if (r0 != 0) goto L_0x01bf
            android.widget.EdgeEffect r0 = r10.f4894f
            r0.onRelease()
            goto L_0x01bf
        L_0x0195:
            r2 = r22
            if (r1 <= r2) goto L_0x01bf
            android.widget.EdgeEffect r1 = r10.f4894f
            float r0 = (float) r0
            int r2 = r23.getHeight()
            float r2 = (float) r2
            float r0 = r0 / r2
            r2 = 1065353216(0x3f800000, float:1.0)
            float r3 = r11.getX(r15)
            int r4 = r23.getWidth()
            float r4 = (float) r4
            float r3 = r3 / r4
            float r2 = r2 - r3
            androidx.core.widget.h.d(r1, r0, r2)
            android.widget.EdgeEffect r0 = r10.f4893e
            boolean r0 = r0.isFinished()
            if (r0 != 0) goto L_0x01bf
            android.widget.EdgeEffect r0 = r10.f4893e
            r0.onRelease()
        L_0x01bf:
            android.widget.EdgeEffect r0 = r10.f4893e
            boolean r0 = r0.isFinished()
            if (r0 == 0) goto L_0x01cf
            android.widget.EdgeEffect r0 = r10.f4894f
            boolean r0 = r0.isFinished()
            if (r0 != 0) goto L_0x01d3
        L_0x01cf:
            androidx.core.view.n0.m0(r23)
            goto L_0x01d4
        L_0x01d3:
            r12 = r8
        L_0x01d4:
            if (r12 == 0) goto L_0x025d
            android.view.VelocityTracker r0 = r10.f4900l
            r0.clear()
            goto L_0x025d
        L_0x01dd:
            android.view.VelocityTracker r0 = r10.f4900l
            r1 = 1000(0x3e8, float:1.401E-42)
            int r4 = r10.f4905q
            float r4 = (float) r4
            r0.computeCurrentVelocity(r1, r4)
            int r1 = r10.f4906r
            float r0 = r0.getYVelocity(r1)
            int r0 = (int) r0
            int r1 = java.lang.Math.abs(r0)
            int r4 = r10.f4904p
            if (r1 < r4) goto L_0x020b
            boolean r1 = r10.k(r0)
            if (r1 != 0) goto L_0x0228
            int r0 = -r0
            float r1 = (float) r0
            boolean r4 = r10.dispatchNestedPreFling(r2, r1)
            if (r4 != 0) goto L_0x0228
            r10.dispatchNestedFling(r2, r1, r14)
            r10.o(r0)
            goto L_0x0228
        L_0x020b:
            android.widget.OverScroller r15 = r10.f4892d
            int r16 = r23.getScrollX()
            int r17 = r23.getScrollY()
            r18 = 0
            r19 = 0
            r20 = 0
            int r21 = r23.getScrollRange()
            boolean r0 = r15.springBack(r16, r17, r18, r19, r20, r21)
            if (r0 == 0) goto L_0x0228
            androidx.core.view.n0.m0(r23)
        L_0x0228:
            r10.f4906r = r3
            r23.l()
            goto L_0x025d
        L_0x022e:
            int r0 = r23.getChildCount()
            if (r0 != 0) goto L_0x0235
            return r12
        L_0x0235:
            boolean r0 = r10.f4899k
            if (r0 == 0) goto L_0x0242
            android.view.ViewParent r0 = r23.getParent()
            if (r0 == 0) goto L_0x0242
            r0.requestDisallowInterceptTouchEvent(r14)
        L_0x0242:
            android.widget.OverScroller r0 = r10.f4892d
            boolean r0 = r0.isFinished()
            if (r0 != 0) goto L_0x024d
            r23.a()
        L_0x024d:
            float r0 = r24.getY()
            int r0 = (int) r0
            r10.f4895g = r0
            int r0 = r11.getPointerId(r12)
            r10.f4906r = r0
            r10.O(r1, r12)
        L_0x025d:
            android.view.VelocityTracker r0 = r10.f4900l
            if (r0 == 0) goto L_0x0264
            r0.addMovement(r13)
        L_0x0264:
            r13.recycle()
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.widget.NestedScrollView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public boolean p(int i10) {
        boolean z10;
        int childCount;
        if (i10 == 130) {
            z10 = true;
        } else {
            z10 = false;
        }
        int height = getHeight();
        Rect rect = this.f4891c;
        rect.top = 0;
        rect.bottom = height;
        if (z10 && (childCount = getChildCount()) > 0) {
            View childAt = getChildAt(childCount - 1);
            this.f4891c.bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin + getPaddingBottom();
            Rect rect2 = this.f4891c;
            rect2.top = rect2.bottom - height;
        }
        Rect rect3 = this.f4891c;
        return G(i10, rect3.top, rect3.bottom);
    }

    public boolean r(int i10) {
        return this.f4913y.l(i10);
    }

    public void requestChildFocus(View view, View view2) {
        if (!this.f4896h) {
            H(view2);
        } else {
            this.f4898j = view2;
        }
        super.requestChildFocus(view, view2);
    }

    public boolean requestChildRectangleOnScreen(@NonNull View view, Rect rect, boolean z10) {
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        return I(rect, z10);
    }

    public void requestDisallowInterceptTouchEvent(boolean z10) {
        if (z10) {
            D();
        }
        super.requestDisallowInterceptTouchEvent(z10);
    }

    public void requestLayout() {
        this.f4896h = true;
        super.requestLayout();
    }

    public void scrollTo(int i10, int i11) {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int e10 = e(i10, (getWidth() - getPaddingLeft()) - getPaddingRight(), childAt.getWidth() + layoutParams.leftMargin + layoutParams.rightMargin);
            int e11 = e(i11, (getHeight() - getPaddingTop()) - getPaddingBottom(), childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin);
            if (e10 != getScrollX() || e11 != getScrollY()) {
                super.scrollTo(e10, e11);
            }
        }
    }

    public void setFillViewport(boolean z10) {
        if (z10 != this.f4901m) {
            this.f4901m = z10;
            requestLayout();
        }
    }

    public void setNestedScrollingEnabled(boolean z10) {
        this.f4913y.n(z10);
    }

    public void setOnScrollChangeListener(@Nullable c cVar) {
        this.A = cVar;
    }

    public void setSmoothScrollingEnabled(boolean z10) {
        this.f4902n = z10;
    }

    public boolean shouldDelayChildPressedState() {
        return true;
    }

    public boolean startNestedScroll(int i10) {
        return O(i10, 0);
    }

    public void stopNestedScroll() {
        Q(0);
    }

    public NestedScrollView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, t1.a.f14959c);
    }

    public void onNestedPreScroll(@NonNull View view, int i10, int i11, @NonNull int[] iArr) {
        onNestedPreScroll(view, i10, i11, iArr, 0);
    }

    public void onNestedScroll(@NonNull View view, int i10, int i11, int i12, int i13, int i14) {
        z(i13, i14, (int[]) null);
    }

    public NestedScrollView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f4891c = new Rect();
        this.f4896h = true;
        this.f4897i = false;
        this.f4898j = null;
        this.f4899k = false;
        this.f4902n = true;
        this.f4906r = -1;
        this.f4907s = new int[2];
        this.f4908t = new int[2];
        this.f4893e = h.a(context, attributeSet);
        this.f4894f = h.a(context, attributeSet);
        this.f4889a = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        u();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, D, i10, 0);
        setFillViewport(obtainStyledAttributes.getBoolean(0, false));
        obtainStyledAttributes.recycle();
        this.f4912x = new g0(this);
        this.f4913y = new d0(this);
        setNestedScrollingEnabled(true);
        n0.v0(this, C);
    }

    public void onNestedScroll(@NonNull View view, int i10, int i11, int i12, int i13) {
        z(i13, 0, (int[]) null);
    }

    public void onNestedScrollAccepted(@NonNull View view, @NonNull View view2, int i10) {
        onNestedScrollAccepted(view, view2, i10, 0);
    }

    public void onStopNestedScroll(@NonNull View view) {
        onStopNestedScroll(view, 0);
    }

    public void addView(View view, int i10) {
        if (getChildCount() <= 0) {
            super.addView(view, i10);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, i10, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }
}
