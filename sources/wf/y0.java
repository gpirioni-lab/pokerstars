package wf;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class y0 {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f40780a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f40781b;

    public y0(boolean z10, @NotNull String str) {
        this.f40780a = z10;
        this.f40781b = str;
    }

    @NotNull
    public final String a() {
        return this.f40781b;
    }

    public final boolean b() {
        return this.f40780a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y0)) {
            return false;
        }
        y0 y0Var = (y0) obj;
        return this.f40780a == y0Var.f40780a && Intrinsics.a(this.f40781b, y0Var.f40781b);
    }

    public int hashCode() {
        boolean z10 = this.f40780a;
        if (z10) {
            z10 = true;
        }
        return ((z10 ? 1 : 0) * true) + this.f40781b.hashCode();
    }

    @NotNull
    public String toString() {
        boolean z10 = this.f40780a;
        String str = this.f40781b;
        return "MfValidationResult(isValid=" + z10 + ", label=" + str + ")";
    }
}
