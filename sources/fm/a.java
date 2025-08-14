package fm;

import dn.g;
import dn.i;
import dn.j;
import dn.m;
import dn.n;
import dn.o;
import dn.p;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;
import xl.y;

public abstract class a<TAnnotation> {

    /* renamed from: fm.a$a  reason: collision with other inner class name */
    private static final class C0744a {

        /* renamed from: a  reason: collision with root package name */
        private final i f41505a;

        /* renamed from: b  reason: collision with root package name */
        private final y f41506b;

        /* renamed from: c  reason: collision with root package name */
        private final o f41507c;

        public C0744a(i iVar, y yVar, o oVar) {
            this.f41505a = iVar;
            this.f41506b = yVar;
            this.f41507c = oVar;
        }

        public final y a() {
            return this.f41506b;
        }

        public final i b() {
            return this.f41505a;
        }

        public final o c() {
            return this.f41507c;
        }
    }

    static final class b extends t implements Function1<Integer, e> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ q f41508l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ e[] f41509m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(q qVar, e[] eVarArr) {
            super(1);
            this.f41508l = qVar;
            this.f41509m = eVarArr;
        }

        @NotNull
        public final e b(int i10) {
            Map<Integer, e> a10;
            e eVar;
            q qVar = this.f41508l;
            if (qVar != null && (a10 = qVar.a()) != null && (eVar = a10.get(Integer.valueOf(i10))) != null) {
                return eVar;
            }
            e[] eVarArr = this.f41509m;
            return (i10 < 0 || i10 > m.K(eVarArr)) ? e.f41522e.a() : eVarArr[i10];
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return b(((Number) obj).intValue());
        }
    }

    static final class c extends t implements Function1<TAnnotation, Boolean> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ a<TAnnotation> f41510l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ C0744a f41511m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(a<TAnnotation> aVar, C0744a aVar2) {
            super(1);
            this.f41510l = aVar;
            this.f41511m = aVar2;
        }

        @NotNull
        public final Boolean invoke(@NotNull TAnnotation tannotation) {
            return Boolean.valueOf(this.f41510l.h(tannotation, this.f41511m.b()));
        }
    }

    static final class d extends t implements Function1<C0744a, Iterable<? extends C0744a>> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ a<TAnnotation> f41512l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ p f41513m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(a<TAnnotation> aVar, p pVar) {
            super(1);
            this.f41512l = aVar;
            this.f41513m = pVar;
        }

        /* renamed from: a */
        public final Iterable<C0744a> invoke(@NotNull C0744a aVar) {
            n Z;
            List<o> m10;
            C0744a aVar2;
            j jVar;
            g s02;
            if (this.f41512l.u()) {
                i b10 = aVar.b();
                if (b10 == null || (s02 = this.f41513m.s0(b10)) == null) {
                    jVar = null;
                } else {
                    jVar = this.f41513m.C(s02);
                }
                if (jVar != null) {
                    return null;
                }
            }
            i b11 = aVar.b();
            if (b11 == null || (Z = this.f41513m.Z(b11)) == null || (m10 = this.f41513m.m(Z)) == null) {
                return null;
            }
            List<m> r02 = this.f41513m.r0(aVar.b());
            p pVar = this.f41513m;
            a<TAnnotation> aVar3 = this.f41512l;
            Iterator<T> it = m10.iterator();
            Iterator<T> it2 = r02.iterator();
            ArrayList arrayList = new ArrayList(Math.min(s.u(m10, 10), s.u(r02, 10)));
            while (it.hasNext() && it2.hasNext()) {
                T next = it.next();
                m mVar = (m) it2.next();
                o oVar = (o) next;
                if (pVar.I(mVar)) {
                    aVar2 = new C0744a((i) null, aVar.a(), oVar);
                } else {
                    i O = pVar.O(mVar);
                    aVar2 = new C0744a(O, aVar3.c(O, aVar.a()), oVar);
                }
                arrayList.add(aVar2);
            }
            return arrayList;
        }
    }

    private final i B(i iVar, i iVar2) {
        if (iVar == null) {
            return iVar2;
        }
        if (iVar2 == null) {
            return iVar;
        }
        if (iVar.d() && !iVar2.d()) {
            return iVar2;
        }
        if (!iVar.d() && iVar2.d()) {
            return iVar;
        }
        if (iVar.c().compareTo(iVar2.c()) >= 0 && iVar.c().compareTo(iVar2.c()) > 0) {
            return iVar;
        }
        return iVar2;
    }

    private final List<C0744a> C(i iVar) {
        return f(new C0744a(iVar, c(iVar, n()), (o) null), new d(this, v()));
    }

    /* access modifiers changed from: private */
    public final y c(i iVar, y yVar) {
        return i().c(yVar, j(iVar));
    }

    private final e d(i iVar) {
        h hVar;
        boolean z10;
        h t10 = t(iVar);
        f fVar = null;
        if (t10 == null) {
            i q10 = q(iVar);
            if (q10 != null) {
                hVar = t(q10);
            } else {
                hVar = null;
            }
        } else {
            hVar = t10;
        }
        p v10 = v();
        ol.c cVar = ol.c.f44290a;
        if (cVar.l(s(v10.T(iVar)))) {
            fVar = f.READ_ONLY;
        } else if (cVar.k(s(v10.i0(iVar)))) {
            fVar = f.MUTABLE;
        }
        boolean z11 = false;
        if (v().u0(iVar) || A(iVar)) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (hVar != t10) {
            z11 = true;
        }
        return new e(hVar, fVar, z10, z11);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:85:0x012a, code lost:
        if (r0 != false) goto L_0x012f;
     */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x013c  */
    /* JADX WARNING: Removed duplicated region for block: B:95:0x014b  */
    /* JADX WARNING: Removed duplicated region for block: B:98:0x0154  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final fm.e e(fm.a.C0744a r12) {
        /*
            r11 = this;
            dn.i r0 = r12.b()
            r1 = 0
            if (r0 != 0) goto L_0x0022
            dn.p r0 = r11.v()
            dn.o r2 = r12.c()
            if (r2 == 0) goto L_0x0016
            dn.u r0 = r0.t(r2)
            goto L_0x0017
        L_0x0016:
            r0 = r1
        L_0x0017:
            dn.u r2 = dn.u.IN
            if (r0 != r2) goto L_0x0022
            fm.e$a r12 = fm.e.f41522e
            fm.e r12 = r12.a()
            return r12
        L_0x0022:
            dn.o r0 = r12.c()
            r2 = 1
            r3 = 0
            if (r0 != 0) goto L_0x002c
            r0 = 1
            goto L_0x002d
        L_0x002c:
            r0 = 0
        L_0x002d:
            dn.i r4 = r12.b()
            if (r4 == 0) goto L_0x0039
            java.lang.Iterable r4 = r11.j(r4)
            if (r4 != 0) goto L_0x003d
        L_0x0039:
            java.util.List r4 = kotlin.collections.r.j()
        L_0x003d:
            dn.p r5 = r11.v()
            dn.i r6 = r12.b()
            if (r6 == 0) goto L_0x0052
            dn.n r6 = r5.Z(r6)
            if (r6 == 0) goto L_0x0052
            dn.o r5 = r5.z(r6)
            goto L_0x0053
        L_0x0052:
            r5 = r1
        L_0x0053:
            xl.b r6 = r11.m()
            xl.b r7 = xl.b.TYPE_PARAMETER_BOUNDS
            if (r6 != r7) goto L_0x005d
            r6 = 1
            goto L_0x005e
        L_0x005d:
            r6 = 0
        L_0x005e:
            if (r0 != 0) goto L_0x0061
            goto L_0x00ad
        L_0x0061:
            if (r6 != 0) goto L_0x00a5
            boolean r7 = r11.p()
            if (r7 == 0) goto L_0x00a5
            dn.i r7 = r12.b()
            if (r7 == 0) goto L_0x0077
            boolean r7 = r11.w(r7)
            if (r7 != r2) goto L_0x0077
            r7 = 1
            goto L_0x0078
        L_0x0077:
            r7 = 0
        L_0x0078:
            if (r7 == 0) goto L_0x00a5
            java.lang.Iterable r7 = r11.l()
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            java.util.Iterator r7 = r7.iterator()
        L_0x0087:
            boolean r9 = r7.hasNext()
            if (r9 == 0) goto L_0x00a0
            java.lang.Object r9 = r7.next()
            xl.a r10 = r11.i()
            boolean r10 = r10.m(r9)
            r10 = r10 ^ r2
            if (r10 == 0) goto L_0x0087
            r8.add(r9)
            goto L_0x0087
        L_0x00a0:
            java.util.List r4 = kotlin.collections.z.C0(r8, r4)
            goto L_0x00ad
        L_0x00a5:
            java.lang.Iterable r7 = r11.l()
            java.util.List r4 = kotlin.collections.z.A0(r7, r4)
        L_0x00ad:
            xl.a r7 = r11.i()
            fm.f r7 = r7.e(r4)
            xl.a r8 = r11.i()
            fm.a$c r9 = new fm.a$c
            r9.<init>(r11, r12)
            fm.i r4 = r8.f(r4, r9)
            if (r4 == 0) goto L_0x00de
            fm.e r12 = new fm.e
            fm.h r0 = r4.c()
            fm.h r1 = r4.c()
            fm.h r6 = fm.h.NOT_NULL
            if (r1 != r6) goto L_0x00d5
            if (r5 == 0) goto L_0x00d5
            goto L_0x00d6
        L_0x00d5:
            r2 = 0
        L_0x00d6:
            boolean r1 = r4.d()
            r12.<init>(r0, r7, r2, r1)
            return r12
        L_0x00de:
            if (r0 != 0) goto L_0x00e6
            if (r6 == 0) goto L_0x00e3
            goto L_0x00e6
        L_0x00e3:
            xl.b r0 = xl.b.TYPE_USE
            goto L_0x00ea
        L_0x00e6:
            xl.b r0 = r11.m()
        L_0x00ea:
            xl.y r4 = r12.a()
            if (r4 == 0) goto L_0x00f5
            xl.r r0 = r4.a(r0)
            goto L_0x00f6
        L_0x00f5:
            r0 = r1
        L_0x00f6:
            if (r5 == 0) goto L_0x00fd
            fm.i r4 = r11.k(r5)
            goto L_0x00fe
        L_0x00fd:
            r4 = r1
        L_0x00fe:
            r6 = 2
            if (r4 == 0) goto L_0x0109
            fm.h r8 = fm.h.NOT_NULL
            fm.i r8 = fm.i.b(r4, r8, r3, r6, r1)
            if (r8 != 0) goto L_0x0111
        L_0x0109:
            if (r0 == 0) goto L_0x0110
            fm.i r8 = r0.d()
            goto L_0x0111
        L_0x0110:
            r8 = r1
        L_0x0111:
            if (r4 == 0) goto L_0x0118
            fm.h r4 = r4.c()
            goto L_0x0119
        L_0x0118:
            r4 = r1
        L_0x0119:
            fm.h r9 = fm.h.NOT_NULL
            if (r4 == r9) goto L_0x012f
            if (r5 == 0) goto L_0x012d
            if (r0 == 0) goto L_0x0129
            boolean r0 = r0.c()
            if (r0 != r2) goto L_0x0129
            r0 = 1
            goto L_0x012a
        L_0x0129:
            r0 = 0
        L_0x012a:
            if (r0 == 0) goto L_0x012d
            goto L_0x012f
        L_0x012d:
            r0 = 0
            goto L_0x0130
        L_0x012f:
            r0 = 1
        L_0x0130:
            dn.o r12 = r12.c()
            if (r12 == 0) goto L_0x014b
            fm.i r12 = r11.k(r12)
            if (r12 == 0) goto L_0x014b
            fm.h r4 = r12.c()
            fm.h r5 = fm.h.NULLABLE
            if (r4 != r5) goto L_0x014c
            fm.h r4 = fm.h.FORCE_FLEXIBILITY
            fm.i r12 = fm.i.b(r12, r4, r3, r6, r1)
            goto L_0x014c
        L_0x014b:
            r12 = r1
        L_0x014c:
            fm.i r12 = r11.B(r12, r8)
            fm.e r4 = new fm.e
            if (r12 == 0) goto L_0x0158
            fm.h r1 = r12.c()
        L_0x0158:
            if (r12 == 0) goto L_0x0161
            boolean r12 = r12.d()
            if (r12 != r2) goto L_0x0161
            goto L_0x0162
        L_0x0161:
            r2 = 0
        L_0x0162:
            r4.<init>(r1, r7, r0, r2)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: fm.a.e(fm.a$a):fm.e");
    }

    private final <T> List<T> f(T t10, Function1<? super T, ? extends Iterable<? extends T>> function1) {
        ArrayList arrayList = new ArrayList(1);
        g(t10, arrayList, function1);
        return arrayList;
    }

    private final <T> void g(T t10, List<T> list, Function1<? super T, ? extends Iterable<? extends T>> function1) {
        list.add(t10);
        Iterable<Object> iterable = (Iterable) function1.invoke(t10);
        if (iterable != null) {
            for (Object g10 : iterable) {
                g(g10, list, function1);
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:30:0x0060  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0062 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x008a  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x00bf  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x00ce  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x00d1  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x00d7  */
    /* JADX WARNING: Removed duplicated region for block: B:85:0x00b3 A[EDGE_INSN: B:85:0x00b3->B:55:0x00b3 ?: BREAK  , SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final fm.i k(dn.o r8) {
        /*
            r7 = this;
            dn.p r0 = r7.v()
            boolean r1 = r7.z(r8)
            r2 = 0
            if (r1 != 0) goto L_0x000c
            return r2
        L_0x000c:
            java.util.List r8 = r0.C0(r8)
            boolean r1 = r8 instanceof java.util.Collection
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L_0x001e
            boolean r5 = r8.isEmpty()
            if (r5 == 0) goto L_0x001e
        L_0x001c:
            r5 = 1
            goto L_0x0035
        L_0x001e:
            java.util.Iterator r5 = r8.iterator()
        L_0x0022:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L_0x001c
            java.lang.Object r6 = r5.next()
            dn.i r6 = (dn.i) r6
            boolean r6 = r0.o0(r6)
            if (r6 != 0) goto L_0x0022
            r5 = 0
        L_0x0035:
            if (r5 == 0) goto L_0x0038
            return r2
        L_0x0038:
            if (r1 == 0) goto L_0x0042
            boolean r5 = r8.isEmpty()
            if (r5 == 0) goto L_0x0042
        L_0x0040:
            r5 = 0
            goto L_0x005e
        L_0x0042:
            java.util.Iterator r5 = r8.iterator()
        L_0x0046:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L_0x0040
            java.lang.Object r6 = r5.next()
            dn.i r6 = (dn.i) r6
            fm.h r6 = r7.t(r6)
            if (r6 == 0) goto L_0x005a
            r6 = 1
            goto L_0x005b
        L_0x005a:
            r6 = 0
        L_0x005b:
            if (r6 == 0) goto L_0x0046
            r5 = 1
        L_0x005e:
            if (r5 == 0) goto L_0x0062
            r1 = r8
            goto L_0x00a9
        L_0x0062:
            if (r1 == 0) goto L_0x006c
            boolean r1 = r8.isEmpty()
            if (r1 == 0) goto L_0x006c
        L_0x006a:
            r1 = 0
            goto L_0x0088
        L_0x006c:
            java.util.Iterator r1 = r8.iterator()
        L_0x0070:
            boolean r5 = r1.hasNext()
            if (r5 == 0) goto L_0x006a
            java.lang.Object r5 = r1.next()
            dn.i r5 = (dn.i) r5
            dn.i r5 = r7.q(r5)
            if (r5 == 0) goto L_0x0084
            r5 = 1
            goto L_0x0085
        L_0x0084:
            r5 = 0
        L_0x0085:
            if (r5 == 0) goto L_0x0070
            r1 = 1
        L_0x0088:
            if (r1 == 0) goto L_0x00db
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r2 = r8.iterator()
        L_0x0093:
            boolean r5 = r2.hasNext()
            if (r5 == 0) goto L_0x00a9
            java.lang.Object r5 = r2.next()
            dn.i r5 = (dn.i) r5
            dn.i r5 = r7.q(r5)
            if (r5 == 0) goto L_0x0093
            r1.add(r5)
            goto L_0x0093
        L_0x00a9:
            boolean r2 = r1 instanceof java.util.Collection
            if (r2 == 0) goto L_0x00b5
            boolean r2 = r1.isEmpty()
            if (r2 == 0) goto L_0x00b5
        L_0x00b3:
            r0 = 1
            goto L_0x00cc
        L_0x00b5:
            java.util.Iterator r2 = r1.iterator()
        L_0x00b9:
            boolean r5 = r2.hasNext()
            if (r5 == 0) goto L_0x00b3
            java.lang.Object r5 = r2.next()
            dn.i r5 = (dn.i) r5
            boolean r5 = r0.a0(r5)
            if (r5 != 0) goto L_0x00b9
            r0 = 0
        L_0x00cc:
            if (r0 == 0) goto L_0x00d1
            fm.h r0 = fm.h.NULLABLE
            goto L_0x00d3
        L_0x00d1:
            fm.h r0 = fm.h.NOT_NULL
        L_0x00d3:
            fm.i r2 = new fm.i
            if (r1 == r8) goto L_0x00d8
            r3 = 1
        L_0x00d8:
            r2.<init>(r0, r3)
        L_0x00db:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: fm.a.k(dn.o):fm.i");
    }

    private final h t(i iVar) {
        p v10 = v();
        if (v10.y(v10.T(iVar))) {
            return h.NULLABLE;
        }
        if (!v10.y(v10.i0(iVar))) {
            return h.NOT_NULL;
        }
        return null;
    }

    public abstract boolean A(@NotNull i iVar);

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x005c, code lost:
        if (r10 != false) goto L_0x0061;
     */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0064  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0066  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x006f  */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final kotlin.jvm.functions.Function1<java.lang.Integer, fm.e> b(@org.jetbrains.annotations.NotNull dn.i r10, @org.jetbrains.annotations.NotNull java.lang.Iterable<? extends dn.i> r11, fm.q r12, boolean r13) {
        /*
            r9 = this;
            java.util.List r0 = r9.C(r10)
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 10
            int r2 = kotlin.collections.s.u(r11, r2)
            r1.<init>(r2)
            java.util.Iterator r2 = r11.iterator()
        L_0x0013:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x0027
            java.lang.Object r3 = r2.next()
            dn.i r3 = (dn.i) r3
            java.util.List r3 = r9.C(r3)
            r1.add(r3)
            goto L_0x0013
        L_0x0027:
            boolean r2 = r9.r()
            r3 = 0
            r4 = 1
            if (r2 != 0) goto L_0x0061
            boolean r2 = r9.x()
            if (r2 == 0) goto L_0x005f
            boolean r2 = r11 instanceof java.util.Collection
            if (r2 == 0) goto L_0x0044
            r2 = r11
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L_0x0044
        L_0x0042:
            r10 = 0
            goto L_0x005c
        L_0x0044:
            java.util.Iterator r11 = r11.iterator()
        L_0x0048:
            boolean r2 = r11.hasNext()
            if (r2 == 0) goto L_0x0042
            java.lang.Object r2 = r11.next()
            dn.i r2 = (dn.i) r2
            boolean r2 = r9.y(r10, r2)
            r2 = r2 ^ r4
            if (r2 == 0) goto L_0x0048
            r10 = 1
        L_0x005c:
            if (r10 == 0) goto L_0x005f
            goto L_0x0061
        L_0x005f:
            r10 = 0
            goto L_0x0062
        L_0x0061:
            r10 = 1
        L_0x0062:
            if (r10 == 0) goto L_0x0066
            r10 = 1
            goto L_0x006a
        L_0x0066:
            int r10 = r0.size()
        L_0x006a:
            fm.e[] r11 = new fm.e[r10]
            r2 = 0
        L_0x006d:
            if (r2 >= r10) goto L_0x00c7
            java.lang.Object r5 = r0.get(r2)
            fm.a$a r5 = (fm.a.C0744a) r5
            fm.e r5 = r9.e(r5)
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.Iterator r7 = r1.iterator()
        L_0x0082:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto L_0x00a8
            java.lang.Object r8 = r7.next()
            java.util.List r8 = (java.util.List) r8
            java.lang.Object r8 = kotlin.collections.z.k0(r8, r2)
            fm.a$a r8 = (fm.a.C0744a) r8
            if (r8 == 0) goto L_0x00a1
            dn.i r8 = r8.b()
            if (r8 == 0) goto L_0x00a1
            fm.e r8 = r9.d(r8)
            goto L_0x00a2
        L_0x00a1:
            r8 = 0
        L_0x00a2:
            if (r8 == 0) goto L_0x0082
            r6.add(r8)
            goto L_0x0082
        L_0x00a8:
            if (r2 != 0) goto L_0x00b2
            boolean r7 = r9.x()
            if (r7 == 0) goto L_0x00b2
            r7 = 1
            goto L_0x00b3
        L_0x00b2:
            r7 = 0
        L_0x00b3:
            if (r2 != 0) goto L_0x00bd
            boolean r8 = r9.o()
            if (r8 == 0) goto L_0x00bd
            r8 = 1
            goto L_0x00be
        L_0x00bd:
            r8 = 0
        L_0x00be:
            fm.e r5 = fm.s.a(r5, r6, r7, r8, r13)
            r11[r2] = r5
            int r2 = r2 + 1
            goto L_0x006d
        L_0x00c7:
            fm.a$b r10 = new fm.a$b
            r10.<init>(r12, r11)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: fm.a.b(dn.i, java.lang.Iterable, fm.q, boolean):kotlin.jvm.functions.Function1");
    }

    public abstract boolean h(@NotNull TAnnotation tannotation, i iVar);

    @NotNull
    public abstract xl.a<TAnnotation> i();

    @NotNull
    public abstract Iterable<TAnnotation> j(@NotNull i iVar);

    @NotNull
    public abstract Iterable<TAnnotation> l();

    @NotNull
    public abstract xl.b m();

    public abstract y n();

    public abstract boolean o();

    public abstract boolean p();

    public abstract i q(@NotNull i iVar);

    public boolean r() {
        return false;
    }

    public abstract nm.d s(@NotNull i iVar);

    public abstract boolean u();

    @NotNull
    public abstract p v();

    public abstract boolean w(@NotNull i iVar);

    public abstract boolean x();

    public abstract boolean y(@NotNull i iVar, @NotNull i iVar2);

    public abstract boolean z(@NotNull o oVar);
}
