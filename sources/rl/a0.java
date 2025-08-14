package rl;

import bn.n;
import nm.c;
import org.jetbrains.annotations.NotNull;
import pl.g0;
import pl.q0;

public interface a0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f46138a = a.f46139a;

    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ a f46139a = new a();
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private static final g0<a0> f46140b = new g0<>("PackageViewDescriptorFactory");

        private a() {
        }

        @NotNull
        public final g0<a0> a() {
            return f46140b;
        }
    }

    public static final class b implements a0 {
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        public static final b f46141b = new b();

        private b() {
        }

        @NotNull
        public q0 a(@NotNull x xVar, @NotNull c cVar, @NotNull n nVar) {
            return new r(xVar, cVar, nVar);
        }
    }

    @NotNull
    q0 a(@NotNull x xVar, @NotNull c cVar, @NotNull n nVar);
}
