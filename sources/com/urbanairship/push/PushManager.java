package com.urbanairship.push;

import android.content.Context;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.util.c;
import com.urbanairship.AirshipComponent;
import com.urbanairship.AirshipExecutors;
import com.urbanairship.Predicate;
import com.urbanairship.PreferenceDataStore;
import com.urbanairship.PrivacyManager;
import com.urbanairship.PushProviders;
import com.urbanairship.R;
import com.urbanairship.UALog;
import com.urbanairship.UAirship;
import com.urbanairship.analytics.Analytics;
import com.urbanairship.app.ActivityMonitor;
import com.urbanairship.app.GlobalActivityMonitor;
import com.urbanairship.app.SimpleApplicationListener;
import com.urbanairship.base.Supplier;
import com.urbanairship.channel.AirshipChannel;
import com.urbanairship.channel.ChannelRegistrationPayload;
import com.urbanairship.config.AirshipRuntimeConfig;
import com.urbanairship.job.JobDispatcher;
import com.urbanairship.job.JobInfo;
import com.urbanairship.job.JobResult;
import com.urbanairship.json.JsonException;
import com.urbanairship.json.JsonList;
import com.urbanairship.json.JsonValue;
import com.urbanairship.permission.Permission;
import com.urbanairship.permission.PermissionRequestResult;
import com.urbanairship.permission.PermissionStatus;
import com.urbanairship.permission.PermissionsManager;
import com.urbanairship.push.PushProvider;
import com.urbanairship.push.c;
import com.urbanairship.push.notifications.AirshipNotificationProvider;
import com.urbanairship.push.notifications.NotificationActionButtonGroup;
import com.urbanairship.push.notifications.NotificationChannelRegistry;
import com.urbanairship.push.notifications.NotificationProvider;
import com.urbanairship.util.UAStringUtil;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import ui.b;
import ui.d;
import ui.e;
import ui.f;
import ui.g;
import ui.h;
import ui.i;

public class PushManager extends AirshipComponent {
    @NonNull
    public static final String ACTION_NOTIFICATION_DISMISSED = "com.urbanairship.push.ACTION_NOTIFICATION_DISMISSED";
    @NonNull
    public static final String ACTION_NOTIFICATION_RESPONSE = "com.urbanairship.push.ACTION_NOTIFICATION_RESPONSE";
    @NonNull
    public static final String EXTRA_NOTIFICATION_ACTION_BUTTON_DESCRIPTION = "com.urbanairship.push.EXTRA_NOTIFICATION_ACTION_BUTTON_DESCRIPTION";
    @NonNull
    public static final String EXTRA_NOTIFICATION_BUTTON_ACTIONS_PAYLOAD = "com.urbanairship.push.EXTRA_NOTIFICATION_BUTTON_ACTIONS_PAYLOAD";
    @NonNull
    public static final String EXTRA_NOTIFICATION_BUTTON_FOREGROUND = "com.urbanairship.push.EXTRA_NOTIFICATION_BUTTON_FOREGROUND";
    @NonNull
    public static final String EXTRA_NOTIFICATION_BUTTON_ID = "com.urbanairship.push.EXTRA_NOTIFICATION_BUTTON_ID";
    @NonNull
    public static final String EXTRA_NOTIFICATION_CONTENT_INTENT = "com.urbanairship.push.EXTRA_NOTIFICATION_CONTENT_INTENT";
    @NonNull
    public static final String EXTRA_NOTIFICATION_DELETE_INTENT = "com.urbanairship.push.EXTRA_NOTIFICATION_DELETE_INTENT";
    @NonNull
    public static final String EXTRA_NOTIFICATION_ID = "com.urbanairship.push.NOTIFICATION_ID";
    @NonNull
    public static final String EXTRA_NOTIFICATION_TAG = "com.urbanairship.push.NOTIFICATION_TAG";
    @NonNull
    public static final String EXTRA_PUSH_MESSAGE_BUNDLE = "com.urbanairship.push.EXTRA_PUSH_MESSAGE_BUNDLE";
    static final ExecutorService F = AirshipExecutors.threadPoolExecutor();
    private Boolean A;
    private volatile boolean B;
    private volatile boolean C;
    private volatile Predicate<PushMessage> D;
    final PushNotificationStatusObserver E;

    /* renamed from: e  reason: collision with root package name */
    private final String f37510e;

    /* renamed from: f  reason: collision with root package name */
    private final Context f37511f;

    /* renamed from: g  reason: collision with root package name */
    private final Analytics f37512g;

    /* renamed from: h  reason: collision with root package name */
    private final AirshipRuntimeConfig f37513h;

    /* renamed from: i  reason: collision with root package name */
    private final Supplier<PushProviders> f37514i;

    /* renamed from: j  reason: collision with root package name */
    private final PermissionsManager f37515j;

    /* renamed from: k  reason: collision with root package name */
    private NotificationProvider f37516k;

    /* renamed from: l  reason: collision with root package name */
    private final Map<String, NotificationActionButtonGroup> f37517l;

    /* renamed from: m  reason: collision with root package name */
    private final PreferenceDataStore f37518m;

    /* renamed from: n  reason: collision with root package name */
    private final ActivityMonitor f37519n;

    /* renamed from: o  reason: collision with root package name */
    private final JobDispatcher f37520o;

    /* renamed from: p  reason: collision with root package name */
    private final NotificationChannelRegistry f37521p;

    /* renamed from: q  reason: collision with root package name */
    private final PrivacyManager f37522q;

    /* renamed from: r  reason: collision with root package name */
    private final AirshipNotificationManager f37523r;

    /* renamed from: s  reason: collision with root package name */
    private NotificationListener f37524s;

    /* renamed from: t  reason: collision with root package name */
    private final List<PushTokenListener> f37525t;

    /* renamed from: u  reason: collision with root package name */
    private final List<PushListener> f37526u;

    /* renamed from: v  reason: collision with root package name */
    private final List<PushListener> f37527v;

    /* renamed from: w  reason: collision with root package name */
    private final List<InternalNotificationListener> f37528w;

    /* renamed from: x  reason: collision with root package name */
    private final Object f37529x;

    /* renamed from: y  reason: collision with root package name */
    private final AirshipChannel f37530y;

    /* renamed from: z  reason: collision with root package name */
    private PushProvider f37531z;

    class a extends SimpleApplicationListener {
        a() {
        }

        public void onForeground(long j10) {
            PushManager.this.o();
        }
    }

    public PushManager(@NonNull Context context, @NonNull PreferenceDataStore preferenceDataStore, @NonNull AirshipRuntimeConfig airshipRuntimeConfig, @NonNull PrivacyManager privacyManager, @NonNull Supplier<PushProviders> supplier, @NonNull AirshipChannel airshipChannel, @NonNull Analytics analytics, @NonNull PermissionsManager permissionsManager) {
        this(context, preferenceDataStore, airshipRuntimeConfig, privacyManager, supplier, airshipChannel, analytics, permissionsManager, JobDispatcher.shared(context), b.a(context), GlobalActivityMonitor.shared(context));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A(Permission permission, PermissionStatus permissionStatus) {
        if (permission == Permission.DISPLAY_NOTIFICATIONS) {
            this.f37530y.updateRegistration();
            J();
        }
    }

    @Nullable
    private PushProvider F() {
        PushProvider provider;
        String string = this.f37518m.getString("com.urbanairship.application.device.PUSH_PROVIDER", (String) null);
        PushProviders pushProviders = (PushProviders) c.c(this.f37514i.get());
        if (!UAStringUtil.isEmpty(string) && (provider = pushProviders.getProvider(this.f37513h.getPlatform(), string)) != null) {
            return provider;
        }
        PushProvider bestProvider = pushProviders.getBestProvider(this.f37513h.getPlatform());
        if (bestProvider != null) {
            this.f37518m.put("com.urbanairship.application.device.PUSH_PROVIDER", bestProvider.getClass().toString());
        }
        return bestProvider;
    }

    private boolean H() {
        if (!this.f37522q.isEnabled(4) || !isComponentEnabled() || !this.f37519n.isAppForegrounded() || !this.C || !getUserNotificationsEnabled() || !this.f37518m.getBoolean("com.urbanairship.push.REQUEST_PERMISSION_KEY", true) || !this.f37513h.getConfigOptions().isPromptForPermissionOnUserNotificationsEnabled) {
            return false;
        }
        return true;
    }

    private void I() {
        if (this.f37522q.isEnabled(4) && isComponentEnabled()) {
            Boolean bool = this.A;
            if (bool == null || !bool.booleanValue()) {
                this.A = Boolean.TRUE;
                if (this.f37531z == null) {
                    this.f37531z = F();
                    String string = this.f37518m.getString("com.urbanairship.push.PUSH_DELIVERY_TYPE", (String) null);
                    PushProvider pushProvider = this.f37531z;
                    if (pushProvider == null || !pushProvider.getDeliveryType().equals(string)) {
                        q();
                    }
                }
                if (this.B) {
                    s();
                }
            }
        } else if (this.A == null || this.B) {
            this.A = Boolean.FALSE;
            this.f37518m.remove("com.urbanairship.push.PUSH_DELIVERY_TYPE");
            this.f37518m.remove("com.urbanairship.push.REGISTRATION_TOKEN_KEY");
            this.B = true;
        }
    }

    private void J() {
        this.E.update(getPushNotificationStatus());
    }

    /* access modifiers changed from: private */
    public void o() {
        p((Runnable) null);
    }

    private void p(@Nullable Runnable runnable) {
        if (this.f37522q.isEnabled(4) && isComponentEnabled()) {
            this.f37515j.checkPermissionStatus(Permission.DISPLAY_NOTIFICATIONS, new ui.a(this, runnable));
        }
    }

    private void q() {
        this.f37518m.remove("com.urbanairship.push.REGISTRATION_TOKEN_KEY");
        this.f37518m.remove("com.urbanairship.push.PUSH_DELIVERY_TYPE");
        J();
    }

    /* access modifiers changed from: private */
    @NonNull
    public Map<String, String> r() {
        if (isComponentEnabled()) {
            if (this.f37522q.isEnabled(4)) {
                HashMap hashMap = new HashMap();
                hashMap.put("X-UA-Channel-Opted-In", Boolean.toString(isOptIn()));
                hashMap.put("X-UA-Channel-Background-Enabled", Boolean.toString(isPushAvailable()));
                return hashMap;
            }
        }
        return Collections.emptyMap();
    }

    private void s() {
        this.f37520o.dispatch(JobInfo.newBuilder().setAction("ACTION_UPDATE_PUSH_REGISTRATION").setAirshipComponent(PushManager.class).setConflictStrategy(0).build());
    }

    /* access modifiers changed from: private */
    @NonNull
    public ChannelRegistrationPayload.Builder t(@NonNull ChannelRegistrationPayload.Builder builder) {
        if (!isComponentEnabled()) {
            return builder;
        }
        if (!this.f37522q.isEnabled(4)) {
            return builder;
        }
        if (getPushToken() == null) {
            E(false);
        }
        String pushToken = getPushToken();
        builder.setPushAddress(pushToken);
        PushProvider pushProvider = getPushProvider();
        if (!(pushToken == null || pushProvider == null || pushProvider.getPlatform() != 2)) {
            builder.setDeliveryType(pushProvider.getDeliveryType());
        }
        return builder.setOptIn(isOptIn()).setBackgroundEnabled(isPushAvailable());
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void w(Runnable runnable, PermissionRequestResult permissionRequestResult) {
        if (runnable != null) {
            runnable.run();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x(Runnable runnable, PermissionStatus permissionStatus) {
        if (permissionStatus == PermissionStatus.GRANTED) {
            this.f37518m.put("com.urbanairship.push.REQUEST_PERMISSION_KEY", false);
            if (runnable != null) {
                runnable.run();
            }
        } else if (H()) {
            this.f37515j.requestPermission(Permission.DISPLAY_NOTIFICATIONS, (androidx.core.util.a<PermissionRequestResult>) new d(runnable));
            this.f37518m.put("com.urbanairship.push.REQUEST_PERMISSION_KEY", false);
        } else if (runnable != null) {
            runnable.run();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y() {
        I();
        J();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z(Permission permission) {
        if (permission == Permission.DISPLAY_NOTIFICATIONS) {
            this.f37522q.enable(4);
            this.f37518m.put("com.urbanairship.push.USER_NOTIFICATIONS_ENABLED", true);
            this.f37530y.updateRegistration();
            J();
        }
    }

    /* access modifiers changed from: package-private */
    public void B(@NonNull PushMessage pushMessage, int i10, @Nullable String str) {
        NotificationListener notificationListener;
        if (isComponentEnabled()) {
            if (this.f37522q.isEnabled(4) && (notificationListener = this.f37524s) != null) {
                notificationListener.onNotificationPosted(new NotificationInfo(pushMessage, i10, str));
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void C(@NonNull PushMessage pushMessage, boolean z10) {
        if (isComponentEnabled()) {
            boolean z11 = true;
            if (this.f37522q.isEnabled(4)) {
                for (PushListener onPushReceived : this.f37527v) {
                    onPushReceived.onPushReceived(pushMessage, z10);
                }
                if (!pushMessage.isRemoteDataUpdate() && !pushMessage.b()) {
                    z11 = false;
                }
                if (!z11) {
                    for (PushListener onPushReceived2 : this.f37526u) {
                        onPushReceived2.onPushReceived(pushMessage, z10);
                    }
                }
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void D(@Nullable Class<? extends PushProvider> cls, @Nullable String str) {
        PushProvider pushProvider;
        if (this.f37522q.isEnabled(4) && (pushProvider = this.f37531z) != null) {
            if (cls != null && pushProvider.getClass().equals(cls)) {
                String string = this.f37518m.getString("com.urbanairship.push.REGISTRATION_TOKEN_KEY", (String) null);
                if (str != null && !UAStringUtil.equals(str, string)) {
                    q();
                }
            }
            s();
        }
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public JobResult E(boolean z10) {
        this.B = false;
        String pushToken = getPushToken();
        PushProvider pushProvider = this.f37531z;
        if (pushProvider == null) {
            UALog.i("PushManager - Push registration failed. Missing push provider.", new Object[0]);
            return JobResult.SUCCESS;
        } else if (!pushProvider.isAvailable(this.f37511f)) {
            UALog.w("PushManager - Push registration failed. Push provider unavailable: %s", pushProvider);
            return JobResult.RETRY;
        } else {
            try {
                String registrationToken = pushProvider.getRegistrationToken(this.f37511f);
                if (registrationToken != null && !UAStringUtil.equals(registrationToken, pushToken)) {
                    UALog.i("PushManager - Push registration updated.", new Object[0]);
                    this.f37518m.put("com.urbanairship.push.PUSH_DELIVERY_TYPE", pushProvider.getDeliveryType());
                    this.f37518m.put("com.urbanairship.push.REGISTRATION_TOKEN_KEY", registrationToken);
                    J();
                    for (PushTokenListener onPushTokenUpdated : this.f37525t) {
                        onPushTokenUpdated.onPushTokenUpdated(registrationToken);
                    }
                    if (z10) {
                        this.f37530y.updateRegistration();
                    }
                }
                return JobResult.SUCCESS;
            } catch (PushProvider.RegistrationException e10) {
                if (e10.isRecoverable()) {
                    UALog.d("Push registration failed with error: %s. Will retry.", e10.getMessage());
                    UALog.v(e10);
                    q();
                    return JobResult.RETRY;
                }
                UALog.e(e10, "PushManager - Push registration failed.", new Object[0]);
                q();
                return JobResult.SUCCESS;
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void G(String str) {
        this.f37518m.put("com.urbanairship.push.LAST_RECEIVED_METADATA", str);
    }

    public void addInternalNotificationListener(@NonNull InternalNotificationListener internalNotificationListener) {
        this.f37528w.add(internalNotificationListener);
    }

    public void addInternalPushListener(@NonNull PushListener pushListener) {
        this.f37527v.add(pushListener);
    }

    public void addNotificationActionButtonGroup(@NonNull String str, @NonNull NotificationActionButtonGroup notificationActionButtonGroup) {
        if (str.startsWith("ua_")) {
            UALog.e("Unable to add any notification button groups that starts with the reserved Airship prefix %s", "ua_");
            return;
        }
        this.f37517l.put(str, notificationActionButtonGroup);
    }

    public void addNotificationActionButtonGroups(@NonNull Context context, int i10) {
        for (Map.Entry next : a.a(context, i10).entrySet()) {
            addNotificationActionButtonGroup((String) next.getKey(), (NotificationActionButtonGroup) next.getValue());
        }
    }

    public void addNotificationStatusListener(@NonNull PushNotificationStatusListener pushNotificationStatusListener) {
        this.E.getChangeListeners().add(pushNotificationStatusListener);
    }

    public void addPushListener(@NonNull PushListener pushListener) {
        this.f37526u.add(pushListener);
    }

    public void addPushTokenListener(@NonNull PushTokenListener pushTokenListener) {
        this.f37525t.add(pushTokenListener);
    }

    public boolean areNotificationsOptedIn() {
        return getUserNotificationsEnabled() && this.f37523r.areNotificationsEnabled();
    }

    /* access modifiers changed from: protected */
    public void d() {
        super.d();
        this.f37530y.addChannelRegistrationPayloadExtender(new e(this));
        this.f37512g.addHeaderDelegate(new f(this));
        this.f37522q.addListener(new g(this));
        this.f37515j.addAirshipEnabler(new h(this));
        this.f37515j.addOnPermissionStatusChangedListener(new i(this));
        String str = this.f37513h.getConfigOptions().notificationChannel;
        if (str == null) {
            str = NotificationProvider.DEFAULT_NOTIFICATION_CHANNEL;
        }
        this.f37515j.setPermissionDelegate(Permission.DISPLAY_NOTIFICATIONS, new f(str, this.f37518m, this.f37523r, this.f37521p, this.f37519n));
        I();
    }

    /* access modifiers changed from: protected */
    public void e(@NonNull UAirship uAirship) {
        super.e(uAirship);
        this.C = true;
        this.f37522q.addListener(new ui.c(this));
        this.f37519n.addApplicationListener(new a());
        o();
    }

    public int getComponentGroup() {
        return 0;
    }

    @Nullable
    public Predicate<PushMessage> getForegroundNotificationDisplayPredicate() {
        return this.D;
    }

    @Nullable
    public String getLastReceivedMetadata() {
        return this.f37518m.getString("com.urbanairship.push.LAST_RECEIVED_METADATA", (String) null);
    }

    @Nullable
    public NotificationActionButtonGroup getNotificationActionGroup(@Nullable String str) {
        if (str == null) {
            return null;
        }
        return this.f37517l.get(str);
    }

    @NonNull
    public NotificationChannelRegistry getNotificationChannelRegistry() {
        return this.f37521p;
    }

    @Nullable
    public NotificationListener getNotificationListener() {
        return this.f37524s;
    }

    @Nullable
    public NotificationProvider getNotificationProvider() {
        return this.f37516k;
    }

    @NonNull
    public PushNotificationStatus getPushNotificationStatus() {
        return new PushNotificationStatus(getUserNotificationsEnabled(), this.f37523r.areNotificationsEnabled(), this.f37522q.isEnabled(4), true ^ UAStringUtil.isEmpty(getPushToken()));
    }

    @Nullable
    public PushProvider getPushProvider() {
        return this.f37531z;
    }

    @NonNull
    public PushProviderType getPushProviderType() {
        return PushProviderType.Companion.from(getPushProvider());
    }

    @Nullable
    public String getPushToken() {
        return this.f37518m.getString("com.urbanairship.push.REGISTRATION_TOKEN_KEY", (String) null);
    }

    @Deprecated
    @Nullable
    public Date[] getQuietTimeInterval() {
        try {
            return QuietTimeInterval.a(this.f37518m.getJsonValue("com.urbanairship.push.QUIET_TIME_INTERVAL")).b();
        } catch (JsonException unused) {
            UALog.e("Failed to parse quiet time interval", new Object[0]);
            return null;
        }
    }

    public boolean getUserNotificationsEnabled() {
        return this.f37518m.getBoolean("com.urbanairship.push.USER_NOTIFICATIONS_ENABLED", false);
    }

    @Deprecated
    public boolean isInQuietTime() {
        if (!isQuietTimeEnabled()) {
            return false;
        }
        try {
            return QuietTimeInterval.a(this.f37518m.getJsonValue("com.urbanairship.push.QUIET_TIME_INTERVAL")).c(Calendar.getInstance());
        } catch (JsonException unused) {
            UALog.e("Failed to parse quiet time interval", new Object[0]);
            return false;
        }
    }

    public boolean isOptIn() {
        return isPushAvailable() && areNotificationsOptedIn();
    }

    public boolean isPushAvailable() {
        return this.f37522q.isEnabled(4) && !UAStringUtil.isEmpty(getPushToken());
    }

    public boolean isPushEnabled() {
        return this.f37522q.isEnabled(4) && isComponentEnabled();
    }

    @Deprecated
    public boolean isQuietTimeEnabled() {
        return this.f37518m.getBoolean("com.urbanairship.push.QUIET_TIME_ENABLED", false);
    }

    @Deprecated
    public boolean isSoundEnabled() {
        return this.f37518m.getBoolean("com.urbanairship.push.SOUND_ENABLED", true);
    }

    @Deprecated
    public boolean isVibrateEnabled() {
        return this.f37518m.getBoolean("com.urbanairship.push.VIBRATE_ENABLED", true);
    }

    public void onComponentEnableChange(boolean z10) {
        I();
        if (z10) {
            o();
        }
    }

    @NonNull
    public JobResult onPerformJob(@NonNull UAirship uAirship, @NonNull JobInfo jobInfo) {
        if (!this.f37522q.isEnabled(4)) {
            return JobResult.SUCCESS;
        }
        String action = jobInfo.getAction();
        action.hashCode();
        if (action.equals("ACTION_UPDATE_PUSH_REGISTRATION")) {
            return E(true);
        }
        if (!action.equals("ACTION_DISPLAY_NOTIFICATION")) {
            return JobResult.SUCCESS;
        }
        PushMessage fromJsonValue = PushMessage.fromJsonValue(jobInfo.getExtras().opt("EXTRA_PUSH"));
        String string = jobInfo.getExtras().opt("EXTRA_PROVIDER_CLASS").getString();
        if (string == null) {
            return JobResult.SUCCESS;
        }
        new c.b(b()).j(true).l(true).k(fromJsonValue).m(string).i().run();
        return JobResult.SUCCESS;
    }

    public void removeNotificationActionButtonGroup(@NonNull String str) {
        if (str.startsWith("ua_")) {
            UALog.e("Unable to remove any reserved Airship actions groups that begin with %s", "ua_");
            return;
        }
        this.f37517l.remove(str);
    }

    public void removeNotificationStatusListener(@NonNull PushNotificationStatusListener pushNotificationStatusListener) {
        this.E.getChangeListeners().remove(pushNotificationStatusListener);
    }

    public void removePushListener(@NonNull PushListener pushListener) {
        this.f37526u.remove(pushListener);
        this.f37527v.remove(pushListener);
    }

    public void removePushTokenListener(@NonNull PushTokenListener pushTokenListener) {
        this.f37525t.remove(pushTokenListener);
    }

    public void setForegroundNotificationDisplayPredicate(@Nullable Predicate<PushMessage> predicate) {
        this.D = predicate;
    }

    public void setNotificationListener(@Nullable NotificationListener notificationListener) {
        this.f37524s = notificationListener;
    }

    public void setNotificationProvider(@Nullable NotificationProvider notificationProvider) {
        this.f37516k = notificationProvider;
    }

    @Deprecated
    public void setQuietTimeEnabled(boolean z10) {
        this.f37518m.put("com.urbanairship.push.QUIET_TIME_ENABLED", z10);
    }

    @Deprecated
    public void setQuietTimeInterval(@NonNull Date date, @NonNull Date date2) {
        this.f37518m.put("com.urbanairship.push.QUIET_TIME_INTERVAL", QuietTimeInterval.d().setQuietTimeInterval(date, date2).build().toJsonValue());
    }

    @Deprecated
    public void setSoundEnabled(boolean z10) {
        this.f37518m.put("com.urbanairship.push.SOUND_ENABLED", z10);
    }

    public void setUserNotificationsEnabled(boolean z10) {
        if (getUserNotificationsEnabled() != z10) {
            this.f37518m.put("com.urbanairship.push.USER_NOTIFICATIONS_ENABLED", z10);
            if (z10) {
                this.f37518m.put("com.urbanairship.push.REQUEST_PERMISSION_KEY", true);
                AirshipChannel airshipChannel = this.f37530y;
                Objects.requireNonNull(airshipChannel);
                p(new b(airshipChannel));
            } else {
                this.f37530y.updateRegistration();
            }
            J();
        }
    }

    @Deprecated
    public void setVibrateEnabled(boolean z10) {
        this.f37518m.put("com.urbanairship.push.VIBRATE_ENABLED", z10);
    }

    /* access modifiers changed from: package-private */
    public List<InternalNotificationListener> u() {
        return this.f37528w;
    }

    /* access modifiers changed from: package-private */
    public boolean v(@Nullable String str) {
        List list;
        if (UAStringUtil.isEmpty(str)) {
            return true;
        }
        synchronized (this.f37529x) {
            JsonList jsonList = null;
            try {
                jsonList = JsonValue.parseString(this.f37518m.getString("com.urbanairship.push.LAST_CANONICAL_IDS", (String) null)).getList();
            } catch (JsonException e10) {
                UALog.d(e10, "Unable to parse canonical Ids.", new Object[0]);
            }
            if (jsonList == null) {
                list = new ArrayList();
            } else {
                list = jsonList.getList();
            }
            JsonValue wrap = JsonValue.wrap(str);
            if (list.contains(wrap)) {
                return false;
            }
            list.add(wrap);
            if (list.size() > 10) {
                list = list.subList(list.size() - 10, list.size());
            }
            this.f37518m.put("com.urbanairship.push.LAST_CANONICAL_IDS", JsonValue.wrapOpt(list).toString());
            return true;
        }
    }

    @VisibleForTesting
    PushManager(@NonNull Context context, @NonNull PreferenceDataStore preferenceDataStore, @NonNull AirshipRuntimeConfig airshipRuntimeConfig, @NonNull PrivacyManager privacyManager, @NonNull Supplier<PushProviders> supplier, @NonNull AirshipChannel airshipChannel, @NonNull Analytics analytics, @NonNull PermissionsManager permissionsManager, @NonNull JobDispatcher jobDispatcher, @NonNull AirshipNotificationManager airshipNotificationManager, @NonNull ActivityMonitor activityMonitor) {
        super(context, preferenceDataStore);
        this.f37510e = "ua_";
        HashMap hashMap = new HashMap();
        this.f37517l = hashMap;
        this.f37525t = new CopyOnWriteArrayList();
        this.f37526u = new CopyOnWriteArrayList();
        this.f37527v = new CopyOnWriteArrayList();
        this.f37528w = new CopyOnWriteArrayList();
        this.f37529x = new Object();
        this.B = true;
        this.C = false;
        this.D = null;
        this.f37511f = context;
        this.f37518m = preferenceDataStore;
        this.f37513h = airshipRuntimeConfig;
        this.f37522q = privacyManager;
        this.f37514i = supplier;
        this.f37530y = airshipChannel;
        this.f37512g = analytics;
        this.f37515j = permissionsManager;
        this.f37520o = jobDispatcher;
        this.f37523r = airshipNotificationManager;
        this.f37519n = activityMonitor;
        this.f37516k = new AirshipNotificationProvider(context, airshipRuntimeConfig.getConfigOptions());
        this.f37521p = new NotificationChannelRegistry(context, airshipRuntimeConfig.getConfigOptions());
        hashMap.putAll(a.a(context, R.xml.ua_notification_buttons));
        if (Build.VERSION.SDK_INT >= 23) {
            hashMap.putAll(a.a(context, R.xml.ua_notification_button_overrides));
        }
        this.E = new PushNotificationStatusObserver(getPushNotificationStatus());
    }
}
