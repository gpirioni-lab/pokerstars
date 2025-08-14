package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.n0;
import kotlin.reflect.d;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.g;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.i;
import org.jetbrains.annotations.NotNull;

public final class j extends z0<j> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final g f43092a;

    public j(@NotNull g gVar) {
        this.f43092a = gVar;
    }

    @NotNull
    public d<? extends j> b() {
        return n0.b(j.class);
    }

    @NotNull
    /* renamed from: d */
    public j a(j jVar) {
        return jVar == null ? this : new j(i.a(this.f43092a, jVar.f43092a));
    }

    @NotNull
    public final g e() {
        return this.f43092a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof j)) {
            return false;
        }
        return Intrinsics.a(((j) obj).f43092a, this.f43092a);
    }

    /* renamed from: f */
    public j c(j jVar) {
        if (Intrinsics.a(jVar, this)) {
            return this;
        }
        return null;
    }

    public int hashCode() {
        return this.f43092a.hashCode();
    }
}
