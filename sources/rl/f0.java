package rl;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import nm.f;
import nm.h;
import org.jetbrains.annotations.NotNull;
import pl.m;
import wm.g;

public class f0 extends c {

    /* renamed from: c  reason: collision with root package name */
    private final m f46205c;

    /* renamed from: d  reason: collision with root package name */
    private g f46206d;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public f0(@NotNull m mVar, @NotNull g gVar, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.annotations.g gVar2) {
        this(mVar, gVar, gVar2, h.f44071i);
        if (mVar == null) {
            f0(0);
        }
        if (gVar == null) {
            f0(1);
        }
        if (gVar2 == null) {
            f0(2);
        }
    }

    private static /* synthetic */ void f0(int i10) {
        String str = (i10 == 7 || i10 == 8) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[((i10 == 7 || i10 == 8) ? 2 : 3)];
        switch (i10) {
            case 1:
            case 4:
                objArr[0] = "value";
                break;
            case 2:
            case 5:
                objArr[0] = "annotations";
                break;
            case 6:
                objArr[0] = AppMeasurementSdk.ConditionalUserProperty.NAME;
                break;
            case 7:
            case 8:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ReceiverParameterDescriptorImpl";
                break;
            case 9:
                objArr[0] = "newOwner";
                break;
            case 10:
                objArr[0] = "outType";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        if (i10 == 7) {
            objArr[1] = "getValue";
        } else if (i10 != 8) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ReceiverParameterDescriptorImpl";
        } else {
            objArr[1] = "getContainingDeclaration";
        }
        switch (i10) {
            case 7:
            case 8:
                break;
            case 9:
                objArr[2] = "copy";
                break;
            case 10:
                objArr[2] = "setOutType";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String format = String.format(str, objArr);
        throw ((i10 == 7 || i10 == 8) ? new IllegalStateException(format) : new IllegalArgumentException(format));
    }

    @NotNull
    public m b() {
        m mVar = this.f46205c;
        if (mVar == null) {
            f0(8);
        }
        return mVar;
    }

    @NotNull
    public g getValue() {
        g gVar = this.f46206d;
        if (gVar == null) {
            f0(7);
        }
        return gVar;
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public f0(@NotNull m mVar, @NotNull g gVar, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.annotations.g gVar2, @NotNull f fVar) {
        super(gVar2, fVar);
        if (mVar == null) {
            f0(3);
        }
        if (gVar == null) {
            f0(4);
        }
        if (gVar2 == null) {
            f0(5);
        }
        if (fVar == null) {
            f0(6);
        }
        this.f46205c = mVar;
        this.f46206d = gVar;
    }
}
