package com.pokerstars.mpbba.impl.components;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.pokerstars.mpbba.impl.utils.Notifications;
import com.pokerstars.mpsrv.PYRWebTokenType;
import java.util.List;

public class StarsWebChestContainer extends StarsWebViewContainer {
    public static final String STARSREWARDS_CHEST_2_TAG = "starsrewards_chest2";
    private final String chestId;

    public StarsWebChestContainer(String str) {
        this.chestId = str;
    }

    public static StarsWebChestContainer getWebChestAnimationContainer(String str) {
        return new StarsWebChestContainer(str);
    }

    /* access modifiers changed from: protected */
    public String getPayload() {
        if (!TextUtils.isEmpty(this.chestId)) {
            return createSimpleJsonObject("chestId", this.chestId).toString();
        }
        return super.getPayload();
    }

    @Nullable
    public PYRWebTokenType getTokenType() {
        return PYRWebTokenType.PYRT_RationalWebServices;
    }

    /* access modifiers changed from: protected */
    public String getWebTag() {
        return STARSREWARDS_CHEST_2_TAG;
    }

    public boolean handleExecuteMessage(@NonNull List<String> list, @NonNull String str) {
        if (WebComponentsConstants.GAME_READY.equals(str)) {
            handleLoadingOff();
            return true;
        } else if (!WebComponentsConstants.REAL_MONEY_FORM.equals(str)) {
            return super.handleExecuteMessage(list, str);
        } else {
            closeWebScreen();
            notifyPresentationRequest(Notifications.PresentationActions.WEB_RMF, (Bundle) null, false);
            return true;
        }
    }

    /* access modifiers changed from: protected */
    public boolean isScreenLoadedOnBridgeReady() {
        return false;
    }
}
