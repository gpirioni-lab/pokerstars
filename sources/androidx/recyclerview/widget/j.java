package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.view.MotionEvent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.view.n0;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.ConnectionResult;

@VisibleForTesting
class j extends RecyclerView.o implements RecyclerView.t {
    private static final int[] E = {16842919};
    private static final int[] F = new int[0];
    final ValueAnimator A;
    int B;
    private final Runnable C;
    private final RecyclerView.u D;

    /* renamed from: b  reason: collision with root package name */
    private final int f6460b;

    /* renamed from: c  reason: collision with root package name */
    private final int f6461c;

    /* renamed from: d  reason: collision with root package name */
    final StateListDrawable f6462d;

    /* renamed from: e  reason: collision with root package name */
    final Drawable f6463e;

    /* renamed from: f  reason: collision with root package name */
    private final int f6464f;

    /* renamed from: g  reason: collision with root package name */
    private final int f6465g;

    /* renamed from: h  reason: collision with root package name */
    private final StateListDrawable f6466h;

    /* renamed from: i  reason: collision with root package name */
    private final Drawable f6467i;

    /* renamed from: j  reason: collision with root package name */
    private final int f6468j;

    /* renamed from: k  reason: collision with root package name */
    private final int f6469k;
    @VisibleForTesting

    /* renamed from: l  reason: collision with root package name */
    int f6470l;
    @VisibleForTesting

    /* renamed from: m  reason: collision with root package name */
    int f6471m;
    @VisibleForTesting

    /* renamed from: n  reason: collision with root package name */
    float f6472n;
    @VisibleForTesting

    /* renamed from: o  reason: collision with root package name */
    int f6473o;
    @VisibleForTesting

    /* renamed from: p  reason: collision with root package name */
    int f6474p;
    @VisibleForTesting

    /* renamed from: q  reason: collision with root package name */
    float f6475q;

    /* renamed from: r  reason: collision with root package name */
    private int f6476r = 0;

    /* renamed from: s  reason: collision with root package name */
    private int f6477s = 0;

    /* renamed from: t  reason: collision with root package name */
    private RecyclerView f6478t;

    /* renamed from: u  reason: collision with root package name */
    private boolean f6479u = false;

    /* renamed from: v  reason: collision with root package name */
    private boolean f6480v = false;

    /* renamed from: w  reason: collision with root package name */
    private int f6481w = 0;

    /* renamed from: x  reason: collision with root package name */
    private int f6482x = 0;

    /* renamed from: y  reason: collision with root package name */
    private final int[] f6483y = new int[2];

    /* renamed from: z  reason: collision with root package name */
    private final int[] f6484z = new int[2];

    class a implements Runnable {
        a() {
        }

        public void run() {
            j.this.k(500);
        }
    }

    class b extends RecyclerView.u {
        b() {
        }

        public void onScrolled(RecyclerView recyclerView, int i10, int i11) {
            j.this.v(recyclerView.computeHorizontalScrollOffset(), recyclerView.computeVerticalScrollOffset());
        }
    }

    private class c extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        private boolean f6487a = false;

        c() {
        }

        public void onAnimationCancel(Animator animator) {
            this.f6487a = true;
        }

        public void onAnimationEnd(Animator animator) {
            if (this.f6487a) {
                this.f6487a = false;
            } else if (((Float) j.this.A.getAnimatedValue()).floatValue() == 0.0f) {
                j jVar = j.this;
                jVar.B = 0;
                jVar.s(0);
            } else {
                j jVar2 = j.this;
                jVar2.B = 2;
                jVar2.p();
            }
        }
    }

    private class d implements ValueAnimator.AnimatorUpdateListener {
        d() {
        }

        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int floatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
            j.this.f6462d.setAlpha(floatValue);
            j.this.f6463e.setAlpha(floatValue);
            j.this.p();
        }
    }

    j(RecyclerView recyclerView, StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2, int i10, int i11, int i12) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        this.A = ofFloat;
        this.B = 0;
        this.C = new a();
        this.D = new b();
        this.f6462d = stateListDrawable;
        this.f6463e = drawable;
        this.f6466h = stateListDrawable2;
        this.f6467i = drawable2;
        this.f6464f = Math.max(i10, stateListDrawable.getIntrinsicWidth());
        this.f6465g = Math.max(i10, drawable.getIntrinsicWidth());
        this.f6468j = Math.max(i10, stateListDrawable2.getIntrinsicWidth());
        this.f6469k = Math.max(i10, drawable2.getIntrinsicWidth());
        this.f6460b = i11;
        this.f6461c = i12;
        stateListDrawable.setAlpha(255);
        drawable.setAlpha(255);
        ofFloat.addListener(new c());
        ofFloat.addUpdateListener(new d());
        d(recyclerView);
    }

    private void e() {
        this.f6478t.removeCallbacks(this.C);
    }

    private void f() {
        this.f6478t.removeItemDecoration(this);
        this.f6478t.removeOnItemTouchListener(this);
        this.f6478t.removeOnScrollListener(this.D);
        e();
    }

    private void g(Canvas canvas) {
        int i10 = this.f6477s;
        int i11 = this.f6468j;
        int i12 = i10 - i11;
        int i13 = this.f6474p;
        int i14 = this.f6473o;
        int i15 = i13 - (i14 / 2);
        this.f6466h.setBounds(0, 0, i14, i11);
        this.f6467i.setBounds(0, 0, this.f6476r, this.f6469k);
        canvas.translate(0.0f, (float) i12);
        this.f6467i.draw(canvas);
        canvas.translate((float) i15, 0.0f);
        this.f6466h.draw(canvas);
        canvas.translate((float) (-i15), (float) (-i12));
    }

    private void h(Canvas canvas) {
        int i10 = this.f6476r;
        int i11 = this.f6464f;
        int i12 = i10 - i11;
        int i13 = this.f6471m;
        int i14 = this.f6470l;
        int i15 = i13 - (i14 / 2);
        this.f6462d.setBounds(0, 0, i11, i14);
        this.f6463e.setBounds(0, 0, this.f6465g, this.f6477s);
        if (m()) {
            this.f6463e.draw(canvas);
            canvas.translate((float) this.f6464f, (float) i15);
            canvas.scale(-1.0f, 1.0f);
            this.f6462d.draw(canvas);
            canvas.scale(-1.0f, 1.0f);
            canvas.translate((float) (-this.f6464f), (float) (-i15));
            return;
        }
        canvas.translate((float) i12, 0.0f);
        this.f6463e.draw(canvas);
        canvas.translate(0.0f, (float) i15);
        this.f6462d.draw(canvas);
        canvas.translate((float) (-i12), (float) (-i15));
    }

    private int[] i() {
        int[] iArr = this.f6484z;
        int i10 = this.f6461c;
        iArr[0] = i10;
        iArr[1] = this.f6476r - i10;
        return iArr;
    }

    private int[] j() {
        int[] iArr = this.f6483y;
        int i10 = this.f6461c;
        iArr[0] = i10;
        iArr[1] = this.f6477s - i10;
        return iArr;
    }

    private void l(float f10) {
        int[] i10 = i();
        float max = Math.max((float) i10[0], Math.min((float) i10[1], f10));
        if (Math.abs(((float) this.f6474p) - max) >= 2.0f) {
            int r10 = r(this.f6475q, max, i10, this.f6478t.computeHorizontalScrollRange(), this.f6478t.computeHorizontalScrollOffset(), this.f6476r);
            if (r10 != 0) {
                this.f6478t.scrollBy(r10, 0);
            }
            this.f6475q = max;
        }
    }

    private boolean m() {
        return n0.F(this.f6478t) == 1;
    }

    private void q(int i10) {
        e();
        this.f6478t.postDelayed(this.C, (long) i10);
    }

    private int r(float f10, float f11, int[] iArr, int i10, int i11, int i12) {
        int i13 = iArr[1] - iArr[0];
        if (i13 == 0) {
            return 0;
        }
        int i14 = i10 - i12;
        int i15 = (int) (((f11 - f10) / ((float) i13)) * ((float) i14));
        int i16 = i11 + i15;
        if (i16 >= i14 || i16 < 0) {
            return 0;
        }
        return i15;
    }

    private void t() {
        this.f6478t.addItemDecoration(this);
        this.f6478t.addOnItemTouchListener(this);
        this.f6478t.addOnScrollListener(this.D);
    }

    private void w(float f10) {
        int[] j10 = j();
        float max = Math.max((float) j10[0], Math.min((float) j10[1], f10));
        if (Math.abs(((float) this.f6471m) - max) >= 2.0f) {
            int r10 = r(this.f6472n, max, j10, this.f6478t.computeVerticalScrollRange(), this.f6478t.computeVerticalScrollOffset(), this.f6477s);
            if (r10 != 0) {
                this.f6478t.scrollBy(0, r10);
            }
            this.f6472n = max;
        }
    }

    public void a(@NonNull RecyclerView recyclerView, @NonNull MotionEvent motionEvent) {
        if (this.f6481w != 0) {
            if (motionEvent.getAction() == 0) {
                boolean o10 = o(motionEvent.getX(), motionEvent.getY());
                boolean n10 = n(motionEvent.getX(), motionEvent.getY());
                if (o10 || n10) {
                    if (n10) {
                        this.f6482x = 1;
                        this.f6475q = (float) ((int) motionEvent.getX());
                    } else if (o10) {
                        this.f6482x = 2;
                        this.f6472n = (float) ((int) motionEvent.getY());
                    }
                    s(2);
                }
            } else if (motionEvent.getAction() == 1 && this.f6481w == 2) {
                this.f6472n = 0.0f;
                this.f6475q = 0.0f;
                s(1);
                this.f6482x = 0;
            } else if (motionEvent.getAction() == 2 && this.f6481w == 2) {
                u();
                if (this.f6482x == 1) {
                    l(motionEvent.getX());
                }
                if (this.f6482x == 2) {
                    w(motionEvent.getY());
                }
            }
        }
    }

    public boolean b(@NonNull RecyclerView recyclerView, @NonNull MotionEvent motionEvent) {
        int i10 = this.f6481w;
        if (i10 == 1) {
            boolean o10 = o(motionEvent.getX(), motionEvent.getY());
            boolean n10 = n(motionEvent.getX(), motionEvent.getY());
            if (motionEvent.getAction() != 0) {
                return false;
            }
            if (!o10 && !n10) {
                return false;
            }
            if (n10) {
                this.f6482x = 1;
                this.f6475q = (float) ((int) motionEvent.getX());
            } else if (o10) {
                this.f6482x = 2;
                this.f6472n = (float) ((int) motionEvent.getY());
            }
            s(2);
        } else if (i10 == 2) {
            return true;
        } else {
            return false;
        }
        return true;
    }

    public void c(boolean z10) {
    }

    public void d(@Nullable RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f6478t;
        if (recyclerView2 != recyclerView) {
            if (recyclerView2 != null) {
                f();
            }
            this.f6478t = recyclerView;
            if (recyclerView != null) {
                t();
            }
        }
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public void k(int i10) {
        int i11 = this.B;
        if (i11 == 1) {
            this.A.cancel();
        } else if (i11 != 2) {
            return;
        }
        this.B = 3;
        ValueAnimator valueAnimator = this.A;
        valueAnimator.setFloatValues(new float[]{((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f});
        this.A.setDuration((long) i10);
        this.A.start();
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public boolean n(float f10, float f11) {
        if (f11 >= ((float) (this.f6477s - this.f6468j))) {
            int i10 = this.f6474p;
            int i11 = this.f6473o;
            return f10 >= ((float) (i10 - (i11 / 2))) && f10 <= ((float) (i10 + (i11 / 2)));
        }
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public boolean o(float f10, float f11) {
        if (!m() ? f10 >= ((float) (this.f6476r - this.f6464f)) : f10 <= ((float) this.f6464f)) {
            int i10 = this.f6471m;
            int i11 = this.f6470l;
            return f11 >= ((float) (i10 - (i11 / 2))) && f11 <= ((float) (i10 + (i11 / 2)));
        }
    }

    public void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.b0 b0Var) {
        if (this.f6476r != this.f6478t.getWidth() || this.f6477s != this.f6478t.getHeight()) {
            this.f6476r = this.f6478t.getWidth();
            this.f6477s = this.f6478t.getHeight();
            s(0);
        } else if (this.B != 0) {
            if (this.f6479u) {
                h(canvas);
            }
            if (this.f6480v) {
                g(canvas);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void p() {
        this.f6478t.invalidate();
    }

    /* access modifiers changed from: package-private */
    public void s(int i10) {
        if (i10 == 2 && this.f6481w != 2) {
            this.f6462d.setState(E);
            e();
        }
        if (i10 == 0) {
            p();
        } else {
            u();
        }
        if (this.f6481w == 2 && i10 != 2) {
            this.f6462d.setState(F);
            q(1200);
        } else if (i10 == 1) {
            q(ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED);
        }
        this.f6481w = i10;
    }

    public void u() {
        int i10 = this.B;
        if (i10 != 0) {
            if (i10 == 3) {
                this.A.cancel();
            } else {
                return;
            }
        }
        this.B = 1;
        ValueAnimator valueAnimator = this.A;
        valueAnimator.setFloatValues(new float[]{((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f});
        this.A.setDuration(500);
        this.A.setStartDelay(0);
        this.A.start();
    }

    /* access modifiers changed from: package-private */
    public void v(int i10, int i11) {
        boolean z10;
        boolean z11;
        int computeVerticalScrollRange = this.f6478t.computeVerticalScrollRange();
        int i12 = this.f6477s;
        if (computeVerticalScrollRange - i12 <= 0 || i12 < this.f6460b) {
            z10 = false;
        } else {
            z10 = true;
        }
        this.f6479u = z10;
        int computeHorizontalScrollRange = this.f6478t.computeHorizontalScrollRange();
        int i13 = this.f6476r;
        if (computeHorizontalScrollRange - i13 <= 0 || i13 < this.f6460b) {
            z11 = false;
        } else {
            z11 = true;
        }
        this.f6480v = z11;
        boolean z12 = this.f6479u;
        if (z12 || z11) {
            if (z12) {
                float f10 = (float) i12;
                this.f6471m = (int) ((f10 * (((float) i11) + (f10 / 2.0f))) / ((float) computeVerticalScrollRange));
                this.f6470l = Math.min(i12, (i12 * i12) / computeVerticalScrollRange);
            }
            if (this.f6480v) {
                float f11 = (float) i13;
                this.f6474p = (int) ((f11 * (((float) i10) + (f11 / 2.0f))) / ((float) computeHorizontalScrollRange));
                this.f6473o = Math.min(i13, (i13 * i13) / computeHorizontalScrollRange);
            }
            int i14 = this.f6481w;
            if (i14 == 0 || i14 == 1) {
                s(1);
            }
        } else if (this.f6481w != 0) {
            s(0);
        }
    }
}
