package wf;

import com.pokerstars.mf.z2;
import org.jetbrains.annotations.NotNull;

public class f extends g {
    @NotNull
    public y0 a(@NotNull d1 d1Var, @NotNull b1 b1Var) {
        if (b1Var == b1.Invalid) {
            return new y0(false, z2.r("TXTMOB_Invalid_date_format", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
        }
        return super.a(d1Var, b1Var);
    }
}
