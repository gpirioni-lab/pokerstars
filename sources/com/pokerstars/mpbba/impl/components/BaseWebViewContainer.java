package com.pokerstars.mpbba.impl.components;

import android.app.Activity;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.graphics.Paint;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Pair;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.JavascriptInterface;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.pokerstars.mpbba.api.PlatformApplication;
import com.pokerstars.mpbba.api.utils.UrlUtils;
import com.pokerstars.mpbba.impl.PlatformApplicationImpl;
import com.pokerstars.mpbba.impl.activities.BaseActivityImpl;
import com.pokerstars.mpbba.impl.components.WebComponentVisualInterface;
import com.pokerstars.mpbba.impl.components.WebViewScreenUtils;
import com.pokerstars.mpbba.impl.utils.LogUtils;
import com.pokerstars.mpbba.impl.utils.Notifications;
import com.pokerstars.mpbba.impl.utils.WebViewHelper;
import com.pokerstars.mpsrv.Authentication;
import com.pokerstars.mpsrv.Configuration;
import com.pokerstars.mpsrv.Error;
import com.pokerstars.mpsrv.PYRWebTokenType;
import com.pokerstars.mpsrv.StarsRewardInfo;
import com.pokerstars.mpsrv.UrlResolver;
import com.pokerstars.mpsrv.UserInfo;
import com.pokerstars.mpsrv.api.SrvWebViewClient;
import com.pokerstars.mpsrv.impl.Log;
import com.pokerstars.mpsrv.impl.SrvApplicationImpl;
import com.pokerstars.mpsrv.impl.WebViewUtils;
import com.pokerstars.mpsrv.mpsrvConstants;
import java.lang.ref.WeakReference;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

public class BaseWebViewContainer {
    public static final short GENERAL_ERROR_CODE = -1;
    public static final int SCROLL_BAR_DELAY_MILLIS = 1000;
    @Nullable
    private AuthenticationListener authenticationListener;
    @Nullable
    private String baseUrl;
    @Nullable
    private final Notifications.Listener broadcastMessageNotificationListener;
    private boolean depositBonusVisibility = true;
    @NonNull
    private BackButtonState forceShowLeftBackButton = BackButtonState.DEFAULT;
    private boolean isDestroyed = false;
    protected boolean isLoadingViewVisible = false;
    @Nullable
    private String lastWebTag = null;
    @Nullable
    private MutableContextWrapper mutableContextWrapper;
    @Nullable
    protected String navigatorTag = null;
    @NonNull
    private final Notifications.Listener permissionsNotificationListener;
    protected final WebComponentVisualInterface.SetSizeData setSizeData = new WebComponentVisualInterface.SetSizeData();
    protected long startLoadingTimestamp = 0;
    @NonNull
    private State state = State.NO_URL;
    @Nullable
    private UrlResolverListener urlResolverListener;
    @Nullable
    protected WebComponentVisualInterface webComponentVisualInterface;
    /* access modifiers changed from: protected */
    @Nullable
    public WebView webView;
    @Nullable
    private String webViewTitle = null;

    /* renamed from: com.pokerstars.mpbba.impl.components.BaseWebViewContainer$1  reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$pokerstars$mpbba$impl$components$BaseWebViewContainer$BackButtonState;
        static final /* synthetic */ int[] $SwitchMap$com$pokerstars$mpbba$impl$components$BaseWebViewContainer$State;

        /* JADX WARNING: Can't wrap try/catch for region: R(14:0|(2:1|2)|3|(2:5|6)|7|9|10|11|12|13|14|15|16|18) */
        /* JADX WARNING: Can't wrap try/catch for region: R(15:0|(2:1|2)|3|5|6|7|9|10|11|12|13|14|15|16|18) */
        /* JADX WARNING: Can't wrap try/catch for region: R(16:0|1|2|3|5|6|7|9|10|11|12|13|14|15|16|18) */
        /* JADX WARNING: Code restructure failed: missing block: B:19:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x002e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0038 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0043 */
        static {
            /*
                com.pokerstars.mpbba.impl.components.BaseWebViewContainer$BackButtonState[] r0 = com.pokerstars.mpbba.impl.components.BaseWebViewContainer.BackButtonState.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                $SwitchMap$com$pokerstars$mpbba$impl$components$BaseWebViewContainer$BackButtonState = r0
                r1 = 1
                com.pokerstars.mpbba.impl.components.BaseWebViewContainer$BackButtonState r2 = com.pokerstars.mpbba.impl.components.BaseWebViewContainer.BackButtonState.FORCE_VISIBLE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                r0 = 2
                int[] r2 = $SwitchMap$com$pokerstars$mpbba$impl$components$BaseWebViewContainer$BackButtonState     // Catch:{ NoSuchFieldError -> 0x001d }
                com.pokerstars.mpbba.impl.components.BaseWebViewContainer$BackButtonState r3 = com.pokerstars.mpbba.impl.components.BaseWebViewContainer.BackButtonState.DEFAULT     // Catch:{ NoSuchFieldError -> 0x001d }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2[r3] = r0     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                com.pokerstars.mpbba.impl.components.BaseWebViewContainer$State[] r2 = com.pokerstars.mpbba.impl.components.BaseWebViewContainer.State.values()
                int r2 = r2.length
                int[] r2 = new int[r2]
                $SwitchMap$com$pokerstars$mpbba$impl$components$BaseWebViewContainer$State = r2
                com.pokerstars.mpbba.impl.components.BaseWebViewContainer$State r3 = com.pokerstars.mpbba.impl.components.BaseWebViewContainer.State.LOADED     // Catch:{ NoSuchFieldError -> 0x002e }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x002e }
                r2[r3] = r1     // Catch:{ NoSuchFieldError -> 0x002e }
            L_0x002e:
                int[] r1 = $SwitchMap$com$pokerstars$mpbba$impl$components$BaseWebViewContainer$State     // Catch:{ NoSuchFieldError -> 0x0038 }
                com.pokerstars.mpbba.impl.components.BaseWebViewContainer$State r2 = com.pokerstars.mpbba.impl.components.BaseWebViewContainer.State.LOADING     // Catch:{ NoSuchFieldError -> 0x0038 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0038 }
                r1[r2] = r0     // Catch:{ NoSuchFieldError -> 0x0038 }
            L_0x0038:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$impl$components$BaseWebViewContainer$State     // Catch:{ NoSuchFieldError -> 0x0043 }
                com.pokerstars.mpbba.impl.components.BaseWebViewContainer$State r1 = com.pokerstars.mpbba.impl.components.BaseWebViewContainer.State.READY     // Catch:{ NoSuchFieldError -> 0x0043 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0043 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0043 }
            L_0x0043:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$impl$components$BaseWebViewContainer$State     // Catch:{ NoSuchFieldError -> 0x004e }
                com.pokerstars.mpbba.impl.components.BaseWebViewContainer$State r1 = com.pokerstars.mpbba.impl.components.BaseWebViewContainer.State.NO_URL     // Catch:{ NoSuchFieldError -> 0x004e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x004e }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x004e }
            L_0x004e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.mpbba.impl.components.BaseWebViewContainer.AnonymousClass1.<clinit>():void");
        }
    }

    private static class AuthenticationListener extends Authentication.Listener {
        private final WeakReference<BaseWebViewContainer> container;
        /* access modifiers changed from: private */
        public long currentWebAuthParamsRequestId;
        /* access modifiers changed from: private */
        public long currentWebTokenRequestId;

        private AuthenticationListener(BaseWebViewContainer baseWebViewContainer) {
            this.currentWebAuthParamsRequestId = 0;
            this.currentWebTokenRequestId = 0;
            this.container = new WeakReference<>(baseWebViewContainer);
        }

        /* JADX WARNING: Code restructure failed: missing block: B:9:0x0020, code lost:
            if (r5 != 0) goto L_0x002e;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private void handleWebTokenError(@androidx.annotation.NonNull com.pokerstars.mpsrv.Error r8, @androidx.annotation.NonNull com.pokerstars.mpsrv.PYRWebTokenType r9, boolean r10) {
            /*
                r7 = this;
                java.lang.ref.WeakReference<com.pokerstars.mpbba.impl.components.BaseWebViewContainer> r0 = r7.container
                java.lang.Object r0 = r0.get()
                com.pokerstars.mpbba.impl.components.BaseWebViewContainer r0 = (com.pokerstars.mpbba.impl.components.BaseWebViewContainer) r0
                if (r0 == 0) goto L_0x0034
                com.pokerstars.mpsrv.PYRWebTokenType r1 = r0.getTokenType()
                if (r9 != r1) goto L_0x0034
                long r1 = r8.getRequestId()
                r3 = 0
                if (r10 == 0) goto L_0x0022
                long r5 = r7.currentWebAuthParamsRequestId
                int r9 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
                if (r9 != 0) goto L_0x0022
                int r9 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
                if (r9 != 0) goto L_0x002e
            L_0x0022:
                if (r10 != 0) goto L_0x0034
                long r9 = r7.currentWebTokenRequestId
                int r5 = (r1 > r9 ? 1 : (r1 == r9 ? 0 : -1))
                if (r5 != 0) goto L_0x0034
                int r1 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1))
                if (r1 == 0) goto L_0x0034
            L_0x002e:
                r0.setCurrentWebAuthParamsRequestId(r3)
                r0.onError((com.pokerstars.mpsrv.Error) r8)
            L_0x0034:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.mpbba.impl.components.BaseWebViewContainer.AuthenticationListener.handleWebTokenError(com.pokerstars.mpsrv.Error, com.pokerstars.mpsrv.PYRWebTokenType, boolean):void");
        }

        public void onConnectTwitch(long j10) {
            BaseWebViewContainer baseWebViewContainer = this.container.get();
            if (baseWebViewContainer != null) {
                baseWebViewContainer.onConnectTwitch(j10);
            }
        }

        public void onConnectTwitchError(@NonNull Error error) {
            BaseWebViewContainer baseWebViewContainer = this.container.get();
            if (baseWebViewContainer != null) {
                baseWebViewContainer.onConnectTwitchError(error);
            }
        }

        public void onLogin(long j10, @NonNull String str) {
            BaseWebViewContainer baseWebViewContainer = this.container.get();
            if (baseWebViewContainer != null) {
                baseWebViewContainer.handleLogin(j10, str);
            }
        }

        public void onLogout(long j10) {
            BaseWebViewContainer baseWebViewContainer = this.container.get();
            if (baseWebViewContainer != null) {
                baseWebViewContainer.handleLogout();
            }
        }

        public void onMitIdUpdated(@NonNull String str) {
            BaseWebViewContainer baseWebViewContainer = this.container.get();
            if (baseWebViewContainer != null) {
                baseWebViewContainer.onMitIdUpdated(str);
            }
        }

        public void onStarsRewardInfoUpdated(@NonNull StarsRewardInfo starsRewardInfo) {
            BaseWebViewContainer baseWebViewContainer = this.container.get();
            if (baseWebViewContainer != null) {
                baseWebViewContainer.onStarsRewardStatusUpdated(starsRewardInfo);
            }
        }

        public void onUserInfoUpdated(long j10, @NonNull UserInfo userInfo) {
            BaseWebViewContainer baseWebViewContainer = this.container.get();
            if (baseWebViewContainer != null) {
                baseWebViewContainer.onUserInfoUpdated(j10, userInfo);
            }
        }

        public void onWebAuthParamsError(@NonNull Error error, @NonNull PYRWebTokenType pYRWebTokenType) {
            handleWebTokenError(error, pYRWebTokenType, true);
        }

        public void onWebAuthParamsUpdated(long j10, @NonNull PYRWebTokenType pYRWebTokenType, @NonNull String str) {
            BaseWebViewContainer baseWebViewContainer = this.container.get();
            if (baseWebViewContainer != null && baseWebViewContainer.webTokenUpdateWithAuthParamsRequired() && pYRWebTokenType == baseWebViewContainer.getTokenType() && j10 == this.currentWebAuthParamsRequestId) {
                baseWebViewContainer.setCurrentWebAuthParamsRequestId(0);
                baseWebViewContainer.login(str);
                if (baseWebViewContainer.webTokenUpdateRequired()) {
                    baseWebViewContainer.requestWebToken(false);
                }
            }
        }

        public void onWebTokenError(@NonNull Error error, @NonNull PYRWebTokenType pYRWebTokenType) {
            handleWebTokenError(error, pYRWebTokenType, false);
        }

        public void onWebTokenUpdated(long j10, @NonNull PYRWebTokenType pYRWebTokenType, @NonNull String str, @NonNull String str2, @NonNull String str3) {
            BaseWebViewContainer baseWebViewContainer = this.container.get();
            if (baseWebViewContainer != null && baseWebViewContainer.webTokenUpdateRequired() && pYRWebTokenType == baseWebViewContainer.getTokenType() && j10 == this.currentWebTokenRequestId) {
                baseWebViewContainer.onWebTokenUpdated(str2, str3, str);
            }
        }
    }

    public enum BackButtonState {
        DEFAULT,
        FORCE_VISIBLE
    }

    private static class JsObject {
        /* access modifiers changed from: private */
        @NonNull
        public final WeakReference<BaseWebViewContainer> container;
        @NonNull
        private final String name;

        private static class PostMessageRunnable implements Runnable {
            private final WeakReference<JsObject> jsObjectWeakReference;
            private final String message;
            private final String name;

            private PostMessageRunnable(@NonNull JsObject jsObject, @NonNull String str, @NonNull String str2) {
                this.jsObjectWeakReference = new WeakReference<>(jsObject);
                this.message = str;
                this.name = str2;
            }

            public void run() {
                BaseWebViewContainer baseWebViewContainer;
                JsObject jsObject = this.jsObjectWeakReference.get();
                if (jsObject != null && (baseWebViewContainer = (BaseWebViewContainer) jsObject.container.get()) != null) {
                    baseWebViewContainer.processJavaScriptMessage(this.message, this.name);
                }
            }
        }

        private JsObject(@NonNull BaseWebViewContainer baseWebViewContainer, @NonNull String str) {
            this.container = new WeakReference<>(baseWebViewContainer);
            this.name = str;
        }

        public String getName() {
            return this.name;
        }

        @JavascriptInterface
        public void postMessage(String str) {
            try {
                BaseWebViewContainer baseWebViewContainer = this.container.get();
                if (baseWebViewContainer != null && str != null) {
                    baseWebViewContainer.webLog(false, "processJavaScriptMessage()", this.name + " message: " + str);
                    BaseWebViewContainer.post(new PostMessageRunnable(str, this.name));
                }
            } catch (Throwable th2) {
                WebViewUtils.reportWebViewException(th2, "BaseWebViewContainer.postMessage()");
            }
        }
    }

    protected enum State {
        NO_URL,
        READY,
        LOADING,
        LOADED,
        ERROR
    }

    protected static class UrlResolverListener extends UrlResolver.Listener {
        protected final WeakReference<BaseWebViewContainer> container;
        protected long urlResolverRequestId = 0;

        protected UrlResolverListener(BaseWebViewContainer baseWebViewContainer) {
            this.container = new WeakReference<>(baseWebViewContainer);
        }

        public void onUrlResolved(long j10, @NonNull String str) {
            BaseWebViewContainer baseWebViewContainer;
            if (j10 == this.urlResolverRequestId && (baseWebViewContainer = this.container.get()) != null) {
                baseWebViewContainer.webLog(false, "onUrlResolved()", " resolved url: " + str);
                baseWebViewContainer.setUrl(str);
            }
        }

        public void onUrlResolvedError(Error error) {
            BaseWebViewContainer baseWebViewContainer;
            if (error.getRequestId() == this.urlResolverRequestId && (baseWebViewContainer = this.container.get()) != null) {
                baseWebViewContainer.webLog(false, "onUrlResolvedError()", " Error: " + error.getErrStr());
                baseWebViewContainer.setUrl((String) null);
                baseWebViewContainer.onError(error);
                baseWebViewContainer.setState(State.ERROR);
            }
        }

        public void setUrlResolverRequestId(long j10) {
            this.urlResolverRequestId = j10;
        }
    }

    private static class WebViewOnKeyListener implements View.OnKeyListener {
        private final WeakReference<BaseWebViewContainer> container;

        private WebViewOnKeyListener(BaseWebViewContainer baseWebViewContainer) {
            this.container = new WeakReference<>(baseWebViewContainer);
        }

        public boolean onKey(View view, int i10, KeyEvent keyEvent) {
            try {
                BaseWebViewContainer baseWebViewContainer = this.container.get();
                if (baseWebViewContainer == null || i10 != 4 || keyEvent.getAction() != 1) {
                    return false;
                }
                if (baseWebViewContainer.interceptBackClicked() && baseWebViewContainer.onBackPressed()) {
                    return true;
                }
                WebComponentVisualInterface webComponentVisualInterface = baseWebViewContainer.webComponentVisualInterface;
                if (webComponentVisualInterface == null) {
                    return false;
                }
                Context visualInterfaceContext = webComponentVisualInterface.getVisualInterfaceContext();
                if (!(visualInterfaceContext instanceof Activity)) {
                    return false;
                }
                ((Activity) visualInterfaceContext).onBackPressed();
                return true;
            } catch (Throwable th2) {
                WebViewUtils.reportWebViewException(th2, "WebViewOnKeyListener.onKey()");
                return false;
            }
        }
    }

    public BaseWebViewContainer() {
        e eVar = new e(this);
        this.permissionsNotificationListener = eVar;
        f fVar = new f(this);
        this.broadcastMessageNotificationListener = fVar;
        this.authenticationListener = new AuthenticationListener();
        this.urlResolverListener = new UrlResolverListener(this);
        Notifications.addListener(Notifications.NotificationType.PERMISSION_RESPONSE, eVar);
        Notifications.addListener(Notifications.NotificationType.BROADCAST_MESSAGE, fVar);
    }

    @SafeVarargs
    public static String addValuesToParams(@NonNull String str, @NonNull Pair<String, String>... pairArr) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            for (Pair<String, String> pair : pairArr) {
                if (!TextUtils.isEmpty((CharSequence) pair.second)) {
                    jSONObject.put((String) pair.first, pair.second);
                }
            }
            return jSONObject.toString();
        } catch (JSONException unused) {
            return str;
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: destroyWebView */
    public void lambda$destroyContainer$2(WebView webView2) {
        if (webView2 != null) {
            removeWebViewFromParentView(webView2);
            WebViewHelper.destroyWebView(webView2);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$executeCommand$3(String str, String str2) {
        webLog(false, "onReceiveValue()", "result of executeCommand(" + str + ") = " + str2);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$initWebView$4() {
        WebView webView2 = this.webView;
        if (webView2 != null) {
            webView2.setVerticalScrollBarEnabled(true);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(Bundle bundle, Fragment fragment) {
        boolean z10;
        if (bundle != null) {
            String[] stringArray = bundle.getStringArray(Notifications.PERMISSIONS_KEY);
            int[] intArray = bundle.getIntArray(Notifications.GRANT_RESULTS_KEY);
            if (stringArray != null && intArray != null) {
                int i10 = 0;
                for (String str : stringArray) {
                    if (intArray[i10] == 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    onPermissionResult(str, z10);
                    i10++;
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$new$1(Bundle bundle, Fragment fragment) {
        String string;
        if (bundle != null && (string = bundle.getString(Notifications.PARAMS_KEY)) != null) {
            onBroadcastMessage(string, fragment);
        }
    }

    private float parseSetSizeValue(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0.0f;
        }
        return Float.parseFloat(str);
    }

    protected static void post(@NonNull Runnable runnable) {
        SrvApplicationImpl.getInstance().post(runnable);
    }

    private void removeWebViewFromParentView(View view) {
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view);
            }
        }
    }

    public static void requestUserInfo(boolean z10) {
        if (Authentication.isLoggedIn()) {
            Authentication.requestUserInfo(z10);
        }
    }

    /* access modifiers changed from: private */
    public void requestWebToken(boolean z10) {
        PYRWebTokenType tokenType = getTokenType();
        if (tokenType != null && isAuthRequired()) {
            setCurrentWebTokenRequestId(Authentication.requestWebToken(tokenType, z10));
        }
    }

    /* access modifiers changed from: private */
    public void setCurrentWebAuthParamsRequestId(long j10) {
        AuthenticationListener authenticationListener2 = this.authenticationListener;
        if (authenticationListener2 != null) {
            authenticationListener2.currentWebAuthParamsRequestId = j10;
        }
    }

    private void setCurrentWebTokenRequestId(long j10) {
        AuthenticationListener authenticationListener2 = this.authenticationListener;
        if (authenticationListener2 != null) {
            authenticationListener2.currentWebTokenRequestId = j10;
        }
    }

    private void setSize() {
        WebComponentVisualInterface webComponentVisualInterface2 = this.webComponentVisualInterface;
        if (webComponentVisualInterface2 != null) {
            webComponentVisualInterface2.onSetSize(this.setSizeData);
        }
    }

    private void updateNavigationElements() {
        WebComponentVisualInterface webComponentVisualInterface2 = this.webComponentVisualInterface;
        if (webComponentVisualInterface2 != null) {
            webComponentVisualInterface2.updateNavigationElements();
        }
    }

    public static void webLog(boolean z10, Class<?> cls, String str, String str2) {
        if (PlatformApplicationImpl.isInternalBuild()) {
            Log.log(Log.Level.INFO, "WVL", "%s.%s - %s", cls.getSimpleName(), str, str2);
        }
    }

    /* access modifiers changed from: protected */
    public void addJsObjectInterface(String str) {
        WebView webView2 = this.webView;
        if (webView2 != null) {
            webView2.addJavascriptInterface(new JsObject(str), str);
        }
    }

    /* access modifiers changed from: protected */
    public boolean allowRecycling() {
        return true;
    }

    /* access modifiers changed from: protected */
    public void attachWebViewToVisualInterface() {
        WebView webView2;
        WebComponentVisualInterface webComponentVisualInterface2 = this.webComponentVisualInterface;
        if (webComponentVisualInterface2 != null && (webView2 = this.webView) != null) {
            webComponentVisualInterface2.attach(webView2);
        }
    }

    /* access modifiers changed from: protected */
    public boolean closeOnBackPressed() {
        return false;
    }

    public boolean closeOnNonLoggedInResume() {
        return false;
    }

    public void closeWebScreen() {
        WebComponentVisualInterface webComponentVisualInterface2 = this.webComponentVisualInterface;
        if (webComponentVisualInterface2 != null) {
            webComponentVisualInterface2.close();
        }
    }

    /* access modifiers changed from: protected */
    public String composeAuthTokenCommand(String str) {
        return null;
    }

    public void connectScreen(@NonNull WebComponentVisualInterface webComponentVisualInterface2) {
        Context visualInterfaceContext = webComponentVisualInterface2.getVisualInterfaceContext();
        disconnectWebView(this.webComponentVisualInterface);
        this.webComponentVisualInterface = webComponentVisualInterface2;
        if (this.mutableContextWrapper == null) {
            this.mutableContextWrapper = new MutableContextWrapper(visualInterfaceContext);
            initWebView();
        }
        this.mutableContextWrapper.setBaseContext(visualInterfaceContext);
        attachWebViewToVisualInterface();
        setSize();
    }

    /* access modifiers changed from: protected */
    public void createJsObjectInterfaces() {
        addJsObjectInterface(WebComponentsConstants.INTER_OP);
        addJsObjectInterface(WebComponentsConstants.STARS);
    }

    public void destroyContainer() {
        this.isDestroyed = true;
        Notifications.removeListener(Notifications.NotificationType.PERMISSION_RESPONSE, this.permissionsNotificationListener);
        Notifications.removeListener(Notifications.NotificationType.BROADCAST_MESSAGE, this.broadcastMessageNotificationListener);
        AuthenticationListener authenticationListener2 = this.authenticationListener;
        if (authenticationListener2 != null) {
            authenticationListener2.delete();
            this.authenticationListener = null;
        }
        UrlResolverListener urlResolverListener2 = this.urlResolverListener;
        if (urlResolverListener2 != null) {
            urlResolverListener2.delete();
            this.urlResolverListener = null;
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            WebView webView2 = this.webView;
            if (webView2 != null) {
                post(new b(this, webView2));
            }
        } else {
            lambda$destroyContainer$2(this.webView);
        }
        this.webView = null;
    }

    /* access modifiers changed from: protected */
    public void didFinishNavigation() {
        executeCommand("window.alert=function () { return undefined; };");
        WebView webView2 = this.webView;
        if (webView2 != null) {
            webView2.clearHistory();
            setWebViewTitle(this.webView.getTitle());
        }
    }

    public void disconnectWebView(@Nullable WebComponentVisualInterface webComponentVisualInterface2) {
        WebComponentVisualInterface webComponentVisualInterface3 = this.webComponentVisualInterface;
        if (webComponentVisualInterface3 != null && webComponentVisualInterface2 == webComponentVisualInterface3) {
            removeWebViewFromParentView(this.webView);
            this.webComponentVisualInterface = null;
            MutableContextWrapper mutableContextWrapper2 = this.mutableContextWrapper;
            if (mutableContextWrapper2 != null) {
                mutableContextWrapper2.setBaseContext(PlatformApplication.getInstance().getApplicationContext());
            }
        }
    }

    public void executeCommand(String str) {
        if (this.webView != null) {
            webLog(false, "executeCommand()", str);
            this.webView.evaluateJavascript(str, new d(this, str));
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() throws Throwable {
        try {
            destroyContainer();
        } finally {
            super.finalize();
        }
    }

    public void forceCloseWebScreen() {
        closeWebScreen();
    }

    public void forceLeftBackButton(boolean z10) {
        BackButtonState backButtonState;
        if (z10) {
            backButtonState = BackButtonState.FORCE_VISIBLE;
        } else {
            backButtonState = BackButtonState.DEFAULT;
        }
        this.forceShowLeftBackButton = backButtonState;
        updateNavigationElements();
    }

    public String getBaseUrl() {
        return this.baseUrl;
    }

    /* access modifiers changed from: protected */
    @Nullable
    public Map<String, String> getCustomHeaders() {
        return null;
    }

    public boolean getDepositBonusVisibility() {
        return this.depositBonusVisibility;
    }

    /* access modifiers changed from: protected */
    @Nullable
    public Fragment getFragment() {
        WebComponentVisualInterface webComponentVisualInterface2 = this.webComponentVisualInterface;
        if (webComponentVisualInterface2 != null) {
            return webComponentVisualInterface2.getFragment();
        }
        return null;
    }

    /* access modifiers changed from: protected */
    @Nullable
    public Fragment getNavigatorFragment() {
        if (this.navigatorTag != null) {
            return PlatformApplicationImpl.navigator().getFragmentByTag(this.navigatorTag);
        }
        Fragment fragment = getFragment();
        if (fragment == null || PlatformApplicationImpl.navigator().tagInScreensOrPendingScreens(fragment.getTag())) {
            return fragment;
        }
        return null;
    }

    /* access modifiers changed from: protected */
    public State getState() {
        return this.state;
    }

    @Nullable
    public PYRWebTokenType getTokenType() {
        return null;
    }

    /* access modifiers changed from: protected */
    @Nullable
    public Activity getVisualInterfaceActivity() {
        Context context;
        WebComponentVisualInterface webComponentVisualInterface2 = this.webComponentVisualInterface;
        if (webComponentVisualInterface2 != null) {
            context = webComponentVisualInterface2.getVisualInterfaceContext();
        } else {
            context = null;
        }
        if (context instanceof MutableContextWrapper) {
            context = ((MutableContextWrapper) context).getBaseContext();
        }
        if (context instanceof Activity) {
            return (Activity) context;
        }
        return null;
    }

    @Nullable
    public WebComponentVisualInterface getWebComponentVisualInterface() {
        return this.webComponentVisualInterface;
    }

    /* access modifiers changed from: protected */
    @Nullable
    public String getWebTag() {
        return null;
    }

    /* access modifiers changed from: protected */
    @Nullable
    public WebView getWebView() {
        return this.webView;
    }

    @Nullable
    public String getWebViewTitle() {
        return this.webViewTitle;
    }

    public boolean handleApplicationURLRequest(@Nullable Uri uri) {
        WebViewScreenUtils.UriDetails build = WebViewScreenUtils.UriDetails.build(uri);
        if (build != null) {
            return processURL(build);
        }
        return false;
    }

    /* access modifiers changed from: protected */
    public boolean handleApplicationUrl(@NonNull Uri uri) {
        return PlatformApplication.getInstance().handleApplicationURL(uri, getNavigatorFragment());
    }

    /* access modifiers changed from: protected */
    public void handleExpandRequest() {
        WebComponentVisualInterface webComponentVisualInterface2 = this.webComponentVisualInterface;
        if (webComponentVisualInterface2 != null) {
            webComponentVisualInterface2.onExpandRequest();
        }
    }

    /* access modifiers changed from: protected */
    public void handleLoadingOff() {
        setState(State.LOADED);
        hideLoadingView();
    }

    /* access modifiers changed from: protected */
    public void handleLogin(long j10, String str) {
    }

    /* access modifiers changed from: protected */
    public void handleLogout() {
        WebComponentVisualInterface webComponentVisualInterface2 = this.webComponentVisualInterface;
        if (webComponentVisualInterface2 != null) {
            webComponentVisualInterface2.onLogout();
        }
        if (this.webView != null && !hasSupportForAuthAndNonAuthMode()) {
            recreateWebView();
        }
    }

    public void handleSetSize(String[] strArr, int i10) {
        if (strArr.length >= i10 + 6) {
            try {
                this.setSizeData.minWidth = parseSetSizeValue(strArr[i10]);
                this.setSizeData.minHeight = parseSetSizeValue(strArr[i10 + 1]);
                this.setSizeData.maxWidth = parseSetSizeValue(strArr[i10 + 2]);
                this.setSizeData.maxHeight = parseSetSizeValue(strArr[i10 + 3]);
                this.setSizeData.requestedWidth = parseSetSizeValue(strArr[i10 + 4]);
                this.setSizeData.requestedHeight = parseSetSizeValue(strArr[i10 + 5]);
                setSize();
            } catch (Throwable th2) {
                LogUtils.logException(true, th2);
            }
        }
    }

    /* access modifiers changed from: protected */
    public boolean hasSupportForAuthAndNonAuthMode() {
        return false;
    }

    /* access modifiers changed from: protected */
    public void hideLoadingView() {
        showLoadingViewVisible(false);
    }

    /* access modifiers changed from: protected */
    public void initWebSettings(@NonNull WebSettings webSettings) {
        webSettings.setUserAgentString(this.webView.getSettings().getUserAgentString() + " (PSMobile3) (PSWebCashierEmbedded)");
        webSettings.setJavaScriptEnabled(true);
        webSettings.setBuiltInZoomControls(true);
        webSettings.setDisplayZoomControls(false);
        webSettings.setDomStorageEnabled(true);
        webSettings.setDatabaseEnabled(true);
    }

    /* access modifiers changed from: protected */
    public void initWebView() {
        this.webView = new SrvWebViewClient.SrvWebView(this.mutableContextWrapper);
        PlatformApplication.getInstance().onWebViewCreated(this.webView);
        this.webView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.webView.setBackgroundColor(0);
        if (Build.VERSION.SDK_INT <= 22) {
            this.webView.setLayerType(1, (Paint) null);
        }
        this.webView.setScrollBarStyle(0);
        this.webView.setWebViewClient(new BaseWebViewClient(this));
        this.webView.setWebChromeClient(new BaseWebChromeClient(this));
        this.webView.setOnKeyListener(new WebViewOnKeyListener());
        this.webView.setVerticalScrollBarEnabled(false);
        this.webView.postDelayed(new c(this), 1000);
        createJsObjectInterfaces();
        initWebSettings(this.webView.getSettings());
        if (WebViewUtils.setSoftwareLayerForOldChrome(this.webView)) {
            webLog(false, "initWebView()", "Using SoftwareLayer For Old Chrome");
        }
    }

    /* access modifiers changed from: protected */
    public boolean interceptBackClicked() {
        return false;
    }

    /* access modifiers changed from: protected */
    public boolean isAuthRequired() {
        PYRWebTokenType tokenType = getTokenType();
        if (tokenType == null || tokenType == PYRWebTokenType.PYRT_None) {
            return false;
        }
        return true;
    }

    public boolean isBackButtonVisible() {
        Activity visualInterfaceActivity = getVisualInterfaceActivity();
        if (visualInterfaceActivity instanceof BaseActivityImpl) {
            return ((BaseActivityImpl) visualInterfaceActivity).isLeftBackButtonVisible();
        }
        return false;
    }

    public boolean isDestroyed() {
        return this.isDestroyed;
    }

    public boolean isLoadingViewVisible() {
        return this.isLoadingViewVisible;
    }

    /* access modifiers changed from: protected */
    public boolean isValidJScriptMsgHandler(String str) {
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case -1619355097:
                if (str.equals(WebComponentsConstants.INTER_OP_LOG)) {
                    c10 = 0;
                    break;
                }
                break;
            case 109757537:
                if (str.equals(WebComponentsConstants.STARS)) {
                    c10 = 1;
                    break;
                }
                break;
            case 1913795095:
                if (str.equals(WebComponentsConstants.ENCODED_STARS)) {
                    c10 = 2;
                    break;
                }
                break;
            case 1958062045:
                if (str.equals(WebComponentsConstants.INTER_OP)) {
                    c10 = 3;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
            case 1:
            case 2:
            case 3:
                return true;
            default:
                return false;
        }
    }

    /* access modifiers changed from: protected */
    public void load() {
        WebView webView2;
        webLog(true, "load()", this.baseUrl);
        int i10 = AnonymousClass1.$SwitchMap$com$pokerstars$mpbba$impl$components$BaseWebViewContainer$State[getState().ordinal()];
        if (i10 == 3) {
            if (this.webView != null) {
                if (getCustomHeaders() != null) {
                    this.webView.loadUrl(this.baseUrl, getCustomHeaders());
                } else {
                    this.webView.loadUrl(this.baseUrl);
                }
            }
            setState(State.LOADING);
        } else if (i10 == 4 && (webView2 = this.webView) != null) {
            webView2.loadUrl(WebComponentsConstants.ABOUT_BLANK);
        }
    }

    public boolean loadInitialURLWithToken() {
        return false;
    }

    public void loadUrl() {
        String webTag = getWebTag();
        if (!TextUtils.equals(this.lastWebTag, webTag)) {
            recreateWebView();
        }
        this.lastWebTag = webTag;
        if (webTag != null) {
            showLoadingView();
            int i10 = AnonymousClass1.$SwitchMap$com$pokerstars$mpbba$impl$components$BaseWebViewContainer$State[this.state.ordinal()];
            if (i10 == 1) {
                hideLoadingView();
                return;
            } else if (i10 == 2) {
                return;
            } else {
                if (Authentication.isLoggedIn() || !loadInitialURLWithToken()) {
                    long resolveUrl = resolveUrl();
                    UrlResolverListener urlResolverListener2 = this.urlResolverListener;
                    if (urlResolverListener2 != null) {
                        urlResolverListener2.setUrlResolverRequestId(resolveUrl);
                    }
                } else {
                    hideLoadingView();
                    return;
                }
            }
        } else {
            load();
        }
        this.startLoadingTimestamp = System.currentTimeMillis();
    }

    public void login(@NonNull String str) {
        String composeAuthTokenCommand = composeAuthTokenCommand(str);
        if (composeAuthTokenCommand != null) {
            executeCommand(composeAuthTokenCommand);
        } else if (this.baseUrl != null) {
            reloadWebPage();
        }
    }

    public void navigateToPage(@NonNull String str) {
    }

    public void notifyPresentationRequest(Notifications.PresentationActions presentationActions, @Nullable Bundle bundle, boolean z10) {
        Notifications.notifyPresentationRequest(presentationActions, bundle, z10 ? getFragment() : null);
    }

    public void notifyPresentationRequestWithParam(Notifications.PresentationActions presentationActions, @Nullable String str, boolean z10) {
        Bundle bundle = new Bundle();
        if (str != null) {
            Notifications.addParamsToBundle(bundle, str);
        }
        notifyPresentationRequest(presentationActions, bundle, z10);
    }

    public boolean onBackPressed() {
        WebView webView2;
        if (closeOnBackPressed() || (webView2 = this.webView) == null || !webView2.canGoBack()) {
            return false;
        }
        this.webView.goBack();
        return true;
    }

    /* access modifiers changed from: protected */
    public void onBroadcastMessage(@NonNull String str, @Nullable Fragment fragment) {
    }

    /* access modifiers changed from: protected */
    public void onConnectTwitch(long j10) {
    }

    /* access modifiers changed from: protected */
    public void onConnectTwitchError(@NonNull Error error) {
    }

    public void onDetachFromActivity() {
    }

    /* access modifiers changed from: protected */
    public void onError(@NonNull String str) {
        onError(new Error(-1, str));
    }

    /* access modifiers changed from: protected */
    public void onMitIdUpdated(@NonNull String str) {
    }

    /* access modifiers changed from: protected */
    public void onPageFinishLoadingAgain() {
    }

    public void onPause() {
    }

    /* access modifiers changed from: protected */
    public void onPermissionResult(@NonNull String str, boolean z10) {
    }

    public void onResume() {
        if (closeOnNonLoggedInResume() && !Authentication.isLoggedIn() && !Authentication.isReconnecting()) {
            closeWebScreen();
        }
    }

    public void onSoundSettingUpdated(boolean z10) {
    }

    public void onStarsReadyCallback() {
    }

    /* access modifiers changed from: protected */
    public void onStarsRewardStatusUpdated(StarsRewardInfo starsRewardInfo) {
    }

    /* access modifiers changed from: protected */
    public void onUserInfoUpdated(long j10, UserInfo userInfo) {
    }

    /* access modifiers changed from: protected */
    public void onWebTokenUpdated(@NonNull String str, @NonNull String str2, @NonNull String str3) {
    }

    /* access modifiers changed from: protected */
    public void processJavaScriptMessage(@NonNull String str, @NonNull String str2) {
        if (isValidJScriptMsgHandler(str2)) {
            processJavaScriptMessage(str);
        }
    }

    /* access modifiers changed from: protected */
    public boolean processURL(WebViewScreenUtils.UriDetails uriDetails) {
        if (mpsrvConstants.PYRC2LTagClose.equalsIgnoreCase(uriDetails.uri.toString())) {
            closeWebScreen();
            return true;
        } else if (uriDetails.scheme != null) {
            return handleApplicationUrl(uriDetails.uri);
        } else {
            return false;
        }
    }

    /* access modifiers changed from: protected */
    public void recreateWebView() {
        setUrl((String) null);
        lambda$destroyContainer$2(this.webView);
        this.webView = null;
        initWebView();
        attachWebViewToVisualInterface();
    }

    public void recycleContainer() {
        if (allowRecycling()) {
            destroyContainer();
        }
    }

    /* access modifiers changed from: protected */
    public void reloadWebPage() {
        recreateWebView();
        loadUrl();
    }

    public boolean requestAuthToken(boolean z10) {
        PYRWebTokenType tokenType;
        if (Authentication.isLoggedIn() && (tokenType = getTokenType()) != null && isAuthRequired()) {
            if (webTokenUpdateWithAuthParamsRequired()) {
                setCurrentWebAuthParamsRequestId(Authentication.requestWebAuthParams(tokenType, z10));
                return true;
            } else if (webTokenUpdateRequired()) {
                requestWebToken(z10);
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: protected */
    public long resolveUrl() {
        PYRWebTokenType tokenType = getTokenType();
        if (tokenType == null || !isAuthRequired() || !loadInitialURLWithToken()) {
            return UrlResolver.resolveUrl(getWebTag());
        }
        return UrlResolver.resolveUrlWithToken(getWebTag(), tokenType);
    }

    public void setBaseUrl(@Nullable String str) {
        this.baseUrl = str;
        if (getState() == State.NO_URL) {
            this.state = State.READY;
        }
    }

    public void setDepositBonusVisibility(boolean z10) {
        this.depositBonusVisibility = z10;
        updateNavigationElements();
    }

    /* access modifiers changed from: protected */
    public void setLoadingViewVisible(boolean z10) {
        this.isLoadingViewVisible = z10;
    }

    public void setNavigatorTag(@Nullable String str) {
        this.navigatorTag = str;
    }

    /* access modifiers changed from: protected */
    public void setState(State state2) {
        this.state = state2;
        if (state2 == State.LOADED) {
            this.startLoadingTimestamp = 0;
        }
    }

    public void setUrl(@Nullable String str) {
        State state2;
        webLog(true, "setUrl() ", str + " state before " + getState().name());
        if (getState() != State.LOADED || str == null || !str.equals(this.baseUrl)) {
            this.baseUrl = str;
            if (str == null) {
                state2 = State.NO_URL;
            } else {
                state2 = State.READY;
            }
            setState(state2);
            load();
            return;
        }
        handleLoadingOff();
    }

    /* access modifiers changed from: protected */
    public void setWebViewBgColor(int i10) {
        WebView webView2 = this.webView;
        if (webView2 != null) {
            webView2.setBackgroundColor(i10);
        }
    }

    /* access modifiers changed from: protected */
    public void setWebViewTitle(String str) {
        String str2 = this.webViewTitle;
        if (str2 == null || !str2.equals(str)) {
            if (str != null && str.startsWith("http")) {
                str = "";
            }
            this.webViewTitle = str;
            WebComponentVisualInterface webComponentVisualInterface2 = this.webComponentVisualInterface;
            if (webComponentVisualInterface2 != null) {
                webComponentVisualInterface2.onWebViewTitleUpdated();
            }
        }
    }

    public boolean shouldClose() {
        return true;
    }

    /* access modifiers changed from: protected */
    public boolean shouldSetStateToLoadedWhenPageLoadFinished() {
        return true;
    }

    public boolean showLeftBackButton() {
        return AnonymousClass1.$SwitchMap$com$pokerstars$mpbba$impl$components$BaseWebViewContainer$BackButtonState[this.forceShowLeftBackButton.ordinal()] == 1;
    }

    /* access modifiers changed from: protected */
    public void showLoadingView() {
        showLoadingViewVisible(true);
    }

    public void showLoadingViewVisible(boolean z10) {
        setLoadingViewVisible(z10);
        WebComponentVisualInterface webComponentVisualInterface2 = this.webComponentVisualInterface;
        if (webComponentVisualInterface2 != null) {
            webComponentVisualInterface2.showLoadingViewVisible(z10);
        }
    }

    /* access modifiers changed from: protected */
    public boolean webTokenUpdateRequired() {
        return false;
    }

    /* access modifiers changed from: protected */
    public boolean webTokenUpdateWithAuthParamsRequired() {
        return true;
    }

    /* access modifiers changed from: protected */
    public void onError(@NonNull Error error) {
        WebComponentVisualInterface webComponentVisualInterface2 = this.webComponentVisualInterface;
        if (webComponentVisualInterface2 != null) {
            webComponentVisualInterface2.onError(error);
        }
    }

    /* access modifiers changed from: protected */
    public void processJavaScriptMessage(@NonNull String str) {
        Uri uri;
        try {
            uri = UrlUtils.safeParseUri("processJavaScriptMessage()", str);
        } catch (Throwable th2) {
            LogUtils.logExceptionWithMessage(true, "BaseWebViewContainer.processJavaScriptMessage(1) could not parse message " + str + " to URI", th2);
            uri = null;
        }
        if (uri == null || TextUtils.isEmpty(uri.getScheme())) {
            try {
                uri = UrlUtils.safeParseUri("processJavaScriptMessage()", String.format(WebComponentsConstants.FORMAT_URL_FROM_JS_MESSAGE, new Object[]{Configuration.getUrlSchemeName(), str}));
            } catch (Throwable th3) {
                LogUtils.logExceptionWithMessage(true, "BaseWebViewContainer.processJavaScriptMessage(2) could not parse message " + str + " to URI", th3);
            }
        }
        if (uri != null && !handleApplicationURLRequest(uri)) {
            handleApplicationUrl(uri);
        }
    }

    public void webLog(boolean z10, String str, String str2) {
        webLog(z10, getClass(), str, str2);
    }

    public void webLog(boolean z10, String str, Throwable th2) {
        webLog(z10, getClass(), str, th2.getMessage());
    }
}
