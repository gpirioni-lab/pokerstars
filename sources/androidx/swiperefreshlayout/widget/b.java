package androidx.swiperefreshlayout.widget;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.annotation.NonNull;
import androidx.core.util.i;

public class b extends Drawable implements Animatable {

    /* renamed from: g  reason: collision with root package name */
    private static final Interpolator f6864g = new LinearInterpolator();

    /* renamed from: h  reason: collision with root package name */
    private static final Interpolator f6865h = new l2.b();

    /* renamed from: i  reason: collision with root package name */
    private static final int[] f6866i = {-16777216};

    /* renamed from: a  reason: collision with root package name */
    private final c f6867a;

    /* renamed from: b  reason: collision with root package name */
    private float f6868b;

    /* renamed from: c  reason: collision with root package name */
    private Resources f6869c;

    /* renamed from: d  reason: collision with root package name */
    private Animator f6870d;

    /* renamed from: e  reason: collision with root package name */
    float f6871e;

    /* renamed from: f  reason: collision with root package name */
    boolean f6872f;

    class a implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c f6873a;

        a(c cVar) {
            this.f6873a = cVar;
        }

        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            b.this.n(floatValue, this.f6873a);
            b.this.b(floatValue, this.f6873a, false);
            b.this.invalidateSelf();
        }
    }

    /* renamed from: androidx.swiperefreshlayout.widget.b$b  reason: collision with other inner class name */
    class C0104b implements Animator.AnimatorListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c f6875a;

        C0104b(c cVar) {
            this.f6875a = cVar;
        }

        public void onAnimationCancel(Animator animator) {
        }

        public void onAnimationEnd(Animator animator) {
        }

        public void onAnimationRepeat(Animator animator) {
            b.this.b(1.0f, this.f6875a, true);
            this.f6875a.A();
            this.f6875a.l();
            b bVar = b.this;
            if (bVar.f6872f) {
                bVar.f6872f = false;
                animator.cancel();
                animator.setDuration(1332);
                animator.start();
                this.f6875a.x(false);
                return;
            }
            bVar.f6871e += 1.0f;
        }

        public void onAnimationStart(Animator animator) {
            b.this.f6871e = 0.0f;
        }
    }

    private static class c {

        /* renamed from: a  reason: collision with root package name */
        final RectF f6877a = new RectF();

        /* renamed from: b  reason: collision with root package name */
        final Paint f6878b;

        /* renamed from: c  reason: collision with root package name */
        final Paint f6879c;

        /* renamed from: d  reason: collision with root package name */
        final Paint f6880d;

        /* renamed from: e  reason: collision with root package name */
        float f6881e;

        /* renamed from: f  reason: collision with root package name */
        float f6882f;

        /* renamed from: g  reason: collision with root package name */
        float f6883g;

        /* renamed from: h  reason: collision with root package name */
        float f6884h;

        /* renamed from: i  reason: collision with root package name */
        int[] f6885i;

        /* renamed from: j  reason: collision with root package name */
        int f6886j;

        /* renamed from: k  reason: collision with root package name */
        float f6887k;

        /* renamed from: l  reason: collision with root package name */
        float f6888l;

        /* renamed from: m  reason: collision with root package name */
        float f6889m;

        /* renamed from: n  reason: collision with root package name */
        boolean f6890n;

        /* renamed from: o  reason: collision with root package name */
        Path f6891o;

        /* renamed from: p  reason: collision with root package name */
        float f6892p;

        /* renamed from: q  reason: collision with root package name */
        float f6893q;

        /* renamed from: r  reason: collision with root package name */
        int f6894r;

        /* renamed from: s  reason: collision with root package name */
        int f6895s;

        /* renamed from: t  reason: collision with root package name */
        int f6896t;

        /* renamed from: u  reason: collision with root package name */
        int f6897u;

        c() {
            Paint paint = new Paint();
            this.f6878b = paint;
            Paint paint2 = new Paint();
            this.f6879c = paint2;
            Paint paint3 = new Paint();
            this.f6880d = paint3;
            this.f6881e = 0.0f;
            this.f6882f = 0.0f;
            this.f6883g = 0.0f;
            this.f6884h = 5.0f;
            this.f6892p = 1.0f;
            this.f6896t = 255;
            paint.setStrokeCap(Paint.Cap.SQUARE);
            paint.setAntiAlias(true);
            paint.setStyle(Paint.Style.STROKE);
            paint2.setStyle(Paint.Style.FILL);
            paint2.setAntiAlias(true);
            paint3.setColor(0);
        }

        /* access modifiers changed from: package-private */
        public void A() {
            this.f6887k = this.f6881e;
            this.f6888l = this.f6882f;
            this.f6889m = this.f6883g;
        }

        /* access modifiers changed from: package-private */
        public void a(Canvas canvas, Rect rect) {
            RectF rectF = this.f6877a;
            float f10 = this.f6893q;
            float f11 = (this.f6884h / 2.0f) + f10;
            if (f10 <= 0.0f) {
                f11 = (((float) Math.min(rect.width(), rect.height())) / 2.0f) - Math.max((((float) this.f6894r) * this.f6892p) / 2.0f, this.f6884h / 2.0f);
            }
            rectF.set(((float) rect.centerX()) - f11, ((float) rect.centerY()) - f11, ((float) rect.centerX()) + f11, ((float) rect.centerY()) + f11);
            float f12 = this.f6881e;
            float f13 = this.f6883g;
            float f14 = (f12 + f13) * 360.0f;
            float f15 = ((this.f6882f + f13) * 360.0f) - f14;
            this.f6878b.setColor(this.f6897u);
            this.f6878b.setAlpha(this.f6896t);
            float f16 = this.f6884h / 2.0f;
            rectF.inset(f16, f16);
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, this.f6880d);
            float f17 = -f16;
            rectF.inset(f17, f17);
            canvas.drawArc(rectF, f14, f15, false, this.f6878b);
            b(canvas, f14, f15, rectF);
        }

        /* access modifiers changed from: package-private */
        public void b(Canvas canvas, float f10, float f11, RectF rectF) {
            if (this.f6890n) {
                Path path = this.f6891o;
                if (path == null) {
                    Path path2 = new Path();
                    this.f6891o = path2;
                    path2.setFillType(Path.FillType.EVEN_ODD);
                } else {
                    path.reset();
                }
                this.f6891o.moveTo(0.0f, 0.0f);
                this.f6891o.lineTo(((float) this.f6894r) * this.f6892p, 0.0f);
                Path path3 = this.f6891o;
                float f12 = this.f6892p;
                path3.lineTo((((float) this.f6894r) * f12) / 2.0f, ((float) this.f6895s) * f12);
                this.f6891o.offset(((Math.min(rectF.width(), rectF.height()) / 2.0f) + rectF.centerX()) - ((((float) this.f6894r) * this.f6892p) / 2.0f), rectF.centerY() + (this.f6884h / 2.0f));
                this.f6891o.close();
                this.f6879c.setColor(this.f6897u);
                this.f6879c.setAlpha(this.f6896t);
                canvas.save();
                canvas.rotate(f10 + f11, rectF.centerX(), rectF.centerY());
                canvas.drawPath(this.f6891o, this.f6879c);
                canvas.restore();
            }
        }

        /* access modifiers changed from: package-private */
        public int c() {
            return this.f6896t;
        }

        /* access modifiers changed from: package-private */
        public float d() {
            return this.f6882f;
        }

        /* access modifiers changed from: package-private */
        public int e() {
            return this.f6885i[f()];
        }

        /* access modifiers changed from: package-private */
        public int f() {
            return (this.f6886j + 1) % this.f6885i.length;
        }

        /* access modifiers changed from: package-private */
        public float g() {
            return this.f6881e;
        }

        /* access modifiers changed from: package-private */
        public int h() {
            return this.f6885i[this.f6886j];
        }

        /* access modifiers changed from: package-private */
        public float i() {
            return this.f6888l;
        }

        /* access modifiers changed from: package-private */
        public float j() {
            return this.f6889m;
        }

        /* access modifiers changed from: package-private */
        public float k() {
            return this.f6887k;
        }

        /* access modifiers changed from: package-private */
        public void l() {
            t(f());
        }

        /* access modifiers changed from: package-private */
        public void m() {
            this.f6887k = 0.0f;
            this.f6888l = 0.0f;
            this.f6889m = 0.0f;
            y(0.0f);
            v(0.0f);
            w(0.0f);
        }

        /* access modifiers changed from: package-private */
        public void n(int i10) {
            this.f6896t = i10;
        }

        /* access modifiers changed from: package-private */
        public void o(float f10, float f11) {
            this.f6894r = (int) f10;
            this.f6895s = (int) f11;
        }

        /* access modifiers changed from: package-private */
        public void p(float f10) {
            if (f10 != this.f6892p) {
                this.f6892p = f10;
            }
        }

        /* access modifiers changed from: package-private */
        public void q(float f10) {
            this.f6893q = f10;
        }

        /* access modifiers changed from: package-private */
        public void r(int i10) {
            this.f6897u = i10;
        }

        /* access modifiers changed from: package-private */
        public void s(ColorFilter colorFilter) {
            this.f6878b.setColorFilter(colorFilter);
        }

        /* access modifiers changed from: package-private */
        public void t(int i10) {
            this.f6886j = i10;
            this.f6897u = this.f6885i[i10];
        }

        /* access modifiers changed from: package-private */
        public void u(@NonNull int[] iArr) {
            this.f6885i = iArr;
            t(0);
        }

        /* access modifiers changed from: package-private */
        public void v(float f10) {
            this.f6882f = f10;
        }

        /* access modifiers changed from: package-private */
        public void w(float f10) {
            this.f6883g = f10;
        }

        /* access modifiers changed from: package-private */
        public void x(boolean z10) {
            if (this.f6890n != z10) {
                this.f6890n = z10;
            }
        }

        /* access modifiers changed from: package-private */
        public void y(float f10) {
            this.f6881e = f10;
        }

        /* access modifiers changed from: package-private */
        public void z(float f10) {
            this.f6884h = f10;
            this.f6878b.setStrokeWidth(f10);
        }
    }

    public b(@NonNull Context context) {
        this.f6869c = ((Context) i.g(context)).getResources();
        c cVar = new c();
        this.f6867a = cVar;
        cVar.u(f6866i);
        k(2.5f);
        m();
    }

    private void a(float f10, c cVar) {
        n(f10, cVar);
        cVar.y(cVar.k() + (((cVar.i() - 0.01f) - cVar.k()) * f10));
        cVar.v(cVar.i());
        cVar.w(cVar.j() + ((((float) (Math.floor((double) (cVar.j() / 0.8f)) + 1.0d)) - cVar.j()) * f10));
    }

    private int c(float f10, int i10, int i11) {
        int i12 = (i10 >> 24) & 255;
        int i13 = (i10 >> 16) & 255;
        int i14 = (i10 >> 8) & 255;
        int i15 = i10 & 255;
        return ((i12 + ((int) (((float) (((i11 >> 24) & 255) - i12)) * f10))) << 24) | ((i13 + ((int) (((float) (((i11 >> 16) & 255) - i13)) * f10))) << 16) | ((i14 + ((int) (((float) (((i11 >> 8) & 255) - i14)) * f10))) << 8) | (i15 + ((int) (f10 * ((float) ((i11 & 255) - i15)))));
    }

    private void h(float f10) {
        this.f6868b = f10;
    }

    private void i(float f10, float f11, float f12, float f13) {
        c cVar = this.f6867a;
        float f14 = this.f6869c.getDisplayMetrics().density;
        cVar.z(f11 * f14);
        cVar.q(f10 * f14);
        cVar.t(0);
        cVar.o(f12 * f14, f13 * f14);
    }

    private void m() {
        c cVar = this.f6867a;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        ofFloat.addUpdateListener(new a(cVar));
        ofFloat.setRepeatCount(-1);
        ofFloat.setRepeatMode(1);
        ofFloat.setInterpolator(f6864g);
        ofFloat.addListener(new C0104b(cVar));
        this.f6870d = ofFloat;
    }

    /* access modifiers changed from: package-private */
    public void b(float f10, c cVar, boolean z10) {
        float f11;
        float f12;
        if (this.f6872f) {
            a(f10, cVar);
        } else if (f10 != 1.0f || z10) {
            float j10 = cVar.j();
            if (f10 < 0.5f) {
                f11 = cVar.k();
                f12 = (f6865h.getInterpolation(f10 / 0.5f) * 0.79f) + 0.01f + f11;
            } else {
                float k10 = cVar.k() + 0.79f;
                float f13 = k10;
                f11 = k10 - (((1.0f - f6865h.getInterpolation((f10 - 0.5f) / 0.5f)) * 0.79f) + 0.01f);
                f12 = f13;
            }
            cVar.y(f11);
            cVar.v(f12);
            cVar.w(j10 + (0.20999998f * f10));
            h((f10 + this.f6871e) * 216.0f);
        }
    }

    public void d(boolean z10) {
        this.f6867a.x(z10);
        invalidateSelf();
    }

    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        canvas.save();
        canvas.rotate(this.f6868b, bounds.exactCenterX(), bounds.exactCenterY());
        this.f6867a.a(canvas, bounds);
        canvas.restore();
    }

    public void e(float f10) {
        this.f6867a.p(f10);
        invalidateSelf();
    }

    public void f(@NonNull int... iArr) {
        this.f6867a.u(iArr);
        this.f6867a.t(0);
        invalidateSelf();
    }

    public void g(float f10) {
        this.f6867a.w(f10);
        invalidateSelf();
    }

    public int getAlpha() {
        return this.f6867a.c();
    }

    public int getOpacity() {
        return -3;
    }

    public boolean isRunning() {
        return this.f6870d.isRunning();
    }

    public void j(float f10, float f11) {
        this.f6867a.y(f10);
        this.f6867a.v(f11);
        invalidateSelf();
    }

    public void k(float f10) {
        this.f6867a.z(f10);
        invalidateSelf();
    }

    public void l(int i10) {
        if (i10 == 0) {
            i(11.0f, 3.0f, 12.0f, 6.0f);
        } else {
            i(7.5f, 2.5f, 10.0f, 5.0f);
        }
        invalidateSelf();
    }

    /* access modifiers changed from: package-private */
    public void n(float f10, c cVar) {
        if (f10 > 0.75f) {
            cVar.r(c((f10 - 0.75f) / 0.25f, cVar.h(), cVar.e()));
        } else {
            cVar.r(cVar.h());
        }
    }

    public void setAlpha(int i10) {
        this.f6867a.n(i10);
        invalidateSelf();
    }

    public void setColorFilter(ColorFilter colorFilter) {
        this.f6867a.s(colorFilter);
        invalidateSelf();
    }

    public void start() {
        this.f6870d.cancel();
        this.f6867a.A();
        if (this.f6867a.d() != this.f6867a.g()) {
            this.f6872f = true;
            this.f6870d.setDuration(666);
            this.f6870d.start();
            return;
        }
        this.f6867a.t(0);
        this.f6867a.m();
        this.f6870d.setDuration(1332);
        this.f6870d.start();
    }

    public void stop() {
        this.f6870d.cancel();
        h(0.0f);
        this.f6867a.x(false);
        this.f6867a.t(0);
        this.f6867a.m();
        invalidateSelf();
    }
}
