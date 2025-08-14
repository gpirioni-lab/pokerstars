package le;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class v {
    @SerializedName("jackpotId")
    @NotNull
    @Expose

    /* renamed from: a  reason: collision with root package name */
    private final String f27024a;
    @SerializedName("name")
    @NotNull
    @Expose

    /* renamed from: b  reason: collision with root package name */
    private final String f27025b;
    @SerializedName("pots")
    @NotNull
    @Expose

    /* renamed from: c  reason: collision with root package name */
    private final List<e0> f27026c;
    @SerializedName("brands")
    @NotNull
    @Expose

    /* renamed from: d  reason: collision with root package name */
    private final List<String> f27027d;
    @SerializedName("version")
    @Expose

    /* renamed from: e  reason: collision with root package name */
    private final int f27028e;
    @SerializedName("games")
    @NotNull
    @Expose

    /* renamed from: f  reason: collision with root package name */
    private final List<String> f27029f;

    @NotNull
    public final List<e0> a() {
        return this.f27026c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return Intrinsics.a(this.f27024a, vVar.f27024a) && Intrinsics.a(this.f27025b, vVar.f27025b) && Intrinsics.a(this.f27026c, vVar.f27026c) && Intrinsics.a(this.f27027d, vVar.f27027d) && this.f27028e == vVar.f27028e && Intrinsics.a(this.f27029f, vVar.f27029f);
    }

    public int hashCode() {
        return (((((((((this.f27024a.hashCode() * 31) + this.f27025b.hashCode()) * 31) + this.f27026c.hashCode()) * 31) + this.f27027d.hashCode()) * 31) + this.f27028e) * 31) + this.f27029f.hashCode();
    }

    @NotNull
    public String toString() {
        String str = this.f27024a;
        String str2 = this.f27025b;
        List<e0> list = this.f27026c;
        List<String> list2 = this.f27027d;
        int i10 = this.f27028e;
        List<String> list3 = this.f27029f;
        return "JackpotMustGoResult(jackpotId=" + str + ", name=" + str2 + ", pots=" + list + ", brands=" + list2 + ", version=" + i10 + ", games=" + list3 + ")";
    }
}
