package le;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class e0 {
    @SerializedName("id")
    @Expose

    /* renamed from: a  reason: collision with root package name */
    private final Long f26848a;
    @SerializedName("key")
    @Expose

    /* renamed from: b  reason: collision with root package name */
    private final String f26849b;
    @SerializedName("name")
    @Expose

    /* renamed from: c  reason: collision with root package name */
    private final String f26850c;
    @SerializedName("type")
    @Expose

    /* renamed from: d  reason: collision with root package name */
    private final String f26851d;
    @SerializedName("state")
    @Expose

    /* renamed from: e  reason: collision with root package name */
    private final String f26852e;
    @SerializedName("amount")
    @Expose

    /* renamed from: f  reason: collision with root package name */
    private final String f26853f;
    @SerializedName("seedNextAmount")
    @Expose

    /* renamed from: g  reason: collision with root package name */
    private final String f26854g;
    @SerializedName("prevWinAmount")
    @Expose

    /* renamed from: h  reason: collision with root package name */
    private final String f26855h;
    @SerializedName("targetAmount")
    @Expose

    /* renamed from: i  reason: collision with root package name */
    private final String f26856i;
    @SerializedName("hotAmount")
    @Expose

    /* renamed from: j  reason: collision with root package name */
    private final String f26857j;
    @SerializedName("time")
    @Expose

    /* renamed from: k  reason: collision with root package name */
    private final f0 f26858k;
    @SerializedName("currency")
    @Expose

    /* renamed from: l  reason: collision with root package name */
    private final String f26859l;
    @SerializedName("currencySymbol")
    @Expose

    /* renamed from: m  reason: collision with root package name */
    private final String f26860m;

    public final String a() {
        return this.f26853f;
    }

    public final String b() {
        return this.f26859l;
    }

    public final String c() {
        return this.f26860m;
    }

    public final String d() {
        return this.f26855h;
    }

    public final String e() {
        return this.f26854g;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) obj;
        return Intrinsics.a(this.f26848a, e0Var.f26848a) && Intrinsics.a(this.f26849b, e0Var.f26849b) && Intrinsics.a(this.f26850c, e0Var.f26850c) && Intrinsics.a(this.f26851d, e0Var.f26851d) && Intrinsics.a(this.f26852e, e0Var.f26852e) && Intrinsics.a(this.f26853f, e0Var.f26853f) && Intrinsics.a(this.f26854g, e0Var.f26854g) && Intrinsics.a(this.f26855h, e0Var.f26855h) && Intrinsics.a(this.f26856i, e0Var.f26856i) && Intrinsics.a(this.f26857j, e0Var.f26857j) && Intrinsics.a(this.f26858k, e0Var.f26858k) && Intrinsics.a(this.f26859l, e0Var.f26859l) && Intrinsics.a(this.f26860m, e0Var.f26860m);
    }

    public final f0 f() {
        return this.f26858k;
    }

    public int hashCode() {
        Long l10 = this.f26848a;
        int i10 = 0;
        int hashCode = (l10 == null ? 0 : l10.hashCode()) * 31;
        String str = this.f26849b;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f26850c;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f26851d;
        int hashCode4 = (hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f26852e;
        int hashCode5 = (hashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f26853f;
        int hashCode6 = (hashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f26854g;
        int hashCode7 = (hashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.f26855h;
        int hashCode8 = (hashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.f26856i;
        int hashCode9 = (hashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.f26857j;
        int hashCode10 = (hashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        f0 f0Var = this.f26858k;
        int hashCode11 = (hashCode10 + (f0Var == null ? 0 : f0Var.hashCode())) * 31;
        String str10 = this.f26859l;
        int hashCode12 = (hashCode11 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.f26860m;
        if (str11 != null) {
            i10 = str11.hashCode();
        }
        return hashCode12 + i10;
    }

    @NotNull
    public String toString() {
        Long l10 = this.f26848a;
        String str = this.f26849b;
        String str2 = this.f26850c;
        String str3 = this.f26851d;
        String str4 = this.f26852e;
        String str5 = this.f26853f;
        String str6 = this.f26854g;
        String str7 = this.f26855h;
        String str8 = this.f26856i;
        String str9 = this.f26857j;
        f0 f0Var = this.f26858k;
        String str10 = this.f26859l;
        String str11 = this.f26860m;
        return "MfJackpotMustGo(id=" + l10 + ", key=" + str + ", name=" + str2 + ", type=" + str3 + ", state=" + str4 + ", amount=" + str5 + ", seedNextAmount=" + str6 + ", prevWinAmount=" + str7 + ", targetAmount=" + str8 + ", hotAmount=" + str9 + ", time=" + f0Var + ", currency=" + str10 + ", currencySymbol=" + str11 + ")";
    }
}
