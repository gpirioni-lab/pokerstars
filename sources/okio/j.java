package okio;

import java.io.IOException;
import org.jetbrains.annotations.NotNull;

public abstract class j implements a0 {
    @NotNull
    private final a0 delegate;

    public j(@NotNull a0 a0Var) {
        this.delegate = a0Var;
    }

    @NotNull
    /* renamed from: -deprecated_delegate  reason: not valid java name */
    public final a0 m216deprecated_delegate() {
        return this.delegate;
    }

    public void close() throws IOException {
        this.delegate.close();
    }

    @NotNull
    public final a0 delegate() {
        return this.delegate;
    }

    public void flush() throws IOException {
        this.delegate.flush();
    }

    @NotNull
    public d0 timeout() {
        return this.delegate.timeout();
    }

    @NotNull
    public String toString() {
        return getClass().getSimpleName() + '(' + this.delegate + ')';
    }

    public void write(@NotNull e eVar, long j10) throws IOException {
        this.delegate.write(eVar, j10);
    }
}
