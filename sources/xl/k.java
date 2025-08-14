package xl;

import ml.c;
import ml.d;
import org.jetbrains.annotations.NotNull;
import pl.b;
import pl.m;
import pl.u0;
import pl.w;
import pm.e;

public final class k {
    private static /* synthetic */ void a(int i10) {
        Object[] objArr = new Object[3];
        if (i10 == 1 || i10 == 2) {
            objArr[0] = "companionObject";
        } else if (i10 != 3) {
            objArr[0] = "propertyDescriptor";
        } else {
            objArr[0] = "memberDescriptor";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/DescriptorsJvmAbiUtil";
        if (i10 == 1) {
            objArr[2] = "isClassCompanionObjectWithBackingFieldsInOuter";
        } else if (i10 == 2) {
            objArr[2] = "isMappedIntrinsicCompanionObject";
        } else if (i10 != 3) {
            objArr[2] = "isPropertyWithBackingFieldInOuterClass";
        } else {
            objArr[2] = "hasJvmFieldAnnotation";
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    public static boolean b(@NotNull b bVar) {
        w u02;
        if (bVar == null) {
            a(3);
        }
        if (!(bVar instanceof u0) || (u02 = ((u0) bVar).u0()) == null || !u02.getAnnotations().p(a0.f46753b)) {
            return bVar.getAnnotations().p(a0.f46753b);
        }
        return true;
    }

    public static boolean c(@NotNull m mVar) {
        if (mVar == null) {
            a(1);
        }
        if (!e.x(mVar) || !e.w(mVar.b()) || d((pl.e) mVar)) {
            return false;
        }
        return true;
    }

    public static boolean d(@NotNull pl.e eVar) {
        if (eVar == null) {
            a(2);
        }
        return d.a(c.f43864a, eVar);
    }

    public static boolean e(@NotNull u0 u0Var) {
        if (u0Var == null) {
            a(0);
        }
        if (u0Var.getKind() == b.a.FAKE_OVERRIDE) {
            return false;
        }
        if (c(u0Var.b())) {
            return true;
        }
        if (!e.x(u0Var.b()) || !b(u0Var)) {
            return false;
        }
        return true;
    }
}
