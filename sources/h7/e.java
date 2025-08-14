package h7;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\b\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00018\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000f¨\u0006\u0013"}, d2 = {"Lh7/e;", "", "", "toString", "", "hashCode", "other", "", "equals", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "propertyName", "b", "Ljava/lang/Object;", "()Ljava/lang/Object;", "propertyValue", "<init>", "(Ljava/lang/String;Ljava/lang/Object;)V", "infra_release"}, k = 1, mv = {1, 6, 0})
public final class e {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f11612a;

    /* renamed from: b  reason: collision with root package name */
    private final Object f11613b;

    public e(@NotNull String str, Object obj) {
        this.f11612a = str;
        this.f11613b = obj;
    }

    @NotNull
    public final String a() {
        return this.f11612a;
    }

    public final Object b() {
        return this.f11613b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.a(this.f11612a, eVar.f11612a) && Intrinsics.a(this.f11613b, eVar.f11613b);
    }

    public int hashCode() {
        int hashCode = this.f11612a.hashCode() * 31;
        Object obj = this.f11613b;
        return hashCode + (obj == null ? 0 : obj.hashCode());
    }

    @NotNull
    public String toString() {
        return "EventProperty(propertyName=" + this.f11612a + ", propertyValue=" + this.f11613b + ')';
    }
}
