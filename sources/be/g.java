package be;

import be.d;
import com.pokerstars.mf.g3;
import com.pokerstars.mpbba.api.Navigator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import le.i;
import le.n0;
import od.c;
import org.jetbrains.annotations.NotNull;
import wf.w;

public final class g extends d {
    @NotNull

    /* renamed from: h0  reason: collision with root package name */
    public static final a f20632h0 = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: g0  reason: collision with root package name */
    private final Function1<le.g, Unit> f20633g0 = new b(this);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(@NotNull Function0<Unit> function0) {
            d.a aVar = d.f20619f0;
            d.X0(new g(), function0);
        }
    }

    static final class b extends t implements Function1<le.g, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ g f20634l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(g gVar) {
            super(1);
            this.f20634l = gVar;
        }

        public final void a(@NotNull le.g gVar) {
            w.f40773a.w(gVar);
            g3.f(this.f20634l, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((le.g) obj);
            return Unit.f39065a;
        }
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: a1 */
    public c I0() {
        String str;
        String str2;
        w wVar = w.f40773a;
        i j10 = wVar.j();
        if (j10 != null) {
            str = j10.c();
        } else {
            str = null;
        }
        n0 k10 = wVar.k();
        if (k10 != null) {
            str2 = k10.a();
        } else {
            str2 = null;
        }
        return new c(w.b(wVar, str, str2, false, 4, (Object) null), wVar.i(), this.f20633g0);
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: b1 */
    public c J0() {
        w wVar = w.f40773a;
        return new c(wVar.n(), wVar.i(), this.f20633g0);
    }

    @NotNull
    public String i0() {
        return "sn.r2d.city_of_birth";
    }
}
