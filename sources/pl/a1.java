package pl;

import org.jetbrains.annotations.NotNull;

public interface a1 {

    /* renamed from: a  reason: collision with root package name */
    public static final a1 f45488a = new a();

    static class a implements a1 {
        a() {
        }

        private static /* synthetic */ void d(int i10) {
            throw new IllegalStateException(String.format("@NotNull method %s.%s must not return null", new Object[]{"kotlin/reflect/jvm/internal/impl/descriptors/SourceElement$1", "getContainingFile"}));
        }

        @NotNull
        public b1 b() {
            b1 b1Var = b1.f45490a;
            if (b1Var == null) {
                d(0);
            }
            return b1Var;
        }

        public String toString() {
            return "NO_SOURCE";
        }
    }

    @NotNull
    b1 b();
}
