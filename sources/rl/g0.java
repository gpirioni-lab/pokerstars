package rl;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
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

public class g0 extends p implements z0 {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    protected g0(@NotNull m mVar, z0 z0Var, @NotNull g gVar, @NotNull f fVar, @NotNull b.a aVar, @NotNull a1 a1Var) {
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
    }

    private static /* synthetic */ void f0(int i10) {
        String str = (i10 == 13 || i10 == 18 || i10 == 23 || i10 == 24 || i10 == 29 || i10 == 30) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[((i10 == 13 || i10 == 18 || i10 == 23 || i10 == 24 || i10 == 29 || i10 == 30) ? 2 : 3)];
        switch (i10) {
            case 1:
            case 6:
            case 27:
                objArr[0] = "annotations";
                break;
            case 2:
            case 7:
                objArr[0] = AppMeasurementSdk.ConditionalUserProperty.NAME;
                break;
            case 3:
            case 8:
            case 26:
                objArr[0] = "kind";
                break;
            case 4:
            case 9:
            case 28:
                objArr[0] = "source";
                break;
            case 10:
            case 15:
            case 20:
                objArr[0] = "typeParameters";
                break;
            case 11:
            case 16:
            case 21:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case 12:
            case 17:
            case 22:
                objArr[0] = "visibility";
                break;
            case 13:
            case 18:
            case 23:
            case 24:
            case 29:
            case 30:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/SimpleFunctionDescriptorImpl";
                break;
            case 14:
            case 19:
                objArr[0] = "contextReceiverParameters";
                break;
            case 25:
                objArr[0] = "newOwner";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        if (i10 == 13 || i10 == 18 || i10 == 23) {
            objArr[1] = "initialize";
        } else if (i10 == 24) {
            objArr[1] = "getOriginal";
        } else if (i10 == 29) {
            objArr[1] = "copy";
        } else if (i10 != 30) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/SimpleFunctionDescriptorImpl";
        } else {
            objArr[1] = "newCopyBuilder";
        }
        switch (i10) {
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                objArr[2] = "create";
                break;
            case 10:
            case 11:
            case 12:
            case 14:
            case 15:
            case 16:
            case 17:
            case 19:
            case 20:
            case 21:
            case 22:
                objArr[2] = "initialize";
                break;
            case 13:
            case 18:
            case 23:
            case 24:
            case 29:
            case 30:
                break;
            case 25:
            case 26:
            case 27:
            case 28:
                objArr[2] = "createSubstitutedCopy";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String format = String.format(str, objArr);
        throw ((i10 == 13 || i10 == 18 || i10 == 23 || i10 == 24 || i10 == 29 || i10 == 30) ? new IllegalStateException(format) : new IllegalArgumentException(format));
    }

    @NotNull
    public static g0 j1(@NotNull m mVar, @NotNull g gVar, @NotNull f fVar, @NotNull b.a aVar, @NotNull a1 a1Var) {
        if (mVar == null) {
            f0(5);
        }
        if (gVar == null) {
            f0(6);
        }
        if (fVar == null) {
            f0(7);
        }
        if (aVar == null) {
            f0(8);
        }
        if (a1Var == null) {
            f0(9);
        }
        return new g0(mVar, (z0) null, gVar, fVar, aVar, a1Var);
    }

    /* access modifiers changed from: protected */
    @NotNull
    public p J0(@NotNull m mVar, y yVar, @NotNull b.a aVar, f fVar, @NotNull g gVar, @NotNull a1 a1Var) {
        if (mVar == null) {
            f0(25);
        }
        if (aVar == null) {
            f0(26);
        }
        if (gVar == null) {
            f0(27);
        }
        if (a1Var == null) {
            f0(28);
        }
        z0 z0Var = (z0) yVar;
        if (fVar == null) {
            fVar = getName();
        }
        return new g0(mVar, z0Var, gVar, fVar, aVar, a1Var);
    }

    @NotNull
    /* renamed from: i1 */
    public z0 w(m mVar, e0 e0Var, u uVar, b.a aVar, boolean z10) {
        z0 z0Var = (z0) super.w(mVar, e0Var, uVar, aVar, z10);
        if (z0Var == null) {
            f0(29);
        }
        return z0Var;
    }

    @NotNull
    /* renamed from: k1 */
    public z0 a() {
        z0 z0Var = (z0) super.a();
        if (z0Var == null) {
            f0(24);
        }
        return z0Var;
    }

    @NotNull
    /* renamed from: l1 */
    public g0 P0(x0 x0Var, x0 x0Var2, @NotNull List<x0> list, @NotNull List<? extends f1> list2, @NotNull List<j1> list3, kotlin.reflect.jvm.internal.impl.types.g0 g0Var, e0 e0Var, @NotNull u uVar) {
        if (list == null) {
            f0(14);
        }
        if (list2 == null) {
            f0(15);
        }
        if (list3 == null) {
            f0(16);
        }
        if (uVar == null) {
            f0(17);
        }
        g0 m12 = m1(x0Var, x0Var2, list, list2, list3, g0Var, e0Var, uVar, (Map<? extends a.C0841a<?>, ?>) null);
        if (m12 == null) {
            f0(18);
        }
        return m12;
    }

    @NotNull
    public g0 m1(x0 x0Var, x0 x0Var2, @NotNull List<x0> list, @NotNull List<? extends f1> list2, @NotNull List<j1> list3, kotlin.reflect.jvm.internal.impl.types.g0 g0Var, e0 e0Var, @NotNull u uVar, Map<? extends a.C0841a<?>, ?> map) {
        if (list == null) {
            f0(19);
        }
        if (list2 == null) {
            f0(20);
        }
        if (list3 == null) {
            f0(21);
        }
        if (uVar == null) {
            f0(22);
        }
        super.P0(x0Var, x0Var2, list, list2, list3, g0Var, e0Var, uVar);
        if (map != null && !map.isEmpty()) {
            this.D = new LinkedHashMap(map);
        }
        return this;
    }

    @NotNull
    public y.a<? extends z0> s() {
        y.a<? extends y> s10 = super.s();
        if (s10 == null) {
            f0(30);
        }
        return s10;
    }
}
