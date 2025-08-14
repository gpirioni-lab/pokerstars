package ql;

import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.types.g0;
import nm.f;
import org.jetbrains.annotations.NotNull;
import pl.d;
import pl.e;
import pl.z0;

public interface a {

    /* renamed from: ql.a$a  reason: collision with other inner class name */
    public static final class C0850a implements a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final C0850a f45825a = new C0850a();

        private C0850a() {
        }

        @NotNull
        public Collection<d> a(@NotNull e eVar) {
            return r.j();
        }

        @NotNull
        public Collection<f> b(@NotNull e eVar) {
            return r.j();
        }

        @NotNull
        public Collection<z0> c(@NotNull f fVar, @NotNull e eVar) {
            return r.j();
        }

        @NotNull
        public Collection<g0> d(@NotNull e eVar) {
            return r.j();
        }
    }

    @NotNull
    Collection<d> a(@NotNull e eVar);

    @NotNull
    Collection<f> b(@NotNull e eVar);

    @NotNull
    Collection<z0> c(@NotNull f fVar, @NotNull e eVar);

    @NotNull
    Collection<g0> d(@NotNull e eVar);
}
