package com.liveperson.lp_structured_content.ui.customlayout;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import fa.b;

public class RoundedCornersLayout extends LinearLayout {

    /* renamed from: a  reason: collision with root package name */
    private final float f20985a;

    /* renamed from: b  reason: collision with root package name */
    private final Paint f20986b;

    /* renamed from: c  reason: collision with root package name */
    private Path f20987c;

    /* renamed from: d  reason: collision with root package name */
    private Path f20988d;

    /* renamed from: e  reason: collision with root package name */
    private final RectF f20989e;

    /* renamed from: f  reason: collision with root package name */
    private final RectF f20990f;

    /* renamed from: g  reason: collision with root package name */
    private float f20991g;

    /* renamed from: h  reason: collision with root package name */
    private float f20992h;

    /* renamed from: i  reason: collision with root package name */
    private float f20993i;

    /* renamed from: j  reason: collision with root package name */
    private float f20994j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f20995k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f20996l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f20997m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f20998n;

    /* renamed from: o  reason: collision with root package name */
    private float f20999o;

    /* renamed from: p  reason: collision with root package name */
    private float f21000p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f21001q;

    /* renamed from: r  reason: collision with root package name */
    private int f21002r;

    /* renamed from: s  reason: collision with root package name */
    private float f21003s;

    /* renamed from: t  reason: collision with root package name */
    private int f21004t;

    public RoundedCornersLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private float a(float f10, float f11, float f12, float f13) {
        float f14 = this.f21003s;
        if (f10 <= f14) {
            f10 = f14;
        }
        if (f11 <= f10) {
            f11 = f10;
        }
        if (f12 <= f11) {
            f12 = f11;
        }
        return f13 > f12 ? f13 : f12;
    }

    private Path b(RectF rectF, float f10, float f11, float f12, float f13) {
        Path path = new Path();
        float f14 = f10 / 2.0f;
        path.moveTo(rectF.left + f14, rectF.top);
        float f15 = f11 / 2.0f;
        path.lineTo(rectF.right - f15, rectF.top);
        float f16 = rectF.right;
        float f17 = rectF.top;
        path.quadTo(f16, f17, f16, f15 + f17);
        float f18 = f12 / 2.0f;
        path.lineTo(rectF.right, rectF.bottom - f18);
        float f19 = rectF.right;
        float f20 = rectF.bottom;
        path.quadTo(f19, f20, f19 - f18, f20);
        float f21 = f13 / 2.0f;
        path.lineTo(rectF.left + f21, rectF.bottom);
        float f22 = rectF.left;
        float f23 = rectF.bottom;
        path.quadTo(f22, f23, f22, f23 - f21);
        path.lineTo(rectF.left, rectF.top + f14);
        float f24 = rectF.left;
        float f25 = rectF.top;
        path.quadTo(f24, f25, f14 + f24, f25);
        path.close();
        return path;
    }

    private void e() {
        float f10;
        float f11;
        float f12;
        float f13;
        RectF rectF = this.f20990f;
        if (this.f20995k) {
            f10 = this.f20989e.bottom;
        } else {
            f10 = this.f20989e.bottom + this.f21003s;
        }
        rectF.bottom = f10;
        if (this.f20996l) {
            f11 = this.f20989e.left;
        } else {
            f11 = this.f20989e.left - this.f21003s;
        }
        rectF.left = f11;
        if (this.f20997m) {
            f12 = this.f20989e.top;
        } else {
            f12 = this.f20989e.top - this.f21003s;
        }
        rectF.top = f12;
        if (this.f20998n) {
            f13 = this.f20989e.right;
        } else {
            f13 = this.f20989e.right + this.f21003s;
        }
        rectF.right = f13;
        this.f20988d.reset();
        Path b10 = b(this.f20990f, this.f20992h, this.f20993i, this.f20994j, this.f20991g);
        this.f20988d = b10;
        b10.close();
    }

    public void c(boolean z10, boolean z11, boolean z12, boolean z13) {
        this.f20995k = z10;
        this.f20996l = z11;
        this.f20997m = z12;
        this.f20998n = z13;
    }

    public void d(float f10, float f11, float f12, float f13) {
        float f14 = this.f20985a / 2.2f;
        this.f20991g = ((float) b.d(f10)) / f14;
        this.f20992h = ((float) b.d(f11)) / f14;
        this.f20993i = ((float) b.d(f12)) / f14;
        float d10 = ((float) b.d(f13)) / f14;
        this.f20994j = d10;
        this.f21003s = a(this.f20992h, this.f20993i, this.f20991g, d10);
    }

    /* access modifiers changed from: protected */
    public void dispatchDraw(Canvas canvas) {
        this.f21004t = canvas.save();
        canvas.clipPath(this.f20987c);
        super.dispatchDraw(canvas);
        canvas.restoreToCount(this.f21004t);
        if (this.f21001q) {
            canvas.drawPath(this.f20988d, this.f20986b);
        }
    }

    /* access modifiers changed from: protected */
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        float f10;
        float f11;
        float f12;
        float f13;
        super.onSizeChanged(i10, i11, i12, i13);
        RectF rectF = this.f20989e;
        float f14 = (float) i11;
        if (this.f20995k) {
            f10 = f14 - this.f21000p;
        } else {
            f10 = f14 + this.f21003s;
        }
        rectF.bottom = f10;
        if (this.f20996l) {
            f11 = this.f21000p + 0.0f;
        } else {
            f11 = -this.f21003s;
        }
        rectF.left = f11;
        if (this.f20997m) {
            f12 = this.f21000p + 0.0f;
        } else {
            f12 = -this.f21003s;
        }
        rectF.top = f12;
        float f15 = (float) i10;
        if (this.f20998n) {
            f13 = f15 - this.f21000p;
        } else {
            f13 = f15 + this.f21003s;
        }
        rectF.right = f13;
        this.f20987c.reset();
        Path b10 = b(this.f20989e, this.f20992h, this.f20993i, this.f20994j, this.f20991g);
        this.f20987c = b10;
        b10.close();
        e();
    }

    public void setBorderColor(int i10) {
        this.f21002r = i10;
        this.f20986b.setColor(i10);
        invalidate();
    }

    public void setBorderWidth(float f10) {
        this.f20999o = f10;
        if (f10 > 0.0f) {
            this.f21001q = true;
        } else {
            this.f21001q = false;
        }
        this.f21000p = f10 / 2.0f;
        this.f20986b.setStrokeWidth(f10);
        e();
        invalidate();
    }

    public RoundedCornersLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Paint paint = new Paint();
        this.f20986b = paint;
        this.f20987c = new Path();
        this.f20988d = new Path();
        this.f20989e = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
        this.f20990f = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
        this.f21001q = false;
        this.f21002r = Color.parseColor("#000000");
        this.f21003s = 50.0f;
        this.f20985a = getResources().getDisplayMetrics().density;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(this.f21002r);
    }
}
