package pl;

import bn.g;
import bn.n;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.h0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import kotlin.ranges.IntRange;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.h;
import kotlin.reflect.jvm.internal.impl.types.l;
import kotlin.reflect.jvm.internal.impl.types.o0;
import kotlin.reflect.jvm.internal.impl.types.v1;
import nm.f;
import org.jetbrains.annotations.NotNull;
import rl.m;

public final class k0 {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final n f45502a;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final h0 f45503b;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final g<nm.c, l0> f45504c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final g<a, e> f45505d;

    private static final class a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final nm.b f45506a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final List<Integer> f45507b;

        public a(@NotNull nm.b bVar, @NotNull List<Integer> list) {
            this.f45506a = bVar;
            this.f45507b = list;
        }

        @NotNull
        public final nm.b a() {
            return this.f45506a;
        }

        @NotNull
        public final List<Integer> b() {
            return this.f45507b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.a(this.f45506a, aVar.f45506a) && Intrinsics.a(this.f45507b, aVar.f45507b);
        }

        public int hashCode() {
            return (this.f45506a.hashCode() * 31) + this.f45507b.hashCode();
        }

        @NotNull
        public String toString() {
            return "ClassRequest(classId=" + this.f45506a + ", typeParametersCount=" + this.f45507b + ')';
        }
    }

    public static final class b extends rl.g {

        /* renamed from: i  reason: collision with root package name */
        private final boolean f45508i;
        @NotNull

        /* renamed from: j  reason: collision with root package name */
        private final List<f1> f45509j;
        @NotNull

        /* renamed from: k  reason: collision with root package name */
        private final l f45510k;

        public b(@NotNull n nVar, @NotNull m mVar, @NotNull f fVar, boolean z10, int i10) {
            super(nVar, mVar, fVar, a1.f45488a, false);
            this.f45508i = z10;
            IntRange r10 = m.r(0, i10);
            ArrayList arrayList = new ArrayList(s.u(r10, 10));
            Iterator it = r10.iterator();
            while (it.hasNext()) {
                int nextInt = ((h0) it).nextInt();
                kotlin.reflect.jvm.internal.impl.descriptors.annotations.g b10 = kotlin.reflect.jvm.internal.impl.descriptors.annotations.g.W.b();
                v1 v1Var = v1.INVARIANT;
                StringBuilder sb2 = new StringBuilder();
                sb2.append('T');
                sb2.append(nextInt);
                arrayList.add(rl.k0.P0(this, b10, false, v1Var, f.m(sb2.toString()), nextInt, nVar));
            }
            this.f45509j = arrayList;
            this.f45510k = new l(this, g1.d(this), s0.d(tm.c.p(this).l().i()), nVar);
        }

        public d C() {
            return null;
        }

        public boolean F0() {
            return false;
        }

        @NotNull
        /* renamed from: I0 */
        public h.b l0() {
            return h.b.f42914b;
        }

        @NotNull
        /* renamed from: J0 */
        public l i() {
            return this.f45510k;
        }

        /* access modifiers changed from: protected */
        @NotNull
        /* renamed from: K0 */
        public h.b i0(@NotNull kotlin.reflect.jvm.internal.impl.types.checker.g gVar) {
            return h.b.f42914b;
        }

        public h1<o0> S() {
            return null;
        }

        public boolean V() {
            return false;
        }

        public boolean Y() {
            return false;
        }

        public boolean c0() {
            return false;
        }

        @NotNull
        public kotlin.reflect.jvm.internal.impl.descriptors.annotations.g getAnnotations() {
            return kotlin.reflect.jvm.internal.impl.descriptors.annotations.g.W.b();
        }

        @NotNull
        public f getKind() {
            return f.CLASS;
        }

        @NotNull
        public u getVisibility() {
            return t.f45538e;
        }

        public boolean h0() {
            return false;
        }

        public boolean isExternal() {
            return false;
        }

        public boolean isInline() {
            return false;
        }

        @NotNull
        public Collection<d> j() {
            return t0.e();
        }

        public boolean k0() {
            return false;
        }

        public e m0() {
            return null;
        }

        @NotNull
        public List<f1> o() {
            return this.f45509j;
        }

        @NotNull
        public e0 q() {
            return e0.FINAL;
        }

        @NotNull
        public String toString() {
            return "class " + getName() + " (not found)";
        }

        @NotNull
        public Collection<e> x() {
            return r.j();
        }

        public boolean y() {
            return this.f45508i;
        }
    }

    static final class c extends t implements Function1<a, e> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ k0 f45511l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(k0 k0Var) {
            super(1);
            this.f45511l = k0Var;
        }

        @NotNull
        /* renamed from: a */
        public final e invoke(@NotNull a aVar) {
            m mVar;
            int i10;
            nm.b a10 = aVar.a();
            List<Integer> b10 = aVar.b();
            if (!a10.k()) {
                nm.b g10 = a10.g();
                if (g10 == null || (mVar = this.f45511l.d(g10, z.Z(b10, 1))) == null) {
                    mVar = (g) this.f45511l.f45504c.invoke(a10.h());
                }
                m mVar2 = mVar;
                boolean l10 = a10.l();
                n c10 = this.f45511l.f45502a;
                f j10 = a10.j();
                Integer num = (Integer) z.j0(b10);
                if (num != null) {
                    i10 = num.intValue();
                } else {
                    i10 = 0;
                }
                return new b(c10, mVar2, j10, l10, i10);
            }
            throw new UnsupportedOperationException("Unresolved local class: " + a10);
        }
    }

    static final class d extends t implements Function1<nm.c, l0> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ k0 f45512l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(k0 k0Var) {
            super(1);
            this.f45512l = k0Var;
        }

        @NotNull
        /* renamed from: a */
        public final l0 invoke(@NotNull nm.c cVar) {
            return new m(this.f45512l.f45503b, cVar);
        }
    }

    public k0(@NotNull n nVar, @NotNull h0 h0Var) {
        this.f45502a = nVar;
        this.f45503b = h0Var;
        this.f45504c = nVar.i(new d(this));
        this.f45505d = nVar.i(new c(this));
    }

    @NotNull
    public final e d(@NotNull nm.b bVar, @NotNull List<Integer> list) {
        return this.f45505d.invoke(new a(bVar, list));
    }
}
