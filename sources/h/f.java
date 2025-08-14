package h;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import c.a;
import i.e;
import java.util.Map;
import java.util.Set;

public class f implements SharedPreferences {

    /* renamed from: a  reason: collision with root package name */
    public final c f11544a;

    /* renamed from: b  reason: collision with root package name */
    public final SharedPreferences f11545b;

    /* renamed from: c  reason: collision with root package name */
    public final SharedPreferences f11546c;

    public f(@NonNull Context context, @NonNull SharedPreferences sharedPreferences, @NonNull String str) {
        this.f11545b = sharedPreferences;
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OTT_USER_" + new e(context).p(str), 0);
        this.f11546c = sharedPreferences2;
        this.f11544a = new c(sharedPreferences, sharedPreferences2);
    }

    public boolean contains(String str) {
        SharedPreferences sharedPreferences;
        if (a.f8208a.contains(str)) {
            sharedPreferences = this.f11546c;
        } else {
            sharedPreferences = this.f11545b;
        }
        return sharedPreferences.contains(str);
    }

    @NonNull
    public SharedPreferences.Editor edit() {
        return this.f11544a;
    }

    @Deprecated
    @Nullable
    public Map<String, ?> getAll() {
        return null;
    }

    public boolean getBoolean(String str, boolean z10) {
        SharedPreferences sharedPreferences;
        if (a.f8208a.contains(str)) {
            sharedPreferences = this.f11546c;
        } else {
            sharedPreferences = this.f11545b;
        }
        return sharedPreferences.getBoolean(str, z10);
    }

    public float getFloat(String str, float f10) {
        SharedPreferences sharedPreferences;
        if (a.f8208a.contains(str)) {
            sharedPreferences = this.f11546c;
        } else {
            sharedPreferences = this.f11545b;
        }
        return sharedPreferences.getFloat(str, f10);
    }

    public int getInt(String str, int i10) {
        SharedPreferences sharedPreferences;
        if (a.f8208a.contains(str)) {
            sharedPreferences = this.f11546c;
        } else {
            sharedPreferences = this.f11545b;
        }
        return sharedPreferences.getInt(str, i10);
    }

    public long getLong(String str, long j10) {
        SharedPreferences sharedPreferences;
        if (a.f8208a.contains(str)) {
            sharedPreferences = this.f11546c;
        } else {
            sharedPreferences = this.f11545b;
        }
        return sharedPreferences.getLong(str, j10);
    }

    @Nullable
    public String getString(String str, @Nullable String str2) {
        SharedPreferences sharedPreferences;
        if (a.f8208a.contains(str)) {
            sharedPreferences = this.f11546c;
        } else {
            sharedPreferences = this.f11545b;
        }
        return sharedPreferences.getString(str, str2);
    }

    @Nullable
    public Set<String> getStringSet(String str, @Nullable Set<String> set) {
        SharedPreferences sharedPreferences;
        if (a.f8208a.contains(str)) {
            sharedPreferences = this.f11546c;
        } else {
            sharedPreferences = this.f11545b;
        }
        return sharedPreferences.getStringSet(str, set);
    }

    public void registerOnSharedPreferenceChangeListener(@Nullable SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.f11545b.registerOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
        this.f11546c.registerOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
    }

    public void unregisterOnSharedPreferenceChangeListener(@Nullable SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.f11545b.unregisterOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
        this.f11546c.unregisterOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
    }
}
