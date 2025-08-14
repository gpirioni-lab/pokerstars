package com.pokerstars.mpbba.impl;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.browser.customtabs.a;
import androidx.browser.customtabs.d;
import androidx.fragment.app.Fragment;
import com.pokerstars.mpbba.R;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.api.PlatformApplication;
import com.pokerstars.mpbba.api.StyleManager;
import com.pokerstars.mpbba.api.components.ScreenReporter;
import com.pokerstars.mpbba.api.components.WebComponentsEnums;
import com.pokerstars.mpbba.api.components.WebRamFragment;
import com.pokerstars.mpbba.api.components.b;
import com.pokerstars.mpbba.api.utils.UrlUtils;
import com.pokerstars.mpbba.impl.activities.BaseActivityImpl;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import com.pokerstars.mpbba.impl.components.WebViewScreenUtils;
import com.pokerstars.mpbba.impl.utils.LogUtils;
import com.pokerstars.mpbba.impl.utils.NetworkHandler;
import com.pokerstars.mpbba.impl.utils.Notifications;
import com.pokerstars.mpsrv.Analytics;
import com.pokerstars.mpsrv.Authentication;
import com.pokerstars.mpsrv.Authorization;
import com.pokerstars.mpsrv.Configuration;
import com.pokerstars.mpsrv.Engine;
import com.pokerstars.mpsrv.Logger;
import com.pokerstars.mpsrv.ReportInstallationData;
import com.pokerstars.mpsrv.Settings;
import com.pokerstars.mpsrv.SrvApplication;
import com.pokerstars.mpsrv.UrlResolver;
import com.pokerstars.mpsrv.api.StringUtils;
import com.pokerstars.mpsrv.impl.Log;
import com.pokerstars.mpsrv.impl.SrvApplicationImpl;
import com.pokerstars.mpsrv.impl.WebViewUtils;
import com.pokerstars.mpsrv.mpsrvConstants;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;

public abstract class PlatformApplicationImpl extends SrvApplication implements ScreenReporter {
    public static final int DEFAULT_URL_THROTTLE_MAX_TIME = 400;
    private boolean navigatorCreated = false;
    private Navigator navigatorImpl;
    @NonNull
    protected OpenExternalURLInfo openExternalURLInfo = new OpenExternalURLInfo();
    protected final HashMap<String, Long> recentlyHandledUrls = new HashMap<>();
    /* access modifiers changed from: private */
    public boolean resumeLogout = false;
    protected HashMap<String, URLProcessingMethod> urlProcessors = new HashMap<>();
    private UrlResolver.Listener urlResolverListener;
    protected long urlThrottleMaxTimeMilli = 400;

    protected static class AccountManagementPresentationRequestURLProcessingMethod extends PresentationRequestURLProcessingMethod {
        @NonNull
        private final WebComponentsEnums.WebRamMode ramMode;

        private AccountManagementPresentationRequestURLProcessingMethod(@NonNull WebComponentsEnums.WebRamMode webRamMode, boolean z10) {
            super(Notifications.PresentationActions.OPEN_ACCOUNT_MANAGEMENT_SCREEN, z10);
            this.ramMode = webRamMode;
        }

        /* access modifiers changed from: protected */
        @Nullable
        public Bundle addExtraInfo(@Nullable Bundle bundle, @NonNull String str, @NonNull String str2) {
            return WebRamFragment.addModeToBundle(bundle, this.ramMode);
        }
    }

    protected static class OpenExternalURLInfo {
        /* access modifiers changed from: private */
        @Nullable
        public String fragmentTag = null;
        /* access modifiers changed from: private */
        public long requestId = 0;
        /* access modifiers changed from: private */
        @Nullable
        public String urlFragment = null;
        /* access modifiers changed from: private */
        public boolean useChromeTabs = false;

        protected OpenExternalURLInfo() {
        }
    }

    protected static class PresentationRequestURLProcessingMethod implements URLProcessingMethod {
        private final Notifications.PresentationActions action;
        private final boolean allowUnauthenticated;

        private PresentationRequestURLProcessingMethod(@NonNull Notifications.PresentationActions presentationActions, boolean z10) {
            this.action = presentationActions;
            this.allowUnauthenticated = z10;
        }

        /* access modifiers changed from: protected */
        @Nullable
        public Bundle addExtraInfo(@Nullable Bundle bundle, @NonNull String str, @NonNull String str2) {
            return bundle;
        }

        /* access modifiers changed from: protected */
        @Nullable
        public String getParam(@NonNull String str, @NonNull String str2) {
            return null;
        }

        public boolean process(@NonNull Uri uri, @NonNull String str, @NonNull String str2, @Nullable Fragment fragment) {
            if (!this.allowUnauthenticated && !Authentication.isLoggedIn()) {
                return true;
            }
            Bundle bundle = null;
            if (getParam(str, str2) != null) {
                bundle = Notifications.addParamsToBundle(str);
            }
            Notifications.notifyPresentationRequest(this.action, addExtraInfo(bundle, str, str2), fragment);
            return true;
        }
    }

    private interface URLProcessingMethod {
        boolean process(@NonNull Uri uri, @NonNull String str, @NonNull String str2, @Nullable Fragment fragment);
    }

    public static PlatformApplicationImpl getInstance() {
        return (PlatformApplicationImpl) SrvApplicationImpl.getInstance();
    }

    private boolean handleExternalSchemes(@Nullable Uri uri, @Nullable Fragment fragment) {
        String str;
        WebViewScreenUtils.UriDetails build = WebViewScreenUtils.UriDetails.build(uri);
        if (build == null || (str = build.scheme) == null || build.uri == null) {
            return false;
        }
        if (str.startsWith(WebComponentsConstants.EXTERNAL_PREFIX)) {
            String uri2 = build.uri.toString();
            Bundle bundle = new Bundle();
            bundle.putString(Notifications.PARAMS_KEY, uri2.substring(9));
            Notifications.notifyPresentationRequest(Notifications.PresentationActions.HANDLE_URL, bundle, fragment);
            return true;
        } else if (!build.scheme.startsWith(WebComponentsConstants.MAILTO)) {
            return false;
        } else {
            handleMailTo(build.uri.toString());
            return true;
        }
    }

    private void initUrlResolverListener() {
        this.urlResolverListener = new UrlResolver.Listener() {
            public void onUrlResolved(long j10, @NonNull String str) {
                if (j10 == PlatformApplicationImpl.this.openExternalURLInfo.requestId) {
                    Uri.Builder buildUpon = UrlUtils.safeParseUri("onUrlResolved()", str).buildUpon();
                    if (!TextUtils.isEmpty(PlatformApplicationImpl.this.openExternalURLInfo.urlFragment)) {
                        buildUpon.fragment(PlatformApplicationImpl.this.openExternalURLInfo.urlFragment);
                    }
                    Uri build = buildUpon.build();
                    if (PlatformApplicationImpl.this.openExternalURLInfo.useChromeTabs) {
                        PlatformApplicationImpl.openChromeTab(build);
                    } else if (!PlatformApplicationImpl.this.openExternalUrl(build.toString())) {
                        PlatformApplicationImpl.this.handleApplicationURL(build, PlatformApplicationImpl.navigator().getFragmentByTag(PlatformApplicationImpl.this.openExternalURLInfo.fragmentTag));
                    }
                    PlatformApplicationImpl.this.openExternalURLInfo = new OpenExternalURLInfo();
                    if (PlatformApplicationImpl.this.resumeLogout) {
                        PlatformApplicationImpl.this.resumeLogout = false;
                        Authentication.resumeLogout();
                    }
                }
            }
        };
        this.urlProcessors.put(WebComponentsConstants.RESOLVE, new m(this));
        this.urlProcessors.put(WebComponentsConstants.CONNECT, new n());
        this.urlProcessors.put(WebComponentsConstants.ICE, new o());
        this.urlProcessors.put(WebComponentsConstants.MIGRATE, new PresentationRequestURLProcessingMethod(Notifications.PresentationActions.MIGRATION, false));
        AnonymousClass2 r02 = new PresentationRequestURLProcessingMethod(Notifications.PresentationActions.SEND_DOCUMENTS, true) {
            /* access modifiers changed from: protected */
            public String getParam(@NonNull String str, @NonNull String str2) {
                return str;
            }

            public boolean process(@NonNull Uri uri, @NonNull String str, @NonNull String str2, Fragment fragment) {
                if (str.startsWith(mpsrvConstants.PYRC2LSubmitDocumentsPath) || str.startsWith("contact-support") || str.startsWith(mpsrvConstants.PYRC2LVerifyMeAml) || str.startsWith(mpsrvConstants.PYRC2LRgQuestion) || str.startsWith(mpsrvConstants.PYRC2LSASubmitDocuments) || str.isEmpty()) {
                    return super.process(uri, str, str2, fragment);
                }
                return true;
            }
        };
        this.urlProcessors.put("support", r02);
        this.urlProcessors.put(mpsrvConstants.PYRC2LTagWebTokenResolve, r02);
        this.urlProcessors.put(mpsrvConstants.PYRC2LTagHideMigrationDownloadPage, new p());
        this.urlProcessors.put(mpsrvConstants.PYRC2LRestrictVolumeOfBets, new AccountManagementPresentationRequestURLProcessingMethod(WebComponentsEnums.WebRamMode.RESTRICT_VOLUME_OF_BETS, false));
        this.urlProcessors.put(mpsrvConstants.PYRC2LRestrictDailyLoginTime, new AccountManagementPresentationRequestURLProcessingMethod(WebComponentsEnums.WebRamMode.RESTRICT_DAILY_LOGIN_TIME, false));
        this.urlProcessors.put(mpsrvConstants.PYRC2LRestrictNumberLogins, new AccountManagementPresentationRequestURLProcessingMethod(WebComponentsEnums.WebRamMode.RESTRICT_NUMBER_OF_LOGINS, false));
        this.urlProcessors.put(mpsrvConstants.PYRC2LRestrictTimeBetweenLogins, new AccountManagementPresentationRequestURLProcessingMethod(WebComponentsEnums.WebRamMode.RESTRICT_TIME_BETWEEN_LOGIN, false));
        this.urlProcessors.put(mpsrvConstants.PYRC2LTagVerifyAccount, new AccountManagementPresentationRequestURLProcessingMethod(WebComponentsEnums.WebRamMode.VERIFY_ACCOUNT, false));
        this.urlProcessors.put(mpsrvConstants.PYRC2LTagIdScanEmbedded, new q(this));
        this.urlProcessors.put(mpsrvConstants.PYRC2LMitIdToken, new r());
    }

    public static boolean isInternalBuild() {
        return PlatformApplication.getInstance().isStarted() && Configuration.isInternalBuild();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$canHandleUrl$6(String str) {
        this.recentlyHandledUrls.remove(str);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean lambda$initUrlResolverListener$0(Uri uri, String str, String str2, Fragment fragment) {
        if (!str.isEmpty()) {
            String[] split = str.split("/");
            String str3 = split[split.length - 1];
            if (!str2.isEmpty()) {
                str3 = str3 + "?" + str2;
            }
            OpenExternalURLInfo openExternalURLInfo2 = new OpenExternalURLInfo();
            this.openExternalURLInfo = openExternalURLInfo2;
            if (fragment != null) {
                openExternalURLInfo2.fragmentTag = fragment.getTag();
            }
            this.openExternalURLInfo.urlFragment = uri.getFragment();
            this.openExternalURLInfo.requestId = UrlResolver.resolveUrl(str3);
        }
        return true;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$initUrlResolverListener$1(Uri uri, String str, String str2, Fragment fragment) {
        if (str.isEmpty()) {
            return true;
        }
        Configuration.updateConfiguration(str);
        return true;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$initUrlResolverListener$2(Uri uri, String str, String str2, Fragment fragment) {
        if (Authorization.isIceVisible()) {
            if (WebComponentsConstants.CLEAR.equalsIgnoreCase(str)) {
                Authentication.clearIceNumChanges();
                return true;
            } else if (str.isEmpty()) {
                Notifications.notifyPresentationRequest(Notifications.PresentationActions.OPEN_ICE, (Bundle) null, (Fragment) null);
                return true;
            } else if (str.startsWith(WebComponentsConstants.StarsWebConstants.CHALLENGES)) {
                String replace = str.replace(WebComponentsConstants.StarsWebConstants.CHALLENGES, WebComponentsConstants.StarsWebConstants.PROMO_ID);
                Bundle bundle = new Bundle();
                bundle.putString(Notifications.PARAMS_KEY, replace);
                Notifications.notifyPresentationRequest(Notifications.PresentationActions.OPEN_ICE, bundle, (Fragment) null);
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean lambda$initUrlResolverListener$4(Uri uri, String str, String str2, Fragment fragment) {
        openIdScanVerification(false);
        return true;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$initUrlResolverListener$5(Uri uri, String str, String str2, Fragment fragment) {
        String query = uri.getQuery();
        if (query == null) {
            return true;
        }
        Authentication.updateMitIdToken(query);
        return true;
    }

    @NonNull
    public static Navigator navigator() {
        PlatformApplicationImpl instance = getInstance();
        if (instance != null) {
            return instance.getNavigatorImpl();
        }
        throw new RuntimeException("PlatformApplicationImpl is not initialized");
    }

    /* access modifiers changed from: private */
    public static void openChromeTab(@NonNull final Uri uri) {
        navigator().scheduleTask(new Navigator.TaskActivityRunnable() {
            public void run() {
                Activity activity = getActivity();
                if (activity != null) {
                    d.b bVar = new d.b();
                    if (activity instanceof BaseActivityImpl) {
                        BaseActivityImpl baseActivityImpl = (BaseActivityImpl) activity;
                        StyleManager.Style fragmentStyle = baseActivityImpl.getFragmentStyle();
                        Drawable backButtonDrawable = baseActivityImpl.getBackButtonDrawable(fragmentStyle, (Drawable) null);
                        if (fragmentStyle != null) {
                            if (backButtonDrawable != null) {
                                int applyDimension = (int) TypedValue.applyDimension(1, 24.0f, activity.getResources().getDisplayMetrics());
                                bVar.b(androidx.core.graphics.drawable.d.a(backButtonDrawable, applyDimension, applyDimension, (Bitmap.Config) null));
                            }
                            Integer color = fragmentStyle.getColor("navigation-bar.background");
                            if (color != null) {
                                bVar.d(new a.C0022a().b(color.intValue()).a());
                            }
                        }
                    }
                    d a10 = bVar.a();
                    a10.f1634a.setFlags(268435456);
                    a10.a(activity, uri);
                }
            }
        }, (Navigator.OnCompletedListener) null);
    }

    public boolean canHandleUrl(@Nullable String str) {
        if (this.urlThrottleMaxTimeMilli == 0) {
            return true;
        }
        if (str == null) {
            return false;
        }
        Long l10 = this.recentlyHandledUrls.get(str);
        long currentTimeMillis = System.currentTimeMillis();
        if (l10 != null && currentTimeMillis - l10.longValue() < this.urlThrottleMaxTimeMilli) {
            return false;
        }
        this.recentlyHandledUrls.put(str, Long.valueOf(currentTimeMillis));
        postDelayed(new l(this, str), this.urlThrottleMaxTimeMilli);
        return true;
    }

    /* access modifiers changed from: package-private */
    public void destroyNavigator() {
        Navigator navigator = this.navigatorImpl;
        if (navigator != null) {
            navigator.destroy();
            this.navigatorImpl = null;
            this.navigatorCreated = false;
        }
    }

    @NonNull
    public Navigator getNavigatorImpl() {
        if (this.navigatorImpl == null) {
            if (this.navigatorCreated) {
                onNavigatorRestart();
            } else {
                this.navigatorCreated = true;
            }
            this.navigatorImpl = new NavigatorImpl(this);
        }
        return this.navigatorImpl;
    }

    @NonNull
    public String getStyleSuffix(@Nullable Context context) {
        if (context == null) {
            context = getApplicationContext();
        }
        return context.getResources().getString(R.string.platform_style_suffix);
    }

    public boolean handleApplicationURL(@Nullable Uri uri, @Nullable Fragment fragment) {
        String str;
        boolean z10 = false;
        if (uri == null) {
            Logger.log(true, "handleApplicationURL() called with null");
            return false;
        } else if (handleExternalSchemes(uri, fragment)) {
            return true;
        } else {
            String uri2 = uri.toString();
            String safeToLowerCase = StringUtils.safeToLowerCase(uri.getScheme());
            String safeToLowerCase2 = StringUtils.safeToLowerCase(uri.getHost());
            String safeToLowerCase3 = StringUtils.safeToLowerCase(uri.getPath(), Locale.getDefault());
            String safeToLowerCase4 = StringUtils.safeToLowerCase(uri.getQuery(), Locale.getDefault());
            Logger.log(true, "handleApplicationURL( " + uri2 + " )");
            if (Configuration.isApplicationScheme(safeToLowerCase)) {
                URLProcessingMethod uRLProcessingMethod = this.urlProcessors.get(safeToLowerCase2);
                if (uRLProcessingMethod != null) {
                    if (safeToLowerCase3.startsWith("/")) {
                        safeToLowerCase3 = safeToLowerCase3.substring(1);
                    }
                    z10 = uRLProcessingMethod.process(uri, safeToLowerCase3, safeToLowerCase4, fragment);
                }
                if (!z10) {
                    Bundle bundle = new Bundle();
                    bundle.putString(Notifications.PARAMS_KEY, uri2);
                    Notifications.notifyPresentationRequest(Notifications.PresentationActions.HANDLE_URL, bundle, fragment);
                    z10 = true;
                }
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append("URL '");
            sb2.append(uri2);
            sb2.append("' is ");
            if (z10) {
                str = "processed";
            } else {
                str = "not processed";
            }
            sb2.append(str);
            Logger.log(true, sb2.toString());
            return z10;
        }
    }

    /* access modifiers changed from: protected */
    public void handleMailTo(String str) {
        try {
            Intent intent = new Intent("android.intent.action.SENDTO");
            intent.setFlags(268435456);
            intent.setData(UrlUtils.safeParseUri("PlatformApplicationImpl.handleMailTo()", str));
            getApplicationContext().startActivity(intent);
        } catch (Exception e10) {
            LogUtils.logException(false, e10);
        }
    }

    public boolean isStarted() {
        return Engine.isStarted();
    }

    public void onDestroyedExternalActivity(@NonNull Activity activity) {
    }

    public /* synthetic */ void onFocusChanged(Fragment fragment, boolean z10) {
        b.a(this, fragment, z10);
    }

    public void onLastActivityStopped(@NonNull Activity activity) {
    }

    public void onLogCustomKey(@NonNull String str, @NonNull String str2) {
        if (isStarted()) {
            Log.log(Log.Level.INFO, "BBA", "Log custom key %s -> %s", str, str2);
        }
    }

    public abstract void onNavigatorRestart();

    public void onPauseExternalActivity(@NonNull Activity activity) {
    }

    public void onPauseNonDestroyedActivities(@NonNull HashSet<WeakReference<Activity>> hashSet) {
    }

    public void onReportError(@NonNull String str, @Nullable Throwable th2) {
        String str2;
        if (isStarted()) {
            Log.Level level = Log.Level.WARN;
            Object[] objArr = new Object[2];
            objArr[0] = str;
            if (th2 == null) {
                str2 = "";
            } else {
                str2 = th2.getMessage();
            }
            objArr[1] = str2;
            Log.log(level, "ERR", "%s %s", objArr);
        }
    }

    public void onResumeExternalActivity(@NonNull Activity activity) {
    }

    public boolean openExternalUrl(@Nullable Uri uri, boolean z10) {
        if (uri != null) {
            try {
                String safeToLowerCase = StringUtils.safeToLowerCase(uri.getScheme());
                if (!Configuration.isApplicationScheme(safeToLowerCase) && !"content".equals(safeToLowerCase)) {
                    String safeToLogUrl = WebViewUtils.safeToLogUrl(uri.toString());
                    if (safeToLogUrl != null) {
                        Log.Level level = Log.Level.INFO;
                        Log.log(level, "APP", "About to open external URI " + safeToLogUrl, new Object[0]);
                    }
                    Intent intent = new Intent("android.intent.action.VIEW", uri);
                    intent.setFlags(268435456);
                    getApplicationContext().startActivity(intent);
                    return true;
                }
            } catch (Throwable th2) {
                if (z10) {
                    onReportError("openExternalUrl() failed", th2);
                }
            }
        }
        return false;
    }

    public void openIdScanVerification(boolean z10) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(Notifications.PRESENTATION_ACTION_KEY, Notifications.PresentationActions.OPEN_ID_SCAN);
        bundle.putBoolean(Notifications.PARAMS_KEY, z10);
        Notifications.notify(Notifications.NotificationType.PRESENTATION_REQUEST, bundle);
    }

    public void openIdScanVerificationExternal(boolean z10) {
        OpenExternalURLInfo openExternalURLInfo2 = new OpenExternalURLInfo();
        this.openExternalURLInfo = openExternalURLInfo2;
        openExternalURLInfo2.requestId = UrlResolver.resolveIdScanURL();
        this.resumeLogout = z10;
    }

    public void openMitId() {
        OpenExternalURLInfo openExternalURLInfo2 = new OpenExternalURLInfo();
        this.openExternalURLInfo = openExternalURLInfo2;
        openExternalURLInfo2.useChromeTabs = true;
        this.openExternalURLInfo.requestId = UrlResolver.resolveMitIdURL();
    }

    public void reportAppsFlyerConversionData(@NonNull Map<String, String> map, @NonNull String str) {
        ReportInstallationData reportInstallationData = new ReportInstallationData();
        reportInstallationData.setAppsFlyerDeviceID(str);
        reportInstallationData.setAppPackageName(getApplicationContext().getPackageName());
        String str2 = map.get(mpsrvConstants.PYRAnalyticsAfSub4);
        String str3 = "";
        if (str2 == null) {
            str2 = str3;
        }
        reportInstallationData.setAmsMid(str2);
        String str4 = map.get(mpsrvConstants.PYRAnalyticsClickTime);
        if (str4 != null) {
            str3 = str4;
        }
        reportInstallationData.setClickTime(str3);
        String str5 = map.get(mpsrvConstants.PYRAnalyticsAfStatus);
        String str6 = map.get(mpsrvConstants.PYRAnalyticsAfSub3);
        if (mpsrvConstants.PYRAnalyticsNonOrganic.equals(str5)) {
            if (str6 != null) {
                reportInstallationData.setSignalID(str6);
            } else {
                Logger.log(false, "WARN: AppsFlyer - the Signal ID is missing!");
            }
        } else if (mpsrvConstants.PYRAnalyticsOrganic.equals(str5)) {
            Logger.log(false, "INFO: AppsFlyer - this is a direct/organic installation.");
        }
        Analytics.reportInstallation(reportInstallationData);
    }

    public void setNavigatorImpl(Navigator navigator) {
        this.navigatorImpl = navigator;
    }

    public void setUrlThrottleMaxTimeMilli(long j10) {
        this.urlThrottleMaxTimeMilli = j10;
    }

    public void startPlatform(@NonNull Settings settings) {
        if (!Engine.isStarted() && startEngine(settings)) {
            initUrlResolverListener();
            NetworkHandler.initHttpCache(getApplicationContext());
        }
    }

    public void stopPlatform() {
        if (Engine.isStarted()) {
            UrlResolver.Listener listener = this.urlResolverListener;
            if (listener != null) {
                listener.delete();
                this.urlResolverListener = null;
            }
            this.recentlyHandledUrls.clear();
            stopEngine();
        }
    }

    public boolean openExternalUrl(@Nullable String str) {
        Uri safeParseUri = UrlUtils.safeParseUri("PlatformApplicationImpl.openExternalUrl()", str);
        if (UrlUtils.isNotAboutBlank(safeParseUri)) {
            return openExternalUrl(safeParseUri, true);
        }
        return false;
    }
}
