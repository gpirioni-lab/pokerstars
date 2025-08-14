package z0;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.q;
import androidx.camera.core.impl.s;
import androidx.camera.core.impl.t;
import androidx.camera.core.impl.w;
import androidx.camera.core.impl.x;
import androidx.camera.core.s1;
import androidx.camera.core.v1;
import z0.c;

@RequiresApi
public final class e extends a<v1> {
    public e(int i10, @NonNull c.a<v1> aVar) {
        super(i10, aVar);
    }

    private boolean d(@NonNull s1 s1Var) {
        w a10 = x.a(s1Var);
        if ((a10.e() == s.LOCKED_FOCUSED || a10.e() == s.PASSIVE_FOCUSED) && a10.g() == q.CONVERGED && a10.f() == t.CONVERGED) {
            return true;
        }
        return false;
    }

    /* renamed from: c */
    public void b(@NonNull v1 v1Var) {
        if (d(v1Var.G0())) {
            super.b(v1Var);
        } else {
            this.f16349d.a(v1Var);
        }
    }
}
