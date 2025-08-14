package com.pokerstars.mpbba.impl.components;

import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.pokerstars.mpbba.impl.components.WebViewScreenUtils;
import com.pokerstars.mpsrv.Authentication;
import com.pokerstars.mpsrv.Authorization;
import com.pokerstars.mpsrv.Configuration;
import com.pokerstars.mpsrv.PYRWebTokenType;
import com.pokerstars.mpsrv.UserInfo;

public class ContactSupportWebViewContainer extends BaseWebViewContainer {
    private static final String CONTACT_SUPPORT_RD_TAG = "contact-support-rd";
    private String params;
    private UserInfo userInfo;

    protected ContactSupportWebViewContainer() {
        BaseWebViewContainer.requestUserInfo(false);
    }

    public static ContactSupportWebViewContainer getContactSupportWebViewContainer(String str) {
        ContactSupportWebViewContainer contactSupportWebViewContainer = new ContactSupportWebViewContainer();
        contactSupportWebViewContainer.params = str;
        return contactSupportWebViewContainer;
    }

    /* access modifiers changed from: protected */
    public String composeAuthTokenCommand(String str) {
        return String.format(WebComponentsConstants.AUTH_COMMAND_FORMAT, new Object[]{str});
    }

    /* access modifiers changed from: protected */
    public void didFinishNavigation() {
        super.didFinishNavigation();
        hideLoadingView();
    }

    public PYRWebTokenType getTokenType() {
        return Authentication.isLoggedIn() ? PYRWebTokenType.PYRT_RationalWebServices : PYRWebTokenType.PYRT_None;
    }

    /* access modifiers changed from: protected */
    public String getWebTag() {
        if (!TextUtils.isEmpty(this.params)) {
            return this.params;
        }
        return CONTACT_SUPPORT_RD_TAG;
    }

    public boolean loadInitialURLWithToken() {
        return Authentication.isLoggedIn();
    }

    /* access modifiers changed from: protected */
    public void onUserInfoUpdated(long j10, UserInfo userInfo2) {
        this.userInfo = userInfo2;
    }

    /* access modifiers changed from: protected */
    public void processJavaScriptMessage(@NonNull String str, @NonNull String str2) {
        if (!isValidJScriptMsgHandler(str2) || !WebComponentsConstants.BBA_REQUEST_AUTH_TOKEN.equalsIgnoreCase(str)) {
            super.processJavaScriptMessage(str, str2);
        } else {
            requestAuthToken(true);
        }
    }

    /* access modifiers changed from: protected */
    public boolean processURL(WebViewScreenUtils.UriDetails uriDetails) {
        UserInfo userInfo2;
        if (!Configuration.isApplicationScheme(uriDetails.scheme) || !"support".equalsIgnoreCase(uriDetails.host) || !"close".equalsIgnoreCase(uriDetails.path)) {
            return super.processURL(uriDetails);
        }
        closeWebScreen();
        if (Authentication.isLoggedIn() && !Authorization.isNewUkAgeVerificationFlowDisabled() && (userInfo2 = this.userInfo) != null && !userInfo2.getIsAgeVerified()) {
            Authentication.requestLogout(true);
        }
        return true;
    }

    public void setUrl(String str) {
        if (str != null) {
            str = str + "&androidversion=" + Build.VERSION.RELEASE;
        }
        super.setUrl(str);
    }
}
