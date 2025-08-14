package rl;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.g;
import nm.f;
import org.jetbrains.annotations.NotNull;
import pl.a1;
import pl.m;
import pl.n;
import pl.p;

public abstract class k extends j implements n {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final m f46223c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final a1 f46224d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    protected k(@NotNull m mVar, @NotNull g gVar, @NotNull f fVar, @NotNull a1 a1Var) {
        super(gVar, fVar);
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
        this.f46223c = mVar;
        this.f46224d = a1Var;
    }

    private static /* synthetic */ void f0(int i10) {
        String str = (i10 == 4 || i10 == 5 || i10 == 6) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[((i10 == 4 || i10 == 5 || i10 == 6) ? 2 : 3)];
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
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorNonRootImpl";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        if (i10 == 4) {
            objArr[1] = "getOriginal";
        } else if (i10 == 5) {
            objArr[1] = "getContainingDeclaration";
        } else if (i10 != 6) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorNonRootImpl";
        } else {
            objArr[1] = "getSource";
        }
        if (!(i10 == 4 || i10 == 5 || i10 == 6)) {
            objArr[2] = "<init>";
        }
        String format = String.format(str, objArr);
        throw ((i10 == 4 || i10 == 5 || i10 == 6) ? new IllegalStateException(format) : new IllegalArgumentException(format));
    }

    @NotNull
    /* renamed from: D0 */
    public p a() {
        p pVar = (p) super.a();
        if (pVar == null) {
            f0(4);
        }
        return pVar;
    }

    @NotNull
    public m b() {
        m mVar = this.f46223c;
        if (mVar == null) {
            f0(5);
        }
        return mVar;
    }

    @NotNull
    public a1 getSource() {
        a1 a1Var = this.f46224d;
        if (a1Var == null) {
            f0(6);
        }
        return a1Var;
    }
}
