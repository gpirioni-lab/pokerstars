package kotlin.reflect.jvm.internal.impl.renderer;

import java.util.Set;
import nm.c;
import org.jetbrains.annotations.NotNull;

public interface f {

    public static final class a {
        public static boolean a(@NotNull f fVar) {
            return fVar.j().getIncludeAnnotationArguments();
        }

        public static boolean b(@NotNull f fVar) {
            return fVar.j().getIncludeEmptyAnnotationArguments();
        }
    }

    void a(boolean z10);

    void b(@NotNull k kVar);

    void c(boolean z10);

    boolean d();

    void e(boolean z10);

    void f(boolean z10);

    void g(@NotNull m mVar);

    @NotNull
    Set<c> h();

    boolean i();

    @NotNull
    a j();

    void k(@NotNull Set<c> set);

    void l(@NotNull Set<? extends e> set);

    void m(@NotNull b bVar);

    void n(boolean z10);

    void o(boolean z10);

    void p(boolean z10);
}
