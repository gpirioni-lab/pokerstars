package td;

import androidx.privacysandbox.ads.adservices.topics.d;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sk.y;

public final class c {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f28397a;

    /* renamed from: b  reason: collision with root package name */
    private final long f28398b;

    /* renamed from: c  reason: collision with root package name */
    private final long f28399c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final String f28400d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final String f28401e;

    /* renamed from: f  reason: collision with root package name */
    private Long f28402f;

    public c(@NotNull String str, long j10, long j11, @NotNull String str2, @NotNull String str3, Long l10) {
        this.f28397a = str;
        this.f28398b = j10;
        this.f28399c = j11;
        this.f28400d = str2;
        this.f28401e = str3;
        this.f28402f = l10;
    }

    @NotNull
    public final Map<String, Object> a() {
        Map<String, Object> m10 = n0.m(y.a(WebComponentsConstants.GAME, this.f28397a), y.a("gType", Long.valueOf(this.f28398b)), y.a("vType", Long.valueOf(this.f28399c)), y.a("provider", this.f28400d), y.a("categoryId", this.f28401e));
        Long l10 = this.f28402f;
        if (l10 != null) {
            m10.put("time", Long.valueOf(System.currentTimeMillis() - l10.longValue()));
        }
        return m10;
    }

    public final long b() {
        return this.f28398b;
    }

    @NotNull
    public final String c() {
        return this.f28400d;
    }

    public final long d() {
        return this.f28399c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.a(this.f28397a, cVar.f28397a) && this.f28398b == cVar.f28398b && this.f28399c == cVar.f28399c && Intrinsics.a(this.f28400d, cVar.f28400d) && Intrinsics.a(this.f28401e, cVar.f28401e) && Intrinsics.a(this.f28402f, cVar.f28402f);
    }

    public int hashCode() {
        int hashCode = ((((((((this.f28397a.hashCode() * 31) + d.a(this.f28398b)) * 31) + d.a(this.f28399c)) * 31) + this.f28400d.hashCode()) * 31) + this.f28401e.hashCode()) * 31;
        Long l10 = this.f28402f;
        return hashCode + (l10 == null ? 0 : l10.hashCode());
    }

    @NotNull
    public String toString() {
        String str = this.f28397a;
        long j10 = this.f28398b;
        long j11 = this.f28399c;
        String str2 = this.f28400d;
        String str3 = this.f28401e;
        Long l10 = this.f28402f;
        return "MfCasinoGameInformation(game=" + str + ", gType=" + j10 + ", vType=" + j11 + ", provider=" + str2 + ", categoryId=" + str3 + ", tappedTime=" + l10 + ")";
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(String str, long j10, long j11, String str2, String str3, Long l10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, j10, j11, str2, str3, (i10 & 32) != 0 ? null : l10);
    }
}
