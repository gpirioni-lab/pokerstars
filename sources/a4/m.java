package a4;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.g;
import org.jetbrains.annotations.NotNull;
import z3.b;

@Metadata(bv = {}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\b\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u000f\u001a\u00020\n\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0017\u001a\u00020\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0017\u0010\u000f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012R\u0017\u0010\u0017\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\r\u0010\u0015\u001a\u0004\b\u000b\u0010\u0016¨\u0006\u001a"}, d2 = {"La4/m;", "La4/f;", "", "toString", "", "hashCode", "", "other", "", "equals", "Lokio/g;", "a", "Lokio/g;", "c", "()Lokio/g;", "source", "b", "Ljava/lang/String;", "()Ljava/lang/String;", "mimeType", "Lz3/b;", "Lz3/b;", "()Lz3/b;", "dataSource", "<init>", "(Lokio/g;Ljava/lang/String;Lz3/b;)V", "coil-base_release"}, k = 1, mv = {1, 4, 0})
public final class m extends f {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final g f314a;

    /* renamed from: b  reason: collision with root package name */
    private final String f315b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final b f316c;

    public m(@NotNull g gVar, String str, @NotNull b bVar) {
        super((DefaultConstructorMarker) null);
        this.f314a = gVar;
        this.f315b = str;
        this.f316c = bVar;
    }

    @NotNull
    public final b a() {
        return this.f316c;
    }

    public final String b() {
        return this.f315b;
    }

    @NotNull
    public final g c() {
        return this.f314a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return Intrinsics.a(this.f314a, mVar.f314a) && Intrinsics.a(this.f315b, mVar.f315b) && Intrinsics.a(this.f316c, mVar.f316c);
    }

    public int hashCode() {
        g gVar = this.f314a;
        int i10 = 0;
        int hashCode = (gVar != null ? gVar.hashCode() : 0) * 31;
        String str = this.f315b;
        int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
        b bVar = this.f316c;
        if (bVar != null) {
            i10 = bVar.hashCode();
        }
        return hashCode2 + i10;
    }

    @NotNull
    public String toString() {
        return "SourceResult(source=" + this.f314a + ", mimeType=" + this.f315b + ", dataSource=" + this.f316c + ")";
    }
}
