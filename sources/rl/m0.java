package rl;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.g;
import kotlin.reflect.jvm.internal.impl.types.g0;
import nm.f;
import org.jetbrains.annotations.NotNull;
import pl.a1;
import pl.f1;
import pl.j1;
import pl.k1;
import pl.m;
import pl.x0;

public abstract class m0 extends k implements k1 {

    /* renamed from: e  reason: collision with root package name */
    protected g0 f46237e;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public m0(@NotNull m mVar, @NotNull g gVar, @NotNull f fVar, g0 g0Var, @NotNull a1 a1Var) {
        super(mVar, gVar, fVar, a1Var);
        if (mVar == null) {
            f0(0);
        }
        if (gVar == null) {
            f0(1);
        }
        if (fVar == null) {
            f0(2);
        }
        if (a1Var == null) {
            f0(3);
        }
        this.f46237e = g0Var;
    }

    private static /* synthetic */ void f0(int i10) {
        String str;
        int i11;
        Throwable th2;
        switch (i10) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                i11 = 2;
                break;
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
                objArr[0] = "annotations";
                break;
            case 2:
                objArr[0] = AppMeasurementSdk.ConditionalUserProperty.NAME;
                break;
            case 3:
                objArr[0] = "source";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorImpl";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i10) {
            case 4:
                objArr[1] = "getType";
                break;
            case 5:
                objArr[1] = "getOriginal";
                break;
            case 6:
                objArr[1] = "getValueParameters";
                break;
            case 7:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case 8:
                objArr[1] = "getTypeParameters";
                break;
            case 9:
                objArr[1] = "getContextReceiverParameters";
                break;
            case 10:
                objArr[1] = "getReturnType";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorImpl";
                break;
        }
        switch (i10) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String format = String.format(str, objArr);
        switch (i10) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                th2 = new IllegalStateException(format);
                break;
            default:
                th2 = new IllegalArgumentException(format);
                break;
        }
        throw th2;
    }

    public void H0(g0 g0Var) {
        this.f46237e = g0Var;
    }

    public x0 I() {
        return null;
    }

    public x0 L() {
        return null;
    }

    public boolean e0() {
        return false;
    }

    @NotNull
    public g0 getReturnType() {
        g0 type = getType();
        if (type == null) {
            f0(10);
        }
        return type;
    }

    @NotNull
    public g0 getType() {
        g0 g0Var = this.f46237e;
        if (g0Var == null) {
            f0(4);
        }
        return g0Var;
    }

    @NotNull
    public List<f1> getTypeParameters() {
        List<f1> emptyList = Collections.emptyList();
        if (emptyList == null) {
            f0(8);
        }
        return emptyList;
    }

    @NotNull
    public List<j1> h() {
        List<j1> emptyList = Collections.emptyList();
        if (emptyList == null) {
            f0(6);
        }
        return emptyList;
    }
}
