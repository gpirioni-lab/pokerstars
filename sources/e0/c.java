package e0;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import androidx.annotation.Nullable;
import androidx.core.graphics.drawable.a;

public class c extends Drawable implements Drawable.Callback {

    /* renamed from: a  reason: collision with root package name */
    private Drawable f11094a;

    public c(Drawable drawable) {
        a(drawable);
    }

    public void a(@Nullable Drawable drawable) {
        Drawable drawable2 = this.f11094a;
        if (drawable2 != null) {
            drawable2.setCallback((Drawable.Callback) null);
        }
        this.f11094a = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
    }

    public void draw(Canvas canvas) {
        this.f11094a.draw(canvas);
    }

    public int getChangingConfigurations() {
        return this.f11094a.getChangingConfigurations();
    }

    public Drawable getCurrent() {
        return this.f11094a.getCurrent();
    }

    public int getIntrinsicHeight() {
        return this.f11094a.getIntrinsicHeight();
    }

    public int getIntrinsicWidth() {
        return this.f11094a.getIntrinsicWidth();
    }

    public int getMinimumHeight() {
        return this.f11094a.getMinimumHeight();
    }

    public int getMinimumWidth() {
        return this.f11094a.getMinimumWidth();
    }

    public int getOpacity() {
        return this.f11094a.getOpacity();
    }

    public boolean getPadding(Rect rect) {
        return this.f11094a.getPadding(rect);
    }

    public int[] getState() {
        return this.f11094a.getState();
    }

    public Region getTransparentRegion() {
        return this.f11094a.getTransparentRegion();
    }

    public void invalidateDrawable(Drawable drawable) {
        invalidateSelf();
    }

    public boolean isAutoMirrored() {
        return a.h(this.f11094a);
    }

    public boolean isStateful() {
        return this.f11094a.isStateful();
    }

    public void jumpToCurrentState() {
        this.f11094a.jumpToCurrentState();
    }

    /* access modifiers changed from: protected */
    public void onBoundsChange(Rect rect) {
        this.f11094a.setBounds(rect);
    }

    /* access modifiers changed from: protected */
    public boolean onLevelChange(int i10) {
        return this.f11094a.setLevel(i10);
    }

    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j10) {
        scheduleSelf(runnable, j10);
    }

    public void setAlpha(int i10) {
        this.f11094a.setAlpha(i10);
    }

    public void setAutoMirrored(boolean z10) {
        a.j(this.f11094a, z10);
    }

    public void setChangingConfigurations(int i10) {
        this.f11094a.setChangingConfigurations(i10);
    }

    public void setColorFilter(ColorFilter colorFilter) {
        this.f11094a.setColorFilter(colorFilter);
    }

    public void setDither(boolean z10) {
        this.f11094a.setDither(z10);
    }

    public void setFilterBitmap(boolean z10) {
        this.f11094a.setFilterBitmap(z10);
    }

    public void setHotspot(float f10, float f11) {
        a.k(this.f11094a, f10, f11);
    }

    public void setHotspotBounds(int i10, int i11, int i12, int i13) {
        a.l(this.f11094a, i10, i11, i12, i13);
    }

    public boolean setState(int[] iArr) {
        return this.f11094a.setState(iArr);
    }

    public void setTint(int i10) {
        a.n(this.f11094a, i10);
    }

    public void setTintList(ColorStateList colorStateList) {
        a.o(this.f11094a, colorStateList);
    }

    public void setTintMode(PorterDuff.Mode mode) {
        a.p(this.f11094a, mode);
    }

    public boolean setVisible(boolean z10, boolean z11) {
        return super.setVisible(z10, z11) || this.f11094a.setVisible(z10, z11);
    }

    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        unscheduleSelf(runnable);
    }
}
