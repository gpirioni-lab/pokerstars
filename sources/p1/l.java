package p1;

import java.util.HashSet;
import p1.e;
import q1.b;

public class l extends j {
    private int N0 = 0;
    private int O0 = 0;
    private int P0 = 0;
    private int Q0 = 0;
    private int R0 = 0;
    private int S0 = 0;
    private int T0 = 0;
    private int U0 = 0;
    private boolean V0 = false;
    private int W0 = 0;
    private int X0 = 0;
    protected b.a Y0 = new b.a();
    b.C0191b Z0 = null;

    public int A1() {
        return this.U0;
    }

    public int B1() {
        return this.N0;
    }

    public void C1(int i10, int i11, int i12, int i13) {
    }

    /* access modifiers changed from: protected */
    public void D1(e eVar, e.b bVar, int i10, e.b bVar2, int i11) {
        while (this.Z0 == null && K() != null) {
            this.Z0 = ((f) K()).J1();
        }
        b.a aVar = this.Y0;
        aVar.f13782a = bVar;
        aVar.f13783b = bVar2;
        aVar.f13784c = i10;
        aVar.f13785d = i11;
        this.Z0.b(eVar, aVar);
        eVar.k1(this.Y0.f13786e);
        eVar.L0(this.Y0.f13787f);
        eVar.K0(this.Y0.f13789h);
        eVar.A0(this.Y0.f13788g);
    }

    /* access modifiers changed from: protected */
    public boolean E1() {
        b.C0191b bVar;
        e eVar = this.f13395a0;
        if (eVar != null) {
            bVar = ((f) eVar).J1();
        } else {
            bVar = null;
        }
        if (bVar == null) {
            return false;
        }
        int i10 = 0;
        while (true) {
            boolean z10 = true;
            if (i10 >= this.M0) {
                return true;
            }
            e eVar2 = this.L0[i10];
            if (eVar2 != null && !(eVar2 instanceof h)) {
                e.b u10 = eVar2.u(0);
                e.b u11 = eVar2.u(1);
                e.b bVar2 = e.b.MATCH_CONSTRAINT;
                if (u10 != bVar2 || eVar2.f13438w == 1 || u11 != bVar2 || eVar2.f13440x == 1) {
                    z10 = false;
                }
                if (!z10) {
                    if (u10 == bVar2) {
                        u10 = e.b.WRAP_CONTENT;
                    }
                    if (u11 == bVar2) {
                        u11 = e.b.WRAP_CONTENT;
                    }
                    b.a aVar = this.Y0;
                    aVar.f13782a = u10;
                    aVar.f13783b = u11;
                    aVar.f13784c = eVar2.W();
                    this.Y0.f13785d = eVar2.x();
                    bVar.b(eVar2, this.Y0);
                    eVar2.k1(this.Y0.f13786e);
                    eVar2.L0(this.Y0.f13787f);
                    eVar2.A0(this.Y0.f13788g);
                }
            }
            i10++;
        }
    }

    public boolean F1() {
        return this.V0;
    }

    /* access modifiers changed from: protected */
    public void G1(boolean z10) {
        this.V0 = z10;
    }

    public void H1(int i10, int i11) {
        this.W0 = i10;
        this.X0 = i11;
    }

    public void I1(int i10) {
        this.P0 = i10;
        this.N0 = i10;
        this.Q0 = i10;
        this.O0 = i10;
        this.R0 = i10;
        this.S0 = i10;
    }

    public void J1(int i10) {
        this.O0 = i10;
    }

    public void K1(int i10) {
        this.S0 = i10;
    }

    public void L1(int i10) {
        this.P0 = i10;
        this.T0 = i10;
    }

    public void M1(int i10) {
        this.Q0 = i10;
        this.U0 = i10;
    }

    public void N1(int i10) {
        this.R0 = i10;
        this.T0 = i10;
        this.U0 = i10;
    }

    public void O1(int i10) {
        this.N0 = i10;
    }

    public void b(f fVar) {
        u1();
    }

    public void t1(boolean z10) {
        int i10 = this.R0;
        if (i10 <= 0 && this.S0 <= 0) {
            return;
        }
        if (z10) {
            this.T0 = this.S0;
            this.U0 = i10;
            return;
        }
        this.T0 = i10;
        this.U0 = this.S0;
    }

    public void u1() {
        for (int i10 = 0; i10 < this.M0; i10++) {
            e eVar = this.L0[i10];
            if (eVar != null) {
                eVar.U0(true);
            }
        }
    }

    public boolean v1(HashSet<e> hashSet) {
        for (int i10 = 0; i10 < this.M0; i10++) {
            if (hashSet.contains(this.L0[i10])) {
                return true;
            }
        }
        return false;
    }

    public int w1() {
        return this.X0;
    }

    public int x1() {
        return this.W0;
    }

    public int y1() {
        return this.O0;
    }

    public int z1() {
        return this.T0;
    }
}
