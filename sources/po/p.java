package po;

import java.util.Locale;
import org.joda.time.d;
import org.joda.time.i;
import ro.b;
import ro.h;
import ro.t;

final class p extends b {

    /* renamed from: b  reason: collision with root package name */
    private final c f45785b;

    p(c cVar) {
        super(d.D());
        this.f45785b = cVar;
    }

    public long A(long j10) {
        return y(j10);
    }

    public long B(long j10) {
        return y(j10);
    }

    public long C(long j10, int i10) {
        h.h(this, i10, 0, 1);
        if (c(j10) == i10) {
            return j10;
        }
        return this.f45785b.M0(j10, -this.f45785b.E0(j10));
    }

    public long D(long j10, String str, Locale locale) {
        return C(j10, q.h(locale).f(str));
    }

    public int c(long j10) {
        return this.f45785b.E0(j10) <= 0 ? 0 : 1;
    }

    public String g(int i10, Locale locale) {
        return q.h(locale).g(i10);
    }

    public org.joda.time.h l() {
        return t.s(i.c());
    }

    public int n(Locale locale) {
        return q.h(locale).j();
    }

    public int o() {
        return 1;
    }

    public int p() {
        return 0;
    }

    public org.joda.time.h r() {
        return null;
    }

    public boolean u() {
        return false;
    }

    public long x(long j10) {
        if (c(j10) == 0) {
            return this.f45785b.M0(0, 1);
        }
        return Long.MAX_VALUE;
    }

    public long y(long j10) {
        if (c(j10) == 1) {
            return this.f45785b.M0(0, 1);
        }
        return Long.MIN_VALUE;
    }

    public long z(long j10) {
        return y(j10);
    }
}
