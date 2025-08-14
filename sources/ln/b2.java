package ln;

public class b2 extends g2 implements a0 {

    /* renamed from: c  reason: collision with root package name */
    private final boolean f43723c = Q0();

    public b2(y1 y1Var) {
        super(true);
        m0(y1Var);
    }

    private final boolean Q0() {
        v vVar;
        g2 w10;
        v vVar2;
        u i02 = i0();
        if (i02 instanceof v) {
            vVar = (v) i02;
        } else {
            vVar = null;
        }
        if (!(vVar == null || (w10 = vVar.w()) == null)) {
            while (!w10.d0()) {
                u i03 = w10.i0();
                if (i03 instanceof v) {
                    vVar2 = (v) i03;
                } else {
                    vVar2 = null;
                }
                if (vVar2 != null) {
                    w10 = vVar2.w();
                    if (w10 == null) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public boolean d0() {
        return this.f43723c;
    }

    public boolean e0() {
        return true;
    }
}
