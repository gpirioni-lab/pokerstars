package qe;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ne.d;
import org.jetbrains.annotations.NotNull;

public final class i {

    /* renamed from: a  reason: collision with root package name */
    private final String f27791a;

    /* renamed from: b  reason: collision with root package name */
    private final d f27792b;

    public i(String str, d dVar) {
        this.f27791a = str;
        this.f27792b = dVar;
    }

    public final String a() {
        return this.f27791a;
    }

    public final d b() {
        return this.f27792b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Intrinsics.a(this.f27791a, iVar.f27791a) && Intrinsics.a(this.f27792b, iVar.f27792b);
    }

    public int hashCode() {
        String str = this.f27791a;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        d dVar = this.f27792b;
        if (dVar != null) {
            i10 = dVar.hashCode();
        }
        return hashCode + i10;
    }

    @NotNull
    public String toString() {
        String str = this.f27791a;
        d dVar = this.f27792b;
        return "PostcodeAddress(address=" + str + ", fullAddress=" + dVar + ")";
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i(String str, d dVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i10 & 2) != 0 ? null : dVar);
    }
}
