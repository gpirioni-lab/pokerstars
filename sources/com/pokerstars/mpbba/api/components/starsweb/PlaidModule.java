package com.pokerstars.mpbba.api.components.starsweb;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.pokerstars.mpbba.impl.components.StarsWebViewContainer;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import com.pokerstars.mpbba.impl.utils.Notifications;
import java.util.Map;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import sk.y;

public final class PlaidModule extends BaseStarsWebModule {
    @NotNull
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    @NotNull
    public static final String PLAID_BUNDLE_RESULT_KEY = "PLAID_BUNDLE_RESULT";
    @NotNull
    private final Notifications.Listener plaidNotificationListener;
    private boolean plaidOpened;

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public PlaidModule() {
        b bVar = new b(this);
        this.plaidNotificationListener = bVar;
        Notifications.addListener(Notifications.NotificationType.PLAID_CLOSED, bVar);
    }

    /* access modifiers changed from: private */
    public final boolean open(String str, String[] strArr) {
        if (strArr.length > 1) {
            Bundle bundle = new Bundle();
            bundle.putString(Notifications.PARAMS_KEY, strArr[1]);
            this.plaidOpened = true;
            StarsWebViewContainer webContainer = getWebContainer();
            if (webContainer != null) {
                webContainer.notifyPresentationRequest(Notifications.PresentationActions.OPEN_PLAID, bundle, true);
            }
        } else {
            StarsWebViewContainer webContainer2 = getWebContainer();
            if (webContainer2 != null) {
                webContainer2.webLog(false, "PlaidModule.open()", "Plaid link token is missing");
            }
        }
        return true;
    }

    /* access modifiers changed from: private */
    public static final void plaidNotificationListener$lambda$0(PlaidModule plaidModule, Bundle bundle, Fragment fragment) {
        String str;
        if (plaidModule.plaidOpened) {
            if (bundle != null) {
                str = bundle.getString(PLAID_BUNDLE_RESULT_KEY);
            } else {
                str = null;
            }
            plaidModule.dispatchEventToStars(WebComponentsConstants.StarsWebConstants.PLAID_CLOSED, str);
            plaidModule.plaidOpened = false;
        }
    }

    public void buildFunctions(@NotNull Map<String, Function2<String, String[], Boolean>> map) {
        super.buildFunctions(map);
        map.putAll(n0.k(y.a("open", new PlaidModule$buildFunctions$1(this))));
    }

    public void destroy() {
        super.destroy();
        Notifications.removeListener(Notifications.NotificationType.PLAID_CLOSED, this.plaidNotificationListener);
    }

    @NotNull
    public String objectName() {
        return ModelNames.plaid;
    }
}
