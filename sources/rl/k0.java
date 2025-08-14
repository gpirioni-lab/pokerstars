package rl;

import bn.n;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.g;
import kotlin.reflect.jvm.internal.impl.types.g0;
import kotlin.reflect.jvm.internal.impl.types.i0;
import kotlin.reflect.jvm.internal.impl.types.v1;
import nm.f;
import org.jetbrains.annotations.NotNull;
import pl.a1;
import pl.d1;
import pl.f1;
import pl.m;
import pm.e;
import tm.c;

public class k0 extends e {

    /* renamed from: k  reason: collision with root package name */
    private final Function1<g0, Void> f46225k;

    /* renamed from: l  reason: collision with root package name */
    private final List<g0> f46226l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f46227m;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    private k0(@NotNull m mVar, @NotNull g gVar, boolean z10, @NotNull v1 v1Var, @NotNull f fVar, int i10, @NotNull a1 a1Var, Function1<g0, Void> function1, @NotNull d1 d1Var, @NotNull n nVar) {
        super(nVar, mVar, gVar, fVar, v1Var, z10, i10, a1Var, d1Var);
        if (mVar == null) {
            f0(19);
        }
        if (gVar == null) {
            f0(20);
        }
        if (v1Var == null) {
            f0(21);
        }
        if (fVar == null) {
            f0(22);
        }
        if (a1Var == null) {
            f0(23);
        }
        if (d1Var == null) {
            f0(24);
        }
        if (nVar == null) {
            f0(25);
        }
        this.f46226l = new ArrayList(1);
        this.f46227m = false;
        this.f46225k = function1;
    }

    private void L0() {
        if (!this.f46227m) {
            throw new IllegalStateException("Type parameter descriptor is not initialized: " + S0());
        }
    }

    private void M0() {
        if (this.f46227m) {
            throw new IllegalStateException("Type parameter descriptor is already initialized: " + S0());
        }
    }

    public static k0 N0(@NotNull m mVar, @NotNull g gVar, boolean z10, @NotNull v1 v1Var, @NotNull f fVar, int i10, @NotNull a1 a1Var, @NotNull n nVar) {
        if (mVar == null) {
            f0(6);
        }
        if (gVar == null) {
            f0(7);
        }
        if (v1Var == null) {
            f0(8);
        }
        if (fVar == null) {
            f0(9);
        }
        if (a1Var == null) {
            f0(10);
        }
        if (nVar == null) {
            f0(11);
        }
        return O0(mVar, gVar, z10, v1Var, fVar, i10, a1Var, (Function1<g0, Void>) null, d1.a.f45494a, nVar);
    }

    public static k0 O0(@NotNull m mVar, @NotNull g gVar, boolean z10, @NotNull v1 v1Var, @NotNull f fVar, int i10, @NotNull a1 a1Var, Function1<g0, Void> function1, @NotNull d1 d1Var, @NotNull n nVar) {
        if (mVar == null) {
            f0(12);
        }
        if (gVar == null) {
            f0(13);
        }
        if (v1Var == null) {
            f0(14);
        }
        if (fVar == null) {
            f0(15);
        }
        if (a1Var == null) {
            f0(16);
        }
        if (d1Var == null) {
            f0(17);
        }
        if (nVar == null) {
            f0(18);
        }
        return new k0(mVar, gVar, z10, v1Var, fVar, i10, a1Var, function1, d1Var, nVar);
    }

    @NotNull
    public static f1 P0(@NotNull m mVar, @NotNull g gVar, boolean z10, @NotNull v1 v1Var, @NotNull f fVar, int i10, @NotNull n nVar) {
        if (mVar == null) {
            f0(0);
        }
        if (gVar == null) {
            f0(1);
        }
        if (v1Var == null) {
            f0(2);
        }
        if (fVar == null) {
            f0(3);
        }
        if (nVar == null) {
            f0(4);
        }
        k0 N0 = N0(mVar, gVar, z10, v1Var, fVar, i10, a1.f45488a, nVar);
        N0.K0(c.j(mVar).y());
        N0.T0();
        return N0;
    }

    private void Q0(g0 g0Var) {
        if (!i0.a(g0Var)) {
            this.f46226l.add(g0Var);
        }
    }

    private String S0() {
        return getName() + " declared in " + e.m(b());
    }

    private static /* synthetic */ void f0(int i10) {
        String str = (i10 == 5 || i10 == 28) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[((i10 == 5 || i10 == 28) ? 2 : 3)];
        switch (i10) {
            case 1:
            case 7:
            case 13:
            case 20:
                objArr[0] = "annotations";
                break;
            case 2:
            case 8:
            case 14:
            case 21:
                objArr[0] = "variance";
                break;
            case 3:
            case 9:
            case 15:
            case 22:
                objArr[0] = AppMeasurementSdk.ConditionalUserProperty.NAME;
                break;
            case 4:
            case 11:
            case 18:
            case 25:
                objArr[0] = "storageManager";
                break;
            case 5:
            case 28:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeParameterDescriptorImpl";
                break;
            case 10:
            case 16:
            case 23:
                objArr[0] = "source";
                break;
            case 17:
                objArr[0] = "supertypeLoopsResolver";
                break;
            case 24:
                objArr[0] = "supertypeLoopsChecker";
                break;
            case 26:
                objArr[0] = "bound";
                break;
            case 27:
                objArr[0] = SessionDescription.ATTR_TYPE;
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        if (i10 == 5) {
            objArr[1] = "createWithDefaultBound";
        } else if (i10 != 28) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeParameterDescriptorImpl";
        } else {
            objArr[1] = "resolveUpperBounds";
        }
        switch (i10) {
            case 5:
            case 28:
                break;
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
                objArr[2] = "createForFurtherModification";
                break;
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
                objArr[2] = "<init>";
                break;
            case 26:
                objArr[2] = "addUpperBound";
                break;
            case 27:
                objArr[2] = "reportSupertypeLoopError";
                break;
            default:
                objArr[2] = "createWithDefaultBound";
                break;
        }
        String format = String.format(str, objArr);
        throw ((i10 == 5 || i10 == 28) ? new IllegalStateException(format) : new IllegalArgumentException(format));
    }

    /* access modifiers changed from: protected */
    public void I0(@NotNull g0 g0Var) {
        if (g0Var == null) {
            f0(27);
        }
        Function1<g0, Void> function1 = this.f46225k;
        if (function1 != null) {
            function1.invoke(g0Var);
        }
    }

    /* access modifiers changed from: protected */
    @NotNull
    public List<g0> J0() {
        L0();
        List<g0> list = this.f46226l;
        if (list == null) {
            f0(28);
        }
        return list;
    }

    public void K0(@NotNull g0 g0Var) {
        if (g0Var == null) {
            f0(26);
        }
        M0();
        Q0(g0Var);
    }

    public boolean R0() {
        return this.f46227m;
    }

    public void T0() {
        M0();
        this.f46227m = true;
    }
}
