package com.pokerstars.mpbba.api.components;

import androidx.annotation.NonNull;
import com.pokerstars.mpbba.impl.components.WebTheDealFragmentImpl;
import com.pokerstars.mpsrv.MiniGameInfo;
import com.pokerstars.mpsrv.PYRMiniGameType;
import com.pokerstars.mpsrv.Subscription;

public class WebTheDealFragment extends WebTheDealFragmentImpl {
    @NonNull
    public String getParams() {
        return super.getParams();
    }

    public WebTheDealFragment init(String str, PYRMiniGameType pYRMiniGameType) {
        initImpl(str, pYRMiniGameType);
        return this;
    }

    public WebTheDealFragment init(@NonNull MiniGameInfo miniGameInfo) {
        init(miniGameInfo.getTag(), miniGameInfo.getMiniGameType());
        return this;
    }

    public WebTheDealFragment init() {
        MiniGameInfo theDealMiniGameDefaultInfo = Subscription.getTheDealMiniGameDefaultInfo();
        initImpl(theDealMiniGameDefaultInfo.getTag(), theDealMiniGameDefaultInfo.getMiniGameType());
        return this;
    }
}
