package okio;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import org.jetbrains.annotations.NotNull;

public final class n implements c0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final g f44246a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Inflater f44247b;

    /* renamed from: c  reason: collision with root package name */
    private int f44248c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f44249d;

    public n(@NotNull g gVar, @NotNull Inflater inflater) {
        this.f44246a = gVar;
        this.f44247b = inflater;
    }

    private final void d() {
        int i10 = this.f44248c;
        if (i10 != 0) {
            int remaining = i10 - this.f44247b.getRemaining();
            this.f44248c -= remaining;
            this.f44246a.skip((long) remaining);
        }
    }

    public final long a(@NotNull e eVar, long j10) throws IOException {
        boolean z10;
        int i10 = (j10 > 0 ? 1 : (j10 == 0 ? 0 : -1));
        if (i10 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
        } else if (!(!this.f44249d)) {
            throw new IllegalStateException("closed".toString());
        } else if (i10 == 0) {
            return 0;
        } else {
            try {
                x Y0 = eVar.Y0(1);
                int min = (int) Math.min(j10, (long) (8192 - Y0.f44274c));
                b();
                int inflate = this.f44247b.inflate(Y0.f44272a, Y0.f44274c, min);
                d();
                if (inflate > 0) {
                    Y0.f44274c += inflate;
                    long j11 = (long) inflate;
                    eVar.J0(eVar.size() + j11);
                    return j11;
                }
                if (Y0.f44273b == Y0.f44274c) {
                    eVar.f44221a = Y0.b();
                    y.b(Y0);
                }
                return 0;
            } catch (DataFormatException e10) {
                throw new IOException(e10);
            }
        }
    }

    public final boolean b() throws IOException {
        if (!this.f44247b.needsInput()) {
            return false;
        }
        if (this.f44246a.u0()) {
            return true;
        }
        x xVar = this.f44246a.c().f44221a;
        int i10 = xVar.f44274c;
        int i11 = xVar.f44273b;
        int i12 = i10 - i11;
        this.f44248c = i12;
        this.f44247b.setInput(xVar.f44272a, i11, i12);
        return false;
    }

    public void close() throws IOException {
        if (!this.f44249d) {
            this.f44247b.end();
            this.f44249d = true;
            this.f44246a.close();
        }
    }

    public long read(@NotNull e eVar, long j10) throws IOException {
        do {
            long a10 = a(eVar, j10);
            if (a10 > 0) {
                return a10;
            }
            if (this.f44247b.finished() || this.f44247b.needsDictionary()) {
                return -1;
            }
        } while (!this.f44246a.u0());
        throw new EOFException("source exhausted prematurely");
    }

    @NotNull
    public d0 timeout() {
        return this.f44246a.timeout();
    }

    public n(@NotNull c0 c0Var, @NotNull Inflater inflater) {
        this(p.d(c0Var), inflater);
    }
}
