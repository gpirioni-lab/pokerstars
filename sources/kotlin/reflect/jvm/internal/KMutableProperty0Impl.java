package kotlin.reflect.jvm.internal;

import kotlin.Unit;
import kotlin.reflect.i;
import kotlin.reflect.jvm.internal.KPropertyImpl;
import org.jetbrains.annotations.NotNull;
import pl.u0;
import sk.m;
import sk.q;

public final class KMutableProperty0Impl<V> extends KProperty0Impl<V> implements i<V> {
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    private final m<a<V>> f42562p = o.b(q.PUBLICATION, new KMutableProperty0Impl$_setter$1(this));

    public static final class a<R> extends KPropertyImpl.d<R> implements i.a<R> {
        @NotNull

        /* renamed from: i  reason: collision with root package name */
        private final KMutableProperty0Impl<R> f42563i;

        public a(@NotNull KMutableProperty0Impl<R> kMutableProperty0Impl) {
            this.f42563i = kMutableProperty0Impl;
        }

        @NotNull
        /* renamed from: G */
        public KMutableProperty0Impl<R> j() {
            return this.f42563i;
        }

        public void H(R r10) {
            j().M(r10);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            H(obj);
            return Unit.f39065a;
        }
    }

    public KMutableProperty0Impl(@NotNull o oVar, @NotNull u0 u0Var) {
        super(oVar, u0Var);
    }

    @NotNull
    /* renamed from: L */
    public a<V> g() {
        return this.f42562p.getValue();
    }

    public void M(V v10) {
        g().call(v10);
    }

    public KMutableProperty0Impl(@NotNull o oVar, @NotNull String str, @NotNull String str2, Object obj) {
        super(oVar, str, str2, obj);
    }
}
