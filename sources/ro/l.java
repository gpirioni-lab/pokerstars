package ro;

import org.joda.time.d;
import org.joda.time.h;

public class l extends m {

    /* renamed from: d  reason: collision with root package name */
    private final int f46399d;

    /* renamed from: e  reason: collision with root package name */
    private final h f46400e;

    public l(d dVar, h hVar, h hVar2) {
        super(dVar, hVar);
        if (hVar2.n()) {
            int m10 = (int) (hVar2.m() / K());
            this.f46399d = m10;
            if (m10 >= 2) {
                this.f46400e = hVar2;
                return;
            }
            throw new IllegalArgumentException("The effective range must be at least 2");
        }
        throw new IllegalArgumentException("Range duration field must be precise");
    }

    public long C(long j10, int i10) {
        h.h(this, i10, p(), o());
        return j10 + (((long) (i10 - c(j10))) * this.f46401b);
    }

    public int c(long j10) {
        if (j10 >= 0) {
            return (int) ((j10 / K()) % ((long) this.f46399d));
        }
        return (this.f46399d - 1) + ((int) (((j10 + 1) / K()) % ((long) this.f46399d)));
    }

    public int o() {
        return this.f46399d - 1;
    }

    public h r() {
        return this.f46400e;
    }
}
