package wo;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.f;
import retrofit2.v;

public final class k extends f.a {
    private k() {
    }

    public static k f() {
        return new k();
    }

    public f<?, RequestBody> c(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, v vVar) {
        if (type == String.class || type == Boolean.TYPE || type == Boolean.class || type == Byte.TYPE || type == Byte.class || type == Character.TYPE || type == Character.class || type == Double.TYPE || type == Double.class || type == Float.TYPE || type == Float.class || type == Integer.TYPE || type == Integer.class || type == Long.TYPE || type == Long.class || type == Short.TYPE || type == Short.class) {
            return a.f46736a;
        }
        return null;
    }

    public f<ResponseBody, ?> d(Type type, Annotation[] annotationArr, v vVar) {
        if (type == String.class) {
            return j.f46746a;
        }
        if (type == Boolean.class || type == Boolean.TYPE) {
            return b.f46738a;
        }
        if (type == Byte.class || type == Byte.TYPE) {
            return c.f46739a;
        }
        if (type == Character.class || type == Character.TYPE) {
            return d.f46740a;
        }
        if (type == Double.class || type == Double.TYPE) {
            return e.f46741a;
        }
        if (type == Float.class || type == Float.TYPE) {
            return f.f46742a;
        }
        if (type == Integer.class || type == Integer.TYPE) {
            return g.f46743a;
        }
        if (type == Long.class || type == Long.TYPE) {
            return h.f46744a;
        }
        if (type == Short.class || type == Short.TYPE) {
            return i.f46745a;
        }
        return null;
    }
}
