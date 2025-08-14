package yl;

import am.g;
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
import rm.v;
import sk.y;

public final class e extends b {

    /* renamed from: h  reason: collision with root package name */
    static final /* synthetic */ l<Object>[] f46924h = {n0.j(new e0(n0.b(e.class), "allValueArguments", "getAllValueArguments()Ljava/util/Map;"))};
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final i f46925g;

    static final class a extends t implements Function0<Map<f, ? extends v>> {

        /* renamed from: l  reason: collision with root package name */
        public static final a f46926l = new a();

        a() {
            super(0);
        }

        @NotNull
        public final Map<f, v> invoke() {
            return m0.f(y.a(c.f46915a.b(), new v("Deprecated in Java")));
        }
    }

    public e(em.a aVar, @NotNull g gVar) {
        super(gVar, aVar, k.a.f43973y);
        this.f46925g = gVar.e().c(a.f46926l);
    }

    @NotNull
    public Map<f, rm.g<?>> a() {
        return (Map) m.a(this.f46925g, this, f46924h[0]);
    }
}
