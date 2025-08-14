package le;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class c0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f26831a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f26832b;

    /* renamed from: c  reason: collision with root package name */
    private final String f26833c;

    public c0(@NotNull String str, @NotNull String str2, String str3) {
        this.f26831a = str;
        this.f26832b = str2;
        this.f26833c = str3;
    }

    @NotNull
    public final String a() {
        return this.f26832b;
    }

    public final String b() {
        return this.f26833c;
    }

    @NotNull
    public final String c() {
        return this.f26831a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) obj;
        return Intrinsics.a(this.f26831a, c0Var.f26831a) && Intrinsics.a(this.f26832b, c0Var.f26832b) && Intrinsics.a(this.f26833c, c0Var.f26833c);
    }

    public int hashCode() {
        int hashCode = ((this.f26831a.hashCode() * 31) + this.f26832b.hashCode()) * 31;
        String str = this.f26833c;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        String str = this.f26831a;
        String str2 = this.f26832b;
        String str3 = this.f26833c;
        return "LoginCredentials(starsId=" + str + ", password=" + str2 + ", pinCode=" + str3 + ")";
    }

    public c0(@NotNull String str, @NotNull String str2) {
        this(str, str2, (String) null);
    }
}
