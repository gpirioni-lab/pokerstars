package le;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class v0 {
    @SerializedName("maxtiles")
    @Expose

    /* renamed from: a  reason: collision with root package name */
    private int f27030a;
    @SerializedName("mod")
    @Expose

    /* renamed from: b  reason: collision with root package name */
    private int f27031b;
    @SerializedName("start")
    @Expose

    /* renamed from: c  reason: collision with root package name */
    private String f27032c;
    @SerializedName("end")
    @Expose

    /* renamed from: d  reason: collision with root package name */
    private String f27033d;

    public v0() {
        this(0, 0, (String) null, (String) null, 15, (DefaultConstructorMarker) null);
    }

    public v0(int i10, int i11, String str, String str2) {
        this.f27030a = i10;
        this.f27031b = i11;
        this.f27032c = str;
        this.f27033d = str2;
    }

    public final String a() {
        return this.f27033d;
    }

    public final int b() {
        return this.f27030a;
    }

    public final int c() {
        return this.f27031b;
    }

    public final String d() {
        return this.f27032c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v0)) {
            return false;
        }
        v0 v0Var = (v0) obj;
        return this.f27030a == v0Var.f27030a && this.f27031b == v0Var.f27031b && Intrinsics.a(this.f27032c, v0Var.f27032c) && Intrinsics.a(this.f27033d, v0Var.f27033d);
    }

    public int hashCode() {
        int i10 = ((this.f27030a * 31) + this.f27031b) * 31;
        String str = this.f27032c;
        int i11 = 0;
        int hashCode = (i10 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f27033d;
        if (str2 != null) {
            i11 = str2.hashCode();
        }
        return hashCode + i11;
    }

    @NotNull
    public String toString() {
        int i10 = this.f27030a;
        int i11 = this.f27031b;
        String str = this.f27032c;
        String str2 = this.f27033d;
        return "VideoTilesConfig(maxTiles=" + i10 + ", mod=" + i11 + ", start=" + str + ", end=" + str2 + ")";
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v0(int i10, int i11, String str, String str2, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 0 : i10, (i12 & 2) != 0 ? 0 : i11, (i12 & 4) != 0 ? null : str, (i12 & 8) != 0 ? null : str2);
    }
}
