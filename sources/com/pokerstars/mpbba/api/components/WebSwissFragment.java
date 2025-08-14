package com.pokerstars.mpbba.api.components;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.pokerstars.mpbba.api.NavigationBarDelegate;
import com.pokerstars.mpbba.api.utils.BundleCompat;
import com.pokerstars.mpbba.impl.components.BaseWebScreen;
import com.pokerstars.mpbba.impl.components.BaseWebViewContainer;
import com.pokerstars.mpbba.impl.components.SwissStarsWebContainer;
import com.pokerstars.mpsrv.PYRSwissURLType;

public class WebSwissFragment extends BaseWebScreen {
    private static final String SWISS_URL_TYPE = "SWISS_URL_TYPE";

    @Nullable
    public NavigationBarDelegate getNavigationBarDelegate() {
        return NavigationBarDelegate.BASIC_NAVIGATION_BA_BAR_DELEGATE;
    }

    @NonNull
    public String getScreenName() {
        return SwissStarsWebContainer.getScreenName(getSwissUrlType());
    }

    @NonNull
    public PYRSwissURLType getSwissUrlType() {
        return (PYRSwissURLType) BundleCompat.getSerializable(getArguments(), SWISS_URL_TYPE, PYRSwissURLType.class, PYRSwissURLType.PYRSUT_None);
    }

    @NonNull
    public BaseWebViewContainer getWebViewContainer() {
        return new SwissStarsWebContainer(getSwissUrlType());
    }

    public WebSwissFragment init(@NonNull PYRSwissURLType pYRSwissURLType) {
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        arguments.putSerializable(SWISS_URL_TYPE, pYRSwissURLType);
        setArguments(arguments);
        return this;
    }
}
