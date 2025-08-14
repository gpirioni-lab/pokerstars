package yl;

import bn.i;
import bn.m;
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

public final class h extends b {

    /* renamed from: h  reason: collision with root package name */
    static final /* synthetic */ l<Object>[] f46929h = {n0.j(new e0(n0.b(h.class), "allValueArguments", "getAllValueArguments()Ljava/util/Map;"))};
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final i f46930g;

    static final class a extends t implements Function0<Map<f, ? extends g<?>>> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ h f46931l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(h hVar) {
            super(0);
            this.f46931l = hVar;
        }

        @NotNull
        public final Map<f, g<?>> invoke() {
            g<?> a10 = d.f46920a.a(this.f46931l.b());
            Map<f, g<?>> f10 = a10 != null ? m0.f(y.a(c.f46915a.c(), a10)) : null;
            return f10 == null ? n0.i() : f10;
        }
    }

    public h(@NotNull em.a aVar, @NotNull am.g gVar) {
        super(gVar, aVar, k.a.L);
        this.f46930g = gVar.e().c(new a(this));
    }

    @NotNull
    public Map<f, g<?>> a() {
        return (Map) m.a(this.f46930g, this, f46929h[0]);
    }
}
