package com.plaid.internal;

import androidx.privacysandbox.ads.adservices.topics.d;
import org.jetbrains.annotations.NotNull;

public final class r9 {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f23218a;

    /* renamed from: b  reason: collision with root package name */
    public final long f23219b;

    /* renamed from: c  reason: collision with root package name */
    public final long f23220c;

    public r9(boolean z10, long j10, long j11) {
        this.f23218a = z10;
        this.f23219b = j10;
        this.f23220c = j11;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r9)) {
            return false;
        }
        r9 r9Var = (r9) obj;
        return this.f23218a == r9Var.f23218a && this.f23219b == r9Var.f23219b && this.f23220c == r9Var.f23220c;
    }

    public int hashCode() {
        boolean z10 = this.f23218a;
        if (z10) {
            z10 = true;
        }
        int a10 = d.a(this.f23219b);
        return d.a(this.f23220c) + ((a10 + ((z10 ? 1 : 0) * true)) * 31);
    }

    @NotNull
    public String toString() {
        StringBuilder a10 = da.a("OAuthPollingOptions(shouldPoll=");
        a10.append(this.f23218a);
        a10.append(", interval=");
        a10.append(this.f23219b);
        a10.append(", maxDuration=");
        a10.append(this.f23220c);
        a10.append(')');
        return a10.toString();
    }
}
