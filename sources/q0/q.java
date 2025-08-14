package q0;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import n0.f0;
import p0.c;
import p0.g;
import p0.l;
import p0.y;

@RequiresApi
public class q {
    public int a(@NonNull String str, @NonNull f0 f0Var) {
        y yVar = (y) l.a(y.class);
        if (yVar != null) {
            return yVar.b();
        }
        c cVar = (c) g.a(str, f0Var).b(c.class);
        if (cVar != null) {
            return cVar.b();
        }
        return 3;
    }
}
