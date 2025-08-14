package we;

import com.pokerstars.mf.z2;
import com.pokerstars.mpsrv.Configuration;
import com.pokerstars.mpsrv.PYRModdedDeviceStatus;
import ld.f0;

public final class x1 {
    public static final void a() {
        if (Configuration.getModdedDeviceStatus() == PYRModdedDeviceStatus.PYRMD_Yes) {
            f0.N1(("<h3>" + z2.r("TXTMOB_Security_WarningX", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null) + "</h3>") + ("<p>" + z2.r("TXTMOB_We_have_detected_that_your_dev_ELL_1", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null) + "</p>"), 1);
        }
    }
}
