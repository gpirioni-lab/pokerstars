package oo;

import java.io.Serializable;
import org.joda.time.e;
import org.joda.time.s;
import ro.h;

public abstract class g extends b implements Serializable {
    private static final long serialVersionUID = 2581698638990L;

    /* renamed from: a  reason: collision with root package name */
    private volatile long f44651a;

    protected g(long j10) {
        this.f44651a = j10;
    }

    public long getMillis() {
        return this.f44651a;
    }

    protected g(long j10, long j11) {
        this.f44651a = h.f(j11, j10);
    }

    protected g(s sVar, s sVar2) {
        if (sVar == sVar2) {
            this.f44651a = 0;
            return;
        }
        this.f44651a = h.f(e.g(sVar2), e.g(sVar));
    }
}
