package pl;

import bn.n;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.g;
import kotlin.reflect.jvm.internal.impl.types.f1;
import kotlin.reflect.jvm.internal.impl.types.g0;
import kotlin.reflect.jvm.internal.impl.types.o0;
import kotlin.reflect.jvm.internal.impl.types.v1;
import nm.f;
import org.jetbrains.annotations.NotNull;

final class c implements f1 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final f1 f45491a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final m f45492b;

    /* renamed from: c  reason: collision with root package name */
    private final int f45493c;

    public c(@NotNull f1 f1Var, @NotNull m mVar, int i10) {
        this.f45491a = f1Var;
        this.f45492b = mVar;
        this.f45493c = i10;
    }

    @NotNull
    public n J() {
        return this.f45491a.J();
    }

    public <R, D> R M(o<R, D> oVar, D d10) {
        return this.f45491a.M(oVar, d10);
    }

    public boolean O() {
        return true;
    }

    @NotNull
    public m b() {
        return this.f45492b;
    }

    @NotNull
    public g getAnnotations() {
        return this.f45491a.getAnnotations();
    }

    public int getIndex() {
        return this.f45493c + this.f45491a.getIndex();
    }

    @NotNull
    public f getName() {
        return this.f45491a.getName();
    }

    @NotNull
    public a1 getSource() {
        return this.f45491a.getSource();
    }

    @NotNull
    public List<g0> getUpperBounds() {
        return this.f45491a.getUpperBounds();
    }

    @NotNull
    public f1 i() {
        return this.f45491a.i();
    }

    @NotNull
    public v1 k() {
        return this.f45491a.k();
    }

    @NotNull
    public o0 n() {
        return this.f45491a.n();
    }

    @NotNull
    public String toString() {
        return this.f45491a + "[inner-copy]";
    }

    public boolean v() {
        return this.f45491a.v();
    }

    @NotNull
    public f1 a() {
        return this.f45491a.a();
    }
}
