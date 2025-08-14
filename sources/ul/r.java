package ul;

import em.n;
import java.lang.reflect.Field;
import org.jetbrains.annotations.NotNull;

public final class r extends t implements n {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Field f46626a;

    public r(@NotNull Field field) {
        this.f46626a = field;
    }

    public boolean H() {
        return P().isEnumConstant();
    }

    public boolean M() {
        return false;
    }

    @NotNull
    /* renamed from: R */
    public Field P() {
        return this.f46626a;
    }

    @NotNull
    /* renamed from: S */
    public z getType() {
        return z.f46634a.a(P().getGenericType());
    }
}
