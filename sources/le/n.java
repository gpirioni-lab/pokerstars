package le;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class n {
    @SerializedName("uri")
    @Expose

    /* renamed from: a  reason: collision with root package name */
    private final String f26957a;
    @SerializedName("title")
    @Expose

    /* renamed from: b  reason: collision with root package name */
    private final String f26958b;
    @SerializedName("pageId")
    @Expose

    /* renamed from: c  reason: collision with root package name */
    private final String f26959c;
    @SerializedName("catId")
    @Expose

    /* renamed from: d  reason: collision with root package name */
    private String f26960d;
    @SerializedName("visibility")
    @Expose

    /* renamed from: e  reason: collision with root package name */
    private final boolean f26961e;
    @SerializedName("hidden")
    @Expose

    /* renamed from: f  reason: collision with root package name */
    private final boolean f26962f;

    public n() {
        this((String) null, (String) null, (String) null, (String) null, false, false, 63, (DefaultConstructorMarker) null);
    }

    public n(String str, String str2, String str3, String str4, boolean z10, boolean z11) {
        this.f26957a = str;
        this.f26958b = str2;
        this.f26959c = str3;
        this.f26960d = str4;
        this.f26961e = z10;
        this.f26962f = z11;
    }

    public final String a() {
        return this.f26960d;
    }

    public final boolean b() {
        return this.f26962f;
    }

    public final String c() {
        return this.f26959c;
    }

    public final String d() {
        return this.f26958b;
    }

    public final String e() {
        return this.f26957a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return Intrinsics.a(this.f26957a, nVar.f26957a) && Intrinsics.a(this.f26958b, nVar.f26958b) && Intrinsics.a(this.f26959c, nVar.f26959c) && Intrinsics.a(this.f26960d, nVar.f26960d) && this.f26961e == nVar.f26961e && this.f26962f == nVar.f26962f;
    }

    public final boolean f() {
        return this.f26961e;
    }

    public int hashCode() {
        String str = this.f26957a;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f26958b;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f26959c;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f26960d;
        if (str4 != null) {
            i10 = str4.hashCode();
        }
        int i11 = (hashCode3 + i10) * 31;
        boolean z10 = this.f26961e;
        boolean z11 = true;
        if (z10) {
            z10 = true;
        }
        int i12 = (i11 + (z10 ? 1 : 0)) * 31;
        boolean z12 = this.f26962f;
        if (!z12) {
            z11 = z12;
        }
        return i12 + (z11 ? 1 : 0);
    }

    @NotNull
    public String toString() {
        String str = this.f26957a;
        String str2 = this.f26958b;
        String str3 = this.f26959c;
        String str4 = this.f26960d;
        boolean z10 = this.f26961e;
        boolean z11 = this.f26962f;
        return "Detail(uri=" + str + ", title=" + str2 + ", pageId=" + str3 + ", catId=" + str4 + ", visibility=" + z10 + ", hidden=" + z11 + ")";
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ n(java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.String r8, boolean r9, boolean r10, int r11, kotlin.jvm.internal.DefaultConstructorMarker r12) {
        /*
            r4 = this;
            r12 = r11 & 1
            r0 = 0
            if (r12 == 0) goto L_0x0007
            r12 = r0
            goto L_0x0008
        L_0x0007:
            r12 = r5
        L_0x0008:
            r5 = r11 & 2
            if (r5 == 0) goto L_0x000e
            r1 = r0
            goto L_0x000f
        L_0x000e:
            r1 = r6
        L_0x000f:
            r5 = r11 & 4
            if (r5 == 0) goto L_0x0015
            r2 = r0
            goto L_0x0016
        L_0x0015:
            r2 = r7
        L_0x0016:
            r5 = r11 & 8
            if (r5 == 0) goto L_0x001b
            goto L_0x001c
        L_0x001b:
            r0 = r8
        L_0x001c:
            r5 = r11 & 16
            if (r5 == 0) goto L_0x0023
            r9 = 1
            r3 = 1
            goto L_0x0024
        L_0x0023:
            r3 = r9
        L_0x0024:
            r5 = r11 & 32
            if (r5 == 0) goto L_0x002b
            r10 = 0
            r11 = 0
            goto L_0x002c
        L_0x002b:
            r11 = r10
        L_0x002c:
            r5 = r4
            r6 = r12
            r7 = r1
            r8 = r2
            r9 = r0
            r10 = r3
            r5.<init>(r6, r7, r8, r9, r10, r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: le.n.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
