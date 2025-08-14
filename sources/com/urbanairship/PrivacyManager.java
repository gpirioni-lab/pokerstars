package com.urbanairship;

import androidx.annotation.NonNull;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class PrivacyManager {
    public static final int FEATURE_ALL = 119;
    public static final int FEATURE_ANALYTICS = 16;
    public static final int FEATURE_CONTACTS = 64;
    public static final int FEATURE_IN_APP_AUTOMATION = 1;
    public static final int FEATURE_MESSAGE_CENTER = 2;
    public static final int FEATURE_NONE = 0;
    public static final int FEATURE_PUSH = 4;
    public static final int FEATURE_TAGS_AND_ATTRIBUTES = 32;

    /* renamed from: a  reason: collision with root package name */
    private final Object f36282a = new Object();

    /* renamed from: b  reason: collision with root package name */
    private final List<Listener> f36283b = new CopyOnWriteArrayList();

    /* renamed from: c  reason: collision with root package name */
    private final PreferenceDataStore f36284c;

    /* renamed from: d  reason: collision with root package name */
    private volatile int f36285d;

    @Retention(RetentionPolicy.SOURCE)
    public @interface Feature {
    }

    public interface Listener {
        void onEnabledFeaturesChanged();
    }

    public PrivacyManager(@NonNull PreferenceDataStore preferenceDataStore, int i10) {
        this.f36284c = preferenceDataStore;
        this.f36285d = b(preferenceDataStore, i10);
    }

    static int a(int... iArr) {
        if (iArr == null) {
            return 0;
        }
        int i10 = 0;
        for (int i11 : iArr) {
            i10 |= i11;
        }
        return i10;
    }

    private static int b(@NonNull PreferenceDataStore preferenceDataStore, int i10) {
        return preferenceDataStore.getInt("com.urbanairship.PrivacyManager.enabledFeatures", i10) & 119;
    }

    private void d(int i10) {
        synchronized (this.f36282a) {
            if (this.f36285d != i10) {
                this.f36285d = i10;
                this.f36284c.put("com.urbanairship.PrivacyManager.enabledFeatures", i10);
                for (Listener onEnabledFeaturesChanged : this.f36283b) {
                    onEnabledFeaturesChanged.onEnabledFeaturesChanged();
                }
            }
        }
    }

    public void addListener(Listener listener) {
        this.f36283b.add(listener);
    }

    /* access modifiers changed from: package-private */
    public void c() {
        if (this.f36284c.isSet("com.urbanairship.DATA_COLLECTION_ENABLED")) {
            if (this.f36284c.getBoolean("com.urbanairship.DATA_COLLECTION_ENABLED", false)) {
                setEnabledFeatures(119);
            } else {
                setEnabledFeatures(0);
            }
            this.f36284c.remove("com.urbanairship.DATA_COLLECTION_ENABLED");
        }
        if (this.f36284c.isSet("com.urbanairship.analytics.ANALYTICS_ENABLED")) {
            if (!this.f36284c.getBoolean("com.urbanairship.analytics.ANALYTICS_ENABLED", true)) {
                disable(16);
            }
            this.f36284c.remove("com.urbanairship.analytics.ANALYTICS_ENABLED");
        }
        if (this.f36284c.isSet("com.urbanairship.push.PUSH_TOKEN_REGISTRATION_ENABLED")) {
            if (!this.f36284c.getBoolean("com.urbanairship.push.PUSH_TOKEN_REGISTRATION_ENABLED", true)) {
                disable(4);
            }
            this.f36284c.remove("com.urbanairship.push.PUSH_TOKEN_REGISTRATION_ENABLED");
        }
        if (this.f36284c.isSet("com.urbanairship.push.PUSH_ENABLED")) {
            if (!this.f36284c.getBoolean("com.urbanairship.push.PUSH_ENABLED", true)) {
                disable(4);
            }
            this.f36284c.remove("com.urbanairship.push.PUSH_ENABLED");
        }
        if (this.f36284c.isSet("com.urbanairship.iam.enabled")) {
            if (!this.f36284c.getBoolean("com.urbanairship.iam.enabled", true)) {
                disable(1);
            }
            this.f36284c.remove("com.urbanairship.iam.enabled");
        }
    }

    public void disable(int... iArr) {
        d((~a(iArr)) & this.f36285d);
    }

    public void enable(int... iArr) {
        d(a(iArr) | this.f36285d);
    }

    public int getEnabledFeatures() {
        return this.f36285d;
    }

    public boolean isAnyEnabled(int... iArr) {
        int enabledFeatures = getEnabledFeatures();
        for (int i10 : iArr) {
            if ((i10 == 0 && enabledFeatures == 0) || (enabledFeatures & i10) == i10) {
                return true;
            }
        }
        return false;
    }

    public boolean isAnyFeatureEnabled() {
        return (getEnabledFeatures() & 119) != 0;
    }

    public boolean isEnabled(int... iArr) {
        int enabledFeatures = getEnabledFeatures();
        int a10 = a(iArr);
        if (a10 == 0) {
            if (enabledFeatures == 0) {
                return true;
            }
            return false;
        } else if ((enabledFeatures & a10) == a10) {
            return true;
        } else {
            return false;
        }
    }

    public void removeListener(Listener listener) {
        this.f36283b.remove(listener);
    }

    public void setEnabledFeatures(int... iArr) {
        d(a(iArr));
    }
}
