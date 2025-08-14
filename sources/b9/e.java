package b9;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\b\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u000e\u001a\u00020\t\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b\u0016\u0010\u0017J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u000e\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Lb9/e;", "", "", "toString", "", "hashCode", "other", "", "equals", "Lb9/d;", "a", "Lb9/d;", "getScope", "()Lb9/d;", "scope", "", "Lb9/f;", "b", "Ljava/util/List;", "getSpans", "()Ljava/util/List;", "spans", "<init>", "(Lb9/d;Ljava/util/List;)V", "infra_release"}, k = 1, mv = {1, 6, 0})
public final class e {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final d f17371a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final List<f> f17372b;

    public e(@NotNull d dVar, @NotNull List<f> list) {
        this.f17371a = dVar;
        this.f17372b = list;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.a(this.f17371a, eVar.f17371a) && Intrinsics.a(this.f17372b, eVar.f17372b);
    }

    public int hashCode() {
        return (this.f17371a.hashCode() * 31) + this.f17372b.hashCode();
    }

    @NotNull
    public String toString() {
        return "OtlpScopeSpan(scope=" + this.f17371a + ", spans=" + this.f17372b + ')';
    }
}
