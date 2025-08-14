package androidx.core.widget;

import android.content.res.Resources;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import androidx.annotation.NonNull;
import androidx.core.view.n0;

public abstract class a implements View.OnTouchListener {

    /* renamed from: r  reason: collision with root package name */
    private static final int f4916r = ViewConfiguration.getTapTimeout();

    /* renamed from: a  reason: collision with root package name */
    final C0058a f4917a = new C0058a();

    /* renamed from: b  reason: collision with root package name */
    private final Interpolator f4918b = new AccelerateInterpolator();

    /* renamed from: c  reason: collision with root package name */
    final View f4919c;

    /* renamed from: d  reason: collision with root package name */
    private Runnable f4920d;

    /* renamed from: e  reason: collision with root package name */
    private float[] f4921e = {0.0f, 0.0f};

    /* renamed from: f  reason: collision with root package name */
    private float[] f4922f = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* renamed from: g  reason: collision with root package name */
    private int f4923g;

    /* renamed from: h  reason: collision with root package name */
    private int f4924h;

    /* renamed from: i  reason: collision with root package name */
    private float[] f4925i = {0.0f, 0.0f};

    /* renamed from: j  reason: collision with root package name */
    private float[] f4926j = {0.0f, 0.0f};

    /* renamed from: k  reason: collision with root package name */
    private float[] f4927k = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* renamed from: l  reason: collision with root package name */
    private boolean f4928l;

    /* renamed from: m  reason: collision with root package name */
    boolean f4929m;

    /* renamed from: n  reason: collision with root package name */
    boolean f4930n;

    /* renamed from: o  reason: collision with root package name */
    boolean f4931o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f4932p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f4933q;

    /* renamed from: androidx.core.widget.a$a  reason: collision with other inner class name */
    private static class C0058a {

        /* renamed from: a  reason: collision with root package name */
        private int f4934a;

        /* renamed from: b  reason: collision with root package name */
        private int f4935b;

        /* renamed from: c  reason: collision with root package name */
        private float f4936c;

        /* renamed from: d  reason: collision with root package name */
        private float f4937d;

        /* renamed from: e  reason: collision with root package name */
        private long f4938e = Long.MIN_VALUE;

        /* renamed from: f  reason: collision with root package name */
        private long f4939f = 0;

        /* renamed from: g  reason: collision with root package name */
        private int f4940g = 0;

        /* renamed from: h  reason: collision with root package name */
        private int f4941h = 0;

        /* renamed from: i  reason: collision with root package name */
        private long f4942i = -1;

        /* renamed from: j  reason: collision with root package name */
        private float f4943j;

        /* renamed from: k  reason: collision with root package name */
        private int f4944k;

        C0058a() {
        }

        private float e(long j10) {
            long j11 = this.f4938e;
            if (j10 < j11) {
                return 0.0f;
            }
            long j12 = this.f4942i;
            if (j12 < 0 || j10 < j12) {
                return a.e(((float) (j10 - j11)) / ((float) this.f4934a), 0.0f, 1.0f) * 0.5f;
            }
            float f10 = this.f4943j;
            return (1.0f - f10) + (f10 * a.e(((float) (j10 - j12)) / ((float) this.f4944k), 0.0f, 1.0f));
        }

        private float g(float f10) {
            return (-4.0f * f10 * f10) + (f10 * 4.0f);
        }

        public void a() {
            if (this.f4939f != 0) {
                long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                float g10 = g(e(currentAnimationTimeMillis));
                this.f4939f = currentAnimationTimeMillis;
                float f10 = ((float) (currentAnimationTimeMillis - this.f4939f)) * g10;
                this.f4940g = (int) (this.f4936c * f10);
                this.f4941h = (int) (f10 * this.f4937d);
                return;
            }
            throw new RuntimeException("Cannot compute scroll delta before calling start()");
        }

        public int b() {
            return this.f4940g;
        }

        public int c() {
            return this.f4941h;
        }

        public int d() {
            float f10 = this.f4936c;
            return (int) (f10 / Math.abs(f10));
        }

        public int f() {
            float f10 = this.f4937d;
            return (int) (f10 / Math.abs(f10));
        }

        public boolean h() {
            if (this.f4942i <= 0 || AnimationUtils.currentAnimationTimeMillis() <= this.f4942i + ((long) this.f4944k)) {
                return false;
            }
            return true;
        }

        public void i() {
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.f4944k = a.f((int) (currentAnimationTimeMillis - this.f4938e), 0, this.f4935b);
            this.f4943j = e(currentAnimationTimeMillis);
            this.f4942i = currentAnimationTimeMillis;
        }

        public void j(int i10) {
            this.f4935b = i10;
        }

        public void k(int i10) {
            this.f4934a = i10;
        }

        public void l(float f10, float f11) {
            this.f4936c = f10;
            this.f4937d = f11;
        }

        public void m() {
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.f4938e = currentAnimationTimeMillis;
            this.f4942i = -1;
            this.f4939f = currentAnimationTimeMillis;
            this.f4943j = 0.5f;
            this.f4940g = 0;
            this.f4941h = 0;
        }
    }

    private class b implements Runnable {
        b() {
        }

        public void run() {
            a aVar = a.this;
            if (aVar.f4931o) {
                if (aVar.f4929m) {
                    aVar.f4929m = false;
                    aVar.f4917a.m();
                }
                C0058a aVar2 = a.this.f4917a;
                if (aVar2.h() || !a.this.u()) {
                    a.this.f4931o = false;
                    return;
                }
                a aVar3 = a.this;
                if (aVar3.f4930n) {
                    aVar3.f4930n = false;
                    aVar3.c();
                }
                aVar2.a();
                a.this.j(aVar2.b(), aVar2.c());
                n0.n0(a.this.f4919c, this);
            }
        }
    }

    public a(@NonNull View view) {
        this.f4919c = view;
        float f10 = Resources.getSystem().getDisplayMetrics().density;
        float f11 = (float) ((int) ((1575.0f * f10) + 0.5f));
        o(f11, f11);
        float f12 = (float) ((int) ((f10 * 315.0f) + 0.5f));
        p(f12, f12);
        l(1);
        n(Float.MAX_VALUE, Float.MAX_VALUE);
        s(0.2f, 0.2f);
        t(1.0f, 1.0f);
        k(f4916r);
        r(500);
        q(500);
    }

    private float d(int i10, float f10, float f11, float f12) {
        float h10 = h(this.f4921e[i10], f11, this.f4922f[i10], f10);
        int i11 = (h10 > 0.0f ? 1 : (h10 == 0.0f ? 0 : -1));
        if (i11 == 0) {
            return 0.0f;
        }
        float f13 = this.f4925i[i10];
        float f14 = this.f4926j[i10];
        float f15 = this.f4927k[i10];
        float f16 = f13 * f12;
        if (i11 > 0) {
            return e(h10 * f16, f14, f15);
        }
        return -e((-h10) * f16, f14, f15);
    }

    static float e(float f10, float f11, float f12) {
        return f10 > f12 ? f12 : f10 < f11 ? f11 : f10;
    }

    static int f(int i10, int i11, int i12) {
        return i10 > i12 ? i12 : i10 < i11 ? i11 : i10;
    }

    private float g(float f10, float f11) {
        if (f11 == 0.0f) {
            return 0.0f;
        }
        int i10 = this.f4923g;
        if (i10 == 0 || i10 == 1) {
            if (f10 < f11) {
                if (f10 >= 0.0f) {
                    return 1.0f - (f10 / f11);
                }
                if (!this.f4931o || i10 != 1) {
                    return 0.0f;
                }
                return 1.0f;
            }
        } else if (i10 == 2 && f10 < 0.0f) {
            return f10 / (-f11);
        }
        return 0.0f;
    }

    private float h(float f10, float f11, float f12, float f13) {
        float f14;
        float e10 = e(f10 * f11, 0.0f, f12);
        float g10 = g(f11 - f13, e10) - g(f13, e10);
        if (g10 < 0.0f) {
            f14 = -this.f4918b.getInterpolation(-g10);
        } else if (g10 <= 0.0f) {
            return 0.0f;
        } else {
            f14 = this.f4918b.getInterpolation(g10);
        }
        return e(f14, -1.0f, 1.0f);
    }

    private void i() {
        if (this.f4929m) {
            this.f4931o = false;
        } else {
            this.f4917a.i();
        }
    }

    private void v() {
        int i10;
        if (this.f4920d == null) {
            this.f4920d = new b();
        }
        this.f4931o = true;
        this.f4929m = true;
        if (this.f4928l || (i10 = this.f4924h) <= 0) {
            this.f4920d.run();
        } else {
            n0.o0(this.f4919c, this.f4920d, (long) i10);
        }
        this.f4928l = true;
    }

    public abstract boolean a(int i10);

    public abstract boolean b(int i10);

    /* access modifiers changed from: package-private */
    public void c() {
        long uptimeMillis = SystemClock.uptimeMillis();
        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
        this.f4919c.onTouchEvent(obtain);
        obtain.recycle();
    }

    public abstract void j(int i10, int i11);

    @NonNull
    public a k(int i10) {
        this.f4924h = i10;
        return this;
    }

    @NonNull
    public a l(int i10) {
        this.f4923g = i10;
        return this;
    }

    public a m(boolean z10) {
        if (this.f4932p && !z10) {
            i();
        }
        this.f4932p = z10;
        return this;
    }

    @NonNull
    public a n(float f10, float f11) {
        float[] fArr = this.f4922f;
        fArr[0] = f10;
        fArr[1] = f11;
        return this;
    }

    @NonNull
    public a o(float f10, float f11) {
        float[] fArr = this.f4927k;
        fArr[0] = f10 / 1000.0f;
        fArr[1] = f11 / 1000.0f;
        return this;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0013, code lost:
        if (r0 != 3) goto L_0x0058;
     */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0060 A[ORIG_RETURN, RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean onTouch(android.view.View r6, android.view.MotionEvent r7) {
        /*
            r5 = this;
            boolean r0 = r5.f4932p
            r1 = 0
            if (r0 != 0) goto L_0x0006
            return r1
        L_0x0006:
            int r0 = r7.getActionMasked()
            r2 = 1
            if (r0 == 0) goto L_0x001a
            if (r0 == r2) goto L_0x0016
            r3 = 2
            if (r0 == r3) goto L_0x001e
            r6 = 3
            if (r0 == r6) goto L_0x0016
            goto L_0x0058
        L_0x0016:
            r5.i()
            goto L_0x0058
        L_0x001a:
            r5.f4930n = r2
            r5.f4928l = r1
        L_0x001e:
            float r0 = r7.getX()
            int r3 = r6.getWidth()
            float r3 = (float) r3
            android.view.View r4 = r5.f4919c
            int r4 = r4.getWidth()
            float r4 = (float) r4
            float r0 = r5.d(r1, r0, r3, r4)
            float r7 = r7.getY()
            int r6 = r6.getHeight()
            float r6 = (float) r6
            android.view.View r3 = r5.f4919c
            int r3 = r3.getHeight()
            float r3 = (float) r3
            float r6 = r5.d(r2, r7, r6, r3)
            androidx.core.widget.a$a r7 = r5.f4917a
            r7.l(r0, r6)
            boolean r6 = r5.f4931o
            if (r6 != 0) goto L_0x0058
            boolean r6 = r5.u()
            if (r6 == 0) goto L_0x0058
            r5.v()
        L_0x0058:
            boolean r6 = r5.f4933q
            if (r6 == 0) goto L_0x0061
            boolean r6 = r5.f4931o
            if (r6 == 0) goto L_0x0061
            r1 = 1
        L_0x0061:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.widget.a.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    @NonNull
    public a p(float f10, float f11) {
        float[] fArr = this.f4926j;
        fArr[0] = f10 / 1000.0f;
        fArr[1] = f11 / 1000.0f;
        return this;
    }

    @NonNull
    public a q(int i10) {
        this.f4917a.j(i10);
        return this;
    }

    @NonNull
    public a r(int i10) {
        this.f4917a.k(i10);
        return this;
    }

    @NonNull
    public a s(float f10, float f11) {
        float[] fArr = this.f4921e;
        fArr[0] = f10;
        fArr[1] = f11;
        return this;
    }

    @NonNull
    public a t(float f10, float f11) {
        float[] fArr = this.f4925i;
        fArr[0] = f10 / 1000.0f;
        fArr[1] = f11 / 1000.0f;
        return this;
    }

    /* access modifiers changed from: package-private */
    public boolean u() {
        C0058a aVar = this.f4917a;
        int f10 = aVar.f();
        int d10 = aVar.d();
        if ((f10 == 0 || !b(f10)) && (d10 == 0 || !a(d10))) {
            return false;
        }
        return true;
    }
}
