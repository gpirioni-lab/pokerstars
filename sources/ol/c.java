package ol;

import java.lang.annotation.Annotation;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import ml.k;
import nm.b;
import nm.d;
import nm.e;
import nm.f;
import nm.h;
import nm.i;
import org.jetbrains.annotations.NotNull;

public final class c {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final c f44290a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final String f44291b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static final String f44292c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private static final String f44293d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private static final String f44294e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private static final b f44295f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private static final nm.c f44296g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private static final b f44297h;
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private static final b f44298i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private static final b f44299j;
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private static final HashMap<d, b> f44300k = new HashMap<>();
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private static final HashMap<d, b> f44301l = new HashMap<>();
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    private static final HashMap<d, nm.c> f44302m = new HashMap<>();
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    private static final HashMap<d, nm.c> f44303n = new HashMap<>();
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private static final HashMap<b, b> f44304o = new HashMap<>();
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    private static final HashMap<b, b> f44305p = new HashMap<>();
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    private static final List<a> f44306q;

    public static final class a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final b f44307a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final b f44308b;
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        private final b f44309c;

        public a(@NotNull b bVar, @NotNull b bVar2, @NotNull b bVar3) {
            this.f44307a = bVar;
            this.f44308b = bVar2;
            this.f44309c = bVar3;
        }

        @NotNull
        public final b a() {
            return this.f44307a;
        }

        @NotNull
        public final b b() {
            return this.f44308b;
        }

        @NotNull
        public final b c() {
            return this.f44309c;
        }

        @NotNull
        public final b d() {
            return this.f44307a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.a(this.f44307a, aVar.f44307a) && Intrinsics.a(this.f44308b, aVar.f44308b) && Intrinsics.a(this.f44309c, aVar.f44309c);
        }

        public int hashCode() {
            return (((this.f44307a.hashCode() * 31) + this.f44308b.hashCode()) * 31) + this.f44309c.hashCode();
        }

        @NotNull
        public String toString() {
            return "PlatformMutabilityMapping(javaClass=" + this.f44307a + ", kotlinReadOnly=" + this.f44308b + ", kotlinMutable=" + this.f44309c + ')';
        }
    }

    static {
        c cVar = new c();
        f44290a = cVar;
        StringBuilder sb2 = new StringBuilder();
        nl.b bVar = nl.b.Function;
        sb2.append(bVar.getPackageFqName().toString());
        sb2.append('.');
        sb2.append(bVar.getClassNamePrefix());
        f44291b = sb2.toString();
        StringBuilder sb3 = new StringBuilder();
        nl.b bVar2 = nl.b.KFunction;
        sb3.append(bVar2.getPackageFqName().toString());
        sb3.append('.');
        sb3.append(bVar2.getClassNamePrefix());
        f44292c = sb3.toString();
        StringBuilder sb4 = new StringBuilder();
        nl.b bVar3 = nl.b.SuspendFunction;
        sb4.append(bVar3.getPackageFqName().toString());
        sb4.append('.');
        sb4.append(bVar3.getClassNamePrefix());
        f44293d = sb4.toString();
        StringBuilder sb5 = new StringBuilder();
        nl.b bVar4 = nl.b.KSuspendFunction;
        sb5.append(bVar4.getPackageFqName().toString());
        sb5.append('.');
        sb5.append(bVar4.getClassNamePrefix());
        f44294e = sb5.toString();
        b m10 = b.m(new nm.c("kotlin.jvm.functions.FunctionN"));
        f44295f = m10;
        f44296g = m10.b();
        i iVar = i.f44081a;
        f44297h = iVar.k();
        f44298i = iVar.j();
        f44299j = cVar.g(Class.class);
        b m11 = b.m(k.a.U);
        b bVar5 = new b(m11.h(), e.g(k.a.f43930c0, m11.h()), false);
        b m12 = b.m(k.a.T);
        b bVar6 = new b(m12.h(), e.g(k.a.f43928b0, m12.h()), false);
        b m13 = b.m(k.a.V);
        b bVar7 = new b(m13.h(), e.g(k.a.f43932d0, m13.h()), false);
        b m14 = b.m(k.a.W);
        b bVar8 = new b(m14.h(), e.g(k.a.f43934e0, m14.h()), false);
        b m15 = b.m(k.a.Y);
        b bVar9 = new b(m15.h(), e.g(k.a.f43938g0, m15.h()), false);
        b m16 = b.m(k.a.X);
        b bVar10 = new b(m16.h(), e.g(k.a.f43936f0, m16.h()), false);
        nm.c cVar2 = k.a.Z;
        b m17 = b.m(cVar2);
        b bVar11 = new b(m17.h(), e.g(k.a.f43940h0, m17.h()), false);
        b d10 = b.m(cVar2).d(k.a.f43926a0.g());
        List<a> m18 = r.m(new a(cVar.g(Iterable.class), m11, bVar5), new a(cVar.g(Iterator.class), m12, bVar6), new a(cVar.g(Collection.class), m13, bVar7), new a(cVar.g(List.class), m14, bVar8), new a(cVar.g(Set.class), m15, bVar9), new a(cVar.g(ListIterator.class), m16, bVar10), new a(cVar.g(Map.class), m17, bVar11), new a(cVar.g(Map.Entry.class), d10, new b(d10.h(), e.g(k.a.f43942i0, d10.h()), false)));
        f44306q = m18;
        cVar.f(Object.class, k.a.f43927b);
        cVar.f(String.class, k.a.f43939h);
        cVar.f(CharSequence.class, k.a.f43937g);
        cVar.e(Throwable.class, k.a.f43965u);
        cVar.f(Cloneable.class, k.a.f43931d);
        cVar.f(Number.class, k.a.f43959r);
        cVar.e(Comparable.class, k.a.f43967v);
        cVar.f(Enum.class, k.a.f43961s);
        cVar.e(Annotation.class, k.a.G);
        for (a d11 : m18) {
            f44290a.d(d11);
        }
        for (um.e eVar : um.e.values()) {
            f44290a.a(b.m(eVar.getWrapperFqName()), b.m(k.c(eVar.getPrimitiveType())));
        }
        for (b next : ml.c.f43864a.a()) {
            f44290a.a(b.m(new nm.c("kotlin.jvm.internal." + next.j().c() + "CompanionObject")), next.d(h.f44066d));
        }
        for (int i10 = 0; i10 < 23; i10++) {
            c cVar3 = f44290a;
            cVar3.a(b.m(new nm.c("kotlin.jvm.functions.Function" + i10)), k.a(i10));
            cVar3.c(new nm.c(f44292c + i10), f44297h);
        }
        for (int i11 = 0; i11 < 22; i11++) {
            nl.b bVar12 = nl.b.KSuspendFunction;
            f44290a.c(new nm.c((bVar12.getPackageFqName().toString() + '.' + bVar12.getClassNamePrefix()) + i11), f44297h);
        }
        c cVar4 = f44290a;
        cVar4.c(k.a.f43929c.l(), cVar4.g(Void.class));
    }

    private c() {
    }

    private final void a(b bVar, b bVar2) {
        b(bVar, bVar2);
        c(bVar2.b(), bVar);
    }

    private final void b(b bVar, b bVar2) {
        f44300k.put(bVar.b().j(), bVar2);
    }

    private final void c(nm.c cVar, b bVar) {
        f44301l.put(cVar.j(), bVar);
    }

    private final void d(a aVar) {
        b a10 = aVar.a();
        b b10 = aVar.b();
        b c10 = aVar.c();
        a(a10, b10);
        c(c10.b(), a10);
        f44304o.put(c10, b10);
        f44305p.put(b10, c10);
        nm.c b11 = b10.b();
        nm.c b12 = c10.b();
        f44302m.put(c10.b().j(), b11);
        f44303n.put(b11.j(), b12);
    }

    private final void e(Class<?> cls, nm.c cVar) {
        a(g(cls), b.m(cVar));
    }

    private final void f(Class<?> cls, d dVar) {
        e(cls, dVar.l());
    }

    private final b g(Class<?> cls) {
        if (!cls.isPrimitive()) {
            boolean isArray = cls.isArray();
        }
        Class<?> declaringClass = cls.getDeclaringClass();
        if (declaringClass == null) {
            return b.m(new nm.c(cls.getCanonicalName()));
        }
        return g(declaringClass).d(f.m(cls.getSimpleName()));
    }

    private final boolean j(d dVar, String str) {
        boolean z10;
        Integer q10;
        String Y0 = s.Y0(dVar.b(), str, "");
        if (Y0.length() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10 || s.T0(Y0, '0', false, 2, (Object) null) || (q10 = q.q(Y0)) == null || q10.intValue() < 23) {
            return false;
        }
        return true;
    }

    @NotNull
    public final nm.c h() {
        return f44296g;
    }

    @NotNull
    public final List<a> i() {
        return f44306q;
    }

    public final boolean k(d dVar) {
        return f44302m.containsKey(dVar);
    }

    public final boolean l(d dVar) {
        return f44303n.containsKey(dVar);
    }

    public final b m(@NotNull nm.c cVar) {
        return f44300k.get(cVar.j());
    }

    public final b n(@NotNull d dVar) {
        if (j(dVar, f44291b)) {
            return f44295f;
        }
        if (j(dVar, f44293d)) {
            return f44295f;
        }
        if (j(dVar, f44292c)) {
            return f44297h;
        }
        if (j(dVar, f44294e)) {
            return f44297h;
        }
        return f44301l.get(dVar);
    }

    public final nm.c o(d dVar) {
        return f44302m.get(dVar);
    }

    public final nm.c p(d dVar) {
        return f44303n.get(dVar);
    }
}
