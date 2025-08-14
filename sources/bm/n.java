package bm;

import am.d;
import am.g;
import em.j;
import em.y;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.g0;
import kotlin.reflect.jvm.internal.impl.types.h0;
import kotlin.reflect.jvm.internal.impl.types.q1;
import kotlin.reflect.jvm.internal.impl.types.v1;
import org.jetbrains.annotations.NotNull;
import pl.a1;
import pl.m;
import rl.b;

public final class n extends b {
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private final g f41409k;
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private final y f41410l;

    public n(@NotNull g gVar, @NotNull y yVar, int i10, @NotNull m mVar) {
        super(gVar.e(), mVar, new d(gVar, yVar, false, 4, (DefaultConstructorMarker) null), yVar.getName(), v1.INVARIANT, false, i10, a1.f45488a, gVar.a().v());
        this.f41409k = gVar;
        this.f41410l = yVar;
    }

    private final List<g0> K0() {
        Collection<j> upperBounds = this.f41410l.getUpperBounds();
        if (upperBounds.isEmpty()) {
            return q.e(h0.d(this.f41409k.d().l().i(), this.f41409k.d().l().I()));
        }
        ArrayList arrayList = new ArrayList(s.u(upperBounds, 10));
        for (j o10 : upperBounds) {
            arrayList.add(this.f41409k.g().o(o10, cm.b.b(q1.COMMON, false, false, this, 3, (Object) null)));
        }
        return arrayList;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public List<g0> H0(@NotNull List<? extends g0> list) {
        return this.f41409k.a().r().i(this, list, this.f41409k);
    }

    /* access modifiers changed from: protected */
    public void I0(@NotNull g0 g0Var) {
    }

    /* access modifiers changed from: protected */
    @NotNull
    public List<g0> J0() {
        return K0();
    }
}
