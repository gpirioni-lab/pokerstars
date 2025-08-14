package com.pokerstars.mpbba.impl.components;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.pokerstars.mpbba.api.PlatformApplication;
import com.pokerstars.mpbba.api.components.WebComponentsEnums;
import com.pokerstars.mpsrv.Authentication;
import com.pokerstars.mpsrv.Authorization;
import com.pokerstars.mpsrv.PYRSWClientSWFlags;
import com.pokerstars.mpsrv.PYRWebTokenType;
import com.pokerstars.mpsrv.SrvDelegate;

public class StarsWebAccountManagementContainer extends StarsWebViewContainer {
    private final long dialogFlagsBitMap;
    private boolean forceClosed = false;
    private boolean isLoggingOut = false;
    private final boolean isWebViewAuth;
    @NonNull
    private final WebComponentsEnums.WebRamMode mode;
    @NonNull
    private final String path;
    @Nullable
    private final String payload;
    private boolean resumeLogout;

    public StarsWebAccountManagementContainer(@NonNull WebComponentsEnums.WebRamMode webRamMode, @NonNull String str, long j10, @Nullable String str2, boolean z10, boolean z11, int i10, boolean z12) {
        this.path = str;
        this.dialogFlagsBitMap = j10;
        this.payload = str2;
        this.isWebViewAuth = z10;
        this.mode = webRamMode;
        this.resumeLogout = z12;
        this.screenLoadedDismissalDelayed = z11;
        this.screenLoadedDismissalDelay = i10;
    }

    public static StarsWebAccountManagementContainer getAccountManagementContainer(@NonNull WebComponentsEnums.WebRamMode webRamMode, @NonNull String str, long j10, @Nullable String str2, boolean z10, boolean z11, int i10, boolean z12) {
        return new StarsWebAccountManagementContainer(webRamMode, str, j10, str2, z10, z11, i10, z12);
    }

    /* access modifiers changed from: protected */
    public boolean addMinimalAuthModule() {
        return true;
    }

    public void closeWebScreen() {
        updatedStateOnClose(!this.forceClosed);
        super.closeWebScreen();
    }

    public void forceCloseWebScreen() {
        this.forceClosed = true;
        super.forceCloseWebScreen();
    }

    /* access modifiers changed from: protected */
    @Nullable
    public String getPayload() {
        return this.payload;
    }

    public PYRWebTokenType getTokenType() {
        return this.isWebViewAuth ? PYRWebTokenType.PYRT_RationalWebServices : PYRWebTokenType.PYRT_None;
    }

    /* access modifiers changed from: protected */
    public String getWebTag() {
        return "stars_web?path=" + this.path;
    }

    /* access modifiers changed from: protected */
    public boolean isScreenLoadedOnBridgeReady() {
        SrvDelegate srvDelegate = PlatformApplication.getInstance().getSrvDelegate();
        if (srvDelegate != null) {
            return srvDelegate.getAppCfgBool("ram2.defaultRule.loadScreenOnBridgeReady", false);
        }
        return true;
    }

    /* access modifiers changed from: protected */
    public void requestLogoutIfNeeded(boolean z10) {
        if (this.resumeLogout) {
            this.isLoggingOut = true;
            Authentication.resumeLogout();
        } else if (Authorization.hasSWClientFlag(PYRSWClientSWFlags.PYRSWC_Logout, this.dialogFlagsBitMap) || (!z10 && Authorization.hasSWClientFlag(PYRSWClientSWFlags.PYRSWC_LogoutPlayerIfNotLoaded, this.dialogFlagsBitMap))) {
            this.isLoggingOut = true;
            Authentication.requestLogout(false);
        }
    }

    /* access modifiers changed from: protected */
    public void requestUserInfoIfNeeded() {
        Fragment fragment = getFragment();
        if (this.mode == WebComponentsEnums.WebRamMode.OCCUPATION || ((fragment instanceof WebRamFragmentImpl) && ((WebRamFragmentImpl) fragment).hasRamOnCloseAction(WebComponentsEnums.RamOnCloseActions.UPDATE_USER_INFO))) {
            BaseWebViewContainer.requestUserInfo(true);
        }
    }

    public boolean shouldClose() {
        boolean shouldClose = super.shouldClose();
        if (shouldClose) {
            updatedStateOnClose(false);
        }
        return shouldClose;
    }

    public void updatedStateOnClose(boolean z10) {
        requestLogoutIfNeeded(z10);
        if (!this.isLoggingOut) {
            requestUserInfoIfNeeded();
        }
    }
}
