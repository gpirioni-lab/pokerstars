package za;

import androidx.annotation.NonNull;
import gb.v3;
import gb.z3;
import lb.n;
import s9.f0;
import s9.m;
import sa.j0;

public class e0 extends k0 {

    /* renamed from: h  reason: collision with root package name */
    private String f28956h;

    /* renamed from: i  reason: collision with root package name */
    private String f28957i;

    public e0(v3 v3Var, f0 f0Var, j0 j0Var) {
        super(j0Var, v3Var.j(), v3Var.j(), f0Var);
        this.f28982b = v3Var.j();
        this.f28983c = v3Var.j();
        this.f28984d = f0Var;
        this.f28956h = v3Var.k();
        this.f28957i = v3Var.f();
    }

    /* access modifiers changed from: protected */
    @NonNull
    public z3 j(String str, f0 f0Var, z3.b bVar) {
        return new z3(this.f28985e, f0Var.a(), System.currentTimeMillis(), str, this.f28986f, z3.c.CONSUMER_FORM, bVar, m.NONE);
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: w */
    public n i(j0 j0Var, String str, String str2, String str3, String str4, String str5) {
        return new n(j0Var, str, str2, str3, str4, str5, this.f28957i, this.f28956h);
    }
}
