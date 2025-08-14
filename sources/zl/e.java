package zl;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import gn.p;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.g;
import nm.f;
import org.jetbrains.annotations.NotNull;
import pl.a;
import pl.a1;
import pl.b;
import pl.e0;
import pl.f1;
import pl.j1;
import pl.m;
import pl.u;
import pl.x0;
import pl.y;
import pl.z0;
import pm.d;
import rl.g0;

public class e extends g0 implements a {
    public static final a.C0841a<j1> G = new a();
    public static final a.C0841a<Boolean> H = new b();
    private c E;
    private final boolean F;

    static class a implements a.C0841a<j1> {
        a() {
        }
    }

    static class b implements a.C0841a<Boolean> {
        b() {
        }
    }

    private enum c {
        NON_STABLE_DECLARED(false, false),
        STABLE_DECLARED(true, false),
        NON_STABLE_SYNTHESIZED(false, true),
        STABLE_SYNTHESIZED(true, true);
        
        public final boolean isStable;
        public final boolean isSynthesized;

        private c(boolean z10, boolean z11) {
            this.isStable = z10;
            this.isSynthesized = z11;
        }

        @NotNull
        public static c get(boolean z10, boolean z11) {
            c cVar = z10 ? z11 ? STABLE_SYNTHESIZED : STABLE_DECLARED : z11 ? NON_STABLE_SYNTHESIZED : NON_STABLE_DECLARED;
            if (cVar == null) {
                $$$reportNull$$$0(0);
            }
            return cVar;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    protected e(@NotNull m mVar, z0 z0Var, @NotNull g gVar, @NotNull f fVar, @NotNull b.a aVar, @NotNull a1 a1Var, boolean z10) {
        super(mVar, z0Var, gVar, fVar, aVar, a1Var);
        if (mVar == null) {
            f0(0);
        }
        if (gVar == null) {
            f0(1);
        }
        if (fVar == null) {
            f0(2);
        }
        if (aVar == null) {
            f0(3);
        }
        if (a1Var == null) {
            f0(4);
        }
        this.E = null;
        this.F = z10;
    }

    private static /* synthetic */ void f0(int i10) {
        String str = (i10 == 13 || i10 == 18 || i10 == 21) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[((i10 == 13 || i10 == 18 || i10 == 21) ? 2 : 3)];
        switch (i10) {
            case 1:
            case 6:
            case 16:
                objArr[0] = "annotations";
                break;
            case 2:
            case 7:
                objArr[0] = AppMeasurementSdk.ConditionalUserProperty.NAME;
                break;
            case 3:
            case 15:
                objArr[0] = "kind";
                break;
            case 4:
            case 8:
            case 17:
                objArr[0] = "source";
                break;
            case 9:
                objArr[0] = "contextReceiverParameters";
                break;
            case 10:
                objArr[0] = "typeParameters";
                break;
            case 11:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case 12:
                objArr[0] = "visibility";
                break;
            case 13:
            case 18:
            case 21:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor";
                break;
            case 14:
                objArr[0] = "newOwner";
                break;
            case 19:
                objArr[0] = "enhancedValueParameterTypes";
                break;
            case 20:
                objArr[0] = "enhancedReturnType";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        if (i10 == 13) {
            objArr[1] = "initialize";
        } else if (i10 == 18) {
            objArr[1] = "createSubstitutedCopy";
        } else if (i10 != 21) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor";
        } else {
            objArr[1] = "enhance";
        }
        switch (i10) {
            case 5:
            case 6:
            case 7:
            case 8:
                objArr[2] = "createJavaMethod";
                break;
            case 9:
            case 10:
            case 11:
            case 12:
                objArr[2] = "initialize";
                break;
            case 13:
            case 18:
            case 21:
                break;
            case 14:
            case 15:
            case 16:
            case 17:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 19:
            case 20:
                objArr[2] = "enhance";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String format = String.format(str, objArr);
        throw ((i10 == 13 || i10 == 18 || i10 == 21) ? new IllegalStateException(format) : new IllegalArgumentException(format));
    }

    @NotNull
    public static e n1(@NotNull m mVar, @NotNull g gVar, @NotNull f fVar, @NotNull a1 a1Var, boolean z10) {
        if (mVar == null) {
            f0(5);
        }
        if (gVar == null) {
            f0(6);
        }
        if (fVar == null) {
            f0(7);
        }
        if (a1Var == null) {
            f0(8);
        }
        return new e(mVar, (z0) null, gVar, fVar, b.a.DECLARATION, a1Var, z10);
    }

    public boolean O0() {
        return this.E.isStable;
    }

    public boolean e0() {
        return this.E.isSynthesized;
    }

    @NotNull
    public g0 m1(x0 x0Var, x0 x0Var2, @NotNull List<x0> list, @NotNull List<? extends f1> list2, @NotNull List<j1> list3, kotlin.reflect.jvm.internal.impl.types.g0 g0Var, e0 e0Var, @NotNull u uVar, Map<? extends a.C0841a<?>, ?> map) {
        if (list == null) {
            f0(9);
        }
        if (list2 == null) {
            f0(10);
        }
        if (list3 == null) {
            f0(11);
        }
        if (uVar == null) {
            f0(12);
        }
        g0 m12 = super.m1(x0Var, x0Var2, list, list2, list3, g0Var, e0Var, uVar, map);
        d1(p.f41751a.a(m12).a());
        if (m12 == null) {
            f0(13);
        }
        return m12;
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: o1 */
    public e J0(@NotNull m mVar, y yVar, @NotNull b.a aVar, f fVar, @NotNull g gVar, @NotNull a1 a1Var) {
        if (mVar == null) {
            f0(14);
        }
        if (aVar == null) {
            f0(15);
        }
        if (gVar == null) {
            f0(16);
        }
        if (a1Var == null) {
            f0(17);
        }
        z0 z0Var = (z0) yVar;
        if (fVar == null) {
            fVar = getName();
        }
        e eVar = new e(mVar, z0Var, gVar, fVar, aVar, a1Var, this.F);
        eVar.q1(O0(), e0());
        return eVar;
    }

    @NotNull
    /* renamed from: p1 */
    public e X(kotlin.reflect.jvm.internal.impl.types.g0 g0Var, @NotNull List<kotlin.reflect.jvm.internal.impl.types.g0> list, @NotNull kotlin.reflect.jvm.internal.impl.types.g0 g0Var2, Pair<a.C0841a<?>, ?> pair) {
        x0 x0Var;
        if (list == null) {
            f0(19);
        }
        if (g0Var2 == null) {
            f0(20);
        }
        List<j1> a10 = h.a(list, h(), this);
        if (g0Var == null) {
            x0Var = null;
        } else {
            x0Var = d.i(this, g0Var, g.W.b());
        }
        e eVar = (e) s().b(a10).o(g0Var2).g(x0Var).a().m().build();
        if (pair != null) {
            eVar.S0(pair.c(), pair.d());
        }
        if (eVar == null) {
            f0(21);
        }
        return eVar;
    }

    public void q1(boolean z10, boolean z11) {
        this.E = c.get(z10, z11);
    }
}
