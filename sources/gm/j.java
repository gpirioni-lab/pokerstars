package gm;

import jn.c;
import kotlin.jvm.internal.Intrinsics;
import nm.b;
import org.jetbrains.annotations.NotNull;
import ym.g;
import ym.h;

public final class j implements h {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final q f41681a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final i f41682b;

    public j(@NotNull q qVar, @NotNull i iVar) {
        this.f41681a = qVar;
        this.f41682b = iVar;
    }

    public g a(@NotNull b bVar) {
        s b10 = r.b(this.f41681a, bVar, c.a(this.f41682b.d().g()));
        if (b10 == null) {
            return null;
        }
        Intrinsics.a(b10.g(), bVar);
        return this.f41682b.j(b10);
    }
}
