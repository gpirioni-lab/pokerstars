package zd;

import com.pokerstars.mpbba.impl.components.StarsWebViewContainer;
import com.pokerstars.mpsrv.PYRWebTokenType;
import org.jetbrains.annotations.NotNull;

public final class b extends StarsWebViewContainer {
    @NotNull
    public PYRWebTokenType getTokenType() {
        return PYRWebTokenType.PYRT_RationalWebServices;
    }

    /* access modifiers changed from: protected */
    public boolean hasSupportForAuthAndNonAuthMode() {
        return true;
    }
}
