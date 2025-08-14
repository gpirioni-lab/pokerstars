package wf;

import android.text.InputFilter;
import java.math.BigDecimal;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import qe.c;
import qe.g;
import we.i1;

public final class h implements a1 {

    /* renamed from: a  reason: collision with root package name */
    private final c f40643a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Function0<String> f40644b;

    public h(c cVar, @NotNull Function0<String> function0) {
        this.f40643a = cVar;
        this.f40644b = function0;
    }

    @NotNull
    public b1 b(@NotNull String str) {
        i1 i1Var = i1.f28685a;
        return i1Var.r(i1Var.p(str, getConfig().getPrefix()), getConfig());
    }

    @NotNull
    public InputFilter[] c() {
        return new InputFilter[]{new InputFilter.LengthFilter(getConfig().getMax())};
    }

    @NotNull
    public u0 getConfig() {
        BigDecimal bigDecimal;
        c cVar = this.f40643a;
        BigDecimal bigDecimal2 = null;
        if (cVar != null) {
            bigDecimal = g0.f40636a.e(cVar.d());
        } else {
            bigDecimal = null;
        }
        c cVar2 = this.f40643a;
        if (cVar2 != null) {
            bigDecimal2 = g0.f40636a.e(cVar2.c());
        }
        return new g(0, 12, this.f40644b.invoke(), bigDecimal, bigDecimal2);
    }
}
