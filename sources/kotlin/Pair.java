package kotlin;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class Pair<A, B> implements Serializable {

    /* renamed from: a  reason: collision with root package name */
    private final A f39063a;

    /* renamed from: b  reason: collision with root package name */
    private final B f39064b;

    public Pair(A a10, B b10) {
        this.f39063a = a10;
        this.f39064b = b10;
    }

    public final A a() {
        return this.f39063a;
    }

    public final B b() {
        return this.f39064b;
    }

    public final A c() {
        return this.f39063a;
    }

    public final B d() {
        return this.f39064b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Pair)) {
            return false;
        }
        Pair pair = (Pair) obj;
        return Intrinsics.a(this.f39063a, pair.f39063a) && Intrinsics.a(this.f39064b, pair.f39064b);
    }

    public int hashCode() {
        A a10 = this.f39063a;
        int i10 = 0;
        int hashCode = (a10 == null ? 0 : a10.hashCode()) * 31;
        B b10 = this.f39064b;
        if (b10 != null) {
            i10 = b10.hashCode();
        }
        return hashCode + i10;
    }

    @NotNull
    public String toString() {
        return '(' + this.f39063a + ", " + this.f39064b + ')';
    }
}
