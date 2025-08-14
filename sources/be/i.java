package be;

import be.d;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.g3;
import com.pokerstars.mpbba.api.Navigator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import le.g;
import le.n0;
import org.jetbrains.annotations.NotNull;
import wf.w;

public final class i extends d {
    @NotNull

    /* renamed from: h0  reason: collision with root package name */
    public static final a f20638h0 = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: g0  reason: collision with root package name */
    private final Function1<le.i, Unit> f20639g0 = new b(this);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(@NotNull Function0<Unit> function0) {
            d.a aVar = d.f20619f0;
            d.X0(new i(), function0);
        }
    }

    static final class b extends t implements Function1<le.i, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ i f20640l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(i iVar) {
            super(1);
            this.f20640l = iVar;
        }

        public final void a(@NotNull le.i iVar) {
            n0 n0Var;
            w wVar = w.f40773a;
            wVar.x(iVar);
            List<n0> u10 = wVar.u();
            if (u10.size() == 1) {
                n0Var = (n0) z.h0(u10);
            } else {
                n0Var = null;
            }
            wVar.y(n0Var);
            wVar.w((g) null);
            g3.f(this.f20640l, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((le.i) obj);
            return Unit.f39065a;
        }
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: a1 */
    public od.d I0() {
        return new od.d(w.d(w.f40773a, (String) null, 1, (Object) null), MfRAMService.R1().q2(), this.f20639g0);
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: b1 */
    public od.d J0() {
        w wVar = w.f40773a;
        le.i j10 = wVar.j();
        if (j10 == null) {
            j10 = MfRAMService.R1().q2();
        }
        return new od.d(w.p(wVar, j10, (String) null, 2, (Object) null), j10, this.f20639g0);
    }

    @NotNull
    public String i0() {
        return "sn.r2d.country_of_birth";
    }
}
