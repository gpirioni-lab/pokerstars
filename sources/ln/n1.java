package ln;

import java.util.concurrent.CancellationException;
import org.jetbrains.annotations.NotNull;

public final class n1 {
    @NotNull
    public static final CancellationException a(String str, Throwable th2) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th2);
        return cancellationException;
    }
}
