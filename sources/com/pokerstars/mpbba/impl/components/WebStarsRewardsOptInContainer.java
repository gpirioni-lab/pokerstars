package com.pokerstars.mpbba.impl.components;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.pokerstars.mpsrv.Authentication;
import com.pokerstars.mpsrv.Authorization;
import com.pokerstars.mpsrv.Error;
import com.pokerstars.mpsrv.PYRRewardType;
import com.pokerstars.mpsrv.PYRStarsRewardStatus;
import com.pokerstars.mpsrv.api.StringUtils;
import java.lang.ref.WeakReference;
import java.util.Locale;

public class WebStarsRewardsOptInContainer extends BaseWebViewContainer {
    protected long authRequestId;
    protected Authentication.Listener authenticationListener = new AuthenticationListener();

    private static class AuthenticationListener extends Authentication.Listener {
        final WeakReference<WebStarsRewardsOptInContainer> containerWeakReference;

        private AuthenticationListener(WebStarsRewardsOptInContainer webStarsRewardsOptInContainer) {
            this.containerWeakReference = new WeakReference<>(webStarsRewardsOptInContainer);
        }

        public void onStarsRewardOptIn(long j10) {
            WebStarsRewardsOptInContainer webStarsRewardsOptInContainer = this.containerWeakReference.get();
            if (webStarsRewardsOptInContainer != null && webStarsRewardsOptInContainer.getAuthRequestId() == j10) {
                webStarsRewardsOptInContainer.executeStarsRewardOptInCommand((Error) null);
            }
        }

        public void onStarsRewardOptInError(@NonNull Error error) {
            WebStarsRewardsOptInContainer webStarsRewardsOptInContainer = this.containerWeakReference.get();
            if (webStarsRewardsOptInContainer != null && webStarsRewardsOptInContainer.getAuthRequestId() == error.getRequestId()) {
                webStarsRewardsOptInContainer.executeStarsRewardOptInCommand(error);
            }
        }
    }

    /* access modifiers changed from: private */
    public long getAuthRequestId() {
        return this.authRequestId;
    }

    /* access modifiers changed from: protected */
    public boolean closeOnBackPressed() {
        return true;
    }

    /* access modifiers changed from: protected */
    public void didFinishNavigation() {
        super.didFinishNavigation();
        hideLoadingView();
    }

    /* access modifiers changed from: protected */
    public void executeStarsRewardOptInCommand(@Nullable Error error) {
        short s10;
        if (error != null) {
            s10 = error.getErrCode();
        } else {
            s10 = 0;
        }
        executeCommand(String.format(Locale.US, WebComponentsConstants.OPT_IN_RESULT_COMMAND_FORMAT, new Object[]{Integer.valueOf(s10)}));
    }

    /* access modifiers changed from: protected */
    @Nullable
    public String getWebTag() {
        return "starsrewards_optin";
    }

    /* access modifiers changed from: protected */
    public void optIn() {
        if (Authorization.getRewardType() == PYRRewardType.PYRRT_Stars && Authentication.getStarsRewardInfo().getStarsRewardStatus() == PYRStarsRewardStatus.PYRRS_NotOptedIn) {
            this.authRequestId = Authentication.starsRewardsOptIn(true);
        }
    }

    /* access modifiers changed from: protected */
    public void processJavaScriptMessage(@NonNull String str, @NonNull String str2) {
        if (isValidJScriptMsgHandler(str2)) {
            if (WebComponentsConstants.OPTIN.equalsIgnoreCase(StringUtils.safeToLowerCase(str))) {
                optIn();
                return;
            } else if (WebComponentsConstants.READY_FOR_USER_INTERACTION.equalsIgnoreCase(str)) {
                handleLoadingOff();
                return;
            } else if ("close".equalsIgnoreCase(str)) {
                closeWebScreen();
                return;
            }
        }
        super.processJavaScriptMessage(str, str2);
    }
}
