package oo;

import java.io.Serializable;
import org.joda.time.e;
import org.joda.time.g;
import org.joda.time.p;
import org.joda.time.s;
import org.joda.time.v;
import po.u;

public abstract class i extends e implements Serializable {

    /* renamed from: c  reason: collision with root package name */
    private static final v f44652c = new a();
    private static final long serialVersionUID = -2110953284060001145L;

    /* renamed from: a  reason: collision with root package name */
    private final p f44653a;

    /* renamed from: b  reason: collision with root package name */
    private final int[] f44654b;

    static class a extends e {
        a() {
        }

        public p c() {
            return p.k();
        }

        public int getValue(int i10) {
            return 0;
        }
    }

    protected i(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, p pVar) {
        this.f44653a = g(pVar);
        this.f44654b = h(i10, i11, i12, i13, i14, i15, i16, i17);
    }

    private void f(org.joda.time.i iVar, int[] iArr, int i10) {
        int e10 = e(iVar);
        if (e10 != -1) {
            iArr[e10] = i10;
        } else if (i10 != 0) {
            throw new IllegalArgumentException("Period does not support field '" + iVar.e() + "'");
        }
    }

    private int[] h(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        int[] iArr = new int[size()];
        f(org.joda.time.i.n(), iArr, i10);
        f(org.joda.time.i.j(), iArr, i11);
        f(org.joda.time.i.l(), iArr, i12);
        f(org.joda.time.i.b(), iArr, i13);
        f(org.joda.time.i.g(), iArr, i14);
        f(org.joda.time.i.i(), iArr, i15);
        f(org.joda.time.i.k(), iArr, i16);
        f(org.joda.time.i.h(), iArr, i17);
        return iArr;
    }

    public p c() {
        return this.f44653a;
    }

    /* access modifiers changed from: protected */
    public p g(p pVar) {
        return e.h(pVar);
    }

    public int getValue(int i10) {
        return this.f44654b[i10];
    }

    public g i(s sVar) {
        long g10 = e.g(sVar);
        return new g(g10, e.f(sVar).a(this, g10, 1));
    }

    protected i(long j10) {
        this.f44653a = p.j();
        int[] l10 = u.X().l(f44652c, j10);
        int[] iArr = new int[8];
        this.f44654b = iArr;
        System.arraycopy(l10, 0, iArr, 4, 4);
    }

    protected i(long j10, p pVar, org.joda.time.a aVar) {
        p g10 = g(pVar);
        org.joda.time.a c10 = e.c(aVar);
        this.f44653a = g10;
        this.f44654b = c10.l(this, j10);
    }

    protected i(int[] iArr, p pVar) {
        this.f44653a = pVar;
        this.f44654b = iArr;
    }
}
