package kotlin.reflect.jvm.internal.impl.renderer;

import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import kotlin.reflect.jvm.internal.impl.renderer.c;
import kotlin.reflect.jvm.internal.impl.types.a0;
import kotlin.reflect.jvm.internal.impl.types.error.i;
import kotlin.reflect.jvm.internal.impl.types.f0;
import kotlin.reflect.jvm.internal.impl.types.g0;
import kotlin.reflect.jvm.internal.impl.types.i0;
import kotlin.reflect.jvm.internal.impl.types.o0;
import kotlin.reflect.jvm.internal.impl.types.r1;
import kotlin.reflect.jvm.internal.impl.types.u1;
import kotlin.reflect.jvm.internal.impl.types.v1;
import kotlin.reflect.jvm.internal.impl.types.w1;
import ml.k;
import org.jetbrains.annotations.NotNull;
import pl.b;
import pl.d0;
import pl.e0;
import pl.e1;
import pl.f1;
import pl.g1;
import pl.h0;
import pl.j1;
import pl.k0;
import pl.k1;
import pl.l;
import pl.l0;
import pl.o;
import pl.p;
import pl.q0;
import pl.s0;
import pl.t0;
import pl.u;
import pl.u0;
import pl.v0;
import pl.w;
import pl.w0;
import pl.x0;
import pl.y;
import rm.q;
import sk.m;
import sk.r;

public final class d extends c implements f {
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private final g f42816l;
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    private final m f42817m = o.a(new C0788d(this));

    private final class a implements o<Unit, StringBuilder> {

        /* renamed from: kotlin.reflect.jvm.internal.impl.renderer.d$a$a  reason: collision with other inner class name */
        public /* synthetic */ class C0787a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f42819a;

            /* JADX WARNING: Can't wrap try/catch for region: R(9:0|1|2|3|4|5|6|7|9) */
            /* JADX WARNING: Failed to process nested try/catch */
            /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
            /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
            static {
                /*
                    kotlin.reflect.jvm.internal.impl.renderer.l[] r0 = kotlin.reflect.jvm.internal.impl.renderer.l.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    kotlin.reflect.jvm.internal.impl.renderer.l r1 = kotlin.reflect.jvm.internal.impl.renderer.l.PRETTY     // Catch:{ NoSuchFieldError -> 0x0010 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                    r2 = 1
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
                L_0x0010:
                    kotlin.reflect.jvm.internal.impl.renderer.l r1 = kotlin.reflect.jvm.internal.impl.renderer.l.DEBUG     // Catch:{ NoSuchFieldError -> 0x0019 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                    r2 = 2
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
                L_0x0019:
                    kotlin.reflect.jvm.internal.impl.renderer.l r1 = kotlin.reflect.jvm.internal.impl.renderer.l.NONE     // Catch:{ NoSuchFieldError -> 0x0022 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                    r2 = 3
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
                L_0x0022:
                    f42819a = r0
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.renderer.d.a.C0787a.<clinit>():void");
            }
        }

        public a() {
        }

        private final void t(t0 t0Var, StringBuilder sb2, String str) {
            int i10 = C0787a.f42819a[d.this.l0().ordinal()];
            if (i10 == 1) {
                d.this.R0(t0Var, sb2);
                sb2.append(str + " for ");
                d.this.A1(t0Var.T(), sb2);
            } else if (i10 == 2) {
                p(t0Var, sb2);
            }
        }

        public void A(@NotNull j1 j1Var, @NotNull StringBuilder sb2) {
            d.this.S1(j1Var, true, sb2, true);
        }

        public /* bridge */ /* synthetic */ Object a(y yVar, Object obj) {
            p(yVar, (StringBuilder) obj);
            return Unit.f39065a;
        }

        public /* bridge */ /* synthetic */ Object b(q0 q0Var, Object obj) {
            s(q0Var, (StringBuilder) obj);
            return Unit.f39065a;
        }

        public /* bridge */ /* synthetic */ Object c(v0 v0Var, Object obj) {
            v(v0Var, (StringBuilder) obj);
            return Unit.f39065a;
        }

        public /* bridge */ /* synthetic */ Object d(u0 u0Var, Object obj) {
            u(u0Var, (StringBuilder) obj);
            return Unit.f39065a;
        }

        public /* bridge */ /* synthetic */ Object e(e1 e1Var, Object obj) {
            y(e1Var, (StringBuilder) obj);
            return Unit.f39065a;
        }

        public /* bridge */ /* synthetic */ Object f(f1 f1Var, Object obj) {
            z(f1Var, (StringBuilder) obj);
            return Unit.f39065a;
        }

        public /* bridge */ /* synthetic */ Object g(l0 l0Var, Object obj) {
            r(l0Var, (StringBuilder) obj);
            return Unit.f39065a;
        }

        public /* bridge */ /* synthetic */ Object h(pl.e eVar, Object obj) {
            n(eVar, (StringBuilder) obj);
            return Unit.f39065a;
        }

        public /* bridge */ /* synthetic */ Object i(l lVar, Object obj) {
            o(lVar, (StringBuilder) obj);
            return Unit.f39065a;
        }

        public /* bridge */ /* synthetic */ Object j(x0 x0Var, Object obj) {
            x(x0Var, (StringBuilder) obj);
            return Unit.f39065a;
        }

        public /* bridge */ /* synthetic */ Object k(j1 j1Var, Object obj) {
            A(j1Var, (StringBuilder) obj);
            return Unit.f39065a;
        }

        public /* bridge */ /* synthetic */ Object l(h0 h0Var, Object obj) {
            q(h0Var, (StringBuilder) obj);
            return Unit.f39065a;
        }

        public /* bridge */ /* synthetic */ Object m(w0 w0Var, Object obj) {
            w(w0Var, (StringBuilder) obj);
            return Unit.f39065a;
        }

        public void n(@NotNull pl.e eVar, @NotNull StringBuilder sb2) {
            d.this.X0(eVar, sb2);
        }

        public void o(@NotNull l lVar, @NotNull StringBuilder sb2) {
            d.this.c1(lVar, sb2);
        }

        public void p(@NotNull y yVar, @NotNull StringBuilder sb2) {
            d.this.i1(yVar, sb2);
        }

        public void q(@NotNull h0 h0Var, @NotNull StringBuilder sb2) {
            d.this.s1(h0Var, sb2, true);
        }

        public void r(@NotNull l0 l0Var, @NotNull StringBuilder sb2) {
            d.this.w1(l0Var, sb2);
        }

        public void s(@NotNull q0 q0Var, @NotNull StringBuilder sb2) {
            d.this.y1(q0Var, sb2);
        }

        public void u(@NotNull u0 u0Var, @NotNull StringBuilder sb2) {
            d.this.A1(u0Var, sb2);
        }

        public void v(@NotNull v0 v0Var, @NotNull StringBuilder sb2) {
            t(v0Var, sb2, "getter");
        }

        public void w(@NotNull w0 w0Var, @NotNull StringBuilder sb2) {
            t(w0Var, sb2, "setter");
        }

        public void x(@NotNull x0 x0Var, @NotNull StringBuilder sb2) {
            sb2.append(x0Var.getName());
        }

        public void y(@NotNull e1 e1Var, @NotNull StringBuilder sb2) {
            d.this.I1(e1Var, sb2);
        }

        public void z(@NotNull f1 f1Var, @NotNull StringBuilder sb2) {
            d.this.N1(f1Var, sb2, true);
        }
    }

    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f42820a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ int[] f42821b;

        /* JADX WARNING: Can't wrap try/catch for region: R(13:0|(2:1|2)|3|(2:5|6)|7|9|10|11|12|13|14|15|17) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x002a */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0032 */
        static {
            /*
                kotlin.reflect.jvm.internal.impl.renderer.m[] r0 = kotlin.reflect.jvm.internal.impl.renderer.m.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                r1 = 1
                kotlin.reflect.jvm.internal.impl.renderer.m r2 = kotlin.reflect.jvm.internal.impl.renderer.m.PLAIN     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                r2 = 2
                kotlin.reflect.jvm.internal.impl.renderer.m r3 = kotlin.reflect.jvm.internal.impl.renderer.m.HTML     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r0[r3] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                f42820a = r0
                kotlin.reflect.jvm.internal.impl.renderer.k[] r0 = kotlin.reflect.jvm.internal.impl.renderer.k.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                kotlin.reflect.jvm.internal.impl.renderer.k r3 = kotlin.reflect.jvm.internal.impl.renderer.k.ALL     // Catch:{ NoSuchFieldError -> 0x002a }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x002a }
                r0[r3] = r1     // Catch:{ NoSuchFieldError -> 0x002a }
            L_0x002a:
                kotlin.reflect.jvm.internal.impl.renderer.k r1 = kotlin.reflect.jvm.internal.impl.renderer.k.ONLY_NON_SYNTHESIZED     // Catch:{ NoSuchFieldError -> 0x0032 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0032 }
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0032 }
            L_0x0032:
                kotlin.reflect.jvm.internal.impl.renderer.k r1 = kotlin.reflect.jvm.internal.impl.renderer.k.NONE     // Catch:{ NoSuchFieldError -> 0x003b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003b }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003b }
            L_0x003b:
                f42821b = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.renderer.d.b.<clinit>():void");
        }
    }

    static final class c extends t implements Function1<kotlin.reflect.jvm.internal.impl.types.j1, CharSequence> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ d f42822l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(d dVar) {
            super(1);
            this.f42822l = dVar;
        }

        @NotNull
        /* renamed from: a */
        public final CharSequence invoke(@NotNull kotlin.reflect.jvm.internal.impl.types.j1 j1Var) {
            if (j1Var.a()) {
                return StyleConstants.SpecialSymbols.WILD_CARD;
            }
            String w10 = this.f42822l.w(j1Var.getType());
            if (j1Var.b() == v1.INVARIANT) {
                return w10;
            }
            return j1Var.b() + ' ' + w10;
        }
    }

    /* renamed from: kotlin.reflect.jvm.internal.impl.renderer.d$d  reason: collision with other inner class name */
    static final class C0788d extends t implements Function0<d> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ d f42823l;

        /* renamed from: kotlin.reflect.jvm.internal.impl.renderer.d$d$a */
        static final class a extends t implements Function1<f, Unit> {

            /* renamed from: l  reason: collision with root package name */
            public static final a f42824l = new a();

            a() {
                super(1);
            }

            public final void a(@NotNull f fVar) {
                fVar.k(u0.l(fVar.h(), r.m(k.a.C, k.a.D)));
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((f) obj);
                return Unit.f39065a;
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        C0788d(d dVar) {
            super(0);
            this.f42823l = dVar;
        }

        @NotNull
        /* renamed from: b */
        public final d invoke() {
            return (d) this.f42823l.y(a.f42824l);
        }
    }

    static final class e extends t implements Function1<rm.g<?>, CharSequence> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ d f42825l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(d dVar) {
            super(1);
            this.f42825l = dVar;
        }

        @NotNull
        /* renamed from: a */
        public final CharSequence invoke(@NotNull rm.g<?> gVar) {
            return this.f42825l.b1(gVar);
        }
    }

    static final class f extends t implements Function1<j1, CharSequence> {

        /* renamed from: l  reason: collision with root package name */
        public static final f f42826l = new f();

        f() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final CharSequence invoke(j1 j1Var) {
            return "";
        }
    }

    static final class g extends t implements Function1<g0, CharSequence> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ d f42827l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        g(d dVar) {
            super(1);
            this.f42827l = dVar;
        }

        @NotNull
        /* renamed from: a */
        public final CharSequence invoke(g0 g0Var) {
            return this.f42827l.w(g0Var);
        }
    }

    static final class h extends t implements Function1<g0, Object> {

        /* renamed from: l  reason: collision with root package name */
        public static final h f42828l = new h();

        h() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final Object invoke(@NotNull g0 g0Var) {
            return g0Var instanceof kotlin.reflect.jvm.internal.impl.types.v0 ? ((kotlin.reflect.jvm.internal.impl.types.v0) g0Var).T0() : g0Var;
        }
    }

    public d(@NotNull g gVar) {
        this.f42816l = gVar;
        gVar.k0();
    }

    /* access modifiers changed from: private */
    public final void A1(u0 u0Var, StringBuilder sb2) {
        boolean z10;
        if (!y0()) {
            if (!x0()) {
                B1(u0Var, sb2);
                d1(u0Var.v0(), sb2);
                V1(u0Var.getVisibility(), sb2);
                boolean z11 = false;
                if (!e0().contains(e.CONST) || !u0Var.Z()) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                r1(sb2, z10, "const");
                n1(u0Var, sb2);
                q1(u0Var, sb2);
                v1(u0Var, sb2);
                if (e0().contains(e.LATEINIT) && u0Var.w0()) {
                    z11 = true;
                }
                r1(sb2, z11, "lateinit");
                m1(u0Var, sb2);
            }
            R1(this, u0Var, sb2, false, 4, (Object) null);
            P1(u0Var.getTypeParameters(), sb2, true);
            C1(u0Var, sb2);
        }
        s1(u0Var, sb2, true);
        sb2.append(": ");
        sb2.append(w(u0Var.getType()));
        D1(u0Var, sb2);
        k1(u0Var, sb2);
        W1(u0Var.getTypeParameters(), sb2);
    }

    private final void B1(u0 u0Var, StringBuilder sb2) {
        if (e0().contains(e.ANNOTATIONS)) {
            V0(this, sb2, u0Var, (kotlin.reflect.jvm.internal.impl.descriptors.annotations.e) null, 2, (Object) null);
            w u02 = u0Var.u0();
            if (u02 != null) {
                U0(sb2, u02, kotlin.reflect.jvm.internal.impl.descriptors.annotations.e.FIELD);
            }
            w N = u0Var.N();
            if (N != null) {
                U0(sb2, N, kotlin.reflect.jvm.internal.impl.descriptors.annotations.e.PROPERTY_DELEGATE_FIELD);
            }
            if (l0() == l.NONE) {
                v0 d10 = u0Var.d();
                if (d10 != null) {
                    U0(sb2, d10, kotlin.reflect.jvm.internal.impl.descriptors.annotations.e.PROPERTY_GETTER);
                }
                w0 g10 = u0Var.g();
                if (g10 != null) {
                    U0(sb2, g10, kotlin.reflect.jvm.internal.impl.descriptors.annotations.e.PROPERTY_SETTER);
                    U0(sb2, (j1) z.H0(g10.h()), kotlin.reflect.jvm.internal.impl.descriptors.annotations.e.SETTER_PARAMETER);
                }
            }
        }
    }

    private final void C1(pl.a aVar, StringBuilder sb2) {
        x0 L = aVar.L();
        if (L != null) {
            U0(sb2, L, kotlin.reflect.jvm.internal.impl.descriptors.annotations.e.RECEIVER);
            sb2.append(g1(L.getType()));
            sb2.append(".");
        }
    }

    private final void D1(pl.a aVar, StringBuilder sb2) {
        x0 L;
        if (m0() && (L = aVar.L()) != null) {
            sb2.append(" on ");
            sb2.append(w(L.getType()));
        }
    }

    private final void E1(StringBuilder sb2, o0 o0Var) {
        if (Intrinsics.a(o0Var, r1.f43126b) || r1.k(o0Var)) {
            sb2.append("???");
        } else if (kotlin.reflect.jvm.internal.impl.types.error.k.o(o0Var)) {
            if (B0()) {
                sb2.append(f1(((i) o0Var.K0()).c(0)));
            } else {
                sb2.append("???");
            }
        } else if (i0.a(o0Var)) {
            e1(sb2, o0Var);
        } else if (X1(o0Var)) {
            j1(sb2, o0Var);
        } else {
            e1(sb2, o0Var);
        }
    }

    private final void F1(StringBuilder sb2) {
        int length = sb2.length();
        if (length == 0 || sb2.charAt(length - 1) != ' ') {
            sb2.append(' ');
        }
    }

    private final void G1(pl.e eVar, StringBuilder sb2) {
        if (!I0() && !ml.h.n0(eVar.n())) {
            Collection<g0> i10 = eVar.i().i();
            if (i10.isEmpty()) {
                return;
            }
            if (i10.size() != 1 || !ml.h.b0(i10.iterator().next())) {
                F1(sb2);
                sb2.append(": ");
                Appendable unused = z.p0(i10, sb2, ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new g(this), 60, (Object) null);
            }
        }
    }

    private final void H1(y yVar, StringBuilder sb2) {
        r1(sb2, yVar.isSuspend(), "suspend");
    }

    /* access modifiers changed from: private */
    public final void I1(e1 e1Var, StringBuilder sb2) {
        V0(this, sb2, e1Var, (kotlin.reflect.jvm.internal.impl.descriptors.annotations.e) null, 2, (Object) null);
        V1(e1Var.getVisibility(), sb2);
        n1(e1Var, sb2);
        sb2.append(l1("typealias"));
        sb2.append(StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX);
        s1(e1Var, sb2, true);
        P1(e1Var.o(), sb2, false);
        W0(e1Var, sb2);
        sb2.append(" = ");
        sb2.append(w(e1Var.s0()));
    }

    private final String K0() {
        return O(">");
    }

    private final void L(StringBuilder sb2, pl.m mVar) {
        pl.m b10;
        String str;
        String name;
        if (!(mVar instanceof l0) && !(mVar instanceof q0) && (b10 = mVar.b()) != null && !(b10 instanceof h0)) {
            sb2.append(StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX);
            sb2.append(o1("defined in"));
            sb2.append(StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX);
            nm.d m10 = pm.e.m(b10);
            if (m10.e()) {
                str = "root package";
            } else {
                str = u(m10);
            }
            sb2.append(str);
            if (G0() && (b10 instanceof l0) && (mVar instanceof p) && (name = ((p) mVar).getSource().b().getName()) != null) {
                sb2.append(StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX);
                sb2.append(o1("in file"));
                sb2.append(StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX);
                sb2.append(name);
            }
        }
    }

    private final boolean L0(g0 g0Var) {
        return ml.g.q(g0Var) || !g0Var.getAnnotations().isEmpty();
    }

    private final void L1(StringBuilder sb2, g0 g0Var, kotlin.reflect.jvm.internal.impl.types.f1 f1Var) {
        s0 a10 = g1.a(g0Var);
        if (a10 == null) {
            sb2.append(K1(f1Var));
            sb2.append(J1(g0Var.I0()));
            return;
        }
        z1(sb2, a10);
    }

    private final void M(StringBuilder sb2, List<? extends kotlin.reflect.jvm.internal.impl.types.j1> list) {
        Appendable unused = z.p0(list, sb2, ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new c(this), 60, (Object) null);
    }

    private final e0 M0(d0 d0Var) {
        pl.e eVar;
        if (!(d0Var instanceof pl.e)) {
            pl.m b10 = d0Var.b();
            if (b10 instanceof pl.e) {
                eVar = (pl.e) b10;
            } else {
                eVar = null;
            }
            if (eVar == null) {
                return e0.FINAL;
            }
            if (!(d0Var instanceof pl.b)) {
                return e0.FINAL;
            }
            pl.b bVar = (pl.b) d0Var;
            if ((!bVar.e().isEmpty()) && eVar.q() != e0.FINAL) {
                return e0.OPEN;
            }
            if (eVar.getKind() != pl.f.INTERFACE || Intrinsics.a(bVar.getVisibility(), pl.t.f45534a)) {
                return e0.FINAL;
            }
            e0 q10 = bVar.q();
            e0 e0Var = e0.ABSTRACT;
            if (q10 == e0Var) {
                return e0Var;
            }
            return e0.OPEN;
        } else if (((pl.e) d0Var).getKind() == pl.f.INTERFACE) {
            return e0.ABSTRACT;
        } else {
            return e0.FINAL;
        }
    }

    static /* synthetic */ void M1(d dVar, StringBuilder sb2, g0 g0Var, kotlin.reflect.jvm.internal.impl.types.f1 f1Var, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            f1Var = g0Var.K0();
        }
        dVar.L1(sb2, g0Var, f1Var);
    }

    private final String N() {
        int i10 = b.f42820a[z0().ordinal()];
        if (i10 == 1) {
            return O("->");
        }
        if (i10 == 2) {
            return "&rarr;";
        }
        throw new r();
    }

    private final boolean N0(kotlin.reflect.jvm.internal.impl.descriptors.annotations.c cVar) {
        return Intrinsics.a(cVar.f(), k.a.E);
    }

    /* access modifiers changed from: private */
    public final void N1(f1 f1Var, StringBuilder sb2, boolean z10) {
        boolean z11;
        if (z10) {
            sb2.append(O0());
        }
        if (E0()) {
            sb2.append("/*");
            sb2.append(f1Var.getIndex());
            sb2.append("*/ ");
        }
        r1(sb2, f1Var.v(), "reified");
        String label = f1Var.k().getLabel();
        boolean z12 = true;
        if (label.length() > 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        r1(sb2, z11, label);
        V0(this, sb2, f1Var, (kotlin.reflect.jvm.internal.impl.descriptors.annotations.e) null, 2, (Object) null);
        s1(f1Var, sb2, z10);
        int size = f1Var.getUpperBounds().size();
        if ((size > 1 && !z10) || size == 1) {
            g0 next = f1Var.getUpperBounds().iterator().next();
            if (!ml.h.j0(next)) {
                sb2.append(" : ");
                sb2.append(w(next));
            }
        } else if (z10) {
            for (g0 next2 : f1Var.getUpperBounds()) {
                if (!ml.h.j0(next2)) {
                    if (z12) {
                        sb2.append(" : ");
                    } else {
                        sb2.append(" & ");
                    }
                    sb2.append(w(next2));
                    z12 = false;
                }
            }
        }
        if (z10) {
            sb2.append(K0());
        }
    }

    private final String O(String str) {
        return z0().escape(str);
    }

    private final String O0() {
        return O("<");
    }

    private final void O1(StringBuilder sb2, List<? extends f1> list) {
        Iterator<? extends f1> it = list.iterator();
        while (it.hasNext()) {
            N1((f1) it.next(), sb2, false);
            if (it.hasNext()) {
                sb2.append(", ");
            }
        }
    }

    private final boolean P0(pl.b bVar) {
        return !bVar.e().isEmpty();
    }

    private final void P1(List<? extends f1> list, StringBuilder sb2, boolean z10) {
        if (!J0() && (!list.isEmpty())) {
            sb2.append(O0());
            O1(sb2, list);
            sb2.append(K0());
            if (z10) {
                sb2.append(StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX);
            }
        }
    }

    private final void Q0(StringBuilder sb2, kotlin.reflect.jvm.internal.impl.types.a aVar) {
        m z02 = z0();
        m mVar = m.HTML;
        if (z02 == mVar) {
            sb2.append("<font color=\"808080\"><i>");
        }
        sb2.append(" /* = ");
        u1(sb2, aVar.F());
        sb2.append(" */");
        if (z0() == mVar) {
            sb2.append("</i></font>");
        }
    }

    private final void Q1(k1 k1Var, StringBuilder sb2, boolean z10) {
        String str;
        if (z10 || !(k1Var instanceof j1)) {
            if (k1Var.K()) {
                str = "var";
            } else {
                str = "val";
            }
            sb2.append(l1(str));
            sb2.append(StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX);
        }
    }

    /* access modifiers changed from: private */
    public final void R0(t0 t0Var, StringBuilder sb2) {
        n1(t0Var, sb2);
    }

    static /* synthetic */ void R1(d dVar, k1 k1Var, StringBuilder sb2, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        dVar.Q1(k1Var, sb2, z10);
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x003c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void S0(pl.y r6, java.lang.StringBuilder r7) {
        /*
            r5 = this;
            boolean r0 = r6.isOperator()
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L_0x0035
            java.util.Collection r0 = r6.e()
            boolean r3 = r0.isEmpty()
            if (r3 == 0) goto L_0x0014
        L_0x0012:
            r0 = 1
            goto L_0x002b
        L_0x0014:
            java.util.Iterator r0 = r0.iterator()
        L_0x0018:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L_0x0012
            java.lang.Object r3 = r0.next()
            pl.y r3 = (pl.y) r3
            boolean r3 = r3.isOperator()
            if (r3 == 0) goto L_0x0018
            r0 = 0
        L_0x002b:
            if (r0 != 0) goto L_0x0033
            boolean r0 = r5.Q()
            if (r0 == 0) goto L_0x0035
        L_0x0033:
            r0 = 1
            goto L_0x0036
        L_0x0035:
            r0 = 0
        L_0x0036:
            boolean r3 = r6.isInfix()
            if (r3 == 0) goto L_0x0068
            java.util.Collection r3 = r6.e()
            boolean r4 = r3.isEmpty()
            if (r4 == 0) goto L_0x0048
        L_0x0046:
            r3 = 1
            goto L_0x005f
        L_0x0048:
            java.util.Iterator r3 = r3.iterator()
        L_0x004c:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x0046
            java.lang.Object r4 = r3.next()
            pl.y r4 = (pl.y) r4
            boolean r4 = r4.isInfix()
            if (r4 == 0) goto L_0x004c
            r3 = 0
        L_0x005f:
            if (r3 != 0) goto L_0x0067
            boolean r3 = r5.Q()
            if (r3 == 0) goto L_0x0068
        L_0x0067:
            r1 = 1
        L_0x0068:
            boolean r2 = r6.B()
            java.lang.String r3 = "tailrec"
            r5.r1(r7, r2, r3)
            r5.H1(r6, r7)
            boolean r6 = r6.isInline()
            java.lang.String r2 = "inline"
            r5.r1(r7, r6, r2)
            java.lang.String r6 = "infix"
            r5.r1(r7, r1, r6)
            java.lang.String r6 = "operator"
            r5.r1(r7, r0, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.renderer.d.S0(pl.y, java.lang.StringBuilder):void");
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x008e, code lost:
        if (r11 != false) goto L_0x0092;
     */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0068  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x007f  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0094  */
    /* JADX WARNING: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void S1(pl.j1 r10, boolean r11, java.lang.StringBuilder r12, boolean r13) {
        /*
            r9 = this;
            if (r13 == 0) goto L_0x0010
            java.lang.String r0 = "value-parameter"
            java.lang.String r0 = r9.l1(r0)
            r12.append(r0)
            java.lang.String r0 = " "
            r12.append(r0)
        L_0x0010:
            boolean r0 = r9.E0()
            if (r0 == 0) goto L_0x0027
            java.lang.String r0 = "/*"
            r12.append(r0)
            int r0 = r10.getIndex()
            r12.append(r0)
            java.lang.String r0 = "*/ "
            r12.append(r0)
        L_0x0027:
            r4 = 0
            r5 = 2
            r6 = 0
            r1 = r9
            r2 = r12
            r3 = r10
            V0(r1, r2, r3, r4, r5, r6)
            boolean r0 = r10.q0()
            java.lang.String r1 = "crossinline"
            r9.r1(r12, r0, r1)
            boolean r0 = r10.o0()
            java.lang.String r1 = "noinline"
            r9.r1(r12, r0, r1)
            boolean r0 = r9.t0()
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x0065
            pl.a r0 = r10.b()
            boolean r3 = r0 instanceof pl.d
            if (r3 == 0) goto L_0x0055
            pl.d r0 = (pl.d) r0
            goto L_0x0056
        L_0x0055:
            r0 = 0
        L_0x0056:
            if (r0 == 0) goto L_0x0060
            boolean r0 = r0.a0()
            if (r0 != r1) goto L_0x0060
            r0 = 1
            goto L_0x0061
        L_0x0060:
            r0 = 0
        L_0x0061:
            if (r0 == 0) goto L_0x0065
            r8 = 1
            goto L_0x0066
        L_0x0065:
            r8 = 0
        L_0x0066:
            if (r8 == 0) goto L_0x0071
            boolean r0 = r9.P()
            java.lang.String r3 = "actual"
            r9.r1(r12, r0, r3)
        L_0x0071:
            r3 = r9
            r4 = r10
            r5 = r11
            r6 = r12
            r7 = r13
            r3.U1(r4, r5, r6, r7, r8)
            kotlin.jvm.functions.Function1 r11 = r9.V()
            if (r11 == 0) goto L_0x0091
            boolean r11 = r9.i()
            if (r11 == 0) goto L_0x008a
            boolean r11 = r10.y0()
            goto L_0x008e
        L_0x008a:
            boolean r11 = tm.c.c(r10)
        L_0x008e:
            if (r11 == 0) goto L_0x0091
            goto L_0x0092
        L_0x0091:
            r1 = 0
        L_0x0092:
            if (r1 == 0) goto L_0x00b2
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.String r13 = " = "
            r11.append(r13)
            kotlin.jvm.functions.Function1 r13 = r9.V()
            java.lang.Object r10 = r13.invoke(r10)
            java.lang.String r10 = (java.lang.String) r10
            r11.append(r10)
            java.lang.String r10 = r11.toString()
            r12.append(r10)
        L_0x00b2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.renderer.d.S1(pl.j1, boolean, java.lang.StringBuilder, boolean):void");
    }

    private final List<String> T0(kotlin.reflect.jvm.internal.impl.descriptors.annotations.c cVar) {
        pl.e eVar;
        String str;
        pl.d C;
        List<j1> h10;
        Map<nm.f, rm.g<?>> a10 = cVar.a();
        List list = null;
        if (q0()) {
            eVar = tm.c.i(cVar);
        } else {
            eVar = null;
        }
        if (!(eVar == null || (C = eVar.C()) == null || (h10 = C.h()) == null)) {
            ArrayList<j1> arrayList = new ArrayList<>();
            for (T next : h10) {
                if (((j1) next).y0()) {
                    arrayList.add(next);
                }
            }
            ArrayList arrayList2 = new ArrayList(s.u(arrayList, 10));
            for (j1 name : arrayList) {
                arrayList2.add(name.getName());
            }
            list = arrayList2;
        }
        if (list == null) {
            list = r.j();
        }
        ArrayList<nm.f> arrayList3 = new ArrayList<>();
        for (Object next2 : list) {
            if (!a10.containsKey((nm.f) next2)) {
                arrayList3.add(next2);
            }
        }
        ArrayList arrayList4 = new ArrayList(s.u(arrayList3, 10));
        for (nm.f c10 : arrayList3) {
            arrayList4.add(c10.c() + " = ...");
        }
        Set<Map.Entry<nm.f, rm.g<?>>> entrySet = a10.entrySet();
        ArrayList arrayList5 = new ArrayList(s.u(entrySet, 10));
        for (Map.Entry entry : entrySet) {
            nm.f fVar = (nm.f) entry.getKey();
            rm.g gVar = (rm.g) entry.getValue();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(fVar.c());
            sb2.append(" = ");
            if (!list.contains(fVar)) {
                str = b1(gVar);
            } else {
                str = "...";
            }
            sb2.append(str);
            arrayList5.add(sb2.toString());
        }
        return z.K0(z.C0(arrayList4, arrayList5));
    }

    private final void T1(Collection<? extends j1> collection, boolean z10, StringBuilder sb2) {
        boolean Y1 = Y1(z10);
        int size = collection.size();
        D0().b(size, sb2);
        int i10 = 0;
        for (j1 j1Var : collection) {
            D0().a(j1Var, i10, size, sb2);
            S1(j1Var, Y1, sb2, false);
            D0().c(j1Var, i10, size, sb2);
            i10++;
        }
        D0().d(size, sb2);
    }

    private final void U0(StringBuilder sb2, kotlin.reflect.jvm.internal.impl.descriptors.annotations.a aVar, kotlin.reflect.jvm.internal.impl.descriptors.annotations.e eVar) {
        Set<nm.c> set;
        if (e0().contains(e.ANNOTATIONS)) {
            if (aVar instanceof g0) {
                set = h();
            } else {
                set = X();
            }
            Function1<kotlin.reflect.jvm.internal.impl.descriptors.annotations.c, Boolean> R = R();
            for (kotlin.reflect.jvm.internal.impl.descriptors.annotations.c cVar : aVar.getAnnotations()) {
                if (!z.X(set, cVar.f()) && !N0(cVar)) {
                    if (R == null || R.invoke(cVar).booleanValue()) {
                        sb2.append(r(cVar, eVar));
                        if (W()) {
                            sb2.append(10);
                        } else {
                            sb2.append(StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX);
                        }
                    }
                }
            }
        }
    }

    private final void U1(k1 k1Var, boolean z10, StringBuilder sb2, boolean z11, boolean z12) {
        j1 j1Var;
        g0 g0Var;
        boolean z13;
        g0 type = k1Var.getType();
        g0 g0Var2 = null;
        if (k1Var instanceof j1) {
            j1Var = (j1) k1Var;
        } else {
            j1Var = null;
        }
        if (j1Var != null) {
            g0Var2 = j1Var.t0();
        }
        if (g0Var2 == null) {
            g0Var = type;
        } else {
            g0Var = g0Var2;
        }
        if (g0Var2 != null) {
            z13 = true;
        } else {
            z13 = false;
        }
        r1(sb2, z13, "vararg");
        if (z12 || (z11 && !y0())) {
            Q1(k1Var, sb2, z12);
        }
        if (z10) {
            s1(k1Var, sb2, z11);
            sb2.append(": ");
        }
        sb2.append(w(g0Var));
        k1(k1Var, sb2);
        if (E0() && g0Var2 != null) {
            sb2.append(" /*");
            sb2.append(w(type));
            sb2.append("*/");
        }
    }

    static /* synthetic */ void V0(d dVar, StringBuilder sb2, kotlin.reflect.jvm.internal.impl.descriptors.annotations.a aVar, kotlin.reflect.jvm.internal.impl.descriptors.annotations.e eVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            eVar = null;
        }
        dVar.U0(sb2, aVar, eVar);
    }

    private final boolean V1(u uVar, StringBuilder sb2) {
        if (!e0().contains(e.VISIBILITY)) {
            return false;
        }
        if (f0()) {
            uVar = uVar.f();
        }
        if (!s0() && Intrinsics.a(uVar, pl.t.f45545l)) {
            return false;
        }
        sb2.append(l1(uVar.c()));
        sb2.append(StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX);
        return true;
    }

    private final void W0(pl.i iVar, StringBuilder sb2) {
        List<f1> o10 = iVar.o();
        List<f1> parameters = iVar.i().getParameters();
        if (E0() && iVar.y() && parameters.size() > o10.size()) {
            sb2.append(" /*captured type parameters: ");
            O1(sb2, parameters.subList(o10.size(), parameters.size()));
            sb2.append("*/");
        }
    }

    private final void W1(List<? extends f1> list, StringBuilder sb2) {
        if (!J0()) {
            ArrayList arrayList = new ArrayList(0);
            for (f1 f1Var : list) {
                for (g0 w10 : z.Z(f1Var.getUpperBounds(), 1)) {
                    arrayList.add(v(f1Var.getName(), false) + " : " + w(w10));
                }
            }
            if (!arrayList.isEmpty()) {
                sb2.append(StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX);
                sb2.append(l1("where"));
                sb2.append(StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX);
                Appendable unused = z.p0(arrayList, sb2, ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 124, (Object) null);
            }
        }
    }

    /* access modifiers changed from: private */
    public final void X0(pl.e eVar, StringBuilder sb2) {
        boolean z10;
        pl.d C;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        if (eVar.getKind() == pl.f.ENUM_ENTRY) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!y0()) {
            V0(this, sb2, eVar, (kotlin.reflect.jvm.internal.impl.descriptors.annotations.e) null, 2, (Object) null);
            d1(eVar.W(), sb2);
            if (!z10) {
                V1(eVar.getVisibility(), sb2);
            }
            if (!(eVar.getKind() == pl.f.INTERFACE && eVar.q() == e0.ABSTRACT) && (!eVar.getKind().isSingleton() || eVar.q() != e0.FINAL)) {
                p1(eVar.q(), sb2, M0(eVar));
            }
            n1(eVar, sb2);
            if (!e0().contains(e.INNER) || !eVar.y()) {
                z11 = false;
            } else {
                z11 = true;
            }
            r1(sb2, z11, "inner");
            if (!e0().contains(e.DATA) || !eVar.F0()) {
                z12 = false;
            } else {
                z12 = true;
            }
            r1(sb2, z12, "data");
            if (!e0().contains(e.INLINE) || !eVar.isInline()) {
                z13 = false;
            } else {
                z13 = true;
            }
            r1(sb2, z13, "inline");
            if (!e0().contains(e.VALUE) || !eVar.h0()) {
                z14 = false;
            } else {
                z14 = true;
            }
            r1(sb2, z14, "value");
            if (!e0().contains(e.FUN) || !eVar.c0()) {
                z15 = false;
            } else {
                z15 = true;
            }
            r1(sb2, z15, "fun");
            Y0(eVar, sb2);
        }
        if (!pm.e.x(eVar)) {
            if (!y0()) {
                F1(sb2);
            }
            s1(eVar, sb2, true);
        } else {
            a1(eVar, sb2);
        }
        if (!z10) {
            List<f1> o10 = eVar.o();
            P1(o10, sb2, false);
            W0(eVar, sb2);
            if (!eVar.getKind().isSingleton() && T() && (C = eVar.C()) != null) {
                sb2.append(StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX);
                V0(this, sb2, C, (kotlin.reflect.jvm.internal.impl.descriptors.annotations.e) null, 2, (Object) null);
                V1(C.getVisibility(), sb2);
                sb2.append(l1("constructor"));
                T1(C.h(), C.e0(), sb2);
            }
            G1(eVar, sb2);
            W1(o10, sb2);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0031 A[ORIG_RETURN, RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final boolean X1(kotlin.reflect.jvm.internal.impl.types.g0 r4) {
        /*
            r3 = this;
            boolean r0 = ml.g.o(r4)
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L_0x0032
            java.util.List r4 = r4.I0()
            boolean r0 = r4 instanceof java.util.Collection
            if (r0 == 0) goto L_0x0018
            boolean r0 = r4.isEmpty()
            if (r0 == 0) goto L_0x0018
        L_0x0016:
            r4 = 1
            goto L_0x002f
        L_0x0018:
            java.util.Iterator r4 = r4.iterator()
        L_0x001c:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L_0x0016
            java.lang.Object r0 = r4.next()
            kotlin.reflect.jvm.internal.impl.types.j1 r0 = (kotlin.reflect.jvm.internal.impl.types.j1) r0
            boolean r0 = r0.a()
            if (r0 == 0) goto L_0x001c
            r4 = 0
        L_0x002f:
            if (r4 == 0) goto L_0x0032
            r1 = 1
        L_0x0032:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.renderer.d.X1(kotlin.reflect.jvm.internal.impl.types.g0):boolean");
    }

    private final d Y() {
        return (d) this.f42817m.getValue();
    }

    private final void Y0(pl.e eVar, StringBuilder sb2) {
        sb2.append(l1(c.f42793a.a(eVar)));
    }

    private final boolean Y1(boolean z10) {
        int i10 = b.f42821b[i0().ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 == 3) {
                    return false;
                }
                throw new r();
            } else if (!z10) {
                return true;
            } else {
                return false;
            }
        }
        return true;
    }

    private final void a1(pl.m mVar, StringBuilder sb2) {
        if (n0()) {
            if (y0()) {
                sb2.append("companion object");
            }
            F1(sb2);
            pl.m b10 = mVar.b();
            if (b10 != null) {
                sb2.append("of ");
                sb2.append(v(b10.getName(), false));
            }
        }
        if (E0() || !Intrinsics.a(mVar.getName(), nm.h.f44066d)) {
            if (!y0()) {
                F1(sb2);
            }
            sb2.append(v(mVar.getName(), true));
        }
    }

    /* access modifiers changed from: private */
    public final String b1(rm.g<?> gVar) {
        if (gVar instanceof rm.b) {
            return z.r0((Iterable) ((rm.b) gVar).b(), ", ", StyleConstants.SpecialSymbols.PLACEHOLDER_START, StyleConstants.SpecialSymbols.PLACEHOLDER_END, 0, (CharSequence) null, new e(this), 24, (Object) null);
        }
        if (gVar instanceof rm.a) {
            return s.C0(c.s(this, (kotlin.reflect.jvm.internal.impl.descriptors.annotations.c) ((rm.a) gVar).b(), (kotlin.reflect.jvm.internal.impl.descriptors.annotations.e) null, 2, (Object) null), StyleConstants.SpecialSymbols.STYLE_REFERENCE_PREFIX);
        }
        if (!(gVar instanceof q)) {
            return gVar.toString();
        }
        q.b bVar = (q.b) ((q) gVar).b();
        if (bVar instanceof q.b.a) {
            return ((q.b.a) bVar).a() + "::class";
        } else if (bVar instanceof q.b.C0859b) {
            q.b.C0859b bVar2 = (q.b.C0859b) bVar;
            String b10 = bVar2.b().b().b();
            for (int i10 = 0; i10 < bVar2.a(); i10++) {
                b10 = "kotlin.Array<" + b10 + '>';
            }
            return b10 + "::class";
        } else {
            throw new r();
        }
    }

    /* access modifiers changed from: private */
    public final void c1(l lVar, StringBuilder sb2) {
        boolean z10;
        boolean z11;
        pl.d C;
        boolean z12;
        V0(this, sb2, lVar, (kotlin.reflect.jvm.internal.impl.descriptors.annotations.e) null, 2, (Object) null);
        if ((this.f42816l.S() || lVar.b0().q() != e0.SEALED) && V1(lVar.getVisibility(), sb2)) {
            z10 = true;
        } else {
            z10 = false;
        }
        m1(lVar, sb2);
        if (p0() || !lVar.a0() || z10) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            sb2.append(l1("constructor"));
        }
        pl.i b10 = lVar.b();
        if (w0()) {
            if (z11) {
                sb2.append(StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX);
            }
            s1(b10, sb2, true);
            P1(lVar.getTypeParameters(), sb2, false);
        }
        T1(lVar.h(), lVar.e0(), sb2);
        if (o0() && !lVar.a0() && (b10 instanceof pl.e) && (C = ((pl.e) b10).C()) != null) {
            List<j1> h10 = C.h();
            ArrayList arrayList = new ArrayList();
            for (T next : h10) {
                j1 j1Var = (j1) next;
                if (j1Var.y0() || j1Var.t0() != null) {
                    z12 = false;
                } else {
                    z12 = true;
                }
                if (z12) {
                    arrayList.add(next);
                }
            }
            if (!arrayList.isEmpty()) {
                sb2.append(" : ");
                sb2.append(l1("this"));
                sb2.append(z.r0(arrayList, ", ", "(", ")", 0, (CharSequence) null, f.f42826l, 24, (Object) null));
            }
        }
        if (w0()) {
            W1(lVar.getTypeParameters(), sb2);
        }
    }

    private final void d1(List<? extends x0> list, StringBuilder sb2) {
        if (!list.isEmpty()) {
            sb2.append("context(");
            int i10 = 0;
            for (x0 x0Var : list) {
                int i11 = i10 + 1;
                U0(sb2, x0Var, kotlin.reflect.jvm.internal.impl.descriptors.annotations.e.RECEIVER);
                sb2.append(g1(x0Var.getType()));
                if (i10 == r.l(list)) {
                    sb2.append(") ");
                } else {
                    sb2.append(", ");
                }
                i10 = i11;
            }
        }
    }

    private final void e1(StringBuilder sb2, g0 g0Var) {
        kotlin.reflect.jvm.internal.impl.types.p pVar;
        V0(this, sb2, g0Var, (kotlin.reflect.jvm.internal.impl.descriptors.annotations.e) null, 2, (Object) null);
        o0 o0Var = null;
        if (g0Var instanceof kotlin.reflect.jvm.internal.impl.types.p) {
            pVar = (kotlin.reflect.jvm.internal.impl.types.p) g0Var;
        } else {
            pVar = null;
        }
        if (pVar != null) {
            o0Var = pVar.W0();
        }
        if (i0.a(g0Var)) {
            if (!en.a.u(g0Var) || !k0()) {
                if (!(g0Var instanceof kotlin.reflect.jvm.internal.impl.types.error.h) || d0()) {
                    sb2.append(g0Var.K0().toString());
                } else {
                    sb2.append(((kotlin.reflect.jvm.internal.impl.types.error.h) g0Var).T0());
                }
                sb2.append(J1(g0Var.I0()));
            } else {
                sb2.append(f1(kotlin.reflect.jvm.internal.impl.types.error.k.f43020a.p(g0Var)));
            }
        } else if (g0Var instanceof kotlin.reflect.jvm.internal.impl.types.v0) {
            sb2.append(((kotlin.reflect.jvm.internal.impl.types.v0) g0Var).T0().toString());
        } else if (o0Var instanceof kotlin.reflect.jvm.internal.impl.types.v0) {
            sb2.append(((kotlin.reflect.jvm.internal.impl.types.v0) o0Var).T0().toString());
        } else {
            M1(this, sb2, g0Var, (kotlin.reflect.jvm.internal.impl.types.f1) null, 2, (Object) null);
        }
        if (g0Var.L0()) {
            sb2.append("?");
        }
        if (kotlin.reflect.jvm.internal.impl.types.s0.c(g0Var)) {
            sb2.append(" & Any");
        }
    }

    private final String f1(String str) {
        int i10 = b.f42820a[z0().ordinal()];
        if (i10 == 1) {
            return str;
        }
        if (i10 == 2) {
            return "<font color=red><b>" + str + "</b></font>";
        }
        throw new r();
    }

    private final String g1(g0 g0Var) {
        String w10 = w(g0Var);
        if ((!X1(g0Var) || r1.l(g0Var)) && !(g0Var instanceof kotlin.reflect.jvm.internal.impl.types.p)) {
            return w10;
        }
        return '(' + w10 + ')';
    }

    private final String h1(List<nm.f> list) {
        return O(n.c(list));
    }

    /* access modifiers changed from: private */
    public final void i1(y yVar, StringBuilder sb2) {
        String str;
        if (!y0()) {
            if (!x0()) {
                V0(this, sb2, yVar, (kotlin.reflect.jvm.internal.impl.descriptors.annotations.e) null, 2, (Object) null);
                d1(yVar.v0(), sb2);
                V1(yVar.getVisibility(), sb2);
                q1(yVar, sb2);
                if (Z()) {
                    n1(yVar, sb2);
                }
                v1(yVar, sb2);
                if (Z()) {
                    S0(yVar, sb2);
                } else {
                    H1(yVar, sb2);
                }
                m1(yVar, sb2);
                if (E0()) {
                    if (yVar.A0()) {
                        sb2.append("/*isHiddenToOvercomeSignatureClash*/ ");
                    }
                    if (yVar.E0()) {
                        sb2.append("/*isHiddenForResolutionEverywhereBesideSupercalls*/ ");
                    }
                }
            }
            sb2.append(l1("fun"));
            sb2.append(StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX);
            P1(yVar.getTypeParameters(), sb2, true);
            C1(yVar, sb2);
        }
        s1(yVar, sb2, true);
        T1(yVar.h(), yVar.e0(), sb2);
        D1(yVar, sb2);
        g0 returnType = yVar.getReturnType();
        if (!H0() && (C0() || returnType == null || !ml.h.C0(returnType))) {
            sb2.append(": ");
            if (returnType == null) {
                str = "[NULL]";
            } else {
                str = w(returnType);
            }
            sb2.append(str);
        }
        W1(yVar.getTypeParameters(), sb2);
    }

    private final void j1(StringBuilder sb2, g0 g0Var) {
        boolean z10;
        boolean z11;
        nm.f fVar;
        boolean z12;
        int length = sb2.length();
        V0(Y(), sb2, g0Var, (kotlin.reflect.jvm.internal.impl.descriptors.annotations.e) null, 2, (Object) null);
        if (sb2.length() != length) {
            z10 = true;
        } else {
            z10 = false;
        }
        g0 j10 = ml.g.j(g0Var);
        List<g0> e10 = ml.g.e(g0Var);
        if (!e10.isEmpty()) {
            sb2.append("context(");
            for (g0 t12 : e10.subList(0, r.l(e10))) {
                t1(sb2, t12);
                sb2.append(", ");
            }
            t1(sb2, (g0) z.t0(e10));
            sb2.append(") ");
        }
        boolean q10 = ml.g.q(g0Var);
        boolean L0 = g0Var.L0();
        if (L0 || (z10 && j10 != null)) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            if (q10) {
                sb2.insert(length, '(');
            } else {
                if (z10) {
                    boolean unused = CharsKt__CharJVMKt.b(u.x1(sb2));
                    if (sb2.charAt(s.f0(sb2) - 1) != ')') {
                        sb2.insert(s.f0(sb2), "()");
                    }
                }
                sb2.append("(");
            }
        }
        r1(sb2, q10, "suspend");
        if (j10 != null) {
            if ((!X1(j10) || j10.L0()) && !L0(j10) && !(j10 instanceof kotlin.reflect.jvm.internal.impl.types.p)) {
                z12 = false;
            } else {
                z12 = true;
            }
            if (z12) {
                sb2.append("(");
            }
            t1(sb2, j10);
            if (z12) {
                sb2.append(")");
            }
            sb2.append(".");
        }
        sb2.append("(");
        if (!ml.g.m(g0Var) || g0Var.I0().size() > 1) {
            int i10 = 0;
            for (kotlin.reflect.jvm.internal.impl.types.j1 next : ml.g.l(g0Var)) {
                int i11 = i10 + 1;
                if (i10 > 0) {
                    sb2.append(", ");
                }
                if (j0()) {
                    fVar = ml.g.d(next.getType());
                } else {
                    fVar = null;
                }
                if (fVar != null) {
                    sb2.append(v(fVar, false));
                    sb2.append(": ");
                }
                sb2.append(x(next));
                i10 = i11;
            }
        } else {
            sb2.append("???");
        }
        sb2.append(") ");
        sb2.append(N());
        sb2.append(StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX);
        t1(sb2, ml.g.k(g0Var));
        if (z11) {
            sb2.append(")");
        }
        if (L0) {
            sb2.append("?");
        }
    }

    private final void k1(k1 k1Var, StringBuilder sb2) {
        rm.g<?> n02;
        if (c0() && (n02 = k1Var.n0()) != null) {
            sb2.append(" = ");
            sb2.append(O(b1(n02)));
        }
    }

    private final String l1(String str) {
        int i10 = b.f42820a[z0().ordinal()];
        if (i10 == 1) {
            return str;
        }
        if (i10 != 2) {
            throw new r();
        } else if (S()) {
            return str;
        } else {
            return "<b>" + str + "</b>";
        }
    }

    private final void m1(pl.b bVar, StringBuilder sb2) {
        if (e0().contains(e.MEMBER_KIND) && E0() && bVar.getKind() != b.a.DECLARATION) {
            sb2.append("/*");
            sb2.append(hn.a.f(bVar.getKind().name()));
            sb2.append("*/ ");
        }
    }

    private final void n1(d0 d0Var, StringBuilder sb2) {
        boolean z10;
        r1(sb2, d0Var.isExternal(), "external");
        boolean z11 = true;
        if (!e0().contains(e.EXPECT) || !d0Var.k0()) {
            z10 = false;
        } else {
            z10 = true;
        }
        r1(sb2, z10, "expect");
        if (!e0().contains(e.ACTUAL) || !d0Var.V()) {
            z11 = false;
        }
        r1(sb2, z11, "actual");
    }

    private final void p1(e0 e0Var, StringBuilder sb2, e0 e0Var2) {
        if (r0() || e0Var != e0Var2) {
            r1(sb2, e0().contains(e.MODALITY), hn.a.f(e0Var.name()));
        }
    }

    private final void q1(pl.b bVar, StringBuilder sb2) {
        if (pm.e.J(bVar) && bVar.q() == e0.FINAL) {
            return;
        }
        if (h0() != j.RENDER_OVERRIDE || bVar.q() != e0.OPEN || !P0(bVar)) {
            p1(bVar.q(), sb2, M0(bVar));
        }
    }

    private final void r1(StringBuilder sb2, boolean z10, String str) {
        if (z10) {
            sb2.append(l1(str));
            sb2.append(StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX);
        }
    }

    /* access modifiers changed from: private */
    public final void s1(pl.m mVar, StringBuilder sb2, boolean z10) {
        sb2.append(v(mVar.getName(), z10));
    }

    private final void t1(StringBuilder sb2, g0 g0Var) {
        kotlin.reflect.jvm.internal.impl.types.a aVar;
        u1 N0 = g0Var.N0();
        if (N0 instanceof kotlin.reflect.jvm.internal.impl.types.a) {
            aVar = (kotlin.reflect.jvm.internal.impl.types.a) N0;
        } else {
            aVar = null;
        }
        if (aVar == null) {
            u1(sb2, g0Var);
        } else if (u0()) {
            u1(sb2, aVar.F());
        } else {
            u1(sb2, aVar.W0());
            if (v0()) {
                Q0(sb2, aVar);
            }
        }
    }

    private final void u1(StringBuilder sb2, g0 g0Var) {
        if (!(g0Var instanceof w1) || !i() || ((w1) g0Var).P0()) {
            u1 N0 = g0Var.N0();
            if (N0 instanceof a0) {
                sb2.append(((a0) N0).U0(this, this));
            } else if (N0 instanceof o0) {
                E1(sb2, (o0) N0);
            }
        } else {
            sb2.append("<Not computed yet>");
        }
    }

    private final void v1(pl.b bVar, StringBuilder sb2) {
        if (e0().contains(e.OVERRIDE) && P0(bVar) && h0() != j.RENDER_OPEN) {
            r1(sb2, true, "override");
            if (E0()) {
                sb2.append("/*");
                sb2.append(bVar.e().size());
                sb2.append("*/ ");
            }
        }
    }

    /* access modifiers changed from: private */
    public final void w1(l0 l0Var, StringBuilder sb2) {
        x1(l0Var.f(), "package-fragment", sb2);
        if (i()) {
            sb2.append(" in ");
            s1(l0Var.b(), sb2, false);
        }
    }

    private final void x1(nm.c cVar, String str, StringBuilder sb2) {
        boolean z10;
        sb2.append(l1(str));
        String u10 = u(cVar.j());
        if (u10.length() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            sb2.append(StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX);
            sb2.append(u10);
        }
    }

    /* access modifiers changed from: private */
    public final void y1(q0 q0Var, StringBuilder sb2) {
        x1(q0Var.f(), "package", sb2);
        if (i()) {
            sb2.append(" in context of ");
            s1(q0Var.z0(), sb2, false);
        }
    }

    private final void z1(StringBuilder sb2, s0 s0Var) {
        s0 c10 = s0Var.c();
        if (c10 != null) {
            z1(sb2, c10);
            sb2.append('.');
            sb2.append(v(s0Var.b().getName(), false));
        } else {
            sb2.append(K1(s0Var.b().i()));
        }
        sb2.append(J1(s0Var.a()));
    }

    @NotNull
    public Function1<g0, g0> A0() {
        return this.f42816l.a0();
    }

    public boolean B0() {
        return this.f42816l.b0();
    }

    public boolean C0() {
        return this.f42816l.c0();
    }

    @NotNull
    public c.l D0() {
        return this.f42816l.d0();
    }

    public boolean E0() {
        return this.f42816l.e0();
    }

    public boolean F0() {
        return this.f42816l.f0();
    }

    public boolean G0() {
        return this.f42816l.g0();
    }

    public boolean H0() {
        return this.f42816l.h0();
    }

    public boolean I0() {
        return this.f42816l.i0();
    }

    public boolean J0() {
        return this.f42816l.j0();
    }

    @NotNull
    public String J1(@NotNull List<? extends kotlin.reflect.jvm.internal.impl.types.j1> list) {
        if (list.isEmpty()) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(O0());
        M(sb2, list);
        sb2.append(K0());
        return sb2.toString();
    }

    @NotNull
    public String K1(@NotNull kotlin.reflect.jvm.internal.impl.types.f1 f1Var) {
        boolean z10;
        pl.h n10 = f1Var.n();
        boolean z11 = true;
        if (n10 instanceof f1) {
            z10 = true;
        } else {
            z10 = n10 instanceof pl.e;
        }
        if (!z10) {
            z11 = n10 instanceof e1;
        }
        if (z11) {
            return Z0(n10);
        }
        if (n10 != null) {
            throw new IllegalStateException(("Unexpected classifier: " + n10.getClass()).toString());
        } else if (f1Var instanceof f0) {
            return ((f0) f1Var).e(h.f42828l);
        } else {
            return f1Var.toString();
        }
    }

    public boolean P() {
        return this.f42816l.r();
    }

    public boolean Q() {
        return this.f42816l.s();
    }

    public Function1<kotlin.reflect.jvm.internal.impl.descriptors.annotations.c, Boolean> R() {
        return this.f42816l.t();
    }

    public boolean S() {
        return this.f42816l.u();
    }

    public boolean T() {
        return this.f42816l.v();
    }

    @NotNull
    public b U() {
        return this.f42816l.w();
    }

    public Function1<j1, String> V() {
        return this.f42816l.x();
    }

    public boolean W() {
        return this.f42816l.y();
    }

    @NotNull
    public Set<nm.c> X() {
        return this.f42816l.z();
    }

    public boolean Z() {
        return this.f42816l.A();
    }

    @NotNull
    public String Z0(@NotNull pl.h hVar) {
        if (kotlin.reflect.jvm.internal.impl.types.error.k.m(hVar)) {
            return hVar.i().toString();
        }
        return U().a(hVar, this);
    }

    public void a(boolean z10) {
        this.f42816l.a(z10);
    }

    public boolean a0() {
        return this.f42816l.B();
    }

    public void b(@NotNull k kVar) {
        this.f42816l.b(kVar);
    }

    public boolean b0() {
        return this.f42816l.C();
    }

    public void c(boolean z10) {
        this.f42816l.c(z10);
    }

    public boolean c0() {
        return this.f42816l.D();
    }

    public boolean d() {
        return this.f42816l.d();
    }

    public boolean d0() {
        return this.f42816l.E();
    }

    public void e(boolean z10) {
        this.f42816l.e(z10);
    }

    @NotNull
    public Set<e> e0() {
        return this.f42816l.F();
    }

    public void f(boolean z10) {
        this.f42816l.f(z10);
    }

    public boolean f0() {
        return this.f42816l.G();
    }

    public void g(@NotNull m mVar) {
        this.f42816l.g(mVar);
    }

    @NotNull
    public final g g0() {
        return this.f42816l;
    }

    @NotNull
    public Set<nm.c> h() {
        return this.f42816l.h();
    }

    @NotNull
    public j h0() {
        return this.f42816l.H();
    }

    public boolean i() {
        return this.f42816l.i();
    }

    @NotNull
    public k i0() {
        return this.f42816l.I();
    }

    @NotNull
    public a j() {
        return this.f42816l.j();
    }

    public boolean j0() {
        return this.f42816l.J();
    }

    public void k(@NotNull Set<nm.c> set) {
        this.f42816l.k(set);
    }

    public boolean k0() {
        return this.f42816l.K();
    }

    public void l(@NotNull Set<? extends e> set) {
        this.f42816l.l(set);
    }

    @NotNull
    public l l0() {
        return this.f42816l.L();
    }

    public void m(@NotNull b bVar) {
        this.f42816l.m(bVar);
    }

    public boolean m0() {
        return this.f42816l.M();
    }

    public void n(boolean z10) {
        this.f42816l.n(z10);
    }

    public boolean n0() {
        return this.f42816l.N();
    }

    public void o(boolean z10) {
        this.f42816l.o(z10);
    }

    public boolean o0() {
        return this.f42816l.O();
    }

    @NotNull
    public String o1(@NotNull String str) {
        int i10 = b.f42820a[z0().ordinal()];
        if (i10 == 1) {
            return str;
        }
        if (i10 == 2) {
            return "<i>" + str + "</i>";
        }
        throw new r();
    }

    public void p(boolean z10) {
        this.f42816l.p(z10);
    }

    public boolean p0() {
        return this.f42816l.P();
    }

    @NotNull
    public String q(@NotNull pl.m mVar) {
        StringBuilder sb2 = new StringBuilder();
        mVar.M(new a(), sb2);
        if (F0()) {
            L(sb2, mVar);
        }
        return sb2.toString();
    }

    public boolean q0() {
        return this.f42816l.Q();
    }

    @NotNull
    public String r(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.annotations.c cVar, kotlin.reflect.jvm.internal.impl.descriptors.annotations.e eVar) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append('@');
        if (eVar != null) {
            sb2.append(eVar.getRenderName() + ':');
        }
        g0 type = cVar.getType();
        sb2.append(w(type));
        if (a0()) {
            List<String> T0 = T0(cVar);
            if (b0() || (!T0.isEmpty())) {
                Appendable unused = z.p0(T0, sb2, ", ", "(", ")", 0, (CharSequence) null, (Function1) null, 112, (Object) null);
            }
        }
        if (E0() && (i0.a(type) || (type.K0().n() instanceof k0.b))) {
            sb2.append(" /* annotation class not found */");
        }
        return sb2.toString();
    }

    public boolean r0() {
        return this.f42816l.R();
    }

    public boolean s0() {
        return this.f42816l.S();
    }

    @NotNull
    public String t(@NotNull String str, @NotNull String str2, @NotNull ml.h hVar) {
        if (!n.f(str, str2)) {
            String i12 = s.i1(U().a(hVar.w(), this), "Collection", (String) null, 2, (Object) null);
            String d10 = n.d(str, i12 + "Mutable", str2, i12, i12 + '(' + "Mutable" + ')');
            if (d10 != null) {
                return d10;
            }
            String d11 = n.d(str, i12 + "MutableMap.MutableEntry", str2, i12 + "Map.Entry", i12 + "(Mutable)Map.(Mutable)Entry");
            if (d11 != null) {
                return d11;
            }
            String i13 = s.i1(U().a(hVar.j(), this), "Array", (String) null, 2, (Object) null);
            String d12 = n.d(str, i13 + O("Array<"), str2, i13 + O("Array<out "), i13 + O("Array<(out) "));
            if (d12 != null) {
                return d12;
            }
            return '(' + str + ".." + str2 + ')';
        } else if (r.R(str2, "(", false, 2, (Object) null)) {
            return '(' + str + ")!";
        } else {
            return str + '!';
        }
    }

    public boolean t0() {
        return this.f42816l.T();
    }

    @NotNull
    public String u(@NotNull nm.d dVar) {
        return h1(dVar.h());
    }

    public boolean u0() {
        return this.f42816l.U();
    }

    @NotNull
    public String v(@NotNull nm.f fVar, boolean z10) {
        String O = O(n.b(fVar));
        if (!S() || z0() != m.HTML || !z10) {
            return O;
        }
        return "<b>" + O + "</b>";
    }

    public boolean v0() {
        return this.f42816l.V();
    }

    @NotNull
    public String w(@NotNull g0 g0Var) {
        StringBuilder sb2 = new StringBuilder();
        t1(sb2, A0().invoke(g0Var));
        return sb2.toString();
    }

    public boolean w0() {
        return this.f42816l.W();
    }

    @NotNull
    public String x(@NotNull kotlin.reflect.jvm.internal.impl.types.j1 j1Var) {
        StringBuilder sb2 = new StringBuilder();
        M(sb2, q.e(j1Var));
        return sb2.toString();
    }

    public boolean x0() {
        return this.f42816l.X();
    }

    public boolean y0() {
        return this.f42816l.Y();
    }

    @NotNull
    public m z0() {
        return this.f42816l.Z();
    }
}
