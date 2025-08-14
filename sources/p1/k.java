package p1;

import m1.d;
import p1.e;

public class k {

    /* renamed from: a  reason: collision with root package name */
    static boolean[] f13508a = new boolean[3];

    static void a(f fVar, d dVar, e eVar) {
        eVar.f13432t = -1;
        eVar.f13434u = -1;
        e.b bVar = fVar.Z[0];
        e.b bVar2 = e.b.WRAP_CONTENT;
        if (bVar != bVar2 && eVar.Z[0] == e.b.MATCH_PARENT) {
            int i10 = eVar.O.f13390g;
            int W = fVar.W() - eVar.Q.f13390g;
            d dVar2 = eVar.O;
            dVar2.f13392i = dVar.q(dVar2);
            d dVar3 = eVar.Q;
            dVar3.f13392i = dVar.q(dVar3);
            dVar.f(eVar.O.f13392i, i10);
            dVar.f(eVar.Q.f13392i, W);
            eVar.f13432t = 2;
            eVar.O0(i10, W);
        }
        if (fVar.Z[1] != bVar2 && eVar.Z[1] == e.b.MATCH_PARENT) {
            int i11 = eVar.P.f13390g;
            int x10 = fVar.x() - eVar.R.f13390g;
            d dVar4 = eVar.P;
            dVar4.f13392i = dVar.q(dVar4);
            d dVar5 = eVar.R;
            dVar5.f13392i = dVar.q(dVar5);
            dVar.f(eVar.P.f13392i, i11);
            dVar.f(eVar.R.f13392i, x10);
            if (eVar.f13417l0 > 0 || eVar.V() == 8) {
                d dVar6 = eVar.S;
                dVar6.f13392i = dVar.q(dVar6);
                dVar.f(eVar.S.f13392i, eVar.f13417l0 + i11);
            }
            eVar.f13434u = 2;
            eVar.f1(i11, x10);
        }
    }

    public static final boolean b(int i10, int i11) {
        return (i10 & i11) == i11;
    }
}
