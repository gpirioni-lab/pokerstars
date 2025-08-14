package okhttp3.internal.http2;

import java.io.IOException;
import java.util.List;
import okio.g;
import org.jetbrains.annotations.NotNull;

public interface PushObserver {
    @NotNull
    public static final PushObserver CANCEL = new Companion.PushObserverCancel();
    @NotNull
    public static final Companion Companion = Companion.$$INSTANCE;

    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private static final class PushObserverCancel implements PushObserver {
            public boolean onData(int i10, @NotNull g gVar, int i11, boolean z10) throws IOException {
                gVar.skip((long) i11);
                return true;
            }

            public boolean onHeaders(int i10, @NotNull List<Header> list, boolean z10) {
                return true;
            }

            public boolean onRequest(int i10, @NotNull List<Header> list) {
                return true;
            }

            public void onReset(int i10, @NotNull ErrorCode errorCode) {
            }
        }

        private Companion() {
        }
    }

    boolean onData(int i10, @NotNull g gVar, int i11, boolean z10) throws IOException;

    boolean onHeaders(int i10, @NotNull List<Header> list, boolean z10);

    boolean onRequest(int i10, @NotNull List<Header> list);

    void onReset(int i10, @NotNull ErrorCode errorCode);
}
