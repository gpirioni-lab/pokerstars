package kotlin.reflect.jvm.internal.impl.renderer;

import fl.d;
import java.lang.reflect.Field;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.e0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.y;
import kotlin.reflect.jvm.internal.impl.renderer.b;
import kotlin.reflect.jvm.internal.impl.renderer.c;
import kotlin.reflect.jvm.internal.impl.renderer.f;
import kotlin.reflect.jvm.internal.impl.types.g0;
import kotlin.reflect.l;
import org.jetbrains.annotations.NotNull;
import pl.j1;

public final class g implements f {
    static final /* synthetic */ l<Object>[] X;
    @NotNull
    private final d A;
    @NotNull
    private final d B;
    @NotNull
    private final d C;
    @NotNull
    private final d D;
    @NotNull
    private final d E;
    @NotNull
    private final d F;
    @NotNull
    private final d G;
    @NotNull
    private final d H;
    @NotNull
    private final d I;
    @NotNull
    private final d J;
    @NotNull
    private final d K;
    @NotNull
    private final d L;
    @NotNull
    private final d M;
    @NotNull
    private final d N;
    @NotNull
    private final d O;
    @NotNull
    private final d P;
    @NotNull
    private final d Q;
    @NotNull
    private final d R;
    @NotNull
    private final d S;
    @NotNull
    private final d T;
    @NotNull
    private final d U;
    @NotNull
    private final d V;
    @NotNull
    private final d W;

    /* renamed from: a  reason: collision with root package name */
    private boolean f42829a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final d f42830b = m0(b.c.f42792a);
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final d f42831c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final d f42832d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final d f42833e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final d f42834f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final d f42835g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final d f42836h;
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final d f42837i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final d f42838j;
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private final d f42839k;
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private final d f42840l;
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    private final d f42841m;
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    private final d f42842n;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final d f42843o;
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    private final d f42844p;
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    private final d f42845q;
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    private final d f42846r;
    @NotNull

    /* renamed from: s  reason: collision with root package name */
    private final d f42847s;
    @NotNull

    /* renamed from: t  reason: collision with root package name */
    private final d f42848t;
    @NotNull

    /* renamed from: u  reason: collision with root package name */
    private final d f42849u;
    @NotNull

    /* renamed from: v  reason: collision with root package name */
    private final d f42850v;
    @NotNull

    /* renamed from: w  reason: collision with root package name */
    private final d f42851w;
    @NotNull

    /* renamed from: x  reason: collision with root package name */
    private final d f42852x;
    @NotNull

    /* renamed from: y  reason: collision with root package name */
    private final d f42853y;
    @NotNull

    /* renamed from: z  reason: collision with root package name */
    private final d f42854z;

    static final class a extends t implements Function1<j1, String> {

        /* renamed from: l  reason: collision with root package name */
        public static final a f42855l = new a();

        a() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final String invoke(@NotNull j1 j1Var) {
            return "...";
        }
    }

    public static final class b extends fl.b<T> {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ g f42856b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(Object obj, g gVar) {
            super(obj);
            this.f42856b = gVar;
        }

        /* access modifiers changed from: protected */
        public boolean d(@NotNull l<?> lVar, T t10, T t11) {
            if (!this.f42856b.k0()) {
                return true;
            }
            throw new IllegalStateException("Cannot modify readonly DescriptorRendererOptions");
        }
    }

    static final class c extends t implements Function1<g0, g0> {

        /* renamed from: l  reason: collision with root package name */
        public static final c f42857l = new c();

        c() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final g0 invoke(@NotNull g0 g0Var) {
            return g0Var;
        }
    }

    static {
        Class<g> cls = g.class;
        X = new l[]{n0.f(new y(n0.b(cls), "classifierNamePolicy", "getClassifierNamePolicy()Lorg/jetbrains/kotlin/renderer/ClassifierNamePolicy;")), n0.f(new y(n0.b(cls), "withDefinedIn", "getWithDefinedIn()Z")), n0.f(new y(n0.b(cls), "withSourceFileForTopLevel", "getWithSourceFileForTopLevel()Z")), n0.f(new y(n0.b(cls), "modifiers", "getModifiers()Ljava/util/Set;")), n0.f(new y(n0.b(cls), "startFromName", "getStartFromName()Z")), n0.f(new y(n0.b(cls), "startFromDeclarationKeyword", "getStartFromDeclarationKeyword()Z")), n0.f(new y(n0.b(cls), "debugMode", "getDebugMode()Z")), n0.f(new y(n0.b(cls), "classWithPrimaryConstructor", "getClassWithPrimaryConstructor()Z")), n0.f(new y(n0.b(cls), "verbose", "getVerbose()Z")), n0.f(new y(n0.b(cls), "unitReturnType", "getUnitReturnType()Z")), n0.f(new y(n0.b(cls), "withoutReturnType", "getWithoutReturnType()Z")), n0.f(new y(n0.b(cls), "enhancedTypes", "getEnhancedTypes()Z")), n0.f(new y(n0.b(cls), "normalizedVisibilities", "getNormalizedVisibilities()Z")), n0.f(new y(n0.b(cls), "renderDefaultVisibility", "getRenderDefaultVisibility()Z")), n0.f(new y(n0.b(cls), "renderDefaultModality", "getRenderDefaultModality()Z")), n0.f(new y(n0.b(cls), "renderConstructorDelegation", "getRenderConstructorDelegation()Z")), n0.f(new y(n0.b(cls), "renderPrimaryConstructorParametersAsProperties", "getRenderPrimaryConstructorParametersAsProperties()Z")), n0.f(new y(n0.b(cls), "actualPropertiesInPrimaryConstructor", "getActualPropertiesInPrimaryConstructor()Z")), n0.f(new y(n0.b(cls), "uninferredTypeParameterAsName", "getUninferredTypeParameterAsName()Z")), n0.f(new y(n0.b(cls), "includePropertyConstant", "getIncludePropertyConstant()Z")), n0.f(new y(n0.b(cls), "withoutTypeParameters", "getWithoutTypeParameters()Z")), n0.f(new y(n0.b(cls), "withoutSuperTypes", "getWithoutSuperTypes()Z")), n0.f(new y(n0.b(cls), "typeNormalizer", "getTypeNormalizer()Lkotlin/jvm/functions/Function1;")), n0.f(new y(n0.b(cls), "defaultParameterValueRenderer", "getDefaultParameterValueRenderer()Lkotlin/jvm/functions/Function1;")), n0.f(new y(n0.b(cls), "secondaryConstructorsAsPrimary", "getSecondaryConstructorsAsPrimary()Z")), n0.f(new y(n0.b(cls), "overrideRenderingPolicy", "getOverrideRenderingPolicy()Lorg/jetbrains/kotlin/renderer/OverrideRenderingPolicy;")), n0.f(new y(n0.b(cls), "valueParametersHandler", "getValueParametersHandler()Lorg/jetbrains/kotlin/renderer/DescriptorRenderer$ValueParametersHandler;")), n0.f(new y(n0.b(cls), "textFormat", "getTextFormat()Lorg/jetbrains/kotlin/renderer/RenderingFormat;")), n0.f(new y(n0.b(cls), "parameterNameRenderingPolicy", "getParameterNameRenderingPolicy()Lorg/jetbrains/kotlin/renderer/ParameterNameRenderingPolicy;")), n0.f(new y(n0.b(cls), "receiverAfterName", "getReceiverAfterName()Z")), n0.f(new y(n0.b(cls), "renderCompanionObjectName", "getRenderCompanionObjectName()Z")), n0.f(new y(n0.b(cls), "propertyAccessorRenderingPolicy", "getPropertyAccessorRenderingPolicy()Lorg/jetbrains/kotlin/renderer/PropertyAccessorRenderingPolicy;")), n0.f(new y(n0.b(cls), "renderDefaultAnnotationArguments", "getRenderDefaultAnnotationArguments()Z")), n0.f(new y(n0.b(cls), "eachAnnotationOnNewLine", "getEachAnnotationOnNewLine()Z")), n0.f(new y(n0.b(cls), "excludedAnnotationClasses", "getExcludedAnnotationClasses()Ljava/util/Set;")), n0.f(new y(n0.b(cls), "excludedTypeAnnotationClasses", "getExcludedTypeAnnotationClasses()Ljava/util/Set;")), n0.f(new y(n0.b(cls), "annotationFilter", "getAnnotationFilter()Lkotlin/jvm/functions/Function1;")), n0.f(new y(n0.b(cls), "annotationArgumentsRenderingPolicy", "getAnnotationArgumentsRenderingPolicy()Lorg/jetbrains/kotlin/renderer/AnnotationArgumentsRenderingPolicy;")), n0.f(new y(n0.b(cls), "alwaysRenderModifiers", "getAlwaysRenderModifiers()Z")), n0.f(new y(n0.b(cls), "renderConstructorKeyword", "getRenderConstructorKeyword()Z")), n0.f(new y(n0.b(cls), "renderUnabbreviatedType", "getRenderUnabbreviatedType()Z")), n0.f(new y(n0.b(cls), "renderTypeExpansions", "getRenderTypeExpansions()Z")), n0.f(new y(n0.b(cls), "includeAdditionalModifiers", "getIncludeAdditionalModifiers()Z")), n0.f(new y(n0.b(cls), "parameterNamesInFunctionalTypes", "getParameterNamesInFunctionalTypes()Z")), n0.f(new y(n0.b(cls), "renderFunctionContracts", "getRenderFunctionContracts()Z")), n0.f(new y(n0.b(cls), "presentableUnresolvedTypes", "getPresentableUnresolvedTypes()Z")), n0.f(new y(n0.b(cls), "boldOnlyForNamesInHtml", "getBoldOnlyForNamesInHtml()Z")), n0.f(new y(n0.b(cls), "informativeErrorType", "getInformativeErrorType()Z"))};
    }

    public g() {
        Boolean bool = Boolean.TRUE;
        this.f42831c = m0(bool);
        this.f42832d = m0(bool);
        this.f42833e = m0(e.ALL_EXCEPT_ANNOTATIONS);
        Boolean bool2 = Boolean.FALSE;
        this.f42834f = m0(bool2);
        this.f42835g = m0(bool2);
        this.f42836h = m0(bool2);
        this.f42837i = m0(bool2);
        this.f42838j = m0(bool2);
        this.f42839k = m0(bool);
        this.f42840l = m0(bool2);
        this.f42841m = m0(bool2);
        this.f42842n = m0(bool2);
        this.f42843o = m0(bool);
        this.f42844p = m0(bool);
        this.f42845q = m0(bool2);
        this.f42846r = m0(bool2);
        this.f42847s = m0(bool2);
        this.f42848t = m0(bool2);
        this.f42849u = m0(bool2);
        this.f42850v = m0(bool2);
        this.f42851w = m0(bool2);
        this.f42852x = m0(c.f42857l);
        this.f42853y = m0(a.f42855l);
        this.f42854z = m0(bool);
        this.A = m0(j.RENDER_OPEN);
        this.B = m0(c.l.a.f42815a);
        this.C = m0(m.PLAIN);
        this.D = m0(k.ALL);
        this.E = m0(bool2);
        this.F = m0(bool2);
        this.G = m0(l.DEBUG);
        this.H = m0(bool2);
        this.I = m0(bool2);
        this.J = m0(t0.e());
        this.K = m0(h.f42858a.a());
        this.L = m0((Object) null);
        this.M = m0(a.NO_ARGUMENTS);
        this.N = m0(bool2);
        this.O = m0(bool);
        this.P = m0(bool);
        this.Q = m0(bool2);
        this.R = m0(bool);
        this.S = m0(bool);
        this.T = m0(bool2);
        this.U = m0(bool2);
        this.V = m0(bool2);
        this.W = m0(bool);
    }

    private final <T> d<g, T> m0(T t10) {
        fl.a aVar = fl.a.f38460a;
        return new b(t10, this);
    }

    public boolean A() {
        return ((Boolean) this.R.a(this, X[42])).booleanValue();
    }

    public boolean B() {
        return f.a.a(this);
    }

    public boolean C() {
        return f.a.b(this);
    }

    public boolean D() {
        return ((Boolean) this.f42849u.a(this, X[19])).booleanValue();
    }

    public boolean E() {
        return ((Boolean) this.W.a(this, X[47])).booleanValue();
    }

    @NotNull
    public Set<e> F() {
        return (Set) this.f42833e.a(this, X[3]);
    }

    public boolean G() {
        return ((Boolean) this.f42842n.a(this, X[12])).booleanValue();
    }

    @NotNull
    public j H() {
        return (j) this.A.a(this, X[25]);
    }

    @NotNull
    public k I() {
        return (k) this.D.a(this, X[28]);
    }

    public boolean J() {
        return ((Boolean) this.S.a(this, X[43])).booleanValue();
    }

    public boolean K() {
        return ((Boolean) this.U.a(this, X[45])).booleanValue();
    }

    @NotNull
    public l L() {
        return (l) this.G.a(this, X[31]);
    }

    public boolean M() {
        return ((Boolean) this.E.a(this, X[29])).booleanValue();
    }

    public boolean N() {
        return ((Boolean) this.F.a(this, X[30])).booleanValue();
    }

    public boolean O() {
        return ((Boolean) this.f42845q.a(this, X[15])).booleanValue();
    }

    public boolean P() {
        return ((Boolean) this.O.a(this, X[39])).booleanValue();
    }

    public boolean Q() {
        return ((Boolean) this.H.a(this, X[32])).booleanValue();
    }

    public boolean R() {
        return ((Boolean) this.f42844p.a(this, X[14])).booleanValue();
    }

    public boolean S() {
        return ((Boolean) this.f42843o.a(this, X[13])).booleanValue();
    }

    public boolean T() {
        return ((Boolean) this.f42846r.a(this, X[16])).booleanValue();
    }

    public boolean U() {
        return ((Boolean) this.Q.a(this, X[41])).booleanValue();
    }

    public boolean V() {
        return ((Boolean) this.P.a(this, X[40])).booleanValue();
    }

    public boolean W() {
        return ((Boolean) this.f42854z.a(this, X[24])).booleanValue();
    }

    public boolean X() {
        return ((Boolean) this.f42835g.a(this, X[5])).booleanValue();
    }

    public boolean Y() {
        return ((Boolean) this.f42834f.a(this, X[4])).booleanValue();
    }

    @NotNull
    public m Z() {
        return (m) this.C.a(this, X[27]);
    }

    public void a(boolean z10) {
        this.f42834f.b(this, X[4], Boolean.valueOf(z10));
    }

    @NotNull
    public Function1<g0, g0> a0() {
        return (Function1) this.f42852x.a(this, X[22]);
    }

    public void b(@NotNull k kVar) {
        this.D.b(this, X[28], kVar);
    }

    public boolean b0() {
        return ((Boolean) this.f42848t.a(this, X[18])).booleanValue();
    }

    public void c(boolean z10) {
        this.f42831c.b(this, X[1], Boolean.valueOf(z10));
    }

    public boolean c0() {
        return ((Boolean) this.f42839k.a(this, X[9])).booleanValue();
    }

    public boolean d() {
        return ((Boolean) this.f42841m.a(this, X[11])).booleanValue();
    }

    @NotNull
    public c.l d0() {
        return (c.l) this.B.a(this, X[26]);
    }

    public void e(boolean z10) {
        this.f42851w.b(this, X[21], Boolean.valueOf(z10));
    }

    public boolean e0() {
        return ((Boolean) this.f42838j.a(this, X[8])).booleanValue();
    }

    public void f(boolean z10) {
        this.E.b(this, X[29], Boolean.valueOf(z10));
    }

    public boolean f0() {
        return ((Boolean) this.f42831c.a(this, X[1])).booleanValue();
    }

    public void g(@NotNull m mVar) {
        this.C.b(this, X[27], mVar);
    }

    public boolean g0() {
        return ((Boolean) this.f42832d.a(this, X[2])).booleanValue();
    }

    @NotNull
    public Set<nm.c> h() {
        return (Set) this.K.a(this, X[35]);
    }

    public boolean h0() {
        return ((Boolean) this.f42840l.a(this, X[10])).booleanValue();
    }

    public boolean i() {
        return ((Boolean) this.f42836h.a(this, X[6])).booleanValue();
    }

    public boolean i0() {
        return ((Boolean) this.f42851w.a(this, X[21])).booleanValue();
    }

    @NotNull
    public a j() {
        return (a) this.M.a(this, X[37]);
    }

    public boolean j0() {
        return ((Boolean) this.f42850v.a(this, X[20])).booleanValue();
    }

    public void k(@NotNull Set<nm.c> set) {
        this.K.b(this, X[35], set);
    }

    public final boolean k0() {
        return this.f42829a;
    }

    public void l(@NotNull Set<? extends e> set) {
        this.f42833e.b(this, X[3], set);
    }

    public final void l0() {
        this.f42829a = true;
    }

    public void m(@NotNull b bVar) {
        this.f42830b.b(this, X[0], bVar);
    }

    public void n(boolean z10) {
        this.f42836h.b(this, X[6], Boolean.valueOf(z10));
    }

    public void o(boolean z10) {
        this.F.b(this, X[30], Boolean.valueOf(z10));
    }

    public void p(boolean z10) {
        this.f42850v.b(this, X[20], Boolean.valueOf(z10));
    }

    @NotNull
    public final g q() {
        fl.b bVar;
        boolean z10;
        Class<g> cls = g.class;
        g gVar = new g();
        for (Field field : cls.getDeclaredFields()) {
            if ((field.getModifiers() & 8) == 0) {
                field.setAccessible(true);
                Object obj = field.get(this);
                if (obj instanceof fl.b) {
                    bVar = (fl.b) obj;
                } else {
                    bVar = null;
                }
                if (bVar != null) {
                    boolean unused = r.R(field.getName(), "is", false, 2, (Object) null);
                    kotlin.reflect.d b10 = n0.b(cls);
                    String name = field.getName();
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("get");
                    String name2 = field.getName();
                    if (name2.length() > 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        name2 = Character.toUpperCase(name2.charAt(0)) + name2.substring(1);
                    }
                    sb2.append(name2);
                    field.set(gVar, gVar.m0(bVar.a(this, new e0(b10, name, sb2.toString()))));
                }
            }
        }
        return gVar;
    }

    public boolean r() {
        return ((Boolean) this.f42847s.a(this, X[17])).booleanValue();
    }

    public boolean s() {
        return ((Boolean) this.N.a(this, X[38])).booleanValue();
    }

    public Function1<kotlin.reflect.jvm.internal.impl.descriptors.annotations.c, Boolean> t() {
        return (Function1) this.L.a(this, X[36]);
    }

    public boolean u() {
        return ((Boolean) this.V.a(this, X[46])).booleanValue();
    }

    public boolean v() {
        return ((Boolean) this.f42837i.a(this, X[7])).booleanValue();
    }

    @NotNull
    public b w() {
        return (b) this.f42830b.a(this, X[0]);
    }

    public Function1<j1, String> x() {
        return (Function1) this.f42853y.a(this, X[23]);
    }

    public boolean y() {
        return ((Boolean) this.I.a(this, X[33])).booleanValue();
    }

    @NotNull
    public Set<nm.c> z() {
        return (Set) this.J.a(this, X[34]);
    }
}
