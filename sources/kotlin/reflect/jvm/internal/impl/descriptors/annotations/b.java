package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import org.jetbrains.annotations.NotNull;

public class b implements a {

    /* renamed from: a  reason: collision with root package name */
    private final g f42638a;

    public b(@NotNull g gVar) {
        if (gVar == null) {
            f0(0);
        }
        this.f42638a = gVar;
    }

    private static /* synthetic */ void f0(int i10) {
        String str = i10 != 1 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[(i10 != 1 ? 3 : 2)];
        if (i10 != 1) {
            objArr[0] = "annotations";
        } else {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotatedImpl";
        }
        if (i10 != 1) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotatedImpl";
        } else {
            objArr[1] = "getAnnotations";
        }
        if (i10 != 1) {
            objArr[2] = "<init>";
        }
        String format = String.format(str, objArr);
        throw (i10 != 1 ? new IllegalArgumentException(format) : new IllegalStateException(format));
    }

    @NotNull
    public g getAnnotations() {
        g gVar = this.f42638a;
        if (gVar == null) {
            f0(1);
        }
        return gVar;
    }
}
