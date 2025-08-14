package jf;

import com.google.gson.JsonObject;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.k1;
import com.pokerstars.mf.o8;
import com.pokerstars.mf.w2;
import com.pokerstars.mf.y6;
import hf.i;
import hf.u0;
import jf.a;
import we.h;

public final class s0 extends a {

    /* renamed from: c  reason: collision with root package name */
    private w2 f38991c;

    public static final class a extends w2 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ s0 f38992a;

        a(s0 s0Var) {
            this.f38992a = s0Var;
        }

        public void g(boolean z10) {
            w2 K = this.f38992a.K();
            if (K != null) {
                K.b();
            }
            this.f38992a.L((w2) null);
            if (k1.CAN_CREATE_ACCOUNT.off()) {
                h.n();
                this.f38992a.finish();
                return;
            }
            l.f38944o.a().z0(new r0(this.f38992a.l()), true);
        }
    }

    public s0(a.C0674a aVar) {
        super(aVar);
    }

    public boolean D() {
        if (o8.v()) {
            this.f38991c = new a(this);
            return true;
        } else if (k1.CAN_CREATE_ACCOUNT.off()) {
            h.n();
            finish();
            return true;
        } else {
            l.f38944o.a().z0(new r0(l()), false);
            return true;
        }
    }

    public final w2 K() {
        return this.f38991c;
    }

    public final void L(w2 w2Var) {
        this.f38991c = w2Var;
    }

    public void j() {
        JsonObject J = u0.J("sn.native.signup.provinces", y6.b.DIALOG);
        J.addProperty("with_user_ids", Boolean.FALSE);
        i.j().g(g3.r(), J);
    }
}
