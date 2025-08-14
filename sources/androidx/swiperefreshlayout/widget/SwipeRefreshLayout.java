package androidx.swiperefreshlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Transformation;
import android.widget.ListView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.c0;
import androidx.core.view.d0;
import androidx.core.view.g0;
import androidx.core.view.n0;
import androidx.core.widget.m;

public class SwipeRefreshLayout extends ViewGroup implements c0 {
    private static final String R = SwipeRefreshLayout.class.getSimpleName();
    private static final int[] S = {16842766};
    int A;
    b B;
    private Animation C;
    private Animation D;
    private Animation E;
    private Animation F;
    private Animation G;
    boolean H;
    private int I;
    boolean K;
    private i L;
    private Animation.AnimationListener O = new a();
    private final Animation P = new f();
    private final Animation Q = new g();

    /* renamed from: a  reason: collision with root package name */
    private View f6823a;

    /* renamed from: b  reason: collision with root package name */
    j f6824b;

    /* renamed from: c  reason: collision with root package name */
    boolean f6825c = false;

    /* renamed from: d  reason: collision with root package name */
    private int f6826d;

    /* renamed from: e  reason: collision with root package name */
    private float f6827e = -1.0f;

    /* renamed from: f  reason: collision with root package name */
    private float f6828f;

    /* renamed from: g  reason: collision with root package name */
    private final g0 f6829g;

    /* renamed from: h  reason: collision with root package name */
    private final d0 f6830h;

    /* renamed from: i  reason: collision with root package name */
    private final int[] f6831i = new int[2];

    /* renamed from: j  reason: collision with root package name */
    private final int[] f6832j = new int[2];

    /* renamed from: k  reason: collision with root package name */
    private boolean f6833k;

    /* renamed from: l  reason: collision with root package name */
    private int f6834l;

    /* renamed from: m  reason: collision with root package name */
    int f6835m;

    /* renamed from: n  reason: collision with root package name */
    private float f6836n;

    /* renamed from: o  reason: collision with root package name */
    private float f6837o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f6838p;

    /* renamed from: q  reason: collision with root package name */
    private int f6839q = -1;

    /* renamed from: r  reason: collision with root package name */
    boolean f6840r;

    /* renamed from: s  reason: collision with root package name */
    private boolean f6841s;

    /* renamed from: t  reason: collision with root package name */
    private final DecelerateInterpolator f6842t;

    /* renamed from: u  reason: collision with root package name */
    a f6843u;

    /* renamed from: v  reason: collision with root package name */
    private int f6844v = -1;

    /* renamed from: w  reason: collision with root package name */
    protected int f6845w;

    /* renamed from: x  reason: collision with root package name */
    float f6846x;

    /* renamed from: y  reason: collision with root package name */
    protected int f6847y;

    /* renamed from: z  reason: collision with root package name */
    int f6848z;

    class a implements Animation.AnimationListener {
        a() {
        }

        public void onAnimationEnd(Animation animation) {
            j jVar;
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            if (swipeRefreshLayout.f6825c) {
                swipeRefreshLayout.B.setAlpha(255);
                SwipeRefreshLayout.this.B.start();
                SwipeRefreshLayout swipeRefreshLayout2 = SwipeRefreshLayout.this;
                if (swipeRefreshLayout2.H && (jVar = swipeRefreshLayout2.f6824b) != null) {
                    jVar.a();
                }
                SwipeRefreshLayout swipeRefreshLayout3 = SwipeRefreshLayout.this;
                swipeRefreshLayout3.f6835m = swipeRefreshLayout3.f6843u.getTop();
                return;
            }
            swipeRefreshLayout.k();
        }

        public void onAnimationRepeat(Animation animation) {
        }

        public void onAnimationStart(Animation animation) {
        }
    }

    class b extends Animation {
        b() {
        }

        public void applyTransformation(float f10, Transformation transformation) {
            SwipeRefreshLayout.this.setAnimationProgress(f10);
        }
    }

    class c extends Animation {
        c() {
        }

        public void applyTransformation(float f10, Transformation transformation) {
            SwipeRefreshLayout.this.setAnimationProgress(1.0f - f10);
        }
    }

    class d extends Animation {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f6852a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f6853b;

        d(int i10, int i11) {
            this.f6852a = i10;
            this.f6853b = i11;
        }

        public void applyTransformation(float f10, Transformation transformation) {
            b bVar = SwipeRefreshLayout.this.B;
            int i10 = this.f6852a;
            bVar.setAlpha((int) (((float) i10) + (((float) (this.f6853b - i10)) * f10)));
        }
    }

    class e implements Animation.AnimationListener {
        e() {
        }

        public void onAnimationEnd(Animation animation) {
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            if (!swipeRefreshLayout.f6840r) {
                swipeRefreshLayout.q((Animation.AnimationListener) null);
            }
        }

        public void onAnimationRepeat(Animation animation) {
        }

        public void onAnimationStart(Animation animation) {
        }
    }

    class f extends Animation {
        f() {
        }

        public void applyTransformation(float f10, Transformation transformation) {
            int i10;
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            if (!swipeRefreshLayout.K) {
                i10 = swipeRefreshLayout.f6848z - Math.abs(swipeRefreshLayout.f6847y);
            } else {
                i10 = swipeRefreshLayout.f6848z;
            }
            SwipeRefreshLayout swipeRefreshLayout2 = SwipeRefreshLayout.this;
            int i11 = swipeRefreshLayout2.f6845w;
            SwipeRefreshLayout.this.setTargetOffsetTopAndBottom((i11 + ((int) (((float) (i10 - i11)) * f10))) - swipeRefreshLayout2.f6843u.getTop());
            SwipeRefreshLayout.this.B.e(1.0f - f10);
        }
    }

    class g extends Animation {
        g() {
        }

        public void applyTransformation(float f10, Transformation transformation) {
            SwipeRefreshLayout.this.i(f10);
        }
    }

    class h extends Animation {
        h() {
        }

        public void applyTransformation(float f10, Transformation transformation) {
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            float f11 = swipeRefreshLayout.f6846x;
            swipeRefreshLayout.setAnimationProgress(f11 + ((-f11) * f10));
            SwipeRefreshLayout.this.i(f10);
        }
    }

    public interface i {
        boolean a(@NonNull SwipeRefreshLayout swipeRefreshLayout, @Nullable View view);
    }

    public interface j {
        void a();
    }

    public SwipeRefreshLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f6826d = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f6834l = getResources().getInteger(17694721);
        setWillNotDraw(false);
        this.f6842t = new DecelerateInterpolator(2.0f);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.I = (int) (displayMetrics.density * 40.0f);
        d();
        setChildrenDrawingOrderEnabled(true);
        int i10 = (int) (displayMetrics.density * 64.0f);
        this.f6848z = i10;
        this.f6827e = (float) i10;
        this.f6829g = new g0(this);
        this.f6830h = new d0(this);
        setNestedScrollingEnabled(true);
        int i11 = -this.I;
        this.f6835m = i11;
        this.f6847y = i11;
        i(1.0f);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, S);
        setEnabled(obtainStyledAttributes.getBoolean(0, true));
        obtainStyledAttributes.recycle();
    }

    private void a(int i10, Animation.AnimationListener animationListener) {
        this.f6845w = i10;
        this.P.reset();
        this.P.setDuration(200);
        this.P.setInterpolator(this.f6842t);
        if (animationListener != null) {
            this.f6843u.b(animationListener);
        }
        this.f6843u.clearAnimation();
        this.f6843u.startAnimation(this.P);
    }

    private void b(int i10, Animation.AnimationListener animationListener) {
        if (this.f6840r) {
            r(i10, animationListener);
            return;
        }
        this.f6845w = i10;
        this.Q.reset();
        this.Q.setDuration(200);
        this.Q.setInterpolator(this.f6842t);
        if (animationListener != null) {
            this.f6843u.b(animationListener);
        }
        this.f6843u.clearAnimation();
        this.f6843u.startAnimation(this.Q);
    }

    private void d() {
        this.f6843u = new a(getContext(), -328966);
        b bVar = new b(getContext());
        this.B = bVar;
        bVar.l(1);
        this.f6843u.setImageDrawable(this.B);
        this.f6843u.setVisibility(8);
        addView(this.f6843u);
    }

    private void e() {
        if (this.f6823a == null) {
            for (int i10 = 0; i10 < getChildCount(); i10++) {
                View childAt = getChildAt(i10);
                if (!childAt.equals(this.f6843u)) {
                    this.f6823a = childAt;
                    return;
                }
            }
        }
    }

    private void f(float f10) {
        if (f10 > this.f6827e) {
            l(true, true);
            return;
        }
        this.f6825c = false;
        this.B.j(0.0f, 0.0f);
        e eVar = null;
        if (!this.f6840r) {
            eVar = new e();
        }
        b(this.f6835m, eVar);
        this.B.d(false);
    }

    private boolean g(Animation animation) {
        return animation != null && animation.hasStarted() && !animation.hasEnded();
    }

    private void h(float f10) {
        this.B.d(true);
        float min = Math.min(1.0f, Math.abs(f10 / this.f6827e));
        float max = (((float) Math.max(((double) min) - 0.4d, 0.0d)) * 5.0f) / 3.0f;
        float abs = Math.abs(f10) - this.f6827e;
        int i10 = this.A;
        if (i10 <= 0) {
            if (this.K) {
                i10 = this.f6848z - this.f6847y;
            } else {
                i10 = this.f6848z;
            }
        }
        float f11 = (float) i10;
        double max2 = (double) (Math.max(0.0f, Math.min(abs, f11 * 2.0f) / f11) / 4.0f);
        float pow = ((float) (max2 - Math.pow(max2, 2.0d))) * 2.0f;
        int i11 = this.f6847y + ((int) ((f11 * min) + (f11 * pow * 2.0f)));
        if (this.f6843u.getVisibility() != 0) {
            this.f6843u.setVisibility(0);
        }
        if (!this.f6840r) {
            this.f6843u.setScaleX(1.0f);
            this.f6843u.setScaleY(1.0f);
        }
        if (this.f6840r) {
            setAnimationProgress(Math.min(1.0f, f10 / this.f6827e));
        }
        if (f10 < this.f6827e) {
            if (this.B.getAlpha() > 76 && !g(this.E)) {
                p();
            }
        } else if (this.B.getAlpha() < 255 && !g(this.F)) {
            o();
        }
        this.B.j(0.0f, Math.min(0.8f, max * 0.8f));
        this.B.e(Math.min(1.0f, max));
        this.B.g((((max * 0.4f) - 16.0f) + (pow * 2.0f)) * 0.5f);
        setTargetOffsetTopAndBottom(i11 - this.f6835m);
    }

    private void j(MotionEvent motionEvent) {
        int i10;
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f6839q) {
            if (actionIndex == 0) {
                i10 = 1;
            } else {
                i10 = 0;
            }
            this.f6839q = motionEvent.getPointerId(i10);
        }
    }

    private void l(boolean z10, boolean z11) {
        if (this.f6825c != z10) {
            this.H = z11;
            e();
            this.f6825c = z10;
            if (z10) {
                a(this.f6835m, this.O);
            } else {
                q(this.O);
            }
        }
    }

    private Animation m(int i10, int i11) {
        d dVar = new d(i10, i11);
        dVar.setDuration(300);
        this.f6843u.b((Animation.AnimationListener) null);
        this.f6843u.clearAnimation();
        this.f6843u.startAnimation(dVar);
        return dVar;
    }

    private void n(float f10) {
        float f11 = this.f6837o;
        int i10 = this.f6826d;
        if (f10 - f11 > ((float) i10) && !this.f6838p) {
            this.f6836n = f11 + ((float) i10);
            this.f6838p = true;
            this.B.setAlpha(76);
        }
    }

    private void o() {
        this.F = m(this.B.getAlpha(), 255);
    }

    private void p() {
        this.E = m(this.B.getAlpha(), 76);
    }

    private void r(int i10, Animation.AnimationListener animationListener) {
        this.f6845w = i10;
        this.f6846x = this.f6843u.getScaleX();
        h hVar = new h();
        this.G = hVar;
        hVar.setDuration(150);
        if (animationListener != null) {
            this.f6843u.b(animationListener);
        }
        this.f6843u.clearAnimation();
        this.f6843u.startAnimation(this.G);
    }

    private void s(Animation.AnimationListener animationListener) {
        this.f6843u.setVisibility(0);
        this.B.setAlpha(255);
        b bVar = new b();
        this.C = bVar;
        bVar.setDuration((long) this.f6834l);
        if (animationListener != null) {
            this.f6843u.b(animationListener);
        }
        this.f6843u.clearAnimation();
        this.f6843u.startAnimation(this.C);
    }

    private void setColorViewAlpha(int i10) {
        this.f6843u.getBackground().setAlpha(i10);
        this.B.setAlpha(i10);
    }

    public boolean c() {
        i iVar = this.L;
        if (iVar != null) {
            return iVar.a(this, this.f6823a);
        }
        View view = this.f6823a;
        if (view instanceof ListView) {
            return m.a((ListView) view, -1);
        }
        return view.canScrollVertically(-1);
    }

    public boolean dispatchNestedFling(float f10, float f11, boolean z10) {
        return this.f6830h.a(f10, f11, z10);
    }

    public boolean dispatchNestedPreFling(float f10, float f11) {
        return this.f6830h.b(f10, f11);
    }

    public boolean dispatchNestedPreScroll(int i10, int i11, int[] iArr, int[] iArr2) {
        return this.f6830h.c(i10, i11, iArr, iArr2);
    }

    public boolean dispatchNestedScroll(int i10, int i11, int i12, int i13, int[] iArr) {
        return this.f6830h.f(i10, i11, i12, i13, iArr);
    }

    /* access modifiers changed from: protected */
    public int getChildDrawingOrder(int i10, int i11) {
        int i12 = this.f6844v;
        return i12 < 0 ? i11 : i11 == i10 + -1 ? i12 : i11 >= i12 ? i11 + 1 : i11;
    }

    public int getNestedScrollAxes() {
        return this.f6829g.a();
    }

    public int getProgressCircleDiameter() {
        return this.I;
    }

    public int getProgressViewEndOffset() {
        return this.f6848z;
    }

    public int getProgressViewStartOffset() {
        return this.f6847y;
    }

    public boolean hasNestedScrollingParent() {
        return this.f6830h.k();
    }

    /* access modifiers changed from: package-private */
    public void i(float f10) {
        int i10 = this.f6845w;
        setTargetOffsetTopAndBottom((i10 + ((int) (((float) (this.f6847y - i10)) * f10))) - this.f6843u.getTop());
    }

    public boolean isNestedScrollingEnabled() {
        return this.f6830h.m();
    }

    /* access modifiers changed from: package-private */
    public void k() {
        this.f6843u.clearAnimation();
        this.B.stop();
        this.f6843u.setVisibility(8);
        setColorViewAlpha(255);
        if (this.f6840r) {
            setAnimationProgress(0.0f);
        } else {
            setTargetOffsetTopAndBottom(this.f6847y - this.f6835m);
        }
        this.f6835m = this.f6843u.getTop();
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        k();
    }

    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        e();
        int actionMasked = motionEvent.getActionMasked();
        if (this.f6841s && actionMasked == 0) {
            this.f6841s = false;
        }
        if (!isEnabled() || this.f6841s || c() || this.f6825c || this.f6833k) {
            return false;
        }
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    int i10 = this.f6839q;
                    if (i10 == -1) {
                        Log.e(R, "Got ACTION_MOVE event but don't have an active pointer id.");
                        return false;
                    }
                    int findPointerIndex = motionEvent.findPointerIndex(i10);
                    if (findPointerIndex < 0) {
                        return false;
                    }
                    n(motionEvent.getY(findPointerIndex));
                } else if (actionMasked != 3) {
                    if (actionMasked == 6) {
                        j(motionEvent);
                    }
                }
            }
            this.f6838p = false;
            this.f6839q = -1;
        } else {
            setTargetOffsetTopAndBottom(this.f6847y - this.f6843u.getTop());
            int pointerId = motionEvent.getPointerId(0);
            this.f6839q = pointerId;
            this.f6838p = false;
            int findPointerIndex2 = motionEvent.findPointerIndex(pointerId);
            if (findPointerIndex2 < 0) {
                return false;
            }
            this.f6837o = motionEvent.getY(findPointerIndex2);
        }
        return this.f6838p;
    }

    /* access modifiers changed from: protected */
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (getChildCount() != 0) {
            if (this.f6823a == null) {
                e();
            }
            View view = this.f6823a;
            if (view != null) {
                int paddingLeft = getPaddingLeft();
                int paddingTop = getPaddingTop();
                view.layout(paddingLeft, paddingTop, ((measuredWidth - getPaddingLeft()) - getPaddingRight()) + paddingLeft, ((measuredHeight - getPaddingTop()) - getPaddingBottom()) + paddingTop);
                int measuredWidth2 = this.f6843u.getMeasuredWidth();
                int measuredHeight2 = this.f6843u.getMeasuredHeight();
                int i14 = measuredWidth / 2;
                int i15 = measuredWidth2 / 2;
                int i16 = this.f6835m;
                this.f6843u.layout(i14 - i15, i16, i14 + i15, measuredHeight2 + i16);
            }
        }
    }

    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (this.f6823a == null) {
            e();
        }
        View view = this.f6823a;
        if (view != null) {
            view.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), 1073741824), View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), 1073741824));
            this.f6843u.measure(View.MeasureSpec.makeMeasureSpec(this.I, 1073741824), View.MeasureSpec.makeMeasureSpec(this.I, 1073741824));
            this.f6844v = -1;
            for (int i12 = 0; i12 < getChildCount(); i12++) {
                if (getChildAt(i12) == this.f6843u) {
                    this.f6844v = i12;
                    return;
                }
            }
        }
    }

    public boolean onNestedFling(View view, float f10, float f11, boolean z10) {
        return dispatchNestedFling(f10, f11, z10);
    }

    public boolean onNestedPreFling(View view, float f10, float f11) {
        return dispatchNestedPreFling(f10, f11);
    }

    public void onNestedPreScroll(View view, int i10, int i11, int[] iArr) {
        if (i11 > 0) {
            float f10 = this.f6828f;
            if (f10 > 0.0f) {
                float f11 = (float) i11;
                if (f11 > f10) {
                    iArr[1] = i11 - ((int) f10);
                    this.f6828f = 0.0f;
                } else {
                    this.f6828f = f10 - f11;
                    iArr[1] = i11;
                }
                h(this.f6828f);
            }
        }
        if (this.K && i11 > 0 && this.f6828f == 0.0f && Math.abs(i11 - iArr[1]) > 0) {
            this.f6843u.setVisibility(8);
        }
        int[] iArr2 = this.f6831i;
        if (dispatchNestedPreScroll(i10 - iArr[0], i11 - iArr[1], iArr2, (int[]) null)) {
            iArr[0] = iArr[0] + iArr2[0];
            iArr[1] = iArr[1] + iArr2[1];
        }
    }

    public void onNestedScroll(View view, int i10, int i11, int i12, int i13) {
        dispatchNestedScroll(i10, i11, i12, i13, this.f6832j);
        int i14 = i13 + this.f6832j[1];
        if (i14 < 0 && !c()) {
            float abs = this.f6828f + ((float) Math.abs(i14));
            this.f6828f = abs;
            h(abs);
        }
    }

    public void onNestedScrollAccepted(View view, View view2, int i10) {
        this.f6829g.b(view, view2, i10);
        startNestedScroll(i10 & 2);
        this.f6828f = 0.0f;
        this.f6833k = true;
    }

    public boolean onStartNestedScroll(View view, View view2, int i10) {
        return isEnabled() && !this.f6841s && !this.f6825c && (i10 & 2) != 0;
    }

    public void onStopNestedScroll(View view) {
        this.f6829g.d(view);
        this.f6833k = false;
        float f10 = this.f6828f;
        if (f10 > 0.0f) {
            f(f10);
            this.f6828f = 0.0f;
        }
        stopNestedScroll();
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (this.f6841s && actionMasked == 0) {
            this.f6841s = false;
        }
        if (!isEnabled() || this.f6841s || c() || this.f6825c || this.f6833k) {
            return false;
        }
        if (actionMasked == 0) {
            this.f6839q = motionEvent.getPointerId(0);
            this.f6838p = false;
        } else if (actionMasked == 1) {
            int findPointerIndex = motionEvent.findPointerIndex(this.f6839q);
            if (findPointerIndex < 0) {
                Log.e(R, "Got ACTION_UP event but don't have an active pointer id.");
                return false;
            }
            if (this.f6838p) {
                this.f6838p = false;
                f((motionEvent.getY(findPointerIndex) - this.f6836n) * 0.5f);
            }
            this.f6839q = -1;
            return false;
        } else if (actionMasked == 2) {
            int findPointerIndex2 = motionEvent.findPointerIndex(this.f6839q);
            if (findPointerIndex2 < 0) {
                Log.e(R, "Got ACTION_MOVE event but have an invalid active pointer id.");
                return false;
            }
            float y10 = motionEvent.getY(findPointerIndex2);
            n(y10);
            if (this.f6838p) {
                float f10 = (y10 - this.f6836n) * 0.5f;
                if (f10 <= 0.0f) {
                    return false;
                }
                h(f10);
            }
        } else if (actionMasked == 3) {
            return false;
        } else {
            if (actionMasked == 5) {
                int actionIndex = motionEvent.getActionIndex();
                if (actionIndex < 0) {
                    Log.e(R, "Got ACTION_POINTER_DOWN event but have an invalid action index.");
                    return false;
                }
                this.f6839q = motionEvent.getPointerId(actionIndex);
            } else if (actionMasked == 6) {
                j(motionEvent);
            }
        }
        return true;
    }

    /* access modifiers changed from: package-private */
    public void q(Animation.AnimationListener animationListener) {
        c cVar = new c();
        this.D = cVar;
        cVar.setDuration(150);
        this.f6843u.b(animationListener);
        this.f6843u.clearAnimation();
        this.f6843u.startAnimation(this.D);
    }

    public void requestDisallowInterceptTouchEvent(boolean z10) {
        View view = this.f6823a;
        if (view == null || n0.a0(view)) {
            super.requestDisallowInterceptTouchEvent(z10);
        }
    }

    /* access modifiers changed from: package-private */
    public void setAnimationProgress(float f10) {
        this.f6843u.setScaleX(f10);
        this.f6843u.setScaleY(f10);
    }

    @Deprecated
    public void setColorScheme(int... iArr) {
        setColorSchemeResources(iArr);
    }

    public void setColorSchemeColors(int... iArr) {
        e();
        this.B.f(iArr);
    }

    public void setColorSchemeResources(int... iArr) {
        Context context = getContext();
        int[] iArr2 = new int[iArr.length];
        for (int i10 = 0; i10 < iArr.length; i10++) {
            iArr2[i10] = androidx.core.content.a.getColor(context, iArr[i10]);
        }
        setColorSchemeColors(iArr2);
    }

    public void setDistanceToTriggerSync(int i10) {
        this.f6827e = (float) i10;
    }

    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        if (!z10) {
            k();
        }
    }

    public void setNestedScrollingEnabled(boolean z10) {
        this.f6830h.n(z10);
    }

    public void setOnChildScrollUpCallback(@Nullable i iVar) {
        this.L = iVar;
    }

    public void setOnRefreshListener(@Nullable j jVar) {
        this.f6824b = jVar;
    }

    @Deprecated
    public void setProgressBackgroundColor(int i10) {
        setProgressBackgroundColorSchemeResource(i10);
    }

    public void setProgressBackgroundColorSchemeColor(int i10) {
        this.f6843u.setBackgroundColor(i10);
    }

    public void setProgressBackgroundColorSchemeResource(int i10) {
        setProgressBackgroundColorSchemeColor(androidx.core.content.a.getColor(getContext(), i10));
    }

    public void setRefreshing(boolean z10) {
        int i10;
        if (!z10 || this.f6825c == z10) {
            l(z10, false);
            return;
        }
        this.f6825c = z10;
        if (!this.K) {
            i10 = this.f6848z + this.f6847y;
        } else {
            i10 = this.f6848z;
        }
        setTargetOffsetTopAndBottom(i10 - this.f6835m);
        this.H = false;
        s(this.O);
    }

    public void setSize(int i10) {
        if (i10 == 0 || i10 == 1) {
            DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
            if (i10 == 0) {
                this.I = (int) (displayMetrics.density * 56.0f);
            } else {
                this.I = (int) (displayMetrics.density * 40.0f);
            }
            this.f6843u.setImageDrawable((Drawable) null);
            this.B.l(i10);
            this.f6843u.setImageDrawable(this.B);
        }
    }

    public void setSlingshotDistance(int i10) {
        this.A = i10;
    }

    /* access modifiers changed from: package-private */
    public void setTargetOffsetTopAndBottom(int i10) {
        this.f6843u.bringToFront();
        n0.g0(this.f6843u, i10);
        this.f6835m = this.f6843u.getTop();
    }

    public boolean startNestedScroll(int i10) {
        return this.f6830h.p(i10);
    }

    public void stopNestedScroll() {
        this.f6830h.r();
    }
}
