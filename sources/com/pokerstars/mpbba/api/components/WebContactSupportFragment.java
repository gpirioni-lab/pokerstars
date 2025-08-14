package com.pokerstars.mpbba.api.components;

import androidx.annotation.Nullable;
import com.pokerstars.mpbba.impl.components.WebContactSupportFragmentImpl;

public class WebContactSupportFragment extends WebContactSupportFragmentImpl {
    public WebContactSupportFragment init(@Nullable String str) {
        initImpl(str, false);
        return this;
    }

    public WebContactSupportFragment init(@Nullable String str, boolean z10) {
        initImpl(str, z10);
        return this;
    }
}
