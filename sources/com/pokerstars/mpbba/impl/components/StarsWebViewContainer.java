package com.pokerstars.mpbba.impl.components;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.pokerstars.mpbba.api.PlatformApplication;
import com.pokerstars.mpbba.api.components.starsweb.AppModule;
import com.pokerstars.mpbba.api.components.starsweb.AuthModule;
import com.pokerstars.mpbba.api.components.starsweb.ClientUtilsModule;
import com.pokerstars.mpbba.api.components.starsweb.MinimalAuthModule;
import com.pokerstars.mpbba.api.components.starsweb.MitIdModule;
import com.pokerstars.mpbba.api.components.starsweb.ModelNames;
import com.pokerstars.mpbba.api.components.starsweb.SoundModule;
import com.pokerstars.mpbba.api.components.starsweb.StarsWebModule;
import com.pokerstars.mpbba.api.components.starsweb.StarsWebRootModule;
import com.pokerstars.mpbba.impl.PlatformApplicationImpl;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import com.pokerstars.mpbba.impl.utils.LogUtils;
import com.pokerstars.mpbba.impl.utils.MiniGamesUtils;
import com.pokerstars.mpbba.impl.utils.Notifications;
import com.pokerstars.mpbba.impl.utils.ResourcesUtils;
import com.pokerstars.mpbba.mpbbaConstants;
import com.pokerstars.mpsrv.Configuration;
import com.pokerstars.mpsrv.PYRWebTokenType;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.net.URLDecoder;
import java.util.HashMap;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

public class StarsWebViewContainer extends BaseWebViewContainer {
    public static final String INIT_STARS_WEB = "initStarsWeb";
    private static final String STARS_WEB_JS_API_FILENAME = "starsweb_api.js";
    /* access modifiers changed from: private */
    public static String starsWebJavaInitScriptFile;
    private boolean authUpdated = false;
    private boolean authenticatedContainer = false;
    private final HashMap<String, ExternalSchemeData> externalSchemeDataMap = new HashMap<>();
    private final ResourcesUtils.FileReaderListener fileReaderListener = new ResourcesUtils.FileReaderListener() {
        public void onError(Exception exc) {
            StarsWebViewContainer.this.webLog(true, "readAssetFile()", exc.getMessage());
        }

        public void onResult(String str) {
            StarsWebViewContainer.starsWebJavaInitScriptFile = str;
        }
    };
    private boolean readySent = false;
    protected int screenLoadedDismissalDelay = 0;
    protected boolean screenLoadedDismissalDelayed = false;
    private final HashMap<String, StarsWebModule> starsWebModuleMap = new HashMap<>();
    private String webTag;

    public static class ExternalSchemeData {
        /* access modifiers changed from: private */
        @NonNull
        public final String errorMessage;
        /* access modifiers changed from: private */
        @Nullable
        public final String fallbackUrl;

        public ExternalSchemeData(@NonNull String str, @Nullable String str2) {
            this.errorMessage = str;
            this.fallbackUrl = str2;
        }
    }

    private static Runnable createDelayedDismissalRunnable(WeakReference<StarsWebViewContainer> weakReference) {
        return new g0(weakReference);
    }

    @Nullable
    private ClientUtilsModule getClientUtilsModule() {
        StarsWebModule starsWebModule = getStarsWebModules().get(ModelNames.clientUtils);
        if (starsWebModule instanceof ClientUtilsModule) {
            return (ClientUtilsModule) starsWebModule;
        }
        return null;
    }

    public static StarsWebViewContainer getStarsWebViewContainer() {
        return new StarsWebViewContainer();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$createDelayedDismissalRunnable$0(WeakReference weakReference) {
        StarsWebViewContainer starsWebViewContainer = (StarsWebViewContainer) weakReference.get();
        if (starsWebViewContainer != null && starsWebViewContainer.isLoadingViewVisible) {
            starsWebViewContainer.handleLoadingOff();
        }
    }

    private void updateAuthFunction(@NonNull String str, @NonNull String str2, @NonNull String str3) {
        AuthModule authModule = getAuthModule();
        if (authModule != null) {
            authModule.updateAuthToken(str, str2, str3, true);
        }
    }

    /* access modifiers changed from: protected */
    public boolean addMinimalAuthModule() {
        return false;
    }

    /* access modifiers changed from: protected */
    public void addStarsWebModule(@NonNull StarsWebModule starsWebModule) {
        starsWebModule.setWebContainer(this);
        starsWebModule.createModule();
        this.starsWebModuleMap.put(starsWebModule.objectName(), starsWebModule);
    }

    /* access modifiers changed from: protected */
    @NonNull
    public JSONObject addValueToJsonObject(@NonNull JSONObject jSONObject, @NonNull String str, @NonNull String str2) {
        try {
            jSONObject.put(str, str2);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public void connectScreen(@NonNull WebComponentVisualInterface webComponentVisualInterface) {
        Context visualInterfaceContext;
        super.connectScreen(webComponentVisualInterface);
        if (starsWebJavaInitScriptFile == null && (visualInterfaceContext = webComponentVisualInterface.getVisualInterfaceContext()) != null) {
            ResourcesUtils.readAssetFile(visualInterfaceContext, STARS_WEB_JS_API_FILENAME, this.fileReaderListener);
        }
    }

    /* access modifiers changed from: protected */
    public void createJsObjectInterfaces() {
        super.createJsObjectInterfaces();
        addJsObjectInterface(WebComponentsConstants.ENCODED_STARS);
    }

    /* access modifiers changed from: protected */
    @NonNull
    public JSONObject createSimpleJsonObject(@NonNull String str, @NonNull String str2) {
        return addValueToJsonObject(new JSONObject(), str, str2);
    }

    public void destroyContainer() {
        for (StarsWebModule destroy : getStarsWebModules().values()) {
            destroy.destroy();
        }
        this.starsWebModuleMap.clear();
        super.destroyContainer();
    }

    /* access modifiers changed from: protected */
    public void didFinishNavigation() {
        super.didFinishNavigation();
        this.readySent = false;
        this.authUpdated = false;
        injectClientJavaScriptCode(starsWebJavaInitScriptFile);
        ClientUtilsModule clientUtilsModule = getClientUtilsModule();
        if (clientUtilsModule != null) {
            clientUtilsModule.enableForceClose();
        }
    }

    /* access modifiers changed from: protected */
    public void dispatchEventToStars(@NonNull String str) {
        dispatchEventToStars(str, (String) null);
    }

    /* access modifiers changed from: protected */
    @Nullable
    public AppModule getAppModule() {
        StarsWebModule starsWebModule = getStarsWebModules().get(ModelNames.app);
        if (starsWebModule instanceof AppModule) {
            return (AppModule) starsWebModule;
        }
        return null;
    }

    /* access modifiers changed from: protected */
    @Nullable
    public AuthModule getAuthModule() {
        StarsWebModule starsWebModule = getStarsWebModules().get(ModelNames.auth);
        if (starsWebModule instanceof AuthModule) {
            return (AuthModule) starsWebModule;
        }
        return null;
    }

    /* access modifiers changed from: protected */
    @NonNull
    public StringBuilder getInitStarsWebCommands() {
        StringBuilder sb2 = new StringBuilder();
        for (StarsWebModule initStarsWebCommands : getStarsWebModules().values()) {
            sb2.append(initStarsWebCommands.getInitStarsWebCommands());
        }
        return sb2;
    }

    /* access modifiers changed from: protected */
    @Nullable
    public MitIdModule getMitIdModule() {
        StarsWebModule starsWebModule = getStarsWebModules().get(ModelNames.mitId);
        if (starsWebModule instanceof MitIdModule) {
            return (MitIdModule) starsWebModule;
        }
        return null;
    }

    /* access modifiers changed from: protected */
    @Nullable
    public String getPayload() {
        return null;
    }

    /* access modifiers changed from: protected */
    public HashMap<String, StarsWebModule> getStarsWebModules() {
        return this.starsWebModuleMap;
    }

    @Nullable
    public PYRWebTokenType getTokenType() {
        return this.authenticatedContainer ? PYRWebTokenType.PYRT_RationalWebServices : super.getTokenType();
    }

    /* access modifiers changed from: protected */
    public String getWebTag() {
        return this.webTag;
    }

    /* access modifiers changed from: protected */
    public boolean handleApplicationUrl(@NonNull Uri uri) {
        ExternalSchemeData externalSchemeData = this.externalSchemeDataMap.get(uri.getScheme());
        if (externalSchemeData == null) {
            return super.handleApplicationUrl(uri);
        }
        Fragment fragment = getFragment();
        if (PlatformApplicationImpl.getInstance().openExternalUrl(uri, false)) {
            return true;
        }
        if (this.webView != null && !TextUtils.isEmpty(externalSchemeData.fallbackUrl)) {
            this.webView.loadUrl(externalSchemeData.fallbackUrl);
        }
        Notifications.notifyShowGenericMessage((String) null, externalSchemeData.errorMessage, mpbbaConstants.PYRScreenId_Unknown, false, fragment);
        return true;
    }

    public boolean handleExecuteMessage(@NonNull List<String> list, @NonNull String str) {
        if (list.size() >= 1 && "close".equals(list.get(0))) {
            closeWebScreen();
            return true;
        } else if (WebComponentsConstants.DEPOSIT_LIMIT.equals(str)) {
            notifyPresentationRequestWithParam(Notifications.PresentationActions.DEPOSIT_LIMIT, (String) null, true);
            return true;
        } else if (WebComponentsConstants.CASHIER_HISTORY.equals(str)) {
            notifyPresentationRequestWithParam(Notifications.PresentationActions.CASHIER_HISTORY, (String) null, false);
            return true;
        } else if (list.size() < 1 || !WebComponentsConstants.ICE.equals(list.get(0))) {
            processJavaScriptMessage(str);
            return true;
        } else {
            notifyPresentationRequestWithParam(Notifications.PresentationActions.OPEN_ICE, str, false);
            return true;
        }
    }

    /* access modifiers changed from: protected */
    public void handleLogin(long j10, String str) {
        super.handleLogin(j10, str);
        requestAuthToken(false);
    }

    /* access modifiers changed from: protected */
    public void handleLogout() {
        AuthModule authModule = getAuthModule();
        if (authModule != null) {
            authModule.handleLogout();
        }
        super.handleLogout();
    }

    /* access modifiers changed from: protected */
    public void initStarsWebModules() {
        if (this.starsWebModuleMap.size() == 0) {
            addStarsWebModule(new ClientUtilsModule());
            addStarsWebModule(new AppModule());
            addStarsWebModule(new StarsWebRootModule(getPayload()));
            addStarsWebModule(new SoundModule());
            if (isAuthRequired()) {
                addStarsWebModule(new AuthModule());
            } else if (addMinimalAuthModule()) {
                addStarsWebModule(new MinimalAuthModule());
            }
            if (Configuration.withMitId()) {
                addStarsWebModule(new MitIdModule());
            }
        }
    }

    /* access modifiers changed from: protected */
    public void injectClientJavaScriptCode(@Nullable String str) {
        WebView webView = getWebView();
        if (webView != null && str != null) {
            String str2 = WebComponentsConstants.JAVASCRIPT_PREFIX + str;
            webLog(true, "injectClientJavaScriptCode()", str2);
            initStarsWebModules();
            webView.loadUrl(str2);
        }
    }

    public boolean isReadySent() {
        return this.readySent;
    }

    public boolean isResumed() {
        Fragment fragment = getFragment();
        if (fragment != null) {
            return fragment.isResumed();
        }
        return false;
    }

    /* access modifiers changed from: protected */
    public boolean isScreenLoadedOnBridgeReady() {
        return true;
    }

    public boolean isStarsWebBridgeReady() {
        return hasSupportForAuthAndNonAuthMode() || this.authUpdated || !isAuthRequired();
    }

    public boolean loadInitialURLWithToken() {
        return false;
    }

    public void navigateToPage(@NonNull String str) {
        dispatchEventToStars(WebComponentsConstants.StarsWebConstants.STARS_NAVIGATE_EVENT, str);
    }

    /* access modifiers changed from: protected */
    public void onBroadcastMessage(@NonNull String str, @Nullable Fragment fragment) {
        if (fragment == null || fragment != getFragment()) {
            dispatchEventToStars(WebComponentsConstants.StarsWebConstants.STARS_BROADCAST, createSimpleJsonObject(WebComponentsConstants.StarsWebConstants.MESSAGE, str).toString());
        }
    }

    public void onDetachFromActivity() {
        for (StarsWebModule detachFromActivity : getStarsWebModules().values()) {
            detachFromActivity.detachFromActivity();
        }
    }

    public void onInitRequest() {
        executeCommand(getInitStarsWebCommands().toString());
        requestAuthToken(false);
        updateReadyState();
    }

    /* access modifiers changed from: protected */
    public void onMitIdUpdated(@NonNull String str) {
        super.onMitIdUpdated(str);
        MitIdModule mitIdModule = getMitIdModule();
        if (mitIdModule != null) {
            mitIdModule.updateMitIdToken(str);
        }
    }

    /* access modifiers changed from: protected */
    public void onPageFinishLoadingAgain() {
        didFinishNavigation();
    }

    public void onPause() {
        super.onPause();
        dispatchEventToStars(WebComponentsConstants.StarsWebConstants.STARS_PAUSE);
    }

    public void onResume() {
        super.onResume();
        dispatchEventToStars(WebComponentsConstants.StarsWebConstants.STARS_RESUME);
        for (StarsWebModule onResume : this.starsWebModuleMap.values()) {
            onResume.onResume();
        }
    }

    /* access modifiers changed from: protected */
    public void onWebTokenUpdated(@NonNull String str, @NonNull String str2, @NonNull String str3) {
        super.onWebTokenUpdated(str, str2, str3);
        this.authUpdated = true;
        updateAuthFunction(str, str2, str3);
        updateReadyState();
    }

    /* access modifiers changed from: protected */
    public final void processJavaScriptMessage(@NonNull String str, @NonNull String str2) {
        if (isValidJScriptMsgHandler(str2) && str.length() > 0) {
            String[] splitPath = WebViewScreenUtils.splitPath(str);
            if (WebComponentsConstants.ENCODED_STARS.equals(str2)) {
                for (int i10 = 0; i10 < splitPath.length; i10++) {
                    try {
                        splitPath[i10] = URLDecoder.decode(splitPath[i10], WebComponentsConstants.UTF_8);
                    } catch (UnsupportedEncodingException e10) {
                        LogUtils.logException(false, e10);
                    }
                }
            }
            try {
                str = URLDecoder.decode(str, WebComponentsConstants.UTF_8);
            } catch (UnsupportedEncodingException e11) {
                LogUtils.logException(false, e11);
            }
            if (str.contains(WebComponentsConstants.MINI_GAMES_TICKET)) {
                String[] splitPath2 = WebViewScreenUtils.splitPath(str.substring(str.indexOf(WebComponentsConstants.MINI_GAMES_TICKET)));
                if (splitPath2.length >= 5) {
                    MiniGamesUtils.handleMiniGameTicketRequest(this, splitPath2[2], splitPath2[3], splitPath2[4]);
                    return;
                }
                return;
            } else if (processJavaScriptMessage(str, splitPath, str2)) {
                return;
            }
        }
        super.processJavaScriptMessage(str, str2);
    }

    public void registerFallbackUrlForScheme(@NonNull String str, @NonNull String str2, @Nullable String str3) {
        this.externalSchemeDataMap.put(str, new ExternalSchemeData(str2, str3));
    }

    public void setAuthenticatedContainer() {
        this.authenticatedContainer = true;
    }

    /* access modifiers changed from: protected */
    public void setLoadingViewVisible(boolean z10) {
        super.setLoadingViewVisible(z10);
        AppModule appModule = getAppModule();
        if (appModule != null) {
            appModule.updateLoading(z10);
        }
    }

    @NonNull
    public StarsWebViewContainer setWebTag(@Nullable String str) {
        this.webTag = str;
        return this;
    }

    public boolean shouldClose() {
        ClientUtilsModule clientUtilsModule;
        if (!isStarsWebBridgeReady() || (clientUtilsModule = getClientUtilsModule()) == null) {
            return true;
        }
        clientUtilsModule.sendBeforeClose();
        return false;
    }

    /* access modifiers changed from: protected */
    public void updateReadyState() {
        if (!this.readySent && isStarsWebBridgeReady()) {
            this.readySent = true;
            AppModule appModule = getAppModule();
            if (appModule != null) {
                appModule.updateReady(true);
            }
            if (!isScreenLoadedOnBridgeReady()) {
                return;
            }
            if (this.screenLoadedDismissalDelayed) {
                PlatformApplication.getInstance().postDelayed(createDelayedDismissalRunnable(new WeakReference(this)), (long) this.screenLoadedDismissalDelay);
            } else {
                handleLoadingOff();
            }
        }
    }

    /* access modifiers changed from: protected */
    public boolean webTokenUpdateRequired() {
        return true;
    }

    /* access modifiers changed from: protected */
    public boolean webTokenUpdateWithAuthParamsRequired() {
        return false;
    }

    public void dispatchEventToStars(@NonNull String str, @Nullable String str2) {
        ClientUtilsModule clientUtilsModule = getClientUtilsModule();
        if (clientUtilsModule != null) {
            clientUtilsModule.sendEventToStars(str, str2);
        }
    }

    /* access modifiers changed from: protected */
    public boolean processJavaScriptMessage(@NonNull String str, @NonNull String[] strArr, @NonNull String str2) {
        if (INIT_STARS_WEB.equals(str)) {
            onInitRequest();
            return true;
        }
        for (StarsWebModule processJavaScriptMessage : getStarsWebModules().values()) {
            if (processJavaScriptMessage.processJavaScriptMessage(str, strArr, str2)) {
                return true;
            }
        }
        return false;
    }
}
