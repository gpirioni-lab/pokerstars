package com.pokerstars.mpbba.impl.components;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.pokerstars.mpbba.api.PlatformApplication;
import com.pokerstars.mpbba.api.components.WebComponentsEnums;
import com.pokerstars.mpbba.api.components.starsweb.GooglePayModule;
import com.pokerstars.mpbba.api.components.starsweb.PlaidModule;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import com.pokerstars.mpbba.impl.utils.Notifications;
import com.pokerstars.mpbba.mpbbaConstants;
import com.pokerstars.mpsrv.PYRWebTokenType;
import com.pokerstars.mpsrv.SrvDelegate;
import org.json.JSONException;
import org.json.JSONObject;

public class StarsWebCashierWebViewContainer extends StarsWebViewContainer {
    public static boolean tmpOverrideHideLoadingScreenWhenReady = false;
    @Nullable
    protected WebComponentsEnums.WebCashierMode mode;
    @Nullable
    protected String webCashierParams;

    public static void broadcastRmfCompleted() {
        Bundle bundle = new Bundle();
        Notifications.addParamsToBundle(bundle, WebComponentsConstants.StarsWebConstants.RMF_COMPLETED);
        Notifications.notify(Notifications.NotificationType.BROADCAST_MESSAGE, bundle, (Fragment) null);
    }

    @NonNull
    public static String buildWebCashierParams(boolean z10, boolean z11, @Nullable String str) {
        return buildWebCashierParamsJson(z10, z11, str).toString();
    }

    @NonNull
    public static JSONObject buildWebCashierParamsJson(boolean z10, boolean z11, @Nullable String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(WebComponentsConstants.StarsWebConstants.RMF_PASSED, z10);
            jSONObject.put(WebComponentsConstants.StarsWebConstants.SIGNUP_PASSED, z11);
            if (str != null) {
                jSONObject.put(WebComponentsConstants.StarsWebConstants.BONUS_CODE, str);
            }
        } catch (JSONException e10) {
            PlatformApplication.getInstance().onReportError("Failed creating JSON", e10);
        }
        return jSONObject;
    }

    public static StarsWebCashierWebViewContainer getCashierWebViewContainer(@NonNull WebComponentsEnums.WebCashierMode webCashierMode, @Nullable String str) {
        StarsWebCashierWebViewContainer starsWebCashierWebViewContainer = new StarsWebCashierWebViewContainer();
        starsWebCashierWebViewContainer.mode = webCashierMode;
        starsWebCashierWebViewContainer.webCashierParams = str;
        return starsWebCashierWebViewContainer;
    }

    /* access modifiers changed from: protected */
    @Nullable
    public String getPayload() {
        return this.webCashierParams;
    }

    @NonNull
    public String getScreenName() {
        WebComponentsEnums.WebCashierMode webCashierMode = this.mode;
        if (webCashierMode != null) {
            return webCashierMode.getScreenName();
        }
        return mpbbaConstants.PYRScreenId_Unknown;
    }

    public PYRWebTokenType getTokenType() {
        return PYRWebTokenType.PYRT_RationalWebServices;
    }

    /* access modifiers changed from: protected */
    public String getWebTag() {
        WebComponentsEnums.WebCashierMode webCashierMode = this.mode;
        if (webCashierMode != null) {
            return webCashierMode.getSwResolverTag();
        }
        return null;
    }

    /* access modifiers changed from: protected */
    public void initStarsWebModules() {
        super.initStarsWebModules();
        addStarsWebModule(new GooglePayModule());
        SrvDelegate srvDelegate = PlatformApplication.getInstance().getSrvDelegate();
        if (srvDelegate != null && srvDelegate.getAppCfgBool("plaid.sw_cashier.on", false)) {
            addStarsWebModule(new PlaidModule());
        }
    }

    /* access modifiers changed from: protected */
    public void initWebView() {
        super.initWebView();
        requestAuthToken(false);
    }

    /* access modifiers changed from: protected */
    public boolean isScreenLoadedOnBridgeReady() {
        return tmpOverrideHideLoadingScreenWhenReady;
    }
}
