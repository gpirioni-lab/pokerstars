package com.pokerstars.casinog.views;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import we.g0;

public class ImageViewWithNudge extends AppCompatImageView {

    /* renamed from: a  reason: collision with root package name */
    private boolean f30531a;

    /* renamed from: b  reason: collision with root package name */
    private Drawable f30532b;

    /* renamed from: c  reason: collision with root package name */
    private int f30533c;

    /* renamed from: d  reason: collision with root package name */
    private float f30534d;

    /* renamed from: e  reason: collision with root package name */
    private float f30535e;

    /* renamed from: f  reason: collision with root package name */
    private int f30536f;

    /* renamed from: g  reason: collision with root package name */
    private int f30537g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f30538h;

    public ImageViewWithNudge(@NotNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ImageViewWithNudge(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    private final void c() {
        Rect bounds;
        Drawable drawable = this.f30532b;
        if (!(drawable == null || (bounds = drawable.getBounds()) == null)) {
            int i10 = this.f30533c;
            bounds.set(0, 0, i10, i10);
        }
        invalidate();
    }

    public void draw(@NotNull Canvas canvas) {
        float f10;
        float f11;
        super.draw(canvas);
        if (this.f30531a) {
            if (this.f30538h) {
                f10 = (float) (getWidth() - this.f30533c);
            } else {
                f10 = (((float) getWidth()) * this.f30534d) - (((float) this.f30533c) / 2.0f);
            }
            float f12 = f10 + ((float) this.f30536f);
            if (this.f30538h) {
                f11 = 0.0f;
            } else {
                f11 = (((float) getHeight()) * this.f30535e) - (((float) this.f30533c) / 2.0f);
            }
            canvas.translate(f12, f11 + ((float) this.f30537g));
            Drawable drawable = this.f30532b;
            if (drawable != null) {
                drawable.draw(canvas);
            }
        }
    }

    public final boolean getAlignNudgeTopRight() {
        return this.f30538h;
    }

    public final Drawable getNudgeDrawable() {
        return this.f30532b;
    }

    public final boolean getNudgeVisible() {
        return this.f30531a;
    }

    public final int getRightOffsetDp() {
        return this.f30536f;
    }

    public final int getSize() {
        return this.f30533c;
    }

    public final int getTopOffsetDp() {
        return this.f30537g;
    }

    public final float getXPercent() {
        return this.f30534d;
    }

    public final float getYPercent() {
        return this.f30535e;
    }

    public final void setAlignNudgeTopRight(boolean z10) {
        this.f30538h = z10;
        c();
    }

    public final void setNudgeDrawable(Drawable drawable) {
        this.f30532b = drawable;
        c();
    }

    public final void setNudgeVisible(boolean z10) {
        this.f30531a = z10;
        c();
    }

    public final void setRightOffsetDp(int i10) {
        this.f30536f = g0.e(getContext(), (float) i10);
        c();
    }

    public final void setSize(int i10) {
        this.f30533c = g0.e(getContext(), (float) i10);
        c();
    }

    public final void setTopOffsetDp(int i10) {
        this.f30537g = g0.e(getContext(), (float) i10);
        c();
    }

    public final void setXPercent(float f10) {
        this.f30534d = f10;
        c();
    }

    public final void setYPercent(float f10) {
        this.f30535e = f10;
        c();
    }

    public ImageViewWithNudge(@NotNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }
}
