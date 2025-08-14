package com.pokerstars.mpbba.impl.components;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.s;
import com.pokerstars.mpbba.api.NavigationBarDelegate;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mpbba.mpbbaConstants;
import com.pokerstars.mpsrv.Authentication;
import com.pokerstars.mpsrv.Configuration;
import com.pokerstars.mpsrv.PYRLicense;
import com.pokerstars.mpsrv.PYRSwissURLType;
import com.pokerstars.mpsrv.Translation;

public abstract class WebContactSupportFragmentImpl extends BaseWebScreen {
    private static final String PARAMS = "ContactSupportScreenParams";
    private final NavigationBarDelegate navigationBarDelegate = new NavigationBarDelegate.BasicNavigationBarDelegate() {
        @Nullable
        public String getTitleText() {
            return Translation.translate("TXTCLI_Contact_Support");
        }
    };
    private boolean resumeLogoutOnClose;

    @NonNull
    public NavigationBarDelegate getNavigationBarDelegate() {
        return this.navigationBarDelegate;
    }

    @NonNull
    public String getScreenName() {
        return mpbbaConstants.PYRScreenId_ContactSupport;
    }

    @Nullable
    public String getStyleName() {
        return StyleConstants.StyleNames.PLATFORM_SCREEN_BIG_DIALOG_NO_NAVIGATION_BAR_STYLE;
    }

    @NonNull
    public BaseWebViewContainer getWebViewContainer() {
        String str;
        if (Configuration.getSiteId() == PYRLicense.PYRL_CH) {
            return SwissStarsWebContainer.getSwissStarsWebContainer(PYRSwissURLType.PYRSUT_SupportChat);
        }
        if (getArguments() != null) {
            str = getArguments().getString(PARAMS);
        } else {
            str = null;
        }
        return ContactSupportWebViewContainer.getContactSupportWebViewContainer(str);
    }

    public void initImpl(@Nullable String str, boolean z10) {
        this.resumeLogoutOnClose = z10;
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        if (str != null) {
            arguments.putString(PARAMS, str);
        }
        setArguments(arguments);
    }

    public void onDestroy() {
        s activity;
        super.onDestroy();
        if (this.resumeLogoutOnClose && (activity = getActivity()) != null && activity.isFinishing()) {
            Authentication.resumeLogout();
        }
    }
}
