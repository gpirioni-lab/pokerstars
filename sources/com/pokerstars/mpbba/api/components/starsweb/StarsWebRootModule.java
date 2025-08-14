package com.pokerstars.mpbba.api.components.starsweb;

import android.os.Bundle;
import com.pokerstars.mpbba.api.components.starsweb.StarsWebProperties;
import com.pokerstars.mpbba.impl.components.StarsWebViewContainer;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import com.pokerstars.mpbba.impl.utils.Notifications;
import java.util.Map;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import sk.y;

public final class StarsWebRootModule extends BaseStarsWebModule {
    private String payLoad;

    public StarsWebRootModule(String str) {
        this.payLoad = str;
    }

    public final boolean broadcast(@NotNull String str, @NotNull String[] strArr) {
        if (strArr.length > 1) {
            Notifications.NotificationType notificationType = Notifications.NotificationType.BROADCAST_MESSAGE;
            Bundle bundle = new Bundle();
            bundle.putString(Notifications.PARAMS_KEY, strArr[1]);
            Notifications.notify(notificationType, bundle, getFragment());
        }
        return true;
    }

    public void buildFunctions(@NotNull Map<String, Function2<String, String[], Boolean>> map) {
        super.buildFunctions(map);
        map.putAll(n0.k(y.a(WebComponentsConstants.SET_SIZE, new StarsWebRootModule$buildFunctions$1(this)), y.a("broadcast", new StarsWebRootModule$buildFunctions$2(this))));
    }

    public void buildProperties(@NotNull Map<String, StarsWebProperties.Property> map) {
        super.buildProperties(map);
        map.putAll(n0.k(y.a("payload", new StarsWebProperties.JsProperty(this.payLoad))));
    }

    public final String getPayLoad() {
        return this.payLoad;
    }

    @NotNull
    public String objectName() {
        return ModelNames.root;
    }

    public final void setPayLoad(String str) {
        this.payLoad = str;
    }

    public final boolean setWebViewSize(@NotNull String str, @NotNull String[] strArr) {
        StarsWebViewContainer webContainer = getWebContainer();
        if (webContainer == null) {
            return false;
        }
        webContainer.handleSetSize(strArr, 1);
        return true;
    }
}
