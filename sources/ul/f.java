package ul;

import em.b;
import java.lang.annotation.Annotation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public abstract class f implements b {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final a f46604b = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final nm.f f46605a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final f a(@NotNull Object obj, nm.f fVar) {
            if (d.g(obj.getClass())) {
                return new q(fVar, (Enum) obj);
            }
            if (obj instanceof Annotation) {
                return new g(fVar, (Annotation) obj);
            }
            if (obj instanceof Object[]) {
                return new j(fVar, (Object[]) obj);
            }
            if (obj instanceof Class) {
                return new m(fVar, (Class) obj);
            }
            return new s(fVar, obj);
        }
    }

    private f(nm.f fVar) {
        this.f46605a = fVar;
    }

    public /* synthetic */ f(nm.f fVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(fVar);
    }

    public nm.f getName() {
        return this.f46605a;
    }
}
