package ym;

import im.b;
import im.n;
import im.q;
import im.s;
import im.u;
import java.util.ArrayList;
import java.util.List;
import km.e;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.c;
import kotlin.reflect.jvm.internal.impl.protobuf.i;
import kotlin.reflect.jvm.internal.impl.types.g0;
import org.jetbrains.annotations.NotNull;
import pl.h0;
import pl.k0;
import rm.g;
import ym.y;

public final class d implements c<c, g<?>> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final xm.a f46967a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final e f46968b;

    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f46969a;

        /* JADX WARNING: Can't wrap try/catch for region: R(9:0|1|2|3|4|5|6|7|9) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        static {
            /*
                ym.b[] r0 = ym.b.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                ym.b r1 = ym.b.PROPERTY     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                ym.b r1 = ym.b.PROPERTY_GETTER     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                ym.b r1 = ym.b.PROPERTY_SETTER     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                f46969a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: ym.d.a.<clinit>():void");
        }
    }

    public d(@NotNull h0 h0Var, @NotNull k0 k0Var, @NotNull xm.a aVar) {
        this.f46967a = aVar;
        this.f46968b = new e(h0Var, k0Var);
    }

    @NotNull
    public List<c> b(@NotNull y.a aVar) {
        List<b> list = (List) aVar.f().p(this.f46967a.a());
        if (list == null) {
            list = r.j();
        }
        ArrayList arrayList = new ArrayList(s.u(list, 10));
        for (b a10 : list) {
            arrayList.add(this.f46968b.a(a10, aVar.b()));
        }
        return arrayList;
    }

    @NotNull
    public List<c> c(@NotNull y yVar, @NotNull im.g gVar) {
        List<b> list = (List) gVar.p(this.f46967a.d());
        if (list == null) {
            list = r.j();
        }
        ArrayList arrayList = new ArrayList(s.u(list, 10));
        for (b a10 : list) {
            arrayList.add(this.f46968b.a(a10, yVar.b()));
        }
        return arrayList;
    }

    @NotNull
    public List<c> d(@NotNull q qVar, @NotNull km.c cVar) {
        List<b> list = (List) qVar.p(this.f46967a.o());
        if (list == null) {
            list = r.j();
        }
        ArrayList arrayList = new ArrayList(s.u(list, 10));
        for (b a10 : list) {
            arrayList.add(this.f46968b.a(a10, cVar));
        }
        return arrayList;
    }

    @NotNull
    public List<c> f(@NotNull y yVar, @NotNull kotlin.reflect.jvm.internal.impl.protobuf.q qVar, @NotNull b bVar, int i10, @NotNull u uVar) {
        List<b> list = (List) uVar.p(this.f46967a.h());
        if (list == null) {
            list = r.j();
        }
        ArrayList arrayList = new ArrayList(s.u(list, 10));
        for (b a10 : list) {
            arrayList.add(this.f46968b.a(a10, yVar.b()));
        }
        return arrayList;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v5, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v5, resolved type: java.util.List} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v10, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v7, resolved type: java.util.List} */
    /* JADX WARNING: Multi-variable type inference failed */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.util.List<kotlin.reflect.jvm.internal.impl.descriptors.annotations.c> g(@org.jetbrains.annotations.NotNull ym.y r4, @org.jetbrains.annotations.NotNull kotlin.reflect.jvm.internal.impl.protobuf.q r5, @org.jetbrains.annotations.NotNull ym.b r6) {
        /*
            r3 = this;
            boolean r0 = r5 instanceof im.i
            r1 = 0
            if (r0 == 0) goto L_0x0017
            xm.a r6 = r3.f46967a
            kotlin.reflect.jvm.internal.impl.protobuf.i$f r6 = r6.g()
            if (r6 == 0) goto L_0x0059
            im.i r5 = (im.i) r5
            java.lang.Object r5 = r5.p(r6)
            r1 = r5
            java.util.List r1 = (java.util.List) r1
            goto L_0x0059
        L_0x0017:
            boolean r0 = r5 instanceof im.n
            if (r0 == 0) goto L_0x0089
            int[] r0 = ym.d.a.f46969a
            int r2 = r6.ordinal()
            r0 = r0[r2]
            r2 = 1
            if (r0 == r2) goto L_0x0048
            r2 = 2
            if (r0 == r2) goto L_0x0048
            r2 = 3
            if (r0 != r2) goto L_0x002d
            goto L_0x0048
        L_0x002d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r0 = "Unsupported callable kind with property proto for receiver annotations: "
            r5.append(r0)
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            throw r4
        L_0x0048:
            xm.a r6 = r3.f46967a
            kotlin.reflect.jvm.internal.impl.protobuf.i$f r6 = r6.l()
            if (r6 == 0) goto L_0x0059
            im.n r5 = (im.n) r5
            java.lang.Object r5 = r5.p(r6)
            r1 = r5
            java.util.List r1 = (java.util.List) r1
        L_0x0059:
            if (r1 != 0) goto L_0x005f
            java.util.List r1 = kotlin.collections.r.j()
        L_0x005f:
            java.util.ArrayList r5 = new java.util.ArrayList
            r6 = 10
            int r6 = kotlin.collections.s.u(r1, r6)
            r5.<init>(r6)
            java.util.Iterator r6 = r1.iterator()
        L_0x006e:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L_0x0088
            java.lang.Object r0 = r6.next()
            im.b r0 = (im.b) r0
            ym.e r1 = r3.f46968b
            km.c r2 = r4.b()
            kotlin.reflect.jvm.internal.impl.descriptors.annotations.c r0 = r1.a(r0, r2)
            r5.add(r0)
            goto L_0x006e
        L_0x0088:
            return r5
        L_0x0089:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r0 = "Unknown message: "
            r6.append(r0)
            r6.append(r5)
            java.lang.String r5 = r6.toString()
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ym.d.g(ym.y, kotlin.reflect.jvm.internal.impl.protobuf.q, ym.b):java.util.List");
    }

    @NotNull
    public List<c> h(@NotNull y yVar, @NotNull n nVar) {
        List<b> list;
        i.f j10 = this.f46967a.j();
        if (j10 != null) {
            list = (List) nVar.p(j10);
        } else {
            list = null;
        }
        if (list == null) {
            list = r.j();
        }
        ArrayList arrayList = new ArrayList(s.u(list, 10));
        for (b a10 : list) {
            arrayList.add(this.f46968b.a(a10, yVar.b()));
        }
        return arrayList;
    }

    @NotNull
    public List<c> i(@NotNull y yVar, @NotNull n nVar) {
        List<b> list;
        i.f k10 = this.f46967a.k();
        if (k10 != null) {
            list = (List) nVar.p(k10);
        } else {
            list = null;
        }
        if (list == null) {
            list = r.j();
        }
        ArrayList arrayList = new ArrayList(s.u(list, 10));
        for (b a10 : list) {
            arrayList.add(this.f46968b.a(a10, yVar.b()));
        }
        return arrayList;
    }

    @NotNull
    public List<c> j(@NotNull y yVar, @NotNull kotlin.reflect.jvm.internal.impl.protobuf.q qVar, @NotNull b bVar) {
        List<b> list;
        if (qVar instanceof im.d) {
            list = (List) ((im.d) qVar).p(this.f46967a.c());
        } else if (qVar instanceof im.i) {
            list = (List) ((im.i) qVar).p(this.f46967a.f());
        } else if (qVar instanceof n) {
            int i10 = a.f46969a[bVar.ordinal()];
            if (i10 == 1) {
                list = (List) ((n) qVar).p(this.f46967a.i());
            } else if (i10 == 2) {
                list = (List) ((n) qVar).p(this.f46967a.m());
            } else if (i10 == 3) {
                list = (List) ((n) qVar).p(this.f46967a.n());
            } else {
                throw new IllegalStateException("Unsupported callable kind with property proto".toString());
            }
        } else {
            throw new IllegalStateException(("Unknown message: " + qVar).toString());
        }
        if (list == null) {
            list = r.j();
        }
        ArrayList arrayList = new ArrayList(s.u(list, 10));
        for (b a10 : list) {
            arrayList.add(this.f46968b.a(a10, yVar.b()));
        }
        return arrayList;
    }

    @NotNull
    public List<c> k(@NotNull s sVar, @NotNull km.c cVar) {
        List<b> list = (List) sVar.p(this.f46967a.p());
        if (list == null) {
            list = r.j();
        }
        ArrayList arrayList = new ArrayList(s.u(list, 10));
        for (b a10 : list) {
            arrayList.add(this.f46968b.a(a10, cVar));
        }
        return arrayList;
    }

    /* renamed from: l */
    public g<?> a(@NotNull y yVar, @NotNull n nVar, @NotNull g0 g0Var) {
        return null;
    }

    /* renamed from: m */
    public g<?> e(@NotNull y yVar, @NotNull n nVar, @NotNull g0 g0Var) {
        b.C0762b.c cVar = (b.C0762b.c) e.a(nVar, this.f46967a.b());
        if (cVar == null) {
            return null;
        }
        return this.f46968b.f(g0Var, cVar, yVar.b());
    }
}
