package com.pokerstars.mpbba.api.components.starsweb;

import android.os.Bundle;
import com.pokerstars.mpbba.api.components.starsweb.StarsWebProperties;
import com.pokerstars.mpbba.impl.components.StarsWebViewContainer;
import com.pokerstars.mpbba.impl.utils.Notifications;
import com.pokerstars.mpsrv.Authentication;
import java.util.Map;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import sk.y;

public final class MitIdModule extends BaseStarsWebModule {
    @NotNull
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    @NotNull
    public static final String mitIdTokenProperty = "token";
    private String tokenForResume;

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public void buildFunctions(@NotNull Map<String, Function2<String, String[], Boolean>> map) {
        super.buildFunctions(map);
        map.putAll(n0.k(y.a("requestToken", new MitIdModule$buildFunctions$1(this))));
    }

    public void buildProperties(@NotNull Map<String, StarsWebProperties.Property> map) {
        super.buildProperties(map);
        map.putAll(n0.k(y.a("token", new StarsWebProperties.StringProperty(Authentication.getMitIdToken()))));
    }

    @NotNull
    public String objectName() {
        return ModelNames.mitId;
    }

    public void onResume() {
        super.onResume();
        String str = this.tokenForResume;
        if (str != null) {
            updateMitIdToken(str);
        }
    }

    /* access modifiers changed from: protected */
    public final boolean requestToken(@NotNull String str, @NotNull String[] strArr) {
        StarsWebViewContainer webContainer = getWebContainer();
        if (webContainer != null) {
            webContainer.notifyPresentationRequest(Notifications.PresentationActions.MIT_ID_SCREEN, (Bundle) null, true);
        }
        return true;
    }

    public final void updateMitIdToken(@NotNull String str) {
        String str2;
        StarsWebViewContainer webContainer = getWebContainer();
        boolean z10 = true;
        if (webContainer == null || !webContainer.isResumed()) {
            z10 = false;
        }
        if (z10) {
            str2 = null;
        } else {
            str2 = str;
        }
        this.tokenForResume = str2;
        if (z10) {
            this.tokenForResume = null;
            updateProperty("token", new StarsWebProperties.StringProperty(str), "starsmitidtoken");
        }
    }
}
