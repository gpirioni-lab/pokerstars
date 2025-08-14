package cf;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class f0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f29568a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f29569b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final String f29570c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final String f29571d;

    public f0(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
        this.f29568a = str;
        this.f29569b = str2;
        this.f29570c = str3;
        this.f29571d = str4;
    }

    @NotNull
    public final String a() {
        return this.f29569b;
    }

    @NotNull
    public final String b() {
        return this.f29568a;
    }

    @NotNull
    public final String c() {
        return this.f29571d;
    }

    @NotNull
    public final String d() {
        return this.f29570c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f0)) {
            return false;
        }
        f0 f0Var = (f0) obj;
        return Intrinsics.a(this.f29568a, f0Var.f29568a) && Intrinsics.a(this.f29569b, f0Var.f29569b) && Intrinsics.a(this.f29570c, f0Var.f29570c) && Intrinsics.a(this.f29571d, f0Var.f29571d);
    }

    public int hashCode() {
        return (((((this.f29568a.hashCode() * 31) + this.f29569b.hashCode()) * 31) + this.f29570c.hashCode()) * 31) + this.f29571d.hashCode();
    }

    @NotNull
    public String toString() {
        String str = this.f29568a;
        String str2 = this.f29569b;
        String str3 = this.f29570c;
        String str4 = this.f29571d;
        return "LevelInfo(blinds=" + str + ", ante=" + str2 + ", timeBank=" + str3 + ", minutes=" + str4 + ")";
    }
}
