package an;

import im.q;
import im.s;
import java.util.ArrayList;
import java.util.List;
import km.f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.c;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.g;
import kotlin.reflect.jvm.internal.impl.types.g0;
import org.jetbrains.annotations.NotNull;
import pl.a1;
import pl.d1;
import rl.b;
import ym.c0;
import ym.w;
import ym.z;

public final class m extends b {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    public final ym.m f41165k;
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private final s f41166l;
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    private final a f41167m;

    static final class a extends t implements Function0<List<? extends c>> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ m f41168l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(m mVar) {
            super(0);
            this.f41168l = mVar;
        }

        @NotNull
        public final List<c> invoke() {
            return z.T0(this.f41168l.f41165k.c().d().k(this.f41168l.M0(), this.f41168l.f41165k.g()));
        }
    }

    public m(@NotNull ym.m mVar, @NotNull s sVar, int i10) {
        super(mVar.h(), mVar.e(), g.W.b(), w.b(mVar.g(), sVar.I()), z.f47080a.d(sVar.O()), sVar.J(), i10, a1.f45488a, d1.a.f45494a);
        this.f41165k = mVar;
        this.f41166l = sVar;
        this.f41167m = new a(mVar.h(), new a(this));
    }

    /* access modifiers changed from: protected */
    @NotNull
    public List<g0> J0() {
        List<q> s10 = f.s(this.f41166l, this.f41165k.j());
        if (s10.isEmpty()) {
            return q.e(tm.c.j(this).y());
        }
        c0 i10 = this.f41165k.i();
        ArrayList arrayList = new ArrayList(s.u(s10, 10));
        for (q q10 : s10) {
            arrayList.add(i10.q(q10));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: L0 */
    public a getAnnotations() {
        return this.f41167m;
    }

    @NotNull
    public final s M0() {
        return this.f41166l;
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: N0 */
    public Void I0(@NotNull g0 g0Var) {
        throw new IllegalStateException("There should be no cycles for deserialized type parameters, but found for: " + this);
    }
}
