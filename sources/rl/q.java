package rl;

import kotlin.reflect.jvm.internal.impl.descriptors.annotations.g;
import org.jetbrains.annotations.NotNull;
import pl.e;
import pl.m;

public class q extends c {

    /* renamed from: c  reason: collision with root package name */
    private final e f46307c;

    /* renamed from: d  reason: collision with root package name */
    private final wm.e f46308d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public q(@NotNull e eVar) {
        super(g.W.b());
        if (eVar == null) {
            f0(0);
        }
        this.f46307c = eVar;
        this.f46308d = new wm.e(eVar, (wm.e) null);
    }

    private static /* synthetic */ void f0(int i10) {
        String str = (i10 == 1 || i10 == 2) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[((i10 == 1 || i10 == 2) ? 2 : 3)];
        if (i10 == 1 || i10 == 2) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazyClassReceiverParameterDescriptor";
        } else if (i10 != 3) {
            objArr[0] = "descriptor";
        } else {
            objArr[0] = "newOwner";
        }
        if (i10 == 1) {
            objArr[1] = "getValue";
        } else if (i10 != 2) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazyClassReceiverParameterDescriptor";
        } else {
            objArr[1] = "getContainingDeclaration";
        }
        if (!(i10 == 1 || i10 == 2)) {
            if (i10 != 3) {
                objArr[2] = "<init>";
            } else {
                objArr[2] = "copy";
            }
        }
        String format = String.format(str, objArr);
        throw ((i10 == 1 || i10 == 2) ? new IllegalStateException(format) : new IllegalArgumentException(format));
    }

    @NotNull
    public m b() {
        e eVar = this.f46307c;
        if (eVar == null) {
            f0(2);
        }
        return eVar;
    }

    @NotNull
    public wm.g getValue() {
        wm.e eVar = this.f46308d;
        if (eVar == null) {
            f0(1);
        }
        return eVar;
    }

    public String toString() {
        return "class " + this.f46307c.getName() + "::this";
    }
}
