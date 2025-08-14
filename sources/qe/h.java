package qe;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import wf.u0;

public final class h implements u0 {

    /* renamed from: a  reason: collision with root package name */
    private final int f27784a;

    /* renamed from: b  reason: collision with root package name */
    private final int f27785b;

    /* renamed from: c  reason: collision with root package name */
    private final String f27786c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f27787d;

    /* renamed from: e  reason: collision with root package name */
    private final boolean f27788e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final String f27789f;

    /* renamed from: g  reason: collision with root package name */
    private final boolean f27790g;

    public h(int i10, int i11, String str, boolean z10, boolean z11, @NotNull String str2, boolean z12) {
        this.f27784a = i10;
        this.f27785b = i11;
        this.f27786c = str;
        this.f27787d = z10;
        this.f27788e = z11;
        this.f27789f = str2;
        this.f27790g = z12;
    }

    @NotNull
    public final String a() {
        return this.f27789f;
    }

    public final boolean b() {
        return this.f27788e;
    }

    public final boolean c() {
        return this.f27790g;
    }

    public final boolean d() {
        return this.f27787d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f27784a == hVar.f27784a && this.f27785b == hVar.f27785b && Intrinsics.a(this.f27786c, hVar.f27786c) && this.f27787d == hVar.f27787d && this.f27788e == hVar.f27788e && Intrinsics.a(this.f27789f, hVar.f27789f) && this.f27790g == hVar.f27790g;
    }

    public int getMax() {
        return this.f27785b;
    }

    public int getMin() {
        return this.f27784a;
    }

    public String getPrefix() {
        return this.f27786c;
    }

    public int hashCode() {
        int i10 = ((this.f27784a * 31) + this.f27785b) * 31;
        String str = this.f27786c;
        int hashCode = (i10 + (str == null ? 0 : str.hashCode())) * 31;
        boolean z10 = this.f27787d;
        boolean z11 = true;
        if (z10) {
            z10 = true;
        }
        int i11 = (hashCode + (z10 ? 1 : 0)) * 31;
        boolean z12 = this.f27788e;
        if (z12) {
            z12 = true;
        }
        int hashCode2 = (((i11 + (z12 ? 1 : 0)) * 31) + this.f27789f.hashCode()) * 31;
        boolean z13 = this.f27790g;
        if (!z13) {
            z11 = z13;
        }
        return hashCode2 + (z11 ? 1 : 0);
    }

    @NotNull
    public String toString() {
        int i10 = this.f27784a;
        int i11 = this.f27785b;
        String str = this.f27786c;
        boolean z10 = this.f27787d;
        boolean z11 = this.f27788e;
        String str2 = this.f27789f;
        boolean z12 = this.f27790g;
        return "MfPostcodeValidationConfig(min=" + i10 + ", max=" + i11 + ", prefix=" + str + ", whitespaceSeparatorAllowed=" + z10 + ", hyphenSeparatorAllowed=" + z11 + ", allowedCharacters=" + str2 + ", trimWhitespace=" + z12 + ")";
    }
}
