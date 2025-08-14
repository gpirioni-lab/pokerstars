package qm;

import java.util.Collection;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.types.checker.NewCapturedTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.checker.g;
import kotlin.reflect.jvm.internal.impl.types.g0;
import kotlin.reflect.jvm.internal.impl.types.j1;
import kotlin.reflect.jvm.internal.impl.types.v1;
import ml.h;
import org.jetbrains.annotations.NotNull;
import pl.f1;

public final class c implements b {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final j1 f45834a;

    /* renamed from: b  reason: collision with root package name */
    private NewCapturedTypeConstructor f45835b;

    public c(@NotNull j1 j1Var) {
        this.f45834a = j1Var;
        getProjection().b();
        v1 v1Var = v1.INVARIANT;
    }

    public Void b() {
        return null;
    }

    public final NewCapturedTypeConstructor c() {
        return this.f45835b;
    }

    @NotNull
    /* renamed from: d */
    public c m(@NotNull g gVar) {
        return new c(getProjection().m(gVar));
    }

    public final void e(NewCapturedTypeConstructor newCapturedTypeConstructor) {
        this.f45835b = newCapturedTypeConstructor;
    }

    @NotNull
    public List<f1> getParameters() {
        return r.j();
    }

    @NotNull
    public j1 getProjection() {
        return this.f45834a;
    }

    @NotNull
    public Collection<g0> i() {
        Object obj;
        if (getProjection().b() == v1.OUT_VARIANCE) {
            obj = getProjection().getType();
        } else {
            obj = l().I();
        }
        return q.e(obj);
    }

    @NotNull
    public h l() {
        return getProjection().getType().K0().l();
    }

    public /* bridge */ /* synthetic */ pl.h n() {
        return (pl.h) b();
    }

    public boolean o() {
        return false;
    }

    @NotNull
    public String toString() {
        return "CapturedTypeConstructor(" + getProjection() + ')';
    }
}
