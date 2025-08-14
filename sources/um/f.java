package um;

import am.g;
import java.util.Collection;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import pl.d;
import pl.e;
import pl.z0;

public interface f {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f46640a = a.f46641a;

    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ a f46641a = new a();
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private static final a f46642b = new a(r.j());

        private a() {
        }

        @NotNull
        public final a a() {
            return f46642b;
        }
    }

    void a(@NotNull g gVar, @NotNull e eVar, @NotNull nm.f fVar, @NotNull Collection<z0> collection);

    void b(@NotNull g gVar, @NotNull e eVar, @NotNull List<d> list);

    @NotNull
    List<nm.f> c(@NotNull g gVar, @NotNull e eVar);

    void d(@NotNull g gVar, @NotNull e eVar, @NotNull nm.f fVar, @NotNull Collection<z0> collection);

    @NotNull
    List<nm.f> e(@NotNull g gVar, @NotNull e eVar);

    void f(@NotNull g gVar, @NotNull e eVar, @NotNull nm.f fVar, @NotNull List<e> list);

    @NotNull
    List<nm.f> g(@NotNull g gVar, @NotNull e eVar);
}
