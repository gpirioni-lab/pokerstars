package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.t;
import kotlin.sequences.Sequence;
import nm.c;
import org.jetbrains.annotations.NotNull;

public final class k implements g {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final List<g> f42656a;

    static final class a extends t implements Function1<g, c> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ c f42657l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(c cVar) {
            super(1);
            this.f42657l = cVar;
        }

        /* renamed from: a */
        public final c invoke(@NotNull g gVar) {
            return gVar.a(this.f42657l);
        }
    }

    static final class b extends t implements Function1<g, Sequence<? extends c>> {

        /* renamed from: l  reason: collision with root package name */
        public static final b f42658l = new b();

        b() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final Sequence<c> invoke(@NotNull g gVar) {
            return z.V(gVar);
        }
    }

    public k(@NotNull List<? extends g> list) {
        this.f42656a = list;
    }

    public c a(@NotNull c cVar) {
        return (c) q.u(q.C(z.V(this.f42656a), new a(cVar)));
    }

    public boolean isEmpty() {
        List<g> list = this.f42656a;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        for (g isEmpty : list) {
            if (!isEmpty.isEmpty()) {
                return false;
            }
        }
        return true;
    }

    @NotNull
    public Iterator<c> iterator() {
        return q.v(z.V(this.f42656a), b.f42658l).iterator();
    }

    public boolean p(@NotNull c cVar) {
        for (g p10 : z.V(this.f42656a)) {
            if (p10.p(cVar)) {
                return true;
            }
        }
        return false;
    }

    public k(@NotNull g... gVarArr) {
        this((List<? extends g>) m.r0(gVarArr));
    }
}
