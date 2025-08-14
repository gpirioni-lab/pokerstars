package wf;

import android.text.InputFilter;
import com.pokerstars.mf.j4;
import java.math.BigDecimal;
import org.jetbrains.annotations.NotNull;
import qe.g;
import we.i1;

public final class l implements a1 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final g f40658a;

    public l(@NotNull m mVar) {
        this.f40658a = j4.f31247a.k0(mVar.name());
    }

    @NotNull
    /* renamed from: a */
    public g getConfig() {
        return this.f40658a;
    }

    @NotNull
    public b1 b(@NotNull String str) {
        i1 i1Var = i1.f28685a;
        String p10 = i1Var.p(str, getConfig().getPrefix());
        BigDecimal k10 = p.k(p10);
        if (k10 == null) {
            return b1.Empty;
        }
        if (k10.compareTo(getConfig().b()) < 0) {
            return b1.Min;
        }
        if (k10.compareTo(getConfig().a()) > 0) {
            return b1.Max;
        }
        return i1Var.r(p10, getConfig());
    }

    @NotNull
    public InputFilter[] c() {
        return new InputFilter[]{new InputFilter.LengthFilter(getConfig().getMax())};
    }
}
