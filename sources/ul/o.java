package ul;

import em.b0;
import em.k;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

public final class o extends t implements k {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Constructor<?> f46624a;

    public o(@NotNull Constructor<?> constructor) {
        this.f46624a = constructor;
    }

    @NotNull
    /* renamed from: R */
    public Constructor<?> P() {
        return this.f46624a;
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
        boolean z10;
        Type[] genericParameterTypes = P().getGenericParameterTypes();
        if (genericParameterTypes.length == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return r.j();
        }
        Class<?> declaringClass = P().getDeclaringClass();
        if (declaringClass.getDeclaringClass() != null && !Modifier.isStatic(declaringClass.getModifiers())) {
            genericParameterTypes = (Type[]) l.j(genericParameterTypes, 1, genericParameterTypes.length);
        }
        Annotation[][] parameterAnnotations = P().getParameterAnnotations();
        if (parameterAnnotations.length >= genericParameterTypes.length) {
            if (parameterAnnotations.length > genericParameterTypes.length) {
                parameterAnnotations = (Annotation[][]) l.j(parameterAnnotations, parameterAnnotations.length - genericParameterTypes.length, parameterAnnotations.length);
            }
            return Q(genericParameterTypes, parameterAnnotations, P().isVarArgs());
        }
        throw new IllegalStateException("Illegal generic signature: " + P());
    }
}
