package androidx.dynamicanimation.animation;

import androidx.dynamicanimation.animation.b;

public final class e {

    /* renamed from: a  reason: collision with root package name */
    double f5307a = Math.sqrt(1500.0d);

    /* renamed from: b  reason: collision with root package name */
    double f5308b = 0.5d;

    /* renamed from: c  reason: collision with root package name */
    private boolean f5309c = false;

    /* renamed from: d  reason: collision with root package name */
    private double f5310d;

    /* renamed from: e  reason: collision with root package name */
    private double f5311e;

    /* renamed from: f  reason: collision with root package name */
    private double f5312f;

    /* renamed from: g  reason: collision with root package name */
    private double f5313g;

    /* renamed from: h  reason: collision with root package name */
    private double f5314h;

    /* renamed from: i  reason: collision with root package name */
    private double f5315i = Double.MAX_VALUE;

    /* renamed from: j  reason: collision with root package name */
    private final b.o f5316j = new b.o();

    public e() {
    }

    private void b() {
        if (!this.f5309c) {
            if (this.f5315i != Double.MAX_VALUE) {
                double d10 = this.f5308b;
                if (d10 > 1.0d) {
                    double d11 = this.f5307a;
                    this.f5312f = ((-d10) * d11) + (d11 * Math.sqrt((d10 * d10) - 1.0d));
                    double d12 = this.f5308b;
                    double d13 = this.f5307a;
                    this.f5313g = ((-d12) * d13) - (d13 * Math.sqrt((d12 * d12) - 1.0d));
                } else if (d10 >= 0.0d && d10 < 1.0d) {
                    this.f5314h = this.f5307a * Math.sqrt(1.0d - (d10 * d10));
                }
                this.f5309c = true;
                return;
            }
            throw new IllegalStateException("Error: Final position of the spring must be set before the animation starts");
        }
    }

    public float a() {
        return (float) this.f5315i;
    }

    public boolean c(float f10, float f11) {
        if (((double) Math.abs(f11)) >= this.f5311e || ((double) Math.abs(f10 - a())) >= this.f5310d) {
            return false;
        }
        return true;
    }

    public e d(float f10) {
        if (f10 >= 0.0f) {
            this.f5308b = (double) f10;
            this.f5309c = false;
            return this;
        }
        throw new IllegalArgumentException("Damping ratio must be non-negative");
    }

    public e e(float f10) {
        this.f5315i = (double) f10;
        return this;
    }

    public e f(float f10) {
        if (f10 > 0.0f) {
            this.f5307a = Math.sqrt((double) f10);
            this.f5309c = false;
            return this;
        }
        throw new IllegalArgumentException("Spring stiffness constant must be positive.");
    }

    /* access modifiers changed from: package-private */
    public void g(double d10) {
        double abs = Math.abs(d10);
        this.f5310d = abs;
        this.f5311e = abs * 62.5d;
    }

    /* access modifiers changed from: package-private */
    public b.o h(double d10, double d11, long j10) {
        double d12;
        double d13;
        b();
        double d14 = ((double) j10) / 1000.0d;
        double d15 = d10 - this.f5315i;
        double d16 = this.f5308b;
        if (d16 > 1.0d) {
            double d17 = this.f5313g;
            double d18 = this.f5312f;
            double d19 = d15 - (((d17 * d15) - d11) / (d17 - d18));
            double d20 = ((d15 * d17) - d11) / (d17 - d18);
            d13 = (Math.pow(2.718281828459045d, d17 * d14) * d19) + (Math.pow(2.718281828459045d, this.f5312f * d14) * d20);
            double d21 = this.f5313g;
            double pow = d19 * d21 * Math.pow(2.718281828459045d, d21 * d14);
            double d22 = this.f5312f;
            d12 = pow + (d20 * d22 * Math.pow(2.718281828459045d, d22 * d14));
        } else if (d16 == 1.0d) {
            double d23 = this.f5307a;
            double d24 = d11 + (d23 * d15);
            double d25 = d15 + (d24 * d14);
            d13 = Math.pow(2.718281828459045d, (-d23) * d14) * d25;
            double pow2 = d25 * Math.pow(2.718281828459045d, (-this.f5307a) * d14);
            double d26 = this.f5307a;
            d12 = (d24 * Math.pow(2.718281828459045d, (-d26) * d14)) + (pow2 * (-d26));
        } else {
            double d27 = 1.0d / this.f5314h;
            double d28 = this.f5307a;
            double d29 = d27 * ((d16 * d28 * d15) + d11);
            double pow3 = Math.pow(2.718281828459045d, (-d16) * d28 * d14) * ((Math.cos(this.f5314h * d14) * d15) + (Math.sin(this.f5314h * d14) * d29));
            double d30 = this.f5307a;
            double d31 = this.f5308b;
            double d32 = (-d30) * pow3 * d31;
            double pow4 = Math.pow(2.718281828459045d, (-d31) * d30 * d14);
            double d33 = this.f5314h;
            double d34 = pow3;
            double sin = (-d33) * d15 * Math.sin(d33 * d14);
            double d35 = this.f5314h;
            d12 = d32 + (pow4 * (sin + (d29 * d35 * Math.cos(d35 * d14))));
            d13 = d34;
        }
        b.o oVar = this.f5316j;
        oVar.f5304a = (float) (d13 + this.f5315i);
        oVar.f5305b = (float) d12;
        return oVar;
    }

    public e(float f10) {
        this.f5315i = (double) f10;
    }
}
