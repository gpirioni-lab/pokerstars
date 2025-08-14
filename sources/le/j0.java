package le;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import we.v;

public final class j0 implements Comparable<j0> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f26896a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f26897b;

    public j0(@NotNull String str, @NotNull String str2) {
        this.f26896a = str;
        this.f26897b = str2;
    }

    /* renamed from: a */
    public int compareTo(@NotNull j0 j0Var) {
        return v.f28792a.a(this.f26896a, j0Var.f26896a);
    }

    @NotNull
    public final String c() {
        return this.f26896a;
    }

    @NotNull
    public final String d() {
        return this.f26897b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j0)) {
            return false;
        }
        j0 j0Var = (j0) obj;
        return Intrinsics.a(this.f26896a, j0Var.f26896a) && Intrinsics.a(this.f26897b, j0Var.f26897b);
    }

    public int hashCode() {
        return (this.f26896a.hashCode() * 31) + this.f26897b.hashCode();
    }

    @NotNull
    public String toString() {
        String str = this.f26896a;
        String str2 = this.f26897b;
        return "PhoneCodeInfo(countryCode=" + str + ", phoneCode=" + str2 + ")";
    }
}
