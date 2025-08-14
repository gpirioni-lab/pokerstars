package kotlin.reflect.jvm.internal;

import java.lang.reflect.Member;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;
import kotlin.reflect.jvm.internal.KPropertyImpl;
import kotlin.reflect.n;
import org.jetbrains.annotations.NotNull;
import pl.u0;
import sk.m;
import sk.q;

public class KProperty1Impl<T, V> extends KPropertyImpl<V> implements n<T, V> {
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    private final m<a<T, V>> f42570n;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final m<Member> f42571o;

    public static final class a<T, V> extends KPropertyImpl.c<V> implements n.a<T, V> {
        @NotNull

        /* renamed from: i  reason: collision with root package name */
        private final KProperty1Impl<T, V> f42572i;

        public a(@NotNull KProperty1Impl<T, ? extends V> kProperty1Impl) {
            this.f42572i = kProperty1Impl;
        }

        @NotNull
        /* renamed from: G */
        public KProperty1Impl<T, V> j() {
            return this.f42572i;
        }

        public V invoke(T t10) {
            return j().get(t10);
        }
    }

    static final class b extends t implements Function0<Member> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ KProperty1Impl<T, V> f42573l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(KProperty1Impl<T, ? extends V> kProperty1Impl) {
            super(0);
            this.f42573l = kProperty1Impl;
        }

        /* renamed from: b */
        public final Member invoke() {
            return this.f42573l.D();
        }
    }

    public KProperty1Impl(@NotNull o oVar, @NotNull String str, @NotNull String str2, Object obj) {
        super(oVar, str, str2, obj);
        q qVar = q.PUBLICATION;
        this.f42570n = o.b(qVar, new KProperty1Impl$_getter$1(this));
        this.f42571o = o.b(qVar, new b(this));
    }

    @NotNull
    /* renamed from: K */
    public a<T, V> d() {
        return this.f42570n.getValue();
    }

    public V get(T t10) {
        return d().call(t10);
    }

    public V invoke(T t10) {
        return get(t10);
    }

    public KProperty1Impl(@NotNull o oVar, @NotNull u0 u0Var) {
        super(oVar, u0Var);
        q qVar = q.PUBLICATION;
        this.f42570n = o.b(qVar, new KProperty1Impl$_getter$1(this));
        this.f42571o = o.b(qVar, new b(this));
    }
}
