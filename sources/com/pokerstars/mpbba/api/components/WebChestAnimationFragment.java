package com.pokerstars.mpbba.api.components;

import com.pokerstars.mpbba.impl.components.WebChestAnimationFragmentImpl;

public class WebChestAnimationFragment extends WebChestAnimationFragmentImpl {
    public WebChestAnimationFragment init() {
        return init((String) null);
    }

    public WebChestAnimationFragment init(String str) {
        initImpl(str);
        return this;
    }
}
