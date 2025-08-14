package r3;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\b\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0004\u0012\u0006\u0010\u0011\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0014\u0010\u000b\u001a\u00020\u00028\u0006X\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u001a\u0010\u000f\u001a\u00020\u00048\u0006X\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\t\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00048\u0006X\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\r¨\u0006\u0014"}, d2 = {"Lr3/h;", "", "", "toString", "", "hashCode", "other", "", "equals", "a", "Ljava/lang/String;", "workSpecId", "b", "I", "()I", "generation", "c", "systemId", "<init>", "(Ljava/lang/String;II)V", "work-runtime_release"}, k = 1, mv = {1, 7, 1})
public final class h {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final String f14214a;

    /* renamed from: b  reason: collision with root package name */
    private final int f14215b;

    /* renamed from: c  reason: collision with root package name */
    public final int f14216c;

    public h(@NotNull String str, int i10, int i11) {
        this.f14214a = str;
        this.f14215b = i10;
        this.f14216c = i11;
    }

    public final int a() {
        return this.f14215b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.a(this.f14214a, hVar.f14214a) && this.f14215b == hVar.f14215b && this.f14216c == hVar.f14216c;
    }

    public int hashCode() {
        return (((this.f14214a.hashCode() * 31) + this.f14215b) * 31) + this.f14216c;
    }

    @NotNull
    public String toString() {
        return "SystemIdInfo(workSpecId=" + this.f14214a + ", generation=" + this.f14215b + ", systemId=" + this.f14216c + ')';
    }
}
