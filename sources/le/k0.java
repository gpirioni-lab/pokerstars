package le;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class k0 {
    @SerializedName("code")
    @NotNull
    @Expose

    /* renamed from: a  reason: collision with root package name */
    private String f26906a;
    @SerializedName("name")
    @NotNull
    @Expose

    /* renamed from: b  reason: collision with root package name */
    private String f26907b;

    public k0(@NotNull String str, @NotNull String str2) {
        this.f26906a = str;
        this.f26907b = str2;
    }

    @NotNull
    public final String a() {
        return this.f26906a;
    }

    @NotNull
    public final String b() {
        return this.f26907b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k0)) {
            return false;
        }
        k0 k0Var = (k0) obj;
        return Intrinsics.a(this.f26906a, k0Var.f26906a) && Intrinsics.a(this.f26907b, k0Var.f26907b);
    }

    public int hashCode() {
        return (this.f26906a.hashCode() * 31) + this.f26907b.hashCode();
    }

    @NotNull
    public String toString() {
        String str = this.f26906a;
        String str2 = this.f26907b;
        return "Province(code=" + str + ", name=" + str2 + ")";
    }
}
