package b9;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\n\u001a\u0004\b\u000f\u0010\f¨\u0006\u0013"}, d2 = {"Lb9/d;", "", "", "toString", "", "hashCode", "other", "", "equals", "a", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "name", "b", "getVersion", "version", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "infra_release"}, k = 1, mv = {1, 6, 0})
public final class d {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f17369a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f17370b;

    public d(@NotNull String str, @NotNull String str2) {
        this.f17369a = str;
        this.f17370b = str2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.a(this.f17369a, dVar.f17369a) && Intrinsics.a(this.f17370b, dVar.f17370b);
    }

    public int hashCode() {
        return (this.f17369a.hashCode() * 31) + this.f17370b.hashCode();
    }

    @NotNull
    public String toString() {
        return "OtlpScope(name=" + this.f17369a + ", version=" + this.f17370b + ')';
    }
}
