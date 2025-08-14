package retrofit2;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;

public interface f<F, T> {

    public static abstract class a {
        protected static Type a(int i10, ParameterizedType parameterizedType) {
            return z.g(i10, parameterizedType);
        }

        protected static Class<?> b(Type type) {
            return z.h(type);
        }

        public f<?, RequestBody> c(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, v vVar) {
            return null;
        }

        public f<ResponseBody, ?> d(Type type, Annotation[] annotationArr, v vVar) {
            return null;
        }

        public f<?, String> e(Type type, Annotation[] annotationArr, v vVar) {
            return null;
        }
    }

    T convert(F f10) throws IOException;
}
