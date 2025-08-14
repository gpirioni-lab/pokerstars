package zc;

import java.lang.reflect.Type;

public final class j {
    public static boolean a(Type type) {
        return (type instanceof Class) && ((Class) type).isPrimitive();
    }
}
