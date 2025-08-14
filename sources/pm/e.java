package pm;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.reflect.jvm.internal.impl.types.error.k;
import kotlin.reflect.jvm.internal.impl.types.f1;
import kotlin.reflect.jvm.internal.impl.types.g0;
import kotlin.reflect.jvm.internal.impl.types.i0;
import kotlin.reflect.jvm.internal.impl.types.r1;
import ml.o;
import nm.c;
import nm.d;
import org.jetbrains.annotations.NotNull;
import pl.a;
import pl.b;
import pl.b1;
import pl.e0;
import pl.f;
import pl.h;
import pl.h0;
import pl.k1;
import pl.l0;
import pl.m;
import pl.p;
import pl.q;
import pl.q0;
import pl.t;
import pl.u;
import pl.w0;
import pl.x0;

public class e {

    /* renamed from: a  reason: collision with root package name */
    public static final c f45574a = new c("kotlin.jvm.JvmName");

    public static boolean A(m mVar) {
        return D(mVar, f.ENUM_CLASS);
    }

    public static boolean B(@NotNull m mVar) {
        if (mVar == null) {
            a(36);
        }
        return D(mVar, f.ENUM_ENTRY);
    }

    public static boolean C(m mVar) {
        return D(mVar, f.INTERFACE);
    }

    private static boolean D(m mVar, @NotNull f fVar) {
        if (fVar == null) {
            a(37);
        }
        return (mVar instanceof pl.e) && ((pl.e) mVar).getKind() == fVar;
    }

    public static boolean E(@NotNull m mVar) {
        if (mVar == null) {
            a(1);
        }
        while (mVar != null) {
            if (u(mVar) || y(mVar)) {
                return true;
            }
            mVar = mVar.b();
        }
        return false;
    }

    private static boolean F(@NotNull g0 g0Var, @NotNull m mVar) {
        if (g0Var == null) {
            a(30);
        }
        if (mVar == null) {
            a(31);
        }
        h n10 = g0Var.K0().n();
        if (n10 == null) {
            return false;
        }
        m a10 = n10.a();
        if (!(a10 instanceof h) || !(mVar instanceof h) || !((h) mVar).i().equals(((h) a10).i())) {
            return false;
        }
        return true;
    }

    public static boolean G(m mVar) {
        return (D(mVar, f.CLASS) || D(mVar, f.INTERFACE)) && ((pl.e) mVar).q() == e0.SEALED;
    }

    public static boolean H(@NotNull pl.e eVar, @NotNull pl.e eVar2) {
        if (eVar == null) {
            a(28);
        }
        if (eVar2 == null) {
            a(29);
        }
        return I(eVar.n(), eVar2.a());
    }

    public static boolean I(@NotNull g0 g0Var, @NotNull m mVar) {
        if (g0Var == null) {
            a(32);
        }
        if (mVar == null) {
            a(33);
        }
        if (F(g0Var, mVar)) {
            return true;
        }
        for (g0 I : g0Var.K0().i()) {
            if (I(I, mVar)) {
                return true;
            }
        }
        return false;
    }

    public static boolean J(m mVar) {
        return mVar != null && (mVar.b() instanceof l0);
    }

    public static boolean K(@NotNull k1 k1Var, @NotNull g0 g0Var) {
        if (k1Var == null) {
            a(66);
        }
        if (g0Var == null) {
            a(67);
        }
        if (k1Var.K() || i0.a(g0Var)) {
            return false;
        }
        if (r1.b(g0Var)) {
            return true;
        }
        ml.h j10 = tm.c.j(k1Var);
        if (!ml.h.s0(g0Var)) {
            kotlin.reflect.jvm.internal.impl.types.checker.e eVar = kotlin.reflect.jvm.internal.impl.types.checker.e.f42952a;
            if (eVar.b(j10.W(), g0Var) || eVar.b(j10.K().n(), g0Var) || eVar.b(j10.i(), g0Var) || o.d(g0Var)) {
                return true;
            }
            return false;
        }
        return true;
    }

    @NotNull
    public static <D extends b> D L(@NotNull D d10) {
        if (d10 == null) {
            a(59);
        }
        while (d10.getKind() == b.a.FAKE_OVERRIDE) {
            Collection e10 = d10.e();
            if (!e10.isEmpty()) {
                d10 = (b) e10.iterator().next();
            } else {
                throw new IllegalStateException("Fake override should have at least one overridden descriptor: " + d10);
            }
        }
        return d10;
    }

    @NotNull
    public static <D extends q> D M(@NotNull D d10) {
        if (d10 == null) {
            a(64);
        }
        if (d10 instanceof b) {
            return L((b) d10);
        }
        if (d10 == null) {
            a(65);
        }
        return d10;
    }

    private static /* synthetic */ void a(int i10) {
        String str;
        int i11;
        Throwable th2;
        switch (i10) {
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case 40:
            case 42:
            case 43:
            case 47:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 60:
            case 62:
            case 63:
            case 65:
            case 72:
            case 76:
            case 83:
            case 84:
            case 86:
            case 89:
            case 94:
            case 96:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case 40:
            case 42:
            case 43:
            case 47:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 60:
            case 62:
            case 63:
            case 65:
            case 72:
            case 76:
            case 83:
            case 84:
            case 86:
            case 89:
            case 94:
            case 96:
                i11 = 2;
                break;
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
            case 2:
            case 3:
            case 5:
            case 6:
            case 8:
            case 11:
            case 13:
            case 14:
            case 15:
            case 21:
            case 23:
            case 24:
            case 34:
            case 35:
            case 36:
            case 57:
            case 58:
            case 59:
            case 61:
            case 64:
            case 82:
            case 95:
            case 97:
                objArr[0] = "descriptor";
                break;
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case 40:
            case 42:
            case 43:
            case 47:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 60:
            case 62:
            case 63:
            case 65:
            case 72:
            case 76:
            case 83:
            case 84:
            case 86:
            case 89:
            case 94:
            case 96:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorUtils";
                break;
            case 16:
                objArr[0] = "first";
                break;
            case 17:
                objArr[0] = "second";
                break;
            case 18:
            case 19:
                objArr[0] = "aClass";
                break;
            case 20:
                objArr[0] = "kotlinType";
                break;
            case 25:
                objArr[0] = "declarationDescriptor";
                break;
            case 26:
            case 28:
                objArr[0] = "subClass";
                break;
            case 27:
            case 29:
            case 33:
                objArr[0] = "superClass";
                break;
            case 30:
            case 32:
            case 45:
            case 67:
                objArr[0] = SessionDescription.ATTR_TYPE;
                break;
            case 31:
                objArr[0] = "other";
                break;
            case 37:
                objArr[0] = "classKind";
                break;
            case 38:
            case 39:
            case 41:
            case 44:
            case 48:
            case 54:
            case 68:
            case 69:
            case 70:
            case 77:
            case 78:
                objArr[0] = "classDescriptor";
                break;
            case 46:
                objArr[0] = "typeConstructor";
                break;
            case 55:
                objArr[0] = "innerClassName";
                break;
            case 56:
                objArr[0] = "location";
                break;
            case 66:
                objArr[0] = "variable";
                break;
            case 71:
                objArr[0] = "f";
                break;
            case 73:
                objArr[0] = "current";
                break;
            case 74:
                objArr[0] = "result";
                break;
            case 75:
                objArr[0] = "memberDescriptor";
                break;
            case 79:
            case 80:
            case 81:
                objArr[0] = "annotated";
                break;
            case 85:
            case 87:
            case 90:
            case 92:
                objArr[0] = "scope";
                break;
            case 88:
            case 91:
            case 93:
                objArr[0] = AppMeasurementSdk.ConditionalUserProperty.NAME;
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i10) {
            case 4:
                objArr[1] = "getFqNameSafe";
                break;
            case 7:
                objArr[1] = "getFqNameUnsafe";
                break;
            case 9:
            case 10:
                objArr[1] = "getFqNameFromTopLevelClass";
                break;
            case 12:
                objArr[1] = "getClassIdForNonLocalClass";
                break;
            case 22:
                objArr[1] = "getContainingModule";
                break;
            case 40:
                objArr[1] = "getSuperclassDescriptors";
                break;
            case 42:
            case 43:
                objArr[1] = "getSuperClassType";
                break;
            case 47:
                objArr[1] = "getClassDescriptorForTypeConstructor";
                break;
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
                objArr[1] = "getDefaultConstructorVisibility";
                break;
            case 60:
                objArr[1] = "unwrapFakeOverride";
                break;
            case 62:
            case 63:
                objArr[1] = "unwrapSubstitutionOverride";
                break;
            case 65:
                objArr[1] = "unwrapFakeOverrideToAnyDeclaration";
                break;
            case 72:
                objArr[1] = "getAllOverriddenDescriptors";
                break;
            case 76:
                objArr[1] = "getAllOverriddenDeclarations";
                break;
            case 83:
            case 84:
                objArr[1] = "getContainingSourceFile";
                break;
            case 86:
                objArr[1] = "getAllDescriptors";
                break;
            case 89:
                objArr[1] = "getFunctionByName";
                break;
            case 94:
                objArr[1] = "getPropertyByName";
                break;
            case 96:
                objArr[1] = "getDirectMember";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorUtils";
                break;
        }
        switch (i10) {
            case 1:
                objArr[2] = "isLocal";
                break;
            case 2:
                objArr[2] = "getFqName";
                break;
            case 3:
                objArr[2] = "getFqNameSafe";
                break;
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case 40:
            case 42:
            case 43:
            case 47:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 60:
            case 62:
            case 63:
            case 65:
            case 72:
            case 76:
            case 83:
            case 84:
            case 86:
            case 89:
            case 94:
            case 96:
                break;
            case 5:
                objArr[2] = "getFqNameSafeIfPossible";
                break;
            case 6:
                objArr[2] = "getFqNameUnsafe";
                break;
            case 8:
                objArr[2] = "getFqNameFromTopLevelClass";
                break;
            case 11:
                objArr[2] = "getClassIdForNonLocalClass";
                break;
            case 13:
                objArr[2] = "isExtension";
                break;
            case 14:
                objArr[2] = "isOverride";
                break;
            case 15:
                objArr[2] = "isStaticDeclaration";
                break;
            case 16:
            case 17:
                objArr[2] = "areInSameModule";
                break;
            case 18:
            case 19:
                objArr[2] = "getParentOfType";
                break;
            case 20:
            case 23:
                objArr[2] = "getContainingModuleOrNull";
                break;
            case 21:
                objArr[2] = "getContainingModule";
                break;
            case 24:
                objArr[2] = "getContainingClass";
                break;
            case 25:
                objArr[2] = "isAncestor";
                break;
            case 26:
            case 27:
                objArr[2] = "isDirectSubclass";
                break;
            case 28:
            case 29:
                objArr[2] = "isSubclass";
                break;
            case 30:
            case 31:
                objArr[2] = "isSameClass";
                break;
            case 32:
            case 33:
                objArr[2] = "isSubtypeOfClass";
                break;
            case 34:
                objArr[2] = "isAnonymousObject";
                break;
            case 35:
                objArr[2] = "isAnonymousFunction";
                break;
            case 36:
                objArr[2] = "isEnumEntry";
                break;
            case 37:
                objArr[2] = "isKindOf";
                break;
            case 38:
                objArr[2] = "hasAbstractMembers";
                break;
            case 39:
                objArr[2] = "getSuperclassDescriptors";
                break;
            case 41:
                objArr[2] = "getSuperClassType";
                break;
            case 44:
                objArr[2] = "getSuperClassDescriptor";
                break;
            case 45:
                objArr[2] = "getClassDescriptorForType";
                break;
            case 46:
                objArr[2] = "getClassDescriptorForTypeConstructor";
                break;
            case 48:
                objArr[2] = "getDefaultConstructorVisibility";
                break;
            case 54:
            case 55:
            case 56:
                objArr[2] = "getInnerClassByName";
                break;
            case 57:
                objArr[2] = "isStaticNestedClass";
                break;
            case 58:
                objArr[2] = "isTopLevelOrInnerClass";
                break;
            case 59:
                objArr[2] = "unwrapFakeOverride";
                break;
            case 61:
                objArr[2] = "unwrapSubstitutionOverride";
                break;
            case 64:
                objArr[2] = "unwrapFakeOverrideToAnyDeclaration";
                break;
            case 66:
            case 67:
                objArr[2] = "shouldRecordInitializerForProperty";
                break;
            case 68:
                objArr[2] = "classCanHaveAbstractFakeOverride";
                break;
            case 69:
                objArr[2] = "classCanHaveAbstractDeclaration";
                break;
            case 70:
                objArr[2] = "classCanHaveOpenMembers";
                break;
            case 71:
                objArr[2] = "getAllOverriddenDescriptors";
                break;
            case 73:
            case 74:
                objArr[2] = "collectAllOverriddenDescriptors";
                break;
            case 75:
                objArr[2] = "getAllOverriddenDeclarations";
                break;
            case 77:
                objArr[2] = "isSingletonOrAnonymousObject";
                break;
            case 78:
                objArr[2] = "canHaveDeclaredConstructors";
                break;
            case 79:
                objArr[2] = "getJvmName";
                break;
            case 80:
                objArr[2] = "findJvmNameAnnotation";
                break;
            case 81:
                objArr[2] = "hasJvmNameAnnotation";
                break;
            case 82:
                objArr[2] = "getContainingSourceFile";
                break;
            case 85:
                objArr[2] = "getAllDescriptors";
                break;
            case 87:
            case 88:
                objArr[2] = "getFunctionByName";
                break;
            case 90:
            case 91:
                objArr[2] = "getFunctionByNameOrNull";
                break;
            case 92:
            case 93:
                objArr[2] = "getPropertyByName";
                break;
            case 95:
                objArr[2] = "getDirectMember";
                break;
            case 97:
                objArr[2] = "isMethodOfAny";
                break;
            default:
                objArr[2] = "getDispatchReceiverParameterIfNeeded";
                break;
        }
        String format = String.format(str, objArr);
        switch (i10) {
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case 40:
            case 42:
            case 43:
            case 47:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 60:
            case 62:
            case 63:
            case 65:
            case 72:
            case 76:
            case 83:
            case 84:
            case 86:
            case 89:
            case 94:
            case 96:
                th2 = new IllegalStateException(format);
                break;
            default:
                th2 = new IllegalArgumentException(format);
                break;
        }
        throw th2;
    }

    public static boolean b(@NotNull m mVar, @NotNull m mVar2) {
        if (mVar == null) {
            a(16);
        }
        if (mVar2 == null) {
            a(17);
        }
        return g(mVar).equals(g(mVar2));
    }

    private static <D extends a> void c(@NotNull D d10, @NotNull Set<D> set) {
        if (d10 == null) {
            a(73);
        }
        if (set == null) {
            a(74);
        }
        if (!set.contains(d10)) {
            for (a a10 : d10.a().e()) {
                a a11 = a10.a();
                c(a11, set);
                set.add(a11);
            }
        }
    }

    @NotNull
    public static <D extends a> Set<D> d(@NotNull D d10) {
        if (d10 == null) {
            a(71);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        c(d10.a(), linkedHashSet);
        return linkedHashSet;
    }

    @NotNull
    public static pl.e e(@NotNull g0 g0Var) {
        if (g0Var == null) {
            a(45);
        }
        return f(g0Var.K0());
    }

    @NotNull
    public static pl.e f(@NotNull f1 f1Var) {
        if (f1Var == null) {
            a(46);
        }
        pl.e eVar = (pl.e) f1Var.n();
        if (eVar == null) {
            a(47);
        }
        return eVar;
    }

    @NotNull
    public static h0 g(@NotNull m mVar) {
        if (mVar == null) {
            a(21);
        }
        h0 i10 = i(mVar);
        if (i10 == null) {
            a(22);
        }
        return i10;
    }

    public static h0 h(@NotNull g0 g0Var) {
        if (g0Var == null) {
            a(20);
        }
        h n10 = g0Var.K0().n();
        if (n10 == null) {
            return null;
        }
        return i(n10);
    }

    public static h0 i(@NotNull m mVar) {
        if (mVar == null) {
            a(23);
        }
        while (mVar != null) {
            if (mVar instanceof h0) {
                return (h0) mVar;
            }
            if (mVar instanceof q0) {
                return ((q0) mVar).z0();
            }
            mVar = mVar.b();
        }
        return null;
    }

    @NotNull
    public static b1 j(@NotNull m mVar) {
        if (mVar == null) {
            a(82);
        }
        if (mVar instanceof w0) {
            mVar = ((w0) mVar).T();
        }
        if (mVar instanceof p) {
            b1 b10 = ((p) mVar).getSource().b();
            if (b10 == null) {
                a(83);
            }
            return b10;
        }
        b1 b1Var = b1.f45490a;
        if (b1Var == null) {
            a(84);
        }
        return b1Var;
    }

    @NotNull
    public static u k(@NotNull pl.e eVar, boolean z10) {
        if (eVar == null) {
            a(48);
        }
        f kind = eVar.getKind();
        if (kind == f.ENUM_CLASS || kind.isSingleton()) {
            u uVar = t.f45534a;
            if (uVar == null) {
                a(49);
            }
            return uVar;
        } else if (G(eVar)) {
            if (z10) {
                u uVar2 = t.f45536c;
                if (uVar2 == null) {
                    a(50);
                }
                return uVar2;
            }
            u uVar3 = t.f45534a;
            if (uVar3 == null) {
                a(51);
            }
            return uVar3;
        } else if (u(eVar)) {
            u uVar4 = t.f45545l;
            if (uVar4 == null) {
                a(52);
            }
            return uVar4;
        } else {
            u uVar5 = t.f45538e;
            if (uVar5 == null) {
                a(53);
            }
            return uVar5;
        }
    }

    public static x0 l(@NotNull m mVar) {
        if (mVar == null) {
            a(0);
        }
        if (mVar instanceof pl.e) {
            return ((pl.e) mVar).G0();
        }
        return null;
    }

    @NotNull
    public static d m(@NotNull m mVar) {
        if (mVar == null) {
            a(2);
        }
        c o10 = o(mVar);
        if (o10 != null) {
            return o10.j();
        }
        return p(mVar);
    }

    @NotNull
    public static c n(@NotNull m mVar) {
        if (mVar == null) {
            a(3);
        }
        c o10 = o(mVar);
        if (o10 == null) {
            o10 = p(mVar).l();
        }
        if (o10 == null) {
            a(4);
        }
        return o10;
    }

    private static c o(@NotNull m mVar) {
        if (mVar == null) {
            a(5);
        }
        if ((mVar instanceof h0) || k.m(mVar)) {
            return c.f44048c;
        }
        if (mVar instanceof q0) {
            return ((q0) mVar).f();
        }
        if (mVar instanceof l0) {
            return ((l0) mVar).f();
        }
        return null;
    }

    @NotNull
    private static d p(@NotNull m mVar) {
        if (mVar == null) {
            a(6);
        }
        d c10 = m(mVar.b()).c(mVar.getName());
        if (c10 == null) {
            a(7);
        }
        return c10;
    }

    public static <D extends m> D q(m mVar, @NotNull Class<D> cls) {
        if (cls == null) {
            a(18);
        }
        return r(mVar, cls, true);
    }

    public static <D extends m> D r(D d10, @NotNull Class<D> cls, boolean z10) {
        if (cls == null) {
            a(19);
        }
        if (d10 == null) {
            return null;
        }
        if (z10) {
            d10 = d10.b();
        }
        while (d10 != null) {
            if (cls.isInstance(d10)) {
                return d10;
            }
            d10 = d10.b();
        }
        return null;
    }

    public static pl.e s(@NotNull pl.e eVar) {
        if (eVar == null) {
            a(44);
        }
        for (g0 e10 : eVar.i().i()) {
            pl.e e11 = e(e10);
            if (e11.getKind() != f.INTERFACE) {
                return e11;
            }
        }
        return null;
    }

    public static boolean t(m mVar) {
        return D(mVar, f.ANNOTATION_CLASS);
    }

    public static boolean u(@NotNull m mVar) {
        if (mVar == null) {
            a(34);
        }
        return v(mVar) && mVar.getName().equals(nm.h.f44064b);
    }

    public static boolean v(m mVar) {
        return D(mVar, f.CLASS);
    }

    public static boolean w(m mVar) {
        return v(mVar) || A(mVar);
    }

    public static boolean x(m mVar) {
        return D(mVar, f.OBJECT) && ((pl.e) mVar).Y();
    }

    public static boolean y(m mVar) {
        if (!(mVar instanceof q) || ((q) mVar).getVisibility() != t.f45539f) {
            return false;
        }
        return true;
    }

    public static boolean z(@NotNull pl.e eVar, @NotNull pl.e eVar2) {
        if (eVar == null) {
            a(26);
        }
        if (eVar2 == null) {
            a(27);
        }
        for (g0 F : eVar.i().i()) {
            if (F(F, eVar2.a())) {
                return true;
            }
        }
        return false;
    }
}
