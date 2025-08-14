package x4;

import android.view.Choreographer;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import l4.e;
import l4.k;

public class i extends c implements Choreographer.FrameCallback {

    /* renamed from: d  reason: collision with root package name */
    private float f16145d = 1.0f;

    /* renamed from: e  reason: collision with root package name */
    private boolean f16146e = false;

    /* renamed from: f  reason: collision with root package name */
    private long f16147f = 0;

    /* renamed from: g  reason: collision with root package name */
    private float f16148g = 0.0f;

    /* renamed from: h  reason: collision with root package name */
    private float f16149h = 0.0f;

    /* renamed from: i  reason: collision with root package name */
    private int f16150i = 0;

    /* renamed from: j  reason: collision with root package name */
    private float f16151j = -2.14748365E9f;

    /* renamed from: k  reason: collision with root package name */
    private float f16152k = 2.14748365E9f;
    @Nullable

    /* renamed from: l  reason: collision with root package name */
    private k f16153l;
    @VisibleForTesting

    /* renamed from: m  reason: collision with root package name */
    protected boolean f16154m = false;

    /* renamed from: n  reason: collision with root package name */
    private boolean f16155n = false;

    private void G() {
        if (this.f16153l != null) {
            float f10 = this.f16149h;
            if (f10 < this.f16151j || f10 > this.f16152k) {
                throw new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", new Object[]{Float.valueOf(this.f16151j), Float.valueOf(this.f16152k), Float.valueOf(this.f16149h)}));
            }
        }
    }

    private float n() {
        k kVar = this.f16153l;
        if (kVar == null) {
            return Float.MAX_VALUE;
        }
        return (1.0E9f / kVar.i()) / Math.abs(this.f16145d);
    }

    private boolean r() {
        return q() < 0.0f;
    }

    public void A(float f10) {
        if (this.f16148g != f10) {
            float b10 = k.b(f10, p(), o());
            this.f16148g = b10;
            if (this.f16155n) {
                b10 = (float) Math.floor((double) b10);
            }
            this.f16149h = b10;
            this.f16147f = 0;
            i();
        }
    }

    public void B(float f10) {
        C(this.f16151j, f10);
    }

    public void C(float f10, float f11) {
        float f12;
        float f13;
        if (f10 <= f11) {
            k kVar = this.f16153l;
            if (kVar == null) {
                f12 = -3.4028235E38f;
            } else {
                f12 = kVar.p();
            }
            k kVar2 = this.f16153l;
            if (kVar2 == null) {
                f13 = Float.MAX_VALUE;
            } else {
                f13 = kVar2.f();
            }
            float b10 = k.b(f10, f12, f13);
            float b11 = k.b(f11, f12, f13);
            if (b10 != this.f16151j || b11 != this.f16152k) {
                this.f16151j = b10;
                this.f16152k = b11;
                A((float) ((int) k.b(this.f16149h, b10, b11)));
                return;
            }
            return;
        }
        throw new IllegalArgumentException(String.format("minFrame (%s) must be <= maxFrame (%s)", new Object[]{Float.valueOf(f10), Float.valueOf(f11)}));
    }

    public void D(int i10) {
        C((float) i10, (float) ((int) this.f16152k));
    }

    public void E(float f10) {
        this.f16145d = f10;
    }

    public void F(boolean z10) {
        this.f16155n = z10;
    }

    /* access modifiers changed from: package-private */
    public void a() {
        super.a();
        b(r());
    }

    public void cancel() {
        a();
        v();
    }

    public void doFrame(long j10) {
        float f10;
        float f11;
        u();
        if (this.f16153l != null && isRunning()) {
            e.b("LottieValueAnimator#doFrame");
            long j11 = this.f16147f;
            long j12 = 0;
            if (j11 != 0) {
                j12 = j10 - j11;
            }
            float n10 = ((float) j12) / n();
            float f12 = this.f16148g;
            if (r()) {
                n10 = -n10;
            }
            float f13 = f12 + n10;
            boolean z10 = !k.d(f13, p(), o());
            float f14 = this.f16148g;
            float b10 = k.b(f13, p(), o());
            this.f16148g = b10;
            if (this.f16155n) {
                b10 = (float) Math.floor((double) b10);
            }
            this.f16149h = b10;
            this.f16147f = j10;
            if (!this.f16155n || this.f16148g != f14) {
                i();
            }
            if (z10) {
                if (getRepeatCount() == -1 || this.f16150i < getRepeatCount()) {
                    e();
                    this.f16150i++;
                    if (getRepeatMode() == 2) {
                        this.f16146e = !this.f16146e;
                        y();
                    } else {
                        if (r()) {
                            f10 = o();
                        } else {
                            f10 = p();
                        }
                        this.f16148g = f10;
                        this.f16149h = f10;
                    }
                    this.f16147f = j10;
                } else {
                    if (this.f16145d < 0.0f) {
                        f11 = p();
                    } else {
                        f11 = o();
                    }
                    this.f16148g = f11;
                    this.f16149h = f11;
                    v();
                    b(r());
                }
            }
            G();
            e.c("LottieValueAnimator#doFrame");
        }
    }

    public float getAnimatedFraction() {
        float p10;
        float o10;
        float p11;
        if (this.f16153l == null) {
            return 0.0f;
        }
        if (r()) {
            p10 = o() - this.f16149h;
            o10 = o();
            p11 = p();
        } else {
            p10 = this.f16149h - p();
            o10 = o();
            p11 = p();
        }
        return p10 / (o10 - p11);
    }

    public Object getAnimatedValue() {
        return Float.valueOf(l());
    }

    public long getDuration() {
        k kVar = this.f16153l;
        if (kVar == null) {
            return 0;
        }
        return (long) kVar.d();
    }

    public boolean isRunning() {
        return this.f16154m;
    }

    public void j() {
        this.f16153l = null;
        this.f16151j = -2.14748365E9f;
        this.f16152k = 2.14748365E9f;
    }

    public void k() {
        v();
        b(r());
    }

    public float l() {
        k kVar = this.f16153l;
        if (kVar == null) {
            return 0.0f;
        }
        return (this.f16149h - kVar.p()) / (this.f16153l.f() - this.f16153l.p());
    }

    public float m() {
        return this.f16149h;
    }

    public float o() {
        k kVar = this.f16153l;
        if (kVar == null) {
            return 0.0f;
        }
        float f10 = this.f16152k;
        if (f10 == 2.14748365E9f) {
            return kVar.f();
        }
        return f10;
    }

    public float p() {
        k kVar = this.f16153l;
        if (kVar == null) {
            return 0.0f;
        }
        float f10 = this.f16151j;
        if (f10 == -2.14748365E9f) {
            return kVar.p();
        }
        return f10;
    }

    public float q() {
        return this.f16145d;
    }

    public void s() {
        v();
        c();
    }

    public void setRepeatMode(int i10) {
        super.setRepeatMode(i10);
        if (i10 != 2 && this.f16146e) {
            this.f16146e = false;
            y();
        }
    }

    public void t() {
        float f10;
        this.f16154m = true;
        h(r());
        if (r()) {
            f10 = o();
        } else {
            f10 = p();
        }
        A((float) ((int) f10));
        this.f16147f = 0;
        this.f16150i = 0;
        u();
    }

    /* access modifiers changed from: protected */
    public void u() {
        if (isRunning()) {
            w(false);
            Choreographer.getInstance().postFrameCallback(this);
        }
    }

    /* access modifiers changed from: protected */
    public void v() {
        w(true);
    }

    /* access modifiers changed from: protected */
    public void w(boolean z10) {
        Choreographer.getInstance().removeFrameCallback(this);
        if (z10) {
            this.f16154m = false;
        }
    }

    public void x() {
        this.f16154m = true;
        u();
        this.f16147f = 0;
        if (r() && m() == p()) {
            A(o());
        } else if (!r() && m() == o()) {
            A(p());
        }
        f();
    }

    public void y() {
        E(-q());
    }

    public void z(k kVar) {
        boolean z10;
        if (this.f16153l == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.f16153l = kVar;
        if (z10) {
            C(Math.max(this.f16151j, kVar.p()), Math.min(this.f16152k, kVar.f()));
        } else {
            C((float) ((int) kVar.p()), (float) ((int) kVar.f()));
        }
        float f10 = this.f16149h;
        this.f16149h = 0.0f;
        this.f16148g = 0.0f;
        A((float) ((int) f10));
        i();
    }
}
