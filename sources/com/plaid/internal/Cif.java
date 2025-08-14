package com.plaid.internal;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import id.q;
import org.jetbrains.annotations.NotNull;

/* renamed from: com.plaid.internal.if  reason: invalid class name */
public final class Cif extends Drawable {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final ValueAnimator.AnimatorUpdateListener f22388a = new q(this);
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final Paint f22389b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final Rect f22390c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public final Matrix f22391d;

    /* renamed from: e  reason: collision with root package name */
    public ValueAnimator f22392e;

    /* renamed from: f  reason: collision with root package name */
    public hf f22393f;

    public Cif() {
        Paint paint = new Paint();
        this.f22389b = paint;
        this.f22390c = new Rect();
        this.f22391d = new Matrix();
        paint.setAntiAlias(true);
    }

    public static final void a(Cif ifVar, ValueAnimator valueAnimator) {
        ifVar.invalidateSelf();
    }

    public final float a(float f10, float f11, float f12) {
        return ((f11 - f10) * f12) + f10;
    }

    /* JADX WARNING: type inference failed for: r0v3, types: [android.graphics.Shader] */
    /* JADX WARNING: type inference failed for: r7v5, types: [android.graphics.LinearGradient] */
    /* JADX WARNING: type inference failed for: r1v10, types: [android.graphics.RadialGradient] */
    /* JADX WARNING: type inference failed for: r7v6, types: [android.graphics.LinearGradient] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b() {
        /*
            r15 = this;
            android.graphics.Rect r0 = r15.getBounds()
            int r1 = r0.width()
            int r0 = r0.height()
            if (r1 == 0) goto L_0x00ab
            if (r0 == 0) goto L_0x00ab
            com.plaid.internal.hf r2 = r15.f22393f
            if (r2 != 0) goto L_0x0016
            goto L_0x00ab
        L_0x0016:
            int r3 = r2.f22284g
            if (r3 <= 0) goto L_0x001b
            goto L_0x0024
        L_0x001b:
            float r3 = r2.f22286i
            float r1 = (float) r1
            float r3 = r3 * r1
            int r3 = java.lang.Math.round(r3)
        L_0x0024:
            int r1 = r2.f22285h
            if (r1 <= 0) goto L_0x0029
            goto L_0x0032
        L_0x0029:
            float r1 = r2.f22287j
            float r0 = (float) r0
            float r1 = r1 * r0
            int r1 = java.lang.Math.round(r1)
        L_0x0032:
            int r0 = r2.f22283f
            r4 = 0
            r5 = 3
            r6 = 0
            r7 = 1
            if (r0 != 0) goto L_0x005c
            int r0 = r2.f22280c
            if (r0 == r7) goto L_0x0040
            if (r0 != r5) goto L_0x0041
        L_0x0040:
            r4 = 1
        L_0x0041:
            if (r4 == 0) goto L_0x0045
            r10 = 0
            goto L_0x0047
        L_0x0045:
            float r0 = (float) r3
            r10 = r0
        L_0x0047:
            if (r4 == 0) goto L_0x004c
            float r6 = (float) r1
            r11 = r6
            goto L_0x004d
        L_0x004c:
            r11 = 0
        L_0x004d:
            android.graphics.LinearGradient r0 = new android.graphics.LinearGradient
            int[] r12 = r2.f22279b
            float[] r13 = r2.f22278a
            android.graphics.Shader$TileMode r14 = android.graphics.Shader.TileMode.CLAMP
            r8 = 0
            r9 = 0
            r7 = r0
            r7.<init>(r8, r9, r10, r11, r12, r13, r14)
            goto L_0x00a6
        L_0x005c:
            if (r0 != r7) goto L_0x0085
            android.graphics.RadialGradient r0 = new android.graphics.RadialGradient
            float r4 = (float) r3
            r5 = 1073741824(0x40000000, float:2.0)
            float r4 = r4 / r5
            float r6 = (float) r1
            float r5 = r6 / r5
            int r1 = java.lang.Math.max(r3, r1)
            double r6 = (double) r1
            r8 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r8 = java.lang.Math.sqrt(r8)
            double r6 = r6 / r8
            float r6 = (float) r6
            int[] r7 = r2.f22279b
            float[] r8 = r2.f22278a
            android.graphics.Shader$TileMode r9 = android.graphics.Shader.TileMode.CLAMP
            r1 = r0
            r2 = r4
            r3 = r5
            r4 = r6
            r5 = r7
            r6 = r8
            r7 = r9
            r1.<init>(r2, r3, r4, r5, r6, r7)
            goto L_0x00a6
        L_0x0085:
            int r0 = r2.f22280c
            if (r0 == r7) goto L_0x008b
            if (r0 != r5) goto L_0x008c
        L_0x008b:
            r4 = 1
        L_0x008c:
            if (r4 == 0) goto L_0x0090
            r10 = 0
            goto L_0x0092
        L_0x0090:
            float r0 = (float) r3
            r10 = r0
        L_0x0092:
            if (r4 == 0) goto L_0x0097
            float r6 = (float) r1
            r11 = r6
            goto L_0x0098
        L_0x0097:
            r11 = 0
        L_0x0098:
            android.graphics.LinearGradient r0 = new android.graphics.LinearGradient
            int[] r12 = r2.f22279b
            float[] r13 = r2.f22278a
            android.graphics.Shader$TileMode r14 = android.graphics.Shader.TileMode.CLAMP
            r8 = 0
            r9 = 0
            r7 = r0
            r7.<init>(r8, r9, r10, r11, r12, r13, r14)
        L_0x00a6:
            android.graphics.Paint r1 = r15.f22389b
            r1.setShader(r0)
        L_0x00ab:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.Cif.b():void");
    }

    public void draw(@NotNull Canvas canvas) {
        hf hfVar;
        float f10;
        float f11;
        float a10;
        if (this.f22389b.getShader() != null && (hfVar = this.f22393f) != null) {
            float tan = (float) Math.tan(Math.toRadians((double) hfVar.f22290m));
            float width = (((float) this.f22390c.width()) * tan) + ((float) this.f22390c.height());
            float height = (tan * ((float) this.f22390c.height())) + ((float) this.f22390c.width());
            ValueAnimator valueAnimator = this.f22392e;
            float f12 = 0.0f;
            if (valueAnimator == null) {
                f10 = 0.0f;
            } else {
                f10 = valueAnimator.getAnimatedFraction();
            }
            int i10 = hfVar.f22280c;
            if (i10 == 0) {
                a10 = a(-height, height, f10);
            } else if (i10 == 2) {
                a10 = a(height, -height, f10);
            } else {
                if (i10 == 1) {
                    f11 = a(-width, width, f10);
                } else if (i10 == 3) {
                    f11 = a(width, -width, f10);
                } else {
                    a10 = a(-height, height, f10);
                }
                this.f22391d.reset();
                this.f22391d.setRotate(hfVar.f22290m, ((float) this.f22390c.width()) / 2.0f, ((float) this.f22390c.height()) / 2.0f);
                this.f22391d.postTranslate(f12, f11);
                this.f22389b.getShader().setLocalMatrix(this.f22391d);
                canvas.drawRect(this.f22390c, this.f22389b);
            }
            f12 = a10;
            f11 = 0.0f;
            this.f22391d.reset();
            this.f22391d.setRotate(hfVar.f22290m, ((float) this.f22390c.width()) / 2.0f, ((float) this.f22390c.height()) / 2.0f);
            this.f22391d.postTranslate(f12, f11);
            this.f22389b.getShader().setLocalMatrix(this.f22391d);
            canvas.drawRect(this.f22390c, this.f22389b);
        }
    }

    public int getOpacity() {
        boolean z10;
        hf hfVar = this.f22393f;
        boolean z11 = false;
        if (hfVar != null && hfVar.f22291n) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            if (hfVar != null && hfVar.f22293p) {
                z11 = true;
            }
            if (z11) {
                return -3;
            }
            return -1;
        }
        return -3;
    }

    public void onBoundsChange(@NotNull Rect rect) {
        super.onBoundsChange(rect);
        this.f22390c.set(rect);
        b();
        a();
    }

    public void setAlpha(int i10) {
    }

    public void setColorFilter(ColorFilter colorFilter) {
    }

    public final void a() {
        ValueAnimator valueAnimator;
        ValueAnimator valueAnimator2 = this.f22392e;
        boolean z10 = false;
        if (valueAnimator2 != null && !valueAnimator2.isStarted()) {
            hf hfVar = this.f22393f;
            if (hfVar != null && hfVar.f22292o) {
                z10 = true;
            }
            if (z10 && getCallback() != null && (valueAnimator = this.f22392e) != null) {
                valueAnimator.start();
            }
        }
    }
}
