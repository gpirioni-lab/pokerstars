package kotlin.reflect.jvm.internal;

import java.lang.reflect.Member;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.t;
import kotlin.reflect.jvm.internal.KPropertyImpl;
import kotlin.reflect.o;
import org.jetbrains.annotations.NotNull;
import pl.u0;
import sk.m;
import sk.q;

public class KProperty2Impl<D, E, V> extends KPropertyImpl<V> implements o<D, E, V> {
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    private final m<a<D, E, V>> f42574n;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final m<Member> f42575o;

    public static final class a<D, E, V> extends KPropertyImpl.c<V> implements o.a<D, E, V> {
        @NotNull

        /* renamed from: i  reason: collision with root package name */
        private final KProperty2Impl<D, E, V> f42576i;

        public a(@NotNull KProperty2Impl<D, E, ? extends V> kProperty2Impl) {
            this.f42576i = kProperty2Impl;
        }

        @NotNull
        /* renamed from: G */
        public KProperty2Impl<D, E, V> j() {
            return this.f42576i;
        }

        public V invoke(D d10, E e10) {
            return j().get(d10, e10);
        }
    }

    static final class b extends t implements Function0<Member> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ KProperty2Impl<D, E, V> f42577l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(KProperty2Impl<D, E, ? extends V> kProperty2Impl) {
            super(0);
            this.f42577l = kProperty2Impl;
        }

        /* renamed from: b */
        public final Member invoke() {
            return this.f42577l.D();
        }
    }

    public KProperty2Impl(@NotNull o oVar, @NotNull String str, @NotNull String str2) {
        super(oVar, str, str2, f.NO_RECEIVER);
        q qVar = q.PUBLICATION;
        this.f42574n = o.b(qVar, new KProperty2Impl$_getter$1(this));
        this.f42575o = o.b(qVar, new b(this));
    }

    @NotNull
    /* renamed from: K */
    public a<D, E, V> d() {
        return this.f42574n.getValue();
    }

    public V get(D d10, E e10) {
        return d().call(d10, e10);
    }

    public V invoke(D d10, E e10) {
        return get(d10, e10);
    }

    public KProperty2Impl(@NotNull o oVar, @NotNull u0 u0Var) {
        super(oVar, u0Var);
        q qVar = q.PUBLICATION;
        this.f42574n = o.b(qVar, new KProperty2Impl$_getter$1(this));
        this.f42575o = o.b(qVar, new b(this));
    }
}
