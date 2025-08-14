package ul;

import em.a;
import em.c;
import java.lang.annotation.Annotation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import nm.f;
import org.jetbrains.annotations.NotNull;

public final class g extends f implements c {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final Annotation f46606c;

    public g(f fVar, @NotNull Annotation annotation) {
        super(fVar, (DefaultConstructorMarker) null);
        this.f46606c = annotation;
    }

    @NotNull
    public a a() {
        return new e(this.f46606c);
    }
}
