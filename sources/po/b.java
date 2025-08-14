package po;

import java.io.Serializable;
import org.joda.time.a;
import org.joda.time.c;
import org.joda.time.d;
import org.joda.time.h;
import org.joda.time.i;
import org.joda.time.u;
import org.joda.time.v;
import ro.s;
import ro.t;

public abstract class b extends a implements Serializable {
    private static final long serialVersionUID = -7310865996721419676L;

    protected b() {
    }

    public c A() {
        return s.F(d.O(), B());
    }

    public h B() {
        return t.s(i.j());
    }

    public c C() {
        return s.F(d.P(), E());
    }

    public c D() {
        return s.F(d.Q(), E());
    }

    public h E() {
        return t.s(i.k());
    }

    public long F(u uVar, long j10) {
        int size = uVar.size();
        for (int i10 = 0; i10 < size; i10++) {
            j10 = uVar.b(i10).F(this).C(j10, uVar.getValue(i10));
        }
        return j10;
    }

    public c G() {
        return s.F(d.R(), H());
    }

    public h H() {
        return t.s(i.l());
    }

    public c I() {
        return s.F(d.S(), K());
    }

    public c J() {
        return s.F(d.T(), K());
    }

    public h K() {
        return t.s(i.m());
    }

    public c N() {
        return s.F(d.U(), Q());
    }

    public c O() {
        return s.F(d.V(), Q());
    }

    public c P() {
        return s.F(d.W(), Q());
    }

    public h Q() {
        return t.s(i.n());
    }

    public long a(v vVar, long j10, int i10) {
        if (!(i10 == 0 || vVar == null)) {
            int size = vVar.size();
            for (int i11 = 0; i11 < size; i11++) {
                long value = (long) vVar.getValue(i11);
                if (value != 0) {
                    j10 = vVar.b(i11).d(this).c(j10, value * ((long) i10));
                }
            }
        }
        return j10;
    }

    public h b() {
        return t.s(i.a());
    }

    public c c() {
        return s.F(d.x(), b());
    }

    public c d() {
        return s.F(d.y(), t());
    }

    public c e() {
        return s.F(d.z(), t());
    }

    public c f() {
        return s.F(d.A(), i());
    }

    public c g() {
        return s.F(d.B(), i());
    }

    public c h() {
        return s.F(d.C(), i());
    }

    public h i() {
        return t.s(i.b());
    }

    public c j() {
        return s.F(d.D(), k());
    }

    public h k() {
        return t.s(i.c());
    }

    public int[] l(v vVar, long j10) {
        int size = vVar.size();
        int[] iArr = new int[size];
        long j11 = 0;
        if (j10 != 0) {
            for (int i10 = 0; i10 < size; i10++) {
                h d10 = vVar.b(i10).d(this);
                if (d10.n()) {
                    int d11 = d10.d(j10, j11);
                    j11 = d10.a(j11, d11);
                    iArr[i10] = d11;
                }
            }
        }
        return iArr;
    }

    public long m(int i10, int i11, int i12, int i13) throws IllegalArgumentException {
        return v().C(f().C(A().C(N().C(0, i10), i11), i12), i13);
    }

    public long n(int i10, int i11, int i12, int i13, int i14, int i15, int i16) throws IllegalArgumentException {
        return w().C(D().C(y().C(r().C(f().C(A().C(N().C(0, i10), i11), i12), i13), i14), i15), i16);
    }

    public c p() {
        return s.F(d.H(), q());
    }

    public h q() {
        return t.s(i.f());
    }

    public c r() {
        return s.F(d.I(), t());
    }

    public c s() {
        return s.F(d.J(), t());
    }

    public h t() {
        return t.s(i.g());
    }

    public h u() {
        return t.s(i.h());
    }

    public c v() {
        return s.F(d.K(), u());
    }

    public c w() {
        return s.F(d.L(), u());
    }

    public c x() {
        return s.F(d.M(), z());
    }

    public c y() {
        return s.F(d.N(), z());
    }

    public h z() {
        return t.s(i.i());
    }
}
