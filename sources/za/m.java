package za;

import gb.z3;
import s9.f0;
import sa.j0;
import za.d0;

public class m extends y {

    /* renamed from: u  reason: collision with root package name */
    private long f28993u;

    public m(j0 j0Var, String str, String str2, String str3, String str4, String str5, String str6, f0 f0Var, String str7, String str8, long j10) {
        super(j0Var, str, str2, str3, str4, str5, str6, f0Var, str7);
        this.f28993u = j10;
        this.f28986f = str8;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S(Long l10) {
        long longValue = l10.longValue();
        this.f28945q = longValue;
        d0.b bVar = this.f28944p;
        if (bVar != null) {
            bVar.b(longValue, this.f28993u, false);
        }
    }

    /* access modifiers changed from: protected */
    public void f(String str, f0 f0Var, z3.b bVar) {
        this.f28981a.f28012c.n3(this.f28986f, z3.b.QUEUED);
        this.f28981a.f28012c.L1(this.f28986f).g(new l(this)).c();
    }

    /* access modifiers changed from: protected */
    public boolean h() {
        return false;
    }
}
