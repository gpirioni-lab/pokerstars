package le;

import com.pokerstars.mf.o3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class f {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final o3 f26861a;

    /* renamed from: b  reason: collision with root package name */
    private final String f26862b;

    /* renamed from: c  reason: collision with root package name */
    private final String f26863c;

    public f(@NotNull o3 o3Var, String str, String str2) {
        this.f26861a = o3Var;
        this.f26862b = str;
        this.f26863c = str2;
    }

    public final String a() {
        return this.f26862b;
    }

    public final String b() {
        return this.f26863c;
    }

    @NotNull
    public final o3 c() {
        return this.f26861a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.a(this.f26861a, fVar.f26861a) && Intrinsics.a(this.f26862b, fVar.f26862b) && Intrinsics.a(this.f26863c, fVar.f26863c);
    }

    public int hashCode() {
        int hashCode = this.f26861a.hashCode() * 31;
        String str = this.f26862b;
        int i10 = 0;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f26863c;
        if (str2 != null) {
            i10 = str2.hashCode();
        }
        return hashCode2 + i10;
    }

    @NotNull
    public String toString() {
        o3 o3Var = this.f26861a;
        String str = this.f26862b;
        String str2 = this.f26863c;
        return "CasinoSearchResult(variant=" + o3Var + ", categoryId=" + str + ", categoryName=" + str2 + ")";
    }
}
