package xl;

import gm.x;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import ml.h;
import nm.f;
import org.jetbrains.annotations.NotNull;
import pl.b;
import pl.z0;
import tm.c;

public final class e extends i0 {
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    public static final e f46808n = new e();

    static final class a extends t implements Function1<b, Boolean> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ z0 f46809l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(z0 z0Var) {
            super(1);
            this.f46809l = z0Var;
        }

        @NotNull
        /* renamed from: a */
        public final Boolean invoke(@NotNull b bVar) {
            return Boolean.valueOf(i0.f46827a.j().containsKey(x.d(this.f46809l)));
        }
    }

    private e() {
    }

    public final f i(@NotNull z0 z0Var) {
        Map<String, f> j10 = i0.f46827a.j();
        String d10 = x.d(z0Var);
        if (d10 == null) {
            return null;
        }
        return j10.get(d10);
    }

    public final boolean j(@NotNull z0 z0Var) {
        return h.g0(z0Var) && c.f(z0Var, false, new a(z0Var), 1, (Object) null) != null;
    }

    public final boolean k(@NotNull z0 z0Var) {
        return Intrinsics.a(z0Var.getName().c(), "removeAt") && Intrinsics.a(x.d(z0Var), i0.f46827a.h().b());
    }
}
