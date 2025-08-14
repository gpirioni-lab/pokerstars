package b1;

import androidx.annotation.NonNull;
import com.pokerstars.mpbba.impl.styler.StyleConstants;

final class k extends y0 {

    /* renamed from: a  reason: collision with root package name */
    private final long f7853a;

    /* renamed from: b  reason: collision with root package name */
    private final long f7854b;

    /* renamed from: c  reason: collision with root package name */
    private final b f7855c;

    k(long j10, long j11, b bVar) {
        this.f7853a = j10;
        this.f7854b = j11;
        if (bVar != null) {
            this.f7855c = bVar;
            return;
        }
        throw new NullPointerException("Null audioStats");
    }

    @NonNull
    public b a() {
        return this.f7855c;
    }

    public long b() {
        return this.f7854b;
    }

    public long c() {
        return this.f7853a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof y0)) {
            return false;
        }
        y0 y0Var = (y0) obj;
        if (this.f7853a == y0Var.c() && this.f7854b == y0Var.b() && this.f7855c.equals(y0Var.a())) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        long j10 = this.f7853a;
        long j11 = this.f7854b;
        return this.f7855c.hashCode() ^ ((((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003);
    }

    public String toString() {
        return "RecordingStats{recordedDurationNanos=" + this.f7853a + ", numBytesRecorded=" + this.f7854b + ", audioStats=" + this.f7855c + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
    }
}
