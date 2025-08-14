package kotlin.reflect.jvm.internal;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;
import kotlin.reflect.jvm.internal.KPropertyImpl;
import kotlin.reflect.m;
import org.jetbrains.annotations.NotNull;
import pl.u0;
import sk.q;

public class KProperty0Impl<V> extends KPropertyImpl<V> implements m<V> {
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    private final sk.m<a<V>> f42566n;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final sk.m<Object> f42567o;

    public static final class a<R> extends KPropertyImpl.c<R> implements m.a<R> {
        @NotNull

        /* renamed from: i  reason: collision with root package name */
        private final KProperty0Impl<R> f42568i;

        public a(@NotNull KProperty0Impl<? extends R> kProperty0Impl) {
            this.f42568i = kProperty0Impl;
        }

        @NotNull
        /* renamed from: G */
        public KProperty0Impl<R> j() {
            return this.f42568i;
        }

        public R invoke() {
            return j().get();
        }
    }

    static final class b extends t implements Function0<Object> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ KProperty0Impl<V> f42569l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(KProperty0Impl<? extends V> kProperty0Impl) {
            super(0);
            this.f42569l = kProperty0Impl;
        }

        public final Object invoke() {
            KProperty0Impl<V> kProperty0Impl = this.f42569l;
            return kProperty0Impl.F(kProperty0Impl.D(), (Object) null, (Object) null);
        }
    }

    public KProperty0Impl(@NotNull o oVar, @NotNull u0 u0Var) {
        super(oVar, u0Var);
        q qVar = q.PUBLICATION;
        this.f42566n = o.b(qVar, new KProperty0Impl$_getter$1(this));
        this.f42567o = o.b(qVar, new b(this));
    }

    @NotNull
    /* renamed from: K */
    public a<V> d() {
        return this.f42566n.getValue();
    }

    public V get() {
        return d().call(new Object[0]);
    }

    public V invoke() {
        return get();
    }

    public KProperty0Impl(@NotNull o oVar, @NotNull String str, @NotNull String str2, Object obj) {
        super(oVar, str, str2, obj);
        q qVar = q.PUBLICATION;
        this.f42566n = o.b(qVar, new KProperty0Impl$_getter$1(this));
        this.f42567o = o.b(qVar, new b(this));
    }
}
