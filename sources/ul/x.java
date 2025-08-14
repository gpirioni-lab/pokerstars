package ul;

import em.a;
import em.v;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;
import ml.i;
import org.jetbrains.annotations.NotNull;
import um.e;

public final class x extends z implements v {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Class<?> f46630b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final Collection<a> f46631c = r.j();

    /* renamed from: d  reason: collision with root package name */
    private final boolean f46632d;

    public x(@NotNull Class<?> cls) {
        this.f46630b = cls;
    }

    public boolean C() {
        return this.f46632d;
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: P */
    public Class<?> O() {
        return this.f46630b;
    }

    @NotNull
    public Collection<a> getAnnotations() {
        return this.f46631c;
    }

    public i getType() {
        if (Intrinsics.a(O(), Void.TYPE)) {
            return null;
        }
        return e.get(O().getName()).getPrimitiveType();
    }
}
