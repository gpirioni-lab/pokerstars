package rm;

import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.error.h;
import kotlin.reflect.jvm.internal.impl.types.error.j;
import org.jetbrains.annotations.NotNull;
import pl.h0;

public abstract class k extends g<Unit> {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final a f46361b = new a((DefaultConstructorMarker) null);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final k a(@NotNull String str) {
            return new b(str);
        }
    }

    public static final class b extends k {
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        private final String f46362c;

        public b(@NotNull String str) {
            this.f46362c = str;
        }

        @NotNull
        /* renamed from: d */
        public h a(@NotNull h0 h0Var) {
            return kotlin.reflect.jvm.internal.impl.types.error.k.d(j.ERROR_CONSTANT_VALUE, this.f46362c);
        }

        @NotNull
        public String toString() {
            return this.f46362c;
        }
    }

    public k() {
        super(Unit.f39065a);
    }

    @NotNull
    /* renamed from: c */
    public Unit b() {
        throw new UnsupportedOperationException();
    }
}
