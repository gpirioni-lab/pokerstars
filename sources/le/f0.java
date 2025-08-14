package le;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class f0 {
    @SerializedName("current")
    @Expose

    /* renamed from: a  reason: collision with root package name */
    private final String f26864a;
    @SerializedName("periods")
    @Expose

    /* renamed from: b  reason: collision with root package name */
    private final String f26865b;
    @SerializedName("target")
    @Expose

    /* renamed from: c  reason: collision with root package name */
    private final String f26866c;
    @SerializedName("started")
    @Expose

    /* renamed from: d  reason: collision with root package name */
    private final String f26867d;
    @SerializedName("ended")
    @Expose

    /* renamed from: e  reason: collision with root package name */
    private final String f26868e;
    @SerializedName("won")
    @Expose

    /* renamed from: f  reason: collision with root package name */
    private final String f26869f;
    @SerializedName("hidden")
    @Expose

    /* renamed from: g  reason: collision with root package name */
    private final String f26870g;

    public final String a() {
        return this.f26864a;
    }

    public final String b() {
        return this.f26866c;
    }

    public final String c() {
        return this.f26869f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f0)) {
            return false;
        }
        f0 f0Var = (f0) obj;
        return Intrinsics.a(this.f26864a, f0Var.f26864a) && Intrinsics.a(this.f26865b, f0Var.f26865b) && Intrinsics.a(this.f26866c, f0Var.f26866c) && Intrinsics.a(this.f26867d, f0Var.f26867d) && Intrinsics.a(this.f26868e, f0Var.f26868e) && Intrinsics.a(this.f26869f, f0Var.f26869f) && Intrinsics.a(this.f26870g, f0Var.f26870g);
    }

    public int hashCode() {
        String str = this.f26864a;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f26865b;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f26866c;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f26867d;
        int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f26868e;
        int hashCode5 = (hashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f26869f;
        int hashCode6 = (hashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.f26870g;
        if (str7 != null) {
            i10 = str7.hashCode();
        }
        return hashCode6 + i10;
    }

    @NotNull
    public String toString() {
        String str = this.f26864a;
        String str2 = this.f26865b;
        String str3 = this.f26866c;
        String str4 = this.f26867d;
        String str5 = this.f26868e;
        String str6 = this.f26869f;
        String str7 = this.f26870g;
        return "MfTime(current=" + str + ", periods=" + str2 + ", target=" + str3 + ", started=" + str4 + ", ended=" + str5 + ", won=" + str6 + ", hidden=" + str7 + ")";
    }
}
