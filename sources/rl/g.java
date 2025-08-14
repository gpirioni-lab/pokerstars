package rl;

import bn.n;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import nm.f;
import org.jetbrains.annotations.NotNull;
import pl.a1;
import pl.m;

public abstract class g extends a {

    /* renamed from: f  reason: collision with root package name */
    private final m f46207f;

    /* renamed from: g  reason: collision with root package name */
    private final a1 f46208g;

    /* renamed from: h  reason: collision with root package name */
    private final boolean f46209h;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    protected g(@NotNull n nVar, @NotNull m mVar, @NotNull f fVar, @NotNull a1 a1Var, boolean z10) {
        super(nVar, fVar);
        if (nVar == null) {
            D0(0);
        }
        if (mVar == null) {
            D0(1);
        }
        if (fVar == null) {
            D0(2);
        }
        if (a1Var == null) {
            D0(3);
        }
        this.f46207f = mVar;
        this.f46208g = a1Var;
        this.f46209h = z10;
    }

    private static /* synthetic */ void D0(int i10) {
        String str = (i10 == 4 || i10 == 5) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[((i10 == 4 || i10 == 5) ? 2 : 3)];
        if (i10 == 1) {
            objArr[0] = "containingDeclaration";
        } else if (i10 == 2) {
            objArr[0] = AppMeasurementSdk.ConditionalUserProperty.NAME;
        } else if (i10 == 3) {
            objArr[0] = "source";
        } else if (i10 == 4 || i10 == 5) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorBase";
        } else {
            objArr[0] = "storageManager";
        }
        if (i10 == 4) {
            objArr[1] = "getContainingDeclaration";
        } else if (i10 != 5) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorBase";
        } else {
            objArr[1] = "getSource";
        }
        if (!(i10 == 4 || i10 == 5)) {
            objArr[2] = "<init>";
        }
        String format = String.format(str, objArr);
        throw ((i10 == 4 || i10 == 5) ? new IllegalStateException(format) : new IllegalArgumentException(format));
    }

    @NotNull
    public m b() {
        m mVar = this.f46207f;
        if (mVar == null) {
            D0(4);
        }
        return mVar;
    }

    @NotNull
    public a1 getSource() {
        a1 a1Var = this.f46208g;
        if (a1Var == null) {
            D0(5);
        }
        return a1Var;
    }

    public boolean isExternal() {
        return this.f46209h;
    }
}
