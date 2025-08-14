package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

public interface c<R, T> {

    public static abstract class a {
        protected static Type getParameterUpperBound(int i10, ParameterizedType parameterizedType) {
            return z.g(i10, parameterizedType);
        }

        protected static Class<?> getRawType(Type type) {
            return z.h(type);
        }

        public abstract c<?, ?> get(Type type, Annotation[] annotationArr, v vVar);
    }

    T adapt(b<R> bVar);

    Type responseType();
}
