package ro;

import org.joda.time.a;
import org.joda.time.c;
import org.joda.time.d;
import org.joda.time.j;

public final class q extends f {
    private static final long serialVersionUID = -8869148464118507846L;

    /* renamed from: d  reason: collision with root package name */
    private final a f46408d;

    /* renamed from: e  reason: collision with root package name */
    private final int f46409e;

    /* renamed from: f  reason: collision with root package name */
    private transient int f46410f;

    public q(a aVar, c cVar) {
        this(aVar, cVar, 0);
    }

    private Object readResolve() {
        return s().F(this.f46408d);
    }

    public long C(long j10, int i10) {
        h.h(this, i10, this.f46410f, o());
        int i11 = this.f46409e;
        if (i10 <= i11) {
            if (i10 != i11) {
                i10++;
            } else {
                throw new j(d.U(), Integer.valueOf(i10), (Number) null, (Number) null);
            }
        }
        return super.C(j10, i10);
    }

    public int c(long j10) {
        int c10 = super.c(j10);
        if (c10 <= this.f46409e) {
            return c10 - 1;
        }
        return c10;
    }

    public int p() {
        return this.f46410f;
    }

    public q(a aVar, c cVar, int i10) {
        super(cVar);
        this.f46408d = aVar;
        int p10 = super.p();
        if (p10 < i10) {
            this.f46410f = p10 - 1;
        } else if (p10 == i10) {
            this.f46410f = i10 + 1;
        } else {
            this.f46410f = p10;
        }
        this.f46409e = i10;
    }
}
