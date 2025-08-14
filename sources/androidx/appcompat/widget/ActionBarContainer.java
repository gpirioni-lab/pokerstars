package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.RequiresApi;
import androidx.core.view.n0;
import c0.f;
import c0.j;

public class ActionBarContainer extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    private boolean f1013a;

    /* renamed from: b  reason: collision with root package name */
    private View f1014b;

    /* renamed from: c  reason: collision with root package name */
    private View f1015c;

    /* renamed from: d  reason: collision with root package name */
    private View f1016d;

    /* renamed from: e  reason: collision with root package name */
    Drawable f1017e;

    /* renamed from: f  reason: collision with root package name */
    Drawable f1018f;

    /* renamed from: g  reason: collision with root package name */
    Drawable f1019g;

    /* renamed from: h  reason: collision with root package name */
    boolean f1020h;

    /* renamed from: i  reason: collision with root package name */
    boolean f1021i;

    /* renamed from: j  reason: collision with root package name */
    private int f1022j;

    @RequiresApi
    private static class a {
        public static void a(ActionBarContainer actionBarContainer) {
            actionBarContainer.invalidateOutline();
        }
    }

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        n0.z0(this, new b(this));
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, j.f8351a);
        this.f1017e = obtainStyledAttributes.getDrawable(j.f8357b);
        this.f1018f = obtainStyledAttributes.getDrawable(j.f8368d);
        this.f1022j = obtainStyledAttributes.getDimensionPixelSize(j.f8398j, -1);
        boolean z10 = true;
        if (getId() == f.H) {
            this.f1020h = true;
            this.f1019g = obtainStyledAttributes.getDrawable(j.f8363c);
        }
        obtainStyledAttributes.recycle();
        if (!this.f1020h ? !(this.f1017e == null && this.f1018f == null) : this.f1019g != null) {
            z10 = false;
        }
        setWillNotDraw(z10);
    }

    private int a(View view) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        return view.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    private boolean b(View view) {
        return view == null || view.getVisibility() == 8 || view.getMeasuredHeight() == 0;
    }

    /* access modifiers changed from: protected */
    public void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f1017e;
        if (drawable != null && drawable.isStateful()) {
            this.f1017e.setState(getDrawableState());
        }
        Drawable drawable2 = this.f1018f;
        if (drawable2 != null && drawable2.isStateful()) {
            this.f1018f.setState(getDrawableState());
        }
        Drawable drawable3 = this.f1019g;
        if (drawable3 != null && drawable3.isStateful()) {
            this.f1019g.setState(getDrawableState());
        }
    }

    public View getTabContainer() {
        return this.f1014b;
    }

    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f1017e;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f1018f;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.f1019g;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    public void onFinishInflate() {
        super.onFinishInflate();
        this.f1015c = findViewById(f.f8285a);
        this.f1016d = findViewById(f.f8290f);
    }

    public boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f1013a || super.onInterceptTouchEvent(motionEvent);
    }

    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        boolean z11;
        Drawable drawable;
        super.onLayout(z10, i10, i11, i12, i13);
        View view = this.f1014b;
        boolean z12 = true;
        boolean z13 = false;
        if (view == null || view.getVisibility() == 8) {
            z11 = false;
        } else {
            z11 = true;
        }
        if (!(view == null || view.getVisibility() == 8)) {
            int measuredHeight = getMeasuredHeight();
            int i14 = ((FrameLayout.LayoutParams) view.getLayoutParams()).bottomMargin;
            view.layout(i10, (measuredHeight - view.getMeasuredHeight()) - i14, i12, measuredHeight - i14);
        }
        if (this.f1020h) {
            Drawable drawable2 = this.f1019g;
            if (drawable2 != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            } else {
                z12 = false;
            }
        } else {
            if (this.f1017e != null) {
                if (this.f1015c.getVisibility() == 0) {
                    this.f1017e.setBounds(this.f1015c.getLeft(), this.f1015c.getTop(), this.f1015c.getRight(), this.f1015c.getBottom());
                } else {
                    View view2 = this.f1016d;
                    if (view2 == null || view2.getVisibility() != 0) {
                        this.f1017e.setBounds(0, 0, 0, 0);
                    } else {
                        this.f1017e.setBounds(this.f1016d.getLeft(), this.f1016d.getTop(), this.f1016d.getRight(), this.f1016d.getBottom());
                    }
                }
                z13 = true;
            }
            this.f1021i = z11;
            if (!z11 || (drawable = this.f1018f) == null) {
                z12 = z13;
            } else {
                drawable.setBounds(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            }
        }
        if (z12) {
            invalidate();
        }
    }

    public void onMeasure(int i10, int i11) {
        int i12;
        int i13;
        int i14;
        if (this.f1015c == null && View.MeasureSpec.getMode(i11) == Integer.MIN_VALUE && (i14 = this.f1022j) >= 0) {
            i11 = View.MeasureSpec.makeMeasureSpec(Math.min(i14, View.MeasureSpec.getSize(i11)), Integer.MIN_VALUE);
        }
        super.onMeasure(i10, i11);
        if (this.f1015c != null) {
            int mode = View.MeasureSpec.getMode(i11);
            View view = this.f1014b;
            if (view != null && view.getVisibility() != 8 && mode != 1073741824) {
                if (!b(this.f1015c)) {
                    i12 = a(this.f1015c);
                } else if (!b(this.f1016d)) {
                    i12 = a(this.f1016d);
                } else {
                    i12 = 0;
                }
                if (mode == Integer.MIN_VALUE) {
                    i13 = View.MeasureSpec.getSize(i11);
                } else {
                    i13 = Integer.MAX_VALUE;
                }
                setMeasuredDimension(getMeasuredWidth(), Math.min(i12 + a(this.f1014b), i13));
            }
        }
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.f1017e;
        if (drawable2 != null) {
            drawable2.setCallback((Drawable.Callback) null);
            unscheduleDrawable(this.f1017e);
        }
        this.f1017e = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            View view = this.f1015c;
            if (view != null) {
                this.f1017e.setBounds(view.getLeft(), this.f1015c.getTop(), this.f1015c.getRight(), this.f1015c.getBottom());
            }
        }
        boolean z10 = true;
        if (!this.f1020h ? !(this.f1017e == null && this.f1018f == null) : this.f1019g != null) {
            z10 = false;
        }
        setWillNotDraw(z10);
        invalidate();
        a.a(this);
    }

    public void setSplitBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f1019g;
        if (drawable3 != null) {
            drawable3.setCallback((Drawable.Callback) null);
            unscheduleDrawable(this.f1019g);
        }
        this.f1019g = drawable;
        boolean z10 = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f1020h && (drawable2 = this.f1019g) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!this.f1020h ? this.f1017e == null && this.f1018f == null : this.f1019g == null) {
            z10 = true;
        }
        setWillNotDraw(z10);
        invalidate();
        a.a(this);
    }

    public void setStackedBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f1018f;
        if (drawable3 != null) {
            drawable3.setCallback((Drawable.Callback) null);
            unscheduleDrawable(this.f1018f);
        }
        this.f1018f = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f1021i && (drawable2 = this.f1018f) != null) {
                drawable2.setBounds(this.f1014b.getLeft(), this.f1014b.getTop(), this.f1014b.getRight(), this.f1014b.getBottom());
            }
        }
        boolean z10 = true;
        if (!this.f1020h ? !(this.f1017e == null && this.f1018f == null) : this.f1019g != null) {
            z10 = false;
        }
        setWillNotDraw(z10);
        invalidate();
        a.a(this);
    }

    public void setTabContainer(a2 a2Var) {
        View view = this.f1014b;
        if (view != null) {
            removeView(view);
        }
        this.f1014b = a2Var;
        if (a2Var != null) {
            addView(a2Var);
            ViewGroup.LayoutParams layoutParams = a2Var.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -2;
            a2Var.setAllowCollapse(false);
        }
    }

    public void setTransitioning(boolean z10) {
        int i10;
        this.f1013a = z10;
        if (z10) {
            i10 = 393216;
        } else {
            i10 = 262144;
        }
        setDescendantFocusability(i10);
    }

    public void setVisibility(int i10) {
        boolean z10;
        super.setVisibility(i10);
        if (i10 == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        Drawable drawable = this.f1017e;
        if (drawable != null) {
            drawable.setVisible(z10, false);
        }
        Drawable drawable2 = this.f1018f;
        if (drawable2 != null) {
            drawable2.setVisible(z10, false);
        }
        Drawable drawable3 = this.f1019g;
        if (drawable3 != null) {
            drawable3.setVisible(z10, false);
        }
    }

    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback) {
        return null;
    }

    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i10) {
        if (i10 != 0) {
            return super.startActionModeForChild(view, callback, i10);
        }
        return null;
    }

    /* access modifiers changed from: protected */
    public boolean verifyDrawable(Drawable drawable) {
        if ((drawable != this.f1017e || this.f1020h) && ((drawable != this.f1018f || !this.f1021i) && ((drawable != this.f1019g || !this.f1020h) && !super.verifyDrawable(drawable)))) {
            return false;
        }
        return true;
    }
}
