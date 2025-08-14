package androidx.fragment.app;

import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import androidx.annotation.RequiresApi;
import androidx.core.view.n0;
import androidx.core.view.x2;
import j2.c;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public final class FragmentContainerView extends FrameLayout {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final List<View> f5565a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final List<View> f5566b;

    /* renamed from: c  reason: collision with root package name */
    private View.OnApplyWindowInsetsListener f5567c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f5568d;

    @RequiresApi
    public static final class a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final a f5569a = new a();

        private a() {
        }

        @NotNull
        public final WindowInsets a(@NotNull View.OnApplyWindowInsetsListener onApplyWindowInsetsListener, @NotNull View view, @NotNull WindowInsets windowInsets) {
            return onApplyWindowInsetsListener.onApplyWindowInsets(view, windowInsets);
        }
    }

    public FragmentContainerView(@NotNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ FragmentContainerView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    private final void a(View view) {
        if (this.f5566b.contains(view)) {
            this.f5565a.add(view);
        }
    }

    public void addView(@NotNull View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (FragmentManager.I0(view) != null) {
            super.addView(view, i10, layoutParams);
            return;
        }
        throw new IllegalStateException(("Views added to a FragmentContainerView must be associated with a Fragment. View " + view + " is not associated with a Fragment.").toString());
    }

    @RequiresApi
    @NotNull
    public WindowInsets dispatchApplyWindowInsets(@NotNull WindowInsets windowInsets) {
        x2 x2Var;
        x2 w10 = x2.w(windowInsets);
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = this.f5567c;
        if (onApplyWindowInsetsListener != null) {
            x2Var = x2.w(a.f5569a.a(onApplyWindowInsetsListener, this, windowInsets));
        } else {
            x2Var = n0.h0(this, w10);
        }
        if (!x2Var.p()) {
            int childCount = getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                n0.i(getChildAt(i10), x2Var);
            }
        }
        return windowInsets;
    }

    /* access modifiers changed from: protected */
    public void dispatchDraw(@NotNull Canvas canvas) {
        if (this.f5568d) {
            for (View drawChild : this.f5565a) {
                super.drawChild(canvas, drawChild, getDrawingTime());
            }
        }
        super.dispatchDraw(canvas);
    }

    /* access modifiers changed from: protected */
    public boolean drawChild(@NotNull Canvas canvas, @NotNull View view, long j10) {
        if (!this.f5568d || !(!this.f5565a.isEmpty()) || !this.f5565a.contains(view)) {
            return super.drawChild(canvas, view, j10);
        }
        return false;
    }

    public void endViewTransition(@NotNull View view) {
        this.f5566b.remove(view);
        if (this.f5565a.remove(view)) {
            this.f5568d = true;
        }
        super.endViewTransition(view);
    }

    public final <F extends Fragment> F getFragment() {
        return FragmentManager.p0(this).m0(getId());
    }

    @RequiresApi
    @NotNull
    public WindowInsets onApplyWindowInsets(@NotNull WindowInsets windowInsets) {
        return windowInsets;
    }

    public void removeAllViewsInLayout() {
        int childCount = getChildCount();
        while (true) {
            childCount--;
            if (-1 < childCount) {
                a(getChildAt(childCount));
            } else {
                super.removeAllViewsInLayout();
                return;
            }
        }
    }

    public void removeView(@NotNull View view) {
        a(view);
        super.removeView(view);
    }

    public void removeViewAt(int i10) {
        a(getChildAt(i10));
        super.removeViewAt(i10);
    }

    public void removeViewInLayout(@NotNull View view) {
        a(view);
        super.removeViewInLayout(view);
    }

    public void removeViews(int i10, int i11) {
        int i12 = i10 + i11;
        for (int i13 = i10; i13 < i12; i13++) {
            a(getChildAt(i13));
        }
        super.removeViews(i10, i11);
    }

    public void removeViewsInLayout(int i10, int i11) {
        int i12 = i10 + i11;
        for (int i13 = i10; i13 < i12; i13++) {
            a(getChildAt(i13));
        }
        super.removeViewsInLayout(i10, i11);
    }

    public final void setDrawDisappearingViewsLast(boolean z10) {
        this.f5568d = z10;
    }

    public void setLayoutTransition(LayoutTransition layoutTransition) {
        throw new UnsupportedOperationException("FragmentContainerView does not support Layout Transitions or animateLayoutChanges=\"true\".");
    }

    public void setOnApplyWindowInsetsListener(@NotNull View.OnApplyWindowInsetsListener onApplyWindowInsetsListener) {
        this.f5567c = onApplyWindowInsetsListener;
    }

    public void startViewTransition(@NotNull View view) {
        if (view.getParent() == this) {
            this.f5566b.add(view);
        }
        super.startViewTransition(view);
    }

    public FragmentContainerView(@NotNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        String str;
        this.f5565a = new ArrayList();
        this.f5566b = new ArrayList();
        this.f5568d = true;
        if (attributeSet != null) {
            String classAttribute = attributeSet.getClassAttribute();
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, c.f11750e, 0, 0);
            if (classAttribute == null) {
                classAttribute = obtainStyledAttributes.getString(c.f11751f);
                str = "android:name";
            } else {
                str = "class";
            }
            obtainStyledAttributes.recycle();
            if (classAttribute != null && !isInEditMode()) {
                throw new UnsupportedOperationException("FragmentContainerView must be within a FragmentActivity to use " + str + "=\"" + classAttribute + '\"');
            }
        }
    }

    public FragmentContainerView(@NotNull Context context, @NotNull AttributeSet attributeSet, @NotNull FragmentManager fragmentManager) {
        super(context, attributeSet);
        String str;
        this.f5565a = new ArrayList();
        this.f5566b = new ArrayList();
        this.f5568d = true;
        String classAttribute = attributeSet.getClassAttribute();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, c.f11750e, 0, 0);
        classAttribute = classAttribute == null ? obtainStyledAttributes.getString(c.f11751f) : classAttribute;
        String string = obtainStyledAttributes.getString(c.f11752g);
        obtainStyledAttributes.recycle();
        int id2 = getId();
        Fragment m02 = fragmentManager.m0(id2);
        if (classAttribute != null && m02 == null) {
            if (id2 == -1) {
                if (string != null) {
                    str = " with tag " + string;
                } else {
                    str = "";
                }
                throw new IllegalStateException("FragmentContainerView must have an android:id to add Fragment " + classAttribute + str);
            }
            Fragment a10 = fragmentManager.z0().a(context.getClassLoader(), classAttribute);
            a10.onInflate(context, attributeSet, (Bundle) null);
            fragmentManager.q().v(true).d(this, a10, string).l();
        }
        fragmentManager.g1(this);
    }
}
