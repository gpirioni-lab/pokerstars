package ln;

import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

public interface o<T> extends d<T> {

    public static final class a {
        public static /* synthetic */ boolean a(o oVar, Throwable th2, int i10, Object obj) {
            if (obj == null) {
                if ((i10 & 1) != 0) {
                    th2 = null;
                }
                return oVar.i(th2);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
        }
    }

    boolean b();

    void e(@NotNull Function1<? super Throwable, Unit> function1);

    Object f(@NotNull Throwable th2);

    void h(T t10, Function1<? super Throwable, Unit> function1);

    boolean i(Throwable th2);

    void o(@NotNull j0 j0Var, T t10);

    Object r(T t10, Object obj, Function1<? super Throwable, Unit> function1);

    void w(@NotNull Object obj);
}
