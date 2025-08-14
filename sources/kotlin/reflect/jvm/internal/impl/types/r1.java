package kotlin.reflect.jvm.internal.impl.types;

import com.google.android.exoplayer2.upstream.CmcdHeadersFactory;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.types.checker.g;
import kotlin.reflect.jvm.internal.impl.types.checker.m;
import kotlin.reflect.jvm.internal.impl.types.error.j;
import kotlin.reflect.jvm.internal.impl.types.error.k;
import org.jetbrains.annotations.NotNull;
import pl.e;
import pl.f1;
import pl.h;

public class r1 {

    /* renamed from: a  reason: collision with root package name */
    public static final o0 f43125a = k.d(j.DONT_CARE, new String[0]);

    /* renamed from: b  reason: collision with root package name */
    public static final o0 f43126b = k.d(j.UNINFERRED_LAMBDA_PARAMETER_TYPE, new String[0]);
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final o0 f43127c = new a("NO_EXPECTED_TYPE");

    /* renamed from: d  reason: collision with root package name */
    public static final o0 f43128d = new a("UNIT_EXPECTED_TYPE");

    public static class a extends r {

        /* renamed from: b  reason: collision with root package name */
        private final String f43129b;

        public a(String str) {
            this.f43129b = str;
        }

        /* JADX WARNING: Removed duplicated region for block: B:21:0x0036  */
        /* JADX WARNING: Removed duplicated region for block: B:24:0x003e  */
        /* JADX WARNING: Removed duplicated region for block: B:26:0x0044  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private static /* synthetic */ void W0(int r9) {
            /*
                r0 = 4
                r1 = 1
                if (r9 == r1) goto L_0x0009
                if (r9 == r0) goto L_0x0009
                java.lang.String r2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
                goto L_0x000b
            L_0x0009:
                java.lang.String r2 = "@NotNull method %s.%s must not return null"
            L_0x000b:
                r3 = 3
                r4 = 2
                if (r9 == r1) goto L_0x0013
                if (r9 == r0) goto L_0x0013
                r5 = 3
                goto L_0x0014
            L_0x0013:
                r5 = 2
            L_0x0014:
                java.lang.Object[] r5 = new java.lang.Object[r5]
                java.lang.String r6 = "kotlin/reflect/jvm/internal/impl/types/TypeUtils$SpecialType"
                r7 = 0
                if (r9 == r1) goto L_0x0030
                if (r9 == r4) goto L_0x002b
                if (r9 == r3) goto L_0x0026
                if (r9 == r0) goto L_0x0030
                java.lang.String r8 = "newAttributes"
                r5[r7] = r8
                goto L_0x0032
            L_0x0026:
                java.lang.String r8 = "kotlinTypeRefiner"
                r5[r7] = r8
                goto L_0x0032
            L_0x002b:
                java.lang.String r8 = "delegate"
                r5[r7] = r8
                goto L_0x0032
            L_0x0030:
                r5[r7] = r6
            L_0x0032:
                java.lang.String r7 = "refine"
                if (r9 == r1) goto L_0x003e
                if (r9 == r0) goto L_0x003b
                r5[r1] = r6
                goto L_0x0042
            L_0x003b:
                r5[r1] = r7
                goto L_0x0042
            L_0x003e:
                java.lang.String r6 = "toString"
                r5[r1] = r6
            L_0x0042:
                if (r9 == r1) goto L_0x0056
                if (r9 == r4) goto L_0x0052
                if (r9 == r3) goto L_0x004f
                if (r9 == r0) goto L_0x0056
                java.lang.String r3 = "replaceAttributes"
                r5[r4] = r3
                goto L_0x0056
            L_0x004f:
                r5[r4] = r7
                goto L_0x0056
            L_0x0052:
                java.lang.String r3 = "replaceDelegate"
                r5[r4] = r3
            L_0x0056:
                java.lang.String r2 = java.lang.String.format(r2, r5)
                if (r9 == r1) goto L_0x0064
                if (r9 == r0) goto L_0x0064
                java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
                r9.<init>(r2)
                goto L_0x0069
            L_0x0064:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                r9.<init>(r2)
            L_0x0069:
                throw r9
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.types.r1.a.W0(int):void");
        }

        @NotNull
        /* renamed from: R0 */
        public o0 O0(boolean z10) {
            throw new IllegalStateException(this.f43129b);
        }

        @NotNull
        /* renamed from: S0 */
        public o0 Q0(@NotNull b1 b1Var) {
            if (b1Var == null) {
                W0(0);
            }
            throw new IllegalStateException(this.f43129b);
        }

        /* access modifiers changed from: protected */
        @NotNull
        public o0 T0() {
            throw new IllegalStateException(this.f43129b);
        }

        @NotNull
        public r V0(@NotNull o0 o0Var) {
            if (o0Var == null) {
                W0(2);
            }
            throw new IllegalStateException(this.f43129b);
        }

        @NotNull
        /* renamed from: X0 */
        public a U0(@NotNull g gVar) {
            if (gVar == null) {
                W0(3);
            }
            return this;
        }

        @NotNull
        public String toString() {
            String str = this.f43129b;
            if (str == null) {
                W0(1);
            }
            return str;
        }
    }

    private static /* synthetic */ void a(int i10) {
        String str;
        int i11;
        Throwable th2;
        int i12 = i10;
        if (!(i12 == 4 || i12 == 9 || i12 == 11 || i12 == 15 || i12 == 17 || i12 == 19 || i12 == 26 || i12 == 35 || i12 == 48 || i12 == 53 || i12 == 6 || i12 == 7)) {
            switch (i12) {
                case 56:
                case 57:
                case 58:
                case 59:
                    break;
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
        }
        str = "@NotNull method %s.%s must not return null";
        if (!(i12 == 4 || i12 == 9 || i12 == 11 || i12 == 15 || i12 == 17 || i12 == 19 || i12 == 26 || i12 == 35 || i12 == 48 || i12 == 53 || i12 == 6 || i12 == 7)) {
            switch (i12) {
                case 56:
                case 57:
                case 58:
                case 59:
                    break;
                default:
                    i11 = 3;
                    break;
            }
        }
        i11 = 2;
        Object[] objArr = new Object[i11];
        switch (i12) {
            case 4:
            case 6:
            case 7:
            case 9:
            case 11:
            case 15:
            case 17:
            case 19:
            case 26:
            case 35:
            case 48:
            case 53:
            case 56:
            case 57:
            case 58:
            case 59:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/TypeUtils";
                break;
            case 12:
                objArr[0] = "typeConstructor";
                break;
            case 13:
                objArr[0] = "unsubstitutedMemberScope";
                break;
            case 14:
                objArr[0] = "refinedTypeFactory";
                break;
            case 16:
                objArr[0] = "parameters";
                break;
            case 20:
                objArr[0] = "subType";
                break;
            case 21:
                objArr[0] = "superType";
                break;
            case 22:
                objArr[0] = "substitutor";
                break;
            case 24:
                objArr[0] = "result";
                break;
            case 31:
            case 33:
                objArr[0] = "clazz";
                break;
            case 32:
                objArr[0] = "typeArguments";
                break;
            case 34:
                objArr[0] = "projections";
                break;
            case 36:
                objArr[0] = CmcdHeadersFactory.OBJECT_TYPE_AUDIO_ONLY;
                break;
            case 37:
                objArr[0] = "b";
                break;
            case 39:
                objArr[0] = "typeParameters";
                break;
            case 41:
                objArr[0] = "typeParameterConstructors";
                break;
            case 42:
                objArr[0] = "specialType";
                break;
            case 43:
            case 44:
                objArr[0] = "isSpecialType";
                break;
            case 45:
            case 46:
                objArr[0] = "parameterDescriptor";
                break;
            case 47:
            case 51:
                objArr[0] = "numberValueTypeConstructor";
                break;
            case 49:
            case 50:
                objArr[0] = "supertypes";
                break;
            case 52:
            case 55:
                objArr[0] = "expectedType";
                break;
            case 54:
                objArr[0] = "literalTypeConstructor";
                break;
            default:
                objArr[0] = SessionDescription.ATTR_TYPE;
                break;
        }
        if (i12 != 4) {
            if (i12 != 9) {
                if (i12 == 11 || i12 == 15) {
                    objArr[1] = "makeUnsubstitutedType";
                } else if (i12 == 17) {
                    objArr[1] = "getDefaultTypeProjections";
                } else if (i12 == 19) {
                    objArr[1] = "getImmediateSupertypes";
                } else if (i12 == 26) {
                    objArr[1] = "getAllSupertypes";
                } else if (i12 == 35) {
                    objArr[1] = "substituteProjectionsForParameters";
                } else if (i12 != 48) {
                    if (i12 != 53) {
                        if (!(i12 == 6 || i12 == 7)) {
                            switch (i12) {
                                case 56:
                                case 57:
                                case 58:
                                case 59:
                                    break;
                                default:
                                    objArr[1] = "kotlin/reflect/jvm/internal/impl/types/TypeUtils";
                                    break;
                            }
                        }
                    }
                    objArr[1] = "getPrimitiveNumberType";
                } else {
                    objArr[1] = "getDefaultPrimitiveNumberType";
                }
            }
            objArr[1] = "makeNullableIfNeeded";
        } else {
            objArr[1] = "makeNullableAsSpecified";
        }
        switch (i12) {
            case 1:
                objArr[2] = "makeNullable";
                break;
            case 2:
                objArr[2] = "makeNotNullable";
                break;
            case 3:
                objArr[2] = "makeNullableAsSpecified";
                break;
            case 4:
            case 6:
            case 7:
            case 9:
            case 11:
            case 15:
            case 17:
            case 19:
            case 26:
            case 35:
            case 48:
            case 53:
            case 56:
            case 57:
            case 58:
            case 59:
                break;
            case 5:
            case 8:
                objArr[2] = "makeNullableIfNeeded";
                break;
            case 10:
                objArr[2] = "canHaveSubtypes";
                break;
            case 12:
            case 13:
            case 14:
                objArr[2] = "makeUnsubstitutedType";
                break;
            case 16:
                objArr[2] = "getDefaultTypeProjections";
                break;
            case 18:
                objArr[2] = "getImmediateSupertypes";
                break;
            case 20:
            case 21:
            case 22:
                objArr[2] = "createSubstitutedSupertype";
                break;
            case 23:
            case 24:
                objArr[2] = "collectAllSupertypes";
                break;
            case 25:
                objArr[2] = "getAllSupertypes";
                break;
            case 27:
                objArr[2] = "isNullableType";
                break;
            case 28:
                objArr[2] = "acceptsNullable";
                break;
            case 29:
                objArr[2] = "hasNullableSuperType";
                break;
            case 30:
                objArr[2] = "getClassDescriptor";
                break;
            case 31:
            case 32:
                objArr[2] = "substituteParameters";
                break;
            case 33:
            case 34:
                objArr[2] = "substituteProjectionsForParameters";
                break;
            case 36:
            case 37:
                objArr[2] = "equalTypes";
                break;
            case 38:
            case 39:
                objArr[2] = "dependsOnTypeParameters";
                break;
            case 40:
            case 41:
                objArr[2] = "dependsOnTypeConstructors";
                break;
            case 42:
            case 43:
            case 44:
                objArr[2] = "contains";
                break;
            case 45:
            case 46:
                objArr[2] = "makeStarProjection";
                break;
            case 47:
            case 49:
                objArr[2] = "getDefaultPrimitiveNumberType";
                break;
            case 50:
                objArr[2] = "findByFqName";
                break;
            case 51:
            case 52:
            case 54:
            case 55:
                objArr[2] = "getPrimitiveNumberType";
                break;
            case 60:
                objArr[2] = "isTypeParameter";
                break;
            case 61:
                objArr[2] = "isReifiedTypeParameter";
                break;
            case 62:
                objArr[2] = "isNonReifiedTypeParameter";
                break;
            case 63:
                objArr[2] = "getTypeParameterDescriptorOrNull";
                break;
            default:
                objArr[2] = "noExpectedType";
                break;
        }
        String format = String.format(str, objArr);
        if (!(i12 == 4 || i12 == 9 || i12 == 11 || i12 == 15 || i12 == 17 || i12 == 19 || i12 == 26 || i12 == 35 || i12 == 48 || i12 == 53 || i12 == 6 || i12 == 7)) {
            switch (i12) {
                case 56:
                case 57:
                case 58:
                case 59:
                    break;
                default:
                    th2 = new IllegalArgumentException(format);
                    break;
            }
        }
        th2 = new IllegalStateException(format);
        throw th2;
    }

    public static boolean b(@NotNull g0 g0Var) {
        if (g0Var == null) {
            a(28);
        }
        if (g0Var.L0()) {
            return true;
        }
        if (!d0.b(g0Var) || !b(d0.a(g0Var).T0())) {
            return false;
        }
        return true;
    }

    public static boolean c(g0 g0Var, @NotNull Function1<u1, Boolean> function1) {
        if (function1 == null) {
            a(43);
        }
        return d(g0Var, function1, (jn.g<g0>) null);
    }

    private static boolean d(g0 g0Var, @NotNull Function1<u1, Boolean> function1, jn.g<g0> gVar) {
        a0 a0Var;
        if (function1 == null) {
            a(44);
        }
        if (g0Var == null) {
            return false;
        }
        u1 N0 = g0Var.N0();
        if (w(g0Var)) {
            return function1.invoke(N0).booleanValue();
        }
        if (gVar != null && gVar.contains(g0Var)) {
            return false;
        }
        if (function1.invoke(N0).booleanValue()) {
            return true;
        }
        if (gVar == null) {
            gVar = jn.g.b();
        }
        gVar.add(g0Var);
        if (N0 instanceof a0) {
            a0Var = (a0) N0;
        } else {
            a0Var = null;
        }
        if (a0Var != null && (d(a0Var.S0(), function1, gVar) || d(a0Var.T0(), function1, gVar))) {
            return true;
        }
        if ((N0 instanceof p) && d(((p) N0).W0(), function1, gVar)) {
            return true;
        }
        f1 K0 = g0Var.K0();
        if (K0 instanceof f0) {
            for (g0 d10 : ((f0) K0).i()) {
                if (d(d10, function1, gVar)) {
                    return true;
                }
            }
            return false;
        }
        for (j1 next : g0Var.I0()) {
            if (!next.a()) {
                if (d(next.getType(), function1, gVar)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static g0 e(@NotNull g0 g0Var, @NotNull g0 g0Var2, @NotNull o1 o1Var) {
        if (g0Var == null) {
            a(20);
        }
        if (g0Var2 == null) {
            a(21);
        }
        if (o1Var == null) {
            a(22);
        }
        g0 p10 = o1Var.p(g0Var2, v1.INVARIANT);
        if (p10 != null) {
            return q(p10, g0Var.L0());
        }
        return null;
    }

    public static e f(@NotNull g0 g0Var) {
        if (g0Var == null) {
            a(30);
        }
        h n10 = g0Var.K0().n();
        if (n10 instanceof e) {
            return (e) n10;
        }
        return null;
    }

    @NotNull
    public static List<j1> g(@NotNull List<f1> list) {
        if (list == null) {
            a(16);
        }
        ArrayList arrayList = new ArrayList(list.size());
        for (f1 n10 : list) {
            arrayList.add(new l1(n10.n()));
        }
        List<j1> T0 = z.T0(arrayList);
        if (T0 == null) {
            a(17);
        }
        return T0;
    }

    @NotNull
    public static List<g0> h(@NotNull g0 g0Var) {
        if (g0Var == null) {
            a(18);
        }
        o1 f10 = o1.f(g0Var);
        Collection<g0> i10 = g0Var.K0().i();
        ArrayList arrayList = new ArrayList(i10.size());
        for (g0 e10 : i10) {
            g0 e11 = e(g0Var, e10, f10);
            if (e11 != null) {
                arrayList.add(e11);
            }
        }
        return arrayList;
    }

    public static f1 i(@NotNull g0 g0Var) {
        if (g0Var == null) {
            a(63);
        }
        if (g0Var.K0().n() instanceof f1) {
            return (f1) g0Var.K0().n();
        }
        return null;
    }

    public static boolean j(@NotNull g0 g0Var) {
        if (g0Var == null) {
            a(29);
        }
        if (g0Var.K0().n() instanceof e) {
            return false;
        }
        for (g0 l10 : h(g0Var)) {
            if (l(l10)) {
                return true;
            }
        }
        return false;
    }

    public static boolean k(g0 g0Var) {
        return g0Var != null && g0Var.K0() == f43125a.K0();
    }

    public static boolean l(@NotNull g0 g0Var) {
        if (g0Var == null) {
            a(27);
        }
        if (g0Var.L0()) {
            return true;
        }
        if (d0.b(g0Var) && l(d0.a(g0Var).T0())) {
            return true;
        }
        if (s0.c(g0Var)) {
            return false;
        }
        if (m(g0Var)) {
            return j(g0Var);
        }
        if (g0Var instanceof e) {
            f1 a10 = ((e) g0Var).T0().a();
            if (a10 == null || j(a10.n())) {
                return true;
            }
            return false;
        }
        f1 K0 = g0Var.K0();
        if (K0 instanceof f0) {
            for (g0 l10 : K0.i()) {
                if (l(l10)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean m(@NotNull g0 g0Var) {
        if (g0Var == null) {
            a(60);
        }
        return i(g0Var) != null || (g0Var.K0() instanceof m);
    }

    @NotNull
    public static g0 n(@NotNull g0 g0Var) {
        if (g0Var == null) {
            a(2);
        }
        return p(g0Var, false);
    }

    @NotNull
    public static g0 o(@NotNull g0 g0Var) {
        if (g0Var == null) {
            a(1);
        }
        return p(g0Var, true);
    }

    @NotNull
    public static g0 p(@NotNull g0 g0Var, boolean z10) {
        if (g0Var == null) {
            a(3);
        }
        u1 O0 = g0Var.N0().O0(z10);
        if (O0 == null) {
            a(4);
        }
        return O0;
    }

    @NotNull
    public static g0 q(@NotNull g0 g0Var, boolean z10) {
        if (g0Var == null) {
            a(8);
        }
        if (z10) {
            return o(g0Var);
        }
        if (g0Var == null) {
            a(9);
        }
        return g0Var;
    }

    @NotNull
    public static o0 r(@NotNull o0 o0Var, boolean z10) {
        if (o0Var == null) {
            a(5);
        }
        if (z10) {
            o0 R0 = o0Var.R0(true);
            if (R0 == null) {
                a(6);
            }
            return R0;
        }
        if (o0Var == null) {
            a(7);
        }
        return o0Var;
    }

    @NotNull
    public static j1 s(@NotNull f1 f1Var) {
        if (f1Var == null) {
            a(45);
        }
        return new StarProjectionImpl(f1Var);
    }

    @NotNull
    public static j1 t(@NotNull f1 f1Var, y yVar) {
        if (f1Var == null) {
            a(46);
        }
        if (yVar.b() == q1.SUPERTYPE) {
            return new l1(u0.b(f1Var));
        }
        return new StarProjectionImpl(f1Var);
    }

    @NotNull
    public static o0 u(@NotNull f1 f1Var, @NotNull kotlin.reflect.jvm.internal.impl.resolve.scopes.h hVar, @NotNull Function1<g, o0> function1) {
        if (f1Var == null) {
            a(12);
        }
        if (hVar == null) {
            a(13);
        }
        if (function1 == null) {
            a(14);
        }
        o0 l10 = h0.l(b1.f42936b.h(), f1Var, g(f1Var.getParameters()), false, hVar, function1);
        if (l10 == null) {
            a(15);
        }
        return l10;
    }

    @NotNull
    public static o0 v(h hVar, kotlin.reflect.jvm.internal.impl.resolve.scopes.h hVar2, Function1<g, o0> function1) {
        if (!k.m(hVar)) {
            return u(hVar.i(), hVar2, function1);
        }
        kotlin.reflect.jvm.internal.impl.types.error.h d10 = k.d(j.UNABLE_TO_SUBSTITUTE_TYPE, hVar.toString());
        if (d10 == null) {
            a(11);
        }
        return d10;
    }

    public static boolean w(@NotNull g0 g0Var) {
        if (g0Var == null) {
            a(0);
        }
        return g0Var == f43127c || g0Var == f43128d;
    }
}
