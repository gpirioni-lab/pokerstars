package mm;

import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public final class e extends km.a {
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public static final a f43997h = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public static final e f43998i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    public static final e f43999j;
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    public static final e f44000k = new e(new int[0]);

    /* renamed from: g  reason: collision with root package name */
    private final boolean f44001g;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        e eVar = new e(1, 8, 0);
        f43998i = eVar;
        f43999j = eVar.m();
    }

    public e(@NotNull int[] iArr, boolean z10) {
        super(Arrays.copyOf(iArr, iArr.length));
        this.f44001g = z10;
    }

    private final boolean i(e eVar) {
        if ((a() == 1 && b() == 0) || a() == 0) {
            return false;
        }
        return !l(eVar);
    }

    private final boolean l(e eVar) {
        if (a() <= eVar.a() && (a() < eVar.a() || b() <= eVar.b())) {
            return false;
        }
        return true;
    }

    public final boolean h(@NotNull e eVar) {
        if (a() == 2 && b() == 0) {
            e eVar2 = f43998i;
            if (eVar2.a() == 1 && eVar2.b() == 8) {
                return true;
            }
        }
        return i(eVar.k(this.f44001g));
    }

    public final boolean j() {
        return this.f44001g;
    }

    @NotNull
    public final e k(boolean z10) {
        e eVar;
        if (z10) {
            eVar = f43998i;
        } else {
            eVar = f43999j;
        }
        if (eVar.l(this)) {
            return eVar;
        }
        return this;
    }

    @NotNull
    public final e m() {
        if (a() == 1 && b() == 9) {
            return new e(2, 0, 0);
        }
        return new e(a(), b() + 1, 0);
    }

    public e(@NotNull int... iArr) {
        this(iArr, false);
    }
}
