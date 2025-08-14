package fm;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public final class i {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final h f41529a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f41530b;

    public i(@NotNull h hVar, boolean z10) {
        this.f41529a = hVar;
        this.f41530b = z10;
    }

    public static /* synthetic */ i b(i iVar, h hVar, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            hVar = iVar.f41529a;
        }
        if ((i10 & 2) != 0) {
            z10 = iVar.f41530b;
        }
        return iVar.a(hVar, z10);
    }

    @NotNull
    public final i a(@NotNull h hVar, boolean z10) {
        return new i(hVar, z10);
    }

    @NotNull
    public final h c() {
        return this.f41529a;
    }

    public final boolean d() {
        return this.f41530b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f41529a == iVar.f41529a && this.f41530b == iVar.f41530b;
    }

    public int hashCode() {
        int hashCode = this.f41529a.hashCode() * 31;
        boolean z10 = this.f41530b;
        if (z10) {
            z10 = true;
        }
        return hashCode + (z10 ? 1 : 0);
    }

    @NotNull
    public String toString() {
        return "NullabilityQualifierWithMigrationStatus(qualifier=" + this.f41529a + ", isForWarningOnly=" + this.f41530b + ')';
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i(h hVar, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(hVar, (i10 & 2) != 0 ? false : z10);
    }
}
