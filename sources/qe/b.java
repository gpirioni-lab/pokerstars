package qe;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class b {

    /* renamed from: a  reason: collision with root package name */
    private final String f27751a;

    /* renamed from: b  reason: collision with root package name */
    private String f27752b;

    /* renamed from: c  reason: collision with root package name */
    private final String f27753c;

    /* renamed from: d  reason: collision with root package name */
    private final String f27754d;

    /* renamed from: e  reason: collision with root package name */
    private final String f27755e;

    /* renamed from: f  reason: collision with root package name */
    private final String f27756f;

    public b(String str, String str2, String str3, String str4, String str5, String str6) {
        this.f27751a = str;
        this.f27752b = str2;
        this.f27753c = str3;
        this.f27754d = str4;
        this.f27755e = str5;
        this.f27756f = str6;
    }

    public final String a() {
        return this.f27751a;
    }

    public final String b() {
        return this.f27752b;
    }

    public final String c() {
        return this.f27754d;
    }

    public final String d() {
        return this.f27753c;
    }

    public final String e() {
        return this.f27756f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.a(this.f27751a, bVar.f27751a) && Intrinsics.a(this.f27752b, bVar.f27752b) && Intrinsics.a(this.f27753c, bVar.f27753c) && Intrinsics.a(this.f27754d, bVar.f27754d) && Intrinsics.a(this.f27755e, bVar.f27755e) && Intrinsics.a(this.f27756f, bVar.f27756f);
    }

    public final void f(String str) {
        this.f27752b = str;
    }

    public int hashCode() {
        String str = this.f27751a;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f27752b;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f27753c;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f27754d;
        int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f27755e;
        int hashCode5 = (hashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f27756f;
        if (str6 != null) {
            i10 = str6.hashCode();
        }
        return hashCode5 + i10;
    }

    @NotNull
    public String toString() {
        String str = this.f27751a;
        String str2 = this.f27752b;
        String str3 = this.f27753c;
        String str4 = this.f27754d;
        String str5 = this.f27755e;
        String str6 = this.f27756f;
        return "Bonus(code=" + str + ", image=" + str2 + ", name=" + str3 + ", info=" + str4 + ", termsTitle=" + str5 + ", terms=" + str6 + ")";
    }
}
