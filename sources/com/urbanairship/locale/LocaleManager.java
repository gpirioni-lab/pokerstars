package com.urbanairship.locale;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.os.f;
import com.urbanairship.PreferenceDataStore;
import com.urbanairship.UALog;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;

public class LocaleManager {
    public static final String LOCALE_OVERRIDE_COUNTRY_KEY = "com.urbanairship.LOCALE_OVERRIDE_COUNTRY";
    public static final String LOCALE_OVERRIDE_LANGUAGE_KEY = "com.urbanairship.LOCALE_OVERRIDE_LANGUAGE";
    public static final String LOCALE_OVERRIDE_VARIANT_KEY = "com.urbanairship.LOCALE_OVERRIDE_VARIANT";

    /* renamed from: a  reason: collision with root package name */
    private final Context f37469a;

    /* renamed from: b  reason: collision with root package name */
    private volatile Locale f37470b;

    /* renamed from: c  reason: collision with root package name */
    private final List<LocaleChangedListener> f37471c = new CopyOnWriteArrayList();

    /* renamed from: d  reason: collision with root package name */
    private final PreferenceDataStore f37472d;

    public LocaleManager(@NonNull Context context, @NonNull PreferenceDataStore preferenceDataStore) {
        this.f37472d = preferenceDataStore;
        this.f37469a = context.getApplicationContext();
    }

    @Nullable
    private Locale a() {
        String string = this.f37472d.getString(LOCALE_OVERRIDE_LANGUAGE_KEY, (String) null);
        String string2 = this.f37472d.getString(LOCALE_OVERRIDE_COUNTRY_KEY, (String) null);
        String string3 = this.f37472d.getString(LOCALE_OVERRIDE_VARIANT_KEY, (String) null);
        if (string == null || string2 == null || string3 == null) {
            return null;
        }
        return new Locale(string, string2, string3);
    }

    public void addListener(@NonNull LocaleChangedListener localeChangedListener) {
        this.f37471c.add(localeChangedListener);
    }

    /* access modifiers changed from: package-private */
    public void b(Locale locale) {
        for (LocaleChangedListener onLocaleChanged : this.f37471c) {
            onLocaleChanged.onLocaleChanged(locale);
        }
    }

    /* access modifiers changed from: package-private */
    public void c() {
        synchronized (this) {
            this.f37470b = f.a(this.f37469a.getResources().getConfiguration()).d(0);
            UALog.d("Device Locale changed. Locale: %s.", this.f37470b);
            if (a() == null) {
                b(this.f37470b);
            }
        }
    }

    @NonNull
    public Locale getLocale() {
        if (a() != null) {
            return a();
        }
        if (this.f37470b == null) {
            this.f37470b = f.a(this.f37469a.getResources().getConfiguration()).d(0);
        }
        return this.f37470b;
    }

    public void removeListener(@NonNull LocaleChangedListener localeChangedListener) {
        this.f37471c.remove(localeChangedListener);
    }

    public void setLocaleOverride(@Nullable Locale locale) {
        synchronized (this) {
            Locale locale2 = getLocale();
            if (locale != null) {
                this.f37472d.put(LOCALE_OVERRIDE_COUNTRY_KEY, locale.getCountry());
                this.f37472d.put(LOCALE_OVERRIDE_LANGUAGE_KEY, locale.getLanguage());
                this.f37472d.put(LOCALE_OVERRIDE_VARIANT_KEY, locale.getVariant());
            } else {
                this.f37472d.remove(LOCALE_OVERRIDE_COUNTRY_KEY);
                this.f37472d.remove(LOCALE_OVERRIDE_LANGUAGE_KEY);
                this.f37472d.remove(LOCALE_OVERRIDE_VARIANT_KEY);
            }
            if (locale2 != getLocale()) {
                b(getLocale());
            }
        }
    }
}
