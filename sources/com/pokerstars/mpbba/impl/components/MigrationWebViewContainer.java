package com.pokerstars.mpbba.impl.components;

import android.os.Bundle;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.pokerstars.mpbba.impl.components.WebViewScreenUtils;
import com.pokerstars.mpbba.impl.utils.Notifications;
import com.pokerstars.mpsrv.Authentication;
import com.pokerstars.mpsrv.Configuration;
import com.pokerstars.mpsrv.PYRLicense;
import com.pokerstars.mpsrv.PYRWebTokenType;
import java.io.Serializable;

public class MigrationWebViewContainer extends BaseWebViewContainer {
    private static final String WEB_MIGRATION_FORM_TAG = "web-migration-form";
    private final PYRLicense migrationTargetSiteId = Authentication.getMigrationTargetSiteId();

    protected MigrationWebViewContainer() {
    }

    public static MigrationWebViewContainer getMigrationWebViewContainer() {
        return new MigrationWebViewContainer();
    }

    /* access modifiers changed from: protected */
    public String composeAuthTokenCommand(String str) {
        return String.format("ps.adapt.getAppRef().login(%s)", new Object[]{str});
    }

    /* access modifiers changed from: protected */
    public void didFinishNavigation() {
        super.didFinishNavigation();
        requestAuthToken(false);
        if (isChMigration()) {
            injectClientJavaScriptCode("window.starsExecute = function() { if (window.stars && window.stars.postMessage) { window.stars.postMessage(arguments[0]); }};");
        }
    }

    public PYRWebTokenType getTokenType() {
        return PYRWebTokenType.PYRT_WebAccountService;
    }

    /* access modifiers changed from: protected */
    public String getWebTag() {
        return WEB_MIGRATION_FORM_TAG;
    }

    /* access modifiers changed from: protected */
    public void initWebSettings(@NonNull WebSettings webSettings) {
        super.initWebSettings(webSettings);
        if (isChMigration()) {
            webSettings.setSupportMultipleWindows(true);
        }
    }

    /* access modifiers changed from: protected */
    public void injectClientJavaScriptCode(@Nullable String str) {
        WebView webView = getWebView();
        if (webView != null && str != null) {
            webLog(true, "injectClientJavaScriptCode()", str);
            webView.loadUrl(WebComponentsConstants.JAVASCRIPT_PREFIX + str);
        }
    }

    /* access modifiers changed from: protected */
    public boolean isChMigration() {
        return this.migrationTargetSiteId == PYRLicense.PYRL_CH;
    }

    /* access modifiers changed from: protected */
    public void onPageFinishLoadingAgain() {
        if (isChMigration()) {
            didFinishNavigation();
        }
    }

    /* access modifiers changed from: protected */
    public void processJavaScriptMessage(@NonNull String str) {
        if ("close".equalsIgnoreCase(str)) {
            closeWebScreen();
        } else {
            super.processJavaScriptMessage(str);
        }
    }

    /* access modifiers changed from: protected */
    public boolean processURL(WebViewScreenUtils.UriDetails uriDetails) {
        if (Configuration.isApplicationScheme(uriDetails.scheme)) {
            if (WebComponentsConstants.LOADING_ON.equalsIgnoreCase(uriDetails.path)) {
                showLoadingView();
                return true;
            } else if (WebComponentsConstants.LOADING_OFF.equalsIgnoreCase(uriDetails.path)) {
                handleLoadingOff();
                return true;
            } else if (WebComponentsConstants.CLOSE_WEB_FORM.equalsIgnoreCase(uriDetails.host)) {
                closeWebScreen();
                return true;
            } else if (WebComponentsConstants.EXIT_CLIENT.equalsIgnoreCase(uriDetails.host)) {
                closeWebScreen();
                Authentication.requestLogout(true);
                return true;
            } else if (WebComponentsConstants.UPDATE_TO_LICENSE.equalsIgnoreCase(uriDetails.host)) {
                closeWebScreen();
                Bundle bundle = new Bundle();
                Notifications.addParamsToBundle(bundle, (Serializable) this.migrationTargetSiteId);
                notifyPresentationRequest(Notifications.PresentationActions.OPEN_MIGRATION_DOWNLOAD_PAGE, bundle, false);
                Authentication.requestLogout(true);
                return true;
            } else if (WebComponentsConstants.MIGRATION_SUCCEED.equalsIgnoreCase(uriDetails.host)) {
                closeWebScreen();
                Bundle bundle2 = new Bundle();
                Notifications.addParamsToBundle(bundle2, (Serializable) this.migrationTargetSiteId);
                notifyPresentationRequest(Notifications.PresentationActions.OPEN_MIGRATION_CONFIRMATION_PAGE, bundle2, false);
                return true;
            } else if (WebComponentsConstants.CASHIER_CASHOUT.equalsIgnoreCase(uriDetails.host)) {
                closeWebScreen();
                notifyPresentationRequest(Notifications.PresentationActions.CASHIER_CASHOUT, new Bundle(), false);
                return true;
            }
        }
        return super.processURL(uriDetails);
    }
}
