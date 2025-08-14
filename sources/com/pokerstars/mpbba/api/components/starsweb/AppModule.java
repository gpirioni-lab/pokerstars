package com.pokerstars.mpbba.api.components.starsweb;

import android.app.Application;
import android.os.Bundle;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.pokerstars.mpbba.api.components.starsweb.StarsWebProperties;
import com.pokerstars.mpbba.impl.components.StarsWebViewContainer;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import com.pokerstars.mpbba.impl.utils.Notifications;
import com.pokerstars.mpbba.mpbbaConstants;
import com.pokerstars.mpsrv.Configuration;
import com.pokerstars.mpsrv.PYRAppFeatures;
import com.pokerstars.mpsrv.impl.SrvApplicationImpl;
import com.urbanairship.util.Attributes;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import sk.y;

public final class AppModule extends BaseStarsWebModule {
    @NotNull
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    @NotNull
    public static final String backButtonProperty = "backButton";
    /* access modifiers changed from: private */
    @NotNull
    public static final String featuresObject = "features";
    /* access modifiers changed from: private */
    @NotNull
    public static final String loadingProperty = "loading";
    /* access modifiers changed from: private */
    @NotNull
    public static final String readyProperty = "ready";

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String getBackButtonProperty() {
            return AppModule.backButtonProperty;
        }

        @NotNull
        public final String getFeaturesObject() {
            return AppModule.featuresObject;
        }

        @NotNull
        public final String getLoadingProperty() {
            return AppModule.loadingProperty;
        }

        @NotNull
        public final String getReadyProperty() {
            return AppModule.readyProperty;
        }
    }

    private final boolean webLoadingScreenVisible() {
        StarsWebViewContainer webContainer = getWebContainer();
        if (webContainer != null) {
            return webContainer.isLoadingViewVisible();
        }
        return false;
    }

    public void buildFunctions(@NotNull Map<String, Function2<String, String[], Boolean>> map) {
        super.buildFunctions(map);
        map.putAll(n0.k(y.a("execute", new AppModule$buildFunctions$1(this)), y.a("registerFallbackUrlForScheme", new AppModule$buildFunctions$2(this)), y.a("close", new AppModule$buildFunctions$3(this)), y.a("open", new AppModule$buildFunctions$4(this)), y.a("setLoading", new AppModule$buildFunctions$5(this)), y.a("openLivePerson", new AppModule$buildFunctions$6(this)), y.a("setBackButton", new AppModule$buildFunctions$7(this)), y.a("openRmf", new AppModule$buildFunctions$8(this)), y.a("setDepositBonusVisibility", new AppModule$buildFunctions$9(this)), y.a("forceClose", new AppModule$buildFunctions$10(this))));
    }

    public void buildObjects(@NotNull ArrayList<String> arrayList) {
        super.buildObjects(arrayList);
        boolean unused = w.A(arrayList, new String[]{featuresObject});
    }

    public void buildProperties(@NotNull Map<String, StarsWebProperties.Property> map) {
        String str;
        super.buildProperties(map);
        Pair[] pairArr = new Pair[12];
        pairArr[0] = y.a("scheme", new StarsWebProperties.StringProperty(Configuration.getUrlSchemeName()));
        pairArr[1] = y.a("locale", new StarsWebProperties.StringProperty(Configuration.getLocaleCode()));
        pairArr[2] = y.a("platform", new StarsWebProperties.IntProperty(Configuration.getClientPlatform().swigValue()));
        pairArr[3] = y.a("brand", new StarsWebProperties.IntProperty(Configuration.getBrand().swigValue()));
        pairArr[4] = y.a("site", new StarsWebProperties.IntProperty(Configuration.getSiteId().swigValue()));
        pairArr[5] = y.a(SessionDescription.ATTR_TYPE, new StarsWebProperties.IntProperty(32768));
        pairArr[6] = y.a(readyProperty, new StarsWebProperties.BooleanProperty(false));
        pairArr[7] = y.a(loadingProperty, new StarsWebProperties.BooleanProperty(webLoadingScreenVisible()));
        pairArr[8] = y.a(Attributes.COUNTRY, new StarsWebProperties.StringProperty(Configuration.getCountryCode()));
        pairArr[9] = y.a("timezoneId", new StarsWebProperties.IntProperty(Configuration.getTimeZone().swigValue()));
        Application applicationInstance = SrvApplicationImpl.getInstance().getApplicationInstance();
        if (applicationInstance != null) {
            str = applicationInstance.getPackageName();
        } else {
            str = null;
        }
        pairArr[10] = y.a(RemoteConfigConstants.RequestFieldKey.PACKAGE_NAME, new StarsWebProperties.StringProperty(str));
        String str2 = featuresObject;
        pairArr[11] = y.a(str2 + ".livePerson", new StarsWebProperties.BooleanProperty(Configuration.isAppFeatureEnabled(PYRAppFeatures.PYRAF_LivePerson)));
        map.putAll(n0.k(pairArr));
    }

    /* access modifiers changed from: protected */
    public final boolean close(@NotNull String str, @NotNull String[] strArr) {
        StarsWebViewContainer webContainer = getWebContainer();
        if (webContainer == null) {
            return true;
        }
        webContainer.closeWebScreen();
        return true;
    }

    /* access modifiers changed from: protected */
    public final boolean executeClickToLaunch(@NotNull String str, @NotNull String[] strArr) {
        if (strArr.length <= 1) {
            return false;
        }
        String str2 = strArr[1];
        List O0 = s.O0(str2, new String[]{"/"}, false, 0, 6, (Object) null);
        StarsWebViewContainer webContainer = getWebContainer();
        if (webContainer == null || !webContainer.handleExecuteMessage(O0, str2)) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: protected */
    public final boolean forceClose(@NotNull String str, @NotNull String[] strArr) {
        StarsWebViewContainer webContainer = getWebContainer();
        if (webContainer == null) {
            return true;
        }
        webContainer.forceCloseWebScreen();
        return true;
    }

    /* access modifiers changed from: protected */
    public final boolean handleOpenNewScreen(@NotNull String str, @NotNull String[] strArr) {
        String str2;
        if (strArr.length <= 1) {
            return false;
        }
        String str3 = strArr[1];
        if (strArr.length > 2) {
            str2 = strArr[2];
        } else {
            str2 = mpbbaConstants.PYRScreenId_Unknown;
        }
        StarsWebViewContainer webContainer = getWebContainer();
        if (webContainer != null) {
            Notifications.PresentationActions presentationActions = Notifications.PresentationActions.OPEN_NEW_STARS_WEB_SCREEN;
            Bundle bundle = new Bundle();
            bundle.putString(Notifications.URL_KEY, str3);
            bundle.putString(Notifications.NAME_KEY, str2);
            Unit unit = Unit.f39065a;
            webContainer.notifyPresentationRequest(presentationActions, bundle, true);
        }
        return true;
    }

    @NotNull
    public String objectName() {
        return ModelNames.app;
    }

    /* access modifiers changed from: protected */
    public final boolean openLivePerson(@NotNull String str, @NotNull String[] strArr) {
        StarsWebViewContainer webContainer;
        if (strArr.length > 1 && (webContainer = getWebContainer()) != null) {
            webContainer.notifyPresentationRequestWithParam(Notifications.PresentationActions.OPEN_LIVE_PERSON, strArr[1], true);
        }
        return true;
    }

    /* access modifiers changed from: protected */
    public final boolean openRmf(@NotNull String str, @NotNull String[] strArr) {
        Notifications.notifyPresentationRequest(Notifications.PresentationActions.WEB_RMF, (Bundle) null, getFragment());
        return true;
    }

    /* access modifiers changed from: protected */
    public final boolean registerFallbackUrlForScheme(@NotNull String str, @NotNull String[] strArr) {
        StarsWebViewContainer webContainer;
        String str2;
        if (strArr.length > 2 && (webContainer = getWebContainer()) != null) {
            if (strArr.length > 3) {
                str2 = strArr[3];
            } else {
                str2 = null;
            }
            webContainer.registerFallbackUrlForScheme(strArr[1], strArr[2], str2);
        }
        return true;
    }

    /* access modifiers changed from: protected */
    public final boolean setBackButtonVisiblity(@NotNull String str, @NotNull String[] strArr) {
        if (strArr.length <= 1) {
            return false;
        }
        StarsWebViewContainer webContainer = getWebContainer();
        if (webContainer != null) {
            webContainer.forceLeftBackButton(Boolean.parseBoolean(strArr[1]));
        }
        return true;
    }

    /* access modifiers changed from: protected */
    public final boolean setDepositBonusVisibility(@NotNull String str, @NotNull String[] strArr) {
        StarsWebViewContainer webContainer;
        if (strArr.length > 1 && (webContainer = getWebContainer()) != null) {
            webContainer.setDepositBonusVisibility(Boolean.parseBoolean(strArr[1]));
        }
        return true;
    }

    /* access modifiers changed from: protected */
    public final boolean showLoadingViewVisible(@NotNull String str, @NotNull String[] strArr) {
        StarsWebViewContainer webContainer;
        if (strArr.length <= 1) {
            return false;
        }
        boolean parseBoolean = Boolean.parseBoolean(strArr[1]);
        if (!parseBoolean && (webContainer = getWebContainer()) != null) {
            webContainer.onStarsReadyCallback();
        }
        StarsWebViewContainer webContainer2 = getWebContainer();
        if (webContainer2 != null) {
            webContainer2.showLoadingViewVisible(parseBoolean);
        }
        return true;
    }

    public final void updateLoading(boolean z10) {
        updateProperty(loadingProperty, new StarsWebProperties.BooleanProperty(z10), WebComponentsConstants.StarsWebConstants.STARS_LOADING_UPDATE);
    }

    public final void updateReady(boolean z10) {
        updateProperty(readyProperty, new StarsWebProperties.BooleanProperty(z10), WebComponentsConstants.StarsWebConstants.STARS_READY);
    }

    @NotNull
    public String version() {
        return "1.1";
    }
}
