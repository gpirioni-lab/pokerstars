package com.pokerstars.mpbba.impl.components;

import android.net.Uri;
import androidx.annotation.NonNull;
import com.google.firebase.messaging.Constants;
import com.pokerstars.mpbba.api.utils.UrlUtils;
import com.pokerstars.mpsrv.Authentication;
import java.util.List;

public class TwitchWebContainer extends StarsWebViewContainer {
    public static TwitchWebContainer getTwitchWebContainer() {
        return (TwitchWebContainer) new TwitchWebContainer().setWebTag("twitch_authorize");
    }

    public boolean handleExecuteMessage(@NonNull List<String> list, @NonNull String str) {
        if (str.startsWith(WebComponentsConstants.TWITCH_PREFIX)) {
            Uri safeParseUri = UrlUtils.safeParseUri("TwitchWebContainer.handleExecuteMessage()", "https://host/" + str);
            if (UrlUtils.isNotAboutBlank(safeParseUri)) {
                String queryParameter = safeParseUri.getQueryParameter("code");
                if (queryParameter != null) {
                    Authentication.connectTwitch(queryParameter);
                    return true;
                }
                String queryParameter2 = safeParseUri.getQueryParameter(Constants.IPC_BUNDLE_KEY_SEND_ERROR);
                if (queryParameter2 != null) {
                    webLog(false, "handleExecuteMessage()", "Twitch error: " + queryParameter2);
                    return true;
                }
            }
        }
        return super.handleExecuteMessage(list, str);
    }
}
