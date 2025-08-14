package gm;

import nm.f;
import org.jetbrains.annotations.NotNull;
import pl.a1;

public interface s {

    public interface a {
        void a();

        void b(f fVar, @NotNull rm.f fVar2);

        void c(f fVar, @NotNull nm.b bVar, @NotNull f fVar2);

        b d(f fVar);

        a e(f fVar, @NotNull nm.b bVar);

        void f(f fVar, Object obj);
    }

    public interface b {
        void a();

        a b(@NotNull nm.b bVar);

        void c(@NotNull rm.f fVar);

        void d(Object obj);

        void e(@NotNull nm.b bVar, @NotNull f fVar);
    }

    public interface c {
        void a();

        a c(@NotNull nm.b bVar, @NotNull a1 a1Var);
    }

    public interface d {
        e a(@NotNull f fVar, @NotNull String str);

        c b(@NotNull f fVar, @NotNull String str, Object obj);
    }

    public interface e extends c {
        a b(int i10, @NotNull nm.b bVar, @NotNull a1 a1Var);
    }

    void a(@NotNull d dVar, byte[] bArr);

    void b(@NotNull c cVar, byte[] bArr);

    @NotNull
    hm.a c();

    @NotNull
    nm.b g();

    @NotNull
    String getLocation();
}
