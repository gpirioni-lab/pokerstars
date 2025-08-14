package rm;

import kotlin.jvm.internal.Intrinsics;
import nm.b;
import org.jetbrains.annotations.NotNull;

public final class f {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final b f46354a;

    /* renamed from: b  reason: collision with root package name */
    private final int f46355b;

    public f(@NotNull b bVar, int i10) {
        this.f46354a = bVar;
        this.f46355b = i10;
    }

    @NotNull
    public final b a() {
        return this.f46354a;
    }

    public final int b() {
        return this.f46355b;
    }

    public final int c() {
        return this.f46355b;
    }

    @NotNull
    public final b d() {
        return this.f46354a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.a(this.f46354a, fVar.f46354a) && this.f46355b == fVar.f46355b;
    }

    public int hashCode() {
        return (this.f46354a.hashCode() * 31) + this.f46355b;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        int i10 = this.f46355b;
        for (int i11 = 0; i11 < i10; i11++) {
            sb2.append("kotlin/Array<");
        }
        sb2.append(this.f46354a);
        int i12 = this.f46355b;
        for (int i13 = 0; i13 < i12; i13++) {
            sb2.append(">");
        }
        return sb2.toString();
    }
}
