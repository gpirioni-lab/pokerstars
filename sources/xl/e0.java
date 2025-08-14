package xl;

import bn.f;
import bn.h;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.t;
import nm.c;
import nm.e;
import org.jetbrains.annotations.NotNull;

public final class e0<T> implements d0<T> {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Map<c, T> f46810b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final f f46811c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final h<c, T> f46812d;

    static final class a extends t implements Function1<c, T> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ e0<T> f46813l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(e0<T> e0Var) {
            super(1);
            this.f46813l = e0Var;
        }

        /* renamed from: a */
        public final T invoke(c cVar) {
            return e.a(cVar, this.f46813l.b());
        }
    }

    public e0(@NotNull Map<c, ? extends T> map) {
        this.f46810b = map;
        f fVar = new f("Java nullability annotation states");
        this.f46811c = fVar;
        this.f46812d = fVar.g(new a(this));
    }

    public T a(@NotNull c cVar) {
        return this.f46812d.invoke(cVar);
    }

    @NotNull
    public final Map<c, T> b() {
        return this.f46810b;
    }
}
