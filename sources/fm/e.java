package fm;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public final class e {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public static final a f41522e = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public static final e f41523f = new e((h) null, (f) null, false, false, 8, (DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final h f41524a;

    /* renamed from: b  reason: collision with root package name */
    private final f f41525b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f41526c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f41527d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final e a() {
            return e.f41523f;
        }
    }

    public e(h hVar, f fVar, boolean z10, boolean z11) {
        this.f41524a = hVar;
        this.f41525b = fVar;
        this.f41526c = z10;
        this.f41527d = z11;
    }

    public final boolean b() {
        return this.f41526c;
    }

    public final f c() {
        return this.f41525b;
    }

    public final h d() {
        return this.f41524a;
    }

    public final boolean e() {
        return this.f41527d;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(h hVar, f fVar, boolean z10, boolean z11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(hVar, fVar, z10, (i10 & 8) != 0 ? false : z11);
    }
}
