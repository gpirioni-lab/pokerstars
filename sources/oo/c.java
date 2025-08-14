package oo;

import java.util.Date;
import org.joda.convert.ToString;
import org.joda.time.b;
import org.joda.time.e;
import org.joda.time.f;
import org.joda.time.format.j;
import org.joda.time.l;
import org.joda.time.n;
import org.joda.time.s;
import ro.h;

public abstract class c implements s {
    protected c() {
    }

    /* renamed from: a */
    public int compareTo(s sVar) {
        int i10;
        if (this == sVar || getMillis() == sVar.getMillis()) {
            return 0;
        }
        if (i10 < 0) {
            return -1;
        }
        return 1;
    }

    public f c() {
        return getChronology().o();
    }

    public b e() {
        return new b(getMillis(), c());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        if (getMillis() != sVar.getMillis() || !h.a(getChronology(), sVar.getChronology())) {
            return false;
        }
        return true;
    }

    public boolean f(s sVar) {
        return n(e.g(sVar));
    }

    public int hashCode() {
        return ((int) (getMillis() ^ (getMillis() >>> 32))) + getChronology().hashCode();
    }

    public boolean l(long j10) {
        return getMillis() > j10;
    }

    public boolean m(s sVar) {
        return l(e.g(sVar));
    }

    public boolean n(long j10) {
        return getMillis() < j10;
    }

    public Date o() {
        return new Date(getMillis());
    }

    public b p(f fVar) {
        return new b(getMillis(), e.c(getChronology()).M(fVar));
    }

    public n q() {
        return new n(getMillis(), c());
    }

    public String r(org.joda.time.format.b bVar) {
        if (bVar == null) {
            return toString();
        }
        return bVar.f(this);
    }

    public l toInstant() {
        return new l(getMillis());
    }

    @ToString
    public String toString() {
        return j.b().f(this);
    }
}
