package ym;

import im.b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import km.c;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.reflect.jvm.internal.impl.types.g0;
import nm.f;
import org.jetbrains.annotations.NotNull;
import pl.a1;
import pl.d;
import pl.h;
import pl.h0;
import pl.j1;
import pl.k0;
import pl.x;
import rm.a0;
import rm.g;
import rm.i;
import rm.j;
import rm.k;
import rm.l;
import rm.m;
import rm.q;
import rm.r;
import rm.u;
import rm.v;
import rm.y;
import rm.z;

public final class e {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final h0 f46971a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final k0 f46972b;

    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f46973a;

        /* JADX WARNING: Can't wrap try/catch for region: R(28:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|21|22|23|24|(2:25|26)|27|29) */
        /* JADX WARNING: Can't wrap try/catch for region: R(29:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|21|22|23|24|25|26|27|29) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x0034 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x003d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0046 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0050 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x005a */
        /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x0064 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x006e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x0078 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x002b */
        static {
            /*
                im.b$b$c$c[] r0 = im.b.C0762b.c.C0765c.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                im.b$b$c$c r1 = im.b.C0762b.c.C0765c.BYTE     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                im.b$b$c$c r1 = im.b.C0762b.c.C0765c.CHAR     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                im.b$b$c$c r1 = im.b.C0762b.c.C0765c.SHORT     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                im.b$b$c$c r1 = im.b.C0762b.c.C0765c.INT     // Catch:{ NoSuchFieldError -> 0x002b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                im.b$b$c$c r1 = im.b.C0762b.c.C0765c.LONG     // Catch:{ NoSuchFieldError -> 0x0034 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0034 }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0034 }
            L_0x0034:
                im.b$b$c$c r1 = im.b.C0762b.c.C0765c.FLOAT     // Catch:{ NoSuchFieldError -> 0x003d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003d }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003d }
            L_0x003d:
                im.b$b$c$c r1 = im.b.C0762b.c.C0765c.DOUBLE     // Catch:{ NoSuchFieldError -> 0x0046 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0046 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0046 }
            L_0x0046:
                im.b$b$c$c r1 = im.b.C0762b.c.C0765c.BOOLEAN     // Catch:{ NoSuchFieldError -> 0x0050 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0050 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0050 }
            L_0x0050:
                im.b$b$c$c r1 = im.b.C0762b.c.C0765c.STRING     // Catch:{ NoSuchFieldError -> 0x005a }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x005a }
                r2 = 9
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x005a }
            L_0x005a:
                im.b$b$c$c r1 = im.b.C0762b.c.C0765c.CLASS     // Catch:{ NoSuchFieldError -> 0x0064 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0064 }
                r2 = 10
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0064 }
            L_0x0064:
                im.b$b$c$c r1 = im.b.C0762b.c.C0765c.ENUM     // Catch:{ NoSuchFieldError -> 0x006e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006e }
                r2 = 11
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006e }
            L_0x006e:
                im.b$b$c$c r1 = im.b.C0762b.c.C0765c.ANNOTATION     // Catch:{ NoSuchFieldError -> 0x0078 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0078 }
                r2 = 12
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0078 }
            L_0x0078:
                im.b$b$c$c r1 = im.b.C0762b.c.C0765c.ARRAY     // Catch:{ NoSuchFieldError -> 0x0082 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0082 }
                r2 = 13
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0082 }
            L_0x0082:
                f46973a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: ym.e.a.<clinit>():void");
        }
    }

    public e(@NotNull h0 h0Var, @NotNull k0 k0Var) {
        this.f46971a = h0Var;
        this.f46972b = k0Var;
    }

    private final boolean b(g<?> gVar, g0 g0Var, b.C0762b.c cVar) {
        int i10;
        pl.e eVar;
        boolean z10;
        b.C0762b.c.C0765c N = cVar.N();
        if (N == null) {
            i10 = -1;
        } else {
            i10 = a.f46973a[N.ordinal()];
        }
        if (i10 == 10) {
            h n10 = g0Var.K0().n();
            if (n10 instanceof pl.e) {
                eVar = (pl.e) n10;
            } else {
                eVar = null;
            }
            if (eVar == null || ml.h.l0(eVar)) {
                return true;
            }
            return false;
        } else if (i10 != 13) {
            return Intrinsics.a(gVar.a(this.f46971a), g0Var);
        } else {
            if (!(gVar instanceof rm.b) || ((List) ((rm.b) gVar).b()).size() != cVar.E().size()) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (z10) {
                g0 k10 = c().k(g0Var);
                rm.b bVar = (rm.b) gVar;
                IntRange k11 = r.k((Collection) bVar.b());
                if (!(k11 instanceof Collection) || !((Collection) k11).isEmpty()) {
                    Iterator it = k11.iterator();
                    while (it.hasNext()) {
                        int nextInt = ((kotlin.collections.h0) it).nextInt();
                        if (!b((g) ((List) bVar.b()).get(nextInt), k10, cVar.C(nextInt))) {
                            return false;
                        }
                    }
                }
            } else {
                throw new IllegalStateException(("Deserialized ArrayValue should have the same number of elements as the original array value: " + gVar).toString());
            }
        }
        return true;
    }

    private final ml.h c() {
        return this.f46971a.l();
    }

    private final Pair<f, g<?>> d(b.C0762b bVar, Map<f, ? extends j1> map, c cVar) {
        j1 j1Var = (j1) map.get(w.b(cVar, bVar.r()));
        if (j1Var == null) {
            return null;
        }
        return new Pair<>(w.b(cVar, bVar.r()), g(j1Var.getType(), bVar.s(), cVar));
    }

    private final pl.e e(nm.b bVar) {
        return x.c(this.f46971a, bVar, this.f46972b);
    }

    private final g<?> g(g0 g0Var, b.C0762b.c cVar, c cVar2) {
        g<?> f10 = f(g0Var, cVar, cVar2);
        if (!b(f10, g0Var, cVar)) {
            f10 = null;
        }
        if (f10 != null) {
            return f10;
        }
        k.a aVar = k.f46361b;
        return aVar.a("Unexpected argument value: actual type " + cVar.N() + " != expected type " + g0Var);
    }

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.descriptors.annotations.c a(@NotNull b bVar, @NotNull c cVar) {
        d dVar;
        pl.e e10 = e(w.a(cVar, bVar.v()));
        Map i10 = n0.i();
        if (bVar.s() != 0 && !kotlin.reflect.jvm.internal.impl.types.error.k.m(e10) && pm.e.t(e10) && (dVar = (d) z.I0(e10.j())) != null) {
            List<j1> h10 = dVar.h();
            LinkedHashMap linkedHashMap = new LinkedHashMap(m.d(m0.e(s.u(h10, 10)), 16));
            for (T next : h10) {
                linkedHashMap.put(((j1) next).getName(), next);
            }
            List<b.C0762b> t10 = bVar.t();
            ArrayList arrayList = new ArrayList();
            for (b.C0762b d10 : t10) {
                Pair<f, g<?>> d11 = d(d10, linkedHashMap, cVar);
                if (d11 != null) {
                    arrayList.add(d11);
                }
            }
            i10 = n0.t(arrayList);
        }
        return new kotlin.reflect.jvm.internal.impl.descriptors.annotations.d(e10.n(), i10, a1.f45488a);
    }

    @NotNull
    public final g<?> f(@NotNull g0 g0Var, @NotNull b.C0762b.c cVar, @NotNull c cVar2) {
        int i10;
        g<?> dVar;
        g<?> gVar;
        boolean z10;
        boolean booleanValue = km.b.O.d(cVar.J()).booleanValue();
        b.C0762b.c.C0765c N = cVar.N();
        if (N == null) {
            i10 = -1;
        } else {
            i10 = a.f46973a[N.ordinal()];
        }
        switch (i10) {
            case 1:
                byte L = (byte) ((int) cVar.L());
                if (!booleanValue) {
                    dVar = new rm.d(L);
                    break;
                } else {
                    dVar = new rm.x(L);
                    break;
                }
            case 2:
                return new rm.e((char) ((int) cVar.L()));
            case 3:
                short L2 = (short) ((int) cVar.L());
                if (!booleanValue) {
                    dVar = new u(L2);
                    break;
                } else {
                    dVar = new a0(L2);
                    break;
                }
            case 4:
                int L3 = (int) cVar.L();
                if (booleanValue) {
                    return new y(L3);
                }
                return new m(L3);
            case 5:
                long L4 = cVar.L();
                if (booleanValue) {
                    gVar = new z(L4);
                } else {
                    gVar = new r(L4);
                }
                return gVar;
            case 6:
                return new l(cVar.K());
            case 7:
                return new i(cVar.H());
            case 8:
                if (cVar.L() != 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                return new rm.c(z10);
            case 9:
                return new v(cVar2.getString(cVar.M()));
            case 10:
                return new q(w.a(cVar2, cVar.F()), cVar.B());
            case 11:
                return new j(w.a(cVar2, cVar.F()), w.b(cVar2, cVar.I()));
            case 12:
                return new rm.a(a(cVar.A(), cVar2));
            case 13:
                rm.h hVar = rm.h.f46357a;
                List<b.C0762b.c> E = cVar.E();
                ArrayList arrayList = new ArrayList(s.u(E, 10));
                for (b.C0762b.c f10 : E) {
                    arrayList.add(f(c().i(), f10, cVar2));
                }
                return hVar.a(arrayList, g0Var);
            default:
                throw new IllegalStateException(("Unsupported annotation argument type: " + cVar.N() + " (expected " + g0Var + ')').toString());
        }
        return dVar;
    }
}
