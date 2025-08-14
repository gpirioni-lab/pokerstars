package r8;

import com.pokerstars.mpsrv.impl.SrvAppDelegateImpl;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private final int f18772a;

    /* renamed from: b  reason: collision with root package name */
    private int f18773b;

    /* renamed from: c  reason: collision with root package name */
    private final double f18774c;

    /* renamed from: d  reason: collision with root package name */
    private final double f18775d;

    /* renamed from: e  reason: collision with root package name */
    private final int f18776e;

    /* renamed from: f  reason: collision with root package name */
    private final int f18777f;

    /* renamed from: g  reason: collision with root package name */
    private long f18778g;

    /* renamed from: h  reason: collision with root package name */
    private int f18779h;

    /* renamed from: i  reason: collision with root package name */
    private long f18780i;

    public static class b {

        /* renamed from: a  reason: collision with root package name */
        int f18781a = 500;

        /* renamed from: b  reason: collision with root package name */
        double f18782b = 0.0d;

        /* renamed from: c  reason: collision with root package name */
        double f18783c = 1.5d;

        /* renamed from: d  reason: collision with root package name */
        int f18784d = SrvAppDelegateImpl.MILLIS_IN_MINUTE;

        /* renamed from: e  reason: collision with root package name */
        int f18785e = 900000;

        public a a() {
            return new a(this);
        }

        public b b(int i10) {
            this.f18781a = i10;
            return this;
        }

        public b c(int i10) {
            this.f18785e = i10;
            return this;
        }

        public b d(int i10) {
            this.f18784d = i10;
            return this;
        }

        public b e(double d10) {
            this.f18783c = d10;
            return this;
        }
    }

    private long b() {
        return (System.nanoTime() - this.f18778g) / 1000000;
    }

    private long d(double d10, double d11, int i10) {
        double d12 = (double) i10;
        double d13 = d10 * d12;
        double d14 = d12 - d13;
        return (long) (((int) (d14 + (d11 * (((d12 + d13) - d14) + 1.0d)))) * 1000);
    }

    private void f() {
        int i10 = this.f18773b;
        int i11 = this.f18776e;
        double d10 = this.f18775d;
        if (((double) i10) >= ((double) i11) / d10) {
            this.f18773b = i11;
        } else {
            this.f18773b = (int) (((double) i10) * d10);
        }
    }

    public void a() {
        if (b() > ((long) this.f18777f)) {
            this.f18779h = 0;
            this.f18780i = -1;
            return;
        }
        long d10 = d(this.f18774c, Math.random(), this.f18773b);
        this.f18780i = d10;
        if (d10 >= ((long) this.f18776e)) {
            this.f18779h = 0;
            this.f18780i = -1;
            return;
        }
        this.f18779h++;
        f();
    }

    public long c() {
        return this.f18780i;
    }

    public int e() {
        return this.f18779h;
    }

    public void g() {
        this.f18773b = this.f18772a;
        this.f18778g = System.nanoTime();
        this.f18779h = 0;
        this.f18780i = 0;
    }

    private a(b bVar) {
        this.f18772a = bVar.f18781a;
        this.f18774c = bVar.f18782b;
        this.f18775d = bVar.f18783c;
        this.f18776e = bVar.f18784d;
        this.f18777f = bVar.f18785e;
        this.f18779h = 0;
        g();
    }
}
