package le;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class q {
    @SerializedName("access_token")
    @Expose

    /* renamed from: a  reason: collision with root package name */
    private String f26996a;
    @SerializedName("refresh_token")
    @Expose

    /* renamed from: b  reason: collision with root package name */
    private String f26997b;
    @SerializedName("expires_in")
    @Expose

    /* renamed from: c  reason: collision with root package name */
    private Long f26998c;

    public q() {
        this((String) null, (String) null, (Long) null, 7, (DefaultConstructorMarker) null);
    }

    public q(String str, String str2, Long l10) {
        this.f26996a = str;
        this.f26997b = str2;
        this.f26998c = l10;
    }

    public final String a() {
        return this.f26996a;
    }

    public final Long b() {
        return this.f26998c;
    }

    public final String c() {
        return this.f26997b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return Intrinsics.a(this.f26996a, qVar.f26996a) && Intrinsics.a(this.f26997b, qVar.f26997b) && Intrinsics.a(this.f26998c, qVar.f26998c);
    }

    public int hashCode() {
        String str = this.f26996a;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f26997b;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l10 = this.f26998c;
        if (l10 != null) {
            i10 = l10.hashCode();
        }
        return hashCode2 + i10;
    }

    @NotNull
    public String toString() {
        String str = this.f26996a;
        String str2 = this.f26997b;
        Long l10 = this.f26998c;
        return "IDPTokenResponse(acccessToken=" + str + ", refreshToken=" + str2 + ", expiresIn=" + l10 + ")";
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q(String str, String str2, Long l10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : l10);
    }
}
