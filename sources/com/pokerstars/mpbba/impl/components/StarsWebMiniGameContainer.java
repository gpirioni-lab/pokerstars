package com.pokerstars.mpbba.impl.components;

import androidx.annotation.NonNull;
import com.pokerstars.mpbba.api.components.starsweb.MiniGamesModule;
import com.pokerstars.mpsrv.PYRWebTokenType;
import java.util.List;

public class StarsWebMiniGameContainer extends StarsWebViewContainer {
    protected StarsWebMiniGameContainer(@NonNull String str) {
        setWebTag(str);
    }

    public static StarsWebMiniGameContainer getStarsWebMiniGameContainer(@NonNull String str) {
        return new StarsWebMiniGameContainer(str);
    }

    public PYRWebTokenType getTokenType() {
        return PYRWebTokenType.PYRT_RationalWebServices;
    }

    public boolean handleExecuteMessage(@NonNull List<String> list, @NonNull String str) {
        if (!WebComponentsConstants.GAME_READY.equals(str)) {
            return super.handleExecuteMessage(list, str);
        }
        handleLoadingOff();
        return true;
    }

    /* access modifiers changed from: protected */
    public void initStarsWebModules() {
        super.initStarsWebModules();
        addStarsWebModule(new MiniGamesModule());
    }

    /* access modifiers changed from: protected */
    public boolean isScreenLoadedOnBridgeReady() {
        return false;
    }
}
