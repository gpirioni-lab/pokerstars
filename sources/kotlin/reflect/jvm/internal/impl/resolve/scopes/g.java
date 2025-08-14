package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import bn.f;
import bn.i;
import bn.n;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;

public final class g extends a {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final i<h> f42908b;

    static final class a extends t implements Function0<h> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ Function0<h> f42909l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(Function0<? extends h> function0) {
            super(0);
            this.f42909l = function0;
        }

        @NotNull
        /* renamed from: b */
        public final h invoke() {
            h invoke = this.f42909l.invoke();
            if (invoke instanceof a) {
                return ((a) invoke).h();
            }
            return invoke;
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g(n nVar, Function0 function0, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? f.f41416e : nVar, function0);
    }

    public g(@NotNull Function0<? extends h> function0) {
        this((n) null, function0, 1, (DefaultConstructorMarker) null);
    }

    /* access modifiers changed from: protected */
    @NotNull
    public h i() {
        return (h) this.f42908b.invoke();
    }

    public g(@NotNull n nVar, @NotNull Function0<? extends h> function0) {
        this.f42908b = nVar.c(new a(function0));
    }
}
