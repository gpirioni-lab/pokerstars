package ul;

import em.m;
import kotlin.jvm.internal.DefaultConstructorMarker;
import nm.b;
import nm.f;
import org.jetbrains.annotations.NotNull;

public final class q extends f implements m {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final Enum<?> f46625c;

    public q(f fVar, @NotNull Enum<?> enumR) {
        super(fVar, (DefaultConstructorMarker) null);
        this.f46625c = enumR;
    }

    public b c() {
        Class<?> cls = this.f46625c.getClass();
        if (!cls.isEnum()) {
            cls = cls.getEnclosingClass();
        }
        return d.a(cls);
    }

    public f d() {
        return f.m(this.f46625c.name());
    }
}
