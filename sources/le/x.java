package le;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class x {
    @SerializedName("accessToken")
    @Expose

    /* renamed from: a  reason: collision with root package name */
    private String f27036a;

    public x() {
        this((String) null, 1, (DefaultConstructorMarker) null);
    }

    public x(String str) {
        this.f27036a = str;
    }

    public final String a() {
        return this.f27036a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof x) && Intrinsics.a(this.f27036a, ((x) obj).f27036a);
    }

    public int hashCode() {
        String str = this.f27036a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    @NotNull
    public String toString() {
        String str = this.f27036a;
        return "LivePersonOAuthResponse(accessToken=" + str + ")";
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x(String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str);
    }
}
