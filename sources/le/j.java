package le;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class j {
    @SerializedName("uriBase")
    @Expose

    /* renamed from: a  reason: collision with root package name */
    private String f26889a;
    @SerializedName("uriCoin")
    @Expose

    /* renamed from: b  reason: collision with root package name */
    private String f26890b;
    @SerializedName("title")
    @Expose

    /* renamed from: c  reason: collision with root package name */
    private String f26891c;
    @SerializedName("secondaryTitle")
    @Expose

    /* renamed from: d  reason: collision with root package name */
    private String f26892d;
    @SerializedName("iconLeft")
    @Expose

    /* renamed from: e  reason: collision with root package name */
    private r f26893e;
    @SerializedName("iconRight")
    @Expose

    /* renamed from: f  reason: collision with root package name */
    private r f26894f;
    @SerializedName("tag")
    @Expose

    /* renamed from: g  reason: collision with root package name */
    private String f26895g;

    public j() {
        this((String) null, (String) null, (String) null, (String) null, (r) null, (r) null, (String) null, 127, (DefaultConstructorMarker) null);
    }

    public j(String str, String str2, String str3, String str4, r rVar, r rVar2, String str5) {
        this.f26889a = str;
        this.f26890b = str2;
        this.f26891c = str3;
        this.f26892d = str4;
        this.f26893e = rVar;
        this.f26894f = rVar2;
        this.f26895g = str5;
    }

    public final r a() {
        return this.f26893e;
    }

    public final r b() {
        return this.f26894f;
    }

    public final String c() {
        return this.f26892d;
    }

    public final String d() {
        return this.f26895g;
    }

    public final String e() {
        return this.f26891c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Intrinsics.a(this.f26889a, jVar.f26889a) && Intrinsics.a(this.f26890b, jVar.f26890b) && Intrinsics.a(this.f26891c, jVar.f26891c) && Intrinsics.a(this.f26892d, jVar.f26892d) && Intrinsics.a(this.f26893e, jVar.f26893e) && Intrinsics.a(this.f26894f, jVar.f26894f) && Intrinsics.a(this.f26895g, jVar.f26895g);
    }

    public final String f() {
        return this.f26889a;
    }

    public final String g() {
        return this.f26890b;
    }

    public int hashCode() {
        String str = this.f26889a;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f26890b;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f26891c;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f26892d;
        int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        r rVar = this.f26893e;
        int hashCode5 = (hashCode4 + (rVar == null ? 0 : rVar.hashCode())) * 31;
        r rVar2 = this.f26894f;
        int hashCode6 = (hashCode5 + (rVar2 == null ? 0 : rVar2.hashCode())) * 31;
        String str5 = this.f26895g;
        if (str5 != null) {
            i10 = str5.hashCode();
        }
        return hashCode6 + i10;
    }

    @NotNull
    public String toString() {
        String str = this.f26889a;
        String str2 = this.f26890b;
        String str3 = this.f26891c;
        String str4 = this.f26892d;
        r rVar = this.f26893e;
        r rVar2 = this.f26894f;
        String str5 = this.f26895g;
        return "Custom(uriBase=" + str + ", uriCoin=" + str2 + ", title=" + str3 + ", secondaryTitle=" + str4 + ", iconLeft=" + rVar + ", iconRight=" + rVar2 + ", tag=" + str5 + ")";
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ j(java.lang.String r7, java.lang.String r8, java.lang.String r9, java.lang.String r10, le.r r11, le.r r12, java.lang.String r13, int r14, kotlin.jvm.internal.DefaultConstructorMarker r15) {
        /*
            r6 = this;
            r15 = r14 & 1
            r0 = 0
            if (r15 == 0) goto L_0x0007
            r15 = r0
            goto L_0x0008
        L_0x0007:
            r15 = r7
        L_0x0008:
            r7 = r14 & 2
            if (r7 == 0) goto L_0x000e
            r1 = r0
            goto L_0x000f
        L_0x000e:
            r1 = r8
        L_0x000f:
            r7 = r14 & 4
            if (r7 == 0) goto L_0x0015
            r2 = r0
            goto L_0x0016
        L_0x0015:
            r2 = r9
        L_0x0016:
            r7 = r14 & 8
            if (r7 == 0) goto L_0x001c
            r3 = r0
            goto L_0x001d
        L_0x001c:
            r3 = r10
        L_0x001d:
            r7 = r14 & 16
            if (r7 == 0) goto L_0x0023
            r4 = r0
            goto L_0x0024
        L_0x0023:
            r4 = r11
        L_0x0024:
            r7 = r14 & 32
            if (r7 == 0) goto L_0x002a
            r5 = r0
            goto L_0x002b
        L_0x002a:
            r5 = r12
        L_0x002b:
            r7 = r14 & 64
            if (r7 == 0) goto L_0x0031
            r14 = r0
            goto L_0x0032
        L_0x0031:
            r14 = r13
        L_0x0032:
            r7 = r6
            r8 = r15
            r9 = r1
            r10 = r2
            r11 = r3
            r12 = r4
            r13 = r5
            r7.<init>(r8, r9, r10, r11, r12, r13, r14)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: le.j.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, le.r, le.r, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
