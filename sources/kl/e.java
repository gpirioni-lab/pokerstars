package kl;

import java.lang.reflect.Member;
import java.lang.reflect.Type;
import java.util.List;
import org.jetbrains.annotations.NotNull;

public interface e<M extends Member> {

    public static final class a {
        public static <M extends Member> void a(@NotNull e<? extends M> eVar, @NotNull Object[] objArr) {
            if (g.a(eVar) != objArr.length) {
                throw new IllegalArgumentException("Callable expects " + g.a(eVar) + " arguments, but " + objArr.length + " were provided.");
            }
        }
    }

    M a();

    @NotNull
    List<Type> b();

    Object call(@NotNull Object[] objArr);

    @NotNull
    Type getReturnType();
}
