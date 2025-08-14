package kotlin.collections;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class IndexedValue<T> {

    /* renamed from: a  reason: collision with root package name */
    private final int f39066a;

    /* renamed from: b  reason: collision with root package name */
    private final T f39067b;

    public IndexedValue(int i10, T t10) {
        this.f39066a = i10;
        this.f39067b = t10;
    }

    public final int a() {
        return this.f39066a;
    }

    public final T b() {
        return this.f39067b;
    }

    public final int c() {
        return this.f39066a;
    }

    public final T d() {
        return this.f39067b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IndexedValue)) {
            return false;
        }
        IndexedValue indexedValue = (IndexedValue) obj;
        return this.f39066a == indexedValue.f39066a && Intrinsics.a(this.f39067b, indexedValue.f39067b);
    }

    public int hashCode() {
        int i10 = this.f39066a * 31;
        T t10 = this.f39067b;
        return i10 + (t10 == null ? 0 : t10.hashCode());
    }

    @NotNull
    public String toString() {
        return "IndexedValue(index=" + this.f39066a + ", value=" + this.f39067b + ')';
    }
}
