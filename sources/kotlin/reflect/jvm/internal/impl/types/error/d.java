package kotlin.reflect.jvm.internal.impl.types.error;

import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.g;
import ml.e;
import ml.h;
import nm.c;
import nm.f;
import org.jetbrains.annotations.NotNull;
import pl.g0;
import pl.h0;
import pl.m;
import pl.o;
import pl.q0;

public final class d implements h0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final d f43001a = new d();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final f f43002b = f.p(b.ERROR_MODULE.getDebugText());
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static final List<h0> f43003c = r.j();
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private static final List<h0> f43004d = r.j();
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private static final Set<h0> f43005e = t0.e();
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private static final h f43006f = e.f43866h.a();

    private d() {
    }

    @NotNull
    public q0 A(@NotNull c cVar) {
        throw new IllegalStateException("Should not be called!");
    }

    public <T> T C0(@NotNull g0<T> g0Var) {
        return null;
    }

    public <R, D> R M(@NotNull o<R, D> oVar, D d10) {
        return null;
    }

    public boolean Q(@NotNull h0 h0Var) {
        return false;
    }

    @NotNull
    public m a() {
        return this;
    }

    public m b() {
        return null;
    }

    @NotNull
    public f f0() {
        return f43002b;
    }

    @NotNull
    public g getAnnotations() {
        return g.W.b();
    }

    @NotNull
    public f getName() {
        return f0();
    }

    @NotNull
    public h l() {
        return f43006f;
    }

    @NotNull
    public Collection<c> p(@NotNull c cVar, @NotNull Function1<? super f, Boolean> function1) {
        return r.j();
    }

    @NotNull
    public List<h0> x0() {
        return f43004d;
    }
}
