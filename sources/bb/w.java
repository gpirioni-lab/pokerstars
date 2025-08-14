package bb;

import android.text.TextUtils;
import gb.o3;
import ib.b;
import sa.j0;
import u7.c;

public class w extends e {

    /* renamed from: c  reason: collision with root package name */
    private final j0 f20575c;

    public w(j0 j0Var) {
        this.f20575c = j0Var;
    }

    private void d(String str) {
        c.f17176a.a("GetAgentUserTask", str);
        this.f20575c.f28010a.i(this.f20451a).R(true);
        this.f20445b.a();
    }

    public void execute() {
        if (this.f20575c.f28010a.i(this.f20451a).t()) {
            this.f20445b.a();
            return;
        }
        c.f17176a.i("GetAgentUserTask", "Running get updated user task...");
        o3 u10 = this.f20575c.f28014e.u();
        if (u10 == null || !u10.v()) {
            d("No active conversation");
            return;
        }
        String a10 = u10.a();
        if (TextUtils.isEmpty(a10)) {
            d("No assigned agent for current conversation");
            return;
        }
        new b(this.f20575c, u10.q(), a10, u10.g(), false).execute();
        d("Bringing assigned agent details...");
    }
}
