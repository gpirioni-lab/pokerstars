package qe;

import androidx.privacysandbox.ads.adservices.topics.d;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class c {

    /* renamed from: a  reason: collision with root package name */
    private final long f27757a;

    /* renamed from: b  reason: collision with root package name */
    private final long f27758b;

    /* renamed from: c  reason: collision with root package name */
    private final long f27759c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final String f27760d;

    /* renamed from: e  reason: collision with root package name */
    private final boolean f27761e;

    public c(long j10, long j11, long j12, @NotNull String str, boolean z10) {
        this.f27757a = j10;
        this.f27758b = j11;
        this.f27759c = j12;
        this.f27760d = str;
        this.f27761e = z10;
    }

    public final long a() {
        return this.f27759c;
    }

    @NotNull
    public final String b() {
        return this.f27760d;
    }

    public final long c() {
        return this.f27758b;
    }

    public final long d() {
        return this.f27757a;
    }

    public final boolean e() {
        return this.f27759c != -1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f27757a == cVar.f27757a && this.f27758b == cVar.f27758b && this.f27759c == cVar.f27759c && Intrinsics.a(this.f27760d, cVar.f27760d) && this.f27761e == cVar.f27761e;
    }

    public final boolean f() {
        return this.f27761e;
    }

    public int hashCode() {
        int a10 = ((((((d.a(this.f27757a) * 31) + d.a(this.f27758b)) * 31) + d.a(this.f27759c)) * 31) + this.f27760d.hashCode()) * 31;
        boolean z10 = this.f27761e;
        if (z10) {
            z10 = true;
        }
        return a10 + (z10 ? 1 : 0);
    }

    @NotNull
    public String toString() {
        long j10 = this.f27757a;
        long j11 = this.f27758b;
        long j12 = this.f27759c;
        String str = this.f27760d;
        boolean z10 = this.f27761e;
        return "DepositLimitInfo(minLimit=" + j10 + ", maxLimit=" + j11 + ", amount=" + j12 + ", currency=" + str + ", isVisible=" + z10 + ")";
    }
}
