package okio;

import java.io.IOException;
import java.util.zip.Deflater;
import org.jetbrains.annotations.NotNull;

public final class i implements a0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final f f44237a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Deflater f44238b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f44239c;

    public i(@NotNull f fVar, @NotNull Deflater deflater) {
        this.f44237a = fVar;
        this.f44238b = deflater;
    }

    private final void a(boolean z10) {
        x Y0;
        int i10;
        e c10 = this.f44237a.c();
        while (true) {
            Y0 = c10.Y0(1);
            if (z10) {
                try {
                    Deflater deflater = this.f44238b;
                    byte[] bArr = Y0.f44272a;
                    int i11 = Y0.f44274c;
                    i10 = deflater.deflate(bArr, i11, 8192 - i11, 2);
                } catch (NullPointerException e10) {
                    throw new IOException("Deflater already closed", e10);
                }
            } else {
                Deflater deflater2 = this.f44238b;
                byte[] bArr2 = Y0.f44272a;
                int i12 = Y0.f44274c;
                i10 = deflater2.deflate(bArr2, i12, 8192 - i12);
            }
            if (i10 > 0) {
                Y0.f44274c += i10;
                c10.J0(c10.size() + ((long) i10));
                this.f44237a.C();
            } else if (this.f44238b.needsInput()) {
                break;
            }
        }
        if (Y0.f44273b == Y0.f44274c) {
            c10.f44221a = Y0.b();
            y.b(Y0);
        }
    }

    public final void b() {
        this.f44238b.finish();
        a(false);
    }

    public void close() throws IOException {
        if (!this.f44239c) {
            Throwable th2 = null;
            try {
                b();
            } catch (Throwable th3) {
                th2 = th3;
            }
            try {
                this.f44238b.end();
            } catch (Throwable th4) {
                if (th2 == null) {
                    th2 = th4;
                }
            }
            try {
                this.f44237a.close();
            } catch (Throwable th5) {
                if (th2 == null) {
                    th2 = th5;
                }
            }
            this.f44239c = true;
            if (th2 != null) {
                throw th2;
            }
        }
    }

    public void flush() throws IOException {
        a(true);
        this.f44237a.flush();
    }

    @NotNull
    public d0 timeout() {
        return this.f44237a.timeout();
    }

    @NotNull
    public String toString() {
        return "DeflaterSink(" + this.f44237a + ')';
    }

    public void write(@NotNull e eVar, long j10) throws IOException {
        b.b(eVar.size(), 0, j10);
        while (j10 > 0) {
            x xVar = eVar.f44221a;
            int min = (int) Math.min(j10, (long) (xVar.f44274c - xVar.f44273b));
            this.f44238b.setInput(xVar.f44272a, xVar.f44273b, min);
            a(false);
            long j11 = (long) min;
            eVar.J0(eVar.size() - j11);
            int i10 = xVar.f44273b + min;
            xVar.f44273b = i10;
            if (i10 == xVar.f44274c) {
                eVar.f44221a = xVar.b();
                y.b(xVar);
            }
            j10 -= j11;
        }
    }

    public i(@NotNull a0 a0Var, @NotNull Deflater deflater) {
        this(p.c(a0Var), deflater);
    }
}
