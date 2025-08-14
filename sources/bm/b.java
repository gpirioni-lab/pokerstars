package bm;

import em.n;
import em.r;
import em.w;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import nm.f;
import org.jetbrains.annotations.NotNull;

public interface b {

    public static final class a implements b {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final a f41272a = new a();

        private a() {
        }

        @NotNull
        public Set<f> a() {
            return t0.e();
        }

        public n c(@NotNull f fVar) {
            return null;
        }

        @NotNull
        public Set<f> d() {
            return t0.e();
        }

        @NotNull
        public Set<f> e() {
            return t0.e();
        }

        public w f(@NotNull f fVar) {
            return null;
        }

        @NotNull
        /* renamed from: g */
        public List<r> b(@NotNull f fVar) {
            return r.j();
        }
    }

    @NotNull
    Set<f> a();

    @NotNull
    Collection<r> b(@NotNull f fVar);

    n c(@NotNull f fVar);

    @NotNull
    Set<f> d();

    @NotNull
    Set<f> e();

    w f(@NotNull f fVar);
}
