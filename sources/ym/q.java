package ym;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import pl.b;
import pl.e;

public interface q {

    /* renamed from: a  reason: collision with root package name */
    public static final q f47029a = new a();

    static class a implements q {
        a() {
        }

        private static /* synthetic */ void c(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "descriptor";
            } else {
                objArr[0] = "unresolvedSuperClasses";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/serialization/deserialization/ErrorReporter$1";
            if (i10 != 2) {
                objArr[2] = "reportIncompleteHierarchy";
            } else {
                objArr[2] = "reportCannotInferVisibility";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        public void a(@NotNull b bVar) {
            if (bVar == null) {
                c(2);
            }
        }

        public void b(@NotNull e eVar, @NotNull List<String> list) {
            if (eVar == null) {
                c(0);
            }
            if (list == null) {
                c(1);
            }
        }
    }

    void a(@NotNull b bVar);

    void b(@NotNull e eVar, @NotNull List<String> list);
}
