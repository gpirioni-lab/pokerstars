package com.pokerstars.casinog.views;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import ld.t1;
import org.jetbrains.annotations.NotNull;

public final class AspectRatioImageView extends AppCompatImageView {

    /* renamed from: a  reason: collision with root package name */
    private final int f30451a;

    /* renamed from: b  reason: collision with root package name */
    private final int f30452b = 1;

    /* renamed from: c  reason: collision with root package name */
    private final float f30453c = 1.0f;

    /* renamed from: d  reason: collision with root package name */
    private final int f30454d;

    /* renamed from: e  reason: collision with root package name */
    private float f30455e;

    /* renamed from: f  reason: collision with root package name */
    private int f30456f;

    public AspectRatioImageView(@NotNull Context context, @NotNull AttributeSet attributeSet) {
        super(context, attributeSet);
        int i10 = this.f30451a;
        this.f30454d = i10;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, t1.f26776v);
        try {
            setAspectRatio(obtainStyledAttributes.getFloat(t1.f26780w, 1.0f));
            this.f30456f = obtainStyledAttributes.getInt(t1.f26784x, i10);
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    private final int c(int i10, double d10) {
        if (d10 == 0.0d) {
            return 0;
        }
        return c.a(((double) i10) / d10);
    }

    private final int d(int i10, double d10) {
        return c.a(((double) i10) * d10);
    }

    public final float getAspectRatio() {
        return this.f30455e;
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        int i12;
        int i13;
        super.onMeasure(i10, i11);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        boolean z10 = false;
        if (this.f30456f == this.f30451a) {
            int c10 = c(measuredWidth, (double) this.f30455e);
            i12 = getMaxHeight();
            if (1 <= i12 && i12 < c10) {
                z10 = true;
            }
            if (z10) {
                i13 = d(i12, (double) this.f30455e);
            } else {
                i12 = c10;
                i13 = measuredWidth;
            }
        } else {
            i13 = d(measuredHeight, (double) this.f30455e);
            int maxWidth = getMaxWidth();
            if (1 <= maxWidth && maxWidth < i13) {
                z10 = true;
            }
            if (z10) {
                int i14 = maxWidth;
                i12 = c(maxWidth, (double) this.f30455e);
                i13 = i14;
            } else {
                i12 = measuredHeight;
            }
        }
        if (measuredWidth != i13 || measuredHeight != i12) {
            setMeasuredDimension(i13, i12);
        }
    }

    public final void setAspectRatio(float f10) {
        this.f30455e = f10;
        invalidate();
    }
}
