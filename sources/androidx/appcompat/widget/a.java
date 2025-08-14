package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.n0;
import androidx.core.view.p2;
import androidx.core.view.q2;
import c0.j;

abstract class a extends ViewGroup {

    /* renamed from: a  reason: collision with root package name */
    protected final C0017a f1176a;

    /* renamed from: b  reason: collision with root package name */
    protected final Context f1177b;

    /* renamed from: c  reason: collision with root package name */
    protected ActionMenuView f1178c;

    /* renamed from: d  reason: collision with root package name */
    protected c f1179d;

    /* renamed from: e  reason: collision with root package name */
    protected int f1180e;

    /* renamed from: f  reason: collision with root package name */
    protected p2 f1181f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f1182g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f1183h;

    /* renamed from: androidx.appcompat.widget.a$a  reason: collision with other inner class name */
    protected class C0017a implements q2 {

        /* renamed from: a  reason: collision with root package name */
        private boolean f1184a = false;

        /* renamed from: b  reason: collision with root package name */
        int f1185b;

        protected C0017a() {
        }

        public void a(View view) {
            this.f1184a = true;
        }

        public void b(View view) {
            if (!this.f1184a) {
                a aVar = a.this;
                aVar.f1181f = null;
                a.super.setVisibility(this.f1185b);
            }
        }

        public void c(View view) {
            a.super.setVisibility(0);
            this.f1184a = false;
        }

        public C0017a d(p2 p2Var, int i10) {
            a.this.f1181f = p2Var;
            this.f1185b = i10;
            return this;
        }
    }

    a(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    protected static int d(int i10, int i11, boolean z10) {
        return z10 ? i10 - i11 : i10 + i11;
    }

    /* access modifiers changed from: protected */
    public int c(View view, int i10, int i11, int i12) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i10, Integer.MIN_VALUE), i11);
        return Math.max(0, (i10 - view.getMeasuredWidth()) - i12);
    }

    /* access modifiers changed from: protected */
    public int e(View view, int i10, int i11, int i12, boolean z10) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i13 = i11 + ((i12 - measuredHeight) / 2);
        if (z10) {
            view.layout(i10 - measuredWidth, i13, i10, measuredHeight + i13);
        } else {
            view.layout(i10, i13, i10 + measuredWidth, measuredHeight + i13);
        }
        if (z10) {
            return -measuredWidth;
        }
        return measuredWidth;
    }

    public p2 f(int i10, long j10) {
        p2 p2Var = this.f1181f;
        if (p2Var != null) {
            p2Var.c();
        }
        if (i10 == 0) {
            if (getVisibility() != 0) {
                setAlpha(0.0f);
            }
            p2 b10 = n0.e(this).b(1.0f);
            b10.f(j10);
            b10.h(this.f1176a.d(b10, i10));
            return b10;
        }
        p2 b11 = n0.e(this).b(0.0f);
        b11.f(j10);
        b11.h(this.f1176a.d(b11, i10));
        return b11;
    }

    public int getAnimatedVisibility() {
        if (this.f1181f != null) {
            return this.f1176a.f1185b;
        }
        return getVisibility();
    }

    public int getContentHeight() {
        return this.f1180e;
    }

    /* access modifiers changed from: protected */
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes((AttributeSet) null, j.f8351a, c0.a.f8211c, 0);
        setContentHeight(obtainStyledAttributes.getLayoutDimension(j.f8398j, 0));
        obtainStyledAttributes.recycle();
        c cVar = this.f1179d;
        if (cVar != null) {
            cVar.x(configuration);
        }
    }

    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f1183h = false;
        }
        if (!this.f1183h) {
            boolean onHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !onHoverEvent) {
                this.f1183h = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.f1183h = false;
        }
        return true;
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f1182g = false;
        }
        if (!this.f1182g) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !onTouchEvent) {
                this.f1182g = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.f1182g = false;
        }
        return true;
    }

    public void setContentHeight(int i10) {
        this.f1180e = i10;
        requestLayout();
    }

    public void setVisibility(int i10) {
        if (i10 != getVisibility()) {
            p2 p2Var = this.f1181f;
            if (p2Var != null) {
                p2Var.c();
            }
            super.setVisibility(i10);
        }
    }

    a(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f1176a = new C0017a();
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(c0.a.f8209a, typedValue, true) || typedValue.resourceId == 0) {
            this.f1177b = context;
        } else {
            this.f1177b = new ContextThemeWrapper(context, typedValue.resourceId);
        }
    }
}
