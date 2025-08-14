package tl;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import org.jetbrains.annotations.NotNull;
import ul.d;

final class m {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final m f46529a = new m();

    private m() {
    }

    @NotNull
    public final String a(@NotNull Constructor<?> constructor) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("(");
        for (Class b10 : constructor.getParameterTypes()) {
            sb2.append(d.b(b10));
        }
        sb2.append(")V");
        return sb2.toString();
    }

    @NotNull
    public final String b(@NotNull Field field) {
        return d.b(field.getType());
    }

    @NotNull
    public final String c(@NotNull Method method) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("(");
        for (Class b10 : method.getParameterTypes()) {
            sb2.append(d.b(b10));
        }
        sb2.append(")");
        sb2.append(d.b(method.getReturnType()));
        return sb2.toString();
    }
}
