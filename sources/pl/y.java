package pl;

import java.util.Collection;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.g;
import kotlin.reflect.jvm.internal.impl.types.g0;
import kotlin.reflect.jvm.internal.impl.types.m1;
import kotlin.reflect.jvm.internal.impl.types.o1;
import nm.f;
import org.jetbrains.annotations.NotNull;
import pl.a;
import pl.b;

public interface y extends b {

    public interface a<D extends y> {
        @NotNull
        a<D> a();

        @NotNull
        a<D> b(@NotNull List<j1> list);

        D build();

        @NotNull
        a<D> c(b bVar);

        @NotNull
        a<D> d(@NotNull u uVar);

        @NotNull
        a<D> e();

        @NotNull
        <V> a<D> f(@NotNull a.C0841a<V> aVar, V v10);

        @NotNull
        a<D> g(x0 x0Var);

        @NotNull
        a<D> h(@NotNull e0 e0Var);

        @NotNull
        a<D> i(@NotNull m1 m1Var);

        @NotNull
        a<D> j();

        @NotNull
        a<D> k(@NotNull b.a aVar);

        @NotNull
        a<D> l(@NotNull f fVar);

        @NotNull
        a<D> m();

        @NotNull
        a<D> n(x0 x0Var);

        @NotNull
        a<D> o(@NotNull g0 g0Var);

        @NotNull
        a<D> p(@NotNull m mVar);

        @NotNull
        a<D> q(boolean z10);

        @NotNull
        a<D> r(@NotNull List<f1> list);

        @NotNull
        a<D> s(@NotNull g gVar);

        @NotNull
        a<D> t();
    }

    boolean A0();

    boolean B();

    boolean E0();

    @NotNull
    y a();

    @NotNull
    m b();

    y c(@NotNull o1 o1Var);

    @NotNull
    Collection<? extends y> e();

    boolean isInfix();

    boolean isInline();

    boolean isOperator();

    boolean isSuspend();

    y r0();

    @NotNull
    a<? extends y> s();
}
