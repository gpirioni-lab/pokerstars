package kotlin.random;

import java.util.Random;
import org.jetbrains.annotations.NotNull;

public final class b extends a {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final a f39166c = new a();

    public static final class a extends ThreadLocal<Random> {
        a() {
        }

        /* access modifiers changed from: protected */
        @NotNull
        /* renamed from: a */
        public Random initialValue() {
            return new Random();
        }
    }

    @NotNull
    public Random h() {
        return (Random) this.f39166c.get();
    }
}
