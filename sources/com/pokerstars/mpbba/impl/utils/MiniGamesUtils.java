package com.pokerstars.mpbba.impl.utils;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.pokerstars.mpbba.impl.components.BaseWebViewContainer;
import com.pokerstars.mpbba.impl.utils.Notifications;
import com.pokerstars.mpsrv.MiniGameInfo;
import com.pokerstars.mpsrv.Subscription;

public class MiniGamesUtils {
    public static void handleMiniGameTicketRequest(@NonNull BaseWebViewContainer baseWebViewContainer, @NonNull String str, @NonNull String str2, @NonNull String str3) {
        MiniGameInfo miniGameResolverTag = Subscription.getMiniGameResolverTag(str, str2, str3);
        Bundle bundle = new Bundle();
        bundle.putString(Notifications.PARAMS_KEY, miniGameResolverTag.getTag());
        bundle.putSerializable(Notifications.MINI_GAME_TYPE_KEY, miniGameResolverTag.getMiniGameType());
        baseWebViewContainer.notifyPresentationRequest(Notifications.PresentationActions.OPEN_MINI_GAME, bundle, false);
    }
}
