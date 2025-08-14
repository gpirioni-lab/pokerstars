package le;

import androidx.privacysandbox.ads.adservices.topics.d;
import org.jetbrains.annotations.NotNull;

public final class t0 {

    /* renamed from: a  reason: collision with root package name */
    private final long f27008a;

    /* renamed from: b  reason: collision with root package name */
    private final long f27009b;

    /* renamed from: c  reason: collision with root package name */
    private final long f27010c;

    /* renamed from: d  reason: collision with root package name */
    private final long f27011d;

    /* renamed from: e  reason: collision with root package name */
    private final long f27012e;

    public t0(long j10, long j11, long j12, long j13, long j14) {
        this.f27008a = j10;
        this.f27009b = j11;
        this.f27010c = j12;
        this.f27011d = j13;
        this.f27012e = j14;
    }

    public final long a() {
        return this.f27010c;
    }

    public final long b() {
        return this.f27009b;
    }

    public final long c() {
        return this.f27012e;
    }

    public final long d() {
        return this.f27008a;
    }

    public final long e() {
        return this.f27011d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t0)) {
            return false;
        }
        t0 t0Var = (t0) obj;
        return this.f27008a == t0Var.f27008a && this.f27009b == t0Var.f27009b && this.f27010c == t0Var.f27010c && this.f27011d == t0Var.f27011d && this.f27012e == t0Var.f27012e;
    }

    public int hashCode() {
        return (((((((d.a(this.f27008a) * 31) + d.a(this.f27009b)) * 31) + d.a(this.f27010c)) * 31) + d.a(this.f27011d)) * 31) + d.a(this.f27012e);
    }

    @NotNull
    public String toString() {
        long j10 = this.f27008a;
        long j11 = this.f27009b;
        long j12 = this.f27010c;
        long j13 = this.f27011d;
        long j14 = this.f27012e;
        return "TournamentLevel(smallBlind=" + j10 + ", bigBlind=" + j11 + ", ante=" + j12 + ", timeBankSeconds=" + j13 + ", seconds=" + j14 + ")";
    }
}
