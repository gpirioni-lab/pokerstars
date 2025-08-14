package be;

import be.d;
import com.pokerstars.mf.g3;
import com.pokerstars.mpbba.api.Navigator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import le.g;
import le.n0;
import od.h;
import org.jetbrains.annotations.NotNull;
import wf.w;

public final class r extends d {
    @NotNull

    /* renamed from: h0  reason: collision with root package name */
    public static final a f20672h0 = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: g0  reason: collision with root package name */
    private final Function1<n0, Unit> f20673g0 = new b(this);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(@NotNull Function0<Unit> function0) {
            d.a aVar = d.f20619f0;
            d.X0(new r(), function0);
        }
    }

    static final class b extends t implements Function1<n0, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ r f20674l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(r rVar) {
            super(1);
            this.f20674l = rVar;
        }

        public final void a(@NotNull n0 n0Var) {
            w wVar = w.f40773a;
            wVar.y(n0Var);
            wVar.w((g) null);
            g3.f(this.f20674l, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((n0) obj);
            return Unit.f39065a;
        }
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: a1 */
    public h I0() {
        w wVar = w.f40773a;
        return new h(wVar.u(), wVar.k(), this.f20673g0);
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: b1 */
    public h J0() {
        w wVar = w.f40773a;
        return new h(wVar.r(), wVar.k(), this.f20673g0);
    }

    @NotNull
    public String i0() {
        return "sn.r2d.region_of_birth";
    }
}
