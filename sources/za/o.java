package za;

import gb.z3;
import s9.f0;
import sa.j0;
import za.d0;

public class o extends g0 {

    /* renamed from: t  reason: collision with root package name */
    private long f29002t;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public o(j0 j0Var, String str, String str2, String str3, String str4, String str5, String str6, String str7, f0 f0Var, long j10) {
        super(j0Var, str, str2, str3, str4, str5, str6, f0Var);
        this.f29002t = j10;
        this.f28986f = str7;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S(Long l10) {
        long longValue = l10.longValue();
        this.f28945q = longValue;
        d0.b bVar = this.f28944p;
        if (bVar != null) {
            bVar.b(longValue, this.f29002t, false);
        }
    }

    /* access modifiers changed from: protected */
    public void f(String str, f0 f0Var, z3.b bVar) {
        this.f28981a.f28012c.n3(this.f28986f, z3.b.QUEUED);
        this.f28981a.f28012c.L1(this.f28986f).g(new n(this)).c();
    }

    /* access modifiers changed from: protected */
    public boolean h() {
        return false;
    }
}
