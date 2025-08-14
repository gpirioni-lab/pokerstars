package ee;

import androidx.fragment.app.Fragment;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mpbba.api.LoadingScreenInterface;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.api.components.MessageBoxFragment;
import com.pokerstars.mpbba.api.components.WebLoginFragment;
import com.pokerstars.mpsrv.Error;
import jf.l;
import jf.x;
import org.jetbrains.annotations.NotNull;
import we.z0;

public final class h extends WebLoginFragment {
    public h() {
        super.init();
        MfRAMService.R1().N2();
    }

    private final void y0() {
        b bVar;
        Fragment parentFragment = getParentFragment();
        if (parentFragment instanceof b) {
            bVar = (b) parentFragment;
        } else {
            bVar = null;
        }
        if (bVar != null) {
            bVar.M0();
        }
    }

    public void onDestroy() {
        if (!MfRAMService.R1().B3()) {
            l.f38944o.a().g0(x.class);
        }
        super.onDestroy();
    }

    public void onError(@NotNull Error error) {
        LoadingScreenInterface loadingScreenInterface = this.loadingScreenInterface;
        if (!(loadingScreenInterface == null || loadingScreenInterface == null)) {
            loadingScreenInterface.onError(this, error);
        }
        z0.i(error.getMessage(), (String) null, (Fragment) null, (String) null, false, (Navigator.OnCompletedListener) null, (MessageBoxFragment.AlertScreenButton) null, 126, (Object) null);
        y0();
    }
}
