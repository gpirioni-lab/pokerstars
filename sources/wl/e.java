package wl;

import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public final class e implements Serializable {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final a f46691c = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final e f46692d = new e(-1, -1);

    /* renamed from: a  reason: collision with root package name */
    private final int f46693a;

    /* renamed from: b  reason: collision with root package name */
    private final int f46694b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final e a() {
            return e.f46692d;
        }
    }

    public e(int i10, int i11) {
        this.f46693a = i10;
        this.f46694b = i11;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f46693a == eVar.f46693a && this.f46694b == eVar.f46694b;
    }

    public int hashCode() {
        return (this.f46693a * 31) + this.f46694b;
    }

    @NotNull
    public String toString() {
        return "Position(line=" + this.f46693a + ", column=" + this.f46694b + ')';
    }
}
