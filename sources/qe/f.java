package qe;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import wf.u0;

public final class f implements u0 {

    /* renamed from: a  reason: collision with root package name */
    private final int f27773a;

    /* renamed from: b  reason: collision with root package name */
    private final int f27774b;

    /* renamed from: c  reason: collision with root package name */
    private final String f27775c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final List<String> f27776d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final String f27777e;

    /* renamed from: f  reason: collision with root package name */
    private final Regex f27778f;

    public f(int i10, int i11, String str, @NotNull List<String> list, @NotNull String str2, Regex regex) {
        this.f27773a = i10;
        this.f27774b = i11;
        this.f27775c = str;
        this.f27776d = list;
        this.f27777e = str2;
        this.f27778f = regex;
    }

    @NotNull
    public final List<String> a() {
        return this.f27776d;
    }

    @NotNull
    public final String b() {
        return this.f27777e;
    }

    public final Regex c() {
        return this.f27778f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f27773a == fVar.f27773a && this.f27774b == fVar.f27774b && Intrinsics.a(this.f27775c, fVar.f27775c) && Intrinsics.a(this.f27776d, fVar.f27776d) && Intrinsics.a(this.f27777e, fVar.f27777e) && Intrinsics.a(this.f27778f, fVar.f27778f);
    }

    public int getMax() {
        return this.f27774b;
    }

    public int getMin() {
        return this.f27773a;
    }

    public String getPrefix() {
        return this.f27775c;
    }

    public int hashCode() {
        int i10 = ((this.f27773a * 31) + this.f27774b) * 31;
        String str = this.f27775c;
        int i11 = 0;
        int hashCode = (((((i10 + (str == null ? 0 : str.hashCode())) * 31) + this.f27776d.hashCode()) * 31) + this.f27777e.hashCode()) * 31;
        Regex regex = this.f27778f;
        if (regex != null) {
            i11 = regex.hashCode();
        }
        return hashCode + i11;
    }

    @NotNull
    public String toString() {
        int i10 = this.f27773a;
        int i11 = this.f27774b;
        String str = this.f27775c;
        List<String> list = this.f27776d;
        String str2 = this.f27777e;
        Regex regex = this.f27778f;
        return "MfFieldValidationConfig(min=" + i10 + ", max=" + i11 + ", prefix=" + str + ", charsets=" + list + ", forbidden=" + str2 + ", regex=" + regex + ")";
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f(int i10, int i11, String str, List list, String str2, Regex regex, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, i11, (i12 & 4) != 0 ? null : str, list, str2, regex);
    }
}
