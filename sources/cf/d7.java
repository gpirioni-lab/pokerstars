package cf;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.google.android.material.textfield.TextInputEditText;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.views.MfInfoLabelView;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpsrv.LimitInfo;
import com.pokerstars.mpsrv.PYRLimitType;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;
import le.l0;
import org.jetbrains.annotations.NotNull;
import we.f0;
import we.i2;
import wf.g0;
import wf.m;

public final class d7 extends t6 {

    static final class a extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ d7 f29547l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(d7 d7Var) {
            super(0);
            this.f29547l = d7Var;
        }

        public final void invoke() {
            i2.l(this.f29547l.itemView);
            f0 f0Var = f0.f28664a;
            String r10 = z2.r("TXTWCL_Accumulated_Limit", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
            f0.k(f0Var, z2.r("TXTMOB_Once_you_have_exceeded_your_po_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null) + 10 + 10 + z2.r("TXTMOB_Once_you_have_exceeded_your_sp_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null) + 10, false, r10, false, true, "@info-dialog-style", this.f29547l.A(), (Navigator.DialogPriority) null, 138, (Object) null);
        }
    }

    public d7(@NotNull View view, String str, @NotNull Fragment fragment) {
        super(view, str, fragment);
    }

    @NotNull
    public List<PYRLimitType> G() {
        return q.e(PYRLimitType.PYRLT_PokerAccumulatedBuyIn);
    }

    public LimitInfo Y() {
        Map<PYRLimitType, LimitInfo> g10 = g0.f40636a.g();
        if (g10 != null) {
            return g10.get(PYRLimitType.PYRLT_PokerAccumulatedBuyIn);
        }
        return null;
    }

    @NotNull
    public String Z() {
        return z2.r("TXTWCL_7_Day_Poker_Buy_In_Limit", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
    }

    @NotNull
    public m a0() {
        return m.PokerBuyInLimit;
    }

    public void f0(BigDecimal bigDecimal) {
        l0 w10 = w();
        if (w10 != null) {
            w10.c1(bigDecimal);
        }
    }

    public void m(@NotNull JsonObject jsonObject, int i10) {
        super.m(jsonObject, i10);
        MfInfoLabelView X = X();
        if (X != null) {
            X.setVisibility(0);
            X.b(z2.r("TXTWCL_Accumulated_Limit", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), new a(this));
        }
        TextInputEditText W = W();
        if (W != null) {
            W.setInputType(12290);
        }
        LimitInfo Y = Y();
        if (Y != null) {
            long amount = Y.getAmount();
            if (amount > 0) {
                l0 w10 = w();
                if (w10 != null) {
                    w10.c1(g0.f40636a.e(amount));
                }
                e0(z2.r("TXTMOB_You_cannot_change_your_7_Day_P_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            }
        }
    }

    public void s(boolean z10) {
        l0 w10;
        BigDecimal S;
        super.s(z10);
        if (z10 && (w10 = w()) != null && (S = w10.S()) != null) {
            h0(S);
        }
    }
}
