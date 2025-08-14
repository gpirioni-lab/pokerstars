package zd;

import com.pokerstars.mpbba.api.components.starsweb.BalanceModule;
import com.pokerstars.mpbba.impl.components.StarsWebViewContainer;
import com.pokerstars.mpsrv.PYRWebTokenType;
import org.jetbrains.annotations.NotNull;
import yf.g;

public final class m extends StarsWebViewContainer {
    /* access modifiers changed from: protected */
    public boolean allowRecycling() {
        return false;
    }

    @NotNull
    public PYRWebTokenType getTokenType() {
        return PYRWebTokenType.PYRT_RationalWebServices;
    }

    /* access modifiers changed from: protected */
    public boolean hasSupportForAuthAndNonAuthMode() {
        return true;
    }

    /* access modifiers changed from: protected */
    public void initStarsWebModules() {
        super.initStarsWebModules();
        addStarsWebModule(new g());
        addStarsWebModule(new BalanceModule());
    }
}
