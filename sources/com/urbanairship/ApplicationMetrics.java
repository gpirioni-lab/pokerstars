package com.urbanairship;

import android.content.Context;
import androidx.annotation.NonNull;
import com.urbanairship.PrivacyManager;
import com.urbanairship.app.ActivityMonitor;
import com.urbanairship.app.ApplicationListener;
import com.urbanairship.app.GlobalActivityMonitor;
import com.urbanairship.app.SimpleApplicationListener;

@Deprecated
public class ApplicationMetrics extends AirshipComponent {

    /* renamed from: e  reason: collision with root package name */
    private final ApplicationListener f36214e;

    /* renamed from: f  reason: collision with root package name */
    private final ActivityMonitor f36215f;

    /* renamed from: g  reason: collision with root package name */
    private final PrivacyManager f36216g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f36217h;

    class a extends SimpleApplicationListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PrivacyManager f36218a;

        a(PrivacyManager privacyManager) {
            this.f36218a = privacyManager;
        }

        public void onForeground(long j10) {
            if (this.f36218a.isAnyEnabled(16, 1)) {
                ApplicationMetrics.this.c().put("com.urbanairship.application.metrics.LAST_OPEN", j10);
            }
        }
    }

    class b implements PrivacyManager.Listener {
        b() {
        }

        public void onEnabledFeaturesChanged() {
            ApplicationMetrics.this.h();
        }
    }

    ApplicationMetrics(@NonNull Context context, @NonNull PreferenceDataStore preferenceDataStore, @NonNull PrivacyManager privacyManager) {
        this(context, preferenceDataStore, privacyManager, GlobalActivityMonitor.shared(context));
    }

    private long g() {
        return c().getLong("com.urbanairship.application.metrics.APP_VERSION", -1);
    }

    /* access modifiers changed from: private */
    public void h() {
        if (this.f36216g.isAnyEnabled(1, 16)) {
            long appVersion = UAirship.getAppVersion();
            long g10 = g();
            if (g10 > -1 && appVersion > g10) {
                this.f36217h = true;
            }
            c().put("com.urbanairship.application.metrics.APP_VERSION", appVersion);
            return;
        }
        c().remove("com.urbanairship.application.metrics.APP_VERSION");
        c().remove("com.urbanairship.application.metrics.LAST_OPEN");
    }

    /* access modifiers changed from: protected */
    public void d() {
        super.d();
        h();
        this.f36216g.addListener(new b());
        this.f36215f.addApplicationListener(this.f36214e);
    }

    public boolean getAppVersionUpdated() {
        return this.f36217h;
    }

    public long getCurrentAppVersion() {
        return UAirship.getAppVersion();
    }

    @Deprecated
    public long getLastOpenTimeMillis() {
        return c().getLong("com.urbanairship.application.metrics.LAST_OPEN", -1);
    }

    /* access modifiers changed from: protected */
    public void tearDown() {
        this.f36215f.removeApplicationListener(this.f36214e);
    }

    ApplicationMetrics(@NonNull Context context, @NonNull PreferenceDataStore preferenceDataStore, @NonNull PrivacyManager privacyManager, @NonNull ActivityMonitor activityMonitor) {
        super(context, preferenceDataStore);
        this.f36215f = activityMonitor;
        this.f36216g = privacyManager;
        this.f36214e = new a(privacyManager);
        this.f36217h = false;
    }
}
