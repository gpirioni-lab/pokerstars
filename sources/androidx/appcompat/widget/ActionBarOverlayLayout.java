package androidx.appcompat.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.OverScroller;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.appcompat.view.menu.m;
import androidx.core.view.e0;
import androidx.core.view.f0;
import androidx.core.view.g0;
import androidx.core.view.n0;
import androidx.core.view.x2;
import c0.f;

@SuppressLint({"UnknownNullness"})
public class ActionBarOverlayLayout extends ViewGroup implements h1, e0, f0 {
    static final int[] F = {c0.a.f8210b, 16842841};
    ViewPropertyAnimator A;
    final AnimatorListenerAdapter B;
    private final Runnable C;
    private final Runnable D;
    private final g0 E;

    /* renamed from: a  reason: collision with root package name */
    private int f1037a;

    /* renamed from: b  reason: collision with root package name */
    private int f1038b = 0;

    /* renamed from: c  reason: collision with root package name */
    private ContentFrameLayout f1039c;

    /* renamed from: d  reason: collision with root package name */
    ActionBarContainer f1040d;

    /* renamed from: e  reason: collision with root package name */
    private i1 f1041e;

    /* renamed from: f  reason: collision with root package name */
    private Drawable f1042f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f1043g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f1044h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f1045i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f1046j;

    /* renamed from: k  reason: collision with root package name */
    boolean f1047k;

    /* renamed from: l  reason: collision with root package name */
    private int f1048l;

    /* renamed from: m  reason: collision with root package name */
    private int f1049m;

    /* renamed from: n  reason: collision with root package name */
    private final Rect f1050n = new Rect();

    /* renamed from: o  reason: collision with root package name */
    private final Rect f1051o = new Rect();

    /* renamed from: p  reason: collision with root package name */
    private final Rect f1052p = new Rect();

    /* renamed from: q  reason: collision with root package name */
    private final Rect f1053q = new Rect();

    /* renamed from: r  reason: collision with root package name */
    private final Rect f1054r = new Rect();

    /* renamed from: s  reason: collision with root package name */
    private final Rect f1055s = new Rect();

    /* renamed from: t  reason: collision with root package name */
    private final Rect f1056t = new Rect();
    @NonNull

    /* renamed from: u  reason: collision with root package name */
    private x2 f1057u;
    @NonNull

    /* renamed from: v  reason: collision with root package name */
    private x2 f1058v;
    @NonNull

    /* renamed from: w  reason: collision with root package name */
    private x2 f1059w;
    @NonNull

    /* renamed from: x  reason: collision with root package name */
    private x2 f1060x;

    /* renamed from: y  reason: collision with root package name */
    private d f1061y;

    /* renamed from: z  reason: collision with root package name */
    private OverScroller f1062z;

    class a extends AnimatorListenerAdapter {
        a() {
        }

        public void onAnimationCancel(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.A = null;
            actionBarOverlayLayout.f1047k = false;
        }

        public void onAnimationEnd(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.A = null;
            actionBarOverlayLayout.f1047k = false;
        }
    }

    class b implements Runnable {
        b() {
        }

        public void run() {
            ActionBarOverlayLayout.this.o();
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.A = actionBarOverlayLayout.f1040d.animate().translationY(0.0f).setListener(ActionBarOverlayLayout.this.B);
        }
    }

    class c implements Runnable {
        c() {
        }

        public void run() {
            ActionBarOverlayLayout.this.o();
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.A = actionBarOverlayLayout.f1040d.animate().translationY((float) (-ActionBarOverlayLayout.this.f1040d.getHeight())).setListener(ActionBarOverlayLayout.this.B);
        }
    }

    public interface d {
        void a();

        void b();

        void c(boolean z10);

        void d();

        void e();

        void onWindowVisibilityChanged(int i10);
    }

    public static class e extends ViewGroup.MarginLayoutParams {
        public e(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public e(int i10, int i11) {
            super(i10, i11);
        }

        public e(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    public ActionBarOverlayLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        x2 x2Var = x2.f4850b;
        this.f1057u = x2Var;
        this.f1058v = x2Var;
        this.f1059w = x2Var;
        this.f1060x = x2Var;
        this.B = new a();
        this.C = new b();
        this.D = new c();
        p(context);
        this.E = new g0(this);
    }

    private void j() {
        o();
        this.D.run();
    }

    private boolean k(@NonNull View view, @NonNull Rect rect, boolean z10, boolean z11, boolean z12, boolean z13) {
        boolean z14;
        int i10;
        int i11;
        int i12;
        int i13;
        e eVar = (e) view.getLayoutParams();
        if (!z10 || eVar.leftMargin == (i13 = rect.left)) {
            z14 = false;
        } else {
            eVar.leftMargin = i13;
            z14 = true;
        }
        if (z11 && eVar.topMargin != (i12 = rect.top)) {
            eVar.topMargin = i12;
            z14 = true;
        }
        if (z13 && eVar.rightMargin != (i11 = rect.right)) {
            eVar.rightMargin = i11;
            z14 = true;
        }
        if (!z12 || eVar.bottomMargin == (i10 = rect.bottom)) {
            return z14;
        }
        eVar.bottomMargin = i10;
        return true;
    }

    private i1 n(View view) {
        if (view instanceof i1) {
            return (i1) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        throw new IllegalStateException("Can't make a decor toolbar out of " + view.getClass().getSimpleName());
    }

    private void p(Context context) {
        boolean z10;
        TypedArray obtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(F);
        boolean z11 = false;
        this.f1037a = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = obtainStyledAttributes.getDrawable(1);
        this.f1042f = drawable;
        if (drawable == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        setWillNotDraw(z10);
        obtainStyledAttributes.recycle();
        if (context.getApplicationInfo().targetSdkVersion < 19) {
            z11 = true;
        }
        this.f1043g = z11;
        this.f1062z = new OverScroller(context);
    }

    private void r() {
        o();
        postDelayed(this.D, 600);
    }

    private void s() {
        o();
        postDelayed(this.C, 600);
    }

    private void u() {
        o();
        this.C.run();
    }

    private boolean v(float f10) {
        this.f1062z.fling(0, 0, 0, (int) f10, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        if (this.f1062z.getFinalY() > this.f1040d.getHeight()) {
            return true;
        }
        return false;
    }

    public boolean a() {
        t();
        return this.f1041e.a();
    }

    public boolean b() {
        t();
        return this.f1041e.b();
    }

    public boolean c() {
        t();
        return this.f1041e.c();
    }

    /* access modifiers changed from: protected */
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof e;
    }

    public void d(Menu menu, m.a aVar) {
        t();
        this.f1041e.d(menu, aVar);
    }

    public void draw(Canvas canvas) {
        int i10;
        super.draw(canvas);
        if (this.f1042f != null && !this.f1043g) {
            if (this.f1040d.getVisibility() == 0) {
                i10 = (int) (((float) this.f1040d.getBottom()) + this.f1040d.getTranslationY() + 0.5f);
            } else {
                i10 = 0;
            }
            this.f1042f.setBounds(0, i10, getWidth(), this.f1042f.getIntrinsicHeight() + i10);
            this.f1042f.draw(canvas);
        }
    }

    public boolean e() {
        t();
        return this.f1041e.e();
    }

    public void f() {
        t();
        this.f1041e.f();
    }

    /* access modifiers changed from: protected */
    public boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    public boolean g() {
        t();
        return this.f1041e.g();
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.f1040d;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    public int getNestedScrollAxes() {
        return this.E.a();
    }

    public CharSequence getTitle() {
        t();
        return this.f1041e.getTitle();
    }

    public void h(int i10) {
        t();
        if (i10 == 2) {
            this.f1041e.p();
        } else if (i10 == 5) {
            this.f1041e.x();
        } else if (i10 == 109) {
            setOverlayMode(true);
        }
    }

    public void i() {
        t();
        this.f1041e.r();
    }

    /* access modifiers changed from: protected */
    /* renamed from: l */
    public e generateDefaultLayoutParams() {
        return new e(-1, -1);
    }

    /* renamed from: m */
    public e generateLayoutParams(AttributeSet attributeSet) {
        return new e(getContext(), attributeSet);
    }

    /* access modifiers changed from: package-private */
    public void o() {
        removeCallbacks(this.C);
        removeCallbacks(this.D);
        ViewPropertyAnimator viewPropertyAnimator = this.A;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    @RequiresApi
    public WindowInsets onApplyWindowInsets(@NonNull WindowInsets windowInsets) {
        t();
        x2 x10 = x2.x(windowInsets, this);
        boolean k10 = k(this.f1040d, new Rect(x10.j(), x10.l(), x10.k(), x10.i()), true, true, false, true);
        n0.h(this, x10, this.f1050n);
        Rect rect = this.f1050n;
        x2 n10 = x10.n(rect.left, rect.top, rect.right, rect.bottom);
        this.f1057u = n10;
        boolean z10 = true;
        if (!this.f1058v.equals(n10)) {
            this.f1058v = this.f1057u;
            k10 = true;
        }
        if (!this.f1051o.equals(this.f1050n)) {
            this.f1051o.set(this.f1050n);
        } else {
            z10 = k10;
        }
        if (z10) {
            requestLayout();
        }
        return x10.a().c().b().v();
    }

    /* access modifiers changed from: protected */
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        p(getContext());
        n0.s0(this);
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        o();
    }

    /* access modifiers changed from: protected */
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i15 = eVar.leftMargin + paddingLeft;
                int i16 = eVar.topMargin + paddingTop;
                childAt.layout(i15, i16, measuredWidth + i15, measuredHeight + i16);
            }
        }
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        boolean z10;
        int i12;
        t();
        measureChildWithMargins(this.f1040d, i10, 0, i11, 0);
        e eVar = (e) this.f1040d.getLayoutParams();
        int max = Math.max(0, this.f1040d.getMeasuredWidth() + eVar.leftMargin + eVar.rightMargin);
        int max2 = Math.max(0, this.f1040d.getMeasuredHeight() + eVar.topMargin + eVar.bottomMargin);
        int combineMeasuredStates = View.combineMeasuredStates(0, this.f1040d.getMeasuredState());
        if ((n0.R(this) & 256) != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            i12 = this.f1037a;
            if (this.f1045i && this.f1040d.getTabContainer() != null) {
                i12 += this.f1037a;
            }
        } else {
            i12 = this.f1040d.getVisibility() != 8 ? this.f1040d.getMeasuredHeight() : 0;
        }
        this.f1052p.set(this.f1050n);
        x2 x2Var = this.f1057u;
        this.f1059w = x2Var;
        if (this.f1044h || z10) {
            this.f1059w = new x2.b(this.f1059w).d(androidx.core.graphics.e.b(x2Var.j(), this.f1059w.l() + i12, this.f1059w.k(), this.f1059w.i() + 0)).a();
        } else {
            Rect rect = this.f1052p;
            rect.top += i12;
            rect.bottom += 0;
            this.f1059w = x2Var.n(0, i12, 0, 0);
        }
        k(this.f1039c, this.f1052p, true, true, true, true);
        if (!this.f1060x.equals(this.f1059w)) {
            x2 x2Var2 = this.f1059w;
            this.f1060x = x2Var2;
            n0.i(this.f1039c, x2Var2);
        }
        measureChildWithMargins(this.f1039c, i10, 0, i11, 0);
        e eVar2 = (e) this.f1039c.getLayoutParams();
        int max3 = Math.max(max, this.f1039c.getMeasuredWidth() + eVar2.leftMargin + eVar2.rightMargin);
        int max4 = Math.max(max2, this.f1039c.getMeasuredHeight() + eVar2.topMargin + eVar2.bottomMargin);
        int combineMeasuredStates2 = View.combineMeasuredStates(combineMeasuredStates, this.f1039c.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(max3 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i10, combineMeasuredStates2), View.resolveSizeAndState(Math.max(max4 + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i11, combineMeasuredStates2 << 16));
    }

    public boolean onNestedFling(View view, float f10, float f11, boolean z10) {
        if (!this.f1046j || !z10) {
            return false;
        }
        if (v(f11)) {
            j();
        } else {
            u();
        }
        this.f1047k = true;
        return true;
    }

    public boolean onNestedPreFling(View view, float f10, float f11) {
        return false;
    }

    public void onNestedPreScroll(View view, int i10, int i11, int[] iArr) {
    }

    public void onNestedPreScroll(View view, int i10, int i11, int[] iArr, int i12) {
        if (i12 == 0) {
            onNestedPreScroll(view, i10, i11, iArr);
        }
    }

    public void onNestedScroll(View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
        onNestedScroll(view, i10, i11, i12, i13, i14);
    }

    public void onNestedScrollAccepted(View view, View view2, int i10, int i11) {
        if (i11 == 0) {
            onNestedScrollAccepted(view, view2, i10);
        }
    }

    public boolean onStartNestedScroll(View view, View view2, int i10, int i11) {
        return i11 == 0 && onStartNestedScroll(view, view2, i10);
    }

    public void onStopNestedScroll(View view, int i10) {
        if (i10 == 0) {
            onStopNestedScroll(view);
        }
    }

    @Deprecated
    public void onWindowSystemUiVisibilityChanged(int i10) {
        boolean z10;
        super.onWindowSystemUiVisibilityChanged(i10);
        t();
        int i11 = this.f1049m ^ i10;
        this.f1049m = i10;
        boolean z11 = false;
        if ((i10 & 4) == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if ((i10 & 256) != 0) {
            z11 = true;
        }
        d dVar = this.f1061y;
        if (dVar != null) {
            dVar.c(!z11);
            if (z10 || !z11) {
                this.f1061y.a();
            } else {
                this.f1061y.d();
            }
        }
        if ((i11 & 256) != 0 && this.f1061y != null) {
            n0.s0(this);
        }
    }

    /* access modifiers changed from: protected */
    public void onWindowVisibilityChanged(int i10) {
        super.onWindowVisibilityChanged(i10);
        this.f1038b = i10;
        d dVar = this.f1061y;
        if (dVar != null) {
            dVar.onWindowVisibilityChanged(i10);
        }
    }

    public boolean q() {
        return this.f1044h;
    }

    public void setActionBarHideOffset(int i10) {
        o();
        this.f1040d.setTranslationY((float) (-Math.max(0, Math.min(i10, this.f1040d.getHeight()))));
    }

    public void setActionBarVisibilityCallback(d dVar) {
        this.f1061y = dVar;
        if (getWindowToken() != null) {
            this.f1061y.onWindowVisibilityChanged(this.f1038b);
            int i10 = this.f1049m;
            if (i10 != 0) {
                onWindowSystemUiVisibilityChanged(i10);
                n0.s0(this);
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z10) {
        this.f1045i = z10;
    }

    public void setHideOnContentScrollEnabled(boolean z10) {
        if (z10 != this.f1046j) {
            this.f1046j = z10;
            if (!z10) {
                o();
                setActionBarHideOffset(0);
            }
        }
    }

    public void setIcon(int i10) {
        t();
        this.f1041e.setIcon(i10);
    }

    public void setLogo(int i10) {
        t();
        this.f1041e.t(i10);
    }

    public void setOverlayMode(boolean z10) {
        boolean z11;
        this.f1044h = z10;
        if (!z10 || getContext().getApplicationInfo().targetSdkVersion >= 19) {
            z11 = false;
        } else {
            z11 = true;
        }
        this.f1043g = z11;
    }

    public void setShowingForActionMode(boolean z10) {
    }

    public void setUiOptions(int i10) {
    }

    public void setWindowCallback(Window.Callback callback) {
        t();
        this.f1041e.setWindowCallback(callback);
    }

    public void setWindowTitle(CharSequence charSequence) {
        t();
        this.f1041e.setWindowTitle(charSequence);
    }

    public boolean shouldDelayChildPressedState() {
        return false;
    }

    /* access modifiers changed from: package-private */
    public void t() {
        if (this.f1039c == null) {
            this.f1039c = (ContentFrameLayout) findViewById(f.f8286b);
            this.f1040d = (ActionBarContainer) findViewById(f.f8287c);
            this.f1041e = n(findViewById(f.f8285a));
        }
    }

    /* access modifiers changed from: protected */
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new e(layoutParams);
    }

    public void onNestedScroll(View view, int i10, int i11, int i12, int i13, int i14) {
        if (i14 == 0) {
            onNestedScroll(view, i10, i11, i12, i13);
        }
    }

    public void onNestedScrollAccepted(View view, View view2, int i10) {
        this.E.b(view, view2, i10);
        this.f1048l = getActionBarHideOffset();
        o();
        d dVar = this.f1061y;
        if (dVar != null) {
            dVar.e();
        }
    }

    public boolean onStartNestedScroll(View view, View view2, int i10) {
        if ((i10 & 2) == 0 || this.f1040d.getVisibility() != 0) {
            return false;
        }
        return this.f1046j;
    }

    public void onStopNestedScroll(View view) {
        if (this.f1046j && !this.f1047k) {
            if (this.f1048l <= this.f1040d.getHeight()) {
                s();
            } else {
                r();
            }
        }
        d dVar = this.f1061y;
        if (dVar != null) {
            dVar.b();
        }
    }

    public void onNestedScroll(View view, int i10, int i11, int i12, int i13) {
        int i14 = this.f1048l + i11;
        this.f1048l = i14;
        setActionBarHideOffset(i14);
    }

    public void setIcon(Drawable drawable) {
        t();
        this.f1041e.setIcon(drawable);
    }
}
