package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

class m extends Drawable implements Drawable.Callback, l, k {

    /* renamed from: g  reason: collision with root package name */
    static final PorterDuff.Mode f4487g = PorterDuff.Mode.SRC_IN;

    /* renamed from: a  reason: collision with root package name */
    private int f4488a;

    /* renamed from: b  reason: collision with root package name */
    private PorterDuff.Mode f4489b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f4490c;

    /* renamed from: d  reason: collision with root package name */
    o f4491d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f4492e;

    /* renamed from: f  reason: collision with root package name */
    Drawable f4493f;

    m(@NonNull o oVar, @Nullable Resources resources) {
        this.f4491d = oVar;
        e(resources);
    }

    @NonNull
    private o d() {
        return new o(this.f4491d);
    }

    private void e(@Nullable Resources resources) {
        Drawable.ConstantState constantState;
        o oVar = this.f4491d;
        if (oVar != null && (constantState = oVar.f4496b) != null) {
            b(constantState.newDrawable(resources));
        }
    }

    private boolean f(int[] iArr) {
        if (!c()) {
            return false;
        }
        o oVar = this.f4491d;
        ColorStateList colorStateList = oVar.f4497c;
        PorterDuff.Mode mode = oVar.f4498d;
        if (colorStateList == null || mode == null) {
            this.f4490c = false;
            clearColorFilter();
        } else {
            int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
            if (!(this.f4490c && colorForState == this.f4488a && mode == this.f4489b)) {
                setColorFilter(colorForState, mode);
                this.f4488a = colorForState;
                this.f4489b = mode;
                this.f4490c = true;
                return true;
            }
        }
        return false;
    }

    public final Drawable a() {
        return this.f4493f;
    }

    public final void b(Drawable drawable) {
        Drawable drawable2 = this.f4493f;
        if (drawable2 != null) {
            drawable2.setCallback((Drawable.Callback) null);
        }
        this.f4493f = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            setVisible(drawable.isVisible(), true);
            setState(drawable.getState());
            setLevel(drawable.getLevel());
            setBounds(drawable.getBounds());
            o oVar = this.f4491d;
            if (oVar != null) {
                oVar.f4496b = drawable.getConstantState();
            }
        }
        invalidateSelf();
    }

    /* access modifiers changed from: protected */
    public boolean c() {
        throw null;
    }

    public void draw(@NonNull Canvas canvas) {
        this.f4493f.draw(canvas);
    }

    public int getChangingConfigurations() {
        int i10;
        int changingConfigurations = super.getChangingConfigurations();
        o oVar = this.f4491d;
        if (oVar != null) {
            i10 = oVar.getChangingConfigurations();
        } else {
            i10 = 0;
        }
        return changingConfigurations | i10 | this.f4493f.getChangingConfigurations();
    }

    @Nullable
    public Drawable.ConstantState getConstantState() {
        o oVar = this.f4491d;
        if (oVar == null || !oVar.a()) {
            return null;
        }
        this.f4491d.f4495a = getChangingConfigurations();
        return this.f4491d;
    }

    @NonNull
    public Drawable getCurrent() {
        return this.f4493f.getCurrent();
    }

    public int getIntrinsicHeight() {
        return this.f4493f.getIntrinsicHeight();
    }

    public int getIntrinsicWidth() {
        return this.f4493f.getIntrinsicWidth();
    }

    @RequiresApi
    public int getLayoutDirection() {
        return a.f(this.f4493f);
    }

    public int getMinimumHeight() {
        return this.f4493f.getMinimumHeight();
    }

    public int getMinimumWidth() {
        return this.f4493f.getMinimumWidth();
    }

    public int getOpacity() {
        return this.f4493f.getOpacity();
    }

    public boolean getPadding(@NonNull Rect rect) {
        return this.f4493f.getPadding(rect);
    }

    @NonNull
    public int[] getState() {
        return this.f4493f.getState();
    }

    public Region getTransparentRegion() {
        return this.f4493f.getTransparentRegion();
    }

    public void invalidateDrawable(@NonNull Drawable drawable) {
        invalidateSelf();
    }

    @RequiresApi
    public boolean isAutoMirrored() {
        return a.h(this.f4493f);
    }

    public boolean isStateful() {
        ColorStateList colorStateList;
        o oVar;
        if (!c() || (oVar = this.f4491d) == null) {
            colorStateList = null;
        } else {
            colorStateList = oVar.f4497c;
        }
        if ((colorStateList == null || !colorStateList.isStateful()) && !this.f4493f.isStateful()) {
            return false;
        }
        return true;
    }

    public void jumpToCurrentState() {
        this.f4493f.jumpToCurrentState();
    }

    @NonNull
    public Drawable mutate() {
        Drawable.ConstantState constantState;
        if (!this.f4492e && super.mutate() == this) {
            this.f4491d = d();
            Drawable drawable = this.f4493f;
            if (drawable != null) {
                drawable.mutate();
            }
            o oVar = this.f4491d;
            if (oVar != null) {
                Drawable drawable2 = this.f4493f;
                if (drawable2 != null) {
                    constantState = drawable2.getConstantState();
                } else {
                    constantState = null;
                }
                oVar.f4496b = constantState;
            }
            this.f4492e = true;
        }
        return this;
    }

    /* access modifiers changed from: protected */
    public void onBoundsChange(Rect rect) {
        Drawable drawable = this.f4493f;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @RequiresApi
    public boolean onLayoutDirectionChanged(int i10) {
        return a.m(this.f4493f, i10);
    }

    /* access modifiers changed from: protected */
    public boolean onLevelChange(int i10) {
        return this.f4493f.setLevel(i10);
    }

    public void scheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable, long j10) {
        scheduleSelf(runnable, j10);
    }

    public void setAlpha(int i10) {
        this.f4493f.setAlpha(i10);
    }

    @RequiresApi
    public void setAutoMirrored(boolean z10) {
        a.j(this.f4493f, z10);
    }

    public void setChangingConfigurations(int i10) {
        this.f4493f.setChangingConfigurations(i10);
    }

    public void setColorFilter(ColorFilter colorFilter) {
        this.f4493f.setColorFilter(colorFilter);
    }

    public void setDither(boolean z10) {
        this.f4493f.setDither(z10);
    }

    public void setFilterBitmap(boolean z10) {
        this.f4493f.setFilterBitmap(z10);
    }

    public boolean setState(@NonNull int[] iArr) {
        boolean state = this.f4493f.setState(iArr);
        if (f(iArr) || state) {
            return true;
        }
        return false;
    }

    public void setTint(int i10) {
        setTintList(ColorStateList.valueOf(i10));
    }

    public void setTintList(ColorStateList colorStateList) {
        this.f4491d.f4497c = colorStateList;
        f(getState());
    }

    public void setTintMode(@NonNull PorterDuff.Mode mode) {
        this.f4491d.f4498d = mode;
        f(getState());
    }

    public boolean setVisible(boolean z10, boolean z11) {
        return super.setVisible(z10, z11) || this.f4493f.setVisible(z10, z11);
    }

    public void unscheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable) {
        unscheduleSelf(runnable);
    }

    m(@Nullable Drawable drawable) {
        this.f4491d = d();
        b(drawable);
    }
}
