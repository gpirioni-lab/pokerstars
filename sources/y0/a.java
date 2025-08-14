package y0;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.q0;
import androidx.camera.core.v1;
import x0.c;

@RequiresApi
public class a {
    public boolean a() {
        c cVar = (c) x0.a.a(c.class);
        if (cVar == null || cVar.d(q0.f2356h)) {
            return true;
        }
        return false;
    }

    public boolean b(@NonNull v1 v1Var) {
        return a() && v1Var.getFormat() == 256;
    }
}
