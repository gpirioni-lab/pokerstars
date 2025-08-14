package kotlin.reflect.jvm.internal;

import kotlin.Unit;
import kotlin.reflect.j;
import kotlin.reflect.jvm.internal.KPropertyImpl;
import org.jetbrains.annotations.NotNull;
import pl.u0;
import sk.m;
import sk.q;

public final class KMutableProperty1Impl<T, V> extends KProperty1Impl<T, V> implements j<T, V> {
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    private final m<a<T, V>> f42564p = o.b(q.PUBLICATION, new KMutableProperty1Impl$_setter$1(this));

    public static final class a<T, V> extends KPropertyImpl.d<V> implements j.a<T, V> {
        @NotNull

        /* renamed from: i  reason: collision with root package name */
        private final KMutableProperty1Impl<T, V> f42565i;

        public a(@NotNull KMutableProperty1Impl<T, V> kMutableProperty1Impl) {
            this.f42565i = kMutableProperty1Impl;
        }

        @NotNull
        /* renamed from: G */
        public KMutableProperty1Impl<T, V> j() {
            return this.f42565i;
        }

        public void H(T t10, V v10) {
            j().M(t10, v10);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            H(obj, obj2);
            return Unit.f39065a;
        }
    }

    public KMutableProperty1Impl(@NotNull o oVar, @NotNull String str, @NotNull String str2, Object obj) {
        super(oVar, str, str2, obj);
    }

    @NotNull
    /* renamed from: L */
    public a<T, V> g() {
        return this.f42564p.getValue();
    }

    public void M(T t10, V v10) {
        g().call(t10, v10);
    }

    public KMutableProperty1Impl(@NotNull o oVar, @NotNull u0 u0Var) {
        super(oVar, u0Var);
    }
}
