package nn;

import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

public interface u<E> {

    public static final class a {
        public static /* synthetic */ boolean a(u uVar, Throwable th2, int i10, Object obj) {
            if (obj == null) {
                if ((i10 & 1) != 0) {
                    th2 = null;
                }
                return uVar.s(th2);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: close");
        }
    }

    void j(@NotNull Function1<? super Throwable, Unit> function1);

    @NotNull
    Object k(E e10);

    boolean s(Throwable th2);

    Object t(E e10, @NotNull d<? super Unit> dVar);

    boolean v();
}
