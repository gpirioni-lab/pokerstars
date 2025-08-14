package com.pokerstars.mpbba.impl.components;

import android.os.Bundle;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.pokerstars.mpbba.api.PlatformApplication;
import com.pokerstars.mpbba.api.components.WebComponentsEnums;
import com.pokerstars.mpbba.api.components.starsweb.GooglePayModule;
import com.pokerstars.mpbba.api.components.starsweb.PlaidModule;
import com.pokerstars.mpbba.impl.components.BaseWebViewContainer;
import com.pokerstars.mpbba.impl.components.WebViewScreenUtils;
import com.pokerstars.mpbba.impl.utils.LogUtils;
import com.pokerstars.mpbba.impl.utils.Notifications;
import com.pokerstars.mpsrv.Authentication;
import com.pokerstars.mpsrv.Authorization;
import com.pokerstars.mpsrv.Configuration;
import com.pokerstars.mpsrv.PYRWebTokenType;
import com.pokerstars.mpsrv.SrvDelegate;
import com.pokerstars.mpsrv.api.StringUtils;
import com.pokerstars.mpsrv.impl.Log;

public class CashierWebViewContainer extends StarsWebViewContainer {
    public static final int LENGTH_OF_YYYYMMDD = 8;
    private int dayOfBirth;
    protected boolean duringRedirect = false;
    protected WebComponentsEnums.WebCashierMode mode;
    private int monthOfBirth;
    private boolean useUrlOnFirstLoad = false;
    protected String webCashierParams;
    private int yearOfBirth;

    public static CashierWebViewContainer getCashierWebViewContainer(@NonNull WebComponentsEnums.WebCashierMode webCashierMode, @Nullable String str, @Nullable String str2) {
        CashierWebViewContainer cashierWebViewContainer = new CashierWebViewContainer();
        cashierWebViewContainer.mode = webCashierMode;
        cashierWebViewContainer.webCashierParams = str;
        if (str2 != null) {
            cashierWebViewContainer.useUrlOnFirstLoad = true;
            cashierWebViewContainer.setBaseUrl(str2);
        }
        return cashierWebViewContainer;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0009, code lost:
        r0 = r3.monthOfBirth;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean isDateOfBirthValid() {
        /*
            r3 = this;
            int r0 = r3.dayOfBirth
            r1 = 1
            if (r0 < r1) goto L_0x0018
            r2 = 31
            if (r0 > r2) goto L_0x0018
            int r0 = r3.monthOfBirth
            if (r0 < r1) goto L_0x0018
            r2 = 12
            if (r0 > r2) goto L_0x0018
            int r0 = r3.yearOfBirth
            r2 = 1900(0x76c, float:2.662E-42)
            if (r0 < r2) goto L_0x0018
            goto L_0x0019
        L_0x0018:
            r1 = 0
        L_0x0019:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.mpbba.impl.components.CashierWebViewContainer.isDateOfBirthValid():boolean");
    }

    private void parseDateOfBirth(WebViewScreenUtils.UriDetails uriDetails) {
        this.yearOfBirth = 0;
        this.monthOfBirth = 0;
        this.dayOfBirth = 0;
        if (uriDetails.path.length() >= 12) {
            try {
                this.yearOfBirth = Integer.parseInt(uriDetails.path.substring(4, 8));
                this.monthOfBirth = Integer.parseInt(uriDetails.path.substring(8, 10));
                this.dayOfBirth = Integer.parseInt(uriDetails.path.substring(10, 12));
            } catch (NumberFormatException e10) {
                this.yearOfBirth = 0;
                this.monthOfBirth = 0;
                this.dayOfBirth = 0;
                LogUtils.logExceptionWithMessage(false, "Wrong date of birth format", e10);
            }
        }
        if (!isDateOfBirthValid()) {
            Log.Level level = Log.Level.FAIL;
            Log.log(level, "WVL", "Wrong date of birth format " + uriDetails.path, new Object[0]);
        }
    }

    private void relogin() {
        if (!Authorization.hasLoginDateOfBirthExtra() || !isDateOfBirthValid()) {
            Authentication.relogin();
        } else {
            Authentication.reloginWithExtra(this.yearOfBirth, this.monthOfBirth, this.dayOfBirth);
        }
    }

    public boolean closeOnNonLoggedInResume() {
        return true;
    }

    /* access modifiers changed from: protected */
    public String composeAuthTokenCommand(String str) {
        return String.format("ps.adapt.getAppRef().login(%s)", new Object[]{str});
    }

    /* access modifiers changed from: protected */
    public void didFinishNavigation() {
        super.didFinishNavigation();
        requestAuthToken(false);
    }

    @NonNull
    public String getScreenName() {
        return this.mode.getScreenName();
    }

    public PYRWebTokenType getTokenType() {
        return PYRWebTokenType.PYRT_RationalWebServices;
    }

    /* access modifiers changed from: protected */
    public String getWebTag() {
        WebComponentsEnums.WebCashierMode webCashierMode;
        if (this.useUrlOnFirstLoad || (webCashierMode = this.mode) == null) {
            return null;
        }
        String token = webCashierMode.getToken();
        String str = this.webCashierParams;
        if (str == null || str.length() == 0) {
            return token;
        }
        return token + "?" + this.webCashierParams;
    }

    /* access modifiers changed from: protected */
    public void handleLoadingOff() {
        Fragment fragment = getFragment();
        if (fragment instanceof BaseWebScreen) {
            ((BaseWebScreen) fragment).setBgColor(0);
        }
        super.handleLoadingOff();
    }

    /* access modifiers changed from: protected */
    public void initStarsWebModules() {
        super.initStarsWebModules();
        addStarsWebModule(new GooglePayModule());
        SrvDelegate srvDelegate = PlatformApplication.getInstance().getSrvDelegate();
        if (srvDelegate != null && srvDelegate.getAppCfgBool("plaid.cashier2.on", false)) {
            addStarsWebModule(new PlaidModule());
        }
    }

    public void login(@NonNull String str) {
        super.login(BaseWebViewContainer.addValuesToParams(str, new Pair(WebComponentsConstants.IDSCAN_CAMERA_SUPPORTED, String.valueOf(false))));
    }

    /* access modifiers changed from: protected */
    public boolean processURL(WebViewScreenUtils.UriDetails uriDetails) {
        if (uriDetails == null) {
            return false;
        }
        if (Configuration.isApplicationScheme(uriDetails.scheme)) {
            if (WebComponentsConstants.CLOSE_WC2.equalsIgnoreCase(uriDetails.host)) {
                closeWebScreen();
                return true;
            } else if (WebComponentsConstants.RECONNECT.equalsIgnoreCase(uriDetails.host)) {
                relogin();
                return true;
            } else if (WebComponentsConstants.RECONNECT_CLOSE.equalsIgnoreCase(uriDetails.host)) {
                closeWebScreen();
                relogin();
                return true;
            } else {
                if (WebComponentsConstants.CASHIER.equalsIgnoreCase(uriDetails.host)) {
                    if (WebComponentsConstants.LOADING_OFF.equalsIgnoreCase(uriDetails.path)) {
                        handleLoadingOff();
                        return true;
                    } else if (WebComponentsConstants.LOADING_ON.equalsIgnoreCase(uriDetails.path)) {
                        showLoadingView();
                        return true;
                    } else if (WebComponentsConstants.REQUEST_AUTH_TOKEN.equalsIgnoreCase(uriDetails.path)) {
                        requestAuthToken(true);
                        return true;
                    } else if (WebComponentsConstants.SHOW_DEPOSIT_LIMIT_DLG.equalsIgnoreCase(uriDetails.path)) {
                        notifyPresentationRequest(Notifications.PresentationActions.DEPOSIT_LIMIT, (Bundle) null, true);
                        return true;
                    } else if ("open".equalsIgnoreCase(uriDetails.path)) {
                        if (this.webView != null) {
                            recreateWebView();
                            closeWebScreen();
                            Bundle bundle = new Bundle();
                            Notifications.addParamsToBundle(bundle, uriDetails.query);
                            notifyPresentationRequest(Notifications.PresentationActions.OPEN_CASHIER, bundle, false);
                        }
                        return true;
                    } else if (WebComponentsConstants.RMF_COMPLETED.equalsIgnoreCase(uriDetails.path)) {
                        BaseWebViewContainer.requestUserInfo(true);
                        return true;
                    } else if (WebComponentsConstants.DEPOSIT.equalsIgnoreCase(uriDetails.path)) {
                        closeWebScreen();
                        notifyPresentationRequest(Notifications.PresentationActions.CASHIER_DEPOSIT, (Bundle) null, false);
                        return true;
                    } else {
                        String str = uriDetails.path;
                        if (str != null) {
                            String safeToLowerCase = StringUtils.safeToLowerCase(str);
                            if (safeToLowerCase.startsWith(WebComponentsConstants.DATE_OF_BIRTH)) {
                                parseDateOfBirth(uriDetails);
                                return true;
                            } else if (safeToLowerCase.startsWith(WebComponentsConstants.BEFORE_REDIRECT)) {
                                this.duringRedirect = true;
                                if (safeToLowerCase.contains("close-button") && this.mode != WebComponentsEnums.WebCashierMode.RM_FORM) {
                                    Fragment fragment = getFragment();
                                    if (fragment instanceof BaseWebScreen) {
                                        ((BaseWebScreen) fragment).showOverlayCloseButton();
                                    }
                                }
                                setWebViewBgColor(-1);
                                return true;
                            } else if (safeToLowerCase.startsWith(WebComponentsConstants.AFTER_REDIRECT) || safeToLowerCase.startsWith(WebComponentsConstants.REMOVE_CLOSE_BUTTON)) {
                                this.duringRedirect = false;
                                setWebViewBgColor(0);
                                Fragment fragment2 = getFragment();
                                if (fragment2 instanceof BaseWebScreen) {
                                    ((BaseWebScreen) fragment2).hideOverlayCloseButton();
                                }
                                return true;
                            }
                        }
                    }
                }
                if (WebComponentsConstants.NETVERIFY.equalsIgnoreCase(uriDetails.host)) {
                    return true;
                }
                if ("logout".equalsIgnoreCase(uriDetails.host)) {
                    closeWebScreen();
                    Authentication.requestLogout(true);
                    return true;
                } else if (WebComponentsConstants.REQUEST_USER_INFO.equals(uriDetails.host)) {
                    Authentication.requestUserInfo(true);
                    return true;
                } else if (WebComponentsConstants.SET_SIZE.equals(uriDetails.host)) {
                    handleSetSize(WebViewScreenUtils.splitPath(uriDetails.path), 0);
                    return true;
                } else if (WebComponentsConstants.EMAIL_VERIFICATION.equals(uriDetails.host)) {
                    closeWebScreen();
                    recreateWebView();
                    notifyPresentationRequest(Notifications.PresentationActions.VERIFY_EMAIL, (Bundle) null, false);
                    return true;
                }
            }
        }
        if (!WebComponentsConstants.BRAND_AGNOSTIC_SCHEME.equalsIgnoreCase(uriDetails.scheme) || !"close".equalsIgnoreCase(uriDetails.host)) {
            return super.processURL(uriDetails);
        }
        executeCommand(WebComponentsConstants.REQUIRE_CLOSE_COMMAND);
        return true;
    }

    public boolean shouldClose() {
        if (getState() != BaseWebViewContainer.State.LOADED || this.duringRedirect) {
            return true;
        }
        executeCommand(WebComponentsConstants.REQUIRE_CLOSE_COMMAND);
        return false;
    }

    /* access modifiers changed from: protected */
    public boolean shouldSetStateToLoadedWhenPageLoadFinished() {
        return false;
    }

    /* access modifiers changed from: protected */
    public boolean webTokenUpdateWithAuthParamsRequired() {
        return true;
    }
}
