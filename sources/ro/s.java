package ro;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Locale;
import org.joda.time.c;
import org.joda.time.d;
import org.joda.time.h;
import org.joda.time.u;

public final class s extends c implements Serializable {

    /* renamed from: c  reason: collision with root package name */
    private static HashMap<d, s> f46414c = null;
    private static final long serialVersionUID = -1934618396111902255L;

    /* renamed from: a  reason: collision with root package name */
    private final d f46415a;

    /* renamed from: b  reason: collision with root package name */
    private final h f46416b;

    private s(d dVar, h hVar) {
        if (dVar == null || hVar == null) {
            throw new IllegalArgumentException();
        }
        this.f46415a = dVar;
        this.f46416b = hVar;
    }

    public static synchronized s F(d dVar, h hVar) {
        s sVar;
        synchronized (s.class) {
            HashMap<d, s> hashMap = f46414c;
            sVar = null;
            if (hashMap == null) {
                f46414c = new HashMap<>(7);
            } else {
                s sVar2 = hashMap.get(dVar);
                if (sVar2 == null || sVar2.l() == hVar) {
                    sVar = sVar2;
                }
            }
            if (sVar == null) {
                sVar = new s(dVar, hVar);
                f46414c.put(dVar, sVar);
            }
        }
        return sVar;
    }

    private UnsupportedOperationException G() {
        return new UnsupportedOperationException(this.f46415a + " field is unsupported");
    }

    private Object readResolve() {
        return F(this.f46415a, this.f46416b);
    }

    public long A(long j10) {
        throw G();
    }

    public long B(long j10) {
        throw G();
    }

    public long C(long j10, int i10) {
        throw G();
    }

    public long D(long j10, String str, Locale locale) {
        throw G();
    }

    public long a(long j10, int i10) {
        return l().a(j10, i10);
    }

    public long b(long j10, long j11) {
        return l().c(j10, j11);
    }

    public int c(long j10) {
        throw G();
    }

    public String d(int i10, Locale locale) {
        throw G();
    }

    public String e(long j10, Locale locale) {
        throw G();
    }

    public String f(u uVar, Locale locale) {
        throw G();
    }

    public String g(int i10, Locale locale) {
        throw G();
    }

    public String h(long j10, Locale locale) {
        throw G();
    }

    public String i(u uVar, Locale locale) {
        throw G();
    }

    public int j(long j10, long j11) {
        return l().d(j10, j11);
    }

    public long k(long j10, long j11) {
        return l().g(j10, j11);
    }

    public h l() {
        return this.f46416b;
    }

    public h m() {
        return null;
    }

    public int n(Locale locale) {
        throw G();
    }

    public int o() {
        throw G();
    }

    public int p() {
        throw G();
    }

    public String q() {
        return this.f46415a.G();
    }

    public h r() {
        return null;
    }

    public d s() {
        return this.f46415a;
    }

    public boolean t(long j10) {
        throw G();
    }

    public String toString() {
        return "UnsupportedDateTimeField";
    }

    public boolean u() {
        return false;
    }

    public boolean v() {
        return false;
    }

    public long w(long j10) {
        throw G();
    }

    public long x(long j10) {
        throw G();
    }

    public long y(long j10) {
        throw G();
    }

    public long z(long j10) {
        throw G();
    }
}
