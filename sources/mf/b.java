package mf;

import androidx.privacysandbox.ads.adservices.topics.d;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class b {
    @SerializedName("name")
    @NotNull
    @Expose

    /* renamed from: a  reason: collision with root package name */
    private String f39324a;
    @SerializedName("rank")
    @Expose

    /* renamed from: b  reason: collision with root package name */
    private int f39325b;
    @SerializedName("score")
    @Expose

    /* renamed from: c  reason: collision with root package name */
    private long f39326c;
    @SerializedName("userRacePrize")
    @Expose

    /* renamed from: d  reason: collision with root package name */
    private d f39327d;
    @SerializedName("totalSpins")
    @Expose

    /* renamed from: e  reason: collision with root package name */
    private long f39328e;
    @SerializedName("ngUser")
    @Expose

    /* renamed from: f  reason: collision with root package name */
    private boolean f39329f;

    public b(@NotNull String str, int i10, long j10, d dVar, long j11, boolean z10) {
        this.f39324a = str;
        this.f39325b = i10;
        this.f39326c = j10;
        this.f39327d = dVar;
        this.f39328e = j11;
        this.f39329f = z10;
    }

    @NotNull
    public final String a() {
        return this.f39324a;
    }

    public final int b() {
        return this.f39325b;
    }

    public final long c() {
        return this.f39326c;
    }

    public final long d() {
        return this.f39328e;
    }

    public final d e() {
        return this.f39327d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.a(this.f39324a, bVar.f39324a) && this.f39325b == bVar.f39325b && this.f39326c == bVar.f39326c && Intrinsics.a(this.f39327d, bVar.f39327d) && this.f39328e == bVar.f39328e && this.f39329f == bVar.f39329f;
    }

    public final boolean f() {
        return this.f39329f;
    }

    public int hashCode() {
        int hashCode = ((((this.f39324a.hashCode() * 31) + this.f39325b) * 31) + d.a(this.f39326c)) * 31;
        d dVar = this.f39327d;
        int hashCode2 = (((hashCode + (dVar == null ? 0 : dVar.hashCode())) * 31) + d.a(this.f39328e)) * 31;
        boolean z10 = this.f39329f;
        if (z10) {
            z10 = true;
        }
        return hashCode2 + (z10 ? 1 : 0);
    }

    @NotNull
    public String toString() {
        String str = this.f39324a;
        int i10 = this.f39325b;
        long j10 = this.f39326c;
        d dVar = this.f39327d;
        long j11 = this.f39328e;
        boolean z10 = this.f39329f;
        return "MfLeaderboard(name=" + str + ", rank=" + i10 + ", score=" + j10 + ", userRacePrize=" + dVar + ", totalSpins=" + j11 + ", isUser=" + z10 + ")";
    }
}
