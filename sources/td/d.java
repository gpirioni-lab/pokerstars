package td;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sk.y;

public final class d {

    /* renamed from: a  reason: collision with root package name */
    private int f28403a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private String f28404b;

    public d(int i10, @NotNull String str) {
        this.f28403a = i10;
        this.f28404b = str;
    }

    @NotNull
    public final Map<String, Object> a() {
        return n0.l(y.a("code", Integer.valueOf(this.f28403a)), y.a("desc", this.f28404b));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f28403a == dVar.f28403a && Intrinsics.a(this.f28404b, dVar.f28404b);
    }

    public int hashCode() {
        return (this.f28403a * 31) + this.f28404b.hashCode();
    }

    @NotNull
    public String toString() {
        int i10 = this.f28403a;
        String str = this.f28404b;
        return "MfHealthError(code=" + i10 + ", desc=" + str + ")";
    }
}
