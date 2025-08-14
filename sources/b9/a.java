package b9;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u0013\u001a\u00020\u000e¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0013\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0016"}, d2 = {"Lb9/a;", "", "", "toString", "", "hashCode", "other", "", "equals", "a", "Ljava/lang/String;", "getKey", "()Ljava/lang/String;", "key", "Lb9/h;", "b", "Lb9/h;", "getValue", "()Lb9/h;", "value", "<init>", "(Ljava/lang/String;Lb9/h;)V", "infra_release"}, k = 1, mv = {1, 6, 0})
public final class a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f17364a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final h f17365b;

    public a(@NotNull String str, @NotNull h hVar) {
        this.f17364a = str;
        this.f17365b = hVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.a(this.f17364a, aVar.f17364a) && Intrinsics.a(this.f17365b, aVar.f17365b);
    }

    public int hashCode() {
        return (this.f17364a.hashCode() * 31) + this.f17365b.hashCode();
    }

    @NotNull
    public String toString() {
        return "OtlpAttribute(key=" + this.f17364a + ", value=" + this.f17365b + ')';
    }
}
