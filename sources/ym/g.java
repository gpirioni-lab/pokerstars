package ym;

import km.a;
import km.c;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pl.a1;

public final class g {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final c f46974a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final im.c f46975b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final a f46976c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final a1 f46977d;

    public g(@NotNull c cVar, @NotNull im.c cVar2, @NotNull a aVar, @NotNull a1 a1Var) {
        this.f46974a = cVar;
        this.f46975b = cVar2;
        this.f46976c = aVar;
        this.f46977d = a1Var;
    }

    @NotNull
    public final c a() {
        return this.f46974a;
    }

    @NotNull
    public final im.c b() {
        return this.f46975b;
    }

    @NotNull
    public final a c() {
        return this.f46976c;
    }

    @NotNull
    public final a1 d() {
        return this.f46977d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.a(this.f46974a, gVar.f46974a) && Intrinsics.a(this.f46975b, gVar.f46975b) && Intrinsics.a(this.f46976c, gVar.f46976c) && Intrinsics.a(this.f46977d, gVar.f46977d);
    }

    public int hashCode() {
        return (((((this.f46974a.hashCode() * 31) + this.f46975b.hashCode()) * 31) + this.f46976c.hashCode()) * 31) + this.f46977d.hashCode();
    }

    @NotNull
    public String toString() {
        return "ClassData(nameResolver=" + this.f46974a + ", classProto=" + this.f46975b + ", metadataVersion=" + this.f46976c + ", sourceElement=" + this.f46977d + ')';
    }
}
