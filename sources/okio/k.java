package okio;

import java.io.IOException;
import org.jetbrains.annotations.NotNull;

public abstract class k implements c0 {
    @NotNull
    private final c0 delegate;

    public k(@NotNull c0 c0Var) {
        this.delegate = c0Var;
    }

    @NotNull
    /* renamed from: -deprecated_delegate  reason: not valid java name */
    public final c0 m217deprecated_delegate() {
        return this.delegate;
    }

    public void close() throws IOException {
        this.delegate.close();
    }

    @NotNull
    public final c0 delegate() {
        return this.delegate;
    }

    public long read(@NotNull e eVar, long j10) throws IOException {
        return this.delegate.read(eVar, j10);
    }

    @NotNull
    public d0 timeout() {
        return this.delegate.timeout();
    }

    @NotNull
    public String toString() {
        return getClass().getSimpleName() + '(' + this.delegate + ')';
    }
}
