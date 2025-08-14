package tl;

import dm.b;
import org.jetbrains.annotations.NotNull;
import pl.b1;
import ul.p;

public final class l implements b {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final l f46527a = new l();

    public static final class a implements dm.a {
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final p f46528b;

        public a(@NotNull p pVar) {
            this.f46528b = pVar;
        }

        @NotNull
        public b1 b() {
            return b1.f45490a;
        }

        @NotNull
        /* renamed from: d */
        public p c() {
            return this.f46528b;
        }

        @NotNull
        public String toString() {
            return a.class.getName() + ": " + c();
        }
    }

    private l() {
    }

    @NotNull
    public dm.a a(@NotNull em.l lVar) {
        return new a((p) lVar);
    }
}
