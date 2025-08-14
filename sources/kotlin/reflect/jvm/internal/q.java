package kotlin.reflect.jvm.internal;

import cl.n;
import kotlin.Unit;
import kotlin.reflect.h;
import kotlin.reflect.jvm.internal.KPropertyImpl;
import org.jetbrains.annotations.NotNull;
import pl.u0;
import sk.m;

public final class q<D, E, V> extends KProperty2Impl<D, E, V> implements h {
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    private final m<a<D, E, V>> f43246p = o.b(sk.q.PUBLICATION, new KMutableProperty2Impl$_setter$1(this));

    public static final class a<D, E, V> extends KPropertyImpl.d<V> implements n {
        @NotNull

        /* renamed from: i  reason: collision with root package name */
        private final q<D, E, V> f43247i;

        public a(@NotNull q<D, E, V> qVar) {
            this.f43247i = qVar;
        }

        @NotNull
        /* renamed from: G */
        public q<D, E, V> j() {
            return this.f43247i;
        }

        public void H(D d10, E e10, V v10) {
            j().M(d10, e10, v10);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            H(obj, obj2, obj3);
            return Unit.f39065a;
        }
    }

    public q(@NotNull o oVar, @NotNull u0 u0Var) {
        super(oVar, u0Var);
    }

    @NotNull
    /* renamed from: L */
    public a<D, E, V> g() {
        return this.f43246p.getValue();
    }

    public void M(D d10, E e10, V v10) {
        g().call(d10, e10, v10);
    }
}
