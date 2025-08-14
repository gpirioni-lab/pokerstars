package okio;

import java.io.IOException;
import java.io.InputStream;
import org.jetbrains.annotations.NotNull;

class o implements c0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final InputStream f44250a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final d0 f44251b;

    public o(@NotNull InputStream inputStream, @NotNull d0 d0Var) {
        this.f44250a = inputStream;
        this.f44251b = d0Var;
    }

    public void close() {
        this.f44250a.close();
    }

    public long read(@NotNull e eVar, long j10) {
        boolean z10;
        int i10 = (j10 > 0 ? 1 : (j10 == 0 ? 0 : -1));
        if (i10 == 0) {
            return 0;
        }
        if (i10 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            try {
                this.f44251b.throwIfReached();
                x Y0 = eVar.Y0(1);
                int read = this.f44250a.read(Y0.f44272a, Y0.f44274c, (int) Math.min(j10, (long) (8192 - Y0.f44274c)));
                if (read != -1) {
                    Y0.f44274c += read;
                    long j11 = (long) read;
                    eVar.J0(eVar.size() + j11);
                    return j11;
                } else if (Y0.f44273b != Y0.f44274c) {
                    return -1;
                } else {
                    eVar.f44221a = Y0.b();
                    y.b(Y0);
                    return -1;
                }
            } catch (AssertionError e10) {
                if (p.e(e10)) {
                    throw new IOException(e10);
                }
                throw e10;
            }
        } else {
            throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
        }
    }

    @NotNull
    public d0 timeout() {
        return this.f44251b;
    }

    @NotNull
    public String toString() {
        return "source(" + this.f44250a + ')';
    }
}
