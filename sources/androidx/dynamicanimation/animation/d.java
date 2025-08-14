package androidx.dynamicanimation.animation;

import android.os.Looper;
import android.util.AndroidRuntimeException;
import androidx.dynamicanimation.animation.b;

public final class d extends b<d> {
    private e A = null;
    private float B = Float.MAX_VALUE;
    private boolean C = false;

    public <K> d(K k10, c<K> cVar) {
        super(k10, cVar);
    }

    private void v() {
        e eVar = this.A;
        if (eVar != null) {
            double a10 = (double) eVar.a();
            if (a10 > ((double) this.f5298g)) {
                throw new UnsupportedOperationException("Final position of the spring cannot be greater than the max value.");
            } else if (a10 < ((double) this.f5299h)) {
                throw new UnsupportedOperationException("Final position of the spring cannot be less than the min value.");
            }
        } else {
            throw new UnsupportedOperationException("Incomplete SpringAnimation: Either final position or a spring force needs to be set.");
        }
    }

    public void o() {
        v();
        this.A.g((double) f());
        super.o();
    }

    /* access modifiers changed from: package-private */
    public boolean q(long j10) {
        if (this.C) {
            float f10 = this.B;
            if (f10 != Float.MAX_VALUE) {
                this.A.e(f10);
                this.B = Float.MAX_VALUE;
            }
            this.f5293b = this.A.a();
            this.f5292a = 0.0f;
            this.C = false;
            return true;
        }
        if (this.B != Float.MAX_VALUE) {
            this.A.a();
            long j11 = j10 / 2;
            b.o h10 = this.A.h((double) this.f5293b, (double) this.f5292a, j11);
            this.A.e(this.B);
            this.B = Float.MAX_VALUE;
            b.o h11 = this.A.h((double) h10.f5304a, (double) h10.f5305b, j11);
            this.f5293b = h11.f5304a;
            this.f5292a = h11.f5305b;
        } else {
            b.o h12 = this.A.h((double) this.f5293b, (double) this.f5292a, j10);
            this.f5293b = h12.f5304a;
            this.f5292a = h12.f5305b;
        }
        float max = Math.max(this.f5293b, this.f5299h);
        this.f5293b = max;
        float min = Math.min(max, this.f5298g);
        this.f5293b = min;
        if (!u(min, this.f5292a)) {
            return false;
        }
        this.f5293b = this.A.a();
        this.f5292a = 0.0f;
        return true;
    }

    public void r(float f10) {
        if (g()) {
            this.B = f10;
            return;
        }
        if (this.A == null) {
            this.A = new e(f10);
        }
        this.A.e(f10);
        o();
    }

    public boolean s() {
        return this.A.f5308b > 0.0d;
    }

    public e t() {
        return this.A;
    }

    /* access modifiers changed from: package-private */
    public boolean u(float f10, float f11) {
        return this.A.c(f10, f11);
    }

    public d w(e eVar) {
        this.A = eVar;
        return this;
    }

    public void x() {
        if (!s()) {
            throw new UnsupportedOperationException("Spring animations can only come to an end when there is damping");
        } else if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be started on the main thread");
        } else if (this.f5297f) {
            this.C = true;
        }
    }

    public <K> d(K k10, c<K> cVar, float f10) {
        super(k10, cVar);
        this.A = new e(f10);
    }
}
