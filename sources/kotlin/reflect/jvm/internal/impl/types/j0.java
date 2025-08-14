package kotlin.reflect.jvm.internal.impl.types;

import bn.i;
import bn.n;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;
import kotlin.reflect.jvm.internal.impl.types.checker.g;
import org.jetbrains.annotations.NotNull;

public final class j0 extends w1 {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final n f43093b;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final Function0<g0> f43094c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final i<g0> f43095d;

    static final class a extends t implements Function0<g0> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ g f43096l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ j0 f43097m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(g gVar, j0 j0Var) {
            super(0);
            this.f43096l = gVar;
            this.f43097m = j0Var;
        }

        @NotNull
        public final g0 invoke() {
            return this.f43096l.h((dn.i) this.f43097m.f43094c.invoke());
        }
    }

    public j0(@NotNull n nVar, @NotNull Function0<? extends g0> function0) {
        this.f43093b = nVar;
        this.f43094c = function0;
        this.f43095d = nVar.c(function0);
    }

    /* access modifiers changed from: protected */
    @NotNull
    public g0 O0() {
        return (g0) this.f43095d.invoke();
    }

    public boolean P0() {
        return this.f43095d.p();
    }

    @NotNull
    /* renamed from: R0 */
    public j0 M0(@NotNull g gVar) {
        return new j0(this.f43093b, new a(gVar, this));
    }
}
