package ro;

import org.joda.time.a;
import org.joda.time.c;

public final class r extends f {
    private static final long serialVersionUID = -5875876968979L;

    /* renamed from: d  reason: collision with root package name */
    private final a f46411d;

    /* renamed from: e  reason: collision with root package name */
    private final int f46412e;

    /* renamed from: f  reason: collision with root package name */
    private transient int f46413f;

    public r(a aVar, c cVar) {
        this(aVar, cVar, 0);
    }

    private Object readResolve() {
        return s().F(this.f46411d);
    }

    public long C(long j10, int i10) {
        h.h(this, i10, this.f46413f, o());
        if (i10 <= this.f46412e) {
            i10--;
        }
        return super.C(j10, i10);
    }

    public int c(long j10) {
        int c10 = super.c(j10);
        if (c10 < this.f46412e) {
            return c10 + 1;
        }
        return c10;
    }

    public int p() {
        return this.f46413f;
    }

    public r(a aVar, c cVar, int i10) {
        super(cVar);
        this.f46411d = aVar;
        int p10 = super.p();
        if (p10 < i10) {
            this.f46413f = p10 + 1;
        } else if (p10 == i10 + 1) {
            this.f46413f = i10;
        } else {
            this.f46413f = p10;
        }
        this.f46412e = i10;
    }
}
