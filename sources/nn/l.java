package nn;

import java.util.concurrent.CancellationException;
import ln.n1;
import org.jetbrains.annotations.NotNull;

final /* synthetic */ class l {
    public static final void a(@NotNull t<?> tVar, Throwable th2) {
        CancellationException cancellationException = null;
        if (th2 != null) {
            if (th2 instanceof CancellationException) {
                cancellationException = (CancellationException) th2;
            }
            if (cancellationException == null) {
                cancellationException = n1.a("Channel was consumed, consumer had failed", th2);
            }
        }
        tVar.a(cancellationException);
    }
}
