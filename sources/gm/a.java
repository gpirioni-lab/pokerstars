package gm;

import bn.g;
import bn.n;
import gm.b;
import gm.s;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.t;
import kotlin.reflect.jvm.internal.impl.types.g0;
import nm.f;
import org.jetbrains.annotations.NotNull;
import pl.a1;
import ym.y;

public abstract class a<A, C> extends b<A, C0748a<? extends A, ? extends C>> implements ym.c<A, C> {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final g<s, C0748a<A, C>> f41603b;

    /* renamed from: gm.a$a  reason: collision with other inner class name */
    public static final class C0748a<A, C> extends b.a<A> {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final Map<v, List<A>> f41604a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final Map<v, C> f41605b;
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        private final Map<v, C> f41606c;

        public C0748a(@NotNull Map<v, ? extends List<? extends A>> map, @NotNull Map<v, ? extends C> map2, @NotNull Map<v, ? extends C> map3) {
            this.f41604a = map;
            this.f41605b = map2;
            this.f41606c = map3;
        }

        @NotNull
        public Map<v, List<A>> a() {
            return this.f41604a;
        }

        @NotNull
        public final Map<v, C> b() {
            return this.f41606c;
        }

        @NotNull
        public final Map<v, C> c() {
            return this.f41605b;
        }
    }

    static final class b extends t implements Function2<C0748a<? extends A, ? extends C>, v, C> {

        /* renamed from: l  reason: collision with root package name */
        public static final b f41607l = new b();

        b() {
            super(2);
        }

        /* renamed from: a */
        public final C invoke(@NotNull C0748a<? extends A, ? extends C> aVar, @NotNull v vVar) {
            return aVar.b().get(vVar);
        }
    }

    public static final class c implements s.d {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a<A, C> f41608a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ HashMap<v, List<A>> f41609b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ s f41610c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ HashMap<v, C> f41611d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ HashMap<v, C> f41612e;

        /* renamed from: gm.a$c$a  reason: collision with other inner class name */
        public final class C0749a extends b implements s.e {
            public C0749a(@NotNull v vVar) {
                super(vVar);
            }

            public s.a b(int i10, @NotNull nm.b bVar, @NotNull a1 a1Var) {
                v e10 = v.f41713b.e(d(), i10);
                List list = c.this.f41609b.get(e10);
                if (list == null) {
                    list = new ArrayList();
                    c.this.f41609b.put(e10, list);
                }
                return c.this.f41608a.x(bVar, a1Var, list);
            }
        }

        public class b implements s.c {
            @NotNull

            /* renamed from: a  reason: collision with root package name */
            private final v f41614a;
            @NotNull

            /* renamed from: b  reason: collision with root package name */
            private final ArrayList<A> f41615b = new ArrayList<>();

            public b(@NotNull v vVar) {
                this.f41614a = vVar;
            }

            public void a() {
                if (!this.f41615b.isEmpty()) {
                    c.this.f41609b.put(this.f41614a, this.f41615b);
                }
            }

            public s.a c(@NotNull nm.b bVar, @NotNull a1 a1Var) {
                return c.this.f41608a.x(bVar, a1Var, this.f41615b);
            }

            /* access modifiers changed from: protected */
            @NotNull
            public final v d() {
                return this.f41614a;
            }
        }

        c(a<A, C> aVar, HashMap<v, List<A>> hashMap, s sVar, HashMap<v, C> hashMap2, HashMap<v, C> hashMap3) {
            this.f41608a = aVar;
            this.f41609b = hashMap;
            this.f41610c = sVar;
            this.f41611d = hashMap2;
            this.f41612e = hashMap3;
        }

        public s.e a(@NotNull f fVar, @NotNull String str) {
            return new C0749a(v.f41713b.d(fVar.c(), str));
        }

        public s.c b(@NotNull f fVar, @NotNull String str, Object obj) {
            C F;
            v a10 = v.f41713b.a(fVar.c(), str);
            if (!(obj == null || (F = this.f41608a.F(str, obj)) == null)) {
                this.f41612e.put(a10, F);
            }
            return new b(a10);
        }
    }

    static final class d extends t implements Function2<C0748a<? extends A, ? extends C>, v, C> {

        /* renamed from: l  reason: collision with root package name */
        public static final d f41617l = new d();

        d() {
            super(2);
        }

        /* renamed from: a */
        public final C invoke(@NotNull C0748a<? extends A, ? extends C> aVar, @NotNull v vVar) {
            return aVar.c().get(vVar);
        }
    }

    static final class e extends t implements Function1<s, C0748a<? extends A, ? extends C>> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ a<A, C> f41618l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(a<A, C> aVar) {
            super(1);
            this.f41618l = aVar;
        }

        @NotNull
        /* renamed from: a */
        public final C0748a<A, C> invoke(@NotNull s sVar) {
            return this.f41618l.E(sVar);
        }
    }

    public a(@NotNull n nVar, @NotNull q qVar) {
        super(qVar);
        this.f41603b = nVar.i(new e(this));
    }

    /* access modifiers changed from: private */
    public final C0748a<A, C> E(s sVar) {
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        HashMap hashMap3 = new HashMap();
        sVar.a(new c(this, hashMap, sVar, hashMap3, hashMap2), q(sVar));
        return new C0748a<>(hashMap, hashMap2, hashMap3);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x001e, code lost:
        r4 = r10;
        r5 = r12;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final C G(ym.y r11, im.n r12, ym.b r13, kotlin.reflect.jvm.internal.impl.types.g0 r14, kotlin.jvm.functions.Function2<? super gm.a.C0748a<? extends A, ? extends C>, ? super gm.v, ? extends C> r15) {
        /*
            r10 = this;
            km.b$b r0 = km.b.A
            int r1 = r12.V()
            java.lang.Boolean r6 = r0.d(r1)
            boolean r7 = mm.i.f(r12)
            r4 = 1
            r5 = 1
            r2 = r10
            r3 = r11
            gm.s r0 = r2.u(r3, r4, r5, r6, r7)
            gm.s r0 = r10.o(r11, r0)
            r1 = 0
            if (r0 != 0) goto L_0x001e
            return r1
        L_0x001e:
            hm.a r2 = r0.c()
            mm.e r2 = r2.d()
            gm.i$a r3 = gm.i.f41673b
            mm.e r3 = r3.a()
            boolean r9 = r2.d(r3)
            km.c r6 = r11.b()
            km.g r7 = r11.d()
            r4 = r10
            r5 = r12
            r8 = r13
            gm.v r11 = r4.r(r5, r6, r7, r8, r9)
            if (r11 != 0) goto L_0x0042
            return r1
        L_0x0042:
            bn.g<gm.s, gm.a$a<A, C>> r12 = r10.f41603b
            java.lang.Object r12 = r12.invoke(r0)
            java.lang.Object r11 = r15.invoke(r12, r11)
            if (r11 != 0) goto L_0x004f
            return r1
        L_0x004f:
            boolean r12 = ml.o.d(r14)
            if (r12 == 0) goto L_0x0059
            java.lang.Object r11 = r10.H(r11)
        L_0x0059:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: gm.a.G(ym.y, im.n, ym.b, kotlin.reflect.jvm.internal.impl.types.g0, kotlin.jvm.functions.Function2):java.lang.Object");
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: C */
    public C0748a<A, C> p(@NotNull s sVar) {
        return this.f41603b.invoke(sVar);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v6, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v2, resolved type: rm.q$b$b} */
    /* access modifiers changed from: protected */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean D(@org.jetbrains.annotations.NotNull nm.b r3, @org.jetbrains.annotations.NotNull java.util.Map<nm.f, ? extends rm.g<?>> r4) {
        /*
            r2 = this;
            ll.a r0 = ll.a.f43626a
            nm.b r0 = r0.a()
            boolean r3 = kotlin.jvm.internal.Intrinsics.a(r3, r0)
            r0 = 0
            if (r3 != 0) goto L_0x000e
            return r0
        L_0x000e:
            java.lang.String r3 = "value"
            nm.f r3 = nm.f.m(r3)
            java.lang.Object r3 = r4.get(r3)
            boolean r4 = r3 instanceof rm.q
            r1 = 0
            if (r4 == 0) goto L_0x0020
            rm.q r3 = (rm.q) r3
            goto L_0x0021
        L_0x0020:
            r3 = r1
        L_0x0021:
            if (r3 != 0) goto L_0x0024
            return r0
        L_0x0024:
            java.lang.Object r3 = r3.b()
            boolean r4 = r3 instanceof rm.q.b.C0859b
            if (r4 == 0) goto L_0x002f
            r1 = r3
            rm.q$b$b r1 = (rm.q.b.C0859b) r1
        L_0x002f:
            if (r1 != 0) goto L_0x0032
            return r0
        L_0x0032:
            nm.b r3 = r1.b()
            boolean r3 = r2.v(r3)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: gm.a.D(nm.b, java.util.Map):boolean");
    }

    /* access modifiers changed from: protected */
    public abstract C F(@NotNull String str, @NotNull Object obj);

    /* access modifiers changed from: protected */
    public abstract C H(@NotNull C c10);

    public C a(@NotNull y yVar, @NotNull im.n nVar, @NotNull g0 g0Var) {
        return G(yVar, nVar, ym.b.PROPERTY_GETTER, g0Var, b.f41607l);
    }

    public C e(@NotNull y yVar, @NotNull im.n nVar, @NotNull g0 g0Var) {
        return G(yVar, nVar, ym.b.PROPERTY, g0Var, d.f41617l);
    }
}
