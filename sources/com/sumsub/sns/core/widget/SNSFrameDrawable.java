package com.sumsub.sns.core.widget;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import com.sumsub.sns.core.R$id;
import kotlin.Metadata;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;
import sk.y;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B?\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006¢\u0006\u0002\u0010\nJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0004H\u0016J\b\u0010\u0014\u001a\u00020\u0010H\u0002J\u0010\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0004H\u0016J(\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u0004H\u0016J\u0012\u0010\u001c\u001a\u00020\u00102\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\u000e\u0010\u001f\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u0004J\u0016\u0010!\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u0004R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0001X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0001X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/sumsub/sns/core/widget/SNSFrameDrawable;", "Landroid/graphics/drawable/Drawable;", "frame", "fillColor", "", "paddingLeft", "", "paddingRight", "paddingTop", "paddingBottom", "(Landroid/graphics/drawable/Drawable;IFFFF)V", "border", "buffer", "Landroid/graphics/Bitmap;", "mask", "draw", "", "canvas", "Landroid/graphics/Canvas;", "getOpacity", "redrawBuffer", "setAlpha", "alpha", "setBounds", "left", "top", "right", "bottom", "setColorFilter", "colorFilter", "Landroid/graphics/ColorFilter;", "setFillColor", "color", "setStroke", "width", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SNSFrameDrawable extends Drawable {
    private final Drawable border;
    private Bitmap buffer;
    private int fillColor;
    private final Drawable mask;
    private final float paddingBottom;
    private final float paddingLeft;
    private final float paddingRight;
    private final float paddingTop;

    public SNSFrameDrawable(Drawable drawable, int i10, float f10, float f11, float f12, float f13) {
        LayerDrawable layerDrawable;
        Drawable drawable2;
        Drawable findDrawableByLayerId;
        this.fillColor = i10;
        this.paddingLeft = f10;
        this.paddingRight = f11;
        this.paddingTop = f12;
        this.paddingBottom = f13;
        boolean z10 = drawable instanceof LayerDrawable;
        LayerDrawable layerDrawable2 = null;
        if (z10) {
            layerDrawable = (LayerDrawable) drawable;
        } else {
            layerDrawable = null;
        }
        if (layerDrawable != null) {
            drawable2 = layerDrawable.findDrawableByLayerId(R$id.sns_frame_border);
        } else {
            drawable2 = null;
        }
        this.border = drawable2;
        layerDrawable2 = z10 ? (LayerDrawable) drawable : layerDrawable2;
        if (!(layerDrawable2 == null || (findDrawableByLayerId = layerDrawable2.findDrawableByLayerId(R$id.sns_frame_mask)) == null)) {
            drawable = findDrawableByLayerId;
        }
        this.mask = drawable;
    }

    private final void redrawBuffer() {
        int i10;
        Bitmap bitmap;
        Pair pair;
        int i11 = getBounds().left;
        int i12 = getBounds().right;
        int i13 = getBounds().top;
        int i14 = getBounds().bottom;
        Drawable drawable = this.mask;
        boolean z10 = true;
        if (drawable != null) {
            float c10 = m.c((((float) (i12 - i11)) - this.paddingLeft) - this.paddingRight, 0.0f);
            float c11 = m.c((((float) (i14 - i13)) - this.paddingTop) - this.paddingBottom, 0.0f);
            if (c11 / ((float) m.d(drawable.getIntrinsicHeight(), 1)) > c10 / ((float) m.d(drawable.getIntrinsicWidth(), 1))) {
                pair = y.a(Float.valueOf(c10), Float.valueOf((((float) drawable.getIntrinsicHeight()) * c10) / ((float) m.d(drawable.getIntrinsicWidth(), 1))));
            } else {
                pair = y.a(Float.valueOf((((float) drawable.getIntrinsicWidth()) * c11) / ((float) m.d(drawable.getIntrinsicHeight(), 1))), Float.valueOf(c11));
            }
            float floatValue = ((Number) pair.a()).floatValue();
            float floatValue2 = ((Number) pair.b()).floatValue();
            float f10 = (float) 2;
            float f11 = ((float) i11) + ((c10 - floatValue) / f10) + this.paddingLeft;
            float f12 = ((float) i13) + ((c11 - floatValue2) / f10) + this.paddingTop;
            drawable.setBounds((int) f11, (int) f12, (int) (f11 + floatValue), (int) (f12 + floatValue2));
            Drawable drawable2 = this.border;
            if (drawable2 != null) {
                drawable2.setBounds(drawable.getBounds());
            }
        }
        int i15 = i12 - i11;
        if (i15 > 0 && (i10 = i14 - i13) > 0) {
            Bitmap bitmap2 = this.buffer;
            if (bitmap2 == null || bitmap2.isRecycled()) {
                z10 = false;
            }
            if (z10 && (bitmap = this.buffer) != null) {
                bitmap.recycle();
            }
            Bitmap createBitmap = Bitmap.createBitmap(i15, i10, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            Drawable drawable3 = this.mask;
            if (drawable3 != null) {
                drawable3.draw(canvas);
            }
            canvas.drawColor(this.fillColor, PorterDuff.Mode.SRC_OUT);
            Drawable drawable4 = this.border;
            if (drawable4 != null) {
                drawable4.draw(canvas);
            }
            this.buffer = createBitmap;
        }
    }

    public void draw(@NotNull Canvas canvas) {
        Bitmap bitmap = this.buffer;
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, (float) getBounds().left, (float) getBounds().top, (Paint) null);
        }
    }

    public int getOpacity() {
        return -3;
    }

    public void setAlpha(int i10) {
        invalidateSelf();
    }

    public void setBounds(int i10, int i11, int i12, int i13) {
        super.setBounds(i10, i11, i12, i13);
        redrawBuffer();
    }

    public void setColorFilter(ColorFilter colorFilter) {
        invalidateSelf();
    }

    public final void setFillColor(int i10) {
        this.fillColor = i10;
        redrawBuffer();
        invalidateSelf();
    }

    public final void setStroke(int i10, int i11) {
        GradientDrawable gradientDrawable;
        Drawable drawable = this.border;
        if (drawable instanceof GradientDrawable) {
            gradientDrawable = (GradientDrawable) drawable;
        } else {
            gradientDrawable = null;
        }
        if (gradientDrawable != null) {
            gradientDrawable.setStroke(i10, i11);
        }
        redrawBuffer();
        invalidateSelf();
    }
}
