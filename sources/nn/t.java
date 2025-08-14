package nn;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.d;
import org.jetbrains.annotations.NotNull;
import tn.f;

public interface t<E> {

    public static final class a {
        public static /* synthetic */ void a(t tVar, CancellationException cancellationException, int i10, Object obj) {
            if (obj == null) {
                if ((i10 & 1) != 0) {
                    cancellationException = null;
                }
                tVar.a(cancellationException);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
        }
    }

    void a(CancellationException cancellationException);

    Object c(@NotNull d<? super E> dVar);

    @NotNull
    f<E> iterator();

    @NotNull
    f<h<E>> l();

    @NotNull
    Object n();

    Object q(@NotNull d<? super h<? extends E>> dVar);
}
