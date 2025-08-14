package com.urbanairship;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.urbanairship.AirshipConfigOptions;
import com.urbanairship.actions.ActionRegistry;
import com.urbanairship.actions.DeepLinkListener;
import com.urbanairship.analytics.Analytics;
import com.urbanairship.app.GlobalActivityMonitor;
import com.urbanairship.audience.AudienceOverridesProvider;
import com.urbanairship.audience.DeviceInfoProviderImpl;
import com.urbanairship.base.Supplier;
import com.urbanairship.channel.AirshipChannel;
import com.urbanairship.config.AirshipRuntimeConfig;
import com.urbanairship.config.RemoteAirshipUrlConfigProvider;
import com.urbanairship.contacts.Contact;
import com.urbanairship.experiment.ExperimentManager;
import com.urbanairship.http.DefaultRequestSession;
import com.urbanairship.images.DefaultImageLoader;
import com.urbanairship.images.ImageLoader;
import com.urbanairship.locale.LocaleManager;
import com.urbanairship.modules.Module;
import com.urbanairship.modules.Modules;
import com.urbanairship.modules.accengage.AccengageModule;
import com.urbanairship.modules.accengage.AccengageNotificationHandler;
import com.urbanairship.modules.location.AirshipLocationClient;
import com.urbanairship.modules.location.LocationModule;
import com.urbanairship.permission.PermissionsManager;
import com.urbanairship.push.PushManager;
import com.urbanairship.remoteconfig.RemoteConfigManager;
import com.urbanairship.remotedata.RemoteData;
import com.urbanairship.util.AppStoreUtils;
import com.urbanairship.util.Clock;
import com.urbanairship.util.PlatformUtils;
import com.urbanairship.util.ProcessUtils;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import li.c;
import li.d;
import li.e;
import li.f;
import li.g;

public class UAirship {
    static volatile boolean A = false;
    @NonNull
    public static final String ACTION_AIRSHIP_READY = "com.urbanairship.AIRSHIP_READY";
    public static final int AMAZON_PLATFORM = 1;
    public static final int ANDROID_PLATFORM = 2;
    static Application B = null;
    static UAirship C = null;
    private static final List<CancelableOperation> D = new ArrayList();
    private static boolean E = true;
    @NonNull
    public static final String EXTRA_AIRSHIP_DEEP_LINK_SCHEME = "uairship";
    @NonNull
    public static final String EXTRA_APP_KEY_KEY = "app_key";
    @NonNull
    public static final String EXTRA_CHANNEL_ID_KEY = "channel_id";
    @NonNull
    public static final String EXTRA_PAYLOAD_VERSION_KEY = "payload_version";
    public static boolean LOG_TAKE_OFF_STACKTRACE = false;
    public static final int UNKNOWN_PLATFORM = -1;

    /* renamed from: x  reason: collision with root package name */
    private static final Object f36298x = new Object();

    /* renamed from: y  reason: collision with root package name */
    static volatile boolean f36299y = false;

    /* renamed from: z  reason: collision with root package name */
    static volatile boolean f36300z = false;

    /* renamed from: a  reason: collision with root package name */
    private DeepLinkListener f36301a;

    /* renamed from: b  reason: collision with root package name */
    private final Map<Class, AirshipComponent> f36302b = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    List<AirshipComponent> f36303c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    ActionRegistry f36304d;

    /* renamed from: e  reason: collision with root package name */
    AirshipConfigOptions f36305e;

    /* renamed from: f  reason: collision with root package name */
    Analytics f36306f;

    /* renamed from: g  reason: collision with root package name */
    ApplicationMetrics f36307g;

    /* renamed from: h  reason: collision with root package name */
    PreferenceDataStore f36308h;

    /* renamed from: i  reason: collision with root package name */
    PushManager f36309i;

    /* renamed from: j  reason: collision with root package name */
    AirshipChannel f36310j;

    /* renamed from: k  reason: collision with root package name */
    AirshipLocationClient f36311k;

    /* renamed from: l  reason: collision with root package name */
    UrlAllowList f36312l;

    /* renamed from: m  reason: collision with root package name */
    RemoteData f36313m;

    /* renamed from: n  reason: collision with root package name */
    RemoteConfigManager f36314n;

    /* renamed from: o  reason: collision with root package name */
    ChannelCapture f36315o;

    /* renamed from: p  reason: collision with root package name */
    ImageLoader f36316p;

    /* renamed from: q  reason: collision with root package name */
    AccengageNotificationHandler f36317q;

    /* renamed from: r  reason: collision with root package name */
    AirshipRuntimeConfig f36318r;

    /* renamed from: s  reason: collision with root package name */
    LocaleManager f36319s;

    /* renamed from: t  reason: collision with root package name */
    PrivacyManager f36320t;

    /* renamed from: u  reason: collision with root package name */
    Contact f36321u;

    /* renamed from: v  reason: collision with root package name */
    PermissionsManager f36322v;

    /* renamed from: w  reason: collision with root package name */
    ExperimentManager f36323w;

    public interface OnReadyCallback {
        void onAirshipReady(@NonNull UAirship uAirship);
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface Platform {
    }

    class a extends CancelableOperation {

        /* renamed from: h  reason: collision with root package name */
        final /* synthetic */ OnReadyCallback f36324h;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(Looper looper, OnReadyCallback onReadyCallback) {
            super(looper);
            this.f36324h = onReadyCallback;
        }

        public void e() {
            OnReadyCallback onReadyCallback = this.f36324h;
            if (onReadyCallback != null) {
                onReadyCallback.onAirshipReady(UAirship.shared());
            }
        }
    }

    class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Application f36325a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ AirshipConfigOptions f36326b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ OnReadyCallback f36327c;

        b(Application application, AirshipConfigOptions airshipConfigOptions, OnReadyCallback onReadyCallback) {
            this.f36325a = application;
            this.f36326b = airshipConfigOptions;
            this.f36327c = onReadyCallback;
        }

        public void run() {
            UAirship.d(this.f36325a, this.f36326b, this.f36327c);
        }
    }

    UAirship(@NonNull AirshipConfigOptions airshipConfigOptions) {
        this.f36305e = airshipConfigOptions;
    }

    /* access modifiers changed from: private */
    public static void d(@NonNull Application application, @Nullable AirshipConfigOptions airshipConfigOptions, @Nullable OnReadyCallback onReadyCallback) {
        if (airshipConfigOptions == null) {
            airshipConfigOptions = new AirshipConfigOptions.Builder().applyDefaultProperties(application.getApplicationContext()).build();
        }
        airshipConfigOptions.validate();
        UALog.setLogLevel(airshipConfigOptions.logLevel);
        UALog.setTag(getAppName() + " - " + UALog.DEFAULT_TAG);
        UALog.i("Airship taking off!", new Object[0]);
        UALog.i("Airship log level: %s", Integer.valueOf(airshipConfigOptions.logLevel));
        UALog.i("UA Version: %s / App key = %s Production = %s", getVersion(), airshipConfigOptions.appKey, Boolean.valueOf(airshipConfigOptions.inProduction));
        UALog.v(BuildConfig.SDK_VERSION, new Object[0]);
        C = new UAirship(airshipConfigOptions);
        synchronized (f36298x) {
            f36299y = true;
            f36300z = false;
            C.f();
            UALog.i("Airship ready!", new Object[0]);
            if (onReadyCallback != null) {
                onReadyCallback.onAirshipReady(C);
            }
            for (AirshipComponent e10 : C.getComponents()) {
                e10.e(C);
            }
            List<CancelableOperation> list = D;
            synchronized (list) {
                E = false;
                for (CancelableOperation run : list) {
                    run.run();
                }
                D.clear();
            }
            Intent addCategory = new Intent(ACTION_AIRSHIP_READY).setPackage(getPackageName()).addCategory(getPackageName());
            if (C.f36318r.getConfigOptions().extendedBroadcastsEnabled) {
                addCategory.putExtra("channel_id", C.f36310j.getId());
                addCategory.putExtra(EXTRA_APP_KEY_KEY, C.f36318r.getConfigOptions().appKey);
                addCategory.putExtra(EXTRA_PAYLOAD_VERSION_KEY, 1);
            }
            application.sendBroadcast(addCategory);
            f36298x.notifyAll();
        }
    }

    private boolean e(@NonNull Uri uri, @NonNull Context context) {
        String encodedAuthority = uri.getEncodedAuthority();
        encodedAuthority.hashCode();
        if (encodedAuthority.equals("app_settings")) {
            context.startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.fromParts("package", getPackageName(), (String) null)).addFlags(268435456));
            return true;
        } else if (!encodedAuthority.equals("app_store")) {
            return false;
        } else {
            context.startActivity(AppStoreUtils.getAppStoreIntent(context, getPlatformType(), getAirshipConfigOptions()).addFlags(268435456));
            return true;
        }
    }

    private void f() {
        AccengageNotificationHandler accengageNotificationHandler;
        PreferenceDataStore loadDataStore = PreferenceDataStore.loadDataStore(getApplicationContext(), this.f36305e);
        this.f36308h = loadDataStore;
        PrivacyManager privacyManager = new PrivacyManager(loadDataStore, this.f36305e.enabledFeatures);
        this.f36320t = privacyManager;
        privacyManager.c();
        this.f36322v = PermissionsManager.newPermissionsManager(B);
        this.f36319s = new LocaleManager(B, this.f36308h);
        Supplier<PushProviders> f10 = PushProviders.f(B, this.f36305e);
        AudienceOverridesProvider audienceOverridesProvider = new AudienceOverridesProvider();
        b bVar = new b(getApplicationContext(), this.f36308h, this.f36320t, f10);
        DefaultRequestSession defaultRequestSession = new DefaultRequestSession(this.f36305e, bVar.getPlatform());
        RemoteAirshipUrlConfigProvider remoteAirshipUrlConfigProvider = new RemoteAirshipUrlConfigProvider(this.f36305e, this.f36308h);
        this.f36318r = new AirshipRuntimeConfig(bVar, this.f36305e, remoteAirshipUrlConfigProvider, defaultRequestSession);
        AirshipChannel airshipChannel = new AirshipChannel(B, this.f36308h, this.f36318r, this.f36320t, this.f36319s, audienceOverridesProvider);
        this.f36310j = airshipChannel;
        defaultRequestSession.setChannelAuthTokenProvider(airshipChannel.getAuthTokenProvider());
        if (this.f36310j.getId() == null && "huawei".equalsIgnoreCase(Build.MANUFACTURER)) {
            remoteAirshipUrlConfigProvider.disableFallbackUrls();
        }
        this.f36303c.add(this.f36310j);
        this.f36312l = UrlAllowList.createDefaultUrlAllowList(this.f36305e);
        ActionRegistry actionRegistry = new ActionRegistry();
        this.f36304d = actionRegistry;
        actionRegistry.registerDefaultActions(getApplicationContext());
        Analytics analytics = new Analytics(B, this.f36308h, this.f36318r, this.f36320t, this.f36310j, this.f36319s, this.f36322v);
        this.f36306f = analytics;
        this.f36303c.add(analytics);
        ApplicationMetrics applicationMetrics = new ApplicationMetrics(B, this.f36308h, this.f36320t);
        this.f36307g = applicationMetrics;
        this.f36303c.add(applicationMetrics);
        PushManager pushManager = new PushManager(B, this.f36308h, this.f36318r, this.f36320t, f10, this.f36310j, this.f36306f, this.f36322v);
        this.f36309i = pushManager;
        this.f36303c.add(pushManager);
        Application application = B;
        ChannelCapture channelCapture = new ChannelCapture(application, this.f36305e, this.f36310j, this.f36308h, GlobalActivityMonitor.shared(application));
        this.f36315o = channelCapture;
        this.f36303c.add(channelCapture);
        Contact contact = new Contact(B, this.f36308h, this.f36318r, this.f36320t, this.f36310j, this.f36319s, audienceOverridesProvider);
        this.f36321u = contact;
        this.f36303c.add(contact);
        defaultRequestSession.setContactAuthTokenProvider(this.f36321u.getAuthTokenProvider());
        RemoteData remoteData = new RemoteData(B, this.f36318r, this.f36308h, this.f36320t, this.f36319s, this.f36309i, f10, this.f36321u);
        this.f36313m = remoteData;
        this.f36303c.add(remoteData);
        RemoteConfigManager remoteConfigManager = new RemoteConfigManager(B, this.f36308h, this.f36318r, this.f36320t, this.f36313m);
        this.f36314n = remoteConfigManager;
        remoteConfigManager.addRemoteAirshipConfigListener(remoteAirshipUrlConfigProvider);
        this.f36303c.add(this.f36314n);
        PushManager pushManager2 = this.f36309i;
        Objects.requireNonNull(pushManager2);
        li.a aVar = new li.a(pushManager2);
        PrivacyManager privacyManager2 = this.f36320t;
        Objects.requireNonNull(privacyManager2);
        li.b bVar2 = new li.b(privacyManager2);
        AirshipChannel airshipChannel2 = this.f36310j;
        Objects.requireNonNull(airshipChannel2);
        c cVar = new c(airshipChannel2);
        AirshipChannel airshipChannel3 = this.f36310j;
        Objects.requireNonNull(airshipChannel3);
        d dVar = new d(airshipChannel3);
        ApplicationMetrics applicationMetrics2 = this.f36307g;
        Objects.requireNonNull(applicationMetrics2);
        e eVar = new e(applicationMetrics2);
        PermissionsManager permissionsManager = this.f36322v;
        Contact contact2 = this.f36321u;
        Objects.requireNonNull(contact2);
        DeviceInfoProviderImpl deviceInfoProviderImpl = new DeviceInfoProviderImpl(aVar, bVar2, cVar, dVar, eVar, permissionsManager, new f(contact2), PlatformUtils.asString(getPlatformType()));
        ExperimentManager experimentManager = new ExperimentManager(B, this.f36308h, this.f36313m, deviceInfoProviderImpl, Clock.DEFAULT_CLOCK);
        this.f36323w = experimentManager;
        this.f36303c.add(experimentManager);
        i(Modules.debug(B, this.f36308h));
        AccengageModule accengage = Modules.accengage(B, this.f36305e, this.f36308h, this.f36320t, this.f36310j, this.f36309i);
        i(accengage);
        AirshipLocationClient airshipLocationClient = null;
        if (accengage == null) {
            accengageNotificationHandler = null;
        } else {
            accengageNotificationHandler = accengage.getAccengageNotificationHandler();
        }
        this.f36317q = accengageNotificationHandler;
        i(Modules.messageCenter(B, this.f36308h, this.f36320t, this.f36310j, this.f36309i, getAirshipConfigOptions()));
        LocationModule location = Modules.location(B, this.f36308h, this.f36320t, this.f36310j, this.f36322v);
        i(location);
        if (location != null) {
            airshipLocationClient = location.getLocationClient();
        }
        this.f36311k = airshipLocationClient;
        i(Modules.automation(B, this.f36308h, this.f36318r, this.f36320t, this.f36310j, this.f36309i, this.f36306f, this.f36313m, audienceOverridesProvider, this.f36323w, deviceInfoProviderImpl));
        i(Modules.adId(B, this.f36308h, this.f36318r, this.f36320t, this.f36306f));
        i(Modules.chat(B, this.f36308h, this.f36318r, this.f36320t, this.f36310j, this.f36309i));
        i(Modules.preferenceCenter(B, this.f36308h, this.f36320t, this.f36313m));
        i(Modules.liveUpdateManager(B, this.f36308h, this.f36318r, this.f36320t, this.f36310j, this.f36309i));
        i(Modules.featureFlags(B, this.f36308h, this.f36313m, deviceInfoProviderImpl));
        remoteAirshipUrlConfigProvider.addUrlConfigListener(new g(this));
        for (AirshipComponent d10 : this.f36303c) {
            d10.d();
        }
    }

    public static int getAppIcon() {
        ApplicationInfo appInfo = getAppInfo();
        if (appInfo != null) {
            return appInfo.icon;
        }
        return -1;
    }

    @SuppressLint({"UnknownNullness"})
    public static ApplicationInfo getAppInfo() {
        return getApplicationContext().getApplicationInfo();
    }

    @SuppressLint({"UnknownNullness"})
    public static String getAppName() {
        if (getAppInfo() != null) {
            return getPackageManager().getApplicationLabel(getAppInfo()).toString();
        }
        return "";
    }

    public static long getAppVersion() {
        PackageInfo packageInfo = getPackageInfo();
        if (packageInfo != null) {
            return androidx.core.content.pm.c.a(packageInfo);
        }
        return -1;
    }

    @NonNull
    public static Context getApplicationContext() {
        Application application = B;
        if (application != null) {
            return application.getApplicationContext();
        }
        throw new IllegalStateException("TakeOff must be called first.");
    }

    @Nullable
    public static PackageInfo getPackageInfo() {
        try {
            return getPackageManager().getPackageInfo(getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException e10) {
            UALog.w(e10, "UAirship - Unable to get package info.", new Object[0]);
            return null;
        }
    }

    @NonNull
    public static PackageManager getPackageManager() {
        return getApplicationContext().getPackageManager();
    }

    @SuppressLint({"UnknownNullness"})
    public static String getPackageName() {
        return getApplicationContext().getPackageName();
    }

    @NonNull
    public static String getVersion() {
        return "17.2.1";
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h() {
        for (AirshipComponent onUrlConfigUpdated : this.f36303c) {
            onUrlConfigUpdated.onUrlConfigUpdated();
        }
    }

    private void i(@Nullable Module module) {
        if (module != null) {
            this.f36303c.addAll(module.getComponents());
            module.registerActions(B, getActionRegistry());
        }
    }

    public static boolean isFlying() {
        return f36299y;
    }

    public static boolean isMainProcess() {
        return A;
    }

    public static boolean isTakingOff() {
        return f36300z;
    }

    private void j() {
        for (AirshipComponent tearDown : getComponents()) {
            tearDown.tearDown();
        }
        this.f36308h.tearDown();
    }

    public static void land() {
        synchronized (f36298x) {
            if (f36300z || f36299y) {
                shared().j();
                f36299y = false;
                f36300z = false;
                C = null;
                B = null;
                E = true;
            }
        }
    }

    @NonNull
    public static UAirship shared() {
        UAirship waitForTakeOff;
        synchronized (f36298x) {
            if (!f36300z) {
                if (!f36299y) {
                    throw new IllegalStateException("Take off must be called before shared()");
                }
            }
            waitForTakeOff = waitForTakeOff(0);
        }
        return waitForTakeOff;
    }

    public static void takeOff(@NonNull Application application) {
        takeOff(application, (AirshipConfigOptions) null, (OnReadyCallback) null);
    }

    @Nullable
    public static UAirship waitForTakeOff(long j10) {
        synchronized (f36298x) {
            if (f36299y) {
                UAirship uAirship = C;
                return uAirship;
            }
            if (j10 > 0) {
                try {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    long j11 = j10;
                    while (!f36299y && j11 > 0) {
                        f36298x.wait(j11);
                        j11 = j10 - (SystemClock.elapsedRealtime() - elapsedRealtime);
                    }
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            } else {
                while (!f36299y) {
                    f36298x.wait();
                }
            }
            if (f36299y) {
                UAirship uAirship2 = C;
                return uAirship2;
            }
            return null;
        }
    }

    public boolean deepLink(@NonNull String str) {
        Uri parse = Uri.parse(str);
        if (!"uairship".equals(parse.getScheme())) {
            DeepLinkListener deepLinkListener = getDeepLinkListener();
            if (deepLinkListener == null || !deepLinkListener.onDeepLink(str)) {
                return false;
            }
            return true;
        } else if (e(parse, getApplicationContext())) {
            return true;
        } else {
            for (AirshipComponent onAirshipDeepLink : getComponents()) {
                if (onAirshipDeepLink.onAirshipDeepLink(parse)) {
                    return true;
                }
            }
            DeepLinkListener deepLinkListener2 = getDeepLinkListener();
            if (deepLinkListener2 != null && deepLinkListener2.onDeepLink(str)) {
                return true;
            }
            UALog.d("Airship deep link not handled: %s", str);
            return true;
        }
    }

    @Nullable
    public AccengageNotificationHandler getAccengageNotificationHandler() {
        return this.f36317q;
    }

    @NonNull
    public ActionRegistry getActionRegistry() {
        return this.f36304d;
    }

    @NonNull
    public AirshipConfigOptions getAirshipConfigOptions() {
        return this.f36305e;
    }

    @NonNull
    public Analytics getAnalytics() {
        return this.f36306f;
    }

    @NonNull
    public ApplicationMetrics getApplicationMetrics() {
        return this.f36307g;
    }

    @NonNull
    public AirshipChannel getChannel() {
        return this.f36310j;
    }

    @NonNull
    public ChannelCapture getChannelCapture() {
        return this.f36315o;
    }

    @Nullable
    public <T extends AirshipComponent> T getComponent(@NonNull Class<T> cls) {
        T t10 = (AirshipComponent) this.f36302b.get(cls);
        if (t10 == null) {
            Iterator it = this.f36303c.iterator();
            while (true) {
                if (!it.hasNext()) {
                    t10 = null;
                    break;
                }
                T t11 = (AirshipComponent) it.next();
                if (t11.getClass().equals(cls)) {
                    this.f36302b.put(cls, t11);
                    t10 = t11;
                    break;
                }
            }
        }
        if (t10 != null) {
            return t10;
        }
        return null;
    }

    @NonNull
    public List<AirshipComponent> getComponents() {
        return this.f36303c;
    }

    @NonNull
    public Contact getContact() {
        return this.f36321u;
    }

    @Nullable
    public DeepLinkListener getDeepLinkListener() {
        return this.f36301a;
    }

    @NonNull
    public ImageLoader getImageLoader() {
        if (this.f36316p == null) {
            this.f36316p = new DefaultImageLoader(getApplicationContext());
        }
        return this.f36316p;
    }

    public Locale getLocale() {
        return this.f36319s.getLocale();
    }

    @NonNull
    public LocaleManager getLocaleManager() {
        return this.f36319s;
    }

    @Nullable
    public AirshipLocationClient getLocationClient() {
        return this.f36311k;
    }

    @NonNull
    public PermissionsManager getPermissionsManager() {
        return this.f36322v;
    }

    public int getPlatformType() {
        return this.f36318r.getPlatform();
    }

    @NonNull
    public PrivacyManager getPrivacyManager() {
        return this.f36320t;
    }

    @NonNull
    public PushManager getPushManager() {
        return this.f36309i;
    }

    @NonNull
    public RemoteData getRemoteData() {
        return this.f36313m;
    }

    @NonNull
    public AirshipRuntimeConfig getRuntimeConfig() {
        return this.f36318r;
    }

    @NonNull
    public UrlAllowList getUrlAllowList() {
        return this.f36312l;
    }

    @Deprecated
    public boolean isDataCollectionEnabled() {
        return this.f36320t.isAnyFeatureEnabled();
    }

    @NonNull
    public <T extends AirshipComponent> T requireComponent(@NonNull Class<T> cls) {
        T component = getComponent(cls);
        if (component != null) {
            return component;
        }
        throw new IllegalArgumentException("Unable to find component " + cls);
    }

    public void setDataCollectionEnabled(boolean z10) {
        if (z10) {
            this.f36320t.setEnabledFeatures(119);
            return;
        }
        this.f36320t.setEnabledFeatures(0);
    }

    public void setDeepLinkListener(@Nullable DeepLinkListener deepLinkListener) {
        this.f36301a = deepLinkListener;
    }

    public void setImageLoader(@NonNull ImageLoader imageLoader) {
        this.f36316p = imageLoader;
    }

    public void setLocaleOverride(@Nullable Locale locale) {
        this.f36319s.setLocaleOverride(locale);
    }

    public static void takeOff(@NonNull Application application, @Nullable OnReadyCallback onReadyCallback) {
        takeOff(application, (AirshipConfigOptions) null, onReadyCallback);
    }

    public static void takeOff(@NonNull Application application, @Nullable AirshipConfigOptions airshipConfigOptions) {
        takeOff(application, airshipConfigOptions, (OnReadyCallback) null);
    }

    public static void takeOff(@NonNull Application application, @Nullable AirshipConfigOptions airshipConfigOptions, @Nullable OnReadyCallback onReadyCallback) {
        if (application != null) {
            if (Looper.myLooper() == null || Looper.getMainLooper() != Looper.myLooper()) {
                UALog.e("takeOff() must be called on the main thread!", new Object[0]);
            }
            A = ProcessUtils.isMainProcess(application);
            a.a(application);
            if (LOG_TAKE_OFF_STACKTRACE) {
                StringBuilder sb2 = new StringBuilder();
                for (StackTraceElement stackTraceElement : new Exception().getStackTrace()) {
                    sb2.append("\n\tat ");
                    sb2.append(stackTraceElement.toString());
                }
                UALog.d("Takeoff stack trace: %s", sb2.toString());
            }
            synchronized (f36298x) {
                if (!f36299y) {
                    if (!f36300z) {
                        UALog.i("Airship taking off!", new Object[0]);
                        f36300z = true;
                        B = application;
                        AirshipExecutors.threadPoolExecutor().execute(new b(application, airshipConfigOptions, onReadyCallback));
                        return;
                    }
                }
                UALog.e("You can only call takeOff() once.", new Object[0]);
                return;
            }
        }
        throw new IllegalArgumentException("Application argument must not be null");
    }

    @NonNull
    public static Cancelable shared(@NonNull OnReadyCallback onReadyCallback) {
        return shared((Looper) null, onReadyCallback);
    }

    @NonNull
    public static Cancelable shared(@Nullable Looper looper, @NonNull OnReadyCallback onReadyCallback) {
        a aVar = new a(looper, onReadyCallback);
        List<CancelableOperation> list = D;
        synchronized (list) {
            if (E) {
                list.add(aVar);
            } else {
                aVar.run();
            }
        }
        return aVar;
    }
}
