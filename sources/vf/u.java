package vf;

import com.pokerstars.mppoker.GameManager;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public final class u {
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public static final a f40516f = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final long f40517a;

    /* renamed from: b  reason: collision with root package name */
    private final int f40518b;

    /* renamed from: c  reason: collision with root package name */
    private final long f40519c;

    /* renamed from: d  reason: collision with root package name */
    private GameManager.Message f40520d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f40521e;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public u(long j10, int i10, long j11, GameManager.Message message) {
        this.f40517a = j10;
        this.f40518b = i10;
        this.f40519c = j11;
        this.f40520d = message;
    }

    public final long a() {
        return this.f40519c;
    }

    public final int b() {
        return this.f40518b;
    }

    public final boolean c() {
        return this.f40521e;
    }

    public final long d() {
        return this.f40517a;
    }

    public final GameManager.Message e() {
        return this.f40520d;
    }

    public final void f(boolean z10) {
        this.f40521e = z10;
    }

    public final void g(GameManager.Message message) {
        this.f40520d = message;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u(long j10, int i10, long j11, GameManager.Message message, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, i10, j11, (i11 & 8) != 0 ? null : message);
    }
}
