package com.pokerstars.mpbba.impl.components;

import androidx.annotation.Nullable;
import com.pokerstars.mpbba.api.components.WebComponentsEnums;
import com.pokerstars.mpsrv.PYRWebTokenType;
import java.math.BigInteger;

public class StarsWebBonusesContainer extends StarsWebViewContainer {
    public static final String BONUSE_HOME_TAG = "bonuses-release-and-instant";
    private BigInteger bonusId;
    private WebComponentsEnums.WebBonusesMode mode;

    public StarsWebBonusesContainer(WebComponentsEnums.WebBonusesMode webBonusesMode, BigInteger bigInteger) {
        this.mode = webBonusesMode;
        this.bonusId = bigInteger;
    }

    public static StarsWebBonusesContainer getBonusesWebViewContainer(WebComponentsEnums.WebBonusesMode webBonusesMode, BigInteger bigInteger) {
        return new StarsWebBonusesContainer(webBonusesMode, bigInteger);
    }

    /* access modifiers changed from: protected */
    public String getPayload() {
        if (BigInteger.ZERO.equals(this.bonusId)) {
            return createSimpleJsonObject("bonusId", this.bonusId.toString()).toString();
        }
        return super.getPayload();
    }

    @Nullable
    public PYRWebTokenType getTokenType() {
        return PYRWebTokenType.PYRT_RationalWebServices;
    }

    /* access modifiers changed from: protected */
    public String getWebTag() {
        return this.mode.getTag();
    }

    /* access modifiers changed from: protected */
    public boolean isScreenLoadedOnBridgeReady() {
        return false;
    }
}
