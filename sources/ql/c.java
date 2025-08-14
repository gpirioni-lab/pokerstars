package ql;

import org.jetbrains.annotations.NotNull;
import pl.e;
import pl.z0;

public interface c {

    public static final class a implements c {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final a f45826a = new a();

        private a() {
        }

        public boolean e(@NotNull e eVar, @NotNull z0 z0Var) {
            return true;
        }
    }

    public static final class b implements c {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final b f45827a = new b();

        private b() {
        }

        public boolean e(@NotNull e eVar, @NotNull z0 z0Var) {
            return !z0Var.getAnnotations().p(d.a());
        }
    }

    boolean e(@NotNull e eVar, @NotNull z0 z0Var);
}
