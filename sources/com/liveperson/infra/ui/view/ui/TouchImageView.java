package com.liveperson.infra.ui.view.ui;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.ImageView;
import android.widget.OverScroller;
import android.widget.Scroller;
import androidx.appcompat.widget.AppCompatImageView;

public class TouchImageView extends AppCompatImageView {
    /* access modifiers changed from: private */
    public View.OnTouchListener A = null;
    /* access modifiers changed from: private */
    public f B = null;
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public float f20920a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public Matrix f20921b;

    /* renamed from: c  reason: collision with root package name */
    private Matrix f20922c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public i f20923d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public float f20924e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public float f20925f;

    /* renamed from: g  reason: collision with root package name */
    private float f20926g;

    /* renamed from: h  reason: collision with root package name */
    private float f20927h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public float[] f20928i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public Context f20929j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public d f20930k;

    /* renamed from: l  reason: collision with root package name */
    private ImageView.ScaleType f20931l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f20932m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f20933n;

    /* renamed from: o  reason: collision with root package name */
    private j f20934o;
    /* access modifiers changed from: private */

    /* renamed from: p  reason: collision with root package name */
    public int f20935p;
    /* access modifiers changed from: private */

    /* renamed from: q  reason: collision with root package name */
    public int f20936q;

    /* renamed from: r  reason: collision with root package name */
    private int f20937r;

    /* renamed from: s  reason: collision with root package name */
    private int f20938s;

    /* renamed from: t  reason: collision with root package name */
    private float f20939t;

    /* renamed from: u  reason: collision with root package name */
    private float f20940u;

    /* renamed from: v  reason: collision with root package name */
    private float f20941v;

    /* renamed from: w  reason: collision with root package name */
    private float f20942w;
    /* access modifiers changed from: private */

    /* renamed from: x  reason: collision with root package name */
    public ScaleGestureDetector f20943x;
    /* access modifiers changed from: private */

    /* renamed from: y  reason: collision with root package name */
    public GestureDetector f20944y;
    /* access modifiers changed from: private */

    /* renamed from: z  reason: collision with root package name */
    public GestureDetector.OnDoubleTapListener f20945z = null;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f20946a;

        /* JADX WARNING: Can't wrap try/catch for region: R(12:0|1|2|3|4|5|6|7|8|9|10|12) */
        /* JADX WARNING: Code restructure failed: missing block: B:13:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                android.widget.ImageView$ScaleType[] r0 = android.widget.ImageView.ScaleType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f20946a = r0
                android.widget.ImageView$ScaleType r1 = android.widget.ImageView.ScaleType.CENTER     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f20946a     // Catch:{ NoSuchFieldError -> 0x001d }
                android.widget.ImageView$ScaleType r1 = android.widget.ImageView.ScaleType.CENTER_CROP     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f20946a     // Catch:{ NoSuchFieldError -> 0x0028 }
                android.widget.ImageView$ScaleType r1 = android.widget.ImageView.ScaleType.CENTER_INSIDE     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f20946a     // Catch:{ NoSuchFieldError -> 0x0033 }
                android.widget.ImageView$ScaleType r1 = android.widget.ImageView.ScaleType.FIT_CENTER     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f20946a     // Catch:{ NoSuchFieldError -> 0x003e }
                android.widget.ImageView$ScaleType r1 = android.widget.ImageView.ScaleType.FIT_XY     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.liveperson.infra.ui.view.ui.TouchImageView.a.<clinit>():void");
        }
    }

    @TargetApi(9)
    private class b {

        /* renamed from: a  reason: collision with root package name */
        Scroller f20947a;

        /* renamed from: b  reason: collision with root package name */
        OverScroller f20948b;

        /* renamed from: c  reason: collision with root package name */
        boolean f20949c = false;

        public b(Context context) {
            this.f20948b = new OverScroller(context);
        }

        public boolean a() {
            if (this.f20949c) {
                return this.f20947a.computeScrollOffset();
            }
            this.f20948b.computeScrollOffset();
            return this.f20948b.computeScrollOffset();
        }

        public void b(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            if (this.f20949c) {
                this.f20947a.fling(i10, i11, i12, i13, i14, i15, i16, i17);
            } else {
                this.f20948b.fling(i10, i11, i12, i13, i14, i15, i16, i17);
            }
        }

        public void c(boolean z10) {
            if (this.f20949c) {
                this.f20947a.forceFinished(z10);
            } else {
                this.f20948b.forceFinished(z10);
            }
        }

        public int d() {
            if (this.f20949c) {
                return this.f20947a.getCurrX();
            }
            return this.f20948b.getCurrX();
        }

        public int e() {
            if (this.f20949c) {
                return this.f20947a.getCurrY();
            }
            return this.f20948b.getCurrY();
        }

        public boolean f() {
            if (this.f20949c) {
                return this.f20947a.isFinished();
            }
            return this.f20948b.isFinished();
        }
    }

    private class c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private long f20951a;

        /* renamed from: b  reason: collision with root package name */
        private float f20952b;

        /* renamed from: c  reason: collision with root package name */
        private float f20953c;

        /* renamed from: d  reason: collision with root package name */
        private float f20954d;

        /* renamed from: e  reason: collision with root package name */
        private float f20955e;

        /* renamed from: f  reason: collision with root package name */
        private boolean f20956f;

        /* renamed from: g  reason: collision with root package name */
        private AccelerateDecelerateInterpolator f20957g = new AccelerateDecelerateInterpolator();

        /* renamed from: h  reason: collision with root package name */
        private PointF f20958h;

        /* renamed from: i  reason: collision with root package name */
        private PointF f20959i;

        c(float f10, float f11, float f12, boolean z10) {
            TouchImageView.this.setState(i.ANIMATE_ZOOM);
            this.f20951a = System.currentTimeMillis();
            this.f20952b = TouchImageView.this.f20920a;
            this.f20953c = f10;
            this.f20956f = z10;
            PointF p10 = TouchImageView.this.R(f11, f12, false);
            float f13 = p10.x;
            this.f20954d = f13;
            float f14 = p10.y;
            this.f20955e = f14;
            this.f20958h = TouchImageView.this.Q(f13, f14);
            this.f20959i = new PointF((float) (TouchImageView.this.f20935p / 2), (float) (TouchImageView.this.f20936q / 2));
        }

        private double a(float f10) {
            float f11 = this.f20952b;
            return ((double) (f11 + (f10 * (this.f20953c - f11)))) / ((double) TouchImageView.this.f20920a);
        }

        private float b() {
            return this.f20957g.getInterpolation(Math.min(1.0f, ((float) (System.currentTimeMillis() - this.f20951a)) / 500.0f));
        }

        private void c(float f10) {
            PointF pointF = this.f20958h;
            float f11 = pointF.x;
            PointF pointF2 = this.f20959i;
            float f12 = f11 + ((pointF2.x - f11) * f10);
            float f13 = pointF.y;
            float f14 = f13 + (f10 * (pointF2.y - f13));
            PointF q10 = TouchImageView.this.Q(this.f20954d, this.f20955e);
            TouchImageView.this.f20921b.postTranslate(f12 - q10.x, f14 - q10.y);
        }

        public void run() {
            float b10 = b();
            TouchImageView.this.L(a(b10), this.f20954d, this.f20955e, this.f20956f);
            c(b10);
            TouchImageView.this.E();
            TouchImageView touchImageView = TouchImageView.this;
            touchImageView.setImageMatrix(touchImageView.f20921b);
            if (TouchImageView.this.B != null) {
                TouchImageView.this.B.a();
            }
            if (b10 < 1.0f) {
                TouchImageView.this.C(this);
            } else {
                TouchImageView.this.setState(i.NONE);
            }
        }
    }

    private class d implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        b f20961a;

        /* renamed from: b  reason: collision with root package name */
        int f20962b;

        /* renamed from: c  reason: collision with root package name */
        int f20963c;

        d(int i10, int i11) {
            int i12;
            int i13;
            int i14;
            int i15;
            TouchImageView.this.setState(i.FLING);
            this.f20961a = new b(TouchImageView.this.f20929j);
            TouchImageView.this.f20921b.getValues(TouchImageView.this.f20928i);
            int i16 = (int) TouchImageView.this.f20928i[2];
            int i17 = (int) TouchImageView.this.f20928i[5];
            if (TouchImageView.this.getImageWidth() > ((float) TouchImageView.this.f20935p)) {
                i13 = TouchImageView.this.f20935p - ((int) TouchImageView.this.getImageWidth());
                i12 = 0;
            } else {
                i13 = i16;
                i12 = i13;
            }
            if (TouchImageView.this.getImageHeight() > ((float) TouchImageView.this.f20936q)) {
                i15 = TouchImageView.this.f20936q - ((int) TouchImageView.this.getImageHeight());
                i14 = 0;
            } else {
                i15 = i17;
                i14 = i15;
            }
            this.f20961a.b(i16, i17, i10, i11, i13, i12, i15, i14);
            this.f20962b = i16;
            this.f20963c = i17;
        }

        public void a() {
            if (this.f20961a != null) {
                TouchImageView.this.setState(i.NONE);
                this.f20961a.c(true);
            }
        }

        public void run() {
            if (TouchImageView.this.B != null) {
                TouchImageView.this.B.a();
            }
            if (this.f20961a.f()) {
                this.f20961a = null;
            } else if (this.f20961a.a()) {
                int d10 = this.f20961a.d();
                int e10 = this.f20961a.e();
                int i10 = d10 - this.f20962b;
                int i11 = e10 - this.f20963c;
                this.f20962b = d10;
                this.f20963c = e10;
                TouchImageView.this.f20921b.postTranslate((float) i10, (float) i11);
                TouchImageView.this.F();
                TouchImageView touchImageView = TouchImageView.this;
                touchImageView.setImageMatrix(touchImageView.f20921b);
                TouchImageView.this.C(this);
            }
        }
    }

    private class e extends GestureDetector.SimpleOnGestureListener {
        private e() {
        }

        public boolean onDoubleTap(MotionEvent motionEvent) {
            boolean z10;
            float f10;
            if (TouchImageView.this.f20945z != null) {
                z10 = TouchImageView.this.f20945z.onDoubleTap(motionEvent);
            } else {
                z10 = false;
            }
            if (TouchImageView.this.f20923d != i.NONE) {
                return z10;
            }
            if (TouchImageView.this.f20920a == TouchImageView.this.f20924e) {
                f10 = TouchImageView.this.f20925f;
            } else {
                f10 = TouchImageView.this.f20924e;
            }
            TouchImageView.this.C(new c(f10, motionEvent.getX(), motionEvent.getY(), false));
            return true;
        }

        public boolean onDoubleTapEvent(MotionEvent motionEvent) {
            return TouchImageView.this.f20945z != null && TouchImageView.this.f20945z.onDoubleTapEvent(motionEvent);
        }

        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
            if (TouchImageView.this.f20930k != null) {
                TouchImageView.this.f20930k.a();
            }
            TouchImageView touchImageView = TouchImageView.this;
            d unused = touchImageView.f20930k = new d((int) f10, (int) f11);
            TouchImageView touchImageView2 = TouchImageView.this;
            touchImageView2.C(touchImageView2.f20930k);
            return super.onFling(motionEvent, motionEvent2, f10, f11);
        }

        public void onLongPress(MotionEvent motionEvent) {
            TouchImageView.this.performLongClick();
        }

        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            if (TouchImageView.this.f20945z != null) {
                return TouchImageView.this.f20945z.onSingleTapConfirmed(motionEvent);
            }
            return TouchImageView.this.performClick();
        }

        /* synthetic */ e(TouchImageView touchImageView, a aVar) {
            this();
        }
    }

    public interface f {
        void a();
    }

    private class h extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        private h() {
        }

        public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            TouchImageView.this.L((double) scaleGestureDetector.getScaleFactor(), scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY(), true);
            if (TouchImageView.this.B == null) {
                return true;
            }
            TouchImageView.this.B.a();
            return true;
        }

        public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
            TouchImageView.this.setState(i.ZOOM);
            return true;
        }

        public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
            super.onScaleEnd(scaleGestureDetector);
            TouchImageView.this.setState(i.NONE);
            float z10 = TouchImageView.this.f20920a;
            boolean z11 = true;
            if (TouchImageView.this.f20920a > TouchImageView.this.f20925f) {
                z10 = TouchImageView.this.f20925f;
            } else if (TouchImageView.this.f20920a < TouchImageView.this.f20924e) {
                z10 = TouchImageView.this.f20924e;
            } else {
                z11 = false;
            }
            float f10 = z10;
            if (z11) {
                TouchImageView touchImageView = TouchImageView.this;
                TouchImageView.this.C(new c(f10, (float) (touchImageView.f20935p / 2), (float) (TouchImageView.this.f20936q / 2), true));
            }
        }

        /* synthetic */ h(TouchImageView touchImageView, a aVar) {
            this();
        }
    }

    private enum i {
        NONE,
        DRAG,
        ZOOM,
        FLING,
        ANIMATE_ZOOM
    }

    private class j {

        /* renamed from: a  reason: collision with root package name */
        public float f20969a;

        /* renamed from: b  reason: collision with root package name */
        public float f20970b;

        /* renamed from: c  reason: collision with root package name */
        public float f20971c;

        /* renamed from: d  reason: collision with root package name */
        public ImageView.ScaleType f20972d;

        public j(float f10, float f11, float f12, ImageView.ScaleType scaleType) {
            this.f20969a = f10;
            this.f20970b = f11;
            this.f20971c = f12;
            this.f20972d = scaleType;
        }
    }

    public TouchImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        P(context);
    }

    /* access modifiers changed from: private */
    @TargetApi(16)
    public void C(Runnable runnable) {
        postOnAnimation(runnable);
    }

    private void D() {
        Drawable drawable = getDrawable();
        if (drawable != null && drawable.getIntrinsicWidth() != 0 && drawable.getIntrinsicHeight() != 0 && this.f20921b != null && this.f20922c != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            float f10 = (float) intrinsicWidth;
            float f11 = ((float) this.f20935p) / f10;
            float f12 = (float) intrinsicHeight;
            float f13 = ((float) this.f20936q) / f12;
            int i10 = a.f20946a[this.f20931l.ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 == 3) {
                        f11 = Math.min(1.0f, Math.min(f11, f13));
                        f13 = f11;
                    } else if (i10 != 4) {
                        if (i10 != 5) {
                            throw new UnsupportedOperationException("TouchImageView does not support FIT_START or FIT_END");
                        }
                    }
                    f11 = Math.min(f11, f13);
                } else {
                    f11 = Math.max(f11, f13);
                }
                f13 = f11;
            } else {
                f11 = 1.0f;
                f13 = 1.0f;
            }
            int i11 = this.f20935p;
            float f14 = ((float) i11) - (f11 * f10);
            int i12 = this.f20936q;
            float f15 = ((float) i12) - (f13 * f12);
            this.f20939t = ((float) i11) - f14;
            this.f20940u = ((float) i12) - f15;
            if (I() || this.f20932m) {
                if (this.f20941v == 0.0f || this.f20942w == 0.0f) {
                    K();
                }
                this.f20922c.getValues(this.f20928i);
                float[] fArr = this.f20928i;
                float f16 = this.f20939t / f10;
                float f17 = this.f20920a;
                fArr[0] = f16 * f17;
                fArr[4] = (this.f20940u / f12) * f17;
                float f18 = fArr[2];
                float f19 = fArr[5];
                S(2, f18, this.f20941v * f17, getImageWidth(), this.f20937r, this.f20935p, intrinsicWidth);
                S(5, f19, this.f20942w * this.f20920a, getImageHeight(), this.f20938s, this.f20936q, intrinsicHeight);
                this.f20921b.setValues(this.f20928i);
            } else {
                this.f20921b.setScale(f11, f13);
                this.f20921b.postTranslate(f14 / 2.0f, f15 / 2.0f);
                this.f20920a = 1.0f;
            }
            F();
            setImageMatrix(this.f20921b);
        }
    }

    /* access modifiers changed from: private */
    public void E() {
        F();
        this.f20921b.getValues(this.f20928i);
        float imageWidth = getImageWidth();
        int i10 = this.f20935p;
        if (imageWidth < ((float) i10)) {
            this.f20928i[2] = (((float) i10) - getImageWidth()) / 2.0f;
        }
        float imageHeight = getImageHeight();
        int i11 = this.f20936q;
        if (imageHeight < ((float) i11)) {
            this.f20928i[5] = (((float) i11) - getImageHeight()) / 2.0f;
        }
        this.f20921b.setValues(this.f20928i);
    }

    /* access modifiers changed from: private */
    public void F() {
        this.f20921b.getValues(this.f20928i);
        float[] fArr = this.f20928i;
        float f10 = fArr[2];
        float f11 = fArr[5];
        float H = H(f10, (float) this.f20935p, getImageWidth());
        float H2 = H(f11, (float) this.f20936q, getImageHeight());
        if (H != 0.0f || H2 != 0.0f) {
            this.f20921b.postTranslate(H, H2);
        }
    }

    /* access modifiers changed from: private */
    public float G(float f10, float f11, float f12) {
        if (f12 <= f11) {
            return 0.0f;
        }
        return f10;
    }

    private float H(float f10, float f11, float f12) {
        float f13;
        float f14;
        if (f12 <= f11) {
            f13 = f11 - f12;
            f14 = 0.0f;
        } else {
            f14 = f11 - f12;
            f13 = 0.0f;
        }
        if (f10 < f14) {
            return (-f10) + f14;
        }
        if (f10 > f13) {
            return (-f10) + f13;
        }
        return 0.0f;
    }

    private void K() {
        Matrix matrix = this.f20921b;
        if (matrix != null && this.f20936q != 0 && this.f20935p != 0) {
            matrix.getValues(this.f20928i);
            this.f20922c.setValues(this.f20928i);
            this.f20942w = this.f20940u;
            this.f20941v = this.f20939t;
            this.f20938s = this.f20936q;
            this.f20937r = this.f20935p;
        }
    }

    /* access modifiers changed from: private */
    public void L(double d10, float f10, float f11, boolean z10) {
        float f12;
        float f13;
        if (z10) {
            f12 = this.f20926g;
            f13 = this.f20927h;
        } else {
            f12 = this.f20924e;
            f13 = this.f20925f;
        }
        float f14 = this.f20920a;
        float f15 = (float) (((double) f14) * d10);
        this.f20920a = f15;
        if (f15 > f13) {
            this.f20920a = f13;
            d10 = (double) (f13 / f14);
        } else if (f15 < f12) {
            this.f20920a = f12;
            d10 = (double) (f12 / f14);
        }
        float f16 = (float) d10;
        this.f20921b.postScale(f16, f16, f10, f11);
        E();
    }

    private int M(int i10, int i11, int i12) {
        return i10 != Integer.MIN_VALUE ? i10 != 0 ? i11 : i12 : Math.min(i12, i11);
    }

    private void P(Context context) {
        super.setClickable(true);
        this.f20929j = context;
        this.f20943x = new ScaleGestureDetector(context, new h(this, (a) null));
        this.f20944y = new GestureDetector(context, new e(this, (a) null));
        this.f20921b = new Matrix();
        this.f20922c = new Matrix();
        this.f20928i = new float[9];
        this.f20920a = 1.0f;
        if (this.f20931l == null) {
            this.f20931l = ImageView.ScaleType.FIT_CENTER;
        }
        this.f20924e = 1.0f;
        this.f20925f = 3.0f;
        this.f20926g = 1.0f * 0.75f;
        this.f20927h = 3.0f * 1.25f;
        setImageMatrix(this.f20921b);
        setScaleType(ImageView.ScaleType.MATRIX);
        setState(i.NONE);
        this.f20933n = false;
        super.setOnTouchListener(new g(this, (a) null));
    }

    /* access modifiers changed from: private */
    public PointF Q(float f10, float f11) {
        this.f20921b.getValues(this.f20928i);
        return new PointF(this.f20928i[2] + (getImageWidth() * (f10 / ((float) getDrawable().getIntrinsicWidth()))), this.f20928i[5] + (getImageHeight() * (f11 / ((float) getDrawable().getIntrinsicHeight()))));
    }

    /* access modifiers changed from: private */
    public PointF R(float f10, float f11, boolean z10) {
        this.f20921b.getValues(this.f20928i);
        float intrinsicWidth = (float) getDrawable().getIntrinsicWidth();
        float intrinsicHeight = (float) getDrawable().getIntrinsicHeight();
        float[] fArr = this.f20928i;
        float f12 = fArr[2];
        float f13 = fArr[5];
        float imageWidth = ((f10 - f12) * intrinsicWidth) / getImageWidth();
        float imageHeight = ((f11 - f13) * intrinsicHeight) / getImageHeight();
        if (z10) {
            imageWidth = Math.min(Math.max(imageWidth, 0.0f), intrinsicWidth);
            imageHeight = Math.min(Math.max(imageHeight, 0.0f), intrinsicHeight);
        }
        return new PointF(imageWidth, imageHeight);
    }

    private void S(int i10, float f10, float f11, float f12, int i11, int i12, int i13) {
        float f13 = (float) i12;
        if (f12 < f13) {
            float[] fArr = this.f20928i;
            fArr[i10] = (f13 - (((float) i13) * fArr[0])) * 0.5f;
        } else if (f10 > 0.0f) {
            this.f20928i[i10] = -((f12 - f13) * 0.5f);
        } else {
            this.f20928i[i10] = -((((Math.abs(f10) + (((float) i11) * 0.5f)) / f11) * f12) - (f13 * 0.5f));
        }
    }

    /* access modifiers changed from: private */
    public float getImageHeight() {
        return this.f20940u * this.f20920a;
    }

    /* access modifiers changed from: private */
    public float getImageWidth() {
        return this.f20939t * this.f20920a;
    }

    /* access modifiers changed from: private */
    public void setState(i iVar) {
        this.f20923d = iVar;
    }

    public boolean I() {
        return this.f20920a != 1.0f;
    }

    public void J() {
        this.f20920a = 1.0f;
        D();
    }

    public void N(float f10, float f11, float f12) {
        O(f10, f11, f12, this.f20931l);
    }

    public void O(float f10, float f11, float f12, ImageView.ScaleType scaleType) {
        if (!this.f20933n) {
            this.f20934o = new j(f10, f11, f12, scaleType);
            return;
        }
        if (scaleType != this.f20931l) {
            setScaleType(scaleType);
        }
        J();
        L((double) f10, (float) (this.f20935p / 2), (float) (this.f20936q / 2), true);
        this.f20921b.getValues(this.f20928i);
        this.f20928i[2] = -((f11 * getImageWidth()) - (((float) this.f20935p) * 0.5f));
        this.f20928i[5] = -((f12 * getImageHeight()) - (((float) this.f20936q) * 0.5f));
        this.f20921b.setValues(this.f20928i);
        F();
        setImageMatrix(this.f20921b);
    }

    public boolean canScrollHorizontally(int i10) {
        this.f20921b.getValues(this.f20928i);
        float f10 = this.f20928i[2];
        if (getImageWidth() < ((float) this.f20935p)) {
            return false;
        }
        if (f10 >= -1.0f && i10 < 0) {
            return false;
        }
        if (Math.abs(f10) + ((float) this.f20935p) + 1.0f < getImageWidth() || i10 <= 0) {
            return true;
        }
        return false;
    }

    public float getCurrentZoom() {
        return this.f20920a;
    }

    public float getMaxZoom() {
        return this.f20925f;
    }

    public float getMinZoom() {
        return this.f20924e;
    }

    public ImageView.ScaleType getScaleType() {
        return this.f20931l;
    }

    public PointF getScrollPosition() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return null;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        PointF R = R((float) (this.f20935p / 2), (float) (this.f20936q / 2), true);
        R.x /= (float) intrinsicWidth;
        R.y /= (float) intrinsicHeight;
        return R;
    }

    public RectF getZoomedRect() {
        if (this.f20931l != ImageView.ScaleType.FIT_XY) {
            PointF R = R(0.0f, 0.0f, true);
            PointF R2 = R((float) this.f20935p, (float) this.f20936q, true);
            float intrinsicWidth = (float) getDrawable().getIntrinsicWidth();
            float intrinsicHeight = (float) getDrawable().getIntrinsicHeight();
            return new RectF(R.x / intrinsicWidth, R.y / intrinsicHeight, R2.x / intrinsicWidth, R2.y / intrinsicHeight);
        }
        throw new UnsupportedOperationException("getZoomedRect() not supported with FIT_XY");
    }

    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        K();
    }

    /* access modifiers changed from: protected */
    public void onDraw(Canvas canvas) {
        this.f20933n = true;
        this.f20932m = true;
        j jVar = this.f20934o;
        if (jVar != null) {
            O(jVar.f20969a, jVar.f20970b, jVar.f20971c, jVar.f20972d);
            this.f20934o = null;
        }
        super.onDraw(canvas);
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        Drawable drawable = getDrawable();
        if (drawable == null || drawable.getIntrinsicWidth() == 0 || drawable.getIntrinsicHeight() == 0) {
            setMeasuredDimension(0, 0);
            return;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        int size = View.MeasureSpec.getSize(i10);
        int mode = View.MeasureSpec.getMode(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        int mode2 = View.MeasureSpec.getMode(i11);
        this.f20935p = M(mode, size, intrinsicWidth);
        int M = M(mode2, size2, intrinsicHeight);
        this.f20936q = M;
        setMeasuredDimension(this.f20935p, M);
        D();
    }

    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            this.f20920a = bundle.getFloat("saveScale");
            float[] floatArray = bundle.getFloatArray("matrix");
            this.f20928i = floatArray;
            this.f20922c.setValues(floatArray);
            this.f20942w = bundle.getFloat("matchViewHeight");
            this.f20941v = bundle.getFloat("matchViewWidth");
            this.f20938s = bundle.getInt("viewHeight");
            this.f20937r = bundle.getInt("viewWidth");
            this.f20932m = bundle.getBoolean("imageRendered");
            super.onRestoreInstanceState(bundle.getParcelable("instanceState"));
            return;
        }
        super.onRestoreInstanceState(parcelable);
    }

    public Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("instanceState", super.onSaveInstanceState());
        bundle.putFloat("saveScale", this.f20920a);
        bundle.putFloat("matchViewHeight", this.f20940u);
        bundle.putFloat("matchViewWidth", this.f20939t);
        bundle.putInt("viewWidth", this.f20935p);
        bundle.putInt("viewHeight", this.f20936q);
        this.f20921b.getValues(this.f20928i);
        bundle.putFloatArray("matrix", this.f20928i);
        bundle.putBoolean("imageRendered", this.f20932m);
        return bundle;
    }

    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        K();
        D();
    }

    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        K();
        D();
    }

    public void setImageResource(int i10) {
        super.setImageResource(i10);
        K();
        D();
    }

    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        K();
        D();
    }

    public void setMaxZoom(float f10) {
        this.f20925f = f10;
        this.f20927h = f10 * 1.25f;
    }

    public void setMinZoom(float f10) {
        this.f20924e = f10;
        this.f20926g = f10 * 0.75f;
    }

    public void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        this.f20945z = onDoubleTapListener;
    }

    public void setOnTouchImageViewListener(f fVar) {
        this.B = fVar;
    }

    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        this.A = onTouchListener;
    }

    public void setScaleType(ImageView.ScaleType scaleType) {
        if (scaleType == ImageView.ScaleType.FIT_START || scaleType == ImageView.ScaleType.FIT_END) {
            throw new UnsupportedOperationException("TouchImageView does not support FIT_START or FIT_END");
        }
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.MATRIX;
        if (scaleType == scaleType2) {
            super.setScaleType(scaleType2);
            return;
        }
        this.f20931l = scaleType;
        if (this.f20933n) {
            setZoom(this);
        }
    }

    public void setZoom(float f10) {
        N(f10, 0.5f, 0.5f);
    }

    private class g implements View.OnTouchListener {

        /* renamed from: a  reason: collision with root package name */
        private PointF f20966a;

        private g() {
            this.f20966a = new PointF();
        }

        /* JADX WARNING: Code restructure failed: missing block: B:12:0x004a, code lost:
            if (r1 != 6) goto L_0x00c0;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public boolean onTouch(android.view.View r8, android.view.MotionEvent r9) {
            /*
                r7 = this;
                com.liveperson.infra.ui.view.ui.TouchImageView r0 = com.liveperson.infra.ui.view.ui.TouchImageView.this
                android.view.ScaleGestureDetector r0 = r0.f20943x
                r0.onTouchEvent(r9)
                com.liveperson.infra.ui.view.ui.TouchImageView r0 = com.liveperson.infra.ui.view.ui.TouchImageView.this
                android.view.GestureDetector r0 = r0.f20944y
                r0.onTouchEvent(r9)
                android.graphics.PointF r0 = new android.graphics.PointF
                float r1 = r9.getX()
                float r2 = r9.getY()
                r0.<init>(r1, r2)
                com.liveperson.infra.ui.view.ui.TouchImageView r1 = com.liveperson.infra.ui.view.ui.TouchImageView.this
                com.liveperson.infra.ui.view.ui.TouchImageView$i r1 = r1.f20923d
                com.liveperson.infra.ui.view.ui.TouchImageView$i r2 = com.liveperson.infra.ui.view.ui.TouchImageView.i.NONE
                r3 = 1
                if (r1 == r2) goto L_0x003e
                com.liveperson.infra.ui.view.ui.TouchImageView r1 = com.liveperson.infra.ui.view.ui.TouchImageView.this
                com.liveperson.infra.ui.view.ui.TouchImageView$i r1 = r1.f20923d
                com.liveperson.infra.ui.view.ui.TouchImageView$i r4 = com.liveperson.infra.ui.view.ui.TouchImageView.i.DRAG
                if (r1 == r4) goto L_0x003e
                com.liveperson.infra.ui.view.ui.TouchImageView r1 = com.liveperson.infra.ui.view.ui.TouchImageView.this
                com.liveperson.infra.ui.view.ui.TouchImageView$i r1 = r1.f20923d
                com.liveperson.infra.ui.view.ui.TouchImageView$i r4 = com.liveperson.infra.ui.view.ui.TouchImageView.i.FLING
                if (r1 != r4) goto L_0x00c0
            L_0x003e:
                int r1 = r9.getAction()
                if (r1 == 0) goto L_0x00a3
                if (r1 == r3) goto L_0x009d
                r4 = 2
                if (r1 == r4) goto L_0x004d
                r0 = 6
                if (r1 == r0) goto L_0x009d
                goto L_0x00c0
            L_0x004d:
                com.liveperson.infra.ui.view.ui.TouchImageView r1 = com.liveperson.infra.ui.view.ui.TouchImageView.this
                com.liveperson.infra.ui.view.ui.TouchImageView$i r1 = r1.f20923d
                com.liveperson.infra.ui.view.ui.TouchImageView$i r2 = com.liveperson.infra.ui.view.ui.TouchImageView.i.DRAG
                if (r1 != r2) goto L_0x00c0
                float r1 = r0.x
                android.graphics.PointF r2 = r7.f20966a
                float r4 = r2.x
                float r1 = r1 - r4
                float r4 = r0.y
                float r2 = r2.y
                float r4 = r4 - r2
                com.liveperson.infra.ui.view.ui.TouchImageView r2 = com.liveperson.infra.ui.view.ui.TouchImageView.this
                int r5 = r2.f20935p
                float r5 = (float) r5
                com.liveperson.infra.ui.view.ui.TouchImageView r6 = com.liveperson.infra.ui.view.ui.TouchImageView.this
                float r6 = r6.getImageWidth()
                float r1 = r2.G(r1, r5, r6)
                com.liveperson.infra.ui.view.ui.TouchImageView r2 = com.liveperson.infra.ui.view.ui.TouchImageView.this
                int r5 = r2.f20936q
                float r5 = (float) r5
                com.liveperson.infra.ui.view.ui.TouchImageView r6 = com.liveperson.infra.ui.view.ui.TouchImageView.this
                float r6 = r6.getImageHeight()
                float r2 = r2.G(r4, r5, r6)
                com.liveperson.infra.ui.view.ui.TouchImageView r4 = com.liveperson.infra.ui.view.ui.TouchImageView.this
                android.graphics.Matrix r4 = r4.f20921b
                r4.postTranslate(r1, r2)
                com.liveperson.infra.ui.view.ui.TouchImageView r1 = com.liveperson.infra.ui.view.ui.TouchImageView.this
                r1.F()
                android.graphics.PointF r1 = r7.f20966a
                float r2 = r0.x
                float r0 = r0.y
                r1.set(r2, r0)
                goto L_0x00c0
            L_0x009d:
                com.liveperson.infra.ui.view.ui.TouchImageView r0 = com.liveperson.infra.ui.view.ui.TouchImageView.this
                r0.setState(r2)
                goto L_0x00c0
            L_0x00a3:
                android.graphics.PointF r1 = r7.f20966a
                r1.set(r0)
                com.liveperson.infra.ui.view.ui.TouchImageView r0 = com.liveperson.infra.ui.view.ui.TouchImageView.this
                com.liveperson.infra.ui.view.ui.TouchImageView$d r0 = r0.f20930k
                if (r0 == 0) goto L_0x00b9
                com.liveperson.infra.ui.view.ui.TouchImageView r0 = com.liveperson.infra.ui.view.ui.TouchImageView.this
                com.liveperson.infra.ui.view.ui.TouchImageView$d r0 = r0.f20930k
                r0.a()
            L_0x00b9:
                com.liveperson.infra.ui.view.ui.TouchImageView r0 = com.liveperson.infra.ui.view.ui.TouchImageView.this
                com.liveperson.infra.ui.view.ui.TouchImageView$i r1 = com.liveperson.infra.ui.view.ui.TouchImageView.i.DRAG
                r0.setState(r1)
            L_0x00c0:
                com.liveperson.infra.ui.view.ui.TouchImageView r0 = com.liveperson.infra.ui.view.ui.TouchImageView.this
                android.graphics.Matrix r1 = r0.f20921b
                r0.setImageMatrix(r1)
                com.liveperson.infra.ui.view.ui.TouchImageView r0 = com.liveperson.infra.ui.view.ui.TouchImageView.this
                android.view.View$OnTouchListener r0 = r0.A
                if (r0 == 0) goto L_0x00da
                com.liveperson.infra.ui.view.ui.TouchImageView r0 = com.liveperson.infra.ui.view.ui.TouchImageView.this
                android.view.View$OnTouchListener r0 = r0.A
                r0.onTouch(r8, r9)
            L_0x00da:
                com.liveperson.infra.ui.view.ui.TouchImageView r8 = com.liveperson.infra.ui.view.ui.TouchImageView.this
                com.liveperson.infra.ui.view.ui.TouchImageView$f r8 = r8.B
                if (r8 == 0) goto L_0x00eb
                com.liveperson.infra.ui.view.ui.TouchImageView r8 = com.liveperson.infra.ui.view.ui.TouchImageView.this
                com.liveperson.infra.ui.view.ui.TouchImageView$f r8 = r8.B
                r8.a()
            L_0x00eb:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.liveperson.infra.ui.view.ui.TouchImageView.g.onTouch(android.view.View, android.view.MotionEvent):boolean");
        }

        /* synthetic */ g(TouchImageView touchImageView, a aVar) {
            this();
        }
    }

    public void setZoom(TouchImageView touchImageView) {
        PointF scrollPosition = touchImageView.getScrollPosition();
        O(touchImageView.getCurrentZoom(), scrollPosition.x, scrollPosition.y, touchImageView.getScaleType());
    }
}
