package pl;

import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function1;
import ml.h;
import nm.c;
import nm.f;
import org.jetbrains.annotations.NotNull;

public interface h0 extends m {

    public static final class a {
        public static <R, D> R a(@NotNull h0 h0Var, @NotNull o<R, D> oVar, D d10) {
            return oVar.l(h0Var, d10);
        }

        public static m b(@NotNull h0 h0Var) {
            return null;
        }
    }

    @NotNull
    q0 A(@NotNull c cVar);

    <T> T C0(@NotNull g0<T> g0Var);

    boolean Q(@NotNull h0 h0Var);

    @NotNull
    h l();

    @NotNull
    Collection<c> p(@NotNull c cVar, @NotNull Function1<? super f, Boolean> function1);

    @NotNull
    List<h0> x0();
}
