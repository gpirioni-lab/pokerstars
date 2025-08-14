package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import androidx.annotation.Nullable;
import androidx.core.graphics.drawable.a;
import androidx.core.view.n0;
import c0.j;

class q0 extends k0 {

    /* renamed from: d  reason: collision with root package name */
    private final SeekBar f1441d;

    /* renamed from: e  reason: collision with root package name */
    private Drawable f1442e;

    /* renamed from: f  reason: collision with root package name */
    private ColorStateList f1443f = null;

    /* renamed from: g  reason: collision with root package name */
    private PorterDuff.Mode f1444g = null;

    /* renamed from: h  reason: collision with root package name */
    private boolean f1445h = false;

    /* renamed from: i  reason: collision with root package name */
    private boolean f1446i = false;

    q0(SeekBar seekBar) {
        super(seekBar);
        this.f1441d = seekBar;
    }

    private void f() {
        Drawable drawable = this.f1442e;
        if (drawable == null) {
            return;
        }
        if (this.f1445h || this.f1446i) {
            Drawable r10 = a.r(drawable.mutate());
            this.f1442e = r10;
            if (this.f1445h) {
                a.o(r10, this.f1443f);
            }
            if (this.f1446i) {
                a.p(this.f1442e, this.f1444g);
            }
            if (this.f1442e.isStateful()) {
                this.f1442e.setState(this.f1441d.getDrawableState());
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void c(AttributeSet attributeSet, int i10) {
        super.c(attributeSet, i10);
        Context context = this.f1441d.getContext();
        int[] iArr = j.T;
        i2 v10 = i2.v(context, attributeSet, iArr, i10, 0);
        SeekBar seekBar = this.f1441d;
        n0.t0(seekBar, seekBar.getContext(), iArr, attributeSet, v10.r(), i10, 0);
        Drawable h10 = v10.h(j.U);
        if (h10 != null) {
            this.f1441d.setThumb(h10);
        }
        j(v10.g(j.V));
        int i11 = j.X;
        if (v10.s(i11)) {
            this.f1444g = j1.e(v10.k(i11, -1), this.f1444g);
            this.f1446i = true;
        }
        int i12 = j.W;
        if (v10.s(i12)) {
            this.f1443f = v10.c(i12);
            this.f1445h = true;
        }
        v10.w();
        f();
    }

    /* access modifiers changed from: package-private */
    public void g(Canvas canvas) {
        int i10;
        if (this.f1442e != null) {
            int max = this.f1441d.getMax();
            int i11 = 1;
            if (max > 1) {
                int intrinsicWidth = this.f1442e.getIntrinsicWidth();
                int intrinsicHeight = this.f1442e.getIntrinsicHeight();
                if (intrinsicWidth >= 0) {
                    i10 = intrinsicWidth / 2;
                } else {
                    i10 = 1;
                }
                if (intrinsicHeight >= 0) {
                    i11 = intrinsicHeight / 2;
                }
                this.f1442e.setBounds(-i10, -i11, i10, i11);
                float width = ((float) ((this.f1441d.getWidth() - this.f1441d.getPaddingLeft()) - this.f1441d.getPaddingRight())) / ((float) max);
                int save = canvas.save();
                canvas.translate((float) this.f1441d.getPaddingLeft(), (float) (this.f1441d.getHeight() / 2));
                for (int i12 = 0; i12 <= max; i12++) {
                    this.f1442e.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(save);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void h() {
        Drawable drawable = this.f1442e;
        if (drawable != null && drawable.isStateful() && drawable.setState(this.f1441d.getDrawableState())) {
            this.f1441d.invalidateDrawable(drawable);
        }
    }

    /* access modifiers changed from: package-private */
    public void i() {
        Drawable drawable = this.f1442e;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    /* access modifiers changed from: package-private */
    public void j(@Nullable Drawable drawable) {
        Drawable drawable2 = this.f1442e;
        if (drawable2 != null) {
            drawable2.setCallback((Drawable.Callback) null);
        }
        this.f1442e = drawable;
        if (drawable != null) {
            drawable.setCallback(this.f1441d);
            a.m(drawable, n0.F(this.f1441d));
            if (drawable.isStateful()) {
                drawable.setState(this.f1441d.getDrawableState());
            }
            f();
        }
        this.f1441d.invalidate();
    }
}
