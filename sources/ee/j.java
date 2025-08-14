package ee;

import androidx.fragment.app.Fragment;
import com.pokerstars.mf.b2;
import com.pokerstars.mf.g3;
import com.pokerstars.mpbba.api.LoadingScreenInterface;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.api.components.MessageBoxFragment;
import com.pokerstars.mpbba.api.components.WebSignUpFragment;
import com.pokerstars.mpsrv.Error;
import jf.a;
import jf.l;
import jf.r0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import we.z0;

public final class j extends WebSignUpFragment {
    @NotNull
    public static final a I = new a((DefaultConstructorMarker) null);
    @NotNull
    private static final Runnable K = new i();

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* access modifiers changed from: private */
    public static final void z0() {
        l.K(l.f38944o.a(), (a.C0674a) null, 1, (Object) null);
    }

    @NotNull
    public Class<r0> getStateToFinishOnDismiss() {
        return r0.class;
    }

    public void onError(@NotNull Error error) {
        LoadingScreenInterface loadingScreenInterface = this.loadingScreenInterface;
        if (!(loadingScreenInterface == null || loadingScreenInterface == null)) {
            loadingScreenInterface.onError(this, error);
        }
        z0.i(error.getMessage(), (String) null, (Fragment) null, (String) null, false, (Navigator.OnCompletedListener) null, (MessageBoxFragment.AlertScreenButton) null, 126, (Object) null);
        close();
    }

    public void onPerformLogin(String str, String str2) {
        if (b2.h("ch_create_account_login_flow")) {
            super.onPerformLogin(str, str2);
            return;
        }
        close();
        g3.Q(K, (Navigator.OnCompletedListener) null, 2, (Object) null);
    }
}
