package le;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class u {
    @SerializedName("success")
    @Expose

    /* renamed from: a  reason: collision with root package name */
    private final boolean f27013a;
    @SerializedName("result")
    @NotNull
    @Expose

    /* renamed from: b  reason: collision with root package name */
    private final t f27014b;

    @NotNull
    public final t a() {
        return this.f27014b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return this.f27013a == uVar.f27013a && Intrinsics.a(this.f27014b, uVar.f27014b);
    }

    public int hashCode() {
        boolean z10 = this.f27013a;
        if (z10) {
            z10 = true;
        }
        return ((z10 ? 1 : 0) * true) + this.f27014b.hashCode();
    }

    @NotNull
    public String toString() {
        boolean z10 = this.f27013a;
        t tVar = this.f27014b;
        return "JackpotMustGoResponse(success=" + z10 + ", result=" + tVar + ")";
    }
}
