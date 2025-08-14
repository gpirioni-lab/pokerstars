package com.urbanairship;

import android.content.Context;
import android.os.Build;
import androidx.annotation.NonNull;
import com.urbanairship.base.Supplier;
import com.urbanairship.config.PlatformProvider;
import com.urbanairship.google.PlayServicesUtils;
import com.urbanairship.push.PushProvider;
import com.urbanairship.util.PlatformUtils;

class b implements PlatformProvider {

    /* renamed from: a  reason: collision with root package name */
    private final PreferenceDataStore f36723a;

    /* renamed from: b  reason: collision with root package name */
    private final Supplier<PushProviders> f36724b;

    /* renamed from: c  reason: collision with root package name */
    private final PrivacyManager f36725c;

    /* renamed from: d  reason: collision with root package name */
    private final Context f36726d;

    public b(@NonNull Context context, @NonNull PreferenceDataStore preferenceDataStore, @NonNull PrivacyManager privacyManager, @NonNull Supplier<PushProviders> supplier) {
        this.f36723a = preferenceDataStore;
        this.f36725c = privacyManager;
        this.f36724b = supplier;
        this.f36726d = context.getApplicationContext();
    }

    private int a() {
        PushProvider c10 = this.f36724b.get().c();
        if (c10 != null) {
            int parsePlatform = PlatformUtils.parsePlatform(c10.getPlatform());
            UALog.i("Setting platform to %s for push provider: %s", PlatformUtils.asString(parsePlatform), c10);
            return parsePlatform;
        }
        if (PlayServicesUtils.isGooglePlayStoreAvailable(this.f36726d)) {
            UALog.i("Google Play Store available. Setting platform to Android.", new Object[0]);
        } else if ("amazon".equalsIgnoreCase(Build.MANUFACTURER)) {
            UALog.i("Build.MANUFACTURER is AMAZON. Setting platform to Amazon.", new Object[0]);
            return 1;
        } else {
            UALog.i("Defaulting platform to Android.", new Object[0]);
        }
        return 2;
    }

    public int getPlatform() {
        int parsePlatform = PlatformUtils.parsePlatform(this.f36723a.getInt("com.urbanairship.application.device.PLATFORM", -1));
        if (parsePlatform != -1) {
            return parsePlatform;
        }
        if (!this.f36725c.isAnyFeatureEnabled()) {
            return -1;
        }
        int a10 = a();
        this.f36723a.put("com.urbanairship.application.device.PLATFORM", a10);
        return a10;
    }
}
