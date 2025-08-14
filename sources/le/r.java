package le;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class r {
    @SerializedName("uri")
    @Expose

    /* renamed from: a  reason: collision with root package name */
    private String f27003a;

    public r() {
        this((String) null, 1, (DefaultConstructorMarker) null);
    }

    public r(String str) {
        this.f27003a = str;
    }

    public final String a() {
        return this.f27003a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof r) && Intrinsics.a(this.f27003a, ((r) obj).f27003a);
    }

    public int hashCode() {
        String str = this.f27003a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    @NotNull
    public String toString() {
        String str = this.f27003a;
        return "Icon(uri=" + str + ")";
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r(String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str);
    }
}
