package com.pokerstars.mpbba.impl.components;

import android.os.Bundle;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import com.pokerstars.mpbba.api.components.WebComponentsEnums;
import com.pokerstars.mpbba.impl.components.BaseWebViewContainer;
import com.pokerstars.mpbba.impl.utils.LogUtils;
import com.pokerstars.mpbba.impl.utils.Notifications;
import com.pokerstars.mpsrv.Authentication;
import com.pokerstars.mpsrv.PYRStarsRewardStatus;
import com.pokerstars.mpsrv.PYRWebTokenType;
import com.pokerstars.mpsrv.StarsRewardInfo;
import com.pokerstars.mpsrv.api.StringUtils;

public class StarsRewardsWebViewContainer extends BaseWebViewContainer {
    private static final String BASE_STARS_REWARDS_TAG = "starsrewards_widget_m3";
    public static final String PARAM_DELIM = "?pageLayout=";
    private boolean forceReloadOnAttach = false;
    private WebComponentsEnums.StarsRewardsWidgetMode mode;
    private PYRStarsRewardStatus starsRewardsStatus;

    /* renamed from: com.pokerstars.mpbba.impl.components.StarsRewardsWebViewContainer$1  reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$pokerstars$mpsrv$PYRStarsRewardStatus;

        /* JADX WARNING: Can't wrap try/catch for region: R(8:0|1|2|3|4|5|6|(3:7|8|10)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        static {
            /*
                com.pokerstars.mpsrv.PYRStarsRewardStatus[] r0 = com.pokerstars.mpsrv.PYRStarsRewardStatus.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                $SwitchMap$com$pokerstars$mpsrv$PYRStarsRewardStatus = r0
                com.pokerstars.mpsrv.PYRStarsRewardStatus r1 = com.pokerstars.mpsrv.PYRStarsRewardStatus.PYRRS_NotOptedIn     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = $SwitchMap$com$pokerstars$mpsrv$PYRStarsRewardStatus     // Catch:{ NoSuchFieldError -> 0x001d }
                com.pokerstars.mpsrv.PYRStarsRewardStatus r1 = com.pokerstars.mpsrv.PYRStarsRewardStatus.PYRRS_OptedIn     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = $SwitchMap$com$pokerstars$mpsrv$PYRStarsRewardStatus     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.pokerstars.mpsrv.PYRStarsRewardStatus r1 = com.pokerstars.mpsrv.PYRStarsRewardStatus.PYRRS_Unknown     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = $SwitchMap$com$pokerstars$mpsrv$PYRStarsRewardStatus     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.pokerstars.mpsrv.PYRStarsRewardStatus r1 = com.pokerstars.mpsrv.PYRStarsRewardStatus.PYRRS_Excluded     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.mpbba.impl.components.StarsRewardsWebViewContainer.AnonymousClass1.<clinit>():void");
        }
    }

    protected StarsRewardsWebViewContainer() {
    }

    private void forceReload() {
        WebView webView = this.webView;
        if (webView == null || !webView.isAttachedToWindow() || getState() == BaseWebViewContainer.State.NO_URL) {
            this.forceReloadOnAttach = true;
            return;
        }
        updateMinHeight(0.0f);
        reloadWebPage();
        this.forceReloadOnAttach = false;
    }

    public static StarsRewardsWebViewContainer getStarsRewardsWebViewContainer(WebComponentsEnums.StarsRewardsWidgetMode starsRewardsWidgetMode) {
        StarsRewardsWebViewContainer starsRewardsWebViewContainer = new StarsRewardsWebViewContainer();
        starsRewardsWebViewContainer.mode = starsRewardsWidgetMode;
        starsRewardsWebViewContainer.starsRewardsStatus = Authentication.getStarsRewardInfo().getStarsRewardStatus();
        return starsRewardsWebViewContainer;
    }

    private boolean handleResult(@NonNull String str) {
        String str2;
        String[] splitPath = WebViewScreenUtils.splitPath(str);
        if (splitPath.length >= 3) {
            str2 = splitPath[2];
        } else {
            str2 = null;
        }
        if (str2 != null) {
            if (WebComponentsConstants.SHOW_STARS_REWARDS_OPT_IN.equalsIgnoreCase(str2)) {
                Authentication.starsRewardsOptIn(false);
                notifyPresentationRequest(Notifications.PresentationActions.STARS_REWARDS_OPT_IN, (Bundle) null, true);
                return true;
            } else if (WebComponentsConstants.SHOW_STARS_REWARDS_OPEN_CHEST.equalsIgnoreCase(str2)) {
                notifyPresentationRequest(Notifications.PresentationActions.CHEST_ANIMATION, (Bundle) null, true);
                return true;
            } else if (WebComponentsConstants.SHOW_STARS_REWARDS_INFO.equalsIgnoreCase(str2)) {
                notifyPresentationRequest(Notifications.PresentationActions.STARS_REWARDS_INFO, (Bundle) null, true);
                return true;
            } else {
                if (WebComponentsConstants.SHOW_STARS_REWARDS_EXPAND.equalsIgnoreCase(str2)) {
                    handleExpandRequest();
                }
                if (WebComponentsConstants.STARS_REWARDS_WIDGET_HEIGHT.equalsIgnoreCase(str2)) {
                    if (splitPath.length > 3) {
                        try {
                            updateMinHeight(Float.parseFloat(splitPath[3]));
                        } catch (Throwable th2) {
                            LogUtils.logExceptionWithMessage(true, "Could not parse message " + str, th2);
                            return false;
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    private void updateMinHeight(float f10) {
        WebComponentVisualInterface webComponentVisualInterface = this.webComponentVisualInterface;
        if (webComponentVisualInterface != null) {
            webComponentVisualInterface.onUpdateMinHeight(f10);
        }
    }

    /* access modifiers changed from: protected */
    public String composeAuthTokenCommand(String str) {
        return String.format(WebComponentsConstants.AUTH_COMMAND_FORMAT, new Object[]{str});
    }

    public void connectScreen(@NonNull WebComponentVisualInterface webComponentVisualInterface) {
        super.connectScreen(webComponentVisualInterface);
        if (this.forceReloadOnAttach) {
            forceReload();
        }
    }

    public PYRWebTokenType getTokenType() {
        return PYRWebTokenType.PYRT_RationalWebServices;
    }

    /* access modifiers changed from: protected */
    public String getWebTag() {
        return "starsrewards_widget_m3?pageLayout=" + this.mode.getParam();
    }

    /* access modifiers changed from: protected */
    public void handleLogout() {
        this.starsRewardsStatus = null;
        super.handleLogout();
    }

    public void loadUrl() {
        int i10;
        PYRStarsRewardStatus pYRStarsRewardStatus = this.starsRewardsStatus;
        boolean z10 = true;
        if (pYRStarsRewardStatus == null || ((i10 = AnonymousClass1.$SwitchMap$com$pokerstars$mpsrv$PYRStarsRewardStatus[pYRStarsRewardStatus.ordinal()]) == 1 ? this.mode == WebComponentsEnums.StarsRewardsWidgetMode.DETAILS : i10 != 2)) {
            z10 = false;
        }
        if (z10) {
            super.loadUrl();
            return;
        }
        webLog(false, "loadUrl()", "Not loading url for mode " + this.mode.name());
    }

    /* access modifiers changed from: protected */
    public void onStarsRewardStatusUpdated(StarsRewardInfo starsRewardInfo) {
        PYRStarsRewardStatus starsRewardStatus = starsRewardInfo.getStarsRewardStatus();
        if (this.starsRewardsStatus != starsRewardStatus) {
            this.starsRewardsStatus = starsRewardStatus;
            forceReload();
        }
    }

    /* access modifiers changed from: protected */
    public void processJavaScriptMessage(@NonNull String str, @NonNull String str2) {
        if (isValidJScriptMsgHandler(str2)) {
            if (WebComponentsConstants.BBA_REQUEST_AUTH_TOKEN.equalsIgnoreCase(str)) {
                requestAuthToken(true);
                return;
            } else if (StringUtils.safeToLowerCase(str).startsWith(WebComponentsConstants.BBA_RESULT) && handleResult(str)) {
                return;
            }
        }
        super.processJavaScriptMessage(str, str2);
    }

    /* access modifiers changed from: protected */
    public boolean shouldSetStateToLoadedWhenPageLoadFinished() {
        return false;
    }
}
