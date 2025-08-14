package org.joda.time;

import oo.i;
import po.u;
import ro.h;

public final class o extends i {

    /* renamed from: d  reason: collision with root package name */
    public static final o f45463d = new o();
    private static final long serialVersionUID = 741052353876488155L;

    public o() {
        super(0, (p) null, (a) null);
    }

    public int j() {
        return c().c(this, p.f45468h);
    }

    public int k() {
        return c().c(this, p.f45469i);
    }

    public int l() {
        return c().c(this, p.f45472l);
    }

    public int m() {
        return c().c(this, p.f45470j);
    }

    public int n() {
        return c().c(this, p.f45466f);
    }

    public int o() {
        return c().c(this, p.f45471k);
    }

    public int p() {
        return c().c(this, p.f45467g);
    }

    public int q() {
        return c().c(this, p.f45465e);
    }

    public o r(p pVar) {
        p h10 = e.h(pVar);
        o oVar = new o(((long) l()) + (((long) o()) * 1000) + (((long) m()) * 60000) + (((long) k()) * 3600000) + (((long) j()) * 86400000) + (((long) p()) * 604800000), h10, u.X());
        int q10 = q();
        int n10 = n();
        if (!(q10 == 0 && n10 == 0)) {
            long j10 = (((long) q10) * 12) + ((long) n10);
            if (h10.f(i.f45434e)) {
                int g10 = h.g(j10 / 12);
                oVar = oVar.t(g10);
                j10 -= ((long) g10) * 12;
            }
            if (h10.f(i.f45435f)) {
                int g11 = h.g(j10);
                j10 -= (long) g11;
                oVar = oVar.s(g11);
            }
            if (j10 != 0) {
                throw new UnsupportedOperationException("Unable to normalize as PeriodType is missing either years or months but period has a month/year amount: " + toString());
            }
        }
        return oVar;
    }

    public o s(int i10) {
        int[] d10 = d();
        c().h(this, p.f45466f, d10, i10);
        return new o(d10, c());
    }

    public o t(int i10) {
        int[] d10 = d();
        c().h(this, p.f45465e, d10, i10);
        return new o(d10, c());
    }

    public o(int i10, int i11, int i12, int i13) {
        super(0, 0, 0, 0, i10, i11, i12, i13, p.j());
    }

    public o(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        super(i10, i11, i12, i13, i14, i15, i16, i17, p.j());
    }

    public o(long j10) {
        super(j10);
    }

    public o(long j10, p pVar, a aVar) {
        super(j10, pVar, aVar);
    }

    private o(int[] iArr, p pVar) {
        super(iArr, pVar);
    }
}
