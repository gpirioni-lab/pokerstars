package kotlin.reflect.jvm.internal.impl.types.checker;

import dn.d;
import dn.g;
import dn.i;
import dn.j;
import dn.k;
import dn.l;
import dn.m;
import dn.n;
import dn.o;
import dn.q;
import dn.r;
import dn.t;
import dn.u;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.n0;
import kotlin.reflect.jvm.internal.impl.types.a0;
import kotlin.reflect.jvm.internal.impl.types.e1;
import kotlin.reflect.jvm.internal.impl.types.g0;
import kotlin.reflect.jvm.internal.impl.types.g1;
import kotlin.reflect.jvm.internal.impl.types.h0;
import kotlin.reflect.jvm.internal.impl.types.i0;
import kotlin.reflect.jvm.internal.impl.types.j1;
import kotlin.reflect.jvm.internal.impl.types.l0;
import kotlin.reflect.jvm.internal.impl.types.o0;
import kotlin.reflect.jvm.internal.impl.types.o1;
import kotlin.reflect.jvm.internal.impl.types.p;
import kotlin.reflect.jvm.internal.impl.types.p1;
import kotlin.reflect.jvm.internal.impl.types.r0;
import kotlin.reflect.jvm.internal.impl.types.r1;
import kotlin.reflect.jvm.internal.impl.types.u1;
import kotlin.reflect.jvm.internal.impl.types.v;
import kotlin.reflect.jvm.internal.impl.types.v1;
import ml.h;
import ml.k;
import nm.c;
import org.jetbrains.annotations.NotNull;
import pl.e;
import pl.f;
import pl.f0;
import pl.f1;
import pl.h1;
import pl.z;

public interface b extends p1, r {

    public static final class a {

        /* renamed from: kotlin.reflect.jvm.internal.impl.types.checker.b$a$a  reason: collision with other inner class name */
        public static final class C0791a extends e1.c.a {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ b f42950a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ o1 f42951b;

            C0791a(b bVar, o1 o1Var) {
                this.f42950a = bVar;
                this.f42951b = o1Var;
            }

            @NotNull
            public k a(@NotNull e1 e1Var, @NotNull i iVar) {
                b bVar = this.f42950a;
                return bVar.f(this.f42951b.n((g0) bVar.T(iVar), v1.INVARIANT));
            }
        }

        @NotNull
        public static u A(@NotNull b bVar, @NotNull m mVar) {
            if (mVar instanceof j1) {
                return q.a(((j1) mVar).b());
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + mVar + ", " + n0.b(mVar.getClass())).toString());
        }

        @NotNull
        public static u B(@NotNull b bVar, @NotNull o oVar) {
            if (oVar instanceof f1) {
                return q.a(((f1) oVar).k());
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + oVar + ", " + n0.b(oVar.getClass())).toString());
        }

        public static boolean C(@NotNull b bVar, @NotNull i iVar, @NotNull c cVar) {
            if (iVar instanceof g0) {
                return ((g0) iVar).getAnnotations().p(cVar);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + iVar + ", " + n0.b(iVar.getClass())).toString());
        }

        public static boolean D(@NotNull b bVar, @NotNull o oVar, n nVar) {
            boolean z10;
            if (oVar instanceof f1) {
                if (nVar == null) {
                    z10 = true;
                } else {
                    z10 = nVar instanceof kotlin.reflect.jvm.internal.impl.types.f1;
                }
                if (z10) {
                    return en.a.m((f1) oVar, (kotlin.reflect.jvm.internal.impl.types.f1) nVar, (Set) null, 4, (Object) null);
                }
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + oVar + ", " + n0.b(oVar.getClass())).toString());
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + oVar + ", " + n0.b(oVar.getClass())).toString());
        }

        public static boolean E(@NotNull b bVar, @NotNull k kVar, @NotNull k kVar2) {
            if (!(kVar instanceof o0)) {
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + kVar + ", " + n0.b(kVar.getClass())).toString());
            } else if (!(kVar2 instanceof o0)) {
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + kVar2 + ", " + n0.b(kVar2.getClass())).toString());
            } else if (((o0) kVar).I0() == ((o0) kVar2).I0()) {
                return true;
            } else {
                return false;
            }
        }

        @NotNull
        public static i F(@NotNull b bVar, @NotNull List<? extends i> list) {
            return d.a(list);
        }

        public static boolean G(@NotNull b bVar, @NotNull n nVar) {
            if (nVar instanceof kotlin.reflect.jvm.internal.impl.types.f1) {
                return h.w0((kotlin.reflect.jvm.internal.impl.types.f1) nVar, k.a.f43927b);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + nVar + ", " + n0.b(nVar.getClass())).toString());
        }

        public static boolean H(@NotNull b bVar, @NotNull n nVar) {
            if (nVar instanceof kotlin.reflect.jvm.internal.impl.types.f1) {
                return ((kotlin.reflect.jvm.internal.impl.types.f1) nVar).n() instanceof e;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + nVar + ", " + n0.b(nVar.getClass())).toString());
        }

        public static boolean I(@NotNull b bVar, @NotNull n nVar) {
            e eVar;
            if (nVar instanceof kotlin.reflect.jvm.internal.impl.types.f1) {
                pl.h n10 = ((kotlin.reflect.jvm.internal.impl.types.f1) nVar).n();
                if (n10 instanceof e) {
                    eVar = (e) n10;
                } else {
                    eVar = null;
                }
                if (eVar == null || !f0.a(eVar) || eVar.getKind() == f.ENUM_ENTRY || eVar.getKind() == f.ANNOTATION_CLASS) {
                    return false;
                }
                return true;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + nVar + ", " + n0.b(nVar.getClass())).toString());
        }

        public static boolean J(@NotNull b bVar, @NotNull n nVar) {
            if (nVar instanceof kotlin.reflect.jvm.internal.impl.types.f1) {
                return ((kotlin.reflect.jvm.internal.impl.types.f1) nVar).o();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + nVar + ", " + n0.b(nVar.getClass())).toString());
        }

        public static boolean K(@NotNull b bVar, @NotNull i iVar) {
            if (iVar instanceof g0) {
                return i0.a((g0) iVar);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + iVar + ", " + n0.b(iVar.getClass())).toString());
        }

        public static boolean L(@NotNull b bVar, @NotNull n nVar) {
            e eVar;
            if (nVar instanceof kotlin.reflect.jvm.internal.impl.types.f1) {
                pl.h n10 = ((kotlin.reflect.jvm.internal.impl.types.f1) nVar).n();
                h1<o0> h1Var = null;
                if (n10 instanceof e) {
                    eVar = (e) n10;
                } else {
                    eVar = null;
                }
                if (eVar != null) {
                    h1Var = eVar.S();
                }
                return h1Var instanceof z;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + nVar + ", " + n0.b(nVar.getClass())).toString());
        }

        public static boolean M(@NotNull b bVar, @NotNull n nVar) {
            if (nVar instanceof kotlin.reflect.jvm.internal.impl.types.f1) {
                return nVar instanceof rm.n;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + nVar + ", " + n0.b(nVar.getClass())).toString());
        }

        public static boolean N(@NotNull b bVar, @NotNull n nVar) {
            if (nVar instanceof kotlin.reflect.jvm.internal.impl.types.f1) {
                return nVar instanceof kotlin.reflect.jvm.internal.impl.types.f0;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + nVar + ", " + n0.b(nVar.getClass())).toString());
        }

        public static boolean O(@NotNull b bVar, @NotNull dn.k kVar) {
            if (kVar instanceof o0) {
                return ((o0) kVar).L0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + kVar + ", " + n0.b(kVar.getClass())).toString());
        }

        public static boolean P(@NotNull b bVar, @NotNull i iVar) {
            return iVar instanceof l0;
        }

        public static boolean Q(@NotNull b bVar, @NotNull n nVar) {
            if (nVar instanceof kotlin.reflect.jvm.internal.impl.types.f1) {
                return h.w0((kotlin.reflect.jvm.internal.impl.types.f1) nVar, k.a.f43929c);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + nVar + ", " + n0.b(nVar.getClass())).toString());
        }

        public static boolean R(@NotNull b bVar, @NotNull i iVar) {
            if (iVar instanceof g0) {
                return r1.l((g0) iVar);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + iVar + ", " + n0.b(iVar.getClass())).toString());
        }

        public static boolean S(@NotNull b bVar, @NotNull d dVar) {
            return dVar instanceof qm.a;
        }

        public static boolean T(@NotNull b bVar, @NotNull dn.k kVar) {
            if (kVar instanceof g0) {
                return h.s0((g0) kVar);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + kVar + ", " + n0.b(kVar.getClass())).toString());
        }

        public static boolean U(@NotNull b bVar, @NotNull d dVar) {
            if (dVar instanceof i) {
                return ((i) dVar).W0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + dVar + ", " + n0.b(dVar.getClass())).toString());
        }

        public static boolean V(@NotNull b bVar, @NotNull dn.k kVar) {
            if (kVar instanceof o0) {
                if (!i0.a((g0) kVar)) {
                    o0 o0Var = (o0) kVar;
                    if ((o0Var.K0().n() instanceof pl.e1) || (o0Var.K0().n() == null && !(kVar instanceof qm.a) && !(kVar instanceof i) && !(kVar instanceof p) && !(o0Var.K0() instanceof rm.n) && !W(bVar, kVar))) {
                        return false;
                    }
                    return true;
                }
                return false;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + kVar + ", " + n0.b(kVar.getClass())).toString());
        }

        private static boolean W(b bVar, dn.k kVar) {
            return (kVar instanceof r0) && bVar.a(((r0) kVar).getOrigin());
        }

        public static boolean X(@NotNull b bVar, @NotNull m mVar) {
            if (mVar instanceof j1) {
                return ((j1) mVar).a();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + mVar + ", " + n0.b(mVar.getClass())).toString());
        }

        public static boolean Y(@NotNull b bVar, @NotNull dn.k kVar) {
            if (kVar instanceof o0) {
                return en.a.p((g0) kVar);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + kVar + ", " + n0.b(kVar.getClass())).toString());
        }

        public static boolean Z(@NotNull b bVar, @NotNull dn.k kVar) {
            if (kVar instanceof o0) {
                return en.a.q((g0) kVar);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + kVar + ", " + n0.b(kVar.getClass())).toString());
        }

        public static boolean a(@NotNull b bVar, @NotNull n nVar, @NotNull n nVar2) {
            if (!(nVar instanceof kotlin.reflect.jvm.internal.impl.types.f1)) {
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + nVar + ", " + n0.b(nVar.getClass())).toString());
            } else if (nVar2 instanceof kotlin.reflect.jvm.internal.impl.types.f1) {
                return Intrinsics.a(nVar, nVar2);
            } else {
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + nVar2 + ", " + n0.b(nVar2.getClass())).toString());
            }
        }

        public static boolean a0(@NotNull b bVar, @NotNull i iVar) {
            return (iVar instanceof u1) && (((u1) iVar).K0() instanceof m);
        }

        public static int b(@NotNull b bVar, @NotNull i iVar) {
            if (iVar instanceof g0) {
                return ((g0) iVar).I0().size();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + iVar + ", " + n0.b(iVar.getClass())).toString());
        }

        public static boolean b0(@NotNull b bVar, @NotNull n nVar) {
            if (nVar instanceof kotlin.reflect.jvm.internal.impl.types.f1) {
                pl.h n10 = ((kotlin.reflect.jvm.internal.impl.types.f1) nVar).n();
                if (n10 == null || !h.B0(n10)) {
                    return false;
                }
                return true;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + nVar + ", " + n0.b(nVar.getClass())).toString());
        }

        @NotNull
        public static l c(@NotNull b bVar, @NotNull dn.k kVar) {
            if (kVar instanceof o0) {
                return (l) kVar;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + kVar + ", " + n0.b(kVar.getClass())).toString());
        }

        @NotNull
        public static dn.k c0(@NotNull b bVar, @NotNull g gVar) {
            if (gVar instanceof a0) {
                return ((a0) gVar).S0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + gVar + ", " + n0.b(gVar.getClass())).toString());
        }

        public static d d(@NotNull b bVar, @NotNull dn.k kVar) {
            if (!(kVar instanceof o0)) {
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + kVar + ", " + n0.b(kVar.getClass())).toString());
            } else if (kVar instanceof r0) {
                return bVar.d(((r0) kVar).getOrigin());
            } else {
                if (kVar instanceof i) {
                    return (i) kVar;
                }
                return null;
            }
        }

        public static i d0(@NotNull b bVar, @NotNull d dVar) {
            if (dVar instanceof i) {
                return ((i) dVar).V0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + dVar + ", " + n0.b(dVar.getClass())).toString());
        }

        public static dn.e e(@NotNull b bVar, @NotNull dn.k kVar) {
            if (!(kVar instanceof o0)) {
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + kVar + ", " + n0.b(kVar.getClass())).toString());
            } else if (kVar instanceof p) {
                return (p) kVar;
            } else {
                return null;
            }
        }

        @NotNull
        public static i e0(@NotNull b bVar, @NotNull i iVar) {
            if (iVar instanceof u1) {
                return c.b((u1) iVar);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + iVar + ", " + n0.b(iVar.getClass())).toString());
        }

        public static dn.f f(@NotNull b bVar, @NotNull g gVar) {
            if (!(gVar instanceof a0)) {
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + gVar + ", " + n0.b(gVar.getClass())).toString());
            } else if (gVar instanceof v) {
                return (v) gVar;
            } else {
                return null;
            }
        }

        @NotNull
        public static e1 f0(@NotNull b bVar, boolean z10, boolean z11) {
            return a.b(z10, z11, bVar, (f) null, (g) null, 24, (Object) null);
        }

        public static g g(@NotNull b bVar, @NotNull i iVar) {
            if (iVar instanceof g0) {
                u1 N0 = ((g0) iVar).N0();
                if (N0 instanceof a0) {
                    return (a0) N0;
                }
                return null;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + iVar + ", " + n0.b(iVar.getClass())).toString());
        }

        @NotNull
        public static dn.k g0(@NotNull b bVar, @NotNull dn.e eVar) {
            if (eVar instanceof p) {
                return ((p) eVar).W0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + eVar + ", " + n0.b(eVar.getClass())).toString());
        }

        public static j h(@NotNull b bVar, @NotNull g gVar) {
            if (!(gVar instanceof a0)) {
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + gVar + ", " + n0.b(gVar.getClass())).toString());
            } else if (gVar instanceof kotlin.reflect.jvm.internal.impl.types.n0) {
                return (kotlin.reflect.jvm.internal.impl.types.n0) gVar;
            } else {
                return null;
            }
        }

        public static int h0(@NotNull b bVar, @NotNull n nVar) {
            if (nVar instanceof kotlin.reflect.jvm.internal.impl.types.f1) {
                return ((kotlin.reflect.jvm.internal.impl.types.f1) nVar).getParameters().size();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + nVar + ", " + n0.b(nVar.getClass())).toString());
        }

        public static dn.k i(@NotNull b bVar, @NotNull i iVar) {
            if (iVar instanceof g0) {
                u1 N0 = ((g0) iVar).N0();
                if (N0 instanceof o0) {
                    return (o0) N0;
                }
                return null;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + iVar + ", " + n0.b(iVar.getClass())).toString());
        }

        @NotNull
        public static Collection<i> i0(@NotNull b bVar, @NotNull dn.k kVar) {
            n c10 = bVar.c(kVar);
            if (c10 instanceof rm.n) {
                return ((rm.n) c10).f();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + kVar + ", " + n0.b(kVar.getClass())).toString());
        }

        @NotNull
        public static m j(@NotNull b bVar, @NotNull i iVar) {
            if (iVar instanceof g0) {
                return en.a.a((g0) iVar);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + iVar + ", " + n0.b(iVar.getClass())).toString());
        }

        @NotNull
        public static m j0(@NotNull b bVar, @NotNull dn.c cVar) {
            if (cVar instanceof NewCapturedTypeConstructor) {
                return ((NewCapturedTypeConstructor) cVar).getProjection();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + cVar + ", " + n0.b(cVar.getClass())).toString());
        }

        public static dn.k k(@NotNull b bVar, @NotNull dn.k kVar, @NotNull dn.b bVar2) {
            if (kVar instanceof o0) {
                return j.b((o0) kVar, bVar2);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + kVar + ", " + n0.b(kVar.getClass())).toString());
        }

        @NotNull
        public static e1.c k0(@NotNull b bVar, @NotNull dn.k kVar) {
            if (kVar instanceof o0) {
                return new C0791a(bVar, g1.f43063c.a((g0) kVar).c());
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + kVar + ", " + n0.b(kVar.getClass())).toString());
        }

        @NotNull
        public static dn.b l(@NotNull b bVar, @NotNull d dVar) {
            if (dVar instanceof i) {
                return ((i) dVar).T0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + dVar + ", " + n0.b(dVar.getClass())).toString());
        }

        @NotNull
        public static Collection<i> l0(@NotNull b bVar, @NotNull n nVar) {
            if (nVar instanceof kotlin.reflect.jvm.internal.impl.types.f1) {
                return ((kotlin.reflect.jvm.internal.impl.types.f1) nVar).i();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + nVar + ", " + n0.b(nVar.getClass())).toString());
        }

        @NotNull
        public static i m(@NotNull b bVar, @NotNull dn.k kVar, @NotNull dn.k kVar2) {
            if (!(kVar instanceof o0)) {
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + bVar + ", " + n0.b(bVar.getClass())).toString());
            } else if (kVar2 instanceof o0) {
                return h0.d((o0) kVar, (o0) kVar2);
            } else {
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + bVar + ", " + n0.b(bVar.getClass())).toString());
            }
        }

        @NotNull
        public static dn.c m0(@NotNull b bVar, @NotNull d dVar) {
            if (dVar instanceof i) {
                return ((i) dVar).K0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + dVar + ", " + n0.b(dVar.getClass())).toString());
        }

        @NotNull
        public static m n(@NotNull b bVar, @NotNull i iVar, int i10) {
            if (iVar instanceof g0) {
                return ((g0) iVar).I0().get(i10);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + iVar + ", " + n0.b(iVar.getClass())).toString());
        }

        @NotNull
        public static n n0(@NotNull b bVar, @NotNull dn.k kVar) {
            if (kVar instanceof o0) {
                return ((o0) kVar).K0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + kVar + ", " + n0.b(kVar.getClass())).toString());
        }

        @NotNull
        public static List<m> o(@NotNull b bVar, @NotNull i iVar) {
            if (iVar instanceof g0) {
                return ((g0) iVar).I0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + iVar + ", " + n0.b(iVar.getClass())).toString());
        }

        @NotNull
        public static dn.k o0(@NotNull b bVar, @NotNull g gVar) {
            if (gVar instanceof a0) {
                return ((a0) gVar).T0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + gVar + ", " + n0.b(gVar.getClass())).toString());
        }

        @NotNull
        public static nm.d p(@NotNull b bVar, @NotNull n nVar) {
            if (nVar instanceof kotlin.reflect.jvm.internal.impl.types.f1) {
                return tm.c.m((e) ((kotlin.reflect.jvm.internal.impl.types.f1) nVar).n());
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + nVar + ", " + n0.b(nVar.getClass())).toString());
        }

        @NotNull
        public static i p0(@NotNull b bVar, @NotNull i iVar, boolean z10) {
            if (iVar instanceof dn.k) {
                return bVar.b((dn.k) iVar, z10);
            }
            if (iVar instanceof g) {
                g gVar = (g) iVar;
                return bVar.U(bVar.b(bVar.g(gVar), z10), bVar.b(bVar.e(gVar), z10));
            }
            throw new IllegalStateException("sealed".toString());
        }

        @NotNull
        public static o q(@NotNull b bVar, @NotNull n nVar, int i10) {
            if (nVar instanceof kotlin.reflect.jvm.internal.impl.types.f1) {
                return ((kotlin.reflect.jvm.internal.impl.types.f1) nVar).getParameters().get(i10);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + nVar + ", " + n0.b(nVar.getClass())).toString());
        }

        @NotNull
        public static dn.k q0(@NotNull b bVar, @NotNull dn.k kVar, boolean z10) {
            if (kVar instanceof o0) {
                return ((o0) kVar).R0(z10);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + kVar + ", " + n0.b(kVar.getClass())).toString());
        }

        @NotNull
        public static List<o> r(@NotNull b bVar, @NotNull n nVar) {
            if (nVar instanceof kotlin.reflect.jvm.internal.impl.types.f1) {
                return ((kotlin.reflect.jvm.internal.impl.types.f1) nVar).getParameters();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + nVar + ", " + n0.b(nVar.getClass())).toString());
        }

        public static ml.i s(@NotNull b bVar, @NotNull n nVar) {
            if (nVar instanceof kotlin.reflect.jvm.internal.impl.types.f1) {
                return h.P((e) ((kotlin.reflect.jvm.internal.impl.types.f1) nVar).n());
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + nVar + ", " + n0.b(nVar.getClass())).toString());
        }

        public static ml.i t(@NotNull b bVar, @NotNull n nVar) {
            if (nVar instanceof kotlin.reflect.jvm.internal.impl.types.f1) {
                return h.S((e) ((kotlin.reflect.jvm.internal.impl.types.f1) nVar).n());
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + nVar + ", " + n0.b(nVar.getClass())).toString());
        }

        @NotNull
        public static i u(@NotNull b bVar, @NotNull o oVar) {
            if (oVar instanceof f1) {
                return en.a.j((f1) oVar);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + oVar + ", " + n0.b(oVar.getClass())).toString());
        }

        @NotNull
        public static i v(@NotNull b bVar, @NotNull m mVar) {
            if (mVar instanceof j1) {
                return ((j1) mVar).getType().N0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + mVar + ", " + n0.b(mVar.getClass())).toString());
        }

        public static o w(@NotNull b bVar, @NotNull t tVar) {
            if (tVar instanceof m) {
                return ((m) tVar).a();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + tVar + ", " + n0.b(tVar.getClass())).toString());
        }

        public static o x(@NotNull b bVar, @NotNull n nVar) {
            if (nVar instanceof kotlin.reflect.jvm.internal.impl.types.f1) {
                pl.h n10 = ((kotlin.reflect.jvm.internal.impl.types.f1) nVar).n();
                if (n10 instanceof f1) {
                    return (f1) n10;
                }
                return null;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + nVar + ", " + n0.b(nVar.getClass())).toString());
        }

        public static i y(@NotNull b bVar, @NotNull i iVar) {
            if (iVar instanceof g0) {
                return pm.g.g((g0) iVar);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + iVar + ", " + n0.b(iVar.getClass())).toString());
        }

        @NotNull
        public static List<i> z(@NotNull b bVar, @NotNull o oVar) {
            if (oVar instanceof f1) {
                return ((f1) oVar).getUpperBounds();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + oVar + ", " + n0.b(oVar.getClass())).toString());
        }
    }

    @NotNull
    i U(@NotNull dn.k kVar, @NotNull dn.k kVar2);

    boolean a(@NotNull dn.k kVar);

    @NotNull
    dn.k b(@NotNull dn.k kVar, boolean z10);

    @NotNull
    n c(@NotNull dn.k kVar);

    d d(@NotNull dn.k kVar);

    @NotNull
    dn.k e(@NotNull g gVar);

    dn.k f(@NotNull i iVar);

    @NotNull
    dn.k g(@NotNull g gVar);
}
