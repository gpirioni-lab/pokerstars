package le;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import we.p1;

public final class a implements Cloneable {

    /* renamed from: a  reason: collision with root package name */
    private String f26809a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private z f26810b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private q0 f26811c;

    public a(@NotNull a aVar) {
        this.f26809a = aVar.f26809a;
        this.f26811c = new q0(aVar.f26811c);
        this.f26810b = new z(aVar.f26810b);
        a();
    }

    private final void a() {
        String str;
        if (this.f26810b.b() != null) {
            str = String.valueOf(this.f26810b.b());
        } else {
            str = null;
        }
        if (p1.u(str)) {
            String valueOf = String.valueOf(this.f26811c.b());
            if (p1.u(valueOf)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("L:");
                sb2.append(str);
                sb2.append(", S:");
                sb2.append(valueOf);
            }
        }
    }

    @NotNull
    public final z b() {
        return this.f26810b;
    }

    public final String c() {
        return this.f26809a;
    }

    @NotNull
    public Object clone() {
        return super.clone();
    }

    @NotNull
    public final q0 e() {
        return this.f26811c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (Intrinsics.a(this.f26809a, aVar.f26809a) && Intrinsics.a(this.f26810b, aVar.f26810b) && Intrinsics.a(this.f26811c, aVar.f26811c)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i10;
        String str = this.f26809a;
        if (str != null) {
            i10 = str.hashCode();
        } else {
            i10 = 0;
        }
        return (((i10 * 31) + this.f26810b.hashCode()) * 31) + this.f26811c.hashCode();
    }

    public a(@NotNull z zVar, @NotNull q0 q0Var) {
        this.f26810b = zVar;
        this.f26811c = q0Var;
        a();
    }
}
