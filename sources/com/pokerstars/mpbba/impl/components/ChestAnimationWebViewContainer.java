package com.pokerstars.mpbba.impl.components;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.pokerstars.mpbba.impl.components.BaseWebViewContainer;
import com.pokerstars.mpbba.impl.utils.Notifications;
import com.pokerstars.mpsrv.Error;
import com.pokerstars.mpsrv.PYRWebTokenType;
import com.pokerstars.mpsrv.UrlResolver;
import com.pokerstars.mpsrv.api.StringUtils;

public class ChestAnimationWebViewContainer extends BaseWebViewContainer {
    private static final String CHEST_ANIMATION_TAG = "starsrewards_chest";
    private static final String CHEST_ASSETS = "chest_assets";
    private String assetUrl;
    private AssetUrlResolver assetUrlResolver = new AssetUrlResolver(this);
    private final String chestId;

    private static class AssetUrlResolver extends BaseWebViewContainer.UrlResolverListener {
        private AssetUrlResolver(BaseWebViewContainer baseWebViewContainer) {
            super(baseWebViewContainer);
        }

        public void onUrlResolved(long j10, @NonNull String str) {
            ChestAnimationWebViewContainer chestAnimationWebViewContainer;
            if (j10 == this.urlResolverRequestId && (chestAnimationWebViewContainer = (ChestAnimationWebViewContainer) this.container.get()) != null) {
                chestAnimationWebViewContainer.onAssetRequest(str);
            }
        }

        public void onUrlResolvedError(Error error) {
            ChestAnimationWebViewContainer chestAnimationWebViewContainer;
            if (error.getRequestId() == this.urlResolverRequestId && (chestAnimationWebViewContainer = (ChestAnimationWebViewContainer) this.container.get()) != null) {
                chestAnimationWebViewContainer.webLog(false, "AssetUrlResolver.onUrlResolvedError()", " Error: " + error.getErrStr());
                chestAnimationWebViewContainer.onAssetRequest("");
            }
        }
    }

    protected ChestAnimationWebViewContainer(@Nullable String str) {
        this.chestId = str;
    }

    public static ChestAnimationWebViewContainer getChestAnimationWebViewContainer(@Nullable String str) {
        return new ChestAnimationWebViewContainer(str);
    }

    /* access modifiers changed from: private */
    public void onAssetRequest(String str) {
        this.assetUrl = str;
        loadUrl();
    }

    /* access modifiers changed from: protected */
    public boolean closeOnBackPressed() {
        return true;
    }

    public void destroyContainer() {
        AssetUrlResolver assetUrlResolver2 = this.assetUrlResolver;
        if (assetUrlResolver2 != null) {
            assetUrlResolver2.delete();
            this.assetUrlResolver = null;
        }
    }

    public PYRWebTokenType getTokenType() {
        return PYRWebTokenType.PYRT_RationalWebServices;
    }

    /* access modifiers changed from: protected */
    public String getWebTag() {
        String str;
        if (TextUtils.isEmpty(this.assetUrl)) {
            str = "";
        } else {
            str = String.format(WebComponentsConstants.CHEST_ASSET_PARAM_FORMAT, new Object[]{Uri.encode(this.assetUrl)});
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(CHEST_ANIMATION_TAG);
        boolean z10 = !TextUtils.isEmpty(this.chestId);
        boolean z11 = !TextUtils.isEmpty(str);
        if (z11 || z10) {
            sb2.append("?");
            if (z10) {
                sb2.append(String.format(WebComponentsConstants.CHEST_ID_TAG_FORMAT, new Object[]{this.chestId}));
                if (z11) {
                    sb2.append("&");
                }
            }
            if (z11) {
                sb2.append(str);
            }
        }
        return sb2.toString();
    }

    public boolean loadInitialURLWithToken() {
        return true;
    }

    public void loadUrl() {
        if (this.assetUrl == null) {
            showLoadingView();
            this.assetUrlResolver.urlResolverRequestId = UrlResolver.resolveUrl(CHEST_ASSETS);
            return;
        }
        super.loadUrl();
    }

    /* access modifiers changed from: protected */
    public void processJavaScriptMessage(@NonNull String str, @NonNull String str2) {
        if (isValidJScriptMsgHandler(str2)) {
            if (WebComponentsConstants.FORM_REAL_MONEY.equalsIgnoreCase(str)) {
                closeWebScreen();
                notifyPresentationRequest(Notifications.PresentationActions.WEB_RMF, (Bundle) null, false);
                return;
            } else if (WebComponentsConstants.GAME_READY_FOR_USER_INTERACTION.equalsIgnoreCase(str)) {
                handleLoadingOff();
                return;
            } else if (StringUtils.safeToLowerCase(str).startsWith(WebComponentsConstants.GAME)) {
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
