package xl;

import fm.f;
import fm.h;
import fm.i;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.n;
import ml.k;
import nm.c;
import org.jetbrains.annotations.NotNull;

public abstract class a<TAnnotation> {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static final C0875a f46747c = new C0875a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private static final Map<String, b> f46748d;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final x f46749a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final ConcurrentHashMap<Object, TAnnotation> f46750b = new ConcurrentHashMap<>();

    /* renamed from: xl.a$a  reason: collision with other inner class name */
    private static final class C0875a {
        private C0875a() {
        }

        public /* synthetic */ C0875a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static final class b extends t implements Function1<TAnnotation, Boolean> {

        /* renamed from: l  reason: collision with root package name */
        public static final b f46751l = new b();

        b() {
            super(1);
        }

        @NotNull
        public final Boolean invoke(@NotNull TAnnotation tannotation) {
            return Boolean.FALSE;
        }
    }

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (b bVar : b.values()) {
            String javaTarget = bVar.getJavaTarget();
            if (linkedHashMap.get(javaTarget) == null) {
                linkedHashMap.put(javaTarget, bVar);
            }
        }
        f46748d = linkedHashMap;
    }

    public a(@NotNull x xVar) {
        this.f46749a = xVar;
    }

    private final Set<b> a(Set<? extends b> set) {
        if (set.contains(b.TYPE_USE)) {
            return u0.l(u0.k(m.E0(b.values()), b.TYPE_PARAMETER_BOUNDS), set);
        }
        return set;
    }

    private final r d(TAnnotation tannotation) {
        i g10;
        r r10 = r(tannotation);
        if (r10 != null) {
            return r10;
        }
        Pair t10 = t(tannotation);
        if (t10 == null) {
            return null;
        }
        Object a10 = t10.a();
        Set set = (Set) t10.b();
        g0 q10 = q(tannotation);
        if (q10 == null) {
            q10 = p(a10);
        }
        if (!q10.isIgnore() && (g10 = g(a10, b.f46751l)) != null) {
            return new r(i.b(g10, (h) null, q10.isWarning(), 1, (Object) null), set, false, 4, (DefaultConstructorMarker) null);
        }
        return null;
    }

    private final i g(TAnnotation tannotation, Function1<? super TAnnotation, Boolean> function1) {
        i n10;
        i n11 = n(tannotation, function1.invoke(tannotation).booleanValue());
        if (n11 != null) {
            return n11;
        }
        Object s10 = s(tannotation);
        if (s10 == null) {
            return null;
        }
        g0 p10 = p(tannotation);
        if (!p10.isIgnore() && (n10 = n(s10, function1.invoke(s10).booleanValue())) != null) {
            return i.b(n10, (h) null, p10.isWarning(), 1, (Object) null);
        }
        return null;
    }

    private final TAnnotation h(TAnnotation tannotation, c cVar) {
        for (TAnnotation next : k(tannotation)) {
            if (Intrinsics.a(i(next), cVar)) {
                return next;
            }
        }
        return null;
    }

    private final boolean l(TAnnotation tannotation, c cVar) {
        Iterable<Object> k10 = k(tannotation);
        if ((k10 instanceof Collection) && ((Collection) k10).isEmpty()) {
            return false;
        }
        for (Object i10 : k10) {
            if (Intrinsics.a(i(i10), cVar)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0091, code lost:
        if (r7.equals("ALWAYS") != false) goto L_0x00b6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x00a6, code lost:
        if (r7.equals("NEVER") == false) goto L_0x00b5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00af, code lost:
        if (r7.equals("MAYBE") == false) goto L_0x00b5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x00b2, code lost:
        r7 = fm.h.NULLABLE;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x00b5, code lost:
        return null;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final fm.i n(TAnnotation r7, boolean r8) {
        /*
            r6 = this;
            nm.c r0 = r6.i(r7)
            r1 = 0
            if (r0 != 0) goto L_0x0008
            return r1
        L_0x0008:
            xl.x r2 = r6.f46749a
            kotlin.jvm.functions.Function1 r2 = r2.c()
            java.lang.Object r2 = r2.invoke(r0)
            xl.g0 r2 = (xl.g0) r2
            boolean r3 = r2.isIgnore()
            if (r3 == 0) goto L_0x001b
            return r1
        L_0x001b:
            java.util.List r3 = xl.c0.o()
            boolean r3 = r3.contains(r0)
            r4 = 0
            r5 = 1
            if (r3 == 0) goto L_0x002b
            fm.h r7 = fm.h.NULLABLE
            goto L_0x00ec
        L_0x002b:
            java.util.List r3 = xl.c0.n()
            boolean r3 = r3.contains(r0)
            if (r3 == 0) goto L_0x0039
            fm.h r7 = fm.h.NOT_NULL
            goto L_0x00ec
        L_0x0039:
            nm.c r3 = xl.c0.j()
            boolean r3 = kotlin.jvm.internal.Intrinsics.a(r0, r3)
            if (r3 == 0) goto L_0x0045
            r3 = 1
            goto L_0x004d
        L_0x0045:
            nm.c r3 = xl.c0.g()
            boolean r3 = kotlin.jvm.internal.Intrinsics.a(r0, r3)
        L_0x004d:
            if (r3 == 0) goto L_0x0053
            fm.h r7 = fm.h.NULLABLE
            goto L_0x00ec
        L_0x0053:
            nm.c r3 = xl.c0.k()
            boolean r3 = kotlin.jvm.internal.Intrinsics.a(r0, r3)
            if (r3 == 0) goto L_0x005f
            r3 = 1
            goto L_0x0067
        L_0x005f:
            nm.c r3 = xl.c0.h()
            boolean r3 = kotlin.jvm.internal.Intrinsics.a(r0, r3)
        L_0x0067:
            if (r3 == 0) goto L_0x006d
            fm.h r7 = fm.h.FORCE_FLEXIBILITY
            goto L_0x00ec
        L_0x006d:
            nm.c r3 = xl.c0.f()
            boolean r3 = kotlin.jvm.internal.Intrinsics.a(r0, r3)
            if (r3 == 0) goto L_0x00b9
            java.lang.Iterable r7 = r6.b(r7, r4)
            java.lang.Object r7 = kotlin.collections.z.i0(r7)
            java.lang.String r7 = (java.lang.String) r7
            if (r7 == 0) goto L_0x00b6
            int r0 = r7.hashCode()
            switch(r0) {
                case 73135176: goto L_0x00a9;
                case 74175084: goto L_0x00a0;
                case 433141802: goto L_0x0094;
                case 1933739535: goto L_0x008b;
                default: goto L_0x008a;
            }
        L_0x008a:
            goto L_0x00b5
        L_0x008b:
            java.lang.String r0 = "ALWAYS"
            boolean r7 = r7.equals(r0)
            if (r7 == 0) goto L_0x00b5
            goto L_0x00b6
        L_0x0094:
            java.lang.String r0 = "UNKNOWN"
            boolean r7 = r7.equals(r0)
            if (r7 != 0) goto L_0x009d
            goto L_0x00b5
        L_0x009d:
            fm.h r7 = fm.h.FORCE_FLEXIBILITY
            goto L_0x00ec
        L_0x00a0:
            java.lang.String r0 = "NEVER"
            boolean r7 = r7.equals(r0)
            if (r7 != 0) goto L_0x00b2
            goto L_0x00b5
        L_0x00a9:
            java.lang.String r0 = "MAYBE"
            boolean r7 = r7.equals(r0)
            if (r7 != 0) goto L_0x00b2
            goto L_0x00b5
        L_0x00b2:
            fm.h r7 = fm.h.NULLABLE
            goto L_0x00ec
        L_0x00b5:
            return r1
        L_0x00b6:
            fm.h r7 = fm.h.NOT_NULL
            goto L_0x00ec
        L_0x00b9:
            nm.c r7 = xl.c0.d()
            boolean r7 = kotlin.jvm.internal.Intrinsics.a(r0, r7)
            if (r7 == 0) goto L_0x00c6
            fm.h r7 = fm.h.NULLABLE
            goto L_0x00ec
        L_0x00c6:
            nm.c r7 = xl.c0.c()
            boolean r7 = kotlin.jvm.internal.Intrinsics.a(r0, r7)
            if (r7 == 0) goto L_0x00d3
            fm.h r7 = fm.h.NOT_NULL
            goto L_0x00ec
        L_0x00d3:
            nm.c r7 = xl.c0.a()
            boolean r7 = kotlin.jvm.internal.Intrinsics.a(r0, r7)
            if (r7 == 0) goto L_0x00e0
            fm.h r7 = fm.h.NOT_NULL
            goto L_0x00ec
        L_0x00e0:
            nm.c r7 = xl.c0.b()
            boolean r7 = kotlin.jvm.internal.Intrinsics.a(r0, r7)
            if (r7 == 0) goto L_0x00fb
            fm.h r7 = fm.h.NULLABLE
        L_0x00ec:
            fm.i r0 = new fm.i
            boolean r1 = r2.isWarning()
            if (r1 != 0) goto L_0x00f6
            if (r8 == 0) goto L_0x00f7
        L_0x00f6:
            r4 = 1
        L_0x00f7:
            r0.<init>(r7, r4)
            return r0
        L_0x00fb:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: xl.a.n(java.lang.Object, boolean):fm.i");
    }

    private final g0 o(TAnnotation tannotation) {
        c i10 = i(tannotation);
        if (i10 == null || !c.c().containsKey(i10)) {
            return p(tannotation);
        }
        return this.f46749a.c().invoke(i10);
    }

    private final g0 p(TAnnotation tannotation) {
        g0 q10 = q(tannotation);
        return q10 != null ? q10 : this.f46749a.d().a();
    }

    private final g0 q(TAnnotation tannotation) {
        Iterable<String> b10;
        String str;
        g0 g0Var = this.f46749a.d().c().get(i(tannotation));
        if (g0Var != null) {
            return g0Var;
        }
        Object h10 = h(tannotation, c.d());
        if (h10 == null || (b10 = b(h10, false)) == null || (str = (String) z.i0(b10)) == null) {
            return null;
        }
        g0 b11 = this.f46749a.d().b();
        if (b11 != null) {
            return b11;
        }
        int hashCode = str.hashCode();
        if (hashCode != -2137067054) {
            if (hashCode != -1838656823) {
                if (hashCode == 2656902 && str.equals("WARN")) {
                    return g0.WARN;
                }
                return null;
            } else if (!str.equals("STRICT")) {
                return null;
            } else {
                return g0.STRICT;
            }
        } else if (!str.equals("IGNORE")) {
            return null;
        } else {
            return g0.IGNORE;
        }
    }

    private final r r(TAnnotation tannotation) {
        r rVar;
        boolean z10;
        if (this.f46749a.b() || (rVar = c.a().get(i(tannotation))) == null) {
            return null;
        }
        g0 o10 = o(tannotation);
        if (o10 != g0.IGNORE) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            o10 = null;
        }
        if (o10 == null) {
            return null;
        }
        return r.b(rVar, i.b(rVar.d(), (h) null, o10.isWarning(), 1, (Object) null), (Collection) null, false, 6, (Object) null);
    }

    private final Pair<TAnnotation, Set<b>> t(TAnnotation tannotation) {
        Object h10;
        Object obj;
        boolean z10;
        if (this.f46749a.d().d() || (h10 = h(tannotation, c.e())) == null) {
            return null;
        }
        Iterator it = k(tannotation).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (s(obj) != null) {
                z10 = true;
                continue;
            } else {
                z10 = false;
                continue;
            }
            if (z10) {
                break;
            }
        }
        if (obj == null) {
            return null;
        }
        Iterable<String> b10 = b(h10, true);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (String str : b10) {
            b bVar = f46748d.get(str);
            if (bVar != null) {
                linkedHashSet.add(bVar);
            }
        }
        return new Pair<>(obj, a(linkedHashSet));
    }

    /* access modifiers changed from: protected */
    @NotNull
    public abstract Iterable<String> b(@NotNull TAnnotation tannotation, boolean z10);

    public final y c(y yVar, @NotNull Iterable<? extends TAnnotation> iterable) {
        EnumMap enumMap;
        EnumMap<b, r> b10;
        if (this.f46749a.b()) {
            return yVar;
        }
        ArrayList<r> arrayList = new ArrayList<>();
        for (Object d10 : iterable) {
            r d11 = d(d10);
            if (d11 != null) {
                arrayList.add(d11);
            }
        }
        if (arrayList.isEmpty()) {
            return yVar;
        }
        if (yVar == null || (b10 = yVar.b()) == null) {
            enumMap = new EnumMap(b.class);
        } else {
            enumMap = new EnumMap(b10);
        }
        boolean z10 = false;
        for (r rVar : arrayList) {
            for (b put : rVar.e()) {
                enumMap.put(put, rVar);
                z10 = true;
            }
        }
        if (!z10) {
            return yVar;
        }
        return new y(enumMap);
    }

    public final f e(@NotNull Iterable<? extends TAnnotation> iterable) {
        f fVar;
        f fVar2 = null;
        for (Object i10 : iterable) {
            c i11 = i(i10);
            if (c0.p().contains(i11)) {
                fVar = f.READ_ONLY;
            } else if (c0.m().contains(i11)) {
                fVar = f.MUTABLE;
            } else {
                continue;
            }
            if (fVar2 != null && fVar2 != fVar) {
                return null;
            }
            fVar2 = fVar;
        }
        return fVar2;
    }

    public final i f(@NotNull Iterable<? extends TAnnotation> iterable, @NotNull Function1<? super TAnnotation, Boolean> function1) {
        i iVar = null;
        for (Object g10 : iterable) {
            i g11 = g(g10, function1);
            if (iVar != null) {
                if (g11 != null && !Intrinsics.a(g11, iVar)) {
                    if (!g11.d() || iVar.d()) {
                        if (g11.d() || !iVar.d()) {
                            return null;
                        }
                    }
                }
            }
            iVar = g11;
        }
        return iVar;
    }

    /* access modifiers changed from: protected */
    public abstract c i(@NotNull TAnnotation tannotation);

    /* access modifiers changed from: protected */
    @NotNull
    public abstract Object j(@NotNull TAnnotation tannotation);

    /* access modifiers changed from: protected */
    @NotNull
    public abstract Iterable<TAnnotation> k(@NotNull TAnnotation tannotation);

    public final boolean m(@NotNull TAnnotation tannotation) {
        Object h10 = h(tannotation, k.a.H);
        if (h10 == null) {
            return false;
        }
        Iterable<String> b10 = b(h10, false);
        if ((b10 instanceof Collection) && ((Collection) b10).isEmpty()) {
            return false;
        }
        for (String a10 : b10) {
            if (Intrinsics.a(a10, n.TYPE.name())) {
                return true;
            }
        }
        return false;
    }

    public final TAnnotation s(@NotNull TAnnotation tannotation) {
        TAnnotation tannotation2;
        if (this.f46749a.d().d()) {
            return null;
        }
        if (z.X(c.b(), i(tannotation)) || l(tannotation, c.f())) {
            return tannotation;
        }
        if (!l(tannotation, c.g())) {
            return null;
        }
        ConcurrentHashMap<Object, TAnnotation> concurrentHashMap = this.f46750b;
        Object j10 = j(tannotation);
        TAnnotation tannotation3 = concurrentHashMap.get(j10);
        if (tannotation3 != null) {
            return tannotation3;
        }
        Iterator it = k(tannotation).iterator();
        while (true) {
            if (!it.hasNext()) {
                tannotation2 = null;
                break;
            }
            tannotation2 = s(it.next());
            if (tannotation2 != null) {
                break;
            }
        }
        if (tannotation2 == null) {
            return null;
        }
        TAnnotation putIfAbsent = concurrentHashMap.putIfAbsent(j10, tannotation2);
        if (putIfAbsent == null) {
            return tannotation2;
        }
        return putIfAbsent;
    }
}
