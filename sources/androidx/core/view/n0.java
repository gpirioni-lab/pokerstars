package androidx.core.view;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.ClipData;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContentInfo;
import android.view.Display;
import android.view.KeyEvent;
import android.view.OnReceiveContentListener;
import android.view.PointerIcon;
import android.view.View;
import android.view.View$OnUnhandledKeyEventListener;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeProvider;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.view.a;
import androidx.core.view.accessibility.l;
import androidx.core.view.v2;
import androidx.core.view.x2;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicInteger;

@SuppressLint({"PrivateConstructorForUtilityClass"})
public class n0 {

    /* renamed from: a  reason: collision with root package name */
    private static final AtomicInteger f4791a = new AtomicInteger(1);

    /* renamed from: b  reason: collision with root package name */
    private static WeakHashMap<View, p2> f4792b = null;

    /* renamed from: c  reason: collision with root package name */
    private static Field f4793c;

    /* renamed from: d  reason: collision with root package name */
    private static boolean f4794d = false;

    /* renamed from: e  reason: collision with root package name */
    private static ThreadLocal<Rect> f4795e;

    /* renamed from: f  reason: collision with root package name */
    private static final int[] f4796f = {t1.c.f14963b, t1.c.f14964c, t1.c.f14975n, t1.c.f14986y, t1.c.B, t1.c.C, t1.c.D, t1.c.E, t1.c.F, t1.c.G, t1.c.f14965d, t1.c.f14966e, t1.c.f14967f, t1.c.f14968g, t1.c.f14969h, t1.c.f14970i, t1.c.f14971j, t1.c.f14972k, t1.c.f14973l, t1.c.f14974m, t1.c.f14976o, t1.c.f14977p, t1.c.f14978q, t1.c.f14979r, t1.c.f14980s, t1.c.f14981t, t1.c.f14982u, t1.c.f14983v, t1.c.f14984w, t1.c.f14985x, t1.c.f14987z, t1.c.A};

    /* renamed from: g  reason: collision with root package name */
    private static final j0 f4797g = new m0();

    /* renamed from: h  reason: collision with root package name */
    private static final e f4798h = new e();

    class a extends f<Boolean> {
        a(int i10, Class cls, int i11) {
            super(i10, cls, i11);
        }

        /* access modifiers changed from: package-private */
        @RequiresApi
        /* renamed from: i */
        public Boolean d(@NonNull View view) {
            return Boolean.valueOf(q.d(view));
        }

        /* access modifiers changed from: package-private */
        @RequiresApi
        /* renamed from: j */
        public void e(@NonNull View view, Boolean bool) {
            q.i(view, bool.booleanValue());
        }

        /* access modifiers changed from: package-private */
        /* renamed from: k */
        public boolean h(Boolean bool, Boolean bool2) {
            return !a(bool, bool2);
        }
    }

    class b extends f<CharSequence> {
        b(int i10, Class cls, int i11, int i12) {
            super(i10, cls, i11, i12);
        }

        /* access modifiers changed from: package-private */
        @RequiresApi
        /* renamed from: i */
        public CharSequence d(View view) {
            return q.b(view);
        }

        /* access modifiers changed from: package-private */
        @RequiresApi
        /* renamed from: j */
        public void e(View view, CharSequence charSequence) {
            q.h(view, charSequence);
        }

        /* access modifiers changed from: package-private */
        /* renamed from: k */
        public boolean h(CharSequence charSequence, CharSequence charSequence2) {
            return !TextUtils.equals(charSequence, charSequence2);
        }
    }

    class c extends f<CharSequence> {
        c(int i10, Class cls, int i11, int i12) {
            super(i10, cls, i11, i12);
        }

        /* access modifiers changed from: package-private */
        @RequiresApi
        /* renamed from: i */
        public CharSequence d(View view) {
            return s.a(view);
        }

        /* access modifiers changed from: package-private */
        @RequiresApi
        /* renamed from: j */
        public void e(View view, CharSequence charSequence) {
            s.c(view, charSequence);
        }

        /* access modifiers changed from: package-private */
        /* renamed from: k */
        public boolean h(CharSequence charSequence, CharSequence charSequence2) {
            return !TextUtils.equals(charSequence, charSequence2);
        }
    }

    class d extends f<Boolean> {
        d(int i10, Class cls, int i11) {
            super(i10, cls, i11);
        }

        /* access modifiers changed from: package-private */
        @RequiresApi
        /* renamed from: i */
        public Boolean d(View view) {
            return Boolean.valueOf(q.c(view));
        }

        /* access modifiers changed from: package-private */
        @RequiresApi
        /* renamed from: j */
        public void e(View view, Boolean bool) {
            q.g(view, bool.booleanValue());
        }

        /* access modifiers changed from: package-private */
        /* renamed from: k */
        public boolean h(Boolean bool, Boolean bool2) {
            return !a(bool, bool2);
        }
    }

    static class e implements ViewTreeObserver.OnGlobalLayoutListener, View.OnAttachStateChangeListener {

        /* renamed from: a  reason: collision with root package name */
        private final WeakHashMap<View, Boolean> f4799a = new WeakHashMap<>();

        e() {
        }

        @RequiresApi
        private void b(View view, boolean z10) {
            boolean z11;
            int i10;
            if (!view.isShown() || view.getWindowVisibility() != 0) {
                z11 = false;
            } else {
                z11 = true;
            }
            if (z10 != z11) {
                if (z11) {
                    i10 = 16;
                } else {
                    i10 = 32;
                }
                n0.e0(view, i10);
                this.f4799a.put(view, Boolean.valueOf(z11));
            }
        }

        @RequiresApi
        private void c(View view) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(this);
        }

        @RequiresApi
        private void e(View view) {
            h.o(view.getViewTreeObserver(), this);
        }

        /* access modifiers changed from: package-private */
        @RequiresApi
        public void a(View view) {
            boolean z10;
            WeakHashMap<View, Boolean> weakHashMap = this.f4799a;
            if (!view.isShown() || view.getWindowVisibility() != 0) {
                z10 = false;
            } else {
                z10 = true;
            }
            weakHashMap.put(view, Boolean.valueOf(z10));
            view.addOnAttachStateChangeListener(this);
            if (k.b(view)) {
                c(view);
            }
        }

        /* access modifiers changed from: package-private */
        @RequiresApi
        public void d(View view) {
            this.f4799a.remove(view);
            view.removeOnAttachStateChangeListener(this);
            e(view);
        }

        @RequiresApi
        public void onGlobalLayout() {
            if (Build.VERSION.SDK_INT < 28) {
                for (Map.Entry next : this.f4799a.entrySet()) {
                    b((View) next.getKey(), ((Boolean) next.getValue()).booleanValue());
                }
            }
        }

        @RequiresApi
        public void onViewAttachedToWindow(View view) {
            c(view);
        }

        public void onViewDetachedFromWindow(View view) {
        }
    }

    static abstract class f<T> {

        /* renamed from: a  reason: collision with root package name */
        private final int f4800a;

        /* renamed from: b  reason: collision with root package name */
        private final Class<T> f4801b;

        /* renamed from: c  reason: collision with root package name */
        private final int f4802c;

        /* renamed from: d  reason: collision with root package name */
        private final int f4803d;

        f(int i10, Class<T> cls, int i11) {
            this(i10, cls, 0, i11);
        }

        private boolean b() {
            return true;
        }

        private boolean c() {
            return Build.VERSION.SDK_INT >= this.f4802c;
        }

        /* access modifiers changed from: package-private */
        public boolean a(Boolean bool, Boolean bool2) {
            boolean z10;
            boolean z11;
            if (bool == null || !bool.booleanValue()) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (bool2 == null || !bool2.booleanValue()) {
                z11 = false;
            } else {
                z11 = true;
            }
            if (z10 == z11) {
                return true;
            }
            return false;
        }

        /* access modifiers changed from: package-private */
        public abstract T d(View view);

        /* access modifiers changed from: package-private */
        public abstract void e(View view, T t10);

        /* access modifiers changed from: package-private */
        public T f(View view) {
            if (c()) {
                return d(view);
            }
            if (!b()) {
                return null;
            }
            T tag = view.getTag(this.f4800a);
            if (this.f4801b.isInstance(tag)) {
                return tag;
            }
            return null;
        }

        /* access modifiers changed from: package-private */
        public void g(View view, T t10) {
            if (c()) {
                e(view, t10);
            } else if (b() && h(f(view), t10)) {
                n0.m(view);
                view.setTag(this.f4800a, t10);
                n0.e0(view, this.f4803d);
            }
        }

        /* access modifiers changed from: package-private */
        public abstract boolean h(T t10, T t11);

        f(int i10, Class<T> cls, int i11, int i12) {
            this.f4800a = i10;
            this.f4801b = cls;
            this.f4803d = i11;
            this.f4802c = i12;
        }
    }

    @RequiresApi
    static class g {
        static boolean a(@NonNull View view) {
            return view.hasOnClickListeners();
        }
    }

    @RequiresApi
    static class h {
        static AccessibilityNodeProvider a(View view) {
            return view.getAccessibilityNodeProvider();
        }

        static boolean b(View view) {
            return view.getFitsSystemWindows();
        }

        static int c(View view) {
            return view.getImportantForAccessibility();
        }

        static int d(View view) {
            return view.getMinimumHeight();
        }

        static int e(View view) {
            return view.getMinimumWidth();
        }

        static ViewParent f(View view) {
            return view.getParentForAccessibility();
        }

        static int g(View view) {
            return view.getWindowSystemUiVisibility();
        }

        static boolean h(View view) {
            return view.hasOverlappingRendering();
        }

        static boolean i(View view) {
            return view.hasTransientState();
        }

        static boolean j(View view, int i10, Bundle bundle) {
            return view.performAccessibilityAction(i10, bundle);
        }

        static void k(View view) {
            view.postInvalidateOnAnimation();
        }

        static void l(View view, int i10, int i11, int i12, int i13) {
            view.postInvalidateOnAnimation(i10, i11, i12, i13);
        }

        static void m(View view, Runnable runnable) {
            view.postOnAnimation(runnable);
        }

        static void n(View view, Runnable runnable, long j10) {
            view.postOnAnimationDelayed(runnable, j10);
        }

        static void o(ViewTreeObserver viewTreeObserver, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
            viewTreeObserver.removeOnGlobalLayoutListener(onGlobalLayoutListener);
        }

        static void p(View view) {
            view.requestFitSystemWindows();
        }

        static void q(View view, Drawable drawable) {
            view.setBackground(drawable);
        }

        static void r(View view, boolean z10) {
            view.setHasTransientState(z10);
        }

        static void s(View view, int i10) {
            view.setImportantForAccessibility(i10);
        }
    }

    @RequiresApi
    static class i {
        static int a() {
            return View.generateViewId();
        }

        static Display b(@NonNull View view) {
            return view.getDisplay();
        }

        static int c(View view) {
            return view.getLabelFor();
        }

        static int d(View view) {
            return view.getLayoutDirection();
        }

        static int e(View view) {
            return view.getPaddingEnd();
        }

        static int f(View view) {
            return view.getPaddingStart();
        }

        static boolean g(View view) {
            return view.isPaddingRelative();
        }

        static void h(View view, int i10) {
            view.setLabelFor(i10);
        }

        static void i(View view, Paint paint) {
            view.setLayerPaint(paint);
        }

        static void j(View view, int i10) {
            view.setLayoutDirection(i10);
        }

        static void k(View view, int i10, int i11, int i12, int i13) {
            view.setPaddingRelative(i10, i11, i12, i13);
        }
    }

    @RequiresApi
    static class j {
        static Rect a(@NonNull View view) {
            return view.getClipBounds();
        }

        static boolean b(@NonNull View view) {
            return view.isInLayout();
        }

        static void c(@NonNull View view, Rect rect) {
            view.setClipBounds(rect);
        }
    }

    @RequiresApi
    static class k {
        static int a(View view) {
            return view.getAccessibilityLiveRegion();
        }

        static boolean b(@NonNull View view) {
            return view.isAttachedToWindow();
        }

        static boolean c(@NonNull View view) {
            return view.isLaidOut();
        }

        static boolean d(@NonNull View view) {
            return view.isLayoutDirectionResolved();
        }

        static void e(ViewParent viewParent, View view, View view2, int i10) {
            viewParent.notifySubtreeAccessibilityStateChanged(view, view2, i10);
        }

        static void f(View view, int i10) {
            view.setAccessibilityLiveRegion(i10);
        }

        static void g(AccessibilityEvent accessibilityEvent, int i10) {
            accessibilityEvent.setContentChangeTypes(i10);
        }
    }

    @RequiresApi
    static class l {
        static WindowInsets a(View view, WindowInsets windowInsets) {
            return view.dispatchApplyWindowInsets(windowInsets);
        }

        static WindowInsets b(View view, WindowInsets windowInsets) {
            return view.onApplyWindowInsets(windowInsets);
        }

        static void c(View view) {
            view.requestApplyInsets();
        }
    }

    @RequiresApi
    private static class m {

        class a implements View.OnApplyWindowInsetsListener {

            /* renamed from: a  reason: collision with root package name */
            x2 f4804a = null;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ View f4805b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ h0 f4806c;

            a(View view, h0 h0Var) {
                this.f4805b = view;
                this.f4806c = h0Var;
            }

            public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                x2 x10 = x2.x(windowInsets, view);
                int i10 = Build.VERSION.SDK_INT;
                if (i10 < 30) {
                    m.a(windowInsets, this.f4805b);
                    if (x10.equals(this.f4804a)) {
                        return this.f4806c.onApplyWindowInsets(view, x10).v();
                    }
                }
                this.f4804a = x10;
                x2 onApplyWindowInsets = this.f4806c.onApplyWindowInsets(view, x10);
                if (i10 >= 30) {
                    return onApplyWindowInsets.v();
                }
                n0.s0(view);
                return onApplyWindowInsets.v();
            }
        }

        static void a(@NonNull WindowInsets windowInsets, @NonNull View view) {
            View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = (View.OnApplyWindowInsetsListener) view.getTag(t1.c.S);
            if (onApplyWindowInsetsListener != null) {
                onApplyWindowInsetsListener.onApplyWindowInsets(view, windowInsets);
            }
        }

        static x2 b(@NonNull View view, @NonNull x2 x2Var, @NonNull Rect rect) {
            WindowInsets v10 = x2Var.v();
            if (v10 != null) {
                return x2.x(view.computeSystemWindowInsets(v10, rect), view);
            }
            rect.setEmpty();
            return x2Var;
        }

        static boolean c(@NonNull View view, float f10, float f11, boolean z10) {
            return view.dispatchNestedFling(f10, f11, z10);
        }

        static boolean d(@NonNull View view, float f10, float f11) {
            return view.dispatchNestedPreFling(f10, f11);
        }

        static boolean e(View view, int i10, int i11, int[] iArr, int[] iArr2) {
            return view.dispatchNestedPreScroll(i10, i11, iArr, iArr2);
        }

        static boolean f(View view, int i10, int i11, int i12, int i13, int[] iArr) {
            return view.dispatchNestedScroll(i10, i11, i12, i13, iArr);
        }

        static ColorStateList g(View view) {
            return view.getBackgroundTintList();
        }

        static PorterDuff.Mode h(View view) {
            return view.getBackgroundTintMode();
        }

        static float i(View view) {
            return view.getElevation();
        }

        @Nullable
        public static x2 j(@NonNull View view) {
            return x2.a.a(view);
        }

        static String k(View view) {
            return view.getTransitionName();
        }

        static float l(View view) {
            return view.getTranslationZ();
        }

        static float m(@NonNull View view) {
            return view.getZ();
        }

        static boolean n(View view) {
            return view.hasNestedScrollingParent();
        }

        static boolean o(View view) {
            return view.isImportantForAccessibility();
        }

        static boolean p(View view) {
            return view.isNestedScrollingEnabled();
        }

        static void q(View view, ColorStateList colorStateList) {
            view.setBackgroundTintList(colorStateList);
        }

        static void r(View view, PorterDuff.Mode mode) {
            view.setBackgroundTintMode(mode);
        }

        static void s(View view, float f10) {
            view.setElevation(f10);
        }

        static void t(View view, boolean z10) {
            view.setNestedScrollingEnabled(z10);
        }

        static void u(@NonNull View view, @Nullable h0 h0Var) {
            if (Build.VERSION.SDK_INT < 30) {
                view.setTag(t1.c.L, h0Var);
            }
            if (h0Var == null) {
                view.setOnApplyWindowInsetsListener((View.OnApplyWindowInsetsListener) view.getTag(t1.c.S));
            } else {
                view.setOnApplyWindowInsetsListener(new a(view, h0Var));
            }
        }

        static void v(View view, String str) {
            view.setTransitionName(str);
        }

        static void w(View view, float f10) {
            view.setTranslationZ(f10);
        }

        static void x(@NonNull View view, float f10) {
            view.setZ(f10);
        }

        static boolean y(View view, int i10) {
            return view.startNestedScroll(i10);
        }

        static void z(View view) {
            view.stopNestedScroll();
        }
    }

    @RequiresApi
    private static class n {
        @Nullable
        public static x2 a(@NonNull View view) {
            WindowInsets a10 = view.getRootWindowInsets();
            if (a10 == null) {
                return null;
            }
            x2 w10 = x2.w(a10);
            w10.t(w10);
            w10.d(view.getRootView());
            return w10;
        }

        static int b(@NonNull View view) {
            return view.getScrollIndicators();
        }

        static void c(@NonNull View view, int i10) {
            view.setScrollIndicators(i10);
        }

        static void d(@NonNull View view, int i10, int i11) {
            view.setScrollIndicators(i10, i11);
        }
    }

    @RequiresApi
    static class o {
        static void a(@NonNull View view) {
            view.cancelDragAndDrop();
        }

        static void b(View view) {
            view.dispatchFinishTemporaryDetach();
        }

        static void c(View view) {
            view.dispatchStartTemporaryDetach();
        }

        static void d(@NonNull View view, PointerIcon pointerIcon) {
            view.setPointerIcon(pointerIcon);
        }

        static boolean e(@NonNull View view, @Nullable ClipData clipData, @NonNull View.DragShadowBuilder dragShadowBuilder, @Nullable Object obj, int i10) {
            return view.startDragAndDrop(clipData, dragShadowBuilder, obj, i10);
        }

        static void f(@NonNull View view, @NonNull View.DragShadowBuilder dragShadowBuilder) {
            view.updateDragShadow(dragShadowBuilder);
        }
    }

    @RequiresApi
    static class p {
        static void a(@NonNull View view, Collection<View> collection, int i10) {
            view.addKeyboardNavigationClusters(collection, i10);
        }

        static int b(View view) {
            return view.getImportantForAutofill();
        }

        static int c(@NonNull View view) {
            return view.getNextClusterForwardId();
        }

        static boolean d(@NonNull View view) {
            return view.hasExplicitFocusable();
        }

        static boolean e(@NonNull View view) {
            return view.isFocusedByDefault();
        }

        static boolean f(View view) {
            return view.isImportantForAutofill();
        }

        static boolean g(@NonNull View view) {
            return view.isKeyboardNavigationCluster();
        }

        static View h(@NonNull View view, View view2, int i10) {
            return view.keyboardNavigationClusterSearch(view2, i10);
        }

        static boolean i(@NonNull View view) {
            return view.restoreDefaultFocus();
        }

        static void j(@NonNull View view, String... strArr) {
            view.setAutofillHints(strArr);
        }

        static void k(@NonNull View view, boolean z10) {
            view.setFocusedByDefault(z10);
        }

        static void l(View view, int i10) {
            view.setImportantForAutofill(i10);
        }

        static void m(@NonNull View view, boolean z10) {
            view.setKeyboardNavigationCluster(z10);
        }

        static void n(View view, int i10) {
            view.setNextClusterForwardId(i10);
        }

        static void o(@NonNull View view, CharSequence charSequence) {
            view.setTooltipText(charSequence);
        }
    }

    @RequiresApi
    static class q {
        static void a(@NonNull View view, @NonNull v vVar) {
            int i10 = t1.c.R;
            androidx.collection.g gVar = (androidx.collection.g) view.getTag(i10);
            if (gVar == null) {
                gVar = new androidx.collection.g();
                view.setTag(i10, gVar);
            }
            Objects.requireNonNull(vVar);
            u1 u1Var = new u1(vVar);
            gVar.put(vVar, u1Var);
            view.addOnUnhandledKeyEventListener(u1Var);
        }

        static CharSequence b(View view) {
            return view.getAccessibilityPaneTitle();
        }

        static boolean c(View view) {
            return view.isAccessibilityHeading();
        }

        static boolean d(View view) {
            return view.isScreenReaderFocusable();
        }

        static void e(@NonNull View view, @NonNull v vVar) {
            View$OnUnhandledKeyEventListener view$OnUnhandledKeyEventListener;
            androidx.collection.g gVar = (androidx.collection.g) view.getTag(t1.c.R);
            if (gVar != null && (view$OnUnhandledKeyEventListener = (View$OnUnhandledKeyEventListener) gVar.get(vVar)) != null) {
                view.removeOnUnhandledKeyEventListener(view$OnUnhandledKeyEventListener);
            }
        }

        static <T> T f(View view, int i10) {
            return view.requireViewById(i10);
        }

        static void g(View view, boolean z10) {
            view.setAccessibilityHeading(z10);
        }

        static void h(View view, CharSequence charSequence) {
            view.setAccessibilityPaneTitle(charSequence);
        }

        static void i(View view, boolean z10) {
            view.setScreenReaderFocusable(z10);
        }
    }

    @RequiresApi
    private static class r {
        static View.AccessibilityDelegate a(View view) {
            return view.getAccessibilityDelegate();
        }

        static List<Rect> b(View view) {
            return view.getSystemGestureExclusionRects();
        }

        static void c(@NonNull View view, @NonNull Context context, @NonNull int[] iArr, @Nullable AttributeSet attributeSet, @NonNull TypedArray typedArray, int i10, int i11) {
            view.saveAttributeDataForStyleable(context, iArr, attributeSet, typedArray, i10, i11);
        }

        static void d(View view, List<Rect> list) {
            view.setSystemGestureExclusionRects(list);
        }
    }

    @RequiresApi
    private static class s {
        static CharSequence a(View view) {
            return view.getStateDescription();
        }

        @Nullable
        public static g3 b(@NonNull View view) {
            WindowInsetsController a10 = view.getWindowInsetsController();
            if (a10 != null) {
                return g3.g(a10);
            }
            return null;
        }

        static void c(View view, CharSequence charSequence) {
            view.setStateDescription(charSequence);
        }
    }

    @RequiresApi
    private static final class t {
        @Nullable
        public static String[] a(@NonNull View view) {
            return view.getReceiveContentMimeTypes();
        }

        @Nullable
        public static c b(@NonNull View view, @NonNull c cVar) {
            ContentInfo f10 = cVar.f();
            ContentInfo a10 = view.performReceiveContent(f10);
            if (a10 == null) {
                return null;
            }
            if (a10 == f10) {
                return cVar;
            }
            return c.g(a10);
        }

        public static void c(@NonNull View view, @Nullable String[] strArr, @Nullable i0 i0Var) {
            if (i0Var == null) {
                view.setOnReceiveContentListener(strArr, (OnReceiveContentListener) null);
            } else {
                view.setOnReceiveContentListener(strArr, new u(i0Var));
            }
        }
    }

    @RequiresApi
    private static final class u implements OnReceiveContentListener {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        private final i0 f4807a;

        u(@NonNull i0 i0Var) {
            this.f4807a = i0Var;
        }

        @Nullable
        public ContentInfo onReceiveContent(@NonNull View view, @NonNull ContentInfo contentInfo) {
            c g10 = c.g(contentInfo);
            c a10 = this.f4807a.a(view, g10);
            if (a10 == null) {
                return null;
            }
            if (a10 == g10) {
                return contentInfo;
            }
            return a10.f();
        }
    }

    public interface v {
        boolean onUnhandledKeyEvent(@NonNull View view, @NonNull KeyEvent keyEvent);
    }

    static class w {

        /* renamed from: d  reason: collision with root package name */
        private static final ArrayList<WeakReference<View>> f4808d = new ArrayList<>();
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        private WeakHashMap<View, Boolean> f4809a = null;

        /* renamed from: b  reason: collision with root package name */
        private SparseArray<WeakReference<View>> f4810b = null;

        /* renamed from: c  reason: collision with root package name */
        private WeakReference<KeyEvent> f4811c = null;

        w() {
        }

        static w a(View view) {
            int i10 = t1.c.Q;
            w wVar = (w) view.getTag(i10);
            if (wVar != null) {
                return wVar;
            }
            w wVar2 = new w();
            view.setTag(i10, wVar2);
            return wVar2;
        }

        @Nullable
        private View c(View view, KeyEvent keyEvent) {
            WeakHashMap<View, Boolean> weakHashMap = this.f4809a;
            if (weakHashMap != null && weakHashMap.containsKey(view)) {
                if (view instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                        View c10 = c(viewGroup.getChildAt(childCount), keyEvent);
                        if (c10 != null) {
                            return c10;
                        }
                    }
                }
                if (e(view, keyEvent)) {
                    return view;
                }
            }
            return null;
        }

        private SparseArray<WeakReference<View>> d() {
            if (this.f4810b == null) {
                this.f4810b = new SparseArray<>();
            }
            return this.f4810b;
        }

        private boolean e(@NonNull View view, @NonNull KeyEvent keyEvent) {
            ArrayList arrayList = (ArrayList) view.getTag(t1.c.R);
            if (arrayList == null) {
                return false;
            }
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (((v) arrayList.get(size)).onUnhandledKeyEvent(view, keyEvent)) {
                    return true;
                }
            }
            return false;
        }

        private void g() {
            WeakHashMap<View, Boolean> weakHashMap = this.f4809a;
            if (weakHashMap != null) {
                weakHashMap.clear();
            }
            ArrayList<WeakReference<View>> arrayList = f4808d;
            if (!arrayList.isEmpty()) {
                synchronized (arrayList) {
                    if (this.f4809a == null) {
                        this.f4809a = new WeakHashMap<>();
                    }
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        ArrayList<WeakReference<View>> arrayList2 = f4808d;
                        View view = (View) arrayList2.get(size).get();
                        if (view == null) {
                            arrayList2.remove(size);
                        } else {
                            this.f4809a.put(view, Boolean.TRUE);
                            for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
                                this.f4809a.put((View) parent, Boolean.TRUE);
                            }
                        }
                    }
                }
            }
        }

        /* access modifiers changed from: package-private */
        public boolean b(View view, KeyEvent keyEvent) {
            if (keyEvent.getAction() == 0) {
                g();
            }
            View c10 = c(view, keyEvent);
            if (keyEvent.getAction() == 0) {
                int keyCode = keyEvent.getKeyCode();
                if (c10 != null && !KeyEvent.isModifierKey(keyCode)) {
                    d().put(keyCode, new WeakReference(c10));
                }
            }
            if (c10 != null) {
                return true;
            }
            return false;
        }

        /* access modifiers changed from: package-private */
        public boolean f(KeyEvent keyEvent) {
            int indexOfKey;
            WeakReference<KeyEvent> weakReference = this.f4811c;
            if (weakReference != null && weakReference.get() == keyEvent) {
                return false;
            }
            this.f4811c = new WeakReference<>(keyEvent);
            WeakReference weakReference2 = null;
            SparseArray<WeakReference<View>> d10 = d();
            if (keyEvent.getAction() == 1 && (indexOfKey = d10.indexOfKey(keyEvent.getKeyCode())) >= 0) {
                weakReference2 = d10.valueAt(indexOfKey);
                d10.removeAt(indexOfKey);
            }
            if (weakReference2 == null) {
                weakReference2 = d10.get(keyEvent.getKeyCode());
            }
            if (weakReference2 == null) {
                return false;
            }
            View view = (View) weakReference2.get();
            if (view != null && n0.Y(view)) {
                e(view, keyEvent);
            }
            return true;
        }
    }

    private static Rect A() {
        if (f4795e == null) {
            f4795e = new ThreadLocal<>();
        }
        Rect rect = f4795e.get();
        if (rect == null) {
            rect = new Rect();
            f4795e.set(rect);
        }
        rect.setEmpty();
        return rect;
    }

    public static void A0(@NonNull View view, @Nullable ColorStateList colorStateList) {
        boolean z10;
        int i10 = Build.VERSION.SDK_INT;
        m.q(view, colorStateList);
        if (i10 == 21) {
            Drawable background = view.getBackground();
            if (m.g(view) == null && m.h(view) == null) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (background != null && z10) {
                if (background.isStateful()) {
                    background.setState(view.getDrawableState());
                }
                h.q(view, background);
            }
        }
    }

    private static j0 B(@NonNull View view) {
        if (view instanceof j0) {
            return (j0) view;
        }
        return f4797g;
    }

    public static void B0(@NonNull View view, @Nullable PorterDuff.Mode mode) {
        boolean z10;
        int i10 = Build.VERSION.SDK_INT;
        m.r(view, mode);
        if (i10 == 21) {
            Drawable background = view.getBackground();
            if (m.g(view) == null && m.h(view) == null) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (background != null && z10) {
                if (background.isStateful()) {
                    background.setState(view.getDrawableState());
                }
                h.q(view, background);
            }
        }
    }

    public static boolean C(@NonNull View view) {
        return h.b(view);
    }

    public static void C0(@NonNull View view, @Nullable Rect rect) {
        j.c(view, rect);
    }

    public static int D(@NonNull View view) {
        return h.c(view);
    }

    public static void D0(@NonNull View view, float f10) {
        m.s(view, f10);
    }

    @SuppressLint({"InlinedApi"})
    public static int E(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 26) {
            return p.b(view);
        }
        return 0;
    }

    @Deprecated
    public static void E0(View view, boolean z10) {
        view.setFitsSystemWindows(z10);
    }

    public static int F(@NonNull View view) {
        return i.d(view);
    }

    public static void F0(@NonNull View view, boolean z10) {
        h.r(view, z10);
    }

    public static int G(@NonNull View view) {
        return h.d(view);
    }

    public static void G0(@NonNull View view, int i10) {
        h.s(view, i10);
    }

    public static int H(@NonNull View view) {
        return h.e(view);
    }

    public static void H0(@NonNull View view, int i10) {
        if (Build.VERSION.SDK_INT >= 26) {
            p.l(view, i10);
        }
    }

    @Nullable
    public static String[] I(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 31) {
            return t.a(view);
        }
        return (String[]) view.getTag(t1.c.N);
    }

    public static void I0(@NonNull View view, int i10) {
        i.h(view, i10);
    }

    public static int J(@NonNull View view) {
        return i.e(view);
    }

    public static void J0(@NonNull View view, @Nullable h0 h0Var) {
        m.u(view, h0Var);
    }

    public static int K(@NonNull View view) {
        return i.f(view);
    }

    public static void K0(@NonNull View view, int i10, int i11, int i12, int i13) {
        i.k(view, i10, i11, i12, i13);
    }

    @Nullable
    public static ViewParent L(@NonNull View view) {
        return h.f(view);
    }

    public static void L0(@NonNull View view, @Nullable l0 l0Var) {
        Object obj;
        if (Build.VERSION.SDK_INT >= 24) {
            if (l0Var != null) {
                obj = l0Var.a();
            } else {
                obj = null;
            }
            o.d(view, (PointerIcon) obj);
        }
    }

    @Nullable
    public static x2 M(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 23) {
            return n.a(view);
        }
        return m.j(view);
    }

    public static void M0(@NonNull View view, boolean z10) {
        u0().g(view, Boolean.valueOf(z10));
    }

    @Nullable
    public static CharSequence N(@NonNull View view) {
        return U0().f(view);
    }

    public static void N0(@NonNull View view, int i10, int i11) {
        if (Build.VERSION.SDK_INT >= 23) {
            n.d(view, i10, i11);
        }
    }

    @Nullable
    public static String O(@NonNull View view) {
        return m.k(view);
    }

    public static void O0(@NonNull View view, @Nullable CharSequence charSequence) {
        U0().g(view, charSequence);
    }

    public static float P(@NonNull View view) {
        return m.l(view);
    }

    public static void P0(@NonNull View view, @Nullable String str) {
        m.v(view, str);
    }

    @Deprecated
    @Nullable
    public static g3 Q(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            return s.b(view);
        }
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                Window window = ((Activity) context).getWindow();
                if (window != null) {
                    return t2.a(window, view);
                }
                return null;
            }
        }
        return null;
    }

    public static void Q0(@NonNull View view, float f10) {
        m.w(view, f10);
    }

    @Deprecated
    public static int R(@NonNull View view) {
        return h.g(view);
    }

    private static void R0(View view) {
        if (D(view) == 0) {
            G0(view, 1);
        }
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            if (D((View) parent) == 4) {
                G0(view, 2);
                return;
            }
        }
    }

    public static float S(@NonNull View view) {
        return m.m(view);
    }

    public static void S0(@NonNull View view, @Nullable v2.b bVar) {
        v2.d(view, bVar);
    }

    public static boolean T(@NonNull View view) {
        return p(view) != null;
    }

    public static void T0(@NonNull View view, float f10) {
        m.x(view, f10);
    }

    public static boolean U(@NonNull View view) {
        return g.a(view);
    }

    private static f<CharSequence> U0() {
        return new c(t1.c.P, CharSequence.class, 64, 30);
    }

    public static boolean V(@NonNull View view) {
        return h.h(view);
    }

    public static void V0(@NonNull View view) {
        m.z(view);
    }

    public static boolean W(@NonNull View view) {
        return h.i(view);
    }

    private static void W0(View view) {
        float translationY = view.getTranslationY();
        view.setTranslationY(1.0f + translationY);
        view.setTranslationY(translationY);
    }

    public static boolean X(@NonNull View view) {
        Boolean f10 = b().f(view);
        if (f10 == null || !f10.booleanValue()) {
            return false;
        }
        return true;
    }

    public static boolean Y(@NonNull View view) {
        return k.b(view);
    }

    public static boolean Z(@NonNull View view) {
        return k.c(view);
    }

    public static boolean a0(@NonNull View view) {
        return m.p(view);
    }

    private static f<Boolean> b() {
        return new d(t1.c.J, Boolean.class, 28);
    }

    public static boolean b0(@NonNull View view) {
        return i.g(view);
    }

    public static int c(@NonNull View view, @NonNull CharSequence charSequence, @NonNull androidx.core.view.accessibility.o oVar) {
        int u10 = u(view, charSequence);
        if (u10 != -1) {
            d(view, new l.a(u10, charSequence, oVar));
        }
        return u10;
    }

    public static boolean c0(@NonNull View view) {
        Boolean f10 = u0().f(view);
        if (f10 == null || !f10.booleanValue()) {
            return false;
        }
        return true;
    }

    private static void d(@NonNull View view, @NonNull l.a aVar) {
        m(view);
        q0(aVar.b(), view);
        t(view).add(aVar);
        e0(view, 0);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ c d0(c cVar) {
        return cVar;
    }

    @NonNull
    public static p2 e(@NonNull View view) {
        if (f4792b == null) {
            f4792b = new WeakHashMap<>();
        }
        p2 p2Var = f4792b.get(view);
        if (p2Var != null) {
            return p2Var;
        }
        p2 p2Var2 = new p2(view);
        f4792b.put(view, p2Var2);
        return p2Var2;
    }

    @RequiresApi
    static void e0(View view, int i10) {
        boolean z10;
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            if (s(view) == null || !view.isShown() || view.getWindowVisibility() != 0) {
                z10 = false;
            } else {
                z10 = true;
            }
            int i11 = 32;
            if (r(view) != 0 || z10) {
                AccessibilityEvent obtain = AccessibilityEvent.obtain();
                if (!z10) {
                    i11 = 2048;
                }
                obtain.setEventType(i11);
                k.g(obtain, i10);
                if (z10) {
                    obtain.getText().add(s(view));
                    R0(view);
                }
                view.sendAccessibilityEventUnchecked(obtain);
            } else if (i10 == 32) {
                AccessibilityEvent obtain2 = AccessibilityEvent.obtain();
                view.onInitializeAccessibilityEvent(obtain2);
                obtain2.setEventType(32);
                k.g(obtain2, i10);
                obtain2.setSource(view);
                view.onPopulateAccessibilityEvent(obtain2);
                obtain2.getText().add(s(view));
                accessibilityManager.sendAccessibilityEvent(obtain2);
            } else if (view.getParent() != null) {
                try {
                    k.e(view.getParent(), view, view, i10);
                } catch (AbstractMethodError e10) {
                    Log.e("ViewCompat", view.getParent().getClass().getSimpleName() + " does not fully implement ViewParent", e10);
                }
            }
        }
    }

    private static void f(View view, int i10) {
        view.offsetLeftAndRight(i10);
        if (view.getVisibility() == 0) {
            W0(view);
            ViewParent parent = view.getParent();
            if (parent instanceof View) {
                W0((View) parent);
            }
        }
    }

    public static void f0(@NonNull View view, int i10) {
        if (Build.VERSION.SDK_INT >= 23) {
            view.offsetLeftAndRight(i10);
            return;
        }
        Rect A = A();
        boolean z10 = false;
        ViewParent parent = view.getParent();
        if (parent instanceof View) {
            View view2 = (View) parent;
            A.set(view2.getLeft(), view2.getTop(), view2.getRight(), view2.getBottom());
            z10 = !A.intersects(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
        f(view, i10);
        if (z10 && A.intersect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom())) {
            ((View) parent).invalidate(A);
        }
    }

    private static void g(View view, int i10) {
        view.offsetTopAndBottom(i10);
        if (view.getVisibility() == 0) {
            W0(view);
            ViewParent parent = view.getParent();
            if (parent instanceof View) {
                W0((View) parent);
            }
        }
    }

    public static void g0(@NonNull View view, int i10) {
        if (Build.VERSION.SDK_INT >= 23) {
            view.offsetTopAndBottom(i10);
            return;
        }
        Rect A = A();
        boolean z10 = false;
        ViewParent parent = view.getParent();
        if (parent instanceof View) {
            View view2 = (View) parent;
            A.set(view2.getLeft(), view2.getTop(), view2.getRight(), view2.getBottom());
            z10 = !A.intersects(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
        g(view, i10);
        if (z10 && A.intersect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom())) {
            ((View) parent).invalidate(A);
        }
    }

    @NonNull
    public static x2 h(@NonNull View view, @NonNull x2 x2Var, @NonNull Rect rect) {
        return m.b(view, x2Var, rect);
    }

    @NonNull
    public static x2 h0(@NonNull View view, @NonNull x2 x2Var) {
        WindowInsets v10 = x2Var.v();
        if (v10 != null) {
            WindowInsets b10 = l.b(view, v10);
            if (!b10.equals(v10)) {
                return x2.x(b10, view);
            }
        }
        return x2Var;
    }

    @NonNull
    public static x2 i(@NonNull View view, @NonNull x2 x2Var) {
        WindowInsets v10 = x2Var.v();
        if (v10 != null) {
            WindowInsets a10 = l.a(view, v10);
            if (!a10.equals(v10)) {
                return x2.x(a10, view);
            }
        }
        return x2Var;
    }

    public static void i0(@NonNull View view, @NonNull androidx.core.view.accessibility.l lVar) {
        view.onInitializeAccessibilityNodeInfo(lVar.F0());
    }

    static boolean j(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        return w.a(view).b(view, keyEvent);
    }

    private static f<CharSequence> j0() {
        return new b(t1.c.K, CharSequence.class, 8, 28);
    }

    static boolean k(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        return w.a(view).f(keyEvent);
    }

    public static boolean k0(@NonNull View view, int i10, @Nullable Bundle bundle) {
        return h.j(view, i10, bundle);
    }

    public static void l(@NonNull View view) {
        m(view);
    }

    @Nullable
    public static c l0(@NonNull View view, @NonNull c cVar) {
        if (Log.isLoggable("ViewCompat", 3)) {
            Log.d("ViewCompat", "performReceiveContent: " + cVar + ", view=" + view.getClass().getSimpleName() + "[" + view.getId() + "]");
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return t.b(view, cVar);
        }
        i0 i0Var = (i0) view.getTag(t1.c.M);
        if (i0Var == null) {
            return B(view).onReceiveContent(cVar);
        }
        c a10 = i0Var.a(view, cVar);
        if (a10 == null) {
            return null;
        }
        return B(view).onReceiveContent(a10);
    }

    static void m(@NonNull View view) {
        a o10 = o(view);
        if (o10 == null) {
            o10 = new a();
        }
        v0(view, o10);
    }

    public static void m0(@NonNull View view) {
        h.k(view);
    }

    public static int n() {
        return i.a();
    }

    public static void n0(@NonNull View view, @NonNull Runnable runnable) {
        h.m(view, runnable);
    }

    @Nullable
    public static a o(@NonNull View view) {
        View.AccessibilityDelegate p10 = p(view);
        if (p10 == null) {
            return null;
        }
        if (p10 instanceof a.C0051a) {
            return ((a.C0051a) p10).f4685a;
        }
        return new a(p10);
    }

    @SuppressLint({"LambdaLast"})
    public static void o0(@NonNull View view, @NonNull Runnable runnable, long j10) {
        h.n(view, runnable, j10);
    }

    @Nullable
    private static View.AccessibilityDelegate p(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 29) {
            return r.a(view);
        }
        return q(view);
    }

    public static void p0(@NonNull View view, int i10) {
        q0(i10, view);
        e0(view, 0);
    }

    @Nullable
    private static View.AccessibilityDelegate q(@NonNull View view) {
        if (f4794d) {
            return null;
        }
        if (f4793c == null) {
            try {
                Field declaredField = View.class.getDeclaredField("mAccessibilityDelegate");
                f4793c = declaredField;
                declaredField.setAccessible(true);
            } catch (Throwable unused) {
                f4794d = true;
                return null;
            }
        }
        try {
            Object obj = f4793c.get(view);
            if (obj instanceof View.AccessibilityDelegate) {
                return (View.AccessibilityDelegate) obj;
            }
            return null;
        } catch (Throwable unused2) {
            f4794d = true;
            return null;
        }
    }

    private static void q0(int i10, View view) {
        List<l.a> t10 = t(view);
        for (int i11 = 0; i11 < t10.size(); i11++) {
            if (t10.get(i11).b() == i10) {
                t10.remove(i11);
                return;
            }
        }
    }

    public static int r(@NonNull View view) {
        return k.a(view);
    }

    public static void r0(@NonNull View view, @NonNull l.a aVar, @Nullable CharSequence charSequence, @Nullable androidx.core.view.accessibility.o oVar) {
        if (oVar == null && charSequence == null) {
            p0(view, aVar.b());
        } else {
            d(view, aVar.a(charSequence, oVar));
        }
    }

    @Nullable
    public static CharSequence s(@NonNull View view) {
        return j0().f(view);
    }

    public static void s0(@NonNull View view) {
        l.c(view);
    }

    private static List<l.a> t(View view) {
        int i10 = t1.c.H;
        ArrayList arrayList = (ArrayList) view.getTag(i10);
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        view.setTag(i10, arrayList2);
        return arrayList2;
    }

    public static void t0(@NonNull View view, @SuppressLint({"ContextFirst"}) @NonNull Context context, @NonNull int[] iArr, @Nullable AttributeSet attributeSet, @NonNull TypedArray typedArray, int i10, int i11) {
        if (Build.VERSION.SDK_INT >= 29) {
            r.c(view, context, iArr, attributeSet, typedArray, i10, i11);
        }
    }

    private static int u(View view, @NonNull CharSequence charSequence) {
        boolean z10;
        List<l.a> t10 = t(view);
        for (int i10 = 0; i10 < t10.size(); i10++) {
            if (TextUtils.equals(charSequence, t10.get(i10).c())) {
                return t10.get(i10).b();
            }
        }
        int i11 = 0;
        int i12 = -1;
        while (true) {
            int[] iArr = f4796f;
            if (i11 >= iArr.length || i12 != -1) {
                return i12;
            }
            int i13 = iArr[i11];
            boolean z11 = true;
            for (int i14 = 0; i14 < t10.size(); i14++) {
                if (t10.get(i14).b() != i13) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                z11 &= z10;
            }
            if (z11) {
                i12 = i13;
            }
            i11++;
        }
        return i12;
    }

    private static f<Boolean> u0() {
        return new a(t1.c.O, Boolean.class, 28);
    }

    @Nullable
    public static ColorStateList v(@NonNull View view) {
        return m.g(view);
    }

    public static void v0(@NonNull View view, @Nullable a aVar) {
        View.AccessibilityDelegate accessibilityDelegate;
        if (aVar == null && (p(view) instanceof a.C0051a)) {
            aVar = new a();
        }
        if (aVar == null) {
            accessibilityDelegate = null;
        } else {
            accessibilityDelegate = aVar.getBridge();
        }
        view.setAccessibilityDelegate(accessibilityDelegate);
    }

    @Nullable
    public static PorterDuff.Mode w(@NonNull View view) {
        return m.h(view);
    }

    public static void w0(@NonNull View view, boolean z10) {
        b().g(view, Boolean.valueOf(z10));
    }

    @Nullable
    public static Rect x(@NonNull View view) {
        return j.a(view);
    }

    public static void x0(@NonNull View view, int i10) {
        k.f(view, i10);
    }

    @Nullable
    public static Display y(@NonNull View view) {
        return i.b(view);
    }

    public static void y0(@NonNull View view, @Nullable CharSequence charSequence) {
        j0().g(view, charSequence);
        if (charSequence != null) {
            f4798h.a(view);
        } else {
            f4798h.d(view);
        }
    }

    public static float z(@NonNull View view) {
        return m.i(view);
    }

    public static void z0(@NonNull View view, @Nullable Drawable drawable) {
        h.q(view, drawable);
    }
}
