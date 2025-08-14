package pn;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.d;
import org.jetbrains.annotations.NotNull;
import qn.d0;

final class m<T> extends d0<T> {
    public m(@NotNull CoroutineContext coroutineContext, @NotNull d<? super T> dVar) {
        super(coroutineContext, dVar);
    }

    public boolean O(@NotNull Throwable th2) {
        if (th2 instanceof j) {
            return true;
        }
        return I(th2);
    }
}
