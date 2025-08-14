package rm;

import kotlin.Pair;
import kotlin.reflect.jvm.internal.impl.types.error.k;
import kotlin.reflect.jvm.internal.impl.types.g0;
import kotlin.reflect.jvm.internal.impl.types.o0;
import nm.b;
import nm.f;
import org.jetbrains.annotations.NotNull;
import pl.e;
import pl.h0;
import pl.x;
import sk.y;

public final class j extends g<Pair<? extends b, ? extends f>> {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final b f46359b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final f f46360c;

    public j(@NotNull b bVar, @NotNull f fVar) {
        super(y.a(bVar, fVar));
        this.f46359b = bVar;
        this.f46360c = fVar;
    }

    @NotNull
    public g0 a(@NotNull h0 h0Var) {
        e a10 = x.a(h0Var, this.f46359b);
        o0 o0Var = null;
        if (a10 != null) {
            if (!pm.e.A(a10)) {
                a10 = null;
            }
            if (a10 != null) {
                o0Var = a10.n();
            }
        }
        if (o0Var != null) {
            return o0Var;
        }
        return k.d(kotlin.reflect.jvm.internal.impl.types.error.j.ERROR_ENUM_TYPE, this.f46359b.toString(), this.f46360c.toString());
    }

    @NotNull
    public final f c() {
        return this.f46360c;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f46359b.j());
        sb2.append('.');
        sb2.append(this.f46360c);
        return sb2.toString();
    }
}
