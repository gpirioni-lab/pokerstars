package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import java.util.Map;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.c;
import kotlin.reflect.jvm.internal.impl.types.g0;
import nm.c;
import nm.f;
import org.jetbrains.annotations.NotNull;
import pl.a1;
import rm.g;

public class d implements c {

    /* renamed from: a  reason: collision with root package name */
    private final g0 f42639a;

    /* renamed from: b  reason: collision with root package name */
    private final Map<f, g<?>> f42640b;

    /* renamed from: c  reason: collision with root package name */
    private final a1 f42641c;

    public d(@NotNull g0 g0Var, @NotNull Map<f, g<?>> map, @NotNull a1 a1Var) {
        if (g0Var == null) {
            b(0);
        }
        if (map == null) {
            b(1);
        }
        if (a1Var == null) {
            b(2);
        }
        this.f42639a = g0Var;
        this.f42640b = map;
        this.f42641c = a1Var;
    }

    private static /* synthetic */ void b(int i10) {
        String str = (i10 == 3 || i10 == 4 || i10 == 5) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[((i10 == 3 || i10 == 4 || i10 == 5) ? 2 : 3)];
        if (i10 == 1) {
            objArr[0] = "valueArguments";
        } else if (i10 == 2) {
            objArr[0] = "source";
        } else if (i10 == 3 || i10 == 4 || i10 == 5) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptorImpl";
        } else {
            objArr[0] = "annotationType";
        }
        if (i10 == 3) {
            objArr[1] = "getType";
        } else if (i10 == 4) {
            objArr[1] = "getAllValueArguments";
        } else if (i10 != 5) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptorImpl";
        } else {
            objArr[1] = "getSource";
        }
        if (!(i10 == 3 || i10 == 4 || i10 == 5)) {
            objArr[2] = "<init>";
        }
        String format = String.format(str, objArr);
        throw ((i10 == 3 || i10 == 4 || i10 == 5) ? new IllegalStateException(format) : new IllegalArgumentException(format));
    }

    @NotNull
    public Map<f, g<?>> a() {
        Map<f, g<?>> map = this.f42640b;
        if (map == null) {
            b(4);
        }
        return map;
    }

    public c f() {
        return c.a.a(this);
    }

    @NotNull
    public a1 getSource() {
        a1 a1Var = this.f42641c;
        if (a1Var == null) {
            b(5);
        }
        return a1Var;
    }

    @NotNull
    public g0 getType() {
        g0 g0Var = this.f42639a;
        if (g0Var == null) {
            b(3);
        }
        return g0Var;
    }

    public String toString() {
        return kotlin.reflect.jvm.internal.impl.renderer.c.f42799g.r(this, (e) null);
    }
}
