package okio;

import android.support.v4.media.session.PlaybackStateCompat;
import com.google.common.primitives.UnsignedBytes;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import org.jetbrains.annotations.NotNull;

public final class w implements g {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final c0 f44267a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final e f44268b = new e();

    /* renamed from: c  reason: collision with root package name */
    public boolean f44269c;

    public w(@NotNull c0 c0Var) {
        this.f44267a = c0Var;
    }

    public long B(@NotNull h hVar) {
        return g(hVar, 0);
    }

    @NotNull
    public String D0(@NotNull Charset charset) {
        this.f44268b.T(this.f44267a);
        return this.f44268b.D0(charset);
    }

    @NotNull
    public h F0() {
        this.f44268b.T(this.f44267a);
        return this.f44268b.F0();
    }

    @NotNull
    public String G(long j10) {
        boolean z10;
        long j11;
        if (j10 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if (j10 == Long.MAX_VALUE) {
                j11 = Long.MAX_VALUE;
            } else {
                j11 = j10 + 1;
            }
            long b10 = b((byte) 10, 0, j11);
            if (b10 != -1) {
                return p003do.a.d(this.f44268b, b10);
            }
            if (j11 < Long.MAX_VALUE && request(j11) && this.f44268b.E(j11 - 1) == 13 && request(1 + j11) && this.f44268b.E(j11) == 10) {
                return p003do.a.d(this.f44268b, j11);
            }
            e eVar = new e();
            e eVar2 = this.f44268b;
            eVar2.u(eVar, 0, Math.min((long) 32, eVar2.size()));
            throw new EOFException("\\n not found: limit=" + Math.min(this.f44268b.size(), j10) + " content=" + eVar.F0().q() + 8230);
        }
        throw new IllegalArgumentException(("limit < 0: " + j10).toString());
    }

    public boolean P(long j10, @NotNull h hVar) {
        return m(j10, hVar, 0, hVar.size());
    }

    public long Q0(@NotNull a0 a0Var) {
        long j10 = 0;
        while (this.f44267a.read(this.f44268b, PlaybackStateCompat.ACTION_PLAY_FROM_URI) != -1) {
            long m10 = this.f44268b.m();
            if (m10 > 0) {
                j10 += m10;
                a0Var.write(this.f44268b, m10);
            }
        }
        if (this.f44268b.size() <= 0) {
            return j10;
        }
        long size = j10 + this.f44268b.size();
        e eVar = this.f44268b;
        a0Var.write(eVar, eVar.size());
        return size;
    }

    public long U0() {
        j0(1);
        int i10 = 0;
        while (true) {
            int i11 = i10 + 1;
            if (!request((long) i11)) {
                break;
            }
            byte E = this.f44268b.E((long) i10);
            if ((E >= 48 && E <= 57) || ((E >= 97 && E <= 102) || (E >= 65 && E <= 70))) {
                i10 = i11;
            } else if (i10 == 0) {
                throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x" + Integer.toString(E, CharsKt__CharJVMKt.checkRadix(CharsKt__CharJVMKt.checkRadix(16))));
            }
        }
        return this.f44268b.U0();
    }

    @NotNull
    public InputStream V0() {
        return new a(this);
    }

    public int W0(@NotNull s sVar) {
        if (!this.f44269c) {
            while (true) {
                int e10 = p003do.a.e(this.f44268b, sVar, true);
                if (e10 == -2) {
                    if (this.f44267a.read(this.f44268b, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                        break;
                    }
                } else if (e10 != -1) {
                    this.f44268b.skip((long) sVar.e()[e10].size());
                    return e10;
                }
            }
            return -1;
        }
        throw new IllegalStateException("closed".toString());
    }

    @NotNull
    public String Z() {
        return G(Long.MAX_VALUE);
    }

    public long a(byte b10) {
        return b(b10, 0, Long.MAX_VALUE);
    }

    public long b(byte b10, long j10, long j11) {
        boolean z10 = true;
        if (!this.f44269c) {
            if (0 > j10 || j10 > j11) {
                z10 = false;
            }
            if (z10) {
                while (j10 < j11) {
                    long L = this.f44268b.L(b10, j10, j11);
                    if (L != -1) {
                        return L;
                    }
                    long size = this.f44268b.size();
                    if (size >= j11 || this.f44267a.read(this.f44268b, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                        return -1;
                    }
                    j10 = Math.max(j10, size);
                }
                return -1;
            }
            throw new IllegalArgumentException(("fromIndex=" + j10 + " toIndex=" + j11).toString());
        }
        throw new IllegalStateException("closed".toString());
    }

    @NotNull
    public e c() {
        return this.f44268b;
    }

    public void close() {
        if (!this.f44269c) {
            this.f44269c = true;
            this.f44267a.close();
            this.f44268b.a();
        }
    }

    public long d(@NotNull h hVar, long j10) {
        if (!this.f44269c) {
            while (true) {
                long V = this.f44268b.V(hVar, j10);
                if (V != -1) {
                    return V;
                }
                long size = this.f44268b.size();
                if (this.f44267a.read(this.f44268b, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                    return -1;
                }
                j10 = Math.max(j10, (size - ((long) hVar.size())) + 1);
            }
        } else {
            throw new IllegalStateException("closed".toString());
        }
    }

    @NotNull
    public byte[] d0(long j10) {
        j0(j10);
        return this.f44268b.d0(j10);
    }

    public long g(@NotNull h hVar, long j10) {
        if (!this.f44269c) {
            while (true) {
                long W = this.f44268b.W(hVar, j10);
                if (W != -1) {
                    return W;
                }
                long size = this.f44268b.size();
                if (this.f44267a.read(this.f44268b, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                    return -1;
                }
                j10 = Math.max(j10, size);
            }
        } else {
            throw new IllegalStateException("closed".toString());
        }
    }

    public boolean isOpen() {
        return !this.f44269c;
    }

    public void j0(long j10) {
        if (!request(j10)) {
            throw new EOFException();
        }
    }

    public boolean m(long j10, @NotNull h hVar, int i10, int i11) {
        if (!this.f44269c) {
            if (j10 >= 0 && i10 >= 0 && i11 >= 0 && hVar.size() - i10 >= i11) {
                int i12 = 0;
                while (i12 < i11) {
                    long j11 = ((long) i12) + j10;
                    if (request(1 + j11) && this.f44268b.E(j11) == hVar.l(i10 + i12)) {
                        i12++;
                    }
                }
                return true;
            }
            return false;
        }
        throw new IllegalStateException("closed".toString());
    }

    @NotNull
    public h n0(long j10) {
        j0(j10);
        return this.f44268b.n0(j10);
    }

    @NotNull
    public e o() {
        return this.f44268b;
    }

    public int p() {
        j0(4);
        return this.f44268b.c0();
    }

    @NotNull
    public g peek() {
        return p.d(new u(this));
    }

    @NotNull
    public byte[] r0() {
        this.f44268b.T(this.f44267a);
        return this.f44268b.r0();
    }

    public long read(@NotNull e eVar, long j10) {
        if (!(j10 >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
        } else if (!(true ^ this.f44269c)) {
            throw new IllegalStateException("closed".toString());
        } else if (this.f44268b.size() == 0 && this.f44267a.read(this.f44268b, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
            return -1;
        } else {
            return this.f44268b.read(eVar, Math.min(j10, this.f44268b.size()));
        }
    }

    public byte readByte() {
        j0(1);
        return this.f44268b.readByte();
    }

    public void readFully(@NotNull byte[] bArr) {
        try {
            j0((long) bArr.length);
            this.f44268b.readFully(bArr);
        } catch (EOFException e10) {
            int i10 = 0;
            while (this.f44268b.size() > 0) {
                e eVar = this.f44268b;
                int read = eVar.read(bArr, i10, (int) eVar.size());
                if (read != -1) {
                    i10 += read;
                } else {
                    throw new AssertionError();
                }
            }
            throw e10;
        }
    }

    public int readInt() {
        j0(4);
        return this.f44268b.readInt();
    }

    public long readLong() {
        j0(8);
        return this.f44268b.readLong();
    }

    public short readShort() {
        j0(2);
        return this.f44268b.readShort();
    }

    public boolean request(long j10) {
        boolean z10;
        if (j10 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
        } else if (!this.f44269c) {
            while (this.f44268b.size() < j10) {
                if (this.f44267a.read(this.f44268b, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                    return false;
                }
            }
            return true;
        } else {
            throw new IllegalStateException("closed".toString());
        }
    }

    public void skip(long j10) {
        if (!this.f44269c) {
            while (j10 > 0) {
                if (this.f44268b.size() == 0 && this.f44267a.read(this.f44268b, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                    throw new EOFException();
                }
                long min = Math.min(j10, this.f44268b.size());
                this.f44268b.skip(min);
                j10 -= min;
            }
            return;
        }
        throw new IllegalStateException("closed".toString());
    }

    @NotNull
    public d0 timeout() {
        return this.f44267a.timeout();
    }

    @NotNull
    public String toString() {
        return "buffer(" + this.f44267a + ')';
    }

    public short u() {
        j0(2);
        return this.f44268b.f0();
    }

    public boolean u0() {
        if (!(!this.f44269c)) {
            throw new IllegalStateException("closed".toString());
        } else if (!this.f44268b.u0() || this.f44267a.read(this.f44268b, PlaybackStateCompat.ACTION_PLAY_FROM_URI) != -1) {
            return false;
        } else {
            return true;
        }
    }

    public long v0() {
        int i10;
        j0(1);
        long j10 = 0;
        while (true) {
            long j11 = j10 + 1;
            if (!request(j11)) {
                break;
            }
            byte E = this.f44268b.E(j10);
            if ((E >= 48 && E <= 57) || (j10 == 0 && E == 45)) {
                j10 = j11;
            } else if (i10 == 0) {
                throw new NumberFormatException("Expected a digit or '-' but was 0x" + Integer.toString(E, CharsKt__CharJVMKt.checkRadix(CharsKt__CharJVMKt.checkRadix(16))));
            }
        }
        return this.f44268b.v0();
    }

    public long y(@NotNull h hVar) {
        return d(hVar, 0);
    }

    public void z(@NotNull e eVar, long j10) {
        try {
            j0(j10);
            this.f44268b.z(eVar, j10);
        } catch (EOFException e10) {
            eVar.T(this.f44268b);
            throw e10;
        }
    }

    public static final class a extends InputStream {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ w f44270a;

        a(w wVar) {
            this.f44270a = wVar;
        }

        public int available() {
            w wVar = this.f44270a;
            if (!wVar.f44269c) {
                return (int) Math.min(wVar.f44268b.size(), (long) Integer.MAX_VALUE);
            }
            throw new IOException("closed");
        }

        public void close() {
            this.f44270a.close();
        }

        public int read() {
            w wVar = this.f44270a;
            if (!wVar.f44269c) {
                if (wVar.f44268b.size() == 0) {
                    w wVar2 = this.f44270a;
                    if (wVar2.f44267a.read(wVar2.f44268b, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                        return -1;
                    }
                }
                return this.f44270a.f44268b.readByte() & UnsignedBytes.MAX_VALUE;
            }
            throw new IOException("closed");
        }

        @NotNull
        public String toString() {
            return this.f44270a + ".inputStream()";
        }

        public int read(@NotNull byte[] bArr, int i10, int i11) {
            if (!this.f44270a.f44269c) {
                b.b((long) bArr.length, (long) i10, (long) i11);
                if (this.f44270a.f44268b.size() == 0) {
                    w wVar = this.f44270a;
                    if (wVar.f44267a.read(wVar.f44268b, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                        return -1;
                    }
                }
                return this.f44270a.f44268b.read(bArr, i10, i11);
            }
            throw new IOException("closed");
        }
    }

    public int read(@NotNull ByteBuffer byteBuffer) {
        if (this.f44268b.size() == 0 && this.f44267a.read(this.f44268b, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
            return -1;
        }
        return this.f44268b.read(byteBuffer);
    }
}
