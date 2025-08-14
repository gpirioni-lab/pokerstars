package com.urbanairship.analytics;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.urbanairship.AirshipComponent;
import com.urbanairship.AirshipExecutors;
import com.urbanairship.PreferenceDataStore;
import com.urbanairship.PrivacyManager;
import com.urbanairship.UALog;
import com.urbanairship.UAirship;
import com.urbanairship.analytics.AssociatedIdentifiers;
import com.urbanairship.analytics.data.EventManager;
import com.urbanairship.analytics.location.RegionEvent;
import com.urbanairship.app.ActivityMonitor;
import com.urbanairship.app.ApplicationListener;
import com.urbanairship.app.GlobalActivityMonitor;
import com.urbanairship.channel.AirshipChannel;
import com.urbanairship.channel.AirshipChannelListener;
import com.urbanairship.config.AirshipRuntimeConfig;
import com.urbanairship.job.JobInfo;
import com.urbanairship.job.JobResult;
import com.urbanairship.json.JsonException;
import com.urbanairship.json.JsonSerializable;
import com.urbanairship.json.JsonValue;
import com.urbanairship.locale.LocaleManager;
import com.urbanairship.permission.Permission;
import com.urbanairship.permission.PermissionStatus;
import com.urbanairship.permission.PermissionsManager;
import com.urbanairship.util.UAStringUtil;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

public class Analytics extends AirshipComponent {
    @NonNull
    public static final String EXTENSION_CORDOVA = "cordova";
    @NonNull
    public static final String EXTENSION_FLUTTER = "flutter";
    @NonNull
    public static final String EXTENSION_REACT_NATIVE = "react-native";
    @NonNull
    public static final String EXTENSION_TITANIUM = "titanium";
    @NonNull
    public static final String EXTENSION_UNITY = "unity";
    @NonNull
    public static final String EXTENSION_XAMARIN = "xamarin";

    /* renamed from: e  reason: collision with root package name */
    private final ActivityMonitor f36404e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public final EventManager f36405f;

    /* renamed from: g  reason: collision with root package name */
    private final ApplicationListener f36406g;

    /* renamed from: h  reason: collision with root package name */
    private final AirshipRuntimeConfig f36407h;

    /* renamed from: i  reason: collision with root package name */
    private final AirshipChannel f36408i;

    /* renamed from: j  reason: collision with root package name */
    private final Executor f36409j;

    /* renamed from: k  reason: collision with root package name */
    private final LocaleManager f36410k;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public final PrivacyManager f36411l;

    /* renamed from: m  reason: collision with root package name */
    private final PermissionsManager f36412m;

    /* renamed from: n  reason: collision with root package name */
    private final List<AnalyticsListener> f36413n;

    /* renamed from: o  reason: collision with root package name */
    private final List<EventListener> f36414o;

    /* renamed from: p  reason: collision with root package name */
    private final List<AnalyticsHeaderDelegate> f36415p;
    /* access modifiers changed from: private */

    /* renamed from: q  reason: collision with root package name */
    public final Object f36416q;
    /* access modifiers changed from: private */

    /* renamed from: r  reason: collision with root package name */
    public String f36417r;

    /* renamed from: s  reason: collision with root package name */
    private String f36418s;

    /* renamed from: t  reason: collision with root package name */
    private String f36419t;

    /* renamed from: u  reason: collision with root package name */
    private String f36420u;

    /* renamed from: v  reason: collision with root package name */
    private String f36421v;

    /* renamed from: w  reason: collision with root package name */
    private long f36422w;
    @NonNull

    /* renamed from: x  reason: collision with root package name */
    private final List<String> f36423x;

    public interface AnalyticsHeaderDelegate {
        @NonNull
        Map<String, String> onCreateAnalyticsHeaders();
    }

    public interface EventListener {
        void onEventAdded(@NonNull Event event, @NonNull String str);
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ExtensionName {
    }

    class a implements ApplicationListener {
        a() {
        }

        public void onBackground(long j10) {
            Analytics.this.r(j10);
        }

        public void onForeground(long j10) {
            Analytics.this.s(j10);
        }
    }

    class b implements AirshipChannelListener {
        b() {
        }

        public void onChannelCreated(@NonNull String str) {
            Analytics.this.uploadEvents();
        }
    }

    class c implements PrivacyManager.Listener {
        c() {
        }

        public void onEnabledFeaturesChanged() {
            if (!Analytics.this.f36411l.isEnabled(16)) {
                Analytics.this.n();
                synchronized (Analytics.this.f36416q) {
                    Analytics.this.c().remove("com.urbanairship.analytics.ASSOCIATED_IDENTIFIERS");
                }
            }
        }
    }

    class d implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Event f36427a;

        d(Event event) {
            this.f36427a = event;
        }

        public void run() {
            Analytics.this.f36405f.addEvent(this.f36427a, Analytics.this.f36417r);
        }
    }

    class e implements Runnable {
        e() {
        }

        public void run() {
            UALog.i("Deleting all analytic events.", new Object[0]);
            Analytics.this.f36405f.deleteEvents();
        }
    }

    class f extends AssociatedIdentifiers.Editor {
        f() {
        }

        /* access modifiers changed from: package-private */
        public void a(boolean z10, @NonNull Map<String, String> map, @NonNull List<String> list) {
            synchronized (Analytics.this.f36416q) {
                if (!Analytics.this.isEnabled()) {
                    UALog.w("Analytics - Unable to track associated identifiers when analytics is disabled.", new Object[0]);
                    return;
                }
                HashMap hashMap = new HashMap();
                AssociatedIdentifiers associatedIdentifiers = Analytics.this.getAssociatedIdentifiers();
                if (!z10) {
                    hashMap.putAll(associatedIdentifiers.getIds());
                }
                hashMap.putAll(map);
                for (String remove : list) {
                    hashMap.remove(remove);
                }
                AssociatedIdentifiers associatedIdentifiers2 = new AssociatedIdentifiers(hashMap);
                if (associatedIdentifiers.getIds().equals(associatedIdentifiers2.getIds())) {
                    UALog.i("Skipping analytics event addition for duplicate associated identifiers.", new Object[0]);
                    return;
                }
                Analytics.this.c().put("com.urbanairship.analytics.ASSOCIATED_IDENTIFIERS", (JsonSerializable) associatedIdentifiers2);
                Analytics.this.addEvent(new c(associatedIdentifiers2));
            }
        }
    }

    public Analytics(@NonNull Context context, @NonNull PreferenceDataStore preferenceDataStore, @NonNull AirshipRuntimeConfig airshipRuntimeConfig, @NonNull PrivacyManager privacyManager, @NonNull AirshipChannel airshipChannel, @NonNull LocaleManager localeManager, @NonNull PermissionsManager permissionsManager) {
        this(context, preferenceDataStore, airshipRuntimeConfig, privacyManager, airshipChannel, GlobalActivityMonitor.shared(context), localeManager, AirshipExecutors.newSerialExecutor(), new EventManager(context, preferenceDataStore, airshipRuntimeConfig), permissionsManager);
    }

    private void m(@NonNull Event event) {
        for (EventListener onEventAdded : this.f36414o) {
            onEventAdded.onEventAdded(event, getSessionId());
        }
        for (AnalyticsListener next : this.f36413n) {
            String type = event.getType();
            type.hashCode();
            if (!type.equals(RegionEvent.TYPE)) {
                if (type.equals("enhanced_custom_event") && (event instanceof CustomEvent)) {
                    next.onCustomEventAdded((CustomEvent) event);
                }
            } else if (event instanceof RegionEvent) {
                next.onRegionEventAdded((RegionEvent) event);
            }
        }
    }

    /* access modifiers changed from: private */
    public void n() {
        this.f36409j.execute(new e());
    }

    private Map<String, String> o() {
        String str;
        HashMap hashMap = new HashMap();
        for (AnalyticsHeaderDelegate onCreateAnalyticsHeaders : this.f36415p) {
            hashMap.putAll(onCreateAnalyticsHeaders.onCreateAnalyticsHeaders());
        }
        for (Permission next : this.f36412m.getConfiguredPermissions()) {
            try {
                PermissionStatus permissionStatus = this.f36412m.checkPermissionStatus(next).get();
                if (permissionStatus != null) {
                    hashMap.put("X-UA-Permission-" + next.getValue(), permissionStatus.getValue());
                }
            } catch (Exception e10) {
                UALog.e(e10, "Failed to get status for permission %s", next);
            }
        }
        hashMap.put("X-UA-Package-Name", p());
        hashMap.put("X-UA-Package-Version", q());
        hashMap.put("X-UA-Android-Version-Code", String.valueOf(Build.VERSION.SDK_INT));
        if (this.f36407h.getPlatform() == 1) {
            str = "amazon";
        } else {
            str = "android";
        }
        hashMap.put("X-UA-Device-Family", str);
        hashMap.put("X-UA-Lib-Version", UAirship.getVersion());
        hashMap.put("X-UA-App-Key", this.f36407h.getConfigOptions().appKey);
        hashMap.put("X-UA-In-Production", Boolean.toString(this.f36407h.getConfigOptions().inProduction));
        hashMap.put("X-UA-Channel-ID", this.f36408i.getId());
        hashMap.put("X-UA-Push-Address", this.f36408i.getId());
        if (!this.f36423x.isEmpty()) {
            hashMap.put("X-UA-Frameworks", UAStringUtil.join(this.f36423x, ","));
        }
        hashMap.put("X-UA-Device-Model", Build.MODEL);
        hashMap.put("X-UA-Timezone", TimeZone.getDefault().getID());
        Locale locale = this.f36410k.getLocale();
        if (!UAStringUtil.isEmpty(locale.getLanguage())) {
            hashMap.put("X-UA-Locale-Language", locale.getLanguage());
            if (!UAStringUtil.isEmpty(locale.getCountry())) {
                hashMap.put("X-UA-Locale-Country", locale.getCountry());
            }
            if (!UAStringUtil.isEmpty(locale.getVariant())) {
                hashMap.put("X-UA-Locale-Variant", locale.getVariant());
            }
        }
        return hashMap;
    }

    @Nullable
    private String p() {
        try {
            return b().getPackageManager().getPackageInfo(b().getPackageName(), 0).packageName;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    @Nullable
    private String q() {
        try {
            return b().getPackageManager().getPackageInfo(b().getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    public void addAnalyticsListener(@NonNull AnalyticsListener analyticsListener) {
        this.f36413n.add(analyticsListener);
    }

    public void addEvent(@NonNull Event event) {
        if (event == null || !event.isValid()) {
            UALog.e("Analytics - Invalid event: %s", event);
        } else if (!isEnabled()) {
            UALog.d("Disabled ignoring event: %s", event.getType());
        } else {
            UALog.v("Adding event: %s", event.getType());
            this.f36409j.execute(new d(event));
            m(event);
        }
    }

    public void addEventListener(@NonNull EventListener eventListener) {
        this.f36414o.add(eventListener);
    }

    public void addHeaderDelegate(@NonNull AnalyticsHeaderDelegate analyticsHeaderDelegate) {
        this.f36415p.add(analyticsHeaderDelegate);
    }

    /* access modifiers changed from: protected */
    public void d() {
        super.d();
        this.f36404e.addApplicationListener(this.f36406g);
        if (this.f36404e.isAppForegrounded()) {
            s(System.currentTimeMillis());
        }
        this.f36408i.addChannelListener(new b());
        this.f36411l.addListener(new c());
    }

    @NonNull
    public AssociatedIdentifiers.Editor editAssociatedIdentifiers() {
        return new f();
    }

    @NonNull
    public AssociatedIdentifiers getAssociatedIdentifiers() {
        synchronized (this.f36416q) {
            try {
                JsonValue jsonValue = c().getJsonValue("com.urbanairship.analytics.ASSOCIATED_IDENTIFIERS");
                if (!jsonValue.isNull()) {
                    AssociatedIdentifiers fromJson = AssociatedIdentifiers.fromJson(jsonValue);
                    return fromJson;
                }
            } catch (JsonException e10) {
                UALog.e(e10, "Unable to parse associated identifiers.", new Object[0]);
                c().remove("com.urbanairship.analytics.ASSOCIATED_IDENTIFIERS");
            } catch (Throwable th2) {
                throw th2;
            }
            AssociatedIdentifiers associatedIdentifiers = new AssociatedIdentifiers();
            return associatedIdentifiers;
        }
    }

    public int getComponentGroup() {
        return 1;
    }

    @Nullable
    public String getConversionMetadata() {
        return this.f36419t;
    }

    @Nullable
    public String getConversionSendId() {
        return this.f36418s;
    }

    @NonNull
    public String getSessionId() {
        return this.f36417r;
    }

    public boolean isAppInForeground() {
        return this.f36404e.isAppForegrounded();
    }

    public boolean isEnabled() {
        if (isComponentEnabled() && this.f36407h.getConfigOptions().analyticsEnabled) {
            if (this.f36411l.isEnabled(16)) {
                return true;
            }
        }
        return false;
    }

    @NonNull
    public JobResult onPerformJob(@NonNull UAirship uAirship, @NonNull JobInfo jobInfo) {
        if (!EventManager.ACTION_SEND.equals(jobInfo.getAction())) {
            return JobResult.SUCCESS;
        }
        if (!isEnabled()) {
            return JobResult.SUCCESS;
        }
        String id2 = this.f36408i.getId();
        if (id2 == null) {
            UALog.d("No channel ID, skipping analytics send.", new Object[0]);
            return JobResult.SUCCESS;
        } else if (!this.f36405f.uploadEvents(id2, o())) {
            return JobResult.RETRY;
        } else {
            return JobResult.SUCCESS;
        }
    }

    /* access modifiers changed from: package-private */
    public void r(long j10) {
        trackScreen((String) null);
        addEvent(new a(j10));
        setConversionSendId((String) null);
        setConversionMetadata((String) null);
        if (this.f36411l.isEnabled(16)) {
            this.f36405f.scheduleEventUpload(0, TimeUnit.MILLISECONDS);
        }
    }

    public void registerSDKExtension(@NonNull String str, @NonNull String str2) {
        String lowerCase = str.toLowerCase();
        String replace = str2.replace(",", "");
        List<String> list = this.f36423x;
        list.add(lowerCase + ":" + replace);
    }

    public void removeAnalyticsListener(@NonNull AnalyticsListener analyticsListener) {
        this.f36413n.remove(analyticsListener);
    }

    /* access modifiers changed from: package-private */
    public void s(long j10) {
        String uuid = UUID.randomUUID().toString();
        this.f36417r = uuid;
        UALog.d("New session: %s", uuid);
        if (this.f36420u == null) {
            trackScreen(this.f36421v);
        }
        addEvent(new b(j10));
    }

    public void setConversionMetadata(@Nullable String str) {
        UALog.d("Setting conversion metadata: %s", str);
        this.f36419t = str;
    }

    public void setConversionSendId(@Nullable String str) {
        UALog.d("Setting conversion send ID: %s", str);
        this.f36418s = str;
    }

    @Deprecated
    public void setEnabled(boolean z10) {
        if (z10) {
            this.f36411l.enable(16);
            return;
        }
        this.f36411l.disable(16);
    }

    /* access modifiers changed from: protected */
    public void tearDown() {
        this.f36404e.removeApplicationListener(this.f36406g);
    }

    public void trackScreen(@Nullable String str) {
        String str2 = this.f36420u;
        if (str2 == null || !str2.equals(str)) {
            String str3 = this.f36420u;
            if (str3 != null) {
                e eVar = new e(str3, this.f36421v, this.f36422w, System.currentTimeMillis());
                this.f36421v = this.f36420u;
                addEvent(eVar);
            }
            this.f36420u = str;
            if (str != null) {
                for (AnalyticsListener onScreenTracked : this.f36413n) {
                    onScreenTracked.onScreenTracked(str);
                }
            }
            this.f36422w = System.currentTimeMillis();
        }
    }

    public void uploadEvents() {
        if (this.f36411l.isEnabled(16)) {
            this.f36405f.scheduleEventUpload(10, TimeUnit.SECONDS);
        }
    }

    @VisibleForTesting
    Analytics(@NonNull Context context, @NonNull PreferenceDataStore preferenceDataStore, @NonNull AirshipRuntimeConfig airshipRuntimeConfig, @NonNull PrivacyManager privacyManager, @NonNull AirshipChannel airshipChannel, @NonNull ActivityMonitor activityMonitor, @NonNull LocaleManager localeManager, @NonNull Executor executor, @NonNull EventManager eventManager, @NonNull PermissionsManager permissionsManager) {
        super(context, preferenceDataStore);
        this.f36413n = new CopyOnWriteArrayList();
        this.f36414o = new CopyOnWriteArrayList();
        this.f36415p = new CopyOnWriteArrayList();
        this.f36416q = new Object();
        this.f36423x = new ArrayList();
        this.f36407h = airshipRuntimeConfig;
        this.f36411l = privacyManager;
        this.f36408i = airshipChannel;
        this.f36404e = activityMonitor;
        this.f36410k = localeManager;
        this.f36409j = executor;
        this.f36405f = eventManager;
        this.f36412m = permissionsManager;
        this.f36417r = UUID.randomUUID().toString();
        this.f36406g = new a();
    }
}
