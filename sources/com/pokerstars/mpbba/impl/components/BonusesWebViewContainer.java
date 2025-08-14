package com.pokerstars.mpbba.impl.components;

import androidx.annotation.NonNull;
import com.pokerstars.mpbba.api.components.WebComponentsEnums;
import com.pokerstars.mpbba.impl.utils.MiniGamesUtils;
import com.pokerstars.mpsrv.PYRWebTokenType;
import com.pokerstars.mpsrv.api.StringUtils;
import java.math.BigInteger;
import java.util.Locale;

public class BonusesWebViewContainer extends BaseWebViewContainer {
    private BigInteger bonusId;
    private WebComponentsEnums.WebBonusesMode mode;

    protected BonusesWebViewContainer() {
    }

    public static BonusesWebViewContainer getBonusesWebViewContainer(WebComponentsEnums.WebBonusesMode webBonusesMode, BigInteger bigInteger) {
        BonusesWebViewContainer bonusesWebViewContainer = new BonusesWebViewContainer();
        bonusesWebViewContainer.mode = webBonusesMode;
        bonusesWebViewContainer.bonusId = bigInteger;
        return bonusesWebViewContainer;
    }

    /* access modifiers changed from: protected */
    public void didFinishNavigation() {
        super.didFinishNavigation();
        hideLoadingView();
    }

    public PYRWebTokenType getTokenType() {
        return PYRWebTokenType.PYRT_RationalWebServices;
    }

    /* access modifiers changed from: protected */
    public String getWebTag() {
        String tag = this.mode.getTag();
        if (this.bonusId.intValue() == 0) {
            return tag;
        }
        return String.format(WebComponentsConstants.BONUS_ID_TAG_FORMAT, new Object[]{tag, this.bonusId.toString()});
    }

    public boolean loadInitialURLWithToken() {
        return true;
    }

    /* access modifiers changed from: protected */
    public void processJavaScriptMessage(@NonNull String str, @NonNull String str2) {
        String safeToLowerCase = StringUtils.safeToLowerCase(str, Locale.getDefault());
        if (safeToLowerCase.startsWith(WebComponentsConstants.MINI_GAMES_TICKET)) {
            String[] splitPath = WebViewScreenUtils.splitPath(safeToLowerCase);
            if (splitPath.length > 5) {
                MiniGamesUtils.handleMiniGameTicketRequest(this, splitPath[2], splitPath[3], splitPath[4]);
                return;
            }
            return;
        }
        super.processJavaScriptMessage(str, str2);
    }
}
