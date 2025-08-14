package androidx.cardview.widget;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

@RequiresApi
class d extends Drawable {

    /* renamed from: a  reason: collision with root package name */
    private float f3174a;

    /* renamed from: b  reason: collision with root package name */
    private final Paint f3175b;

    /* renamed from: c  reason: collision with root package name */
    private final RectF f3176c;

    /* renamed from: d  reason: collision with root package name */
    private final Rect f3177d;

    /* renamed from: e  reason: collision with root package name */
    private float f3178e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f3179f = false;

    /* renamed from: g  reason: collision with root package name */
    private boolean f3180g = true;

    /* renamed from: h  reason: collision with root package name */
    private ColorStateList f3181h;

    /* renamed from: i  reason: collision with root package name */
    private PorterDuffColorFilter f3182i;

    /* renamed from: j  reason: collision with root package name */
    private ColorStateList f3183j;

    /* renamed from: k  reason: collision with root package name */
    private PorterDuff.Mode f3184k = PorterDuff.Mode.SRC_IN;

    d(ColorStateList colorStateList, float f10) {
        this.f3174a = f10;
        this.f3175b = new Paint(5);
        e(colorStateList);
        this.f3176c = new RectF();
        this.f3177d = new Rect();
    }

    private PorterDuffColorFilter a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    private void e(ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        this.f3181h = colorStateList;
        this.f3175b.setColor(colorStateList.getColorForState(getState(), this.f3181h.getDefaultColor()));
    }

    private void i(Rect rect) {
        if (rect == null) {
            rect = getBounds();
        }
        this.f3176c.set((float) rect.left, (float) rect.top, (float) rect.right, (float) rect.bottom);
        this.f3177d.set(rect);
        if (this.f3179f) {
            float b10 = e.b(this.f3178e, this.f3174a, this.f3180g);
            this.f3177d.inset((int) Math.ceil((double) e.a(this.f3178e, this.f3174a, this.f3180g)), (int) Math.ceil((double) b10));
            this.f3176c.set(this.f3177d);
        }
    }

    public ColorStateList b() {
        return this.f3181h;
    }

    /* access modifiers changed from: package-private */
    public float c() {
        return this.f3178e;
    }

    public float d() {
        return this.f3174a;
    }

    public void draw(Canvas canvas) {
        boolean z10;
        Paint paint = this.f3175b;
        if (this.f3182i == null || paint.getColorFilter() != null) {
            z10 = false;
        } else {
            paint.setColorFilter(this.f3182i);
            z10 = true;
        }
        RectF rectF = this.f3176c;
        float f10 = this.f3174a;
        canvas.drawRoundRect(rectF, f10, f10, paint);
        if (z10) {
            paint.setColorFilter((ColorFilter) null);
        }
    }

    public void f(@Nullable ColorStateList colorStateList) {
        e(colorStateList);
        invalidateSelf();
    }

    /* access modifiers changed from: package-private */
    public void g(float f10, boolean z10, boolean z11) {
        if (f10 != this.f3178e || this.f3179f != z10 || this.f3180g != z11) {
            this.f3178e = f10;
            this.f3179f = z10;
            this.f3180g = z11;
            i((Rect) null);
            invalidateSelf();
        }
    }

    public int getOpacity() {
        return -3;
    }

    public void getOutline(Outline outline) {
        outline.setRoundRect(this.f3177d, this.f3174a);
    }

    /* access modifiers changed from: package-private */
    public void h(float f10) {
        if (f10 != this.f3174a) {
            this.f3174a = f10;
            i((Rect) null);
            invalidateSelf();
        }
    }

    public boolean isStateful() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2 = this.f3183j;
        if ((colorStateList2 == null || !colorStateList2.isStateful()) && (((colorStateList = this.f3181h) == null || !colorStateList.isStateful()) && !super.isStateful())) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: protected */
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        i(rect);
    }

    /* access modifiers changed from: protected */
    public boolean onStateChange(int[] iArr) {
        boolean z10;
        PorterDuff.Mode mode;
        ColorStateList colorStateList = this.f3181h;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        if (colorForState != this.f3175b.getColor()) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            this.f3175b.setColor(colorForState);
        }
        ColorStateList colorStateList2 = this.f3183j;
        if (colorStateList2 == null || (mode = this.f3184k) == null) {
            return z10;
        }
        this.f3182i = a(colorStateList2, mode);
        return true;
    }

    public void setAlpha(int i10) {
        this.f3175b.setAlpha(i10);
    }

    public void setColorFilter(ColorFilter colorFilter) {
        this.f3175b.setColorFilter(colorFilter);
    }

    public void setTintList(ColorStateList colorStateList) {
        this.f3183j = colorStateList;
        this.f3182i = a(colorStateList, this.f3184k);
        invalidateSelf();
    }

    public void setTintMode(PorterDuff.Mode mode) {
        this.f3184k = mode;
        this.f3182i = a(this.f3183j, mode);
        invalidateSelf();
    }
}
