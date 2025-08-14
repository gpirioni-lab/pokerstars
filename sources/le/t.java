package le;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class t {
    @SerializedName("jackpots")
    @NotNull
    @Expose

    /* renamed from: a  reason: collision with root package name */
    private final v f27007a;

    @NotNull
    public final v a() {
        return this.f27007a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof t) && Intrinsics.a(this.f27007a, ((t) obj).f27007a);
    }

    public int hashCode() {
        return this.f27007a.hashCode();
    }

    @NotNull
    public String toString() {
        v vVar = this.f27007a;
        return "JackPotsResult(jackpots=" + vVar + ")";
    }
}
