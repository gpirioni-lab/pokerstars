package he;

import com.pokerstars.mf.i4;
import com.pokerstars.mf.z2;
import com.pokerstars.mf.z7;
import com.pokerstars.mpbba.api.FragmentDelegate;
import com.pokerstars.mpbba.api.components.StarsWebFragment;
import com.pokerstars.mpbba.impl.components.BaseWebViewContainer;
import org.jetbrains.annotations.NotNull;
import zd.b;

public final class a extends StarsWebFragment implements FragmentDelegate, i4, z7 {
    /* access modifiers changed from: protected */
    @NotNull
    public String getTitle() {
        return z2.r("TXTCLI_Help_Center", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
    }

    @NotNull
    public BaseWebViewContainer getWebViewContainer() {
        return initStarsWebContainer(new b());
    }

    @NotNull
    public String i0() {
        return "sn.help-center";
    }

    @NotNull
    public final a y0(String str) {
        if (str == null) {
            str = "sw-help";
        }
        initWebTag(str, "sn.help-center", true);
        return this;
    }
}
