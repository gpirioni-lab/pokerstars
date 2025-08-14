package ag;

import androidx.fragment.app.Fragment;
import com.pokerstars.casinog.fragments.i5;
import com.pokerstars.mf.g3;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mppoker.Error;
import com.pokerstars.mppoker.PKRBuyInRegErrorCode;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public final class c {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f29162a = new a((DefaultConstructorMarker) null);

    public static final class a {

        /* renamed from: ag.c$a$a  reason: collision with other inner class name */
        public static final class C0462a implements Navigator.OnCompletedListener {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Error f29163a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ int f29164b;

            C0462a(Error error, int i10) {
                this.f29163a = error;
                this.f29164b = i10;
            }

            public void onCompleted(@NotNull Navigator.ActionResult actionResult) {
                sd.c.f28159a.u(this.f29163a.getErrStr());
                i5.l1(PKRBuyInRegErrorCode.swigToEnum(this.f29164b));
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final void b(Error error, Fragment fragment, int i10) {
            g3.f(fragment, Navigator.AnimationType.SYMMETRIC, new C0462a(error, i10));
        }

        public final boolean a(@NotNull Fragment fragment, Error error) {
            boolean z10;
            boolean z11;
            boolean z12;
            boolean z13;
            if (error != null) {
                short errCode = error.getErrCode();
                if (errCode == PKRBuyInRegErrorCode.PKRBIREC_GeoIpUnknown.swigValue() || errCode == PKRBuyInRegErrorCode.PKRBIREC_GeoIpUsingProxy.swigValue()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (!z10 && errCode != PKRBuyInRegErrorCode.PKRBIREC_GeoIpSoftwareBlocked.swigValue()) {
                    z11 = false;
                } else {
                    z11 = true;
                }
                if (!z11 && errCode != PKRBuyInRegErrorCode.PKRBIREC_GeoIpRejected.swigValue()) {
                    z12 = false;
                } else {
                    z12 = true;
                }
                if (!z12 && errCode != PKRBuyInRegErrorCode.PKRBIREC_GeoIpExclusionBoundary.swigValue()) {
                    z13 = false;
                } else {
                    z13 = true;
                }
                if (z13) {
                    c.f29162a.b(error, fragment, errCode);
                    return true;
                }
            }
            return false;
        }
    }
}
