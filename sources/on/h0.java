package on;

import org.jetbrains.annotations.NotNull;

public interface h0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f44413a = a.f44414a;

    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ a f44414a = new a();
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private static final h0 f44415b = new i0();
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        private static final h0 f44416c = new j0();

        private a() {
        }

        public static /* synthetic */ h0 b(a aVar, long j10, long j11, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                j10 = 0;
            }
            if ((i10 & 2) != 0) {
                j11 = Long.MAX_VALUE;
            }
            return aVar.a(j10, j11);
        }

        @NotNull
        public final h0 a(long j10, long j11) {
            return new k0(j10, j11);
        }

        @NotNull
        public final h0 c() {
            return f44415b;
        }

        @NotNull
        public final h0 d() {
            return f44416c;
        }
    }

    @NotNull
    f<f0> a(@NotNull l0<Integer> l0Var);
}
