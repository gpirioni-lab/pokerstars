package kotlin.reflect.jvm.internal.impl.types;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.g;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.l;
import kotlin.reflect.jvm.internal.impl.types.checker.NewCapturedTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.error.j;
import ml.h;
import ml.k;
import org.jetbrains.annotations.NotNull;
import pl.f1;

public class o1 {

    /* renamed from: b  reason: collision with root package name */
    public static final o1 f43110b = g(m1.f43107b);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final m1 f43111a;

    static class a implements Function1<nm.c, Boolean> {
        a() {
        }

        private static /* synthetic */ void a(int i10) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", new Object[]{AppMeasurementSdk.ConditionalUserProperty.NAME, "kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor$1", "invoke"}));
        }

        /* renamed from: b */
        public Boolean invoke(@NotNull nm.c cVar) {
            if (cVar == null) {
                a(0);
            }
            return Boolean.valueOf(!cVar.equals(k.a.Q));
        }
    }

    static /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f43112a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|(3:5|6|8)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        static {
            /*
                kotlin.reflect.jvm.internal.impl.types.o1$d[] r0 = kotlin.reflect.jvm.internal.impl.types.o1.d.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f43112a = r0
                kotlin.reflect.jvm.internal.impl.types.o1$d r1 = kotlin.reflect.jvm.internal.impl.types.o1.d.OUT_IN_IN_POSITION     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f43112a     // Catch:{ NoSuchFieldError -> 0x001d }
                kotlin.reflect.jvm.internal.impl.types.o1$d r1 = kotlin.reflect.jvm.internal.impl.types.o1.d.IN_IN_OUT_POSITION     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f43112a     // Catch:{ NoSuchFieldError -> 0x0028 }
                kotlin.reflect.jvm.internal.impl.types.o1$d r1 = kotlin.reflect.jvm.internal.impl.types.o1.d.NO_CONFLICT     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.types.o1.b.<clinit>():void");
        }
    }

    private static final class c extends Exception {
        public c(String str) {
            super(str);
        }
    }

    private enum d {
        NO_CONFLICT,
        IN_IN_OUT_POSITION,
        OUT_IN_IN_POSITION
    }

    protected o1(@NotNull m1 m1Var) {
        if (m1Var == null) {
            a(7);
        }
        this.f43111a = m1Var;
    }

    private static /* synthetic */ void a(int i10) {
        String str;
        int i11;
        Throwable th2;
        if (!(i10 == 1 || i10 == 2 || i10 == 8 || i10 == 34 || i10 == 37)) {
            switch (i10) {
                case 11:
                case 12:
                case 13:
                    break;
                default:
                    switch (i10) {
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                            break;
                        default:
                            switch (i10) {
                                case 29:
                                case 30:
                                case 31:
                                case 32:
                                    break;
                                default:
                                    switch (i10) {
                                        case 40:
                                        case 41:
                                        case 42:
                                            break;
                                        default:
                                            str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                                            break;
                                    }
                            }
                    }
            }
        }
        str = "@NotNull method %s.%s must not return null";
        if (!(i10 == 1 || i10 == 2 || i10 == 8 || i10 == 34 || i10 == 37)) {
            switch (i10) {
                case 11:
                case 12:
                case 13:
                    break;
                default:
                    switch (i10) {
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                            break;
                        default:
                            switch (i10) {
                                case 29:
                                case 30:
                                case 31:
                                case 32:
                                    break;
                                default:
                                    switch (i10) {
                                        case 40:
                                        case 41:
                                        case 42:
                                            break;
                                        default:
                                            i11 = 3;
                                            break;
                                    }
                            }
                    }
            }
        }
        i11 = 2;
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
            case 2:
            case 8:
            case 11:
            case 12:
            case 13:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 29:
            case 30:
            case 31:
            case 32:
            case 34:
            case 37:
            case 40:
            case 41:
            case 42:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor";
                break;
            case 3:
                objArr[0] = "first";
                break;
            case 4:
                objArr[0] = "second";
                break;
            case 5:
                objArr[0] = "substitutionContext";
                break;
            case 6:
                objArr[0] = "context";
                break;
            case 9:
            case 14:
                objArr[0] = SessionDescription.ATTR_TYPE;
                break;
            case 10:
            case 15:
                objArr[0] = "howThisTypeIsUsed";
                break;
            case 16:
            case 17:
            case 36:
                objArr[0] = "typeProjection";
                break;
            case 18:
            case 28:
                objArr[0] = "originalProjection";
                break;
            case 26:
                objArr[0] = "originalType";
                break;
            case 27:
                objArr[0] = "substituted";
                break;
            case 33:
                objArr[0] = "annotations";
                break;
            case 35:
            case 38:
                objArr[0] = "typeParameterVariance";
                break;
            case 39:
                objArr[0] = "projectionKind";
                break;
            default:
                objArr[0] = "substitution";
                break;
        }
        if (i10 == 1) {
            objArr[1] = "replaceWithNonApproximatingSubstitution";
        } else if (i10 == 2) {
            objArr[1] = "replaceWithContravariantApproximatingSubstitution";
        } else if (i10 == 8) {
            objArr[1] = "getSubstitution";
        } else if (i10 != 34) {
            if (i10 != 37) {
                switch (i10) {
                    case 11:
                    case 12:
                    case 13:
                        objArr[1] = "safeSubstitute";
                        break;
                    default:
                        switch (i10) {
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                                objArr[1] = "unsafeSubstitute";
                                break;
                            default:
                                switch (i10) {
                                    case 29:
                                    case 30:
                                    case 31:
                                    case 32:
                                        objArr[1] = "projectedTypeForConflictedTypeWithUnsafeVariance";
                                        break;
                                    default:
                                        switch (i10) {
                                            case 40:
                                            case 41:
                                            case 42:
                                                break;
                                            default:
                                                objArr[1] = "kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor";
                                                break;
                                        }
                                }
                        }
                }
            }
            objArr[1] = "combine";
        } else {
            objArr[1] = "filterOutUnsafeVariance";
        }
        switch (i10) {
            case 1:
            case 2:
            case 8:
            case 11:
            case 12:
            case 13:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 29:
            case 30:
            case 31:
            case 32:
            case 34:
            case 37:
            case 40:
            case 41:
            case 42:
                break;
            case 3:
            case 4:
                objArr[2] = "createChainedSubstitutor";
                break;
            case 7:
                objArr[2] = "<init>";
                break;
            case 9:
            case 10:
                objArr[2] = "safeSubstitute";
                break;
            case 14:
            case 15:
            case 16:
                objArr[2] = "substitute";
                break;
            case 17:
                objArr[2] = "substituteWithoutApproximation";
                break;
            case 18:
                objArr[2] = "unsafeSubstitute";
                break;
            case 26:
            case 27:
            case 28:
                objArr[2] = "projectedTypeForConflictedTypeWithUnsafeVariance";
                break;
            case 33:
                objArr[2] = "filterOutUnsafeVariance";
                break;
            case 35:
            case 36:
            case 38:
            case 39:
                objArr[2] = "combine";
                break;
            default:
                objArr[2] = "create";
                break;
        }
        String format = String.format(str, objArr);
        if (!(i10 == 1 || i10 == 2 || i10 == 8 || i10 == 34 || i10 == 37)) {
            switch (i10) {
                case 11:
                case 12:
                case 13:
                    break;
                default:
                    switch (i10) {
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                            break;
                        default:
                            switch (i10) {
                                case 29:
                                case 30:
                                case 31:
                                case 32:
                                    break;
                                default:
                                    switch (i10) {
                                        case 40:
                                        case 41:
                                        case 42:
                                            break;
                                        default:
                                            th2 = new IllegalArgumentException(format);
                                            break;
                                    }
                            }
                    }
            }
        }
        th2 = new IllegalStateException(format);
        throw th2;
    }

    private static void b(int i10, j1 j1Var, m1 m1Var) {
        if (i10 > 100) {
            throw new IllegalStateException("Recursion too deep. Most likely infinite loop while substituting " + o(j1Var) + "; substitution: " + o(m1Var));
        }
    }

    @NotNull
    public static v1 c(@NotNull v1 v1Var, @NotNull j1 j1Var) {
        if (v1Var == null) {
            a(35);
        }
        if (j1Var == null) {
            a(36);
        }
        if (!j1Var.a()) {
            return d(v1Var, j1Var.b());
        }
        v1 v1Var2 = v1.OUT_VARIANCE;
        if (v1Var2 == null) {
            a(37);
        }
        return v1Var2;
    }

    @NotNull
    public static v1 d(@NotNull v1 v1Var, @NotNull v1 v1Var2) {
        if (v1Var == null) {
            a(38);
        }
        if (v1Var2 == null) {
            a(39);
        }
        v1 v1Var3 = v1.INVARIANT;
        if (v1Var == v1Var3) {
            if (v1Var2 == null) {
                a(40);
            }
            return v1Var2;
        } else if (v1Var2 == v1Var3) {
            if (v1Var == null) {
                a(41);
            }
            return v1Var;
        } else if (v1Var == v1Var2) {
            if (v1Var2 == null) {
                a(42);
            }
            return v1Var2;
        } else {
            throw new AssertionError("Variance conflict: type parameter variance '" + v1Var + "' and projection kind '" + v1Var2 + "' cannot be combined");
        }
    }

    private static d e(v1 v1Var, v1 v1Var2) {
        v1 v1Var3 = v1.IN_VARIANCE;
        if (v1Var == v1Var3 && v1Var2 == v1.OUT_VARIANCE) {
            return d.OUT_IN_IN_POSITION;
        }
        if (v1Var == v1.OUT_VARIANCE && v1Var2 == v1Var3) {
            return d.IN_IN_OUT_POSITION;
        }
        return d.NO_CONFLICT;
    }

    @NotNull
    public static o1 f(@NotNull g0 g0Var) {
        if (g0Var == null) {
            a(6);
        }
        return g(g1.i(g0Var.K0(), g0Var.I0()));
    }

    @NotNull
    public static o1 g(@NotNull m1 m1Var) {
        if (m1Var == null) {
            a(0);
        }
        return new o1(m1Var);
    }

    @NotNull
    public static o1 h(@NotNull m1 m1Var, @NotNull m1 m1Var2) {
        if (m1Var == null) {
            a(3);
        }
        if (m1Var2 == null) {
            a(4);
        }
        return g(u.i(m1Var, m1Var2));
    }

    @NotNull
    private static g i(@NotNull g gVar) {
        if (gVar == null) {
            a(33);
        }
        if (!gVar.p(k.a.Q)) {
            return gVar;
        }
        return new l(gVar, new a());
    }

    @NotNull
    private static j1 l(@NotNull g0 g0Var, @NotNull j1 j1Var, f1 f1Var, @NotNull j1 j1Var2) {
        if (g0Var == null) {
            a(26);
        }
        if (j1Var == null) {
            a(27);
        }
        if (j1Var2 == null) {
            a(28);
        }
        if (!g0Var.getAnnotations().p(k.a.Q)) {
            if (j1Var == null) {
                a(29);
            }
            return j1Var;
        }
        f1 K0 = j1Var.getType().K0();
        if (!(K0 instanceof NewCapturedTypeConstructor)) {
            return j1Var;
        }
        j1 projection = ((NewCapturedTypeConstructor) K0).getProjection();
        v1 b10 = projection.b();
        d e10 = e(j1Var2.b(), b10);
        d dVar = d.OUT_IN_IN_POSITION;
        if (e10 == dVar) {
            return new l1(projection.getType());
        }
        if (f1Var != null && e(f1Var.k(), b10) == dVar) {
            return new l1(projection.getType());
        }
        return j1Var;
    }

    private static String o(Object obj) {
        try {
            return obj.toString();
        } catch (Throwable th2) {
            if (!jn.d.a(th2)) {
                return "[Exception while computing toString(): " + th2 + "]";
            }
            throw th2;
        }
    }

    private j1 r(j1 j1Var, int i10) throws c {
        g0 type = j1Var.getType();
        v1 b10 = j1Var.b();
        if (type.K0().n() instanceof f1) {
            return j1Var;
        }
        g0 g0Var = null;
        o0 b11 = s0.b(type);
        if (b11 != null) {
            g0Var = m().p(b11, v1.INVARIANT);
        }
        g0 b12 = n1.b(type, s(type.K0().getParameters(), type.I0(), i10), this.f43111a.d(type.getAnnotations()));
        if ((b12 instanceof o0) && (g0Var instanceof o0)) {
            b12 = s0.j((o0) b12, (o0) g0Var);
        }
        return new l1(b10, b12);
    }

    private List<j1> s(List<f1> list, List<j1> list2, int i10) throws c {
        v1 v1Var;
        ArrayList arrayList = new ArrayList(list.size());
        boolean z10 = false;
        for (int i11 = 0; i11 < list.size(); i11++) {
            f1 f1Var = list.get(i11);
            j1 j1Var = list2.get(i11);
            j1 u10 = u(j1Var, f1Var, i10 + 1);
            int i12 = b.f43112a[e(f1Var.k(), u10.b()).ordinal()];
            if (i12 == 1 || i12 == 2) {
                u10 = r1.s(f1Var);
            } else if (i12 == 3 && f1Var.k() != (v1Var = v1.INVARIANT) && !u10.a()) {
                u10 = new l1(v1Var, u10.getType());
            }
            if (u10 != j1Var) {
                z10 = true;
            }
            arrayList.add(u10);
        }
        if (!z10) {
            return list2;
        }
        return arrayList;
    }

    @NotNull
    private j1 u(@NotNull j1 j1Var, f1 f1Var, int i10) throws c {
        j1 j1Var2;
        g0 g0Var;
        if (j1Var == null) {
            a(18);
        }
        b(i10, j1Var, this.f43111a);
        if (j1Var.a()) {
            return j1Var;
        }
        g0 type = j1Var.getType();
        if (type instanceof s1) {
            s1 s1Var = (s1) type;
            u1 origin = s1Var.getOrigin();
            g0 f02 = s1Var.f0();
            j1 u10 = u(new l1(j1Var.b(), origin), f1Var, i10 + 1);
            if (u10.a()) {
                return u10;
            }
            return new l1(u10.b(), t1.d(u10.getType().N0(), p(f02, j1Var.b())));
        }
        if (!w.a(type) && !(type.N0() instanceof n0)) {
            j1 e10 = this.f43111a.e(type);
            if (e10 != null) {
                j1Var2 = l(type, e10, f1Var, j1Var);
            } else {
                j1Var2 = null;
            }
            v1 b10 = j1Var.b();
            if (j1Var2 == null && d0.b(type) && !d1.b(type)) {
                a0 a10 = d0.a(type);
                int i11 = i10 + 1;
                j1 u11 = u(new l1(b10, a10.S0()), f1Var, i11);
                j1 u12 = u(new l1(b10, a10.T0()), f1Var, i11);
                v1 b11 = u11.b();
                if (u11.getType() == a10.S0() && u12.getType() == a10.T0()) {
                    return j1Var;
                }
                return new l1(b11, h0.d(n1.a(u11.getType()), n1.a(u12.getType())));
            } else if (!h.n0(type) && !i0.a(type)) {
                if (j1Var2 != null) {
                    d e11 = e(b10, j1Var2.b());
                    if (!qm.d.d(type)) {
                        int i12 = b.f43112a[e11.ordinal()];
                        if (i12 == 1) {
                            throw new c("Out-projection in in-position");
                        } else if (i12 == 2) {
                            return new l1(v1.OUT_VARIANCE, type.K0().l().I());
                        }
                    }
                    n a11 = d1.a(type);
                    if (j1Var2.a()) {
                        return j1Var2;
                    }
                    if (a11 != null) {
                        g0Var = a11.i0(j1Var2.getType());
                    } else {
                        g0Var = r1.q(j1Var2.getType(), type.L0());
                    }
                    if (!type.getAnnotations().isEmpty()) {
                        g0Var = en.a.x(g0Var, new kotlin.reflect.jvm.internal.impl.descriptors.annotations.k(g0Var.getAnnotations(), i(this.f43111a.d(type.getAnnotations()))));
                    }
                    if (e11 == d.NO_CONFLICT) {
                        b10 = d(b10, j1Var2.b());
                    }
                    return new l1(b10, g0Var);
                }
                j1Var = r(j1Var, i10);
                if (j1Var == null) {
                    a(25);
                }
            }
        }
        return j1Var;
    }

    @NotNull
    public m1 j() {
        m1 m1Var = this.f43111a;
        if (m1Var == null) {
            a(8);
        }
        return m1Var;
    }

    public boolean k() {
        return this.f43111a.f();
    }

    @NotNull
    public o1 m() {
        m1 m1Var = this.f43111a;
        if (!(m1Var instanceof e0) || !m1Var.b()) {
            return this;
        }
        return new o1(new e0(((e0) this.f43111a).j(), ((e0) this.f43111a).i(), false));
    }

    @NotNull
    public g0 n(@NotNull g0 g0Var, @NotNull v1 v1Var) {
        if (g0Var == null) {
            a(9);
        }
        if (v1Var == null) {
            a(10);
        }
        if (k()) {
            if (g0Var == null) {
                a(11);
            }
            return g0Var;
        }
        try {
            g0 type = u(new l1(v1Var, g0Var), (f1) null, 0).getType();
            if (type == null) {
                a(12);
            }
            return type;
        } catch (c e10) {
            kotlin.reflect.jvm.internal.impl.types.error.h d10 = kotlin.reflect.jvm.internal.impl.types.error.k.d(j.UNABLE_TO_SUBSTITUTE_TYPE, e10.getMessage());
            if (d10 == null) {
                a(13);
            }
            return d10;
        }
    }

    public g0 p(@NotNull g0 g0Var, @NotNull v1 v1Var) {
        if (g0Var == null) {
            a(14);
        }
        if (v1Var == null) {
            a(15);
        }
        j1 q10 = q(new l1(v1Var, j().g(g0Var, v1Var)));
        if (q10 == null) {
            return null;
        }
        return q10.getType();
    }

    public j1 q(@NotNull j1 j1Var) {
        if (j1Var == null) {
            a(16);
        }
        j1 t10 = t(j1Var);
        if (this.f43111a.a() || this.f43111a.b()) {
            return fn.b.c(t10, this.f43111a.b());
        }
        return t10;
    }

    public j1 t(@NotNull j1 j1Var) {
        if (j1Var == null) {
            a(17);
        }
        if (k()) {
            return j1Var;
        }
        try {
            return u(j1Var, (f1) null, 0);
        } catch (c unused) {
            return null;
        }
    }
}
