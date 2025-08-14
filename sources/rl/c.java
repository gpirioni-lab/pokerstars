package rl;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.g;
import kotlin.reflect.jvm.internal.impl.types.g0;
import kotlin.reflect.jvm.internal.impl.types.o1;
import kotlin.reflect.jvm.internal.impl.types.v1;
import nm.f;
import nm.h;
import org.jetbrains.annotations.NotNull;
import pl.a;
import pl.a1;
import pl.e;
import pl.f1;
import pl.j1;
import pl.o;
import pl.r0;
import pl.t;
import pl.u;
import pl.x0;
import wm.j;

public abstract class c extends j implements x0 {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c(@NotNull g gVar) {
        super(gVar, h.f44071i);
        if (gVar == null) {
            f0(0);
        }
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
            case 11:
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
            case 11:
                i11 = 2;
                break;
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 2:
                objArr[0] = AppMeasurementSdk.ConditionalUserProperty.NAME;
                break;
            case 3:
                objArr[0] = "substitutor";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractReceiverParameterDescriptor";
                break;
            default:
                objArr[0] = "annotations";
                break;
        }
        switch (i10) {
            case 4:
                objArr[1] = "getContextReceiverParameters";
                break;
            case 5:
                objArr[1] = "getTypeParameters";
                break;
            case 6:
                objArr[1] = "getType";
                break;
            case 7:
                objArr[1] = "getValueParameters";
                break;
            case 8:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case 9:
                objArr[1] = "getVisibility";
                break;
            case 10:
                objArr[1] = "getOriginal";
                break;
            case 11:
                objArr[1] = "getSource";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractReceiverParameterDescriptor";
                break;
        }
        switch (i10) {
            case 3:
                objArr[2] = "substitute";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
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
            case 11:
                th2 = new IllegalStateException(format);
                break;
            default:
                th2 = new IllegalArgumentException(format);
                break;
        }
        throw th2;
    }

    @NotNull
    /* renamed from: D0 */
    public r0 a() {
        return this;
    }

    public x0 I() {
        return null;
    }

    public x0 L() {
        return null;
    }

    public <R, D> R M(o<R, D> oVar, D d10) {
        return oVar.j(this, d10);
    }

    @NotNull
    public Collection<? extends a> e() {
        Set emptySet = Collections.emptySet();
        if (emptySet == null) {
            f0(8);
        }
        return emptySet;
    }

    public boolean e0() {
        return false;
    }

    public g0 getReturnType() {
        return getType();
    }

    @NotNull
    public a1 getSource() {
        a1 a1Var = a1.f45488a;
        if (a1Var == null) {
            f0(11);
        }
        return a1Var;
    }

    @NotNull
    public g0 getType() {
        g0 type = getValue().getType();
        if (type == null) {
            f0(6);
        }
        return type;
    }

    @NotNull
    public List<f1> getTypeParameters() {
        List<f1> emptyList = Collections.emptyList();
        if (emptyList == null) {
            f0(5);
        }
        return emptyList;
    }

    @NotNull
    public u getVisibility() {
        u uVar = t.f45539f;
        if (uVar == null) {
            f0(9);
        }
        return uVar;
    }

    @NotNull
    public List<j1> h() {
        List<j1> emptyList = Collections.emptyList();
        if (emptyList == null) {
            f0(7);
        }
        return emptyList;
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c(@NotNull g gVar, @NotNull f fVar) {
        super(gVar, fVar);
        if (gVar == null) {
            f0(1);
        }
        if (fVar == null) {
            f0(2);
        }
    }

    public x0 c(@NotNull o1 o1Var) {
        g0 g0Var;
        if (o1Var == null) {
            f0(3);
        }
        if (o1Var.k()) {
            return this;
        }
        if (b() instanceof e) {
            g0Var = o1Var.p(getType(), v1.OUT_VARIANCE);
        } else {
            g0Var = o1Var.p(getType(), v1.INVARIANT);
        }
        if (g0Var == null) {
            return null;
        }
        if (g0Var == getType()) {
            return this;
        }
        return new f0(b(), new j(g0Var), getAnnotations());
    }
}
