package okio;

import java.io.OutputStream;
import org.jetbrains.annotations.NotNull;

final class t implements a0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final OutputStream f44256a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final d0 f44257b;

    public t(@NotNull OutputStream outputStream, @NotNull d0 d0Var) {
        this.f44256a = outputStream;
        this.f44257b = d0Var;
    }

    public void close() {
        this.f44256a.close();
    }

    public void flush() {
        this.f44256a.flush();
    }

    @NotNull
    public d0 timeout() {
        return this.f44257b;
    }

    @NotNull
    public String toString() {
        return "sink(" + this.f44256a + ')';
    }

    public void write(@NotNull e eVar, long j10) {
        b.b(eVar.size(), 0, j10);
        while (j10 > 0) {
            this.f44257b.throwIfReached();
            x xVar = eVar.f44221a;
            int min = (int) Math.min(j10, (long) (xVar.f44274c - xVar.f44273b));
            this.f44256a.write(xVar.f44272a, xVar.f44273b, min);
            xVar.f44273b += min;
            long j11 = (long) min;
            j10 -= j11;
            eVar.J0(eVar.size() - j11);
            if (xVar.f44273b == xVar.f44274c) {
                eVar.f44221a = xVar.b();
                y.b(xVar);
            }
        }
    }
}
