package ro;

import java.io.Serializable;
import org.joda.time.h;
import org.joda.time.i;

public abstract class c extends h implements Serializable {
    private static final long serialVersionUID = -2554245107589433218L;

    /* renamed from: a  reason: collision with root package name */
    private final i f46381a;

    protected c(i iVar) {
        if (iVar != null) {
            this.f46381a = iVar;
            return;
        }
        throw new IllegalArgumentException("The type must not be null");
    }

    public int d(long j10, long j11) {
        return h.g(g(j10, j11));
    }

    public final i l() {
        return this.f46381a;
    }

    public final boolean o() {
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

    public final String s() {
        return this.f46381a.e();
    }

    public String toString() {
        return "DurationField[" + s() + ']';
    }
}
