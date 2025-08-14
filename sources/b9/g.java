package b9;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\b\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lb9/g;", "", "", "toString", "", "hashCode", "other", "", "equals", "", "Lb9/c;", "a", "Ljava/util/List;", "getResourceSpans", "()Ljava/util/List;", "resourceSpans", "<init>", "(Ljava/util/List;)V", "infra_release"}, k = 1, mv = {1, 6, 0})
public final class g {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final List<c> f17381a;

    public g(@NotNull List<c> list) {
        this.f17381a = list;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g) && Intrinsics.a(this.f17381a, ((g) obj).f17381a);
    }

    public int hashCode() {
        return this.f17381a.hashCode();
    }

    @NotNull
    public String toString() {
        return "OtlpTraceSpan(resourceSpans=" + this.f17381a + ')';
    }
}
