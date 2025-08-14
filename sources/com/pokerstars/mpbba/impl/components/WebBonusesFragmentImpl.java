package com.pokerstars.mpbba.impl.components;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.pokerstars.mpbba.api.NavigationBarDelegate;
import com.pokerstars.mpbba.api.components.WebComponentsEnums;
import com.pokerstars.mpbba.api.utils.BundleCompat;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mpsrv.Translation;
import java.math.BigInteger;

public abstract class WebBonusesFragmentImpl extends BaseWebScreen {
    private static final String BONUS_ID = "BonusesScreen_ID";
    private static final String MODE = "BonusesScreen_MODE";
    private final NavigationBarDelegate navigationBarDelegate = new NavigationBarDelegate.BasicNavigationBarDelegate() {
        @Nullable
        public String getTitleText() {
            return Translation.translate(WebBonusesFragmentImpl.this.getMode().getTitleTranslationTag());
        }
    };

    private BigInteger getBonusId() {
        return (BigInteger) BundleCompat.getSerializable(getArguments(), BONUS_ID, BigInteger.class);
    }

    /* access modifiers changed from: private */
    public WebComponentsEnums.WebBonusesMode getMode() {
        return (WebComponentsEnums.WebBonusesMode) BundleCompat.getSerializable(getArguments(), MODE, WebComponentsEnums.WebBonusesMode.class);
    }

    public NavigationBarDelegate getNavigationBarDelegate() {
        return this.navigationBarDelegate;
    }

    @NonNull
    public String getScreenName() {
        return getMode().getScreenName();
    }

    public String getStyleName() {
        return StyleConstants.StyleNames.PLATFORM_SCREEN_BIG_DIALOG_STYLE;
    }

    @NonNull
    public BaseWebViewContainer getWebViewContainer() {
        WebComponentsEnums.WebBonusesMode mode = getMode();
        BigInteger bonusId = getBonusId();
        if (mode.isSupportSW()) {
            return StarsWebBonusesContainer.getBonusesWebViewContainer(mode, bonusId);
        }
        return BonusesWebViewContainer.getBonusesWebViewContainer(mode, bonusId);
    }

    /* access modifiers changed from: protected */
    public void initImpl(WebComponentsEnums.WebBonusesMode webBonusesMode, BigInteger bigInteger) {
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        arguments.putSerializable(MODE, webBonusesMode);
        arguments.putSerializable(BONUS_ID, bigInteger);
        setArguments(arguments);
    }
}
