package le;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class w {
    @SerializedName("legal")
    @NotNull
    @Expose

    /* renamed from: a  reason: collision with root package name */
    private z f27034a;
    @SerializedName("md5")
    @Expose

    /* renamed from: b  reason: collision with root package name */
    private String f27035b;

    public w(@NotNull z zVar, String str) {
        this.f27034a = zVar;
        this.f27035b = str;
    }

    @NotNull
    public final z a() {
        return this.f27034a;
    }

    public final String b() {
        return this.f27035b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return Intrinsics.a(this.f27034a, wVar.f27034a) && Intrinsics.a(this.f27035b, wVar.f27035b);
    }

    public int hashCode() {
        int hashCode = this.f27034a.hashCode() * 31;
        String str = this.f27035b;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        z zVar = this.f27034a;
        String str = this.f27035b;
        return "LegalDoc(legal=" + zVar + ", md5=" + str + ")";
    }
}
