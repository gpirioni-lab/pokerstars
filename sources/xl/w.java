package xl;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sk.k;

public final class w {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final a f46868d = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public static final w f46869e = new w(g0.STRICT, (k) null, (g0) null, 6, (DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final g0 f46870a;

    /* renamed from: b  reason: collision with root package name */
    private final k f46871b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final g0 f46872c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final w a() {
            return w.f46869e;
        }
    }

    public w(@NotNull g0 g0Var, k kVar, @NotNull g0 g0Var2) {
        this.f46870a = g0Var;
        this.f46871b = kVar;
        this.f46872c = g0Var2;
    }

    @NotNull
    public final g0 b() {
        return this.f46872c;
    }

    @NotNull
    public final g0 c() {
        return this.f46870a;
    }

    public final k d() {
        return this.f46871b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return this.f46870a == wVar.f46870a && Intrinsics.a(this.f46871b, wVar.f46871b) && this.f46872c == wVar.f46872c;
    }

    public int hashCode() {
        int hashCode = this.f46870a.hashCode() * 31;
        k kVar = this.f46871b;
        return ((hashCode + (kVar == null ? 0 : kVar.hashCode())) * 31) + this.f46872c.hashCode();
    }

    @NotNull
    public String toString() {
        return "JavaNullabilityAnnotationsStatus(reportLevelBefore=" + this.f46870a + ", sinceVersion=" + this.f46871b + ", reportLevelAfter=" + this.f46872c + ')';
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w(g0 g0Var, k kVar, g0 g0Var2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(g0Var, (i10 & 2) != 0 ? new k(1, 0) : kVar, (i10 & 4) != 0 ? g0Var : g0Var2);
    }
}
