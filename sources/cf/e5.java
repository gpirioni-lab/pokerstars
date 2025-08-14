package cf;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.views.MfQuickLimitAmountsView;
import com.pokerstars.mf.j4;
import com.pokerstars.mf.x1;
import com.pokerstars.mf.z2;
import com.pokerstars.mpsrv.LimitInfo;
import com.pokerstars.mpsrv.PYRLimitType;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.t;
import le.l0;
import org.jetbrains.annotations.NotNull;
import sd.c;
import wf.g0;
import wf.m;

public final class e5 extends t6 {

    static final class a extends t implements Function1<x1, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ e5 f29558l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(e5 e5Var) {
            super(1);
            this.f29558l = e5Var;
        }

        public final void a(@NotNull x1 x1Var) {
            this.f29558l.g0(x1Var.b());
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((x1) obj);
            return Unit.f39065a;
        }
    }

    public e5(@NotNull View view, String str, @NotNull Fragment fragment) {
        super(view, str, fragment);
    }

    @NotNull
    public List<PYRLimitType> G() {
        return q.e(PYRLimitType.PYRLT_AutoWithdrawalLimit);
    }

    public LimitInfo Y() {
        Map<PYRLimitType, LimitInfo> g10 = g0.f40636a.g();
        if (g10 != null) {
            return g10.get(PYRLimitType.PYRLT_AutoWithdrawalLimit);
        }
        return null;
    }

    @NotNull
    public String Z() {
        return z2.r("TXTCLI_Automatic_withdrawal_limit", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
    }

    @NotNull
    public m a0() {
        return m.AutomaticWithdrawalLimit;
    }

    public void f0(BigDecimal bigDecimal) {
        l0 w10 = w();
        if (w10 != null) {
            w10.m0(bigDecimal);
        }
    }

    public void m(@NotNull JsonObject jsonObject, int i10) {
        super.m(jsonObject, i10);
        MfQuickLimitAmountsView b02 = b0();
        if (b02 != null) {
            b02.setVisibility(0);
            b02.c(z2.r("TXTMOB_Quick_Amounts", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), j4.f31247a.l(), new a(this));
        }
        LimitInfo Y = Y();
        if (Y != null) {
            long amount = Y.getAmount();
            if (amount > 0) {
                l0 w10 = w();
                if (w10 != null) {
                    w10.m0(g0.f40636a.e(amount));
                }
                e0(z2.r("TXTMOB_You_cannot_change_your_Automat_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
                MfQuickLimitAmountsView b03 = b0();
                if (b03 != null) {
                    b03.setVisibility(8);
                }
            }
        }
    }

    @NotNull
    public String q() {
        return "sn.r2d.automatic-withdrawal-limit";
    }

    public void s(boolean z10) {
        BigDecimal e10;
        super.s(z10);
        if (z10) {
            sd.a.h(q());
            c.f28159a.C(q());
            l0 w10 = w();
            if (w10 != null && (e10 = w10.e()) != null) {
                h0(e10);
            }
        }
    }
}
