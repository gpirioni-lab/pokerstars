package sd;

import java.util.List;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;
import sd.d;

public interface e {
    void a(@NotNull String str);

    void add(@NotNull String str);

    void b(@NotNull String str, List<? extends Pair<String, ? extends Object>> list);

    void c(@NotNull String str);

    @NotNull
    String d();

    void e(@NotNull String str, d.a aVar);

    void f();

    void g(String str, d.a aVar, @NotNull d dVar);

    void h(@NotNull String str, Pair<String, ? extends Object> pair);

    void i();

    void j(@NotNull String str);

    void k(String str, String str2, String str3, String str4);

    void l(@NotNull d dVar);

    void pause();

    void remove(@NotNull String str);

    void resume();
}
