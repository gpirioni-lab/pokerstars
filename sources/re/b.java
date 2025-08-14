package re;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class b {
    @SerializedName("filters")
    @NotNull
    @Expose

    /* renamed from: a  reason: collision with root package name */
    private final List<a> f27856a;

    public b() {
        this((List) null, 1, (DefaultConstructorMarker) null);
    }

    public b(@NotNull List<a> list) {
        this.f27856a = list;
    }

    @NotNull
    public final List<a> a() {
        return this.f27856a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && Intrinsics.a(this.f27856a, ((b) obj).f27856a);
    }

    public int hashCode() {
        return this.f27856a.hashCode();
    }

    @NotNull
    public String toString() {
        List<a> list = this.f27856a;
        return "WizardQuery(filters=" + list + ")";
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? new ArrayList() : list);
    }
}
