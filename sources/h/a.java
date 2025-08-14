package h;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public class a {

    /* renamed from: a  reason: collision with root package name */
    public SharedPreferences f11534a;

    public a(@NonNull Context context) {
        this.f11534a = PreferenceManager.getDefaultSharedPreferences(context);
    }

    public void a(String str) {
        if (this.f11534a.contains(str)) {
            this.f11534a.edit().remove(str).apply();
        }
    }

    public void b(@NonNull String str, int i10) {
        this.f11534a.edit().putInt(str, i10).apply();
    }

    public void c(@NonNull String str, @Nullable String str2) {
        this.f11534a.edit().putString(str, str2).apply();
    }

    public int d(String str) {
        return this.f11534a.getInt(str, -1);
    }

    public String e(String str) {
        return this.f11534a.getString(str, "");
    }
}
