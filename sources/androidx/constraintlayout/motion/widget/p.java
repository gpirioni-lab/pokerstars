package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.util.Log;
import android.util.SparseArray;
import android.view.Display;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.animation.Interpolator;
import androidx.annotation.NonNull;
import androidx.constraintlayout.motion.widget.r;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.k;
import androidx.core.view.f0;
import com.google.android.gms.ads.AdError;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

public class p extends ConstraintLayout implements f0 {
    public static boolean O0;
    private long A;
    private n1.d A0;
    float B;
    private boolean B0;
    private boolean C;
    /* access modifiers changed from: private */
    public h C0;
    boolean D;
    private Runnable D0;
    private i E;
    private int[] E0;
    private float F;
    int F0;
    private float G;
    private int G0;
    int H;
    private boolean H0;
    e I;
    j I0;
    private boolean J0;
    private boolean K;
    private RectF K0;
    private b L;
    private View L0;
    private Matrix M0;
    ArrayList<Integer> N0;
    int O;
    int P;
    int Q;
    int R;
    boolean S;
    float T;

    /* renamed from: a0  reason: collision with root package name */
    float f3426a0;

    /* renamed from: f0  reason: collision with root package name */
    long f3427f0;

    /* renamed from: g0  reason: collision with root package name */
    float f3428g0;

    /* renamed from: h0  reason: collision with root package name */
    private boolean f3429h0;

    /* renamed from: i0  reason: collision with root package name */
    private ArrayList<n> f3430i0;

    /* renamed from: j0  reason: collision with root package name */
    private ArrayList<n> f3431j0;

    /* renamed from: k0  reason: collision with root package name */
    private ArrayList<n> f3432k0;

    /* renamed from: l  reason: collision with root package name */
    r f3433l;

    /* renamed from: l0  reason: collision with root package name */
    private CopyOnWriteArrayList<i> f3434l0;

    /* renamed from: m  reason: collision with root package name */
    Interpolator f3435m;

    /* renamed from: m0  reason: collision with root package name */
    private int f3436m0;

    /* renamed from: n  reason: collision with root package name */
    Interpolator f3437n;

    /* renamed from: n0  reason: collision with root package name */
    private long f3438n0;

    /* renamed from: o  reason: collision with root package name */
    float f3439o;

    /* renamed from: o0  reason: collision with root package name */
    private float f3440o0;
    /* access modifiers changed from: private */

    /* renamed from: p  reason: collision with root package name */
    public int f3441p;

    /* renamed from: p0  reason: collision with root package name */
    private int f3442p0;

    /* renamed from: q  reason: collision with root package name */
    int f3443q;

    /* renamed from: q0  reason: collision with root package name */
    private float f3444q0;
    /* access modifiers changed from: private */

    /* renamed from: r  reason: collision with root package name */
    public int f3445r;

    /* renamed from: r0  reason: collision with root package name */
    boolean f3446r0;

    /* renamed from: s  reason: collision with root package name */
    private int f3447s;

    /* renamed from: s0  reason: collision with root package name */
    protected boolean f3448s0;

    /* renamed from: t  reason: collision with root package name */
    private int f3449t;

    /* renamed from: t0  reason: collision with root package name */
    int f3450t0;

    /* renamed from: u  reason: collision with root package name */
    private boolean f3451u;

    /* renamed from: u0  reason: collision with root package name */
    int f3452u0;

    /* renamed from: v  reason: collision with root package name */
    HashMap<View, m> f3453v;

    /* renamed from: v0  reason: collision with root package name */
    int f3454v0;

    /* renamed from: w  reason: collision with root package name */
    private long f3455w;

    /* renamed from: w0  reason: collision with root package name */
    int f3456w0;

    /* renamed from: x  reason: collision with root package name */
    private float f3457x;

    /* renamed from: x0  reason: collision with root package name */
    int f3458x0;

    /* renamed from: y  reason: collision with root package name */
    float f3459y;

    /* renamed from: y0  reason: collision with root package name */
    int f3460y0;

    /* renamed from: z  reason: collision with root package name */
    float f3461z;

    /* renamed from: z0  reason: collision with root package name */
    float f3462z0;

    class a implements Runnable {
        a() {
        }

        public void run() {
            p.this.C0.a();
        }
    }

    class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f3464a;

        b(p pVar, View view) {
            this.f3464a = view;
        }

        public void run() {
            this.f3464a.setNestedScrollingEnabled(true);
        }
    }

    class c implements Runnable {
        c() {
        }

        public void run() {
            p.this.C0.a();
        }
    }

    static /* synthetic */ class d {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f3466a;

        /* JADX WARNING: Can't wrap try/catch for region: R(8:0|1|2|3|4|5|6|(3:7|8|10)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        static {
            /*
                androidx.constraintlayout.motion.widget.p$j[] r0 = androidx.constraintlayout.motion.widget.p.j.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f3466a = r0
                androidx.constraintlayout.motion.widget.p$j r1 = androidx.constraintlayout.motion.widget.p.j.UNDEFINED     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f3466a     // Catch:{ NoSuchFieldError -> 0x001d }
                androidx.constraintlayout.motion.widget.p$j r1 = androidx.constraintlayout.motion.widget.p.j.SETUP     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f3466a     // Catch:{ NoSuchFieldError -> 0x0028 }
                androidx.constraintlayout.motion.widget.p$j r1 = androidx.constraintlayout.motion.widget.p.j.MOVING     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f3466a     // Catch:{ NoSuchFieldError -> 0x0033 }
                androidx.constraintlayout.motion.widget.p$j r1 = androidx.constraintlayout.motion.widget.p.j.FINISHED     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.p.d.<clinit>():void");
        }
    }

    private class e {

        /* renamed from: a  reason: collision with root package name */
        float[] f3467a;

        /* renamed from: b  reason: collision with root package name */
        int[] f3468b;

        /* renamed from: c  reason: collision with root package name */
        float[] f3469c;

        /* renamed from: d  reason: collision with root package name */
        Path f3470d;

        /* renamed from: e  reason: collision with root package name */
        Paint f3471e;

        /* renamed from: f  reason: collision with root package name */
        Paint f3472f;

        /* renamed from: g  reason: collision with root package name */
        Paint f3473g;

        /* renamed from: h  reason: collision with root package name */
        Paint f3474h;

        /* renamed from: i  reason: collision with root package name */
        Paint f3475i;

        /* renamed from: j  reason: collision with root package name */
        private float[] f3476j;

        /* renamed from: k  reason: collision with root package name */
        final int f3477k = -21965;

        /* renamed from: l  reason: collision with root package name */
        final int f3478l = -2067046;

        /* renamed from: m  reason: collision with root package name */
        final int f3479m = -13391360;

        /* renamed from: n  reason: collision with root package name */
        final int f3480n = 1996488704;

        /* renamed from: o  reason: collision with root package name */
        final int f3481o = 10;

        /* renamed from: p  reason: collision with root package name */
        DashPathEffect f3482p;

        /* renamed from: q  reason: collision with root package name */
        int f3483q;

        /* renamed from: r  reason: collision with root package name */
        Rect f3484r = new Rect();

        /* renamed from: s  reason: collision with root package name */
        boolean f3485s = false;

        /* renamed from: t  reason: collision with root package name */
        int f3486t = 1;

        public e() {
            Paint paint = new Paint();
            this.f3471e = paint;
            paint.setAntiAlias(true);
            this.f3471e.setColor(-21965);
            this.f3471e.setStrokeWidth(2.0f);
            this.f3471e.setStyle(Paint.Style.STROKE);
            Paint paint2 = new Paint();
            this.f3472f = paint2;
            paint2.setAntiAlias(true);
            this.f3472f.setColor(-2067046);
            this.f3472f.setStrokeWidth(2.0f);
            this.f3472f.setStyle(Paint.Style.STROKE);
            Paint paint3 = new Paint();
            this.f3473g = paint3;
            paint3.setAntiAlias(true);
            this.f3473g.setColor(-13391360);
            this.f3473g.setStrokeWidth(2.0f);
            this.f3473g.setStyle(Paint.Style.STROKE);
            Paint paint4 = new Paint();
            this.f3474h = paint4;
            paint4.setAntiAlias(true);
            this.f3474h.setColor(-13391360);
            this.f3474h.setTextSize(p.this.getContext().getResources().getDisplayMetrics().density * 12.0f);
            this.f3476j = new float[8];
            Paint paint5 = new Paint();
            this.f3475i = paint5;
            paint5.setAntiAlias(true);
            DashPathEffect dashPathEffect = new DashPathEffect(new float[]{4.0f, 8.0f}, 0.0f);
            this.f3482p = dashPathEffect;
            this.f3473g.setPathEffect(dashPathEffect);
            this.f3469c = new float[100];
            this.f3468b = new int[50];
            if (this.f3485s) {
                this.f3471e.setStrokeWidth(8.0f);
                this.f3475i.setStrokeWidth(8.0f);
                this.f3472f.setStrokeWidth(8.0f);
                this.f3486t = 4;
            }
        }

        private void c(Canvas canvas) {
            canvas.drawLines(this.f3467a, this.f3471e);
        }

        private void d(Canvas canvas) {
            boolean z10 = false;
            boolean z11 = false;
            for (int i10 = 0; i10 < this.f3483q; i10++) {
                int i11 = this.f3468b[i10];
                if (i11 == 1) {
                    z10 = true;
                }
                if (i11 == 0) {
                    z11 = true;
                }
            }
            if (z10) {
                g(canvas);
            }
            if (z11) {
                e(canvas);
            }
        }

        private void e(Canvas canvas) {
            float[] fArr = this.f3467a;
            float f10 = fArr[0];
            float f11 = fArr[1];
            float f12 = fArr[fArr.length - 2];
            float f13 = fArr[fArr.length - 1];
            canvas.drawLine(Math.min(f10, f12), Math.max(f11, f13), Math.max(f10, f12), Math.max(f11, f13), this.f3473g);
            canvas.drawLine(Math.min(f10, f12), Math.min(f11, f13), Math.min(f10, f12), Math.max(f11, f13), this.f3473g);
        }

        private void f(Canvas canvas, float f10, float f11) {
            Canvas canvas2 = canvas;
            float[] fArr = this.f3467a;
            float f12 = fArr[0];
            float f13 = fArr[1];
            float f14 = fArr[fArr.length - 2];
            float f15 = fArr[fArr.length - 1];
            float min = Math.min(f12, f14);
            float max = Math.max(f13, f15);
            float min2 = f10 - Math.min(f12, f14);
            float max2 = Math.max(f13, f15) - f11;
            String str = "" + (((float) ((int) (((double) ((min2 * 100.0f) / Math.abs(f14 - f12))) + 0.5d))) / 100.0f);
            l(str, this.f3474h);
            canvas2.drawText(str, ((min2 / 2.0f) - ((float) (this.f3484r.width() / 2))) + min, f11 - 20.0f, this.f3474h);
            canvas.drawLine(f10, f11, Math.min(f12, f14), f11, this.f3473g);
            String str2 = "" + (((float) ((int) (((double) ((max2 * 100.0f) / Math.abs(f15 - f13))) + 0.5d))) / 100.0f);
            l(str2, this.f3474h);
            canvas2.drawText(str2, f10 + 5.0f, max - ((max2 / 2.0f) - ((float) (this.f3484r.height() / 2))), this.f3474h);
            canvas.drawLine(f10, f11, f10, Math.max(f13, f15), this.f3473g);
        }

        private void g(Canvas canvas) {
            float[] fArr = this.f3467a;
            canvas.drawLine(fArr[0], fArr[1], fArr[fArr.length - 2], fArr[fArr.length - 1], this.f3473g);
        }

        private void h(Canvas canvas, float f10, float f11) {
            float[] fArr = this.f3467a;
            float f12 = fArr[0];
            float f13 = fArr[1];
            float f14 = fArr[fArr.length - 2];
            float f15 = fArr[fArr.length - 1];
            float hypot = (float) Math.hypot((double) (f12 - f14), (double) (f13 - f15));
            float f16 = f14 - f12;
            float f17 = f15 - f13;
            float f18 = (((f10 - f12) * f16) + ((f11 - f13) * f17)) / (hypot * hypot);
            float f19 = f12 + (f16 * f18);
            float f20 = f13 + (f18 * f17);
            Path path = new Path();
            path.moveTo(f10, f11);
            path.lineTo(f19, f20);
            float hypot2 = (float) Math.hypot((double) (f19 - f10), (double) (f20 - f11));
            String str = "" + (((float) ((int) ((hypot2 * 100.0f) / hypot))) / 100.0f);
            l(str, this.f3474h);
            canvas.drawTextOnPath(str, path, (hypot2 / 2.0f) - ((float) (this.f3484r.width() / 2)), -20.0f, this.f3474h);
            canvas.drawLine(f10, f11, f19, f20, this.f3473g);
        }

        private void i(Canvas canvas, float f10, float f11, int i10, int i11) {
            Canvas canvas2 = canvas;
            String str = "" + (((float) ((int) (((double) (((f10 - ((float) (i10 / 2))) * 100.0f) / ((float) (p.this.getWidth() - i10)))) + 0.5d))) / 100.0f);
            l(str, this.f3474h);
            canvas2.drawText(str, ((f10 / 2.0f) - ((float) (this.f3484r.width() / 2))) + 0.0f, f11 - 20.0f, this.f3474h);
            canvas.drawLine(f10, f11, Math.min(0.0f, 1.0f), f11, this.f3473g);
            String str2 = "" + (((float) ((int) (((double) (((f11 - ((float) (i11 / 2))) * 100.0f) / ((float) (p.this.getHeight() - i11)))) + 0.5d))) / 100.0f);
            l(str2, this.f3474h);
            canvas2.drawText(str2, f10 + 5.0f, 0.0f - ((f11 / 2.0f) - ((float) (this.f3484r.height() / 2))), this.f3474h);
            canvas.drawLine(f10, f11, f10, Math.max(0.0f, 1.0f), this.f3473g);
        }

        private void j(Canvas canvas, m mVar) {
            this.f3470d.reset();
            for (int i10 = 0; i10 <= 50; i10++) {
                mVar.d(((float) i10) / ((float) 50), this.f3476j, 0);
                Path path = this.f3470d;
                float[] fArr = this.f3476j;
                path.moveTo(fArr[0], fArr[1]);
                Path path2 = this.f3470d;
                float[] fArr2 = this.f3476j;
                path2.lineTo(fArr2[2], fArr2[3]);
                Path path3 = this.f3470d;
                float[] fArr3 = this.f3476j;
                path3.lineTo(fArr3[4], fArr3[5]);
                Path path4 = this.f3470d;
                float[] fArr4 = this.f3476j;
                path4.lineTo(fArr4[6], fArr4[7]);
                this.f3470d.close();
            }
            this.f3471e.setColor(1140850688);
            canvas.translate(2.0f, 2.0f);
            canvas.drawPath(this.f3470d, this.f3471e);
            canvas.translate(-2.0f, -2.0f);
            this.f3471e.setColor(-65536);
            canvas.drawPath(this.f3470d, this.f3471e);
        }

        private void k(Canvas canvas, int i10, int i11, m mVar) {
            int i12;
            int i13;
            float f10;
            float f11;
            Canvas canvas2 = canvas;
            int i14 = i10;
            m mVar2 = mVar;
            View view = mVar2.f3397b;
            if (view != null) {
                i13 = view.getWidth();
                i12 = mVar2.f3397b.getHeight();
            } else {
                i13 = 0;
                i12 = 0;
            }
            for (int i15 = 1; i15 < i11 - 1; i15++) {
                if (i14 != 4 || this.f3468b[i15 - 1] != 0) {
                    float[] fArr = this.f3469c;
                    int i16 = i15 * 2;
                    float f12 = fArr[i16];
                    float f13 = fArr[i16 + 1];
                    this.f3470d.reset();
                    this.f3470d.moveTo(f12, f13 + 10.0f);
                    this.f3470d.lineTo(f12 + 10.0f, f13);
                    this.f3470d.lineTo(f12, f13 - 10.0f);
                    this.f3470d.lineTo(f12 - 10.0f, f13);
                    this.f3470d.close();
                    int i17 = i15 - 1;
                    mVar2.m(i17);
                    if (i14 == 4) {
                        int i18 = this.f3468b[i17];
                        if (i18 == 1) {
                            h(canvas2, f12 - 0.0f, f13 - 0.0f);
                        } else if (i18 == 0) {
                            f(canvas2, f12 - 0.0f, f13 - 0.0f);
                        } else if (i18 == 2) {
                            f11 = f13;
                            f10 = f12;
                            i(canvas, f12 - 0.0f, f13 - 0.0f, i13, i12);
                            canvas2.drawPath(this.f3470d, this.f3475i);
                        }
                        f11 = f13;
                        f10 = f12;
                        canvas2.drawPath(this.f3470d, this.f3475i);
                    } else {
                        f11 = f13;
                        f10 = f12;
                    }
                    if (i14 == 2) {
                        h(canvas2, f10 - 0.0f, f11 - 0.0f);
                    }
                    if (i14 == 3) {
                        f(canvas2, f10 - 0.0f, f11 - 0.0f);
                    }
                    if (i14 == 6) {
                        i(canvas, f10 - 0.0f, f11 - 0.0f, i13, i12);
                    }
                    canvas2.drawPath(this.f3470d, this.f3475i);
                }
            }
            float[] fArr2 = this.f3467a;
            if (fArr2.length > 1) {
                canvas2.drawCircle(fArr2[0], fArr2[1], 8.0f, this.f3472f);
                float[] fArr3 = this.f3467a;
                canvas2.drawCircle(fArr3[fArr3.length - 2], fArr3[fArr3.length - 1], 8.0f, this.f3472f);
            }
        }

        public void a(Canvas canvas, HashMap<View, m> hashMap, int i10, int i11) {
            if (hashMap != null && hashMap.size() != 0) {
                canvas.save();
                if (!p.this.isInEditMode() && (i11 & 1) == 2) {
                    String str = p.this.getContext().getResources().getResourceName(p.this.f3445r) + ":" + p.this.getProgress();
                    canvas.drawText(str, 10.0f, (float) (p.this.getHeight() - 30), this.f3474h);
                    canvas.drawText(str, 11.0f, (float) (p.this.getHeight() - 29), this.f3471e);
                }
                for (m next : hashMap.values()) {
                    int l10 = next.l();
                    if (i11 > 0 && l10 == 0) {
                        l10 = 1;
                    }
                    if (l10 != 0) {
                        this.f3483q = next.b(this.f3469c, this.f3468b);
                        if (l10 >= 1) {
                            int i12 = i10 / 16;
                            float[] fArr = this.f3467a;
                            if (fArr == null || fArr.length != i12 * 2) {
                                this.f3467a = new float[(i12 * 2)];
                                this.f3470d = new Path();
                            }
                            int i13 = this.f3486t;
                            canvas.translate((float) i13, (float) i13);
                            this.f3471e.setColor(1996488704);
                            this.f3475i.setColor(1996488704);
                            this.f3472f.setColor(1996488704);
                            this.f3473g.setColor(1996488704);
                            next.c(this.f3467a, i12);
                            b(canvas, l10, this.f3483q, next);
                            this.f3471e.setColor(-21965);
                            this.f3472f.setColor(-2067046);
                            this.f3475i.setColor(-2067046);
                            this.f3473g.setColor(-13391360);
                            int i14 = this.f3486t;
                            canvas.translate((float) (-i14), (float) (-i14));
                            b(canvas, l10, this.f3483q, next);
                            if (l10 == 5) {
                                j(canvas, next);
                            }
                        }
                    }
                }
                canvas.restore();
            }
        }

        public void b(Canvas canvas, int i10, int i11, m mVar) {
            if (i10 == 4) {
                d(canvas);
            }
            if (i10 == 2) {
                g(canvas);
            }
            if (i10 == 3) {
                e(canvas);
            }
            c(canvas);
            k(canvas, i10, i11, mVar);
        }

        /* access modifiers changed from: package-private */
        public void l(String str, Paint paint) {
            paint.getTextBounds(str, 0, str.length(), this.f3484r);
        }
    }

    protected interface f {
        void a();

        void b(MotionEvent motionEvent);

        float c();

        float d();

        void e(int i10);
    }

    private static class g implements f {

        /* renamed from: b  reason: collision with root package name */
        private static g f3488b = new g();

        /* renamed from: a  reason: collision with root package name */
        VelocityTracker f3489a;

        private g() {
        }

        public static g f() {
            f3488b.f3489a = VelocityTracker.obtain();
            return f3488b;
        }

        public void a() {
            VelocityTracker velocityTracker = this.f3489a;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f3489a = null;
            }
        }

        public void b(MotionEvent motionEvent) {
            VelocityTracker velocityTracker = this.f3489a;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
        }

        public float c() {
            VelocityTracker velocityTracker = this.f3489a;
            if (velocityTracker != null) {
                return velocityTracker.getYVelocity();
            }
            return 0.0f;
        }

        public float d() {
            VelocityTracker velocityTracker = this.f3489a;
            if (velocityTracker != null) {
                return velocityTracker.getXVelocity();
            }
            return 0.0f;
        }

        public void e(int i10) {
            VelocityTracker velocityTracker = this.f3489a;
            if (velocityTracker != null) {
                velocityTracker.computeCurrentVelocity(i10);
            }
        }
    }

    class h {

        /* renamed from: a  reason: collision with root package name */
        float f3490a = Float.NaN;

        /* renamed from: b  reason: collision with root package name */
        float f3491b = Float.NaN;

        /* renamed from: c  reason: collision with root package name */
        int f3492c = -1;

        /* renamed from: d  reason: collision with root package name */
        int f3493d = -1;

        /* renamed from: e  reason: collision with root package name */
        final String f3494e = "motion.progress";

        /* renamed from: f  reason: collision with root package name */
        final String f3495f = "motion.velocity";

        /* renamed from: g  reason: collision with root package name */
        final String f3496g = "motion.StartState";

        /* renamed from: h  reason: collision with root package name */
        final String f3497h = "motion.EndState";

        h() {
        }

        /* access modifiers changed from: package-private */
        public void a() {
            int i10 = this.f3492c;
            if (!(i10 == -1 && this.f3493d == -1)) {
                if (i10 == -1) {
                    p.this.E(this.f3493d);
                } else {
                    int i11 = this.f3493d;
                    if (i11 == -1) {
                        p.this.setState(i10, -1, -1);
                    } else {
                        p.this.z(i10, i11);
                    }
                }
                p.this.setState(j.SETUP);
            }
            if (!Float.isNaN(this.f3491b)) {
                p.this.y(this.f3490a, this.f3491b);
                this.f3490a = Float.NaN;
                this.f3491b = Float.NaN;
                this.f3492c = -1;
                this.f3493d = -1;
            } else if (!Float.isNaN(this.f3490a)) {
                p.this.setProgress(this.f3490a);
            }
        }

        public Bundle b() {
            Bundle bundle = new Bundle();
            bundle.putFloat("motion.progress", this.f3490a);
            bundle.putFloat("motion.velocity", this.f3491b);
            bundle.putInt("motion.StartState", this.f3492c);
            bundle.putInt("motion.EndState", this.f3493d);
            return bundle;
        }

        public void c() {
            this.f3493d = p.this.f3445r;
            this.f3492c = p.this.f3441p;
            this.f3491b = p.this.getVelocity();
            this.f3490a = p.this.getProgress();
        }

        public void d(int i10) {
            this.f3493d = i10;
        }

        public void e(float f10) {
            this.f3490a = f10;
        }

        public void f(int i10) {
            this.f3492c = i10;
        }

        public void g(Bundle bundle) {
            this.f3490a = bundle.getFloat("motion.progress");
            this.f3491b = bundle.getFloat("motion.velocity");
            this.f3492c = bundle.getInt("motion.StartState");
            this.f3493d = bundle.getInt("motion.EndState");
        }

        public void h(float f10) {
            this.f3491b = f10;
        }
    }

    public interface i {
        void a(p pVar, int i10, int i11, float f10);

        void b(p pVar, int i10);

        void c(p pVar, int i10, int i11);

        void d(p pVar, int i10, boolean z10, float f10);
    }

    enum j {
        UNDEFINED,
        SETUP,
        MOVING,
        FINISHED
    }

    private static boolean K(float f10, float f11, float f12) {
        if (f10 > 0.0f) {
            float f13 = f10 / f12;
            return f11 + ((f10 * f13) - (((f12 * f13) * f13) / 2.0f)) > 1.0f;
        }
        float f14 = (-f10) / f12;
        return f11 + ((f10 * f14) + (((f12 * f14) * f14) / 2.0f)) < 0.0f;
    }

    private boolean h(View view, MotionEvent motionEvent, float f10, float f11) {
        Matrix matrix = view.getMatrix();
        if (matrix.isIdentity()) {
            motionEvent.offsetLocation(f10, f11);
            boolean onTouchEvent = view.onTouchEvent(motionEvent);
            motionEvent.offsetLocation(-f10, -f11);
            return onTouchEvent;
        }
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.offsetLocation(f10, f11);
        if (this.M0 == null) {
            this.M0 = new Matrix();
        }
        matrix.invert(this.M0);
        obtain.transform(this.M0);
        boolean onTouchEvent2 = view.onTouchEvent(obtain);
        obtain.recycle();
        return onTouchEvent2;
    }

    private void k() {
        boolean z10;
        float signum = Math.signum(this.B - this.f3461z);
        long nanoTime = getNanoTime();
        Interpolator interpolator = this.f3435m;
        float f10 = this.f3461z + (((((float) (nanoTime - this.A)) * signum) * 1.0E-9f) / this.f3457x);
        if (this.C) {
            f10 = this.B;
        }
        int i10 = (signum > 0.0f ? 1 : (signum == 0.0f ? 0 : -1));
        if ((i10 <= 0 || f10 < this.B) && (signum > 0.0f || f10 > this.B)) {
            z10 = false;
        } else {
            f10 = this.B;
            z10 = true;
        }
        if (interpolator != null && !z10) {
            if (this.K) {
                f10 = interpolator.getInterpolation(((float) (nanoTime - this.f3455w)) * 1.0E-9f);
            } else {
                f10 = interpolator.getInterpolation(f10);
            }
        }
        if ((i10 > 0 && f10 >= this.B) || (signum <= 0.0f && f10 <= this.B)) {
            f10 = this.B;
        }
        this.f3462z0 = f10;
        int childCount = getChildCount();
        long nanoTime2 = getNanoTime();
        Interpolator interpolator2 = this.f3437n;
        if (interpolator2 != null) {
            f10 = interpolator2.getInterpolation(f10);
        }
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            m mVar = this.f3453v.get(childAt);
            if (mVar != null) {
                mVar.q(childAt, f10, nanoTime2, this.A0);
            }
        }
        if (this.f3448s0) {
            requestLayout();
        }
    }

    private void l() {
        CopyOnWriteArrayList<i> copyOnWriteArrayList;
        if ((this.E != null || ((copyOnWriteArrayList = this.f3434l0) != null && !copyOnWriteArrayList.isEmpty())) && this.f3444q0 != this.f3459y) {
            if (this.f3442p0 != -1) {
                i iVar = this.E;
                if (iVar != null) {
                    iVar.c(this, this.f3441p, this.f3445r);
                }
                CopyOnWriteArrayList<i> copyOnWriteArrayList2 = this.f3434l0;
                if (copyOnWriteArrayList2 != null) {
                    Iterator<i> it = copyOnWriteArrayList2.iterator();
                    while (it.hasNext()) {
                        it.next().c(this, this.f3441p, this.f3445r);
                    }
                }
                this.f3446r0 = true;
            }
            this.f3442p0 = -1;
            float f10 = this.f3459y;
            this.f3444q0 = f10;
            i iVar2 = this.E;
            if (iVar2 != null) {
                iVar2.a(this, this.f3441p, this.f3445r, f10);
            }
            CopyOnWriteArrayList<i> copyOnWriteArrayList3 = this.f3434l0;
            if (copyOnWriteArrayList3 != null) {
                Iterator<i> it2 = copyOnWriteArrayList3.iterator();
                while (it2.hasNext()) {
                    it2.next().a(this, this.f3441p, this.f3445r, this.f3459y);
                }
            }
            this.f3446r0 = true;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0039  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean s(float r8, float r9, android.view.View r10, android.view.MotionEvent r11) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof android.view.ViewGroup
            r1 = 1
            if (r0 == 0) goto L_0x0036
            r0 = r10
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            int r2 = r0.getChildCount()
            int r2 = r2 - r1
        L_0x000d:
            if (r2 < 0) goto L_0x0036
            android.view.View r3 = r0.getChildAt(r2)
            int r4 = r3.getLeft()
            float r4 = (float) r4
            float r4 = r4 + r8
            int r5 = r10.getScrollX()
            float r5 = (float) r5
            float r4 = r4 - r5
            int r5 = r3.getTop()
            float r5 = (float) r5
            float r5 = r5 + r9
            int r6 = r10.getScrollY()
            float r6 = (float) r6
            float r5 = r5 - r6
            boolean r3 = r7.s(r4, r5, r3, r11)
            if (r3 == 0) goto L_0x0033
            r0 = 1
            goto L_0x0037
        L_0x0033:
            int r2 = r2 + -1
            goto L_0x000d
        L_0x0036:
            r0 = 0
        L_0x0037:
            if (r0 != 0) goto L_0x0075
            android.graphics.RectF r2 = r7.K0
            int r3 = r10.getRight()
            float r3 = (float) r3
            float r3 = r3 + r8
            int r4 = r10.getLeft()
            float r4 = (float) r4
            float r3 = r3 - r4
            int r4 = r10.getBottom()
            float r4 = (float) r4
            float r4 = r4 + r9
            int r5 = r10.getTop()
            float r5 = (float) r5
            float r4 = r4 - r5
            r2.set(r8, r9, r3, r4)
            int r2 = r11.getAction()
            if (r2 != 0) goto L_0x006c
            android.graphics.RectF r2 = r7.K0
            float r3 = r11.getX()
            float r4 = r11.getY()
            boolean r2 = r2.contains(r3, r4)
            if (r2 == 0) goto L_0x0075
        L_0x006c:
            float r8 = -r8
            float r9 = -r9
            boolean r8 = r7.h(r10, r11, r8, r9)
            if (r8 == 0) goto L_0x0075
            goto L_0x0076
        L_0x0075:
            r1 = r0
        L_0x0076:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.p.s(float, float, android.view.View, android.view.MotionEvent):boolean");
    }

    private void w() {
        CopyOnWriteArrayList<i> copyOnWriteArrayList;
        if (this.E != null || ((copyOnWriteArrayList = this.f3434l0) != null && !copyOnWriteArrayList.isEmpty())) {
            this.f3446r0 = false;
            Iterator<Integer> it = this.N0.iterator();
            while (it.hasNext()) {
                Integer next = it.next();
                i iVar = this.E;
                if (iVar != null) {
                    iVar.b(this, next.intValue());
                }
                CopyOnWriteArrayList<i> copyOnWriteArrayList2 = this.f3434l0;
                if (copyOnWriteArrayList2 != null) {
                    Iterator<i> it2 = copyOnWriteArrayList2.iterator();
                    while (it2.hasNext()) {
                        it2.next().b(this, next.intValue());
                    }
                }
            }
            this.N0.clear();
        }
    }

    public void A(int i10, float f10, float f11) {
        if (this.f3433l != null && this.f3461z != f10) {
            this.K = true;
            this.f3455w = getNanoTime();
            this.f3457x = ((float) this.f3433l.n()) / 1000.0f;
            this.B = f10;
            this.D = true;
            if (!(i10 == 0 || i10 == 1 || i10 == 2)) {
                if (i10 == 4) {
                    this.f3433l.r();
                    throw null;
                } else if (i10 != 5) {
                    if (!(i10 == 6 || i10 == 7)) {
                        this.C = false;
                        this.f3455w = getNanoTime();
                        invalidate();
                        return;
                    }
                } else if (K(f11, this.f3461z, this.f3433l.r())) {
                    this.f3433l.r();
                    throw null;
                } else {
                    this.f3433l.r();
                    this.f3433l.s();
                    throw null;
                }
            }
            if (this.f3433l.i() == 0) {
                this.f3433l.r();
                this.f3433l.s();
                throw null;
            }
            this.f3433l.y();
            this.f3433l.z();
            this.f3433l.x();
            this.f3433l.A();
            this.f3433l.w();
            throw null;
        }
    }

    public void B() {
        g(1.0f);
        this.D0 = null;
    }

    public void C(Runnable runnable) {
        g(1.0f);
        this.D0 = runnable;
    }

    public void D() {
        g(0.0f);
    }

    public void E(int i10) {
        if (!isAttachedToWindow()) {
            if (this.C0 == null) {
                this.C0 = new h();
            }
            this.C0.d(i10);
            return;
        }
        F(i10, -1, -1);
    }

    public void F(int i10, int i11, int i12) {
        G(i10, i11, i12, -1);
    }

    public void G(int i10, int i11, int i12, int i13) {
        k kVar;
        int a10;
        r rVar = this.f3433l;
        if (!(rVar == null || (kVar = rVar.f3519b) == null || (a10 = kVar.a(this.f3443q, i10, (float) i11, (float) i12)) == -1)) {
            i10 = a10;
        }
        int i14 = this.f3443q;
        if (i14 != i10) {
            if (this.f3441p == i10) {
                g(0.0f);
                if (i13 > 0) {
                    this.f3457x = ((float) i13) / 1000.0f;
                }
            } else if (this.f3445r == i10) {
                g(1.0f);
                if (i13 > 0) {
                    this.f3457x = ((float) i13) / 1000.0f;
                }
            } else {
                this.f3445r = i10;
                if (i14 != -1) {
                    z(i14, i10);
                    g(1.0f);
                    this.f3461z = 0.0f;
                    B();
                    if (i13 > 0) {
                        this.f3457x = ((float) i13) / 1000.0f;
                        return;
                    }
                    return;
                }
                this.K = false;
                this.B = 1.0f;
                this.f3459y = 0.0f;
                this.f3461z = 0.0f;
                this.A = getNanoTime();
                this.f3455w = getNanoTime();
                this.C = false;
                this.f3435m = null;
                if (i13 == -1) {
                    this.f3457x = ((float) this.f3433l.n()) / 1000.0f;
                }
                this.f3441p = -1;
                this.f3433l.T(-1, this.f3445r);
                SparseArray sparseArray = new SparseArray();
                if (i13 == 0) {
                    this.f3457x = ((float) this.f3433l.n()) / 1000.0f;
                } else if (i13 > 0) {
                    this.f3457x = ((float) i13) / 1000.0f;
                }
                int childCount = getChildCount();
                this.f3453v.clear();
                for (int i15 = 0; i15 < childCount; i15++) {
                    View childAt = getChildAt(i15);
                    this.f3453v.put(childAt, new m(childAt));
                    sparseArray.put(childAt.getId(), this.f3453v.get(childAt));
                }
                this.D = true;
                this.f3433l.j(i10);
                throw null;
            }
        }
    }

    public void H() {
        this.f3433l.j(this.f3441p);
        this.f3433l.j(this.f3445r);
        throw null;
    }

    public void I(int i10, androidx.constraintlayout.widget.d dVar) {
        r rVar = this.f3433l;
        if (rVar != null) {
            rVar.Q(i10, dVar);
        }
        H();
        if (this.f3443q == i10) {
            dVar.i(this);
        }
    }

    public void J(int i10, View... viewArr) {
        r rVar = this.f3433l;
        if (rVar != null) {
            rVar.Y(i10, viewArr);
        } else {
            Log.e("MotionLayout", " no motionScene");
        }
    }

    /* access modifiers changed from: protected */
    public void dispatchDraw(Canvas canvas) {
        String str;
        v vVar;
        ArrayList<n> arrayList = this.f3432k0;
        if (arrayList != null) {
            Iterator<n> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().z(canvas);
            }
        }
        j(false);
        r rVar = this.f3433l;
        if (!(rVar == null || (vVar = rVar.f3536s) == null)) {
            vVar.c();
        }
        super.dispatchDraw(canvas);
        if (this.f3433l != null) {
            if ((this.H & 1) == 1 && !isInEditMode()) {
                this.f3436m0++;
                long nanoTime = getNanoTime();
                long j10 = this.f3438n0;
                if (j10 != -1) {
                    long j11 = nanoTime - j10;
                    if (j11 > 200000000) {
                        this.f3440o0 = ((float) ((int) ((((float) this.f3436m0) / (((float) j11) * 1.0E-9f)) * 100.0f))) / 100.0f;
                        this.f3436m0 = 0;
                        this.f3438n0 = nanoTime;
                    }
                } else {
                    this.f3438n0 = nanoTime;
                }
                Paint paint = new Paint();
                paint.setTextSize(42.0f);
                StringBuilder sb2 = new StringBuilder();
                sb2.append(this.f3440o0 + " fps " + a.d(this, this.f3441p) + " -> ");
                sb2.append(a.d(this, this.f3445r));
                sb2.append(" (progress: ");
                sb2.append(((float) ((int) (getProgress() * 1000.0f))) / 10.0f);
                sb2.append(" ) state=");
                int i10 = this.f3443q;
                if (i10 == -1) {
                    str = AdError.UNDEFINED_DOMAIN;
                } else {
                    str = a.d(this, i10);
                }
                sb2.append(str);
                String sb3 = sb2.toString();
                paint.setColor(-16777216);
                canvas.drawText(sb3, 11.0f, (float) (getHeight() - 29), paint);
                paint.setColor(-7864184);
                canvas.drawText(sb3, 10.0f, (float) (getHeight() - 30), paint);
            }
            if (this.H > 1) {
                if (this.I == null) {
                    this.I = new e();
                }
                this.I.a(canvas, this.f3453v, this.f3433l.n(), this.H);
            }
            ArrayList<n> arrayList2 = this.f3432k0;
            if (arrayList2 != null) {
                Iterator<n> it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    it2.next().y(canvas);
                }
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void g(float f10) {
        r rVar = this.f3433l;
        if (rVar != null) {
            float f11 = this.f3461z;
            float f12 = this.f3459y;
            if (f11 != f12 && this.C) {
                this.f3461z = f12;
            }
            float f13 = this.f3461z;
            if (f13 != f10) {
                this.K = false;
                this.B = f10;
                this.f3457x = ((float) rVar.n()) / 1000.0f;
                setProgress(this.B);
                this.f3435m = null;
                this.f3437n = this.f3433l.q();
                this.C = false;
                this.f3455w = getNanoTime();
                this.D = true;
                this.f3459y = f13;
                this.f3461z = f13;
                invalidate();
            }
        }
    }

    public int[] getConstraintSetIds() {
        r rVar = this.f3433l;
        if (rVar == null) {
            return null;
        }
        return rVar.l();
    }

    public int getCurrentState() {
        return this.f3443q;
    }

    public ArrayList<r.b> getDefinedTransitions() {
        r rVar = this.f3433l;
        if (rVar == null) {
            return null;
        }
        return rVar.m();
    }

    public b getDesignTool() {
        if (this.L == null) {
            this.L = new b(this);
        }
        return this.L;
    }

    public int getEndState() {
        return this.f3445r;
    }

    /* access modifiers changed from: protected */
    public long getNanoTime() {
        return System.nanoTime();
    }

    public float getProgress() {
        return this.f3461z;
    }

    public r getScene() {
        return this.f3433l;
    }

    public int getStartState() {
        return this.f3441p;
    }

    public float getTargetPosition() {
        return this.B;
    }

    public Bundle getTransitionState() {
        if (this.C0 == null) {
            this.C0 = new h();
        }
        this.C0.c();
        return this.C0.b();
    }

    public long getTransitionTimeMs() {
        r rVar = this.f3433l;
        if (rVar != null) {
            this.f3457x = ((float) rVar.n()) / 1000.0f;
        }
        return (long) (this.f3457x * 1000.0f);
    }

    public float getVelocity() {
        return this.f3439o;
    }

    /* access modifiers changed from: package-private */
    public void i(boolean z10) {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            m mVar = this.f3453v.get(getChildAt(i10));
            if (mVar != null) {
                mVar.e(z10);
            }
        }
    }

    public boolean isAttachedToWindow() {
        return super.isAttachedToWindow();
    }

    /* access modifiers changed from: package-private */
    public void j(boolean z10) {
        boolean z11;
        float f10;
        boolean z12;
        boolean z13;
        float f11;
        boolean z14;
        int i10;
        int i11;
        float f12;
        boolean z15;
        if (this.A == -1) {
            this.A = getNanoTime();
        }
        float f13 = this.f3461z;
        if (f13 > 0.0f && f13 < 1.0f) {
            this.f3443q = -1;
        }
        boolean z16 = false;
        if (this.f3429h0 || (this.D && (z10 || this.B != f13))) {
            float signum = Math.signum(this.B - f13);
            long nanoTime = getNanoTime();
            Interpolator interpolator = this.f3435m;
            if (!(interpolator instanceof o)) {
                f10 = ((((float) (nanoTime - this.A)) * signum) * 1.0E-9f) / this.f3457x;
            } else {
                f10 = 0.0f;
            }
            float f14 = this.f3461z + f10;
            if (this.C) {
                f14 = this.B;
            }
            int i12 = (signum > 0.0f ? 1 : (signum == 0.0f ? 0 : -1));
            if ((i12 <= 0 || f14 < this.B) && (signum > 0.0f || f14 > this.B)) {
                z12 = false;
            } else {
                f14 = this.B;
                this.D = false;
                z12 = true;
            }
            this.f3461z = f14;
            this.f3459y = f14;
            this.A = nanoTime;
            if (interpolator == null || z12) {
                this.f3439o = f10;
            } else {
                if (this.K) {
                    f12 = interpolator.getInterpolation(((float) (nanoTime - this.f3455w)) * 1.0E-9f);
                    Interpolator interpolator2 = this.f3435m;
                    interpolator2.getClass();
                    this.f3461z = f12;
                    this.A = nanoTime;
                    if (interpolator2 instanceof o) {
                        float a10 = ((o) interpolator2).a();
                        this.f3439o = a10;
                        int i13 = ((Math.abs(a10) * this.f3457x) > 1.0E-5f ? 1 : ((Math.abs(a10) * this.f3457x) == 1.0E-5f ? 0 : -1));
                        if (a10 <= 0.0f || f12 < 1.0f) {
                            z15 = false;
                        } else {
                            this.f3461z = 1.0f;
                            z15 = false;
                            this.D = false;
                            f12 = 1.0f;
                        }
                        if (a10 < 0.0f && f12 <= 0.0f) {
                            this.f3461z = 0.0f;
                            this.D = z15;
                            f14 = 0.0f;
                        }
                    }
                } else {
                    f12 = interpolator.getInterpolation(f14);
                    Interpolator interpolator3 = this.f3435m;
                    if (interpolator3 instanceof o) {
                        this.f3439o = ((o) interpolator3).a();
                    } else {
                        this.f3439o = ((interpolator3.getInterpolation(f14 + f10) - f12) * signum) / f10;
                    }
                }
                f14 = f12;
            }
            if (Math.abs(this.f3439o) > 1.0E-5f) {
                setState(j.MOVING);
            }
            if ((i12 > 0 && f14 >= this.B) || (signum <= 0.0f && f14 <= this.B)) {
                f14 = this.B;
                this.D = false;
            }
            if (f14 >= 1.0f || f14 <= 0.0f) {
                z13 = false;
                this.D = false;
                setState(j.FINISHED);
            } else {
                z13 = false;
            }
            int childCount = getChildCount();
            this.f3429h0 = z13;
            long nanoTime2 = getNanoTime();
            this.f3462z0 = f14;
            Interpolator interpolator4 = this.f3437n;
            if (interpolator4 == null) {
                f11 = f14;
            } else {
                f11 = interpolator4.getInterpolation(f14);
            }
            Interpolator interpolator5 = this.f3437n;
            if (interpolator5 != null) {
                float interpolation = interpolator5.getInterpolation((signum / this.f3457x) + f14);
                this.f3439o = interpolation;
                this.f3439o = interpolation - this.f3437n.getInterpolation(f14);
            }
            for (int i14 = 0; i14 < childCount; i14++) {
                View childAt = getChildAt(i14);
                m mVar = this.f3453v.get(childAt);
                if (mVar != null) {
                    this.f3429h0 |= mVar.q(childAt, f11, nanoTime2, this.A0);
                }
            }
            if ((i12 <= 0 || f14 < this.B) && (signum > 0.0f || f14 > this.B)) {
                z14 = false;
            } else {
                z14 = true;
            }
            if (!this.f3429h0 && !this.D && z14) {
                setState(j.FINISHED);
            }
            if (this.f3448s0) {
                requestLayout();
            }
            z11 = true;
            this.f3429h0 |= !z14;
            if (f14 > 0.0f || (i11 = this.f3441p) == -1 || this.f3443q == i11) {
                z16 = false;
            } else {
                this.f3443q = i11;
                this.f3433l.j(i11).g(this);
                setState(j.FINISHED);
                z16 = true;
            }
            if (((double) f14) >= 1.0d && this.f3443q != (i10 = this.f3445r)) {
                this.f3443q = i10;
                this.f3433l.j(i10).g(this);
                setState(j.FINISHED);
                z16 = true;
            }
            if (this.f3429h0 || this.D) {
                invalidate();
            } else if ((i12 > 0 && f14 == 1.0f) || (signum < 0.0f && f14 == 0.0f)) {
                setState(j.FINISHED);
            }
            if (!this.f3429h0 && !this.D && ((i12 > 0 && f14 == 1.0f) || (signum < 0.0f && f14 == 0.0f))) {
                v();
            }
        } else {
            z11 = true;
        }
        float f15 = this.f3461z;
        if (f15 >= 1.0f) {
            int i15 = this.f3443q;
            int i16 = this.f3445r;
            if (i15 == i16) {
                z11 = z16;
            }
            this.f3443q = i16;
        } else {
            if (f15 <= 0.0f) {
                int i17 = this.f3443q;
                int i18 = this.f3441p;
                if (i17 == i18) {
                    z11 = z16;
                }
                this.f3443q = i18;
            }
            this.J0 |= z16;
            if (z16 && !this.B0) {
                requestLayout();
            }
            this.f3459y = this.f3461z;
        }
        z16 = z11;
        this.J0 |= z16;
        requestLayout();
        this.f3459y = this.f3461z;
    }

    public void loadLayoutDescription(int i10) {
        int i11;
        r.b bVar;
        if (i10 != 0) {
            try {
                r rVar = new r(getContext(), this, i10);
                this.f3433l = rVar;
                if (this.f3443q == -1) {
                    this.f3443q = rVar.B();
                    this.f3441p = this.f3433l.B();
                    this.f3445r = this.f3433l.o();
                }
                if (isAttachedToWindow()) {
                    Display display = getDisplay();
                    if (display == null) {
                        i11 = 0;
                    } else {
                        i11 = display.getRotation();
                    }
                    this.G0 = i11;
                    r rVar2 = this.f3433l;
                    if (rVar2 != null) {
                        androidx.constraintlayout.widget.d j10 = rVar2.j(this.f3443q);
                        this.f3433l.P(this);
                        ArrayList<n> arrayList = this.f3432k0;
                        if (arrayList != null) {
                            Iterator<n> it = arrayList.iterator();
                            while (it.hasNext()) {
                                it.next().x(this);
                            }
                        }
                        if (j10 != null) {
                            j10.i(this);
                        }
                        this.f3441p = this.f3443q;
                    }
                    v();
                    h hVar = this.C0;
                    if (hVar == null) {
                        r rVar3 = this.f3433l;
                        if (rVar3 != null && (bVar = rVar3.f3520c) != null && bVar.v() == 4) {
                            B();
                            setState(j.SETUP);
                            setState(j.MOVING);
                        }
                    } else if (this.H0) {
                        post(new a());
                    } else {
                        hVar.a();
                    }
                } else {
                    this.f3433l = null;
                }
            } catch (Exception e10) {
                throw new IllegalArgumentException("unable to parse MotionScene file", e10);
            } catch (Exception e11) {
                throw new IllegalArgumentException("unable to parse MotionScene file", e11);
            }
        } else {
            this.f3433l = null;
        }
    }

    /* access modifiers changed from: protected */
    public void m() {
        int i10;
        CopyOnWriteArrayList<i> copyOnWriteArrayList;
        if ((this.E != null || ((copyOnWriteArrayList = this.f3434l0) != null && !copyOnWriteArrayList.isEmpty())) && this.f3442p0 == -1) {
            this.f3442p0 = this.f3443q;
            if (!this.N0.isEmpty()) {
                ArrayList<Integer> arrayList = this.N0;
                i10 = arrayList.get(arrayList.size() - 1).intValue();
            } else {
                i10 = -1;
            }
            int i11 = this.f3443q;
            if (!(i10 == i11 || i11 == -1)) {
                this.N0.add(Integer.valueOf(i11));
            }
        }
        w();
        Runnable runnable = this.D0;
        if (runnable != null) {
            runnable.run();
        }
        int[] iArr = this.E0;
        if (iArr != null && this.F0 > 0) {
            E(iArr[0]);
            int[] iArr2 = this.E0;
            System.arraycopy(iArr2, 1, iArr2, 0, iArr2.length - 1);
            this.F0--;
        }
    }

    public void n(int i10, boolean z10, float f10) {
        i iVar = this.E;
        if (iVar != null) {
            iVar.d(this, i10, z10, f10);
        }
        CopyOnWriteArrayList<i> copyOnWriteArrayList = this.f3434l0;
        if (copyOnWriteArrayList != null) {
            Iterator<i> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                it.next().d(this, i10, z10, f10);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void o(int i10, float f10, float f11, float f12, float[] fArr) {
        String str;
        HashMap<View, m> hashMap = this.f3453v;
        View viewById = getViewById(i10);
        m mVar = hashMap.get(viewById);
        if (mVar != null) {
            mVar.k(f10, f11, f12, fArr);
            float y10 = viewById.getY();
            this.F = f10;
            this.G = y10;
            return;
        }
        if (viewById == null) {
            str = "" + i10;
        } else {
            str = viewById.getContext().getResources().getResourceName(i10);
        }
        Log.w("MotionLayout", "WARNING could not find view id " + str);
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        r.b bVar;
        int i10;
        super.onAttachedToWindow();
        Display display = getDisplay();
        if (display != null) {
            this.G0 = display.getRotation();
        }
        r rVar = this.f3433l;
        if (!(rVar == null || (i10 = this.f3443q) == -1)) {
            androidx.constraintlayout.widget.d j10 = rVar.j(i10);
            this.f3433l.P(this);
            ArrayList<n> arrayList = this.f3432k0;
            if (arrayList != null) {
                Iterator<n> it = arrayList.iterator();
                while (it.hasNext()) {
                    it.next().x(this);
                }
            }
            if (j10 != null) {
                j10.i(this);
            }
            this.f3441p = this.f3443q;
        }
        v();
        h hVar = this.C0;
        if (hVar == null) {
            r rVar2 = this.f3433l;
            if (rVar2 != null && (bVar = rVar2.f3520c) != null && bVar.v() == 4) {
                B();
                setState(j.SETUP);
                setState(j.MOVING);
            }
        } else if (this.H0) {
            post(new c());
        } else {
            hVar.a();
        }
    }

    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        s z10;
        int q10;
        RectF p10;
        r rVar = this.f3433l;
        if (rVar != null && this.f3451u) {
            v vVar = rVar.f3536s;
            if (vVar != null) {
                vVar.g(motionEvent);
            }
            r.b bVar = this.f3433l.f3520c;
            if (bVar != null && bVar.A() && (z10 = bVar.z()) != null && ((motionEvent.getAction() != 0 || (p10 = z10.p(this, new RectF())) == null || p10.contains(motionEvent.getX(), motionEvent.getY())) && (q10 = z10.q()) != -1)) {
                View view = this.L0;
                if (view == null || view.getId() != q10) {
                    this.L0 = findViewById(q10);
                }
                View view2 = this.L0;
                if (view2 != null) {
                    this.K0.set((float) view2.getLeft(), (float) this.L0.getTop(), (float) this.L0.getRight(), (float) this.L0.getBottom());
                    if (this.K0.contains(motionEvent.getX(), motionEvent.getY()) && !s((float) this.L0.getLeft(), (float) this.L0.getTop(), this.L0, motionEvent)) {
                        return onTouchEvent(motionEvent);
                    }
                }
            }
        }
        return false;
    }

    /* access modifiers changed from: protected */
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        this.B0 = true;
        try {
            if (this.f3433l == null) {
                super.onLayout(z10, i10, i11, i12, i13);
                return;
            }
            int i14 = i12 - i10;
            int i15 = i13 - i11;
            if (!(this.Q == i14 && this.R == i15)) {
                x();
                j(true);
            }
            this.Q = i14;
            this.R = i15;
            this.O = i14;
            this.P = i15;
            this.B0 = false;
        } finally {
            this.B0 = false;
        }
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        boolean z10;
        if (this.f3433l == null) {
            super.onMeasure(i10, i11);
            return;
        }
        boolean z11 = true;
        if (this.f3447s == i10 && this.f3449t == i11) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (this.J0) {
            this.J0 = false;
            v();
            w();
            z10 = true;
        }
        if (!this.mDirtyHierarchy) {
            z11 = z10;
        }
        this.f3447s = i10;
        this.f3449t = i11;
        int B2 = this.f3433l.B();
        int o10 = this.f3433l.o();
        if (!z11) {
            throw null;
        } else if (this.f3441p == -1) {
            if (z11) {
                super.onMeasure(i10, i11);
            }
            boolean z12 = this.f3448s0;
            int paddingTop = getPaddingTop() + getPaddingBottom();
            int W = this.mLayoutWidget.W() + getPaddingLeft() + getPaddingRight();
            int x10 = this.mLayoutWidget.x() + paddingTop;
            int i12 = this.f3458x0;
            if (i12 == Integer.MIN_VALUE || i12 == 0) {
                int i13 = this.f3450t0;
                W = (int) (((float) i13) + (this.f3462z0 * ((float) (this.f3454v0 - i13))));
                requestLayout();
            }
            int i14 = this.f3460y0;
            if (i14 == Integer.MIN_VALUE || i14 == 0) {
                int i15 = this.f3452u0;
                x10 = (int) (((float) i15) + (this.f3462z0 * ((float) (this.f3456w0 - i15))));
                requestLayout();
            }
            setMeasuredDimension(W, x10);
            k();
        } else {
            super.onMeasure(i10, i11);
            this.f3433l.j(B2);
            this.f3433l.j(o10);
            throw null;
        }
    }

    public boolean onNestedFling(@NonNull View view, float f10, float f11, boolean z10) {
        return false;
    }

    public boolean onNestedPreFling(@NonNull View view, float f10, float f11) {
        return false;
    }

    public void onNestedPreScroll(@NonNull View view, int i10, int i11, @NonNull int[] iArr, int i12) {
        r.b bVar;
        s z10;
        int q10;
        r rVar = this.f3433l;
        if (rVar != null && (bVar = rVar.f3520c) != null && bVar.A()) {
            int i13 = -1;
            if (!bVar.A() || (z10 = bVar.z()) == null || (q10 = z10.q()) == -1 || view.getId() == q10) {
                if (rVar.t()) {
                    s z11 = bVar.z();
                    if (!(z11 == null || (z11.e() & 4) == 0)) {
                        i13 = i11;
                    }
                    float f10 = this.f3459y;
                    if ((f10 == 1.0f || f10 == 0.0f) && view.canScrollVertically(i13)) {
                        return;
                    }
                }
                if (!(bVar.z() == null || (bVar.z().e() & 1) == 0)) {
                    float u10 = rVar.u((float) i10, (float) i11);
                    float f11 = this.f3461z;
                    if ((f11 <= 0.0f && u10 < 0.0f) || (f11 >= 1.0f && u10 > 0.0f)) {
                        view.setNestedScrollingEnabled(false);
                        view.post(new b(this, view));
                        return;
                    }
                }
                float f12 = this.f3459y;
                long nanoTime = getNanoTime();
                float f13 = (float) i10;
                this.T = f13;
                float f14 = (float) i11;
                this.f3426a0 = f14;
                this.f3428g0 = (float) (((double) (nanoTime - this.f3427f0)) * 1.0E-9d);
                this.f3427f0 = nanoTime;
                rVar.L(f13, f14);
                if (f12 != this.f3459y) {
                    iArr[0] = i10;
                    iArr[1] = i11;
                }
                j(false);
                if (iArr[0] != 0 || iArr[1] != 0) {
                    this.S = true;
                }
            }
        }
    }

    public void onNestedScroll(@NonNull View view, int i10, int i11, int i12, int i13, int i14) {
    }

    public void onNestedScroll(@NonNull View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
        if (!(!this.S && i10 == 0 && i11 == 0)) {
            iArr[0] = iArr[0] + i12;
            iArr[1] = iArr[1] + i13;
        }
        this.S = false;
    }

    public void onNestedScrollAccepted(@NonNull View view, @NonNull View view2, int i10, int i11) {
        this.f3427f0 = getNanoTime();
        this.f3428g0 = 0.0f;
        this.T = 0.0f;
        this.f3426a0 = 0.0f;
    }

    public void onRtlPropertiesChanged(int i10) {
        r rVar = this.f3433l;
        if (rVar != null) {
            rVar.S(isRtl());
        }
    }

    public boolean onStartNestedScroll(@NonNull View view, @NonNull View view2, int i10, int i11) {
        r.b bVar;
        r rVar = this.f3433l;
        if (rVar == null || (bVar = rVar.f3520c) == null || bVar.z() == null || (this.f3433l.f3520c.z().e() & 2) != 0) {
            return false;
        }
        return true;
    }

    public void onStopNestedScroll(@NonNull View view, int i10) {
        r rVar = this.f3433l;
        if (rVar != null) {
            float f10 = this.f3428g0;
            if (f10 != 0.0f) {
                rVar.M(this.T / f10, this.f3426a0 / f10);
            }
        }
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        r rVar = this.f3433l;
        if (rVar == null || !this.f3451u || !rVar.X()) {
            return super.onTouchEvent(motionEvent);
        }
        r.b bVar = this.f3433l.f3520c;
        if (bVar != null && !bVar.A()) {
            return super.onTouchEvent(motionEvent);
        }
        this.f3433l.N(motionEvent, getCurrentState(), this);
        if (this.f3433l.f3520c.B(4)) {
            return this.f3433l.f3520c.z().r();
        }
        return true;
    }

    public void onViewAdded(View view) {
        super.onViewAdded(view);
        if (view instanceof n) {
            n nVar = (n) view;
            if (this.f3434l0 == null) {
                this.f3434l0 = new CopyOnWriteArrayList<>();
            }
            this.f3434l0.add(nVar);
            if (nVar.w()) {
                if (this.f3430i0 == null) {
                    this.f3430i0 = new ArrayList<>();
                }
                this.f3430i0.add(nVar);
            }
            if (nVar.v()) {
                if (this.f3431j0 == null) {
                    this.f3431j0 = new ArrayList<>();
                }
                this.f3431j0.add(nVar);
            }
            if (nVar.u()) {
                if (this.f3432k0 == null) {
                    this.f3432k0 = new ArrayList<>();
                }
                this.f3432k0.add(nVar);
            }
        }
    }

    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        ArrayList<n> arrayList = this.f3430i0;
        if (arrayList != null) {
            arrayList.remove(view);
        }
        ArrayList<n> arrayList2 = this.f3431j0;
        if (arrayList2 != null) {
            arrayList2.remove(view);
        }
    }

    public androidx.constraintlayout.widget.d p(int i10) {
        r rVar = this.f3433l;
        if (rVar == null) {
            return null;
        }
        return rVar.j(i10);
    }

    /* access modifiers changed from: protected */
    public void parseLayoutDescription(int i10) {
        this.mConstraintLayoutSpec = null;
    }

    /* access modifiers changed from: package-private */
    public m q(int i10) {
        return this.f3453v.get(findViewById(i10));
    }

    public r.b r(int i10) {
        return this.f3433l.C(i10);
    }

    public void requestLayout() {
        r rVar;
        r.b bVar;
        if (!this.f3448s0 && this.f3443q == -1 && (rVar = this.f3433l) != null && (bVar = rVar.f3520c) != null) {
            int x10 = bVar.x();
            if (x10 != 0) {
                if (x10 == 2) {
                    int childCount = getChildCount();
                    for (int i10 = 0; i10 < childCount; i10++) {
                        this.f3453v.get(getChildAt(i10)).r();
                    }
                    return;
                }
            } else {
                return;
            }
        }
        super.requestLayout();
    }

    public void setDebugMode(int i10) {
        this.H = i10;
        invalidate();
    }

    public void setDelayedApplicationOfInitialState(boolean z10) {
        this.H0 = z10;
    }

    public void setInteractionEnabled(boolean z10) {
        this.f3451u = z10;
    }

    public void setInterpolatedProgress(float f10) {
        if (this.f3433l != null) {
            setState(j.MOVING);
            Interpolator q10 = this.f3433l.q();
            if (q10 != null) {
                setProgress(q10.getInterpolation(f10));
                return;
            }
        }
        setProgress(f10);
    }

    public void setOnHide(float f10) {
        ArrayList<n> arrayList = this.f3431j0;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.f3431j0.get(i10).setProgress(f10);
            }
        }
    }

    public void setOnShow(float f10) {
        ArrayList<n> arrayList = this.f3430i0;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.f3430i0.get(i10).setProgress(f10);
            }
        }
    }

    public void setProgress(float f10) {
        int i10 = (f10 > 0.0f ? 1 : (f10 == 0.0f ? 0 : -1));
        if (i10 < 0 || f10 > 1.0f) {
            Log.w("MotionLayout", "Warning! Progress is defined for values between 0.0 and 1.0 inclusive");
        }
        if (!isAttachedToWindow()) {
            if (this.C0 == null) {
                this.C0 = new h();
            }
            this.C0.e(f10);
            return;
        }
        if (i10 <= 0) {
            if (this.f3461z == 1.0f && this.f3443q == this.f3445r) {
                setState(j.MOVING);
            }
            this.f3443q = this.f3441p;
            if (this.f3461z == 0.0f) {
                setState(j.FINISHED);
            }
        } else if (f10 >= 1.0f) {
            if (this.f3461z == 0.0f && this.f3443q == this.f3441p) {
                setState(j.MOVING);
            }
            this.f3443q = this.f3445r;
            if (this.f3461z == 1.0f) {
                setState(j.FINISHED);
            }
        } else {
            this.f3443q = -1;
            setState(j.MOVING);
        }
        if (this.f3433l != null) {
            this.C = true;
            this.B = f10;
            this.f3459y = f10;
            this.A = -1;
            this.f3455w = -1;
            this.f3435m = null;
            this.D = true;
            invalidate();
        }
    }

    public void setScene(r rVar) {
        this.f3433l = rVar;
        rVar.S(isRtl());
        x();
    }

    /* access modifiers changed from: package-private */
    public void setStartState(int i10) {
        if (!isAttachedToWindow()) {
            if (this.C0 == null) {
                this.C0 = new h();
            }
            this.C0.f(i10);
            this.C0.d(i10);
            return;
        }
        this.f3443q = i10;
    }

    /* access modifiers changed from: package-private */
    public void setState(j jVar) {
        j jVar2 = j.FINISHED;
        if (jVar != jVar2 || this.f3443q != -1) {
            j jVar3 = this.I0;
            this.I0 = jVar;
            j jVar4 = j.MOVING;
            if (jVar3 == jVar4 && jVar == jVar4) {
                l();
            }
            int i10 = d.f3466a[jVar3.ordinal()];
            if (i10 == 1 || i10 == 2) {
                if (jVar == jVar4) {
                    l();
                }
                if (jVar == jVar2) {
                    m();
                }
            } else if (i10 == 3 && jVar == jVar2) {
                m();
            }
        }
    }

    public void setTransition(int i10) {
        if (this.f3433l != null) {
            r.b r10 = r(i10);
            this.f3441p = r10.y();
            this.f3445r = r10.w();
            if (!isAttachedToWindow()) {
                if (this.C0 == null) {
                    this.C0 = new h();
                }
                this.C0.f(this.f3441p);
                this.C0.d(this.f3445r);
                return;
            }
            int i11 = this.f3443q;
            int i12 = this.f3441p;
            this.f3433l.U(r10);
            this.f3433l.j(this.f3441p);
            this.f3433l.j(this.f3445r);
            throw null;
        }
    }

    public void setTransitionDuration(int i10) {
        r rVar = this.f3433l;
        if (rVar == null) {
            Log.e("MotionLayout", "MotionScene not defined");
        } else {
            rVar.R(i10);
        }
    }

    public void setTransitionListener(i iVar) {
        this.E = iVar;
    }

    public void setTransitionState(Bundle bundle) {
        if (this.C0 == null) {
            this.C0 = new h();
        }
        this.C0.g(bundle);
        if (isAttachedToWindow()) {
            this.C0.a();
        }
    }

    public boolean t() {
        return this.f3451u;
    }

    public String toString() {
        Context context = getContext();
        return a.b(context, this.f3441p) + "->" + a.b(context, this.f3445r) + " (pos:" + this.f3461z + " Dpos/Dt:" + this.f3439o;
    }

    /* access modifiers changed from: protected */
    public f u() {
        return g.f();
    }

    /* access modifiers changed from: package-private */
    public void v() {
        r rVar = this.f3433l;
        if (rVar != null) {
            if (rVar.g(this, this.f3443q)) {
                requestLayout();
                return;
            }
            int i10 = this.f3443q;
            if (i10 != -1) {
                this.f3433l.f(this, i10);
            }
            if (this.f3433l.X()) {
                this.f3433l.V();
            }
        }
    }

    public void x() {
        throw null;
    }

    public void y(float f10, float f11) {
        if (!isAttachedToWindow()) {
            if (this.C0 == null) {
                this.C0 = new h();
            }
            this.C0.e(f10);
            this.C0.h(f11);
            return;
        }
        setProgress(f10);
        setState(j.MOVING);
        this.f3439o = f11;
        float f12 = 1.0f;
        int i10 = (f11 > 0.0f ? 1 : (f11 == 0.0f ? 0 : -1));
        if (i10 != 0) {
            if (i10 <= 0) {
                f12 = 0.0f;
            }
            g(f12);
        } else if (f10 != 0.0f && f10 != 1.0f) {
            if (f10 <= 0.5f) {
                f12 = 0.0f;
            }
            g(f12);
        }
    }

    public void z(int i10, int i11) {
        if (!isAttachedToWindow()) {
            if (this.C0 == null) {
                this.C0 = new h();
            }
            this.C0.f(i10);
            this.C0.d(i11);
            return;
        }
        r rVar = this.f3433l;
        if (rVar != null) {
            this.f3441p = i10;
            this.f3445r = i11;
            rVar.T(i10, i11);
            this.f3433l.j(i10);
            this.f3433l.j(i11);
            throw null;
        }
    }

    public void setState(int i10, int i11, int i12) {
        setState(j.SETUP);
        this.f3443q = i10;
        this.f3441p = -1;
        this.f3445r = -1;
        androidx.constraintlayout.widget.c cVar = this.mConstraintLayoutSpec;
        if (cVar != null) {
            cVar.d(i10, (float) i11, (float) i12);
            return;
        }
        r rVar = this.f3433l;
        if (rVar != null) {
            rVar.j(i10).i(this);
        }
    }

    /* access modifiers changed from: protected */
    public void setTransition(r.b bVar) {
        this.f3433l.U(bVar);
        setState(j.SETUP);
        if (this.f3443q == this.f3433l.o()) {
            this.f3461z = 1.0f;
            this.f3459y = 1.0f;
            this.B = 1.0f;
        } else {
            this.f3461z = 0.0f;
            this.f3459y = 0.0f;
            this.B = 0.0f;
        }
        this.A = bVar.B(1) ? -1 : getNanoTime();
        int B2 = this.f3433l.B();
        int o10 = this.f3433l.o();
        if (B2 != this.f3441p || o10 != this.f3445r) {
            this.f3441p = B2;
            this.f3445r = o10;
            this.f3433l.T(B2, o10);
            this.f3433l.j(this.f3441p);
            this.f3433l.j(this.f3445r);
            throw null;
        }
    }
}
