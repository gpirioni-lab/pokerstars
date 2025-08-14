package com.pokerstars.mpbba.impl.components;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.pokerstars.mpbba.api.components.WebComponentsEnums;
import com.pokerstars.mpbba.api.utils.BundleCompat;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mpbba.mpbbaConstants;
import com.pokerstars.mpsrv.Configuration;
import com.pokerstars.mpsrv.PYRLicense;

public abstract class WebCashier2FragmentImpl extends BaseWebScreen {
    private static final String WEB_CASHIER_MODE = "WEB_CASHIER_MODE";
    private static final String WEB_CASHIER_PARAMS = "WEB_CASHIER_PARAMS";
    private static final String WEB_CASHIER_URL = "WEB_CASHIER_URL";
    public static String lastResumedTag;

    /* access modifiers changed from: protected */
    @Nullable
    public WebComponentsEnums.WebCashierMode getMode() {
        return (WebComponentsEnums.WebCashierMode) BundleCompat.getSerializable(getArguments(), WEB_CASHIER_MODE, WebComponentsEnums.WebCashierMode.class);
    }

    @NonNull
    public String getScreenName() {
        WebComponentsEnums.WebCashierMode mode = getMode();
        if (mode != null) {
            return mode.getScreenName();
        }
        return mpbbaConstants.PYRScreenId_Unknown;
    }

    public String getStyleName() {
        return StyleConstants.StyleNames.PLATFORM_SCREEN_BIG_DIALOG_NO_NAVIGATION_BAR_STYLE;
    }

    @NonNull
    public BaseWebViewContainer getWebViewContainer() {
        String str;
        WebComponentsEnums.WebCashierMode mode = getMode();
        if (mode != null && Configuration.getSiteId() == PYRLicense.PYRL_CH) {
            return new SwissStarsWebContainer(mode.getSwissURLType());
        }
        if (mode == null || mode.getToken().isEmpty()) {
            BaseWebViewContainer baseWebViewContainer = new BaseWebViewContainer();
            close();
            return baseWebViewContainer;
        }
        Bundle arguments = getArguments();
        String str2 = null;
        if (arguments != null) {
            str2 = arguments.getString(WEB_CASHIER_PARAMS);
            str = arguments.getString(WEB_CASHIER_URL);
        } else {
            str = null;
        }
        return CashierWebViewContainer.getCashierWebViewContainer(mode, str2, str);
    }

    /* access modifiers changed from: protected */
    public void initImpl(@NonNull WebComponentsEnums.WebCashierMode webCashierMode, @Nullable String str, @Nullable String str2) {
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        arguments.putSerializable(WEB_CASHIER_MODE, webCashierMode);
        if (str != null) {
            arguments.putString(WEB_CASHIER_PARAMS, str);
        }
        if (str2 != null) {
            arguments.putString(WEB_CASHIER_URL, str2);
        }
        setArguments(arguments);
    }

    public void onResume() {
        super.onResume();
        lastResumedTag = getTag();
    }

    /* access modifiers changed from: protected */
    public void initImpl(@NonNull WebComponentsEnums.WebCashierMode webCashierMode, @Nullable String str) {
        initImpl(webCashierMode, str, (String) null);
    }

    /* access modifiers changed from: protected */
    public void initImpl(@NonNull WebComponentsEnums.WebCashierMode webCashierMode) {
        initImpl(webCashierMode, (String) null);
    }
}
