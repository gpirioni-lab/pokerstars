package rl;

import bn.j;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.types.g0;
import nm.f;
import org.jetbrains.annotations.NotNull;
import pl.a1;
import pl.m;
import rm.g;

public abstract class n0 extends m0 {

    /* renamed from: f  reason: collision with root package name */
    private final boolean f46254f;

    /* renamed from: g  reason: collision with root package name */
    protected j<g<?>> f46255g;

    /* renamed from: h  reason: collision with root package name */
    protected Function0<j<g<?>>> f46256h;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public n0(@NotNull m mVar, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.annotations.g gVar, @NotNull f fVar, g0 g0Var, boolean z10, @NotNull a1 a1Var) {
        super(mVar, gVar, fVar, g0Var, a1Var);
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
        this.f46254f = z10;
    }

    private static /* synthetic */ void f0(int i10) {
        Object[] objArr = new Object[3];
        if (i10 == 1) {
            objArr[0] = "annotations";
        } else if (i10 == 2) {
            objArr[0] = AppMeasurementSdk.ConditionalUserProperty.NAME;
        } else if (i10 == 3) {
            objArr[0] = "source";
        } else if (i10 == 4 || i10 == 5) {
            objArr[0] = "compileTimeInitializerFactory";
        } else {
            objArr[0] = "containingDeclaration";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorWithInitializerImpl";
        if (i10 == 4) {
            objArr[2] = "setCompileTimeInitializerFactory";
        } else if (i10 != 5) {
            objArr[2] = "<init>";
        } else {
            objArr[2] = "setCompileTimeInitializer";
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    public void I0(j<g<?>> jVar, @NotNull Function0<j<g<?>>> function0) {
        if (function0 == null) {
            f0(5);
        }
        this.f46256h = function0;
        if (jVar == null) {
            jVar = function0.invoke();
        }
        this.f46255g = jVar;
    }

    public void J0(@NotNull Function0<j<g<?>>> function0) {
        if (function0 == null) {
            f0(4);
        }
        I0((j<g<?>>) null, function0);
    }

    public boolean K() {
        return this.f46254f;
    }

    public g<?> n0() {
        j<g<?>> jVar = this.f46255g;
        if (jVar != null) {
            return (g) jVar.invoke();
        }
        return null;
    }
}
