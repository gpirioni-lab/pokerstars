package le;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class s0 {
    @SerializedName("token")
    @Expose

    /* renamed from: a  reason: collision with root package name */
    private String f27006a;

    public s0() {
        this((String) null, 1, (DefaultConstructorMarker) null);
    }

    public s0(String str) {
        this.f27006a = str;
    }

    public final String a() {
        return this.f27006a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof s0) && Intrinsics.a(this.f27006a, ((s0) obj).f27006a);
    }

    public int hashCode() {
        String str = this.f27006a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    @NotNull
    public String toString() {
        String str = this.f27006a;
        return "SumSubOAuthResponse(token=" + str + ")";
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s0(String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str);
    }
}
