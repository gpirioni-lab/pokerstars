package yl;

import em.b;
import em.e;
import em.m;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.e0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.t;
import kotlin.reflect.l;
import ml.k;
import nm.f;
import org.jetbrains.annotations.NotNull;
import rm.g;
import sk.y;

public final class i extends b {

    /* renamed from: h  reason: collision with root package name */
    static final /* synthetic */ l<Object>[] f46932h = {n0.j(new e0(n0.b(i.class), "allValueArguments", "getAllValueArguments()Ljava/util/Map;"))};
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final bn.i f46933g;

    static final class a extends t implements Function0<Map<f, ? extends g<? extends Object>>> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ i f46934l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(i iVar) {
            super(0);
            this.f46934l = iVar;
        }

        @NotNull
        public final Map<f, g<Object>> invoke() {
            g<?> gVar;
            b b10 = this.f46934l.b();
            Map<f, g<Object>> map = null;
            if (b10 instanceof e) {
                gVar = d.f46920a.c(((e) this.f46934l.b()).getElements());
            } else {
                gVar = b10 instanceof m ? d.f46920a.c(q.e(this.f46934l.b())) : null;
            }
            if (gVar != null) {
                map = m0.f(y.a(c.f46915a.d(), gVar));
            }
            return map == null ? n0.i() : map;
        }
    }

    public i(@NotNull em.a aVar, @NotNull am.g gVar) {
        super(gVar, aVar, k.a.H);
        this.f46933g = gVar.e().c(new a(this));
    }

    @NotNull
    public Map<f, g<Object>> a() {
        return (Map) bn.m.a(this.f46933g, this, f46932h[0]);
    }
}
