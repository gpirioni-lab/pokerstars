package jf;

import androidx.fragment.app.Fragment;
import com.pokerstars.casinog.fragments.i5;
import com.pokerstars.casinog.fragments.j9;
import com.pokerstars.mf.b2;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.y6;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.api.NavigatorScreenDescription;
import com.pokerstars.mpbba.api.components.MessageBoxFragment;
import com.pokerstars.mpsrv.Authentication;
import com.pokerstars.mpsrv.PYRLicense;
import hf.i;
import hf.u0;
import jf.a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import tf.q;
import we.g0;
import we.z0;

public final class x0 extends a {
    public x0() {
        super((a.C0674a) null, 1, (DefaultConstructorMarker) null);
    }

    private final void K() {
        z0.i(z2.f31909a.h(), (String) null, (Fragment) null, (String) null, false, (Navigator.OnCompletedListener) null, (MessageBoxFragment.AlertScreenButton) null, 126, (Object) null);
        finish();
    }

    public boolean I() {
        return false;
    }

    public void j() {
        NavigatorScreenDescription h02;
        String screenTag;
        if (!Authentication.useWebMigration()) {
            K();
        } else if (b2.k("showAppDownloadMsgOnMigration", false, false, 4, (Object) null)) {
            PYRLicense migrationTargetSiteId = Authentication.getMigrationTargetSiteId();
            if (q.f39874p0.a(migrationTargetSiteId) != null) {
                if (g0.F() && migrationTargetSiteId == PYRLicense.PYRL_DE && (h02 = i5.h0("sn.account")) != null && (screenTag = h02.getScreenTag()) != null) {
                    g3.i(screenTag, (Navigator.AnimationType) null, (Navigator.OnCompletedListener) null, 6, (Object) null);
                }
                i.j().g((Fragment) null, u0.I("sn.prompt-migrate-source-app"));
            }
        } else if (new p002if.a().b("sn.migration")) {
            i.j().g((Fragment) null, u0.J("sn.migration", y6.b.DIALOG));
        } else if (b2.k("showLegacyMigration", true, false, 4, (Object) null)) {
            g3.D(new j9().init(), Navigator.AnimationType.DEFAULT, (Navigator.OnCompletedListener) null);
        } else {
            K();
        }
    }
}
