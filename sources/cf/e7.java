package cf;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.views.MfInfoLabelView;
import com.pokerstars.casinog.views.MfQuickLimitAmountsView;
import com.pokerstars.mf.j4;
import com.pokerstars.mf.x1;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpsrv.LimitInfo;
import com.pokerstars.mpsrv.PYRLimitType;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.t;
import le.l0;
import org.jetbrains.annotations.NotNull;
import sd.c;
import we.f0;
import we.i2;
import wf.g0;
import wf.m;

public final class e7 extends t6 {

    static final class a extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ e7 f29560l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(e7 e7Var) {
            super(0);
            this.f29560l = e7Var;
        }

        public final void invoke() {
            i2.l(this.f29560l.itemView);
            f0.k(f0.f28664a, z2.r("TXTMOB_ItXs_the_time_you_spend_a_the__ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), false, z2.r("TXTWCL_Weekly_Poker_Time_Limit", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), false, true, "@info-dialog-style", this.f29560l.A(), (Navigator.DialogPriority) null, 138, (Object) null);
        }
    }

    static final class b extends t implements Function1<x1, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ e7 f29561l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(e7 e7Var) {
            super(1);
            this.f29561l = e7Var;
        }

        public final void a(@NotNull x1 x1Var) {
            this.f29561l.g0(x1Var.b());
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((x1) obj);
            return Unit.f39065a;
        }
    }

    public e7(@NotNull View view, String str, @NotNull Fragment fragment) {
        super(view, str, fragment);
    }

    @NotNull
    public List<PYRLimitType> G() {
        return q.e(PYRLimitType.PYRLT_PokerTimeLimit);
    }

    /* access modifiers changed from: protected */
    @NotNull
    public String V(LimitInfo limitInfo, BigDecimal bigDecimal) {
        String bigDecimal2 = bigDecimal != null ? bigDecimal.toString() : null;
        return bigDecimal2 == null ? "" : bigDecimal2;
    }

    public LimitInfo Y() {
        Map<PYRLimitType, LimitInfo> g10 = g0.f40636a.g();
        if (g10 != null) {
            return g10.get(PYRLimitType.PYRLT_PokerTimeLimit);
        }
        return null;
    }

    @NotNull
    public String Z() {
        return z2.r("TXTMOB_Hours", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
    }

    @NotNull
    public m a0() {
        return m.TimeLimit;
    }

    public void f0(BigDecimal bigDecimal) {
        l0 w10 = w();
        if (w10 != null) {
            w10.d1(bigDecimal);
        }
    }

    public void m(@NotNull JsonObject jsonObject, int i10) {
        super.m(jsonObject, i10);
        MfInfoLabelView X = X();
        if (X != null) {
            X.setVisibility(0);
            X.b(z2.r("TXTWCL_Weekly_Poker_Time_Limit", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), new a(this));
        }
        MfQuickLimitAmountsView b02 = b0();
        if (b02 != null) {
            b02.setVisibility(0);
            b02.c(z2.r("TXTMOB_Preset_Time_Amounts", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), j4.f31247a.y(), new b(this));
        }
        LimitInfo Y = Y();
        if (Y != null) {
            long amount = Y.getAmount();
            if (amount > 0) {
                l0 w10 = w();
                if (w10 != null) {
                    w10.d1(g0.f40636a.f(amount));
                }
                e0(z2.r("TXTMOB_You_cannot_change_your_Weekly__ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
                MfQuickLimitAmountsView b03 = b0();
                if (b03 != null) {
                    b03.setVisibility(8);
                }
            }
        }
    }

    @NotNull
    public String q() {
        return "sn.r2d.poker-time-limit";
    }

    public void s(boolean z10) {
        BigDecimal T;
        super.s(z10);
        if (z10) {
            sd.a.h(q());
            c.f28159a.C(q());
            l0 w10 = w();
            if (w10 != null && (T = w10.T()) != null) {
                h0(T);
            }
        }
    }
}
