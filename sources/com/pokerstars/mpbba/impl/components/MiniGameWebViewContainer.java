package com.pokerstars.mpbba.impl.components;

import androidx.annotation.NonNull;
import com.pokerstars.mpsrv.Configuration;
import com.pokerstars.mpsrv.PYRWebTokenType;

public class MiniGameWebViewContainer extends BaseWebViewContainer {
    private final String tag;

    protected MiniGameWebViewContainer(@NonNull String str) {
        this.tag = str;
    }

    public static MiniGameWebViewContainer getMiniGameWebViewContainer(@NonNull String str) {
        return new MiniGameWebViewContainer(str);
    }

    private void setSound(boolean z10) {
        executeCommand(z10 ? WebComponentsConstants.UNMUTE_WEB_APP : WebComponentsConstants.MUTE_WEB_APP);
    }

    /* access modifiers changed from: protected */
    public boolean closeOnBackPressed() {
        return true;
    }

    public PYRWebTokenType getTokenType() {
        return PYRWebTokenType.PYRT_RationalWebServices;
    }

    /* access modifiers changed from: protected */
    public String getWebTag() {
        return this.tag;
    }

    public boolean loadInitialURLWithToken() {
        return true;
    }

    public void onPause() {
        executeCommand(WebComponentsConstants.PAUSE_WEB_APP);
        super.onPause();
    }

    public void onResume() {
        super.onResume();
        executeCommand(WebComponentsConstants.RESUME_WEB_APP);
    }

    public void onSoundSettingUpdated(boolean z10) {
        super.onSoundSettingUpdated(z10);
        setSound(z10);
    }

    /* access modifiers changed from: protected */
    public void processJavaScriptMessage(@NonNull String str, @NonNull String str2) {
        if (!isValidJScriptMsgHandler(str2) || !WebComponentsConstants.GAME_READY_FOR_USER_INTERACTION.equalsIgnoreCase(str)) {
            super.processJavaScriptMessage(str, str2);
            return;
        }
        setSound(Configuration.isSoundOn());
        handleLoadingOff();
    }

    /* access modifiers changed from: protected */
    public boolean shouldSetStateToLoadedWhenPageLoadFinished() {
        return false;
    }
}
