package ro;

import java.util.Locale;
import org.joda.time.c;
import org.joda.time.d;
import org.joda.time.h;
import org.joda.time.j;
import org.joda.time.u;

public abstract class b extends c {

    /* renamed from: a  reason: collision with root package name */
    private final d f46380a;

    protected b(d dVar) {
        if (dVar != null) {
            this.f46380a = dVar;
            return;
        }
        throw new IllegalArgumentException("The type must not be null");
    }

    public long A(long j10) {
        long y10 = y(j10);
        long x10 = x(j10);
        long j11 = j10 - y10;
        long j12 = x10 - j10;
        if (j11 < j12) {
            return y10;
        }
        if (j12 >= j11 && (c(x10) & 1) != 0) {
            return y10;
        }
        return x10;
    }

    public long B(long j10) {
        long y10 = y(j10);
        long x10 = x(j10);
        if (j10 - y10 <= x10 - j10) {
            return y10;
        }
        return x10;
    }

    public abstract long C(long j10, int i10);

    public long D(long j10, String str, Locale locale) {
        return C(j10, F(str, locale));
    }

    /* access modifiers changed from: protected */
    public int F(String str, Locale locale) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            throw new j(s(), str);
        }
    }

    public String G(u uVar, int i10, Locale locale) {
        return d(i10, locale);
    }

    public String H(u uVar, int i10, Locale locale) {
        return g(i10, locale);
    }

    public int I(long j10) {
        return o();
    }

    public long a(long j10, int i10) {
        return l().a(j10, i10);
    }

    public long b(long j10, long j11) {
        return l().c(j10, j11);
    }

    public abstract int c(long j10);

    public String d(int i10, Locale locale) {
        return g(i10, locale);
    }

    public String e(long j10, Locale locale) {
        return d(c(j10), locale);
    }

    public final String f(u uVar, Locale locale) {
        return G(uVar, uVar.k(s()), locale);
    }

    public String g(int i10, Locale locale) {
        return Integer.toString(i10);
    }

    public String h(long j10, Locale locale) {
        return g(c(j10), locale);
    }

    public final String i(u uVar, Locale locale) {
        return H(uVar, uVar.k(s()), locale);
    }

    public int j(long j10, long j11) {
        return l().d(j10, j11);
    }

    public long k(long j10, long j11) {
        return l().g(j10, j11);
    }

    public abstract h l();

    public h m() {
        return null;
    }

    public int n(Locale locale) {
        int o10 = o();
        if (o10 >= 0) {
            if (o10 < 10) {
                return 1;
            }
            if (o10 < 100) {
                return 2;
            }
            if (o10 < 1000) {
                return 3;
            }
        }
        return Integer.toString(o10).length();
    }

    public abstract int o();

    public final String q() {
        return this.f46380a.G();
    }

    public final d s() {
        return this.f46380a;
    }

    public boolean t(long j10) {
        return false;
    }

    public String toString() {
        return "DateTimeField[" + q() + ']';
    }

    public final boolean v() {
        return true;
    }

    public long w(long j10) {
        return j10 - y(j10);
    }

    public long x(long j10) {
        long y10 = y(j10);
        if (y10 != j10) {
            return a(y10, 1);
        }
        return j10;
    }

    public abstract long y(long j10);

    public long z(long j10) {
        long y10 = y(j10);
        long x10 = x(j10);
        if (x10 - j10 <= j10 - y10) {
            return x10;
        }
        return y10;
    }
}
