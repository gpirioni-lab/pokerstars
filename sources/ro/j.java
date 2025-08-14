package ro;

import java.io.Serializable;
import org.joda.time.h;
import org.joda.time.i;

public final class j extends h implements Serializable {

    /* renamed from: a  reason: collision with root package name */
    public static final h f46395a = new j();
    private static final long serialVersionUID = 2656707858124633367L;

    private j() {
    }

    private Object readResolve() {
        return f46395a;
    }

    public long a(long j10, int i10) {
        return h.c(j10, (long) i10);
    }

    public long c(long j10, long j11) {
        return h.c(j10, j11);
    }

    public int d(long j10, long j11) {
        return h.g(h.f(j10, j11));
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof j) || m() != ((j) obj).m()) {
            return false;
        }
        return true;
    }

    public long g(long j10, long j11) {
        return h.f(j10, j11);
    }

    public int hashCode() {
        return (int) m();
    }

    public i l() {
        return i.h();
    }

    public final long m() {
        return 1;
    }

    public final boolean n() {
        return true;
    }

    public boolean o() {
        return true;
    }

    /* renamed from: r */
    public int compareTo(h hVar) {
        int i10 = (m() > hVar.m() ? 1 : (m() == hVar.m() ? 0 : -1));
        if (i10 == 0) {
            return 0;
        }
        if (i10 < 0) {
            return -1;
        }
        return 1;
    }

    public String toString() {
        return "DurationField[millis]";
    }
}
