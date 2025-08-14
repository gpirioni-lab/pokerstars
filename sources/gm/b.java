package gm;

import gm.b.a;
import gm.s;
import gm.v;
import im.c;
import im.i;
import im.n;
import im.u;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import km.e;
import km.g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.protobuf.i;
import kotlin.reflect.jvm.internal.impl.protobuf.q;
import lm.a;
import mm.d;
import org.jetbrains.annotations.NotNull;
import pl.a1;
import ym.f;
import ym.y;

public abstract class b<A, S extends a<? extends A>> implements f<A> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final q f41619a;

    public static abstract class a<A> {
        @NotNull
        public abstract Map<v, List<A>> a();
    }

    /* renamed from: gm.b$b  reason: collision with other inner class name */
    private enum C0750b {
        PROPERTY,
        BACKING_FIELD,
        DELEGATE_FIELD
    }

    public /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f41620a;

        /* JADX WARNING: Can't wrap try/catch for region: R(9:0|1|2|3|4|5|6|7|9) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        static {
            /*
                ym.b[] r0 = ym.b.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                ym.b r1 = ym.b.PROPERTY_GETTER     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                ym.b r1 = ym.b.PROPERTY_SETTER     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                ym.b r1 = ym.b.PROPERTY     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                f41620a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: gm.b.c.<clinit>():void");
        }
    }

    public static final class d implements s.c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b<A, S> f41621a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ArrayList<A> f41622b;

        d(b<A, S> bVar, ArrayList<A> arrayList) {
            this.f41621a = bVar;
            this.f41622b = arrayList;
        }

        public void a() {
        }

        public s.a c(@NotNull nm.b bVar, @NotNull a1 a1Var) {
            return this.f41621a.x(bVar, a1Var, this.f41622b);
        }
    }

    public b(@NotNull q qVar) {
        this.f41619a = qVar;
    }

    private final s A(y.a aVar) {
        a1 c10 = aVar.c();
        u uVar = c10 instanceof u ? (u) c10 : null;
        if (uVar != null) {
            return uVar.d();
        }
        return null;
    }

    private final int l(y yVar, q qVar) {
        if (qVar instanceof i) {
            if (km.f.g((i) qVar)) {
                return 1;
            }
        } else if (qVar instanceof n) {
            if (km.f.h((n) qVar)) {
                return 1;
            }
        } else if (qVar instanceof im.d) {
            y.a aVar = (y.a) yVar;
            if (aVar.g() == c.C0766c.ENUM_CLASS) {
                return 2;
            }
            if (aVar.i()) {
                return 1;
            }
        } else {
            throw new UnsupportedOperationException("Unsupported message: " + qVar.getClass());
        }
        return 0;
    }

    private final List<A> m(y yVar, v vVar, boolean z10, boolean z11, Boolean bool, boolean z12) {
        s o10 = o(yVar, u(yVar, z10, z11, bool, z12));
        if (o10 == null) {
            return r.j();
        }
        List<A> list = (List) p(o10).a().get(vVar);
        if (list == null) {
            return r.j();
        }
        return list;
    }

    static /* synthetic */ List n(b bVar, y yVar, v vVar, boolean z10, boolean z11, Boolean bool, boolean z12, int i10, Object obj) {
        if (obj == null) {
            return bVar.m(yVar, vVar, (i10 & 4) != 0 ? false : z10, (i10 & 8) != 0 ? false : z11, (i10 & 16) != 0 ? null : bool, (i10 & 32) != 0 ? false : z12);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: findClassAndLoadMemberAnnotations");
    }

    public static /* synthetic */ v s(b bVar, q qVar, km.c cVar, g gVar, ym.b bVar2, boolean z10, int i10, Object obj) {
        if (obj == null) {
            return bVar.r(qVar, cVar, gVar, bVar2, (i10 & 16) != 0 ? false : z10);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getCallableSignature");
    }

    private final List<A> y(y yVar, n nVar, C0750b bVar) {
        C0750b bVar2 = bVar;
        boolean booleanValue = km.b.A.d(nVar.V()).booleanValue();
        boolean f10 = mm.i.f(nVar);
        if (bVar2 == C0750b.PROPERTY) {
            v b10 = c.b(nVar, yVar.b(), yVar.d(), false, true, false, 40, (Object) null);
            if (b10 == null) {
                return r.j();
            }
            return n(this, yVar, b10, true, false, Boolean.valueOf(booleanValue), f10, 8, (Object) null);
        }
        v b11 = c.b(nVar, yVar.b(), yVar.d(), true, false, false, 48, (Object) null);
        if (b11 == null) {
            return r.j();
        }
        boolean z10 = false;
        boolean W = s.W(b11.a(), "$delegate", false, 2, (Object) null);
        if (bVar2 == C0750b.DELEGATE_FIELD) {
            z10 = true;
        }
        if (W != z10) {
            return r.j();
        }
        return m(yVar, b11, true, true, Boolean.valueOf(booleanValue), f10);
    }

    @NotNull
    public List<A> b(@NotNull y.a aVar) {
        s A = A(aVar);
        if (A != null) {
            ArrayList arrayList = new ArrayList(1);
            A.b(new d(this, arrayList), q(A));
            return arrayList;
        }
        throw new IllegalStateException(("Class for loading annotations is not found: " + aVar.a()).toString());
    }

    @NotNull
    public List<A> c(@NotNull y yVar, @NotNull im.g gVar) {
        return n(this, yVar, v.f41713b.a(yVar.b().getString(gVar.A()), mm.b.b(((y.a) yVar).e().c())), false, false, (Boolean) null, false, 60, (Object) null);
    }

    @NotNull
    public List<A> d(@NotNull im.q qVar, @NotNull km.c cVar) {
        Iterable<im.b> iterable = (Iterable) qVar.p(lm.a.f43635f);
        ArrayList arrayList = new ArrayList(s.u(iterable, 10));
        for (im.b z10 : iterable) {
            arrayList.add(z(z10, cVar));
        }
        return arrayList;
    }

    @NotNull
    public List<A> f(@NotNull y yVar, @NotNull q qVar, @NotNull ym.b bVar, int i10, @NotNull u uVar) {
        v s10 = s(this, qVar, yVar.b(), yVar.d(), bVar, false, 16, (Object) null);
        if (s10 == null) {
            return r.j();
        }
        return n(this, yVar, v.f41713b.e(s10, i10 + l(yVar, qVar)), false, false, (Boolean) null, false, 60, (Object) null);
    }

    @NotNull
    public List<A> g(@NotNull y yVar, @NotNull q qVar, @NotNull ym.b bVar) {
        v s10 = s(this, qVar, yVar.b(), yVar.d(), bVar, false, 16, (Object) null);
        if (s10 == null) {
            return r.j();
        }
        return n(this, yVar, v.f41713b.e(s10, 0), false, false, (Boolean) null, false, 60, (Object) null);
    }

    @NotNull
    public List<A> h(@NotNull y yVar, @NotNull n nVar) {
        return y(yVar, nVar, C0750b.BACKING_FIELD);
    }

    @NotNull
    public List<A> i(@NotNull y yVar, @NotNull n nVar) {
        return y(yVar, nVar, C0750b.DELEGATE_FIELD);
    }

    @NotNull
    public List<A> j(@NotNull y yVar, @NotNull q qVar, @NotNull ym.b bVar) {
        if (bVar == ym.b.PROPERTY) {
            return y(yVar, (n) qVar, C0750b.PROPERTY);
        }
        v s10 = s(this, qVar, yVar.b(), yVar.d(), bVar, false, 16, (Object) null);
        if (s10 == null) {
            return r.j();
        }
        return n(this, yVar, s10, false, false, (Boolean) null, false, 60, (Object) null);
    }

    @NotNull
    public List<A> k(@NotNull im.s sVar, @NotNull km.c cVar) {
        Iterable<im.b> iterable = (Iterable) sVar.p(lm.a.f43637h);
        ArrayList arrayList = new ArrayList(s.u(iterable, 10));
        for (im.b z10 : iterable) {
            arrayList.add(z(z10, cVar));
        }
        return arrayList;
    }

    /* access modifiers changed from: protected */
    public final s o(@NotNull y yVar, s sVar) {
        if (sVar != null) {
            return sVar;
        }
        if (yVar instanceof y.a) {
            return A((y.a) yVar);
        }
        return null;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public abstract S p(@NotNull s sVar);

    /* access modifiers changed from: protected */
    public byte[] q(@NotNull s sVar) {
        return null;
    }

    /* access modifiers changed from: protected */
    public final v r(@NotNull q qVar, @NotNull km.c cVar, @NotNull g gVar, @NotNull ym.b bVar, boolean z10) {
        a.d dVar;
        if (qVar instanceof im.d) {
            v.a aVar = v.f41713b;
            d.b b10 = mm.i.f44011a.b((im.d) qVar, cVar, gVar);
            if (b10 == null) {
                return null;
            }
            return aVar.b(b10);
        } else if (qVar instanceof i) {
            v.a aVar2 = v.f41713b;
            d.b e10 = mm.i.f44011a.e((i) qVar, cVar, gVar);
            if (e10 == null) {
                return null;
            }
            return aVar2.b(e10);
        } else if (!(qVar instanceof n) || (dVar = (a.d) e.a((i.d) qVar, lm.a.f43633d)) == null) {
            return null;
        } else {
            int i10 = c.f41620a[bVar.ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        return null;
                    }
                    return c.a((n) qVar, cVar, gVar, true, true, z10);
                } else if (dVar.C()) {
                    return v.f41713b.c(cVar, dVar.x());
                } else {
                    return null;
                }
            } else if (dVar.B()) {
                return v.f41713b.c(cVar, dVar.w());
            } else {
                return null;
            }
        }
    }

    @NotNull
    public abstract mm.e t();

    /* access modifiers changed from: protected */
    public final s u(@NotNull y yVar, boolean z10, boolean z11, Boolean bool, boolean z12) {
        y.a h10;
        m mVar;
        um.d dVar;
        if (z10) {
            if (bool != null) {
                if (yVar instanceof y.a) {
                    y.a aVar = (y.a) yVar;
                    if (aVar.g() == c.C0766c.INTERFACE) {
                        return r.b(this.f41619a, aVar.e().d(nm.f.m("DefaultImpls")), t());
                    }
                }
                if (bool.booleanValue() && (yVar instanceof y.b)) {
                    a1 c10 = yVar.c();
                    if (c10 instanceof m) {
                        mVar = (m) c10;
                    } else {
                        mVar = null;
                    }
                    if (mVar != null) {
                        dVar = mVar.f();
                    } else {
                        dVar = null;
                    }
                    if (dVar != null) {
                        return r.b(this.f41619a, nm.b.m(new nm.c(r.K(dVar.f(), '/', '.', false, 4, (Object) null))), t());
                    }
                }
            } else {
                throw new IllegalStateException(("isConst should not be null for property (container=" + yVar + ')').toString());
            }
        }
        if (z11 && (yVar instanceof y.a)) {
            y.a aVar2 = (y.a) yVar;
            if (aVar2.g() == c.C0766c.COMPANION_OBJECT && (h10 = aVar2.h()) != null && (h10.g() == c.C0766c.CLASS || h10.g() == c.C0766c.ENUM_CLASS || (z12 && (h10.g() == c.C0766c.INTERFACE || h10.g() == c.C0766c.ANNOTATION_CLASS)))) {
                return A(h10);
            }
        }
        if (!(yVar instanceof y.b) || !(yVar.c() instanceof m)) {
            return null;
        }
        m mVar2 = (m) yVar.c();
        s g10 = mVar2.g();
        if (g10 == null) {
            return r.b(this.f41619a, mVar2.d(), t());
        }
        return g10;
    }

    /* access modifiers changed from: protected */
    public final boolean v(@NotNull nm.b bVar) {
        s b10;
        if (bVar.g() == null || !Intrinsics.a(bVar.j().c(), "Container") || (b10 = r.b(this.f41619a, bVar, t())) == null || !ll.a.f43626a.c(b10)) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: protected */
    public abstract s.a w(@NotNull nm.b bVar, @NotNull a1 a1Var, @NotNull List<A> list);

    /* access modifiers changed from: protected */
    public final s.a x(@NotNull nm.b bVar, @NotNull a1 a1Var, @NotNull List<A> list) {
        if (ll.a.f43626a.b().contains(bVar)) {
            return null;
        }
        return w(bVar, a1Var, list);
    }

    /* access modifiers changed from: protected */
    @NotNull
    public abstract A z(@NotNull im.b bVar, @NotNull km.c cVar);
}
