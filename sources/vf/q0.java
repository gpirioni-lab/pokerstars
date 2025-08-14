package vf;

import androidx.privacysandbox.ads.adservices.topics.d;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class q0 {

    /* renamed from: a  reason: collision with root package name */
    private final long f40471a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f40472b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final String f40473c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final String f40474d;

    public q0(long j10, boolean z10, @NotNull String str, @NotNull String str2) {
        this.f40471a = j10;
        this.f40472b = z10;
        this.f40473c = str;
        this.f40474d = str2;
    }

    public final long a() {
        return this.f40471a;
    }

    @NotNull
    public final String b() {
        return this.f40474d;
    }

    public final boolean c() {
        return this.f40472b;
    }

    @NotNull
    public final String d() {
        return this.f40473c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q0)) {
            return false;
        }
        q0 q0Var = (q0) obj;
        return this.f40471a == q0Var.f40471a && this.f40472b == q0Var.f40472b && Intrinsics.a(this.f40473c, q0Var.f40473c) && Intrinsics.a(this.f40474d, q0Var.f40474d);
    }

    public int hashCode() {
        int a10 = d.a(this.f40471a) * 31;
        boolean z10 = this.f40472b;
        if (z10) {
            z10 = true;
        }
        return ((((a10 + (z10 ? 1 : 0)) * 31) + this.f40473c.hashCode()) * 31) + this.f40474d.hashCode();
    }

    @NotNull
    public String toString() {
        long j10 = this.f40471a;
        boolean z10 = this.f40472b;
        String str = this.f40473c;
        String str2 = this.f40474d;
        return "MfTournAward(amount=" + j10 + ", targetTournEntry=" + z10 + ", ticketName=" + str + ", customPrize=" + str2 + ")";
    }
}
