package com.pokerstars.mpbba.api.components.starsweb;

import android.os.Bundle;
import com.pokerstars.mpbba.api.components.starsweb.StarsWebProperties;
import com.pokerstars.mpbba.impl.components.StarsWebViewContainer;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import com.pokerstars.mpbba.impl.utils.Notifications;
import com.pokerstars.mpsrv.Authentication;
import java.util.Map;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import sk.y;

public class AuthModule extends BaseStarsWebModule {
    @NotNull
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    @NotNull
    public static final String signatureProperty = "signature";
    @NotNull
    public static final String tokenProperty = "token";
    @NotNull
    public static final String webIdProperty = "webId";
    private boolean userLoggedIn;

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public void buildFunctions(@NotNull Map<String, Function2<String, String[], Boolean>> map) {
        super.buildFunctions(map);
        map.putAll(n0.k(y.a("login", new AuthModule$buildFunctions$1(this)), y.a("logout", new AuthModule$buildFunctions$2(this)), y.a(WebComponentsConstants.RECONNECT, new AuthModule$buildFunctions$3(this))));
    }

    public void buildProperties(@NotNull Map<String, StarsWebProperties.Property> map) {
        super.buildProperties(map);
        map.putAll(n0.k(y.a("token", new StarsWebProperties.StringProperty((String) null)), y.a("signature", new StarsWebProperties.StringProperty((String) null)), y.a(webIdProperty, new StarsWebProperties.StringProperty((String) null))));
    }

    public final void handleLogout() {
        if (this.userLoggedIn) {
            updateAuthToken((String) null, (String) null, (String) null, false);
        }
    }

    /* access modifiers changed from: protected */
    public final boolean login(@NotNull String str, @NotNull String[] strArr) {
        StarsWebViewContainer webContainer = getWebContainer();
        if (webContainer == null) {
            return false;
        }
        if (webContainer.requestAuthToken(true)) {
            return true;
        }
        webContainer.notifyPresentationRequest(Notifications.PresentationActions.LOGIN, (Bundle) null, true);
        return true;
    }

    public boolean logout(@NotNull String str, @NotNull String[] strArr) {
        if (!Authentication.isLoggedIn()) {
            return true;
        }
        Authentication.requestLogout(false);
        return true;
    }

    @NotNull
    public String objectName() {
        return ModelNames.auth;
    }

    public boolean reconnect(@NotNull String str, @NotNull String[] strArr) {
        Authentication.relogin();
        return true;
    }

    public final void updateAuthToken(String str, String str2, String str3, boolean z10) {
        String str4;
        this.userLoggedIn = z10;
        updateProperty("token", new StarsWebProperties.StringProperty(str), (String) null);
        updateProperty("signature", new StarsWebProperties.StringProperty(str2), (String) null);
        StarsWebProperties.StringProperty stringProperty = new StarsWebProperties.StringProperty(str3);
        if (z10) {
            str4 = "starslogin";
        } else {
            str4 = "starslogout";
        }
        updateProperty(webIdProperty, stringProperty, str4);
    }
}
