package ln;

import kotlin.coroutines.d;
import org.jetbrains.annotations.NotNull;
import qn.j;

public final class r {
    public static final void a(@NotNull o<?> oVar, @NotNull e1 e1Var) {
        oVar.e(new f1(e1Var));
    }

    @NotNull
    public static final <T> p<T> b(@NotNull d<? super T> dVar) {
        if (!(dVar instanceof j)) {
            return new p<>(dVar, 1);
        }
        p<T> n10 = ((j) dVar).n();
        if (n10 != null) {
            if (!n10.L()) {
                n10 = null;
            }
            if (n10 != null) {
                return n10;
            }
        }
        return new p<>(dVar, 2);
    }
}
