package le;

import com.google.gson.JsonElement;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class k {
    @SerializedName("sn")
    @Expose

    /* renamed from: a  reason: collision with root package name */
    private String f26898a;
    @SerializedName("visibility")
    @Expose

    /* renamed from: b  reason: collision with root package name */
    private JsonElement f26899b;
    @SerializedName("catId")
    @Expose

    /* renamed from: c  reason: collision with root package name */
    private String f26900c;
    @SerializedName("title")
    @Expose

    /* renamed from: d  reason: collision with root package name */
    private String f26901d;
    @SerializedName("mode")
    @Expose

    /* renamed from: e  reason: collision with root package name */
    private String f26902e;
    @SerializedName("useParent")
    @Expose

    /* renamed from: f  reason: collision with root package name */
    private Boolean f26903f;
    @SerializedName("copyOf")
    @Expose

    /* renamed from: g  reason: collision with root package name */
    private String f26904g;
    @SerializedName("id_prefix")
    @Expose

    /* renamed from: h  reason: collision with root package name */
    private String f26905h;

    public final String a() {
        return this.f26900c;
    }

    public final String b() {
        return this.f26904g;
    }

    public final String c() {
        return this.f26905h;
    }

    public final String d() {
        return this.f26902e;
    }

    public final String e() {
        return this.f26898a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return Intrinsics.a(this.f26898a, kVar.f26898a) && Intrinsics.a(this.f26899b, kVar.f26899b) && Intrinsics.a(this.f26900c, kVar.f26900c) && Intrinsics.a(this.f26901d, kVar.f26901d) && Intrinsics.a(this.f26902e, kVar.f26902e) && Intrinsics.a(this.f26903f, kVar.f26903f) && Intrinsics.a(this.f26904g, kVar.f26904g) && Intrinsics.a(this.f26905h, kVar.f26905h);
    }

    public final String f() {
        return this.f26901d;
    }

    public final Boolean g() {
        return this.f26903f;
    }

    public final JsonElement h() {
        return this.f26899b;
    }

    public int hashCode() {
        String str = this.f26898a;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        JsonElement jsonElement = this.f26899b;
        int hashCode2 = (hashCode + (jsonElement == null ? 0 : jsonElement.hashCode())) * 31;
        String str2 = this.f26900c;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f26901d;
        int hashCode4 = (hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f26902e;
        int hashCode5 = (hashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool = this.f26903f;
        int hashCode6 = (hashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str5 = this.f26904g;
        int hashCode7 = (hashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f26905h;
        if (str6 != null) {
            i10 = str6.hashCode();
        }
        return hashCode7 + i10;
    }

    @NotNull
    public String toString() {
        String str = this.f26898a;
        JsonElement jsonElement = this.f26899b;
        String str2 = this.f26900c;
        String str3 = this.f26901d;
        String str4 = this.f26902e;
        Boolean bool = this.f26903f;
        String str5 = this.f26904g;
        String str6 = this.f26905h;
        return "DeepLink(screenName=" + str + ", visibility=" + jsonElement + ", catId=" + str2 + ", title=" + str3 + ", mode=" + str4 + ", useParent=" + bool + ", copyOf=" + str5 + ", idPrefix=" + str6 + ")";
    }
}
