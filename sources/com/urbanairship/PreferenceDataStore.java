package com.urbanairship;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.urbanairship.json.JsonException;
import com.urbanairship.json.JsonSerializable;
import com.urbanairship.json.JsonValue;
import com.urbanairship.util.UAStringUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;

public final class PreferenceDataStore {

    /* renamed from: f  reason: collision with root package name */
    private static final String[] f36271f = {"com.urbanairship.TAG_GROUP_HISTORIAN_RECORDS", "com.urbanairship.push.iam.PENDING_IN_APP_MESSAGE", "com.urbanairship.push.iam.AUTO_DISPLAY_ENABLED", "com.urbanairship.push.iam.LAST_DISPLAYED_ID", "com.urbanairship.nameduser.CHANGE_TOKEN_KEY", "com.urbanairship.nameduser.LAST_UPDATED_TOKEN_KEY", "com.urbanairship.iam.tags.TAG_PREFER_LOCAL_DATA_TIME", "com.urbanairship.chat.CHAT", "com.urbanairship.user.LAST_MESSAGE_REFRESH_TIME", "com.urbanairship.push.LAST_REGISTRATION_TIME", "com.urbanairship.push.LAST_REGISTRATION_PAYLOAD", "com.urbanairship.remotedata.LAST_REFRESH_APP_VERSION", "com.urbanairship.remotedata.LAST_MODIFIED", "com.urbanairship.remotedata.LAST_REFRESH_TIME"};

    /* renamed from: a  reason: collision with root package name */
    Executor f36272a = AirshipExecutors.newSerialExecutor();

    /* renamed from: b  reason: collision with root package name */
    private final Map<String, a> f36273b = new HashMap();
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final PreferenceDataDao f36274c;

    /* renamed from: d  reason: collision with root package name */
    private final PreferenceDataDatabase f36275d;

    /* renamed from: e  reason: collision with root package name */
    private final List<PreferenceChangeListener> f36276e = new ArrayList();

    public interface PreferenceChangeListener {
        void onPreferenceChange(@NonNull String str);
    }

    private class a {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public final String f36277a;

        /* renamed from: b  reason: collision with root package name */
        private String f36278b;

        /* renamed from: com.urbanairship.PreferenceDataStore$a$a  reason: collision with other inner class name */
        class C0648a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ String f36280a;

            C0648a(String str) {
                this.f36280a = str;
            }

            public void run() {
                boolean unused = a.this.g(this.f36280a);
            }
        }

        a(String str, String str2) {
            this.f36277a = str;
            this.f36278b = str2;
        }

        private boolean f(String str) {
            synchronized (this) {
                if (UAStringUtil.equals(str, this.f36278b)) {
                    return false;
                }
                this.f36278b = str;
                UALog.v("Preference updated: %s", this.f36277a);
                PreferenceDataStore.this.g(this.f36277a);
                return true;
            }
        }

        /* access modifiers changed from: private */
        public boolean g(@Nullable String str) {
            synchronized (this) {
                if (str == null) {
                    try {
                        UALog.v("Removing preference: %s", this.f36277a);
                        PreferenceDataStore.this.f36274c.delete(this.f36277a);
                    } catch (Exception e10) {
                        UALog.e(e10, "Failed to write preference %s:%s", this.f36277a, str);
                        return false;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                } else {
                    UALog.v("Saving preference: %s value: %s", this.f36277a, str);
                    PreferenceDataStore.this.f36274c.upsert(new PreferenceData(this.f36277a, str));
                }
            }
            return true;
        }

        /* access modifiers changed from: package-private */
        public String c() {
            String str;
            synchronized (this) {
                str = this.f36278b;
            }
            return str;
        }

        /* access modifiers changed from: package-private */
        public void d(String str) {
            if (f(str)) {
                PreferenceDataStore.this.f36272a.execute(new C0648a(str));
            }
        }

        /* access modifiers changed from: package-private */
        public boolean e(String str) {
            synchronized (this) {
                if (!g(str)) {
                    return false;
                }
                f(str);
                return true;
            }
        }
    }

    @VisibleForTesting
    PreferenceDataStore(@NonNull PreferenceDataDatabase preferenceDataDatabase) {
        this.f36275d = preferenceDataDatabase;
        this.f36274c = preferenceDataDatabase.getDao();
    }

    private void c() {
        List<String> list;
        try {
            list = this.f36274c.queryKeys();
        } catch (Exception e10) {
            UALog.e(e10, "Failed to load keys.", new Object[0]);
            list = null;
        }
        if (list == null || list.isEmpty()) {
            UALog.e("Unable to load keys, deleting preference store.", new Object[0]);
            try {
                this.f36274c.deleteAll();
            } catch (Exception e11) {
                UALog.e(e11, "Failed to delete preferences.", new Object[0]);
            }
        } else {
            ArrayList arrayList = new ArrayList();
            for (String next : list) {
                try {
                    PreferenceData queryValue = this.f36274c.queryValue(next);
                    if (queryValue.f36260b == null) {
                        UALog.e("Unable to fetch preference value. Deleting: %s", next);
                        this.f36274c.delete(next);
                    } else {
                        arrayList.add(new a(queryValue.getKey(), queryValue.getValue()));
                    }
                } catch (Exception e12) {
                    UALog.e(e12, "Failed to delete preference %s", next);
                }
            }
            d(arrayList);
        }
    }

    private void d(@NonNull List<a> list) {
        for (a next : list) {
            this.f36273b.put(next.f36277a, next);
        }
        for (String remove : f36271f) {
            remove(remove);
        }
    }

    @NonNull
    private a e(@NonNull String str) {
        a aVar;
        synchronized (this.f36273b) {
            aVar = this.f36273b.get(str);
            if (aVar == null) {
                aVar = new a(str, (String) null);
                this.f36273b.put(str, aVar);
            }
        }
        return aVar;
    }

    private void f() {
        try {
            List<PreferenceData> preferences = this.f36274c.getPreferences();
            ArrayList arrayList = new ArrayList();
            for (PreferenceData next : preferences) {
                arrayList.add(new a(next.getKey(), next.getValue()));
            }
            d(arrayList);
        } catch (Exception e10) {
            UALog.e(e10, "Failed to load preferences. Retrying with fallback loading.", new Object[0]);
            c();
        }
    }

    /* access modifiers changed from: private */
    public void g(@NonNull String str) {
        synchronized (this.f36276e) {
            for (PreferenceChangeListener onPreferenceChange : this.f36276e) {
                onPreferenceChange.onPreferenceChange(str);
            }
        }
    }

    @VisibleForTesting
    public static PreferenceDataStore inMemoryStore(@NonNull Context context) {
        return new PreferenceDataStore(PreferenceDataDatabase.createInMemoryDatabase(context));
    }

    public static PreferenceDataStore loadDataStore(@NonNull Context context, @NonNull AirshipConfigOptions airshipConfigOptions) {
        PreferenceDataDatabase createDatabase = PreferenceDataDatabase.createDatabase(context, airshipConfigOptions);
        PreferenceDataStore preferenceDataStore = new PreferenceDataStore(createDatabase);
        if (createDatabase.exists(context)) {
            preferenceDataStore.f();
        }
        return preferenceDataStore;
    }

    public void addListener(@NonNull PreferenceChangeListener preferenceChangeListener) {
        synchronized (this.f36276e) {
            this.f36276e.add(preferenceChangeListener);
        }
    }

    public boolean getBoolean(@NonNull String str, boolean z10) {
        String c10 = e(str).c();
        if (c10 == null) {
            return z10;
        }
        return Boolean.parseBoolean(c10);
    }

    public int getInt(@NonNull String str, int i10) {
        String c10 = e(str).c();
        if (c10 == null) {
            return i10;
        }
        try {
            return Integer.parseInt(c10);
        } catch (NumberFormatException unused) {
            return i10;
        }
    }

    @NonNull
    public JsonValue getJsonValue(@NonNull String str) {
        try {
            return JsonValue.parseString(e(str).c());
        } catch (JsonException e10) {
            UALog.d(e10, "Unable to parse preference value: %s", str);
            return JsonValue.NULL;
        }
    }

    public long getLong(@NonNull String str, long j10) {
        String c10 = e(str).c();
        if (c10 == null) {
            return j10;
        }
        try {
            return Long.parseLong(c10);
        } catch (NumberFormatException unused) {
            return j10;
        }
    }

    @SuppressLint({"UnknownNullness"})
    public String getString(@NonNull String str, String str2) {
        String c10 = e(str).c();
        return c10 == null ? str2 : c10;
    }

    public boolean isSet(@NonNull String str) {
        return e(str).c() != null;
    }

    @Nullable
    public JsonValue optJsonValue(@NonNull String str) {
        try {
            return JsonValue.parseString(e(str).c());
        } catch (JsonException e10) {
            UALog.d(e10, "Unable to parse preference value: %s", str);
            return null;
        }
    }

    public void put(@NonNull String str, @Nullable String str2) {
        if (str2 == null) {
            remove(str);
        } else {
            e(str).d(str2);
        }
    }

    public boolean putSync(@NonNull String str, @Nullable String str2) {
        return e(str).e(str2);
    }

    public void remove(@NonNull String str) {
        a aVar;
        synchronized (this.f36273b) {
            if (this.f36273b.containsKey(str)) {
                aVar = this.f36273b.get(str);
            } else {
                aVar = null;
            }
        }
        if (aVar != null) {
            aVar.d((String) null);
        }
    }

    public void removeListener(@NonNull PreferenceChangeListener preferenceChangeListener) {
        synchronized (this.f36276e) {
            this.f36276e.remove(preferenceChangeListener);
        }
    }

    public void tearDown() {
        this.f36276e.clear();
        this.f36275d.close();
    }

    public void put(@NonNull String str, long j10) {
        e(str).d(String.valueOf(j10));
    }

    public void put(@NonNull String str, int i10) {
        e(str).d(String.valueOf(i10));
    }

    public void put(@NonNull String str, boolean z10) {
        e(str).d(String.valueOf(z10));
    }

    public void put(@NonNull String str, @Nullable JsonValue jsonValue) {
        if (jsonValue == null) {
            remove(str);
        } else {
            e(str).d(jsonValue.toString());
        }
    }

    public void put(@NonNull String str, @Nullable JsonSerializable jsonSerializable) {
        if (jsonSerializable == null) {
            remove(str);
        } else {
            put(str, jsonSerializable.toJsonValue());
        }
    }
}
