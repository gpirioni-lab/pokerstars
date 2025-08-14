package sk;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class x<A, B, C> implements Serializable {

    /* renamed from: a  reason: collision with root package name */
    private final A f39800a;

    /* renamed from: b  reason: collision with root package name */
    private final B f39801b;

    /* renamed from: c  reason: collision with root package name */
    private final C f39802c;

    public x(A a10, B b10, C c10) {
        this.f39800a = a10;
        this.f39801b = b10;
        this.f39802c = c10;
    }

    public final A a() {
        return this.f39800a;
    }

    public final B b() {
        return this.f39801b;
    }

    public final C c() {
        return this.f39802c;
    }

    public final A d() {
        return this.f39800a;
    }

    public final B e() {
        return this.f39801b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return Intrinsics.a(this.f39800a, xVar.f39800a) && Intrinsics.a(this.f39801b, xVar.f39801b) && Intrinsics.a(this.f39802c, xVar.f39802c);
    }

    public final C f() {
        return this.f39802c;
    }

    public int hashCode() {
        A a10 = this.f39800a;
        int i10 = 0;
        int hashCode = (a10 == null ? 0 : a10.hashCode()) * 31;
        B b10 = this.f39801b;
        int hashCode2 = (hashCode + (b10 == null ? 0 : b10.hashCode())) * 31;
        C c10 = this.f39802c;
        if (c10 != null) {
            i10 = c10.hashCode();
        }
        return hashCode2 + i10;
    }

    @NotNull
    public String toString() {
        return '(' + this.f39800a + ", " + this.f39801b + ", " + this.f39802c + ')';
    }
}
