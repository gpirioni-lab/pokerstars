package com.pokerstars.mpbba.api.components;

import com.pokerstars.mpbba.impl.components.WebMiniGameFragmentImpl;
import com.pokerstars.mpsrv.PYRMiniGameType;

public class WebMiniGameFragment extends WebMiniGameFragmentImpl {
    public WebMiniGameFragment init(String str, PYRMiniGameType pYRMiniGameType) {
        initImpl(str, pYRMiniGameType);
        return this;
    }
}
