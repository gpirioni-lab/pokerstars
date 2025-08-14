package cf;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.google.android.material.textfield.TextInputEditText;
import com.google.gson.JsonObject;
import com.pokerstars.mf.z2;
import com.pokerstars.mpsrv.LimitInfo;
import com.pokerstars.mpsrv.PYRLimitType;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import le.l0;
import org.jetbrains.annotations.NotNull;
import wf.g0;
import wf.m;

public final class x7 extends t6 {
    public x7(@NotNull View view, String str, @NotNull Fragment fragment) {
        super(view, str, fragment);
    }

    @NotNull
    public List<PYRLimitType> G() {
        return q.e(PYRLimitType.PYRLT_SportAccumulatedLimit);
    }

    public LimitInfo Y() {
        Map<PYRLimitType, LimitInfo> g10 = g0.f40636a.g();
        if (g10 != null) {
            return g10.get(PYRLimitType.PYRLT_SportAccumulatedLimit);
        }
        return null;
    }

    @NotNull
    public String Z() {
        return z2.r("TXTWCL_7_Day_Sports_Buy_In_Limit", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
    }

    @NotNull
    public m a0() {
        return m.SportsBettingLimit;
    }

    public void f0(BigDecimal bigDecimal) {
        l0 w10 = w();
        if (w10 != null) {
            w10.i1(bigDecimal);
        }
    }

    public void m(@NotNull JsonObject jsonObject, int i10) {
        super.m(jsonObject, i10);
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
                    w10.i1(g0.f40636a.e(amount));
                }
                e0(z2.r("TXTMOB_You_cannot_change_your_7_Day_S_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            }
        }
    }

    public void s(boolean z10) {
        l0 w10;
        BigDecimal a02;
        super.s(z10);
        if (z10 && (w10 = w()) != null && (a02 = w10.a0()) != null) {
            h0(a02);
        }
    }
}
