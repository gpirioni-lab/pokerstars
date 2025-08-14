package mf;

import androidx.privacysandbox.ads.adservices.topics.d;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class c {
    @SerializedName("prizeType")
    @NotNull
    @Expose

    /* renamed from: a  reason: collision with root package name */
    private String f39330a;
    @SerializedName("currency")
    @NotNull
    @Expose

    /* renamed from: b  reason: collision with root package name */
    private String f39331b;
    @SerializedName("total")
    @Expose

    /* renamed from: c  reason: collision with root package name */
    private long f39332c;

    public c(@NotNull String str, @NotNull String str2, long j10) {
        this.f39330a = str;
        this.f39331b = str2;
        this.f39332c = j10;
    }

    @NotNull
    public final String a() {
        return this.f39331b;
    }

    public final long b() {
        return this.f39332c;
    }

    @NotNull
    public final e c() {
        return e.valueOf(this.f39330a);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.a(this.f39330a, cVar.f39330a) && Intrinsics.a(this.f39331b, cVar.f39331b) && this.f39332c == cVar.f39332c;
    }

    public int hashCode() {
        return (((this.f39330a.hashCode() * 31) + this.f39331b.hashCode()) * 31) + d.a(this.f39332c);
    }

    @NotNull
    public String toString() {
        String str = this.f39330a;
        String str2 = this.f39331b;
        long j10 = this.f39332c;
        return "MfPrizeDetails(prizeType=" + str + ", currency=" + str2 + ", total=" + j10 + ")";
    }
}
