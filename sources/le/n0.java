package le;

import com.pokerstars.mpsrv.RegionDescription;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class n0 {

    /* renamed from: a  reason: collision with root package name */
    private final String f26963a;

    /* renamed from: b  reason: collision with root package name */
    private final String f26964b;

    /* renamed from: c  reason: collision with root package name */
    private final String f26965c;

    public n0(String str, String str2, String str3) {
        this.f26963a = str;
        this.f26964b = str2;
        this.f26965c = str3;
    }

    public final String a() {
        return this.f26963a;
    }

    public final String b() {
        return this.f26965c;
    }

    public final String c() {
        return this.f26964b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n0)) {
            return false;
        }
        n0 n0Var = (n0) obj;
        return Intrinsics.a(this.f26963a, n0Var.f26963a) && Intrinsics.a(this.f26964b, n0Var.f26964b) && Intrinsics.a(this.f26965c, n0Var.f26965c);
    }

    public int hashCode() {
        String str = this.f26963a;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f26964b;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f26965c;
        if (str3 != null) {
            i10 = str3.hashCode();
        }
        return hashCode2 + i10;
    }

    @NotNull
    public String toString() {
        String str = this.f26963a;
        String str2 = this.f26964b;
        String str3 = this.f26965c;
        return "Region(code=" + str + ", name=" + str2 + ", countryCode=" + str3 + ")";
    }

    public n0(@NotNull RegionDescription regionDescription) {
        this(regionDescription.getRegionCode(), regionDescription.getName(), regionDescription.getCountryCode());
    }
}
