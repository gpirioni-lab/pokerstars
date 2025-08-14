package rl;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.b;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.g;
import kotlin.reflect.jvm.internal.impl.renderer.c;
import nm.f;
import org.jetbrains.annotations.NotNull;
import pl.m;

public abstract class j extends b implements m {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final f f46220b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public j(@NotNull g gVar, @NotNull f fVar) {
        super(gVar);
        if (gVar == null) {
            f0(0);
        }
        if (fVar == null) {
            f0(1);
        }
        this.f46220b = fVar;
    }

    private static /* synthetic */ void f0(int i10) {
        String str = (i10 == 2 || i10 == 3 || i10 == 5 || i10 == 6) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[((i10 == 2 || i10 == 3 || i10 == 5 || i10 == 6) ? 2 : 3)];
        switch (i10) {
            case 1:
                objArr[0] = AppMeasurementSdk.ConditionalUserProperty.NAME;
                break;
            case 2:
            case 3:
            case 5:
            case 6:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorImpl";
                break;
            case 4:
                objArr[0] = "descriptor";
                break;
            default:
                objArr[0] = "annotations";
                break;
        }
        if (i10 == 2) {
            objArr[1] = "getName";
        } else if (i10 == 3) {
            objArr[1] = "getOriginal";
        } else if (i10 == 5 || i10 == 6) {
            objArr[1] = "toString";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorImpl";
        }
        if (!(i10 == 2 || i10 == 3)) {
            if (i10 == 4) {
                objArr[2] = "toString";
            } else if (!(i10 == 5 || i10 == 6)) {
                objArr[2] = "<init>";
            }
        }
        String format = String.format(str, objArr);
        throw ((i10 == 2 || i10 == 3 || i10 == 5 || i10 == 6) ? new IllegalStateException(format) : new IllegalArgumentException(format));
    }

    @NotNull
    public static String i0(@NotNull m mVar) {
        if (mVar == null) {
            f0(4);
        }
        try {
            String str = c.f42802j.q(mVar) + "[" + mVar.getClass().getSimpleName() + StyleConstants.SpecialSymbols.STYLE_REFERENCE_PREFIX + Integer.toHexString(System.identityHashCode(mVar)) + "]";
            if (str == null) {
                f0(5);
            }
            return str;
        } catch (Throwable unused) {
            String str2 = mVar.getClass().getSimpleName() + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + mVar.getName();
            if (str2 == null) {
                f0(6);
            }
            return str2;
        }
    }

    @NotNull
    public m a() {
        return this;
    }

    @NotNull
    public f getName() {
        f fVar = this.f46220b;
        if (fVar == null) {
            f0(2);
        }
        return fVar;
    }

    public String toString() {
        return i0(this);
    }
}
