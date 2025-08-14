package fn;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class a<T> {

    /* renamed from: a  reason: collision with root package name */
    private final T f41593a;

    /* renamed from: b  reason: collision with root package name */
    private final T f41594b;

    public a(T t10, T t11) {
        this.f41593a = t10;
        this.f41594b = t11;
    }

    public final T a() {
        return this.f41593a;
    }

    public final T b() {
        return this.f41594b;
    }

    public final T c() {
        return this.f41593a;
    }

    public final T d() {
        return this.f41594b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.a(this.f41593a, aVar.f41593a) && Intrinsics.a(this.f41594b, aVar.f41594b);
    }

    public int hashCode() {
        T t10 = this.f41593a;
        int i10 = 0;
        int hashCode = (t10 == null ? 0 : t10.hashCode()) * 31;
        T t11 = this.f41594b;
        if (t11 != null) {
            i10 = t11.hashCode();
        }
        return hashCode + i10;
    }

    @NotNull
    public String toString() {
        return "ApproximationBounds(lower=" + this.f41593a + ", upper=" + this.f41594b + ')';
    }
}
