package okio;

import org.jetbrains.annotations.NotNull;

final class d implements a0 {
    public void close() {
    }

    public void flush() {
    }

    @NotNull
    public d0 timeout() {
        return d0.NONE;
    }

    public void write(@NotNull e eVar, long j10) {
        eVar.skip(j10);
    }
}
