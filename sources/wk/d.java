package wk;

import java.io.Serializable;
import java.lang.Enum;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public final class d<E extends Enum<E>> implements Serializable {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final a f40792b = new a((DefaultConstructorMarker) null);
    private static final long serialVersionUID = 0;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Class<E> f40793a;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public d(@NotNull E[] eArr) {
        this.f40793a = eArr.getClass().getComponentType();
    }

    private final Object readResolve() {
        return b.a((Enum[]) this.f40793a.getEnumConstants());
    }
}
