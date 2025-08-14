package com.pokerstars.mpbba.api.components;

import com.pokerstars.mpbba.api.components.WebComponentsEnums;

public class WebRestorePasswordFragment extends WebRamFragment {
    public WebRestorePasswordFragment init() {
        initImpl(WebComponentsEnums.WebRamMode.FORGOT_PASSWORD);
        return this;
    }
}
