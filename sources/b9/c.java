package b9;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\u0015\u001a\u00020\u0010¢\u0006\u0004\b\u0016\u0010\u0017J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0015\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Lb9/c;", "", "", "toString", "", "hashCode", "other", "", "equals", "", "Lb9/e;", "a", "Ljava/util/List;", "getScopeSpans", "()Ljava/util/List;", "scopeSpans", "Lb9/b;", "b", "Lb9/b;", "getResource", "()Lb9/b;", "resource", "<init>", "(Ljava/util/List;Lb9/b;)V", "infra_release"}, k = 1, mv = {1, 6, 0})
public final class c {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final List<e> f17367a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final b f17368b;

    public c(@NotNull List<e> list, @NotNull b bVar) {
        this.f17367a = list;
        this.f17368b = bVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.a(this.f17367a, cVar.f17367a) && Intrinsics.a(this.f17368b, cVar.f17368b);
    }

    public int hashCode() {
        return (this.f17367a.hashCode() * 31) + this.f17368b.hashCode();
    }

    @NotNull
    public String toString() {
        return "OtlpResourceSpan(scopeSpans=" + this.f17367a + ", resource=" + this.f17368b + ')';
    }
}
