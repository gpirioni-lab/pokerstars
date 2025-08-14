package nm;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class a {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private static final C0820a f44038e = new C0820a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private static final f f44039f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private static final c f44040g;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final c f44041a;

    /* renamed from: b  reason: collision with root package name */
    private final c f44042b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final f f44043c;

    /* renamed from: d  reason: collision with root package name */
    private final c f44044d;

    /* renamed from: nm.a$a  reason: collision with other inner class name */
    private static final class C0820a {
        private C0820a() {
        }

        public /* synthetic */ C0820a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        f fVar = h.f44075m;
        f44039f = fVar;
        f44040g = c.k(fVar);
    }

    public a(@NotNull c cVar, c cVar2, @NotNull f fVar, c cVar3) {
        this.f44041a = cVar;
        this.f44042b = cVar2;
        this.f44043c = fVar;
        this.f44044d = cVar3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.a(this.f44041a, aVar.f44041a) && Intrinsics.a(this.f44042b, aVar.f44042b) && Intrinsics.a(this.f44043c, aVar.f44043c) && Intrinsics.a(this.f44044d, aVar.f44044d);
    }

    public int hashCode() {
        int hashCode = this.f44041a.hashCode() * 31;
        c cVar = this.f44042b;
        int i10 = 0;
        int hashCode2 = (((hashCode + (cVar == null ? 0 : cVar.hashCode())) * 31) + this.f44043c.hashCode()) * 31;
        c cVar2 = this.f44044d;
        if (cVar2 != null) {
            i10 = cVar2.hashCode();
        }
        return hashCode2 + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(r.K(this.f44041a.b(), '.', '/', false, 4, (Object) null));
        sb2.append("/");
        c cVar = this.f44042b;
        if (cVar != null) {
            sb2.append(cVar);
            sb2.append(".");
        }
        sb2.append(this.f44043c);
        return sb2.toString();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(c cVar, c cVar2, f fVar, c cVar3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(cVar, cVar2, fVar, (i10 & 8) != 0 ? null : cVar3);
    }

    public a(@NotNull c cVar, @NotNull f fVar) {
        this(cVar, (c) null, fVar, (c) null, 8, (DefaultConstructorMarker) null);
    }
}
