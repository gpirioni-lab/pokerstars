package kotlin.reflect.jvm.internal;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.e0;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.t;
import kotlin.reflect.jvm.internal.z;
import kotlin.reflect.l;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import pl.u;
import pl.u0;
import pl.y;
import tl.k;

public abstract class o implements h {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f43225a = new a((DefaultConstructorMarker) null);

    /* renamed from: b  reason: collision with root package name */
    private static final Class<?> f43226b = DefaultConstructorMarker.class;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final Regex f43227c = new Regex("<v#(\\d+)>");

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Regex a() {
            return o.f43227c;
        }
    }

    public abstract class b {

        /* renamed from: c  reason: collision with root package name */
        static final /* synthetic */ l<Object>[] f43228c = {n0.j(new e0(n0.b(b.class), "moduleData", "getModuleData()Lorg/jetbrains/kotlin/descriptors/runtime/components/RuntimeModuleData;"))};
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final z.a f43229a;

        static final class a extends t implements Function0<k> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ o f43231l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(o oVar) {
                super(0);
                this.f43231l = oVar;
            }

            /* renamed from: b */
            public final k invoke() {
                return y.a(this.f43231l.j());
            }
        }

        public b() {
            this.f43229a = z.d(new a(o.this));
        }

        @NotNull
        public final k a() {
            return (k) this.f43229a.b(this, f43228c[0]);
        }
    }

    protected enum c {
        DECLARED,
        INHERITED;

        public final boolean accept(@NotNull pl.b bVar) {
            return bVar.getKind().isReal() == (this == DECLARED);
        }
    }

    static final class d extends t implements Function1<y, CharSequence> {

        /* renamed from: l  reason: collision with root package name */
        public static final d f43232l = new d();

        d() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final CharSequence invoke(@NotNull y yVar) {
            return kotlin.reflect.jvm.internal.impl.renderer.c.f42802j.q(yVar) + " | " + c0.f42612a.g(yVar).a();
        }
    }

    static final class e extends t implements Function1<u0, CharSequence> {

        /* renamed from: l  reason: collision with root package name */
        public static final e f43233l = new e();

        e() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final CharSequence invoke(@NotNull u0 u0Var) {
            return kotlin.reflect.jvm.internal.impl.renderer.c.f42802j.q(u0Var) + " | " + c0.f42612a.f(u0Var).a();
        }
    }

    static final class f extends t implements Function2<u, u, Integer> {

        /* renamed from: l  reason: collision with root package name */
        public static final f f43234l = new f();

        f() {
            super(2);
        }

        @NotNull
        /* renamed from: a */
        public final Integer invoke(u uVar, u uVar2) {
            Integer d10 = pl.t.d(uVar, uVar2);
            return Integer.valueOf(d10 == null ? 0 : d10.intValue());
        }
    }

    public static final class g extends g {
        g(o oVar) {
            super(oVar);
        }

        @NotNull
        /* renamed from: r */
        public KCallableImpl<?> i(@NotNull pl.l lVar, @NotNull Unit unit) {
            throw new IllegalStateException("No constructors should appear here: " + lVar);
        }
    }

    private final List<Class<?>> E(String str) {
        int i10;
        ArrayList arrayList = new ArrayList();
        int i11 = 1;
        while (str.charAt(i11) != ')') {
            int i12 = i11;
            while (str.charAt(i12) == '[') {
                i12++;
            }
            char charAt = str.charAt(i12);
            if (s.V("VZCBSIFJD", charAt, false, 2, (Object) null)) {
                i10 = i12 + 1;
            } else if (charAt == 'L') {
                i10 = s.k0(str, ';', i11, false, 4, (Object) null) + 1;
            } else {
                throw new x("Unknown type prefix in the method signature: " + str);
            }
            arrayList.add(H(str, i11, i10));
            i11 = i10;
        }
        return arrayList;
    }

    private final Class<?> F(String str) {
        return H(str, s.k0(str, ')', 0, false, 6, (Object) null) + 1, str.length());
    }

    private final Method G(Class<?> cls, String str, Class<?>[] clsArr, Class<?> cls2, boolean z10) {
        Method G;
        if (z10) {
            clsArr[0] = cls;
        }
        Method J = J(cls, str, clsArr, cls2);
        if (J != null) {
            return J;
        }
        Class<? super Object> superclass = cls.getSuperclass();
        if (superclass != null && (G = G(superclass, str, clsArr, cls2, z10)) != null) {
            return G;
        }
        for (Class<?> cls3 : cls.getInterfaces()) {
            Method G2 = G(cls3, str, clsArr, cls2, z10);
            if (G2 != null) {
                return G2;
            }
            if (z10) {
                Class<?> a10 = tl.e.a(ul.d.e(cls3), cls3.getName() + "$DefaultImpls");
                if (a10 != null) {
                    clsArr[0] = cls3;
                    Method J2 = J(a10, str, clsArr, cls2);
                    if (J2 != null) {
                        return J2;
                    }
                } else {
                    continue;
                }
            }
        }
        return null;
    }

    private final Class<?> H(String str, int i10, int i11) {
        char charAt = str.charAt(i10);
        if (charAt == 'L') {
            return ul.d.e(j()).loadClass(r.K(str.substring(i10 + 1, i11 - 1), '/', '.', false, 4, (Object) null));
        }
        if (charAt == '[') {
            return g0.f(H(str, i10 + 1, i11));
        }
        if (charAt == 'V') {
            return Void.TYPE;
        }
        if (charAt == 'Z') {
            return Boolean.TYPE;
        }
        if (charAt == 'C') {
            return Character.TYPE;
        }
        if (charAt == 'B') {
            return Byte.TYPE;
        }
        if (charAt == 'S') {
            return Short.TYPE;
        }
        if (charAt == 'I') {
            return Integer.TYPE;
        }
        if (charAt == 'F') {
            return Float.TYPE;
        }
        if (charAt == 'J') {
            return Long.TYPE;
        }
        if (charAt == 'D') {
            return Double.TYPE;
        }
        throw new x("Unknown type prefix in the method signature: " + str);
    }

    private final Constructor<?> I(Class<?> cls, List<? extends Class<?>> list) {
        try {
            Class[] clsArr = (Class[]) list.toArray(new Class[0]);
            return cls.getDeclaredConstructor((Class[]) Arrays.copyOf(clsArr, clsArr.length));
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    private final Method J(Class<?> cls, String str, Class<?>[] clsArr, Class<?> cls2) {
        boolean z10;
        try {
            Method declaredMethod = cls.getDeclaredMethod(str, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
            if (Intrinsics.a(declaredMethod.getReturnType(), cls2)) {
                return declaredMethod;
            }
            for (Method method : cls.getDeclaredMethods()) {
                if (!Intrinsics.a(method.getName(), str) || !Intrinsics.a(method.getReturnType(), cls2) || !Arrays.equals(method.getParameterTypes(), clsArr)) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (z10) {
                    return method;
                }
            }
            return null;
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    private final void q(List<Class<?>> list, String str, boolean z10) {
        List<Class<?>> E = E(str);
        list.addAll(E);
        int size = ((E.size() + 32) - 1) / 32;
        for (int i10 = 0; i10 < size; i10++) {
            list.add(Integer.TYPE);
        }
        if (z10) {
            Class<?> cls = f43226b;
            list.remove(cls);
            list.add(cls);
            return;
        }
        list.add(Object.class);
    }

    /* access modifiers changed from: private */
    public static final int x(Function2 function2, Object obj, Object obj2) {
        return ((Number) function2.invoke(obj, obj2)).intValue();
    }

    public abstract u0 A(int i10);

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0045  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0014 A[SYNTHETIC] */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.Collection<kotlin.reflect.jvm.internal.KCallableImpl<?>> B(@org.jetbrains.annotations.NotNull kotlin.reflect.jvm.internal.impl.resolve.scopes.h r8, @org.jetbrains.annotations.NotNull kotlin.reflect.jvm.internal.o.c r9) {
        /*
            r7 = this;
            kotlin.reflect.jvm.internal.o$g r0 = new kotlin.reflect.jvm.internal.o$g
            r0.<init>(r7)
            r1 = 0
            r2 = 3
            java.util.Collection r8 = kotlin.reflect.jvm.internal.impl.resolve.scopes.k.a.a(r8, r1, r1, r2, r1)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r8 = r8.iterator()
        L_0x0014:
            boolean r3 = r8.hasNext()
            if (r3 == 0) goto L_0x0049
            java.lang.Object r3 = r8.next()
            pl.m r3 = (pl.m) r3
            boolean r4 = r3 instanceof pl.b
            if (r4 == 0) goto L_0x0042
            r4 = r3
            pl.b r4 = (pl.b) r4
            pl.u r5 = r4.getVisibility()
            pl.u r6 = pl.t.f45541h
            boolean r5 = kotlin.jvm.internal.Intrinsics.a(r5, r6)
            if (r5 != 0) goto L_0x0042
            boolean r4 = r9.accept(r4)
            if (r4 == 0) goto L_0x0042
            kotlin.Unit r4 = kotlin.Unit.f39065a
            java.lang.Object r3 = r3.M(r0, r4)
            kotlin.reflect.jvm.internal.KCallableImpl r3 = (kotlin.reflect.jvm.internal.KCallableImpl) r3
            goto L_0x0043
        L_0x0042:
            r3 = r1
        L_0x0043:
            if (r3 == 0) goto L_0x0014
            r2.add(r3)
            goto L_0x0014
        L_0x0049:
            java.util.List r8 = kotlin.collections.z.T0(r2)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.o.B(kotlin.reflect.jvm.internal.impl.resolve.scopes.h, kotlin.reflect.jvm.internal.o$c):java.util.Collection");
    }

    /* access modifiers changed from: protected */
    @NotNull
    public Class<?> C() {
        Class<?> f10 = ul.d.f(j());
        return f10 == null ? j() : f10;
    }

    @NotNull
    public abstract Collection<u0> D(@NotNull nm.f fVar);

    public final Constructor<?> r(@NotNull String str) {
        return I(j(), E(str));
    }

    public final Constructor<?> s(@NotNull String str) {
        Class<?> j10 = j();
        ArrayList arrayList = new ArrayList();
        q(arrayList, str, true);
        Unit unit = Unit.f39065a;
        return I(j10, arrayList);
    }

    public final Method t(@NotNull String str, @NotNull String str2, boolean z10) {
        if (Intrinsics.a(str, "<init>")) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (z10) {
            arrayList.add(j());
        }
        q(arrayList, str2, false);
        Class<?> C = C();
        return G(C, str + "$default", (Class[]) arrayList.toArray(new Class[0]), F(str2), z10);
    }

    @NotNull
    public final y u(@NotNull String str, @NotNull String str2) {
        Iterable iterable;
        String str3;
        if (Intrinsics.a(str, "<init>")) {
            iterable = z.T0(y());
        } else {
            iterable = z(nm.f.m(str));
        }
        Iterable iterable2 = iterable;
        ArrayList arrayList = new ArrayList();
        for (Object next : iterable2) {
            if (Intrinsics.a(c0.f42612a.g((y) next).a(), str2)) {
                arrayList.add(next);
            }
        }
        boolean z10 = true;
        if (arrayList.size() == 1) {
            return (y) z.H0(arrayList);
        }
        String r02 = z.r0(iterable2, "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, d.f43232l, 30, (Object) null);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Function '");
        sb2.append(str);
        sb2.append("' (JVM signature: ");
        sb2.append(str2);
        sb2.append(") not resolved in ");
        sb2.append(this);
        sb2.append(':');
        if (r02.length() != 0) {
            z10 = false;
        }
        if (z10) {
            str3 = " no members found";
        } else {
            str3 = 10 + r02;
        }
        sb2.append(str3);
        throw new x(sb2.toString());
    }

    public final Method v(@NotNull String str, @NotNull String str2) {
        Method G;
        if (Intrinsics.a(str, "<init>")) {
            return null;
        }
        Class[] clsArr = (Class[]) E(str2).toArray(new Class[0]);
        Class<?> F = F(str2);
        Method G2 = G(C(), str, clsArr, F, false);
        if (G2 != null) {
            return G2;
        }
        if (!C().isInterface() || (G = G(Object.class, str, clsArr, F, false)) == null) {
            return null;
        }
        return G;
    }

    @NotNull
    public final u0 w(@NotNull String str, @NotNull String str2) {
        String str3;
        String str4 = str;
        String str5 = str2;
        MatchResult f10 = f43227c.f(str5);
        boolean z10 = true;
        if (f10 != null) {
            String str6 = f10.a().a().b().get(1);
            u0 A = A(Integer.parseInt(str6));
            if (A != null) {
                return A;
            }
            throw new x("Local property #" + str6 + " not found in " + j());
        }
        Collection<u0> D = D(nm.f.m(str));
        ArrayList arrayList = new ArrayList();
        for (T next : D) {
            if (Intrinsics.a(c0.f42612a.f((u0) next).a(), str5)) {
                arrayList.add(next);
            }
        }
        if (arrayList.isEmpty()) {
            throw new x("Property '" + str4 + "' (JVM signature: " + str5 + ") not resolved in " + this);
        } else if (arrayList.size() == 1) {
            return (u0) z.H0(arrayList);
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object next2 : arrayList) {
                u visibility = ((u0) next2).getVisibility();
                Object obj = linkedHashMap.get(visibility);
                if (obj == null) {
                    obj = new ArrayList();
                    linkedHashMap.put(visibility, obj);
                }
                ((List) obj).add(next2);
            }
            List list = (List) z.s0(m0.h(linkedHashMap, new n(f.f43234l)).values());
            if (list.size() == 1) {
                return (u0) z.h0(list);
            }
            String r02 = z.r0(D(nm.f.m(str)), "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, e.f43233l, 30, (Object) null);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Property '");
            sb2.append(str4);
            sb2.append("' (JVM signature: ");
            sb2.append(str5);
            sb2.append(") not resolved in ");
            sb2.append(this);
            sb2.append(':');
            if (r02.length() != 0) {
                z10 = false;
            }
            if (z10) {
                str3 = " no members found";
            } else {
                str3 = 10 + r02;
            }
            sb2.append(str3);
            throw new x(sb2.toString());
        }
    }

    @NotNull
    public abstract Collection<pl.l> y();

    @NotNull
    public abstract Collection<y> z(@NotNull nm.f fVar);
}
