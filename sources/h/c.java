package h;

import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import c.a;
import java.util.Set;

public class c implements SharedPreferences.Editor {

    /* renamed from: a  reason: collision with root package name */
    public final SharedPreferences.Editor f11536a;

    /* renamed from: b  reason: collision with root package name */
    public final SharedPreferences.Editor f11537b;

    public c(@NonNull SharedPreferences sharedPreferences, @NonNull SharedPreferences sharedPreferences2) {
        this.f11536a = sharedPreferences.edit();
        this.f11537b = sharedPreferences2.edit();
    }

    public void apply() {
        this.f11536a.apply();
        this.f11537b.apply();
    }

    @NonNull
    public SharedPreferences.Editor clear() {
        this.f11536a.clear();
        this.f11537b.clear();
        return this;
    }

    public boolean commit() {
        return this.f11536a.commit() && this.f11537b.commit();
    }

    @NonNull
    public SharedPreferences.Editor putBoolean(String str, boolean z10) {
        SharedPreferences.Editor editor;
        if (a.f8208a.contains(str)) {
            editor = this.f11537b;
        } else {
            editor = this.f11536a;
        }
        editor.putBoolean(str, z10);
        return this;
    }

    @NonNull
    public SharedPreferences.Editor putFloat(String str, float f10) {
        SharedPreferences.Editor editor;
        if (a.f8208a.contains(str)) {
            editor = this.f11537b;
        } else {
            editor = this.f11536a;
        }
        editor.putFloat(str, f10);
        return this;
    }

    @NonNull
    public SharedPreferences.Editor putInt(String str, int i10) {
        SharedPreferences.Editor editor;
        if (a.f8208a.contains(str)) {
            editor = this.f11537b;
        } else {
            editor = this.f11536a;
        }
        editor.putInt(str, i10);
        return this;
    }

    @NonNull
    public SharedPreferences.Editor putLong(String str, long j10) {
        SharedPreferences.Editor editor;
        if (a.f8208a.contains(str)) {
            editor = this.f11537b;
        } else {
            editor = this.f11536a;
        }
        editor.putLong(str, j10);
        return this;
    }

    @NonNull
    public SharedPreferences.Editor putString(String str, @Nullable String str2) {
        SharedPreferences.Editor editor;
        if (a.f8208a.contains(str)) {
            editor = this.f11537b;
        } else {
            editor = this.f11536a;
        }
        editor.putString(str, str2);
        return this;
    }

    @NonNull
    public SharedPreferences.Editor putStringSet(String str, @Nullable Set<String> set) {
        SharedPreferences.Editor editor;
        if (a.f8208a.contains(str)) {
            editor = this.f11537b;
        } else {
            editor = this.f11536a;
        }
        editor.putStringSet(str, set);
        return this;
    }

    @NonNull
    public SharedPreferences.Editor remove(String str) {
        SharedPreferences.Editor editor;
        if (a.f8208a.contains(str)) {
            editor = this.f11537b;
        } else {
            editor = this.f11536a;
        }
        editor.remove(str);
        return this;
    }
}
