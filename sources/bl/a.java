package bl;

import java.lang.annotation.Annotation;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.n0;
import kotlin.reflect.d;
import org.jetbrains.annotations.NotNull;

public final class a {
    @NotNull
    public static final <T extends Annotation> d<? extends T> a(@NotNull T t10) {
        return e(t10.annotationType());
    }

    @NotNull
    public static final <T> Class<T> b(@NotNull d<T> dVar) {
        return ((h) dVar).j();
    }

    @NotNull
    public static final <T> Class<T> c(@NotNull d<T> dVar) {
        Class<?> j10 = ((h) dVar).j();
        if (!j10.isPrimitive()) {
            return j10;
        }
        String name = j10.getName();
        switch (name.hashCode()) {
            case -1325958191:
                if (!name.equals("double")) {
                    return j10;
                }
                return Double.class;
            case 104431:
                if (!name.equals("int")) {
                    return j10;
                }
                return Integer.class;
            case 3039496:
                if (!name.equals("byte")) {
                    return j10;
                }
                return Byte.class;
            case 3052374:
                if (!name.equals("char")) {
                    return j10;
                }
                return Character.class;
            case 3327612:
                if (!name.equals("long")) {
                    return j10;
                }
                return Long.class;
            case 3625364:
                if (!name.equals("void")) {
                    return j10;
                }
                return Void.class;
            case 64711720:
                if (!name.equals("boolean")) {
                    return j10;
                }
                return Boolean.class;
            case 97526364:
                if (!name.equals("float")) {
                    return j10;
                }
                return Float.class;
            case 109413500:
                if (!name.equals("short")) {
                    return j10;
                }
                return Short.class;
            default:
                return j10;
        }
    }

    public static final <T> Class<T> d(@NotNull d<T> dVar) {
        Class<?> j10 = ((h) dVar).j();
        if (j10.isPrimitive()) {
            return j10;
        }
        String name = j10.getName();
        switch (name.hashCode()) {
            case -2056817302:
                if (name.equals("java.lang.Integer")) {
                    return Integer.TYPE;
                }
                break;
            case -527879800:
                if (name.equals("java.lang.Float")) {
                    return Float.TYPE;
                }
                break;
            case -515992664:
                if (name.equals("java.lang.Short")) {
                    return Short.TYPE;
                }
                break;
            case 155276373:
                if (name.equals("java.lang.Character")) {
                    return Character.TYPE;
                }
                break;
            case 344809556:
                if (name.equals("java.lang.Boolean")) {
                    return Boolean.TYPE;
                }
                break;
            case 398507100:
                if (name.equals("java.lang.Byte")) {
                    return Byte.TYPE;
                }
                break;
            case 398795216:
                if (name.equals("java.lang.Long")) {
                    return Long.TYPE;
                }
                break;
            case 399092968:
                if (name.equals("java.lang.Void")) {
                    return Void.TYPE;
                }
                break;
            case 761287205:
                if (name.equals("java.lang.Double")) {
                    return Double.TYPE;
                }
                break;
        }
        return null;
    }

    @NotNull
    public static final <T> d<T> e(@NotNull Class<T> cls) {
        return n0.b(cls);
    }
}
