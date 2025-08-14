package c5;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\r\u0010\u000b¨\u0006\u0011"}, d2 = {"Lc5/e;", "", "", "toString", "", "hashCode", "other", "", "equals", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "name", "b", "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "apollo-api"}, k = 1, mv = {1, 5, 1})
public final class e {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f8525a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f8526b;

    public e(@NotNull String str, @NotNull String str2) {
        this.f8525a = str;
        this.f8526b = str2;
    }

    @NotNull
    public final String a() {
        return this.f8525a;
    }

    @NotNull
    public final String b() {
        return this.f8526b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.a(this.f8525a, eVar.f8525a) && Intrinsics.a(this.f8526b, eVar.f8526b);
    }

    public int hashCode() {
        return (this.f8525a.hashCode() * 31) + this.f8526b.hashCode();
    }

    @NotNull
    public String toString() {
        return "HttpHeader(name=" + this.f8525a + ", value=" + this.f8526b + ')';
    }
}
