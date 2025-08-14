package zd;

import com.pokerstars.mpbba.impl.components.StarsWebViewContainer;
import com.pokerstars.mpsrv.PYRWebTokenType;
import org.jetbrains.annotations.NotNull;
import yf.a;

public final class c extends StarsWebViewContainer {
    @NotNull
    public PYRWebTokenType getTokenType() {
        return PYRWebTokenType.PYRT_RationalWebServices;
    }

    /* access modifiers changed from: protected */
    public String getWebTag() {
        return "home-games-web-lobby";
    }

    /* access modifiers changed from: protected */
    public void initStarsWebModules() {
        super.initStarsWebModules();
        addStarsWebModule(new a());
    }

    /* access modifiers changed from: protected */
    public boolean isScreenLoadedOnBridgeReady() {
        return true;
    }
}
