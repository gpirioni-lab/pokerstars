package okio;

import android.support.v4.media.session.PlaybackStateCompat;
import java.nio.ByteBuffer;
import org.jetbrains.annotations.NotNull;

public final class v implements f {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final a0 f44264a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final e f44265b = new e();

    /* renamed from: c  reason: collision with root package name */
    public boolean f44266c;

    public v(@NotNull a0 a0Var) {
        this.f44264a = a0Var;
    }

    @NotNull
    public f C() {
        if (!this.f44266c) {
            long m10 = this.f44265b.m();
            if (m10 > 0) {
                this.f44264a.write(this.f44265b, m10);
            }
            return this;
        }
        throw new IllegalStateException("closed".toString());
    }

    @NotNull
    public f E0(long j10) {
        if (!this.f44266c) {
            this.f44265b.E0(j10);
            return C();
        }
        throw new IllegalStateException("closed".toString());
    }

    @NotNull
    public f O(@NotNull String str) {
        if (!this.f44266c) {
            this.f44265b.O(str);
            return C();
        }
        throw new IllegalStateException("closed".toString());
    }

    @NotNull
    public f O0(@NotNull h hVar) {
        if (!this.f44266c) {
            this.f44265b.O0(hVar);
            return C();
        }
        throw new IllegalStateException("closed".toString());
    }

    @NotNull
    public f S(@NotNull String str, int i10, int i11) {
        if (!this.f44266c) {
            this.f44265b.S(str, i10, i11);
            return C();
        }
        throw new IllegalStateException("closed".toString());
    }

    public long T(@NotNull c0 c0Var) {
        long j10 = 0;
        while (true) {
            long read = c0Var.read(this.f44265b, PlaybackStateCompat.ACTION_PLAY_FROM_URI);
            if (read == -1) {
                return j10;
            }
            j10 += read;
            C();
        }
    }

    @NotNull
    public e c() {
        return this.f44265b;
    }

    public void close() {
        if (!this.f44266c) {
            Throwable th2 = null;
            try {
                if (this.f44265b.size() > 0) {
                    a0 a0Var = this.f44264a;
                    e eVar = this.f44265b;
                    a0Var.write(eVar, eVar.size());
                }
            } catch (Throwable th3) {
                th2 = th3;
            }
            try {
                this.f44264a.close();
            } catch (Throwable th4) {
                if (th2 == null) {
                    th2 = th4;
                }
            }
            this.f44266c = true;
            if (th2 != null) {
                throw th2;
            }
        }
    }

    public void flush() {
        if (!this.f44266c) {
            if (this.f44265b.size() > 0) {
                a0 a0Var = this.f44264a;
                e eVar = this.f44265b;
                a0Var.write(eVar, eVar.size());
            }
            this.f44264a.flush();
            return;
        }
        throw new IllegalStateException("closed".toString());
    }

    public boolean isOpen() {
        return !this.f44266c;
    }

    @NotNull
    public f k0(long j10) {
        if (!this.f44266c) {
            this.f44265b.k0(j10);
            return C();
        }
        throw new IllegalStateException("closed".toString());
    }

    @NotNull
    public f t() {
        if (!this.f44266c) {
            long size = this.f44265b.size();
            if (size > 0) {
                this.f44264a.write(this.f44265b, size);
            }
            return this;
        }
        throw new IllegalStateException("closed".toString());
    }

    @NotNull
    public d0 timeout() {
        return this.f44264a.timeout();
    }

    @NotNull
    public String toString() {
        return "buffer(" + this.f44264a + ')';
    }

    public int write(@NotNull ByteBuffer byteBuffer) {
        if (!this.f44266c) {
            int write = this.f44265b.write(byteBuffer);
            C();
            return write;
        }
        throw new IllegalStateException("closed".toString());
    }

    @NotNull
    public f writeByte(int i10) {
        if (!this.f44266c) {
            this.f44265b.writeByte(i10);
            return C();
        }
        throw new IllegalStateException("closed".toString());
    }

    @NotNull
    public f writeInt(int i10) {
        if (!this.f44266c) {
            this.f44265b.writeInt(i10);
            return C();
        }
        throw new IllegalStateException("closed".toString());
    }

    @NotNull
    public f writeShort(int i10) {
        if (!this.f44266c) {
            this.f44265b.writeShort(i10);
            return C();
        }
        throw new IllegalStateException("closed".toString());
    }

    public void write(@NotNull e eVar, long j10) {
        if (!this.f44266c) {
            this.f44265b.write(eVar, j10);
            C();
            return;
        }
        throw new IllegalStateException("closed".toString());
    }

    @NotNull
    public f write(@NotNull byte[] bArr) {
        if (!this.f44266c) {
            this.f44265b.write(bArr);
            return C();
        }
        throw new IllegalStateException("closed".toString());
    }

    @NotNull
    public f write(@NotNull byte[] bArr, int i10, int i11) {
        if (!this.f44266c) {
            this.f44265b.write(bArr, i10, i11);
            return C();
        }
        throw new IllegalStateException("closed".toString());
    }
}
