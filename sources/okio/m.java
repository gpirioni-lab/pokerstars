package okio;

import com.pokerstars.mpbba.impl.components.BaseWebViewContainer;
import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;
import java.util.zip.CRC32;
import java.util.zip.Inflater;
import org.jetbrains.annotations.NotNull;

public final class m implements c0 {

    /* renamed from: a  reason: collision with root package name */
    private byte f44241a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final w f44242b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final Inflater f44243c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final n f44244d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final CRC32 f44245e = new CRC32();

    public m(@NotNull c0 c0Var) {
        w wVar = new w(c0Var);
        this.f44242b = wVar;
        Inflater inflater = new Inflater(true);
        this.f44243c = inflater;
        this.f44244d = new n((g) wVar, inflater);
    }

    private final void a(String str, int i10, int i11) {
        if (i11 != i10) {
            throw new IOException(String.format("%s: actual 0x%08x != expected 0x%08x", Arrays.copyOf(new Object[]{str, Integer.valueOf(i11), Integer.valueOf(i10)}, 3)));
        }
    }

    private final void b() throws IOException {
        boolean z10;
        boolean z11;
        boolean z12;
        this.f44242b.j0(10);
        byte E = this.f44242b.f44268b.E(3);
        boolean z13 = true;
        if (((E >> 1) & 1) == 1) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            g(this.f44242b.f44268b, 0, 10);
        }
        a("ID1ID2", 8075, this.f44242b.readShort());
        this.f44242b.skip(8);
        if (((E >> 2) & 1) == 1) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            this.f44242b.j0(2);
            if (z10) {
                g(this.f44242b.f44268b, 0, 2);
            }
            long f02 = (long) (this.f44242b.f44268b.f0() & BaseWebViewContainer.GENERAL_ERROR_CODE);
            this.f44242b.j0(f02);
            if (z10) {
                g(this.f44242b.f44268b, 0, f02);
            }
            this.f44242b.skip(f02);
        }
        if (((E >> 3) & 1) == 1) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (z12) {
            long a10 = this.f44242b.a((byte) 0);
            if (a10 != -1) {
                if (z10) {
                    g(this.f44242b.f44268b, 0, a10 + 1);
                }
                this.f44242b.skip(a10 + 1);
            } else {
                throw new EOFException();
            }
        }
        if (((E >> 4) & 1) != 1) {
            z13 = false;
        }
        if (z13) {
            long a11 = this.f44242b.a((byte) 0);
            if (a11 != -1) {
                if (z10) {
                    g(this.f44242b.f44268b, 0, a11 + 1);
                }
                this.f44242b.skip(a11 + 1);
            } else {
                throw new EOFException();
            }
        }
        if (z10) {
            a("FHCRC", this.f44242b.u(), (short) ((int) this.f44245e.getValue()));
            this.f44245e.reset();
        }
    }

    private final void d() throws IOException {
        a("CRC", this.f44242b.p(), (int) this.f44245e.getValue());
        a("ISIZE", this.f44242b.p(), (int) this.f44243c.getBytesWritten());
    }

    private final void g(e eVar, long j10, long j11) {
        x xVar = eVar.f44221a;
        while (true) {
            int i10 = xVar.f44274c;
            int i11 = xVar.f44273b;
            if (j10 < ((long) (i10 - i11))) {
                break;
            }
            j10 -= (long) (i10 - i11);
            xVar = xVar.f44277f;
        }
        while (j11 > 0) {
            int i12 = (int) (((long) xVar.f44273b) + j10);
            int min = (int) Math.min((long) (xVar.f44274c - i12), j11);
            this.f44245e.update(xVar.f44272a, i12, min);
            j11 -= (long) min;
            xVar = xVar.f44277f;
            j10 = 0;
        }
    }

    public void close() throws IOException {
        this.f44244d.close();
    }

    public long read(@NotNull e eVar, long j10) throws IOException {
        boolean z10;
        int i10 = (j10 > 0 ? 1 : (j10 == 0 ? 0 : -1));
        if (i10 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
        } else if (i10 == 0) {
            return 0;
        } else {
            if (this.f44241a == 0) {
                b();
                this.f44241a = 1;
            }
            if (this.f44241a == 1) {
                long size = eVar.size();
                long read = this.f44244d.read(eVar, j10);
                if (read != -1) {
                    g(eVar, size, read);
                    return read;
                }
                this.f44241a = 2;
            }
            if (this.f44241a == 2) {
                d();
                this.f44241a = 3;
                if (!this.f44242b.u0()) {
                    throw new IOException("gzip finished without exhausting source");
                }
            }
            return -1;
        }
    }

    @NotNull
    public d0 timeout() {
        return this.f44242b.timeout();
    }
}
