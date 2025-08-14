package hf;

import androidx.fragment.app.Fragment;
import com.google.gson.JsonObject;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.w1;
import ie.d;
import org.jetbrains.annotations.NotNull;
import we.j;
import we.p1;

public final class v0 extends a {
    public v0(@NotNull JsonObject jsonObject) {
        super(jsonObject);
    }

    public void a(Fragment fragment) {
        boolean z10;
        String a10;
        d dVar;
        Fragment r10 = g3.r();
        String z11 = w1.z(b(), "d");
        if (z11 != null) {
            if (!p1.u(z11) || !(r10 instanceof d)) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (j.f(z10) && (a10 = d.P.a(z11)) != null && j.f(p1.u(a10)) && (dVar = (d) r10) != null) {
                dVar.J0(z11, a10, this.f38569b);
            }
        }
    }
}
