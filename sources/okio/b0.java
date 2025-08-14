package okio;

import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.jetbrains.annotations.NotNull;

final class b0 extends c {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Socket f44216a;

    public b0(@NotNull Socket socket) {
        this.f44216a = socket;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public IOException newTimeoutException(IOException iOException) {
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
        if (iOException != null) {
            socketTimeoutException.initCause(iOException);
        }
        return socketTimeoutException;
    }

    /* access modifiers changed from: protected */
    public void timedOut() {
        try {
            this.f44216a.close();
        } catch (Exception e10) {
            Logger a10 = q.f44252a;
            Level level = Level.WARNING;
            a10.log(level, "Failed to close timed out socket " + this.f44216a, e10);
        } catch (AssertionError e11) {
            if (p.e(e11)) {
                Logger a11 = q.f44252a;
                Level level2 = Level.WARNING;
                a11.log(level2, "Failed to close timed out socket " + this.f44216a, e11);
                return;
            }
            throw e11;
        }
    }
}
