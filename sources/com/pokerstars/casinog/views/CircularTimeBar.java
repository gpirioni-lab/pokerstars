package com.pokerstars.casinog.views;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import com.google.android.exoplayer2.C;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import we.w1;
import ze.b;

public final class CircularTimeBar extends View {
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    public static final a f30498r = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private int f30499a;

    /* renamed from: b  reason: collision with root package name */
    private float f30500b;

    /* renamed from: c  reason: collision with root package name */
    private long f30501c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f30502d;

    /* renamed from: e  reason: collision with root package name */
    private float f30503e;

    /* renamed from: f  reason: collision with root package name */
    private int f30504f;

    /* renamed from: g  reason: collision with root package name */
    private int f30505g;

    /* renamed from: h  reason: collision with root package name */
    private int f30506h;

    /* renamed from: i  reason: collision with root package name */
    private int f30507i;

    /* renamed from: j  reason: collision with root package name */
    private float f30508j;

    /* renamed from: k  reason: collision with root package name */
    private float f30509k;

    /* renamed from: l  reason: collision with root package name */
    private Typeface f30510l;

    /* renamed from: m  reason: collision with root package name */
    private Typeface f30511m;

    /* renamed from: n  reason: collision with root package name */
    private String f30512n;

    /* renamed from: o  reason: collision with root package name */
    private int f30513o;

    /* renamed from: p  reason: collision with root package name */
    private ColorFilter f30514p;
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    private final Paint f30515q;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public CircularTimeBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (DefaultConstructorMarker) null);
    }

    public CircularTimeBar(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f30501c = 100;
        this.f30502d = true;
        this.f30503e = 5.0f;
        this.f30504f = C.ENCODING_PCM_32BIT;
        this.f30505g = -1;
        this.f30506h = -12303292;
        this.f30507i = -7829368;
        this.f30508j = 14.0f;
        this.f30509k = 16.0f;
        this.f30515q = new Paint(1);
    }

    private final int b(float f10) {
        long j10 = this.f30501c;
        return (int) (((float) j10) - ((f10 * ((float) j10)) / 360.0f));
    }

    private final float c(long j10) {
        long j11 = this.f30501c;
        if (j11 > 0) {
            return 360.0f - ((360.0f / ((float) j11)) * ((float) j10));
        }
        return 360.0f;
    }

    private final void d(Canvas canvas) {
        Paint.Cap cap;
        int i10 = this.f30499a;
        float f10 = (((float) i10) * this.f30503e) / 100.0f;
        float f11 = f10 / 2.0f;
        float f12 = ((float) i10) - f11;
        RectF rectF = new RectF(f11, f11, f12, f12);
        ColorFilter colorFilter = this.f30514p;
        if (colorFilter != null) {
            this.f30515q.setColorFilter(colorFilter);
        }
        this.f30515q.setColor(this.f30504f);
        this.f30515q.setStrokeWidth(f10);
        this.f30515q.setAntiAlias(true);
        this.f30515q.setStyle(Paint.Style.STROKE);
        canvas.drawArc(rectF, 0.0f, 360.0f, false, this.f30515q);
        this.f30515q.setColor(this.f30505g);
        Paint paint = this.f30515q;
        if (this.f30502d) {
            cap = Paint.Cap.ROUND;
        } else {
            cap = Paint.Cap.BUTT;
        }
        paint.setStrokeCap(cap);
        float f13 = this.f30500b;
        canvas.drawArc(rectF, f13 - 0.049804688f, 360.0f - f13, false, this.f30515q);
        this.f30515q.setColorFilter((ColorFilter) null);
    }

    private final void e(Canvas canvas) {
        float f10;
        String str;
        boolean z10;
        int i10 = this.f30499a / 2;
        this.f30515q.setTextAlign(Paint.Align.CENTER);
        this.f30515q.setStyle(Paint.Style.FILL);
        String str2 = this.f30512n;
        boolean z11 = true;
        if (str2 != null) {
            if (str2.length() > 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                this.f30515q.setTextSize((((float) this.f30499a) * this.f30508j) / 100.0f);
                this.f30515q.setColor(this.f30507i);
                Typeface typeface = this.f30510l;
                if (typeface != null) {
                    this.f30515q.setTypeface(typeface);
                }
                canvas.drawText(str2, (float) i10, (float) ((int) (((float) (this.f30499a / 2)) - this.f30515q.descent())), this.f30515q);
            }
        }
        this.f30515q.setTextSize((((float) this.f30499a) * this.f30509k) / 100.0f);
        this.f30515q.setColor(this.f30506h);
        Typeface typeface2 = this.f30511m;
        if (typeface2 != null) {
            this.f30515q.setTypeface(typeface2);
        }
        float f11 = (float) (this.f30499a / 2);
        String str3 = this.f30512n;
        if (!(str3 == null || str3.length() == 0)) {
            z11 = false;
        }
        if (!z11) {
            f10 = this.f30515q.ascent();
        } else {
            f10 = (this.f30515q.ascent() + this.f30515q.descent()) / ((float) 2);
        }
        int i11 = (int) (f11 - f10);
        if (this.f30501c > 0) {
            str = w1.R((long) b(this.f30500b));
        } else {
            str = "∞";
        }
        canvas.drawText(str, (float) i10, (float) i11, this.f30515q);
    }

    private final void f() {
        this.f30499a = m.g(getWidth(), getHeight());
    }

    /* access modifiers changed from: private */
    public static final void h(CircularTimeBar circularTimeBar, ValueAnimator valueAnimator) {
        circularTimeBar.f30500b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        circularTimeBar.invalidate();
    }

    public final void g(long j10, long j11, boolean z10) {
        boolean z11;
        if (j10 < 0) {
            j10 = 0;
        }
        this.f30501c = j11;
        if (1 > j11 || j11 >= j10) {
            z11 = false;
        } else {
            z11 = true;
        }
        if (!z11) {
            j11 = j10;
        }
        if (z10) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{this.f30500b, c(j11)});
            ofFloat.setInterpolator(new DecelerateInterpolator());
            ofFloat.setDuration(500);
            ofFloat.addUpdateListener(new b(this));
            ofFloat.start();
            return;
        }
        this.f30500b = c(j11);
    }

    public final int getMaxHeight() {
        return this.f30513o;
    }

    public final int getProgressBgColor() {
        return this.f30504f;
    }

    public final int getProgressColor() {
        return this.f30505g;
    }

    public final float getProgressWidth() {
        return this.f30503e;
    }

    public final int getTimeTextColor() {
        return this.f30506h;
    }

    public final float getTimeTextSize() {
        return this.f30509k;
    }

    public final Typeface getTimeTextTypeface() {
        return this.f30511m;
    }

    public final String getTitleText() {
        return this.f30512n;
    }

    public final int getTitleTextColor() {
        return this.f30507i;
    }

    public final float getTitleTextSize() {
        return this.f30508j;
    }

    public final Typeface getTitleTextTypeface() {
        return this.f30510l;
    }

    /* access modifiers changed from: protected */
    public void onDraw(@NotNull Canvas canvas) {
        super.onDraw(canvas);
        f();
        d(canvas);
        e(canvas);
    }

    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        int g10 = m.g(getMeasuredWidth(), getMeasuredHeight());
        int i12 = this.f30513o;
        if (i12 > 0) {
            g10 = m.g(g10, i12);
        }
        if (getMinimumHeight() > 0) {
            g10 = m.g(g10, getMinimumHeight());
        }
        setMeasuredDimension(g10, g10);
    }

    public final void setMaxHeight(int i10) {
        this.f30513o = i10;
    }

    public final void setProgressBgColor(int i10) {
        this.f30504f = i10;
    }

    public final void setProgressColor(int i10) {
        this.f30505g = i10;
    }

    public final void setProgressTint(int i10) {
        this.f30514p = new PorterDuffColorFilter(i10, PorterDuff.Mode.SRC_IN);
    }

    public final void setProgressWidth(float f10) {
        this.f30503e = f10;
    }

    public final void setTimeTextColor(int i10) {
        this.f30506h = i10;
    }

    public final void setTimeTextSize(float f10) {
        this.f30509k = f10;
    }

    public final void setTimeTextTypeface(Typeface typeface) {
        this.f30511m = typeface;
    }

    public final void setTitleText(String str) {
        this.f30512n = str;
    }

    public final void setTitleTextColor(int i10) {
        this.f30507i = i10;
    }

    public final void setTitleTextSize(float f10) {
        this.f30508j = f10;
    }

    public final void setTitleTextTypeface(Typeface typeface) {
        this.f30510l = typeface;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ CircularTimeBar(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }
}
