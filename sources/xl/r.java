package xl;

import fm.h;
import fm.i;
import java.util.Collection;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class r {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final i f46852a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Collection<b> f46853b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f46854c;

    public r(@NotNull i iVar, @NotNull Collection<? extends b> collection, boolean z10) {
        this.f46852a = iVar;
        this.f46853b = collection;
        this.f46854c = z10;
    }

    public static /* synthetic */ r b(r rVar, i iVar, Collection<b> collection, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            iVar = rVar.f46852a;
        }
        if ((i10 & 2) != 0) {
            collection = rVar.f46853b;
        }
        if ((i10 & 4) != 0) {
            z10 = rVar.f46854c;
        }
        return rVar.a(iVar, collection, z10);
    }

    @NotNull
    public final r a(@NotNull i iVar, @NotNull Collection<? extends b> collection, boolean z10) {
        return new r(iVar, collection, z10);
    }

    public final boolean c() {
        return this.f46854c;
    }

    @NotNull
    public final i d() {
        return this.f46852a;
    }

    @NotNull
    public final Collection<b> e() {
        return this.f46853b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return Intrinsics.a(this.f46852a, rVar.f46852a) && Intrinsics.a(this.f46853b, rVar.f46853b) && this.f46854c == rVar.f46854c;
    }

    public int hashCode() {
        int hashCode = ((this.f46852a.hashCode() * 31) + this.f46853b.hashCode()) * 31;
        boolean z10 = this.f46854c;
        if (z10) {
            z10 = true;
        }
        return hashCode + (z10 ? 1 : 0);
    }

    @NotNull
    public String toString() {
        return "JavaDefaultQualifiers(nullabilityQualifier=" + this.f46852a + ", qualifierApplicabilityTypes=" + this.f46853b + ", definitelyNotNull=" + this.f46854c + ')';
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r(i iVar, Collection collection, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(iVar, collection, (i10 & 4) != 0 ? iVar.c() == h.NOT_NULL : z10);
    }
}
