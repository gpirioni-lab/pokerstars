package ym;

import kotlin.jvm.internal.Intrinsics;
import nm.b;
import org.jetbrains.annotations.NotNull;

public final class s<T> {

    /* renamed from: a  reason: collision with root package name */
    private final T f47031a;

    /* renamed from: b  reason: collision with root package name */
    private final T f47032b;

    /* renamed from: c  reason: collision with root package name */
    private final T f47033c;

    /* renamed from: d  reason: collision with root package name */
    private final T f47034d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final String f47035e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final b f47036f;

    public s(T t10, T t11, T t12, T t13, @NotNull String str, @NotNull b bVar) {
        this.f47031a = t10;
        this.f47032b = t11;
        this.f47033c = t12;
        this.f47034d = t13;
        this.f47035e = str;
        this.f47036f = bVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return Intrinsics.a(this.f47031a, sVar.f47031a) && Intrinsics.a(this.f47032b, sVar.f47032b) && Intrinsics.a(this.f47033c, sVar.f47033c) && Intrinsics.a(this.f47034d, sVar.f47034d) && Intrinsics.a(this.f47035e, sVar.f47035e) && Intrinsics.a(this.f47036f, sVar.f47036f);
    }

    public int hashCode() {
        T t10 = this.f47031a;
        int i10 = 0;
        int hashCode = (t10 == null ? 0 : t10.hashCode()) * 31;
        T t11 = this.f47032b;
        int hashCode2 = (hashCode + (t11 == null ? 0 : t11.hashCode())) * 31;
        T t12 = this.f47033c;
        int hashCode3 = (hashCode2 + (t12 == null ? 0 : t12.hashCode())) * 31;
        T t13 = this.f47034d;
        if (t13 != null) {
            i10 = t13.hashCode();
        }
        return ((((hashCode3 + i10) * 31) + this.f47035e.hashCode()) * 31) + this.f47036f.hashCode();
    }

    @NotNull
    public String toString() {
        return "IncompatibleVersionErrorData(actualVersion=" + this.f47031a + ", compilerVersion=" + this.f47032b + ", languageVersion=" + this.f47033c + ", expectedVersion=" + this.f47034d + ", filePath=" + this.f47035e + ", classId=" + this.f47036f + ')';
    }
}
