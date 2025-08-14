package com.liveperson.infra.ui.view.ui.progress;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b#\u0010$J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0014J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0016J\u0012\u0010\u000e\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016J\b\u0010\u000f\u001a\u00020\tH\u0016R\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R*\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00148\u0000@@X\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0011\u0010\u0018\"\u0004\b\u0019\u0010\u001aR*\u0010\"\u001a\u00020\u001c2\u0006\u0010\u0015\u001a\u00020\u001c8\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b\u0016\u0010!¨\u0006%"}, d2 = {"Lcom/liveperson/infra/ui/view/ui/progress/c;", "Landroid/graphics/drawable/Drawable;", "Landroid/graphics/Rect;", "bounds", "", "onBoundsChange", "Landroid/graphics/Canvas;", "canvas", "draw", "", "alpha", "setAlpha", "Landroid/graphics/ColorFilter;", "colorFilter", "setColorFilter", "getOpacity", "Landroid/graphics/RectF;", "a", "Landroid/graphics/RectF;", "progressBounds", "Landroid/graphics/Paint;", "value", "b", "Landroid/graphics/Paint;", "()Landroid/graphics/Paint;", "setProgressPaint$ui_release", "(Landroid/graphics/Paint;)V", "progressPaint", "", "c", "F", "getCornerRadius", "()F", "(F)V", "cornerRadius", "<init>", "()V", "ui_release"}, k = 1, mv = {1, 6, 0})
public final class c extends Drawable {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final RectF f20980a = new RectF();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private Paint f20981b = new Paint(1);

    /* renamed from: c  reason: collision with root package name */
    private float f20982c;

    @NotNull
    public final Paint a() {
        return this.f20981b;
    }

    public final void b(float f10) {
        this.f20982c = f10;
        invalidateSelf();
    }

    public void draw(@NotNull Canvas canvas) {
        RectF rectF = this.f20980a;
        float f10 = this.f20982c;
        canvas.drawRoundRect(rectF, f10, f10, this.f20981b);
    }

    public int getOpacity() {
        return -1;
    }

    /* access modifiers changed from: protected */
    public void onBoundsChange(@NotNull Rect rect) {
        this.f20980a.set(rect);
        invalidateSelf();
    }

    public void setAlpha(int i10) {
        this.f20981b.setAlpha(i10);
    }

    public void setColorFilter(ColorFilter colorFilter) {
        this.f20981b.setColorFilter(colorFilter);
    }
}
