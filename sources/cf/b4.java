package cf;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.pokerstars.mf.MfCashierServiceDelegate;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.z;
import com.pokerstars.mpsrv.RefillPlayMoneyInfo;
import com.pokerstars.mpsrv.RefillPlayMoneyResult;
import org.jetbrains.annotations.NotNull;

public final class b4 extends v4 {
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final a f29417h = new a(this);

    public static final class a extends MfCashierServiceDelegate {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b4 f29418a;

        a(b4 b4Var) {
            this.f29418a = b4Var;
        }

        public void r(@NotNull RefillPlayMoneyInfo refillPlayMoneyInfo) {
            this.f29418a.H();
        }

        public void s(@NotNull RefillPlayMoneyResult refillPlayMoneyResult) {
            this.f29418a.H();
        }
    }

    public b4(@NotNull View view, @NotNull String str, @NotNull Fragment fragment) {
        super(view, str, fragment);
        H();
    }

    public boolean E() {
        return false;
    }

    public final void H() {
        boolean z10;
        boolean z11;
        boolean z12 = true;
        if (z.f31853c.z().getCurrentAllowed() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10 || !MfRAMService.R1().B3() || (!MfRAMService.R1().P3() && !MfRAMService.R1().Q3())) {
            z11 = false;
        } else {
            z11 = true;
        }
        if (!z11 || this.itemView.getVisibility() != 0) {
            z12 = false;
        }
        G(z12);
    }
}
