package mf;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class d {
    @SerializedName("type")
    @NotNull
    @Expose

    /* renamed from: a  reason: collision with root package name */
    private String f39333a;
    @SerializedName("amount")
    @Expose

    /* renamed from: b  reason: collision with root package name */
    private long f39334b;
    @SerializedName("currency")
    @NotNull
    @Expose

    /* renamed from: c  reason: collision with root package name */
    private String f39335c;

    public final long a() {
        return this.f39334b;
    }

    @NotNull
    public final String b() {
        return this.f39335c;
    }

    @NotNull
    public final String c() {
        return this.f39333a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.a(this.f39333a, dVar.f39333a) && this.f39334b == dVar.f39334b && Intrinsics.a(this.f39335c, dVar.f39335c);
    }

    public int hashCode() {
        return (((this.f39333a.hashCode() * 31) + androidx.privacysandbox.ads.adservices.topics.d.a(this.f39334b)) * 31) + this.f39335c.hashCode();
    }

    @NotNull
    public String toString() {
        String str = this.f39333a;
        long j10 = this.f39334b;
        String str2 = this.f39335c;
        return "MfUserRacePrize(type=" + str + ", amount=" + j10 + ", currency=" + str2 + ")";
    }
}
