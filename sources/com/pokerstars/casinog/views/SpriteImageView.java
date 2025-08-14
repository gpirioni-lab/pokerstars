package com.pokerstars.casinog.views;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public final class SpriteImageView extends AppCompatImageView {
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public static final a f30663g = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private static final ColorFilter f30664h;
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private static final Paint f30665i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private static final Paint f30666j = new Paint();

    /* renamed from: a  reason: collision with root package name */
    private Bitmap f30667a;

    /* renamed from: b  reason: collision with root package name */
    private Rect f30668b;

    /* renamed from: c  reason: collision with root package name */
    private Rect f30669c;

    /* renamed from: d  reason: collision with root package name */
    private int f30670d;

    /* renamed from: e  reason: collision with root package name */
    private int f30671e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f30672f;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(Color.parseColor("#656565"), PorterDuff.Mode.DARKEN);
        f30664h = porterDuffColorFilter;
        Paint paint = new Paint(Color.parseColor("#656565"));
        paint.setColorFilter(porterDuffColorFilter);
        f30665i = paint;
    }

    public SpriteImageView(@NotNull Context context, @NotNull AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    private final Rect d(int i10, int i11) {
        int i12 = i10 * this.f30670d;
        int i13 = i11 * this.f30671e;
        return new Rect(i12, i13, this.f30670d + i12, this.f30671e + i13);
    }

    private final boolean e() {
        Bitmap bitmap = this.f30667a;
        if (bitmap == null || bitmap.isRecycled() || this.f30670d <= 0 || this.f30671e <= 0) {
            return false;
        }
        return true;
    }

    private final int f(int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        if (mode == 1073741824) {
            return size;
        }
        if (mode == Integer.MIN_VALUE) {
            return Math.min(i10, size);
        }
        return i10;
    }

    public static /* synthetic */ void h(SpriteImageView spriteImageView, Bitmap bitmap, int i10, int i11, int i12, int i13, boolean z10, int i14, Object obj) {
        spriteImageView.g(bitmap, i10, i11, i12, i13, (i14 & 32) != 0 ? false : z10);
    }

    public final void c() {
        if (this.f30667a != null || this.f30669c != null) {
            this.f30667a = null;
            this.f30669c = null;
            this.f30670d = 0;
            this.f30671e = 0;
            setLeft(0);
            setRight(0);
        }
    }

    public final void g(@NotNull Bitmap bitmap, int i10, int i11, int i12, int i13, boolean z10) {
        this.f30672f = z10;
        if (!bitmap.isRecycled() && i10 > 0 && i11 > 0 && i12 < i10 && i13 < i11) {
            this.f30667a = bitmap;
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            this.f30670d = width / i10;
            this.f30671e = height / i11;
            this.f30669c = d(i12, i13);
            invalidate();
        }
    }

    /* access modifiers changed from: protected */
    public void onDraw(@NotNull Canvas canvas) {
        Bitmap bitmap;
        Paint paint;
        if (e()) {
            Rect rect = this.f30668b;
            if (rect != null && (bitmap = this.f30667a) != null) {
                int saveCount = canvas.getSaveCount();
                canvas.save();
                if (getCropToPadding()) {
                    int scrollX = getScrollX();
                    int scrollY = getScrollY();
                    canvas.clipRect(getPaddingLeft() + scrollX, getPaddingTop() + scrollY, ((scrollX + getRight()) - getLeft()) - getPaddingRight(), ((scrollY + getBottom()) - getTop()) - getPaddingBottom());
                }
                Rect rect2 = this.f30669c;
                if (this.f30672f) {
                    paint = f30665i;
                } else {
                    paint = f30666j;
                }
                canvas.drawBitmap(bitmap, rect2, rect, paint);
                canvas.restoreToCount(saveCount);
                return;
            }
            return;
        }
        super.onDraw(canvas);
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        if (e()) {
            float f10 = ((float) this.f30670d) / ((float) this.f30671e);
            int size = View.MeasureSpec.getSize(i11);
            int size2 = View.MeasureSpec.getSize(i10);
            if (size2 == 0 && size == 0) {
                size2 = getPaddingRight() + this.f30670d + getPaddingLeft();
                size = this.f30671e + getPaddingTop() + getPaddingBottom();
            } else if (size2 == 0) {
                size2 = (int) (((float) size) * f10);
            } else if (size == 0) {
                size = (int) (((float) size2) / f10);
            }
            int f11 = f(size2, i10);
            int f12 = f(size, i11);
            float f13 = (float) f11;
            float f14 = (float) f12;
            float f15 = f13 / f14;
            if (f15 > f10 && f12 > 0) {
                f11 = (int) (f10 * f14);
            } else if (f15 < f10 && f10 > 0.0f) {
                f12 = (int) (f13 / f10);
            }
            setMeasuredDimension(f11, f12);
            return;
        }
        super.onMeasure(i10, i11);
    }

    /* access modifiers changed from: protected */
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        this.f30668b = new Rect(getPaddingLeft(), getPaddingTop(), (i10 - getPaddingLeft()) - getPaddingRight(), (i11 - getPaddingTop()) - getPaddingBottom());
    }
}
