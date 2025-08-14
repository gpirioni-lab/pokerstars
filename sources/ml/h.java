package ml;

import bn.g;
import bn.i;
import bn.n;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.types.c1;
import kotlin.reflect.jvm.internal.impl.types.f1;
import kotlin.reflect.jvm.internal.impl.types.g0;
import kotlin.reflect.jvm.internal.impl.types.l1;
import kotlin.reflect.jvm.internal.impl.types.o0;
import kotlin.reflect.jvm.internal.impl.types.r1;
import kotlin.reflect.jvm.internal.impl.types.v1;
import ml.k;
import nm.f;
import org.jetbrains.annotations.NotNull;
import pl.h0;
import pl.l0;
import pl.m;
import pl.q0;
import pl.s;
import pl.u0;
import pl.v0;
import pl.w0;
import ql.a;
import ql.c;
import rl.x;

public abstract class h {

    /* renamed from: g  reason: collision with root package name */
    public static final f f43868g = f.p("<built-ins module>");
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public x f43869a;

    /* renamed from: b  reason: collision with root package name */
    private i<x> f43870b;

    /* renamed from: c  reason: collision with root package name */
    private final i<e> f43871c;

    /* renamed from: d  reason: collision with root package name */
    private final i<Collection<q0>> f43872d;

    /* renamed from: e  reason: collision with root package name */
    private final g<f, pl.e> f43873e;

    /* renamed from: f  reason: collision with root package name */
    private final n f43874f;

    class a implements Function0<Collection<q0>> {
        a() {
        }

        /* renamed from: a */
        public Collection<q0> invoke() {
            return Arrays.asList(new q0[]{h.this.r().A(k.f43920v), h.this.r().A(k.f43922x), h.this.r().A(k.f43923y), h.this.r().A(k.f43921w)});
        }
    }

    class b implements Function0<e> {
        b() {
        }

        /* renamed from: a */
        public e invoke() {
            EnumMap enumMap = new EnumMap(i.class);
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            for (i iVar : i.values()) {
                o0 b10 = h.this.q(iVar.getTypeName().c());
                o0 b11 = h.this.q(iVar.getArrayTypeName().c());
                enumMap.put(iVar, b11);
                hashMap.put(b10, b11);
                hashMap2.put(b11, b10);
            }
            return new e(enumMap, hashMap, hashMap2, (a) null);
        }
    }

    class c implements Function1<f, pl.e> {
        c() {
        }

        /* renamed from: a */
        public pl.e invoke(f fVar) {
            pl.h e10 = h.this.s().e(fVar, wl.d.FROM_BUILTINS);
            if (e10 == null) {
                throw new AssertionError("Built-in class " + k.f43920v.c(fVar) + " is not found");
            } else if (e10 instanceof pl.e) {
                return (pl.e) e10;
            } else {
                throw new AssertionError("Must be a class descriptor " + fVar + ", but was " + e10);
            }
        }
    }

    class d implements Function0<Void> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ x f43878a;

        d(x xVar) {
            this.f43878a = xVar;
        }

        /* renamed from: a */
        public Void invoke() {
            if (h.this.f43869a == null) {
                x unused = h.this.f43869a = this.f43878a;
                return null;
            }
            throw new AssertionError("Built-ins module is already set: " + h.this.f43869a + " (attempting to reset to " + this.f43878a + ")");
        }
    }

    private static class e {

        /* renamed from: a  reason: collision with root package name */
        public final Map<i, o0> f43880a;

        /* renamed from: b  reason: collision with root package name */
        public final Map<g0, o0> f43881b;

        /* renamed from: c  reason: collision with root package name */
        public final Map<o0, o0> f43882c;

        /* synthetic */ e(Map map, Map map2, Map map3, a aVar) {
            this(map, map2, map3);
        }

        private static /* synthetic */ void a(int i10) {
            Object[] objArr = new Object[3];
            if (i10 == 1) {
                objArr[0] = "primitiveKotlinTypeToKotlinArrayType";
            } else if (i10 != 2) {
                objArr[0] = "primitiveTypeToArrayKotlinType";
            } else {
                objArr[0] = "kotlinArrayTypeToPrimitiveKotlinType";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$Primitives";
            objArr[2] = "<init>";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        private e(@NotNull Map<i, o0> map, @NotNull Map<g0, o0> map2, @NotNull Map<o0, o0> map3) {
            if (map == null) {
                a(0);
            }
            if (map2 == null) {
                a(1);
            }
            if (map3 == null) {
                a(2);
            }
            this.f43880a = map;
            this.f43881b = map2;
            this.f43882c = map3;
        }
    }

    protected h(@NotNull n nVar) {
        if (nVar == null) {
            a(0);
        }
        this.f43874f = nVar;
        this.f43872d = nVar.c(new a());
        this.f43871c = nVar.c(new b());
        this.f43873e = nVar.i(new c());
    }

    private static g0 A(@NotNull g0 g0Var, @NotNull h0 h0Var) {
        nm.b k10;
        nm.b a10;
        pl.e a11;
        if (g0Var == null) {
            a(71);
        }
        if (h0Var == null) {
            a(72);
        }
        pl.h n10 = g0Var.K0().n();
        if (n10 == null) {
            return null;
        }
        o oVar = o.f43978a;
        if (!oVar.b(n10.getName()) || (k10 = tm.c.k(n10)) == null || (a10 = oVar.a(k10)) == null || (a11 = pl.x.a(h0Var, a10)) == null) {
            return null;
        }
        return a11.n();
    }

    public static boolean A0(@NotNull g0 g0Var) {
        if (g0Var == null) {
            a(129);
        }
        return i0(g0Var, k.a.E0.j());
    }

    public static boolean B0(@NotNull m mVar) {
        if (mVar == null) {
            a(10);
        }
        while (mVar != null) {
            if (mVar instanceof l0) {
                return ((l0) mVar).f().i(k.f43919u);
            }
            mVar = mVar.b();
        }
        return false;
    }

    public static boolean C0(@NotNull g0 g0Var) {
        if (g0Var == null) {
            a(142);
        }
        return m0(g0Var, k.a.f43935f);
    }

    public static boolean D0(@NotNull g0 g0Var) {
        if (g0Var == null) {
            a(132);
        }
        return x0(g0Var) || A0(g0Var) || y0(g0Var) || z0(g0Var);
    }

    public static i N(@NotNull g0 g0Var) {
        if (g0Var == null) {
            a(92);
        }
        pl.h n10 = g0Var.K0().n();
        if (n10 == null) {
            return null;
        }
        return P(n10);
    }

    public static i P(@NotNull m mVar) {
        if (mVar == null) {
            a(77);
        }
        if (k.a.I0.contains(mVar.getName())) {
            return k.a.K0.get(pm.e.m(mVar));
        }
        return null;
    }

    @NotNull
    private pl.e Q(@NotNull i iVar) {
        if (iVar == null) {
            a(16);
        }
        return p(iVar.getTypeName().c());
    }

    public static i S(@NotNull m mVar) {
        if (mVar == null) {
            a(76);
        }
        if (k.a.H0.contains(mVar.getName())) {
            return k.a.J0.get(pm.e.m(mVar));
        }
        return null;
    }

    private static /* synthetic */ void a(int i10) {
        String str;
        int i11;
        Throwable th2;
        switch (i10) {
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 11:
            case 13:
            case 15:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 47:
            case 48:
            case 49:
            case 50:
            case 51:
            case 52:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 68:
            case 69:
            case 70:
            case 74:
            case 81:
            case 84:
            case 86:
            case 87:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 11:
            case 13:
            case 15:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 47:
            case 48:
            case 49:
            case 50:
            case 51:
            case 52:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 68:
            case 69:
            case 70:
            case 74:
            case 81:
            case 84:
            case 86:
            case 87:
                i11 = 2;
                break;
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
            case 72:
                objArr[0] = "module";
                break;
            case 2:
                objArr[0] = "computation";
                break;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 11:
            case 13:
            case 15:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 47:
            case 48:
            case 49:
            case 50:
            case 51:
            case 52:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 68:
            case 69:
            case 70:
            case 74:
            case 81:
            case 84:
            case 86:
            case 87:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns";
                break;
            case 9:
            case 10:
            case 76:
            case 77:
            case 89:
            case 96:
            case 103:
            case 107:
            case 108:
            case SDK_ASSET_ICON_ALERT_ERROR_BLACK_VALUE:
            case SDK_ASSET_ILLUSTRATION_PLAID_OVERLAY_PERSON_VALUE:
            case SDK_ASSET_HEADER_UNDER_CONSTRUCTION_VALUE:
            case SDK_ASSET_ILLUSTRATION_SDK_EMPTY_SVG_VALUE:
            case 157:
            case 158:
            case SDK_ASSET_ILLUSTRATION_INCOME_VALUE:
            case 160:
                objArr[0] = "descriptor";
                break;
            case 12:
            case 98:
            case 100:
            case 102:
            case 104:
            case 106:
            case 135:
                objArr[0] = "fqName";
                break;
            case 14:
                objArr[0] = "simpleName";
                break;
            case 16:
            case 17:
            case 53:
            case 88:
            case 90:
            case 91:
            case 92:
            case 93:
            case 94:
            case 95:
            case 97:
            case 99:
            case 105:
            case 109:
            case 110:
            case 111:
            case 113:
            case 114:
            case 115:
            case 116:
            case 117:
            case 118:
            case 119:
            case 120:
            case 121:
            case 122:
            case 123:
            case 124:
            case 125:
            case 126:
            case 127:
            case 128:
            case 129:
            case 130:
            case 131:
            case 132:
            case 133:
            case 134:
            case 136:
            case 137:
            case 138:
            case 139:
            case SDK_ASSET_ICON_ALERT_ERROR_RED_VALUE:
            case SDK_ASSET_CONNECTIVITY_DOWN_ILLUSTRATION_VALUE:
            case 142:
            case SDK_ASSET_ILLUSTRATION_PLAID_OVERLAY_BANK_VALUE:
            case SDK_ASSET_ILLUSTRATION_PLAID_OVERLAY_ACCOUNT_VALUE:
            case SDK_ASSET_ICON_CHECKMARK_GREEN_SQUARE_CASH_VALUE:
            case SDK_ASSET_ILLUSTRATION_SDK_NAVBAR_PLAID_LOGO_VALUE:
            case 151:
            case 152:
            case 153:
            case 154:
            case 155:
            case 156:
            case SDK_ASSET_ILLUSTRATION_SUPPORT_VALUE:
                objArr[0] = SessionDescription.ATTR_TYPE;
                break;
            case 46:
                objArr[0] = "classSimpleName";
                break;
            case 67:
                objArr[0] = "arrayType";
                break;
            case 71:
                objArr[0] = "notNullArrayType";
                break;
            case 73:
                objArr[0] = "primitiveType";
                break;
            case 75:
                objArr[0] = "kotlinType";
                break;
            case 78:
            case 82:
                objArr[0] = "projectionType";
                break;
            case 79:
            case 83:
            case 85:
                objArr[0] = "argument";
                break;
            case 80:
                objArr[0] = "annotations";
                break;
            case 101:
                objArr[0] = "typeConstructor";
                break;
            case 112:
                objArr[0] = "classDescriptor";
                break;
            case SDK_ASSET_ILLUSTRATION_WARNING_EXIT_SPOT_VALUE:
                objArr[0] = "declarationDescriptor";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        switch (i10) {
            case 3:
                objArr[1] = "getAdditionalClassPartsProvider";
                break;
            case 4:
                objArr[1] = "getPlatformDependentDeclarationFilter";
                break;
            case 5:
                objArr[1] = "getClassDescriptorFactories";
                break;
            case 6:
                objArr[1] = "getStorageManager";
                break;
            case 7:
                objArr[1] = "getBuiltInsModule";
                break;
            case 8:
                objArr[1] = "getBuiltInPackagesImportedByDefault";
                break;
            case 11:
                objArr[1] = "getBuiltInsPackageScope";
                break;
            case 13:
                objArr[1] = "getBuiltInClassByFqName";
                break;
            case 15:
                objArr[1] = "getBuiltInClassByName";
                break;
            case 18:
                objArr[1] = "getSuspendFunction";
                break;
            case 19:
                objArr[1] = "getKFunction";
                break;
            case 20:
                objArr[1] = "getKSuspendFunction";
                break;
            case 21:
                objArr[1] = "getKClass";
                break;
            case 22:
                objArr[1] = "getKCallable";
                break;
            case 23:
                objArr[1] = "getKProperty";
                break;
            case 24:
                objArr[1] = "getKProperty0";
                break;
            case 25:
                objArr[1] = "getKProperty1";
                break;
            case 26:
                objArr[1] = "getKProperty2";
                break;
            case 27:
                objArr[1] = "getKMutableProperty0";
                break;
            case 28:
                objArr[1] = "getKMutableProperty1";
                break;
            case 29:
                objArr[1] = "getKMutableProperty2";
                break;
            case 30:
                objArr[1] = "getIterator";
                break;
            case 31:
                objArr[1] = "getIterable";
                break;
            case 32:
                objArr[1] = "getMutableIterable";
                break;
            case 33:
                objArr[1] = "getMutableIterator";
                break;
            case 34:
                objArr[1] = "getCollection";
                break;
            case 35:
                objArr[1] = "getMutableCollection";
                break;
            case 36:
                objArr[1] = "getList";
                break;
            case 37:
                objArr[1] = "getMutableList";
                break;
            case 38:
                objArr[1] = "getSet";
                break;
            case 39:
                objArr[1] = "getMutableSet";
                break;
            case 40:
                objArr[1] = "getMap";
                break;
            case 41:
                objArr[1] = "getMutableMap";
                break;
            case 42:
                objArr[1] = "getMapEntry";
                break;
            case 43:
                objArr[1] = "getMutableMapEntry";
                break;
            case 44:
                objArr[1] = "getListIterator";
                break;
            case 45:
                objArr[1] = "getMutableListIterator";
                break;
            case 47:
                objArr[1] = "getBuiltInTypeByClassName";
                break;
            case 48:
                objArr[1] = "getNothingType";
                break;
            case 49:
                objArr[1] = "getNullableNothingType";
                break;
            case 50:
                objArr[1] = "getAnyType";
                break;
            case 51:
                objArr[1] = "getNullableAnyType";
                break;
            case 52:
                objArr[1] = "getDefaultBound";
                break;
            case 54:
                objArr[1] = "getPrimitiveKotlinType";
                break;
            case 55:
                objArr[1] = "getNumberType";
                break;
            case 56:
                objArr[1] = "getByteType";
                break;
            case 57:
                objArr[1] = "getShortType";
                break;
            case 58:
                objArr[1] = "getIntType";
                break;
            case 59:
                objArr[1] = "getLongType";
                break;
            case 60:
                objArr[1] = "getFloatType";
                break;
            case 61:
                objArr[1] = "getDoubleType";
                break;
            case 62:
                objArr[1] = "getCharType";
                break;
            case 63:
                objArr[1] = "getBooleanType";
                break;
            case 64:
                objArr[1] = "getUnitType";
                break;
            case 65:
                objArr[1] = "getStringType";
                break;
            case 66:
                objArr[1] = "getIterableType";
                break;
            case 68:
            case 69:
            case 70:
                objArr[1] = "getArrayElementType";
                break;
            case 74:
                objArr[1] = "getPrimitiveArrayKotlinType";
                break;
            case 81:
            case 84:
                objArr[1] = "getArrayType";
                break;
            case 86:
                objArr[1] = "getEnumType";
                break;
            case 87:
                objArr[1] = "getAnnotationType";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns";
                break;
        }
        switch (i10) {
            case 1:
                objArr[2] = "setBuiltInsModule";
                break;
            case 2:
                objArr[2] = "setPostponedBuiltinsModuleComputation";
                break;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 11:
            case 13:
            case 15:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 47:
            case 48:
            case 49:
            case 50:
            case 51:
            case 52:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 68:
            case 69:
            case 70:
            case 74:
            case 81:
            case 84:
            case 86:
            case 87:
                break;
            case 9:
                objArr[2] = "isBuiltIn";
                break;
            case 10:
                objArr[2] = "isUnderKotlinPackage";
                break;
            case 12:
                objArr[2] = "getBuiltInClassByFqName";
                break;
            case 14:
                objArr[2] = "getBuiltInClassByName";
                break;
            case 16:
                objArr[2] = "getPrimitiveClassDescriptor";
                break;
            case 17:
                objArr[2] = "getPrimitiveArrayClassDescriptor";
                break;
            case 46:
                objArr[2] = "getBuiltInTypeByClassName";
                break;
            case 53:
                objArr[2] = "getPrimitiveKotlinType";
                break;
            case 67:
                objArr[2] = "getArrayElementType";
                break;
            case 71:
            case 72:
                objArr[2] = "getElementTypeForUnsignedArray";
                break;
            case 73:
                objArr[2] = "getPrimitiveArrayKotlinType";
                break;
            case 75:
                objArr[2] = "getPrimitiveArrayKotlinTypeByPrimitiveKotlinType";
                break;
            case 76:
            case 93:
                objArr[2] = "getPrimitiveType";
                break;
            case 77:
                objArr[2] = "getPrimitiveArrayType";
                break;
            case 78:
            case 79:
            case 80:
            case 82:
            case 83:
                objArr[2] = "getArrayType";
                break;
            case 85:
                objArr[2] = "getEnumType";
                break;
            case 88:
                objArr[2] = "isArray";
                break;
            case 89:
            case 90:
                objArr[2] = "isArrayOrPrimitiveArray";
                break;
            case 91:
                objArr[2] = "isPrimitiveArray";
                break;
            case 92:
                objArr[2] = "getPrimitiveArrayElementType";
                break;
            case 94:
                objArr[2] = "isPrimitiveType";
                break;
            case 95:
                objArr[2] = "isPrimitiveTypeOrNullablePrimitiveType";
                break;
            case 96:
                objArr[2] = "isPrimitiveClass";
                break;
            case 97:
            case 98:
            case 99:
            case 100:
                objArr[2] = "isConstructedFromGivenClass";
                break;
            case 101:
            case 102:
                objArr[2] = "isTypeConstructorForGivenClass";
                break;
            case 103:
            case 104:
                objArr[2] = "classFqNameEquals";
                break;
            case 105:
            case 106:
                objArr[2] = "isNotNullConstructedFromGivenClass";
                break;
            case 107:
                objArr[2] = "isSpecialClassWithNoSupertypes";
                break;
            case 108:
            case 109:
                objArr[2] = "isAny";
                break;
            case 110:
            case 112:
                objArr[2] = "isBoolean";
                break;
            case 111:
                objArr[2] = "isBooleanOrNullableBoolean";
                break;
            case 113:
                objArr[2] = "isNumber";
                break;
            case 114:
                objArr[2] = "isChar";
                break;
            case 115:
                objArr[2] = "isCharOrNullableChar";
                break;
            case 116:
                objArr[2] = "isInt";
                break;
            case 117:
                objArr[2] = "isByte";
                break;
            case 118:
                objArr[2] = "isLong";
                break;
            case 119:
                objArr[2] = "isLongOrNullableLong";
                break;
            case 120:
                objArr[2] = "isShort";
                break;
            case 121:
                objArr[2] = "isFloat";
                break;
            case 122:
                objArr[2] = "isFloatOrNullableFloat";
                break;
            case 123:
                objArr[2] = "isDouble";
                break;
            case 124:
                objArr[2] = "isUByte";
                break;
            case 125:
                objArr[2] = "isUShort";
                break;
            case 126:
                objArr[2] = "isUInt";
                break;
            case 127:
                objArr[2] = "isULong";
                break;
            case 128:
                objArr[2] = "isUByteArray";
                break;
            case 129:
                objArr[2] = "isUShortArray";
                break;
            case 130:
                objArr[2] = "isUIntArray";
                break;
            case 131:
                objArr[2] = "isULongArray";
                break;
            case 132:
                objArr[2] = "isUnsignedArrayType";
                break;
            case 133:
                objArr[2] = "isDoubleOrNullableDouble";
                break;
            case 134:
            case 135:
                objArr[2] = "isConstructedFromGivenClassAndNotNullable";
                break;
            case 136:
                objArr[2] = "isNothing";
                break;
            case 137:
                objArr[2] = "isNullableNothing";
                break;
            case 138:
                objArr[2] = "isNothingOrNullableNothing";
                break;
            case 139:
                objArr[2] = "isAnyOrNullableAny";
                break;
            case SDK_ASSET_ICON_ALERT_ERROR_RED_VALUE:
                objArr[2] = "isNullableAny";
                break;
            case SDK_ASSET_CONNECTIVITY_DOWN_ILLUSTRATION_VALUE:
                objArr[2] = "isDefaultBound";
                break;
            case 142:
                objArr[2] = "isUnit";
                break;
            case SDK_ASSET_ICON_ALERT_ERROR_BLACK_VALUE:
                objArr[2] = "mayReturnNonUnitValue";
                break;
            case SDK_ASSET_ILLUSTRATION_PLAID_OVERLAY_BANK_VALUE:
                objArr[2] = "isUnitOrNullableUnit";
                break;
            case SDK_ASSET_ILLUSTRATION_PLAID_OVERLAY_ACCOUNT_VALUE:
                objArr[2] = "isBooleanOrSubtype";
                break;
            case SDK_ASSET_ILLUSTRATION_PLAID_OVERLAY_PERSON_VALUE:
                objArr[2] = "isMemberOfAny";
                break;
            case SDK_ASSET_HEADER_UNDER_CONSTRUCTION_VALUE:
            case SDK_ASSET_ICON_CHECKMARK_GREEN_SQUARE_CASH_VALUE:
                objArr[2] = "isEnum";
                break;
            case SDK_ASSET_ILLUSTRATION_SDK_EMPTY_SVG_VALUE:
            case SDK_ASSET_ILLUSTRATION_SDK_NAVBAR_PLAID_LOGO_VALUE:
                objArr[2] = "isComparable";
                break;
            case 151:
                objArr[2] = "isCollectionOrNullableCollection";
                break;
            case 152:
                objArr[2] = "isListOrNullableList";
                break;
            case 153:
                objArr[2] = "isSetOrNullableSet";
                break;
            case 154:
                objArr[2] = "isMapOrNullableMap";
                break;
            case 155:
                objArr[2] = "isIterableOrNullableIterable";
                break;
            case 156:
                objArr[2] = "isThrowableOrNullableThrowable";
                break;
            case 157:
                objArr[2] = "isThrowable";
                break;
            case 158:
                objArr[2] = "isKClass";
                break;
            case SDK_ASSET_ILLUSTRATION_INCOME_VALUE:
                objArr[2] = "isNonPrimitiveArray";
                break;
            case 160:
                objArr[2] = "isCloneable";
                break;
            case SDK_ASSET_ILLUSTRATION_WARNING_EXIT_SPOT_VALUE:
                objArr[2] = "isDeprecated";
                break;
            case SDK_ASSET_ILLUSTRATION_SUPPORT_VALUE:
                objArr[2] = "isNotNullOrNullableFunctionSupertype";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String format = String.format(str, objArr);
        switch (i10) {
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 11:
            case 13:
            case 15:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 47:
            case 48:
            case 49:
            case 50:
            case 51:
            case 52:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 68:
            case 69:
            case 70:
            case 74:
            case 81:
            case 84:
            case 86:
            case 87:
                th2 = new IllegalStateException(format);
                break;
            default:
                th2 = new IllegalArgumentException(format);
                break;
        }
        throw th2;
    }

    public static boolean a0(@NotNull pl.e eVar) {
        if (eVar == null) {
            a(108);
        }
        return e(eVar, k.a.f43927b);
    }

    public static boolean b0(@NotNull g0 g0Var) {
        if (g0Var == null) {
            a(139);
        }
        return h0(g0Var, k.a.f43927b);
    }

    public static boolean c0(@NotNull g0 g0Var) {
        if (g0Var == null) {
            a(88);
        }
        return h0(g0Var, k.a.f43941i);
    }

    public static boolean d0(@NotNull g0 g0Var) {
        if (g0Var == null) {
            a(90);
        }
        return c0(g0Var) || q0(g0Var);
    }

    private static boolean e(@NotNull pl.h hVar, @NotNull nm.d dVar) {
        if (hVar == null) {
            a(103);
        }
        if (dVar == null) {
            a(104);
        }
        if (!hVar.getName().equals(dVar.i()) || !dVar.equals(pm.e.m(hVar))) {
            return false;
        }
        return true;
    }

    public static boolean e0(@NotNull pl.e eVar) {
        if (eVar == null) {
            a(89);
        }
        return e(eVar, k.a.f43941i) || P(eVar) != null;
    }

    public static boolean f0(@NotNull g0 g0Var) {
        if (g0Var == null) {
            a(110);
        }
        return i0(g0Var, k.a.f43943j);
    }

    public static boolean g0(@NotNull m mVar) {
        if (mVar == null) {
            a(9);
        }
        return pm.e.r(mVar, b.class, false) != null;
    }

    private static boolean h0(@NotNull g0 g0Var, @NotNull nm.d dVar) {
        if (g0Var == null) {
            a(97);
        }
        if (dVar == null) {
            a(98);
        }
        return w0(g0Var.K0(), dVar);
    }

    private static boolean i0(@NotNull g0 g0Var, @NotNull nm.d dVar) {
        if (g0Var == null) {
            a(134);
        }
        if (dVar == null) {
            a(135);
        }
        return h0(g0Var, dVar) && !g0Var.L0();
    }

    public static boolean j0(@NotNull g0 g0Var) {
        if (g0Var == null) {
            a(com.plaid.internal.f.SDK_ASSET_CONNECTIVITY_DOWN_ILLUSTRATION_VALUE);
        }
        return p0(g0Var);
    }

    public static boolean k0(@NotNull m mVar) {
        if (mVar == null) {
            a(com.plaid.internal.f.SDK_ASSET_ILLUSTRATION_WARNING_EXIT_SPOT_VALUE);
        }
        if (mVar.a().getAnnotations().p(k.a.f43973y)) {
            return true;
        }
        if (!(mVar instanceof u0)) {
            return false;
        }
        u0 u0Var = (u0) mVar;
        boolean K = u0Var.K();
        v0 d10 = u0Var.d();
        w0 g10 = u0Var.g();
        if (d10 != null && k0(d10)) {
            if (!K) {
                return true;
            }
            if (g10 == null || !k0(g10)) {
                return false;
            }
            return true;
        }
        return false;
    }

    public static boolean l0(@NotNull pl.e eVar) {
        if (eVar == null) {
            a(158);
        }
        return e(eVar, k.a.f43944j0);
    }

    private static boolean m0(@NotNull g0 g0Var, @NotNull nm.d dVar) {
        if (g0Var == null) {
            a(105);
        }
        if (dVar == null) {
            a(106);
        }
        return !g0Var.L0() && h0(g0Var, dVar);
    }

    public static boolean n0(@NotNull g0 g0Var) {
        if (g0Var == null) {
            a(136);
        }
        if (!o0(g0Var) || r1.l(g0Var)) {
            return false;
        }
        return true;
    }

    public static boolean o0(@NotNull g0 g0Var) {
        if (g0Var == null) {
            a(138);
        }
        return h0(g0Var, k.a.f43929c);
    }

    @NotNull
    private pl.e p(@NotNull String str) {
        if (str == null) {
            a(14);
        }
        pl.e invoke = this.f43873e.invoke(f.m(str));
        if (invoke == null) {
            a(15);
        }
        return invoke;
    }

    public static boolean p0(@NotNull g0 g0Var) {
        if (g0Var == null) {
            a(com.plaid.internal.f.SDK_ASSET_ICON_ALERT_ERROR_RED_VALUE);
        }
        return b0(g0Var) && g0Var.L0();
    }

    /* access modifiers changed from: private */
    @NotNull
    public o0 q(@NotNull String str) {
        if (str == null) {
            a(46);
        }
        o0 n10 = p(str).n();
        if (n10 == null) {
            a(47);
        }
        return n10;
    }

    public static boolean q0(@NotNull g0 g0Var) {
        if (g0Var == null) {
            a(91);
        }
        pl.h n10 = g0Var.K0().n();
        if (n10 == null || P(n10) == null) {
            return false;
        }
        return true;
    }

    public static boolean r0(@NotNull pl.e eVar) {
        if (eVar == null) {
            a(96);
        }
        return S(eVar) != null;
    }

    public static boolean s0(@NotNull g0 g0Var) {
        if (g0Var == null) {
            a(94);
        }
        return !g0Var.L0() && t0(g0Var);
    }

    public static boolean t0(@NotNull g0 g0Var) {
        if (g0Var == null) {
            a(95);
        }
        pl.h n10 = g0Var.K0().n();
        if (!(n10 instanceof pl.e) || !r0((pl.e) n10)) {
            return false;
        }
        return true;
    }

    public static boolean u0(@NotNull pl.e eVar) {
        if (eVar == null) {
            a(107);
        }
        return e(eVar, k.a.f43927b) || e(eVar, k.a.f43929c);
    }

    public static boolean v0(g0 g0Var) {
        return g0Var != null && m0(g0Var, k.a.f43939h);
    }

    public static boolean w0(@NotNull f1 f1Var, @NotNull nm.d dVar) {
        if (f1Var == null) {
            a(101);
        }
        if (dVar == null) {
            a(102);
        }
        pl.h n10 = f1Var.n();
        if (!(n10 instanceof pl.e) || !e(n10, dVar)) {
            return false;
        }
        return true;
    }

    public static boolean x0(@NotNull g0 g0Var) {
        if (g0Var == null) {
            a(128);
        }
        return i0(g0Var, k.a.D0.j());
    }

    public static boolean y0(@NotNull g0 g0Var) {
        if (g0Var == null) {
            a(130);
        }
        return i0(g0Var, k.a.F0.j());
    }

    public static boolean z0(@NotNull g0 g0Var) {
        if (g0Var == null) {
            a(131);
        }
        return i0(g0Var, k.a.G0.j());
    }

    @NotNull
    public o0 B() {
        o0 R = R(i.FLOAT);
        if (R == null) {
            a(60);
        }
        return R;
    }

    @NotNull
    public pl.e C(int i10) {
        return p(k.b(i10));
    }

    @NotNull
    public o0 D() {
        o0 R = R(i.INT);
        if (R == null) {
            a(58);
        }
        return R;
    }

    @NotNull
    public pl.e E() {
        pl.e o10 = o(k.a.f43944j0.l());
        if (o10 == null) {
            a(21);
        }
        return o10;
    }

    public void E0(@NotNull x xVar) {
        if (xVar == null) {
            a(1);
        }
        this.f43874f.d(new d(xVar));
    }

    @NotNull
    public o0 F() {
        o0 R = R(i.LONG);
        if (R == null) {
            a(59);
        }
        return R;
    }

    @NotNull
    public pl.e G() {
        return p("Nothing");
    }

    @NotNull
    public o0 H() {
        o0 n10 = G().n();
        if (n10 == null) {
            a(48);
        }
        return n10;
    }

    @NotNull
    public o0 I() {
        o0 R0 = i().R0(true);
        if (R0 == null) {
            a(51);
        }
        return R0;
    }

    @NotNull
    public o0 J() {
        o0 R0 = H().R0(true);
        if (R0 == null) {
            a(49);
        }
        return R0;
    }

    @NotNull
    public pl.e K() {
        return p("Number");
    }

    @NotNull
    public o0 L() {
        o0 n10 = K().n();
        if (n10 == null) {
            a(55);
        }
        return n10;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public ql.c M() {
        c.b bVar = c.b.f45827a;
        if (bVar == null) {
            a(4);
        }
        return bVar;
    }

    @NotNull
    public o0 O(@NotNull i iVar) {
        if (iVar == null) {
            a(73);
        }
        o0 o0Var = ((e) this.f43871c.invoke()).f43880a.get(iVar);
        if (o0Var == null) {
            a(74);
        }
        return o0Var;
    }

    @NotNull
    public o0 R(@NotNull i iVar) {
        if (iVar == null) {
            a(53);
        }
        o0 n10 = Q(iVar).n();
        if (n10 == null) {
            a(54);
        }
        return n10;
    }

    @NotNull
    public o0 T() {
        o0 R = R(i.SHORT);
        if (R == null) {
            a(57);
        }
        return R;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public n U() {
        n nVar = this.f43874f;
        if (nVar == null) {
            a(6);
        }
        return nVar;
    }

    @NotNull
    public pl.e V() {
        return p("String");
    }

    @NotNull
    public o0 W() {
        o0 n10 = V().n();
        if (n10 == null) {
            a(65);
        }
        return n10;
    }

    @NotNull
    public pl.e X(int i10) {
        pl.e o10 = o(k.f43912n.c(f.m(k.d(i10))));
        if (o10 == null) {
            a(18);
        }
        return o10;
    }

    @NotNull
    public pl.e Y() {
        return p("Unit");
    }

    @NotNull
    public o0 Z() {
        o0 n10 = Y().n();
        if (n10 == null) {
            a(64);
        }
        return n10;
    }

    /* access modifiers changed from: protected */
    public void f(boolean z10) {
        x xVar = new x(f43868g, this.f43874f, this, (om.a) null);
        this.f43869a = xVar;
        xVar.Q0(a.f43860a.a().a(this.f43874f, this.f43869a, v(), M(), g(), z10));
        x xVar2 = this.f43869a;
        xVar2.W0(xVar2);
    }

    /* access modifiers changed from: protected */
    @NotNull
    public ql.a g() {
        a.C0850a aVar = a.C0850a.f45825a;
        if (aVar == null) {
            a(3);
        }
        return aVar;
    }

    @NotNull
    public pl.e h() {
        return p("Any");
    }

    @NotNull
    public o0 i() {
        o0 n10 = h().n();
        if (n10 == null) {
            a(50);
        }
        return n10;
    }

    @NotNull
    public pl.e j() {
        return p("Array");
    }

    @NotNull
    public g0 k(@NotNull g0 g0Var) {
        g0 A;
        if (g0Var == null) {
            a(67);
        }
        if (!c0(g0Var)) {
            g0 n10 = r1.n(g0Var);
            g0 g0Var2 = ((e) this.f43871c.invoke()).f43882c.get(n10);
            if (g0Var2 != null) {
                return g0Var2;
            }
            h0 h10 = pm.e.h(n10);
            if (h10 != null && (A = A(n10, h10)) != null) {
                return A;
            }
            throw new IllegalStateException("not array: " + g0Var);
        } else if (g0Var.I0().size() == 1) {
            g0 type = g0Var.I0().get(0).getType();
            if (type == null) {
                a(68);
            }
            return type;
        } else {
            throw new IllegalStateException();
        }
    }

    @NotNull
    public o0 l(@NotNull v1 v1Var, @NotNull g0 g0Var) {
        if (v1Var == null) {
            a(82);
        }
        if (g0Var == null) {
            a(83);
        }
        o0 m10 = m(v1Var, g0Var, kotlin.reflect.jvm.internal.impl.descriptors.annotations.g.W.b());
        if (m10 == null) {
            a(84);
        }
        return m10;
    }

    @NotNull
    public o0 m(@NotNull v1 v1Var, @NotNull g0 g0Var, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.annotations.g gVar) {
        if (v1Var == null) {
            a(78);
        }
        if (g0Var == null) {
            a(79);
        }
        if (gVar == null) {
            a(80);
        }
        o0 g10 = kotlin.reflect.jvm.internal.impl.types.h0.g(c1.b(gVar), j(), Collections.singletonList(new l1(v1Var, g0Var)));
        if (g10 == null) {
            a(81);
        }
        return g10;
    }

    @NotNull
    public o0 n() {
        o0 R = R(i.BOOLEAN);
        if (R == null) {
            a(63);
        }
        return R;
    }

    @NotNull
    public pl.e o(@NotNull nm.c cVar) {
        if (cVar == null) {
            a(12);
        }
        pl.e d10 = s.d(r(), cVar, wl.d.FROM_BUILTINS);
        if (d10 == null) {
            a(13);
        }
        return d10;
    }

    @NotNull
    public x r() {
        if (this.f43869a == null) {
            this.f43869a = (x) this.f43870b.invoke();
        }
        x xVar = this.f43869a;
        if (xVar == null) {
            a(7);
        }
        return xVar;
    }

    @NotNull
    public kotlin.reflect.jvm.internal.impl.resolve.scopes.h s() {
        kotlin.reflect.jvm.internal.impl.resolve.scopes.h m10 = r().A(k.f43920v).m();
        if (m10 == null) {
            a(11);
        }
        return m10;
    }

    @NotNull
    public o0 t() {
        o0 R = R(i.BYTE);
        if (R == null) {
            a(56);
        }
        return R;
    }

    @NotNull
    public o0 u() {
        o0 R = R(i.CHAR);
        if (R == null) {
            a(62);
        }
        return R;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public Iterable<ql.b> v() {
        List singletonList = Collections.singletonList(new nl.a(this.f43874f, r()));
        if (singletonList == null) {
            a(5);
        }
        return singletonList;
    }

    @NotNull
    public pl.e w() {
        pl.e o10 = o(k.a.V);
        if (o10 == null) {
            a(34);
        }
        return o10;
    }

    @NotNull
    public pl.e x() {
        return p("Comparable");
    }

    @NotNull
    public o0 y() {
        o0 I = I();
        if (I == null) {
            a(52);
        }
        return I;
    }

    @NotNull
    public o0 z() {
        o0 R = R(i.DOUBLE);
        if (R == null) {
            a(61);
        }
        return R;
    }
}
