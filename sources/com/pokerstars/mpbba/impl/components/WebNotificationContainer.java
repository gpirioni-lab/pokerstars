package com.pokerstars.mpbba.impl.components;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.pokerstars.mpbba.api.components.starsweb.MiniGamesModule;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import com.pokerstars.mpbba.impl.utils.Notifications;
import com.pokerstars.mpsrv.Authentication;
import com.pokerstars.mpsrv.PYRWebTokenType;
import java.util.List;
import org.json.JSONObject;

public class WebNotificationContainer extends StarsWebViewContainer {
    private boolean showTitle = false;
    private String webNotificationPayload = null;

    public static WebNotificationContainer getWebNotificationContainer() {
        return (WebNotificationContainer) new WebNotificationContainer().setWebTag("notifications_home");
    }

    /* access modifiers changed from: protected */
    public String getPayload() {
        if (this.webNotificationPayload == null) {
            this.webNotificationPayload = Authentication.getWebNotificationPayload();
        }
        if (TextUtils.isEmpty(this.webNotificationPayload)) {
            webLog(false, "getPayload()", "Payload is empty");
            this.webNotificationPayload = "";
        }
        return JSONObject.quote(this.webNotificationPayload);
    }

    @NonNull
    public PYRWebTokenType getTokenType() {
        return PYRWebTokenType.PYRT_RationalWebServices;
    }

    @Nullable
    public String getWebViewTitle() {
        if (this.showTitle) {
            return super.getWebViewTitle();
        }
        return "";
    }

    public boolean handleExecuteMessage(@NonNull List<String> list, @NonNull String str) {
        if (list.size() >= 3 && WebComponentsConstants.StarsWebConstants.STARS_REWARDS.equals(list.get(0)) && WebComponentsConstants.StarsWebConstants.CHEST.equals(list.get(1))) {
            closeWebScreen();
            notifyPresentationRequestWithParam(Notifications.PresentationActions.OPEN_CHEST_WITH_ID, list.get(2), false);
            return true;
        } else if (!WebComponentsConstants.StarsWebConstants.MENU_PIPE_MY_STARS_CHESTS.equals(str)) {
            return super.handleExecuteMessage(list, str);
        } else {
            closeWebScreen();
            notifyPresentationRequest(Notifications.PresentationActions.OPEN_STARS_REWARDS_CHESTS_LIST, (Bundle) null, false);
            return true;
        }
    }

    /* access modifiers changed from: protected */
    public void initStarsWebModules() {
        super.initStarsWebModules();
        addStarsWebModule(new MiniGamesModule());
    }

    public boolean isStarsWebBridgeReady() {
        return super.isStarsWebBridgeReady() && this.webNotificationPayload != null;
    }

    public void setPayload(@Nullable String str) {
        this.webNotificationPayload = str;
    }

    public void setShowTitle(boolean z10) {
        this.showTitle = z10;
    }
}
