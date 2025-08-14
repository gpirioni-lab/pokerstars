package ul;

import em.b;
import em.b0;
import em.r;
import java.lang.reflect.Method;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.List;
import nm.f;
import org.jetbrains.annotations.NotNull;

public final class u extends t implements r {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Method f46628a;

    public u(@NotNull Method method) {
        this.f46628a = method;
    }

    public boolean L() {
        return p() != null;
    }

    @NotNull
    /* renamed from: R */
    public Method P() {
        return this.f46628a;
    }

    @NotNull
    /* renamed from: S */
    public z getReturnType() {
        return z.f46634a.a(P().getGenericReturnType());
    }

    @NotNull
    public List<a0> getTypeParameters() {
        TypeVariable[] typeParameters = P().getTypeParameters();
        ArrayList arrayList = new ArrayList(typeParameters.length);
        for (TypeVariable a0Var : typeParameters) {
            arrayList.add(new a0(a0Var));
        }
        return arrayList;
    }

    @NotNull
    public List<b0> h() {
        return Q(P().getGenericParameterTypes(), P().getParameterAnnotations(), P().isVarArgs());
    }

    public b p() {
        Object defaultValue = P().getDefaultValue();
        if (defaultValue != null) {
            return f.f46604b.a(defaultValue, (f) null);
        }
        return null;
    }
}
