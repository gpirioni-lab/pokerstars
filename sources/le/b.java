package le;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class b {
    @SerializedName("uuid")
    @Expose

    /* renamed from: a  reason: collision with root package name */
    private String f26824a;
    @SerializedName("style")
    @Expose

    /* renamed from: b  reason: collision with root package name */
    private String f26825b;

    public b() {
        this((String) null, (String) null, 3, (DefaultConstructorMarker) null);
    }

    public b(String str, String str2) {
        this.f26824a = str;
        this.f26825b = str2;
    }

    public final String a() {
        return this.f26825b;
    }

    public final String b() {
        return this.f26824a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.a(this.f26824a, bVar.f26824a) && Intrinsics.a(this.f26825b, bVar.f26825b);
    }

    public int hashCode() {
        String str = this.f26824a;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f26825b;
        if (str2 != null) {
            i10 = str2.hashCode();
        }
        return hashCode + i10;
    }

    @NotNull
    public String toString() {
        String str = this.f26824a;
        String str2 = this.f26825b;
        return "AutoDivider(uuid=" + str + ", style=" + str2 + ")";
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(String str, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2);
    }
}
