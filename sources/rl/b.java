package rl;

import bn.n;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.g;
import kotlin.reflect.jvm.internal.impl.types.v1;
import nm.f;
import org.jetbrains.annotations.NotNull;
import pl.a1;
import pl.d1;
import pl.m;

public abstract class b extends e {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public b(@NotNull n nVar, @NotNull m mVar, @NotNull g gVar, @NotNull f fVar, @NotNull v1 v1Var, boolean z10, int i10, @NotNull a1 a1Var, @NotNull d1 d1Var) {
        super(nVar, mVar, gVar, fVar, v1Var, z10, i10, a1Var, d1Var);
        if (nVar == null) {
            f0(0);
        }
        if (mVar == null) {
            f0(1);
        }
        if (gVar == null) {
            f0(2);
        }
        if (fVar == null) {
            f0(3);
        }
        if (v1Var == null) {
            f0(4);
        }
        if (a1Var == null) {
            f0(5);
        }
        if (d1Var == null) {
            f0(6);
        }
    }

    private static /* synthetic */ void f0(int i10) {
        Object[] objArr = new Object[3];
        switch (i10) {
            case 1:
                objArr[0] = "containingDeclaration";
                break;
            case 2:
                objArr[0] = "annotations";
                break;
            case 3:
                objArr[0] = AppMeasurementSdk.ConditionalUserProperty.NAME;
                break;
            case 4:
                objArr[0] = "variance";
                break;
            case 5:
                objArr[0] = "source";
                break;
            case 6:
                objArr[0] = "supertypeLoopChecker";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractLazyTypeParameterDescriptor";
        objArr[2] = "<init>";
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    public String toString() {
        String str;
        Object[] objArr = new Object[3];
        String str2 = "";
        if (v()) {
            str = "reified ";
        } else {
            str = str2;
        }
        objArr[0] = str;
        if (k() != v1.INVARIANT) {
            str2 = k() + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX;
        }
        objArr[1] = str2;
        objArr[2] = getName();
        return String.format("%s%s%s", objArr);
    }
}
