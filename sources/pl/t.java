package pl;

import com.google.firebase.messaging.Constants;
import gn.l;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.ServiceLoader;
import java.util.Set;
import kotlin.reflect.jvm.internal.impl.types.g0;
import kotlin.reflect.jvm.internal.impl.types.w;
import org.jetbrains.annotations.NotNull;
import pl.m1;
import rl.i0;

public class t {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final u f45534a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final u f45535b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final u f45536c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final u f45537d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public static final u f45538e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public static final u f45539f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public static final u f45540g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public static final u f45541h;
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public static final u f45542i;

    /* renamed from: j  reason: collision with root package name */
    public static final Set<u> f45543j;

    /* renamed from: k  reason: collision with root package name */
    private static final Map<u, Integer> f45544k;

    /* renamed from: l  reason: collision with root package name */
    public static final u f45545l;
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public static final wm.g f45546m = new a();

    /* renamed from: n  reason: collision with root package name */
    public static final wm.g f45547n = new b();
    @Deprecated

    /* renamed from: o  reason: collision with root package name */
    public static final wm.g f45548o = new c();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    public static final gn.l f45549p;
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    private static final Map<n1, u> f45550q = new HashMap();

    static class a implements wm.g {
        a() {
        }

        @NotNull
        public g0 getType() {
            throw new IllegalStateException("This method should not be called");
        }
    }

    static class b implements wm.g {
        b() {
        }

        @NotNull
        public g0 getType() {
            throw new IllegalStateException("This method should not be called");
        }
    }

    static class c implements wm.g {
        c() {
        }

        @NotNull
        public g0 getType() {
            throw new IllegalStateException("This method should not be called");
        }
    }

    static class d extends r {
        d(n1 n1Var) {
            super(n1Var);
        }

        private static /* synthetic */ void g(int i10) {
            Object[] objArr = new Object[3];
            if (i10 == 1) {
                objArr[0] = "what";
            } else if (i10 != 2) {
                objArr[0] = "descriptor";
            } else {
                objArr[0] = Constants.MessagePayloadKeys.FROM;
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$1";
            if (i10 == 1 || i10 == 2) {
                objArr[2] = "isVisible";
            } else {
                objArr[2] = "hasContainingSourceFile";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        private boolean h(@NotNull m mVar) {
            if (mVar == null) {
                g(0);
            }
            return pm.e.j(mVar) != b1.f45490a;
        }

        public boolean e(wm.g gVar, @NotNull q qVar, @NotNull m mVar, boolean z10) {
            m mVar2;
            if (qVar == null) {
                g(1);
            }
            if (mVar == null) {
                g(2);
            }
            if (pm.e.J(qVar) && h(mVar)) {
                return t.f(qVar, mVar);
            }
            if (qVar instanceof l) {
                i b10 = ((l) qVar).b();
                if (z10 && pm.e.G(b10) && pm.e.J(b10) && (mVar instanceof l) && pm.e.J(mVar.b()) && t.f(qVar, mVar)) {
                    return true;
                }
            }
            m mVar3 = qVar;
            while (mVar3 != null) {
                m b11 = mVar3.b();
                if ((b11 instanceof e) && !pm.e.x(b11)) {
                    mVar2 = b11;
                    break;
                }
                boolean z11 = b11 instanceof l0;
                mVar3 = b11;
                if (z11) {
                    mVar2 = b11;
                    break;
                }
            }
            mVar2 = mVar3;
            if (mVar2 == null) {
                return false;
            }
            while (mVar != null) {
                if (mVar2 == mVar) {
                    return true;
                }
                if (!(mVar instanceof l0)) {
                    mVar = mVar.b();
                } else if (!(mVar2 instanceof l0) || !((l0) mVar2).f().equals(((l0) mVar).f()) || !pm.e.b(mVar, mVar2)) {
                    return false;
                } else {
                    return true;
                }
            }
            return false;
        }
    }

    static class e extends r {
        e(n1 n1Var) {
            super(n1Var);
        }

        private static /* synthetic */ void g(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = Constants.MessagePayloadKeys.FROM;
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$2";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        public boolean e(wm.g gVar, @NotNull q qVar, @NotNull m mVar, boolean z10) {
            m q10;
            if (qVar == null) {
                g(0);
            }
            if (mVar == null) {
                g(1);
            }
            if (t.f45534a.e(gVar, qVar, mVar, z10)) {
                if (gVar == t.f45547n) {
                    return true;
                }
                if (!(gVar == t.f45546m || (q10 = pm.e.q(qVar, e.class)) == null || !(gVar instanceof wm.i))) {
                    return ((wm.i) gVar).r().a().equals(q10.a());
                }
            }
            return false;
        }
    }

    static class f extends r {
        f(n1 n1Var) {
            super(n1Var);
        }

        private static /* synthetic */ void g(int i10) {
            Object[] objArr = new Object[3];
            if (i10 == 1) {
                objArr[0] = Constants.MessagePayloadKeys.FROM;
            } else if (i10 == 2) {
                objArr[0] = "whatDeclaration";
            } else if (i10 != 3) {
                objArr[0] = "what";
            } else {
                objArr[0] = "fromClass";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$3";
            if (i10 == 2 || i10 == 3) {
                objArr[2] = "doesReceiverFitForProtectedVisibility";
            } else {
                objArr[2] = "isVisible";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        private boolean h(wm.g gVar, @NotNull q qVar, @NotNull e eVar) {
            g0 g0Var;
            if (qVar == null) {
                g(2);
            }
            if (eVar == null) {
                g(3);
            }
            if (gVar == t.f45548o) {
                return false;
            }
            if (!(qVar instanceof b) || (qVar instanceof l) || gVar == t.f45547n) {
                return true;
            }
            if (gVar == t.f45546m || gVar == null) {
                return false;
            }
            if (gVar instanceof wm.h) {
                g0Var = ((wm.h) gVar).b();
            } else {
                g0Var = gVar.getType();
            }
            if (pm.e.I(g0Var, eVar) || w.a(g0Var)) {
                return true;
            }
            return false;
        }

        public boolean e(wm.g gVar, @NotNull q qVar, @NotNull m mVar, boolean z10) {
            e eVar;
            Class<e> cls = e.class;
            if (qVar == null) {
                g(0);
            }
            if (mVar == null) {
                g(1);
            }
            e eVar2 = (e) pm.e.q(qVar, cls);
            e eVar3 = (e) pm.e.r(mVar, cls, false);
            if (eVar3 == null) {
                return false;
            }
            if (eVar2 != null && pm.e.x(eVar2) && (eVar = (e) pm.e.q(eVar2, cls)) != null && pm.e.H(eVar3, eVar)) {
                return true;
            }
            q M = pm.e.M(qVar);
            e eVar4 = (e) pm.e.q(M, cls);
            if (eVar4 == null) {
                return false;
            }
            if (!pm.e.H(eVar3, eVar4) || !h(gVar, M, eVar3)) {
                return e(gVar, qVar, eVar3.b(), z10);
            }
            return true;
        }
    }

    static class g extends r {
        g(n1 n1Var) {
            super(n1Var);
        }

        private static /* synthetic */ void g(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = Constants.MessagePayloadKeys.FROM;
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$4";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        public boolean e(wm.g gVar, @NotNull q qVar, @NotNull m mVar, boolean z10) {
            if (qVar == null) {
                g(0);
            }
            if (mVar == null) {
                g(1);
            }
            if (!pm.e.g(mVar).Q(pm.e.g(qVar))) {
                return false;
            }
            return t.f45549p.a(qVar, mVar);
        }
    }

    static class h extends r {
        h(n1 n1Var) {
            super(n1Var);
        }

        private static /* synthetic */ void g(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = Constants.MessagePayloadKeys.FROM;
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$5";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        public boolean e(wm.g gVar, @NotNull q qVar, @NotNull m mVar, boolean z10) {
            if (qVar == null) {
                g(0);
            }
            if (mVar == null) {
                g(1);
            }
            return true;
        }
    }

    static class i extends r {
        i(n1 n1Var) {
            super(n1Var);
        }

        private static /* synthetic */ void g(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = Constants.MessagePayloadKeys.FROM;
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$6";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        public boolean e(wm.g gVar, @NotNull q qVar, @NotNull m mVar, boolean z10) {
            if (qVar == null) {
                g(0);
            }
            if (mVar == null) {
                g(1);
            }
            throw new IllegalStateException("This method shouldn't be invoked for LOCAL visibility");
        }
    }

    static class j extends r {
        j(n1 n1Var) {
            super(n1Var);
        }

        private static /* synthetic */ void g(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = Constants.MessagePayloadKeys.FROM;
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$7";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        public boolean e(wm.g gVar, @NotNull q qVar, @NotNull m mVar, boolean z10) {
            if (qVar == null) {
                g(0);
            }
            if (mVar == null) {
                g(1);
            }
            throw new IllegalStateException("Visibility is unknown yet");
        }
    }

    static class k extends r {
        k(n1 n1Var) {
            super(n1Var);
        }

        private static /* synthetic */ void g(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = Constants.MessagePayloadKeys.FROM;
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$8";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        public boolean e(wm.g gVar, @NotNull q qVar, @NotNull m mVar, boolean z10) {
            if (qVar == null) {
                g(0);
            }
            if (mVar == null) {
                g(1);
            }
            return false;
        }
    }

    static class l extends r {
        l(n1 n1Var) {
            super(n1Var);
        }

        private static /* synthetic */ void g(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = Constants.MessagePayloadKeys.FROM;
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$9";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        public boolean e(wm.g gVar, @NotNull q qVar, @NotNull m mVar, boolean z10) {
            if (qVar == null) {
                g(0);
            }
            if (mVar == null) {
                g(1);
            }
            return false;
        }
    }

    static {
        gn.l lVar;
        Class<gn.l> cls = gn.l.class;
        d dVar = new d(m1.e.f45520c);
        f45534a = dVar;
        e eVar = new e(m1.f.f45521c);
        f45535b = eVar;
        f fVar = new f(m1.g.f45522c);
        f45536c = fVar;
        g gVar = new g(m1.b.f45517c);
        f45537d = gVar;
        h hVar = new h(m1.h.f45523c);
        f45538e = hVar;
        i iVar = new i(m1.d.f45519c);
        f45539f = iVar;
        j jVar = new j(m1.a.f45516c);
        f45540g = jVar;
        k kVar = new k(m1.c.f45518c);
        f45541h = kVar;
        l lVar2 = new l(m1.i.f45524c);
        f45542i = lVar2;
        f45543j = Collections.unmodifiableSet(t0.i(dVar, eVar, gVar, iVar));
        HashMap e10 = jn.a.e(4);
        e10.put(eVar, 0);
        e10.put(dVar, 0);
        e10.put(gVar, 1);
        e10.put(fVar, 1);
        e10.put(hVar, 2);
        f45544k = Collections.unmodifiableMap(e10);
        f45545l = hVar;
        Iterator<S> it = ServiceLoader.load(cls, cls.getClassLoader()).iterator();
        if (it.hasNext()) {
            lVar = (gn.l) it.next();
        } else {
            lVar = l.a.f41744a;
        }
        f45549p = lVar;
        i(dVar);
        i(eVar);
        i(fVar);
        i(gVar);
        i(hVar);
        i(iVar);
        i(jVar);
        i(kVar);
        i(lVar2);
    }

    private static /* synthetic */ void a(int i10) {
        String str = i10 != 16 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[(i10 != 16 ? 3 : 2)];
        if (!(i10 == 1 || i10 == 3 || i10 == 5 || i10 == 7)) {
            switch (i10) {
                case 9:
                    break;
                case 10:
                case 12:
                    objArr[0] = "first";
                    break;
                case 11:
                case 13:
                    objArr[0] = "second";
                    break;
                case 14:
                case 15:
                    objArr[0] = "visibility";
                    break;
                case 16:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities";
                    break;
                default:
                    objArr[0] = "what";
                    break;
            }
        }
        objArr[0] = Constants.MessagePayloadKeys.FROM;
        if (i10 != 16) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities";
        } else {
            objArr[1] = "toDescriptorVisibility";
        }
        switch (i10) {
            case 2:
            case 3:
                objArr[2] = "isVisibleIgnoringReceiver";
                break;
            case 4:
            case 5:
                objArr[2] = "isVisibleWithAnyReceiver";
                break;
            case 6:
            case 7:
                objArr[2] = "inSameFile";
                break;
            case 8:
            case 9:
                objArr[2] = "findInvisibleMember";
                break;
            case 10:
            case 11:
                objArr[2] = "compareLocal";
                break;
            case 12:
            case 13:
                objArr[2] = "compare";
                break;
            case 14:
                objArr[2] = "isPrivate";
                break;
            case 15:
                objArr[2] = "toDescriptorVisibility";
                break;
            case 16:
                break;
            default:
                objArr[2] = "isVisible";
                break;
        }
        String format = String.format(str, objArr);
        throw (i10 != 16 ? new IllegalArgumentException(format) : new IllegalStateException(format));
    }

    public static Integer d(@NotNull u uVar, @NotNull u uVar2) {
        if (uVar == null) {
            a(12);
        }
        if (uVar2 == null) {
            a(13);
        }
        Integer a10 = uVar.a(uVar2);
        if (a10 != null) {
            return a10;
        }
        Integer a11 = uVar2.a(uVar);
        if (a11 != null) {
            return Integer.valueOf(-a11.intValue());
        }
        return null;
    }

    public static q e(wm.g gVar, @NotNull q qVar, @NotNull m mVar, boolean z10) {
        q e10;
        if (qVar == null) {
            a(8);
        }
        if (mVar == null) {
            a(9);
        }
        q qVar2 = (q) qVar.a();
        while (qVar2 != null && qVar2.getVisibility() != f45539f) {
            if (!qVar2.getVisibility().e(gVar, qVar2, mVar, z10)) {
                return qVar2;
            }
            qVar2 = (q) pm.e.q(qVar2, q.class);
        }
        if (!(qVar instanceof i0) || (e10 = e(gVar, ((i0) qVar).P(), mVar, z10)) == null) {
            return null;
        }
        return e10;
    }

    public static boolean f(@NotNull m mVar, @NotNull m mVar2) {
        if (mVar == null) {
            a(6);
        }
        if (mVar2 == null) {
            a(7);
        }
        b1 j10 = pm.e.j(mVar2);
        if (j10 != b1.f45490a) {
            return j10.equals(pm.e.j(mVar));
        }
        return false;
    }

    public static boolean g(@NotNull u uVar) {
        if (uVar == null) {
            a(14);
        }
        return uVar == f45534a || uVar == f45535b;
    }

    public static boolean h(@NotNull q qVar, @NotNull m mVar, boolean z10) {
        if (qVar == null) {
            a(2);
        }
        if (mVar == null) {
            a(3);
        }
        return e(f45547n, qVar, mVar, z10) == null;
    }

    private static void i(u uVar) {
        f45550q.put(uVar.b(), uVar);
    }

    @NotNull
    public static u j(@NotNull n1 n1Var) {
        if (n1Var == null) {
            a(15);
        }
        u uVar = f45550q.get(n1Var);
        if (uVar != null) {
            return uVar;
        }
        throw new IllegalArgumentException("Inapplicable visibility: " + n1Var);
    }
}
