package w7;

import android.content.SharedPreferences;
import com.liveperson.infra.i;
import java.util.Set;
import u7.c;

public class b {

    /* renamed from: a  reason: collision with root package name */
    private static volatile SharedPreferences f17217a;

    /* renamed from: b  reason: collision with root package name */
    private static volatile b f17218b;

    private b() {
        f17217a = i.instance.getApplicationContext().getSharedPreferences("lp_shared", 0);
    }

    private String a(String str, String str2) {
        return str + "$$" + str2;
    }

    public static b e() {
        if (f17218b == null) {
            synchronized (b.class) {
                if (f17218b == null) {
                    f17218b = new b();
                }
            }
        }
        return f17218b;
    }

    public void b() {
        c.f17176a.a("PreferenceManager", "Clearing all data");
        f17217a.edit().clear().apply();
    }

    public boolean c(String str, String str2) {
        return f17217a.contains(a(str, str2));
    }

    public boolean d(String str, String str2, boolean z10) {
        return f17217a.getBoolean(a(str, str2), z10);
    }

    public int f(String str, String str2, int i10) {
        return f17217a.getInt(a(str, str2), i10);
    }

    public long g(String str, String str2, long j10) {
        return f17217a.getLong(a(str, str2), j10);
    }

    public Set<String> h(String str, String str2, Set<String> set) {
        return f17217a.getStringSet(a(str, str2), set);
    }

    public String i(String str, String str2, String str3) {
        return f17217a.getString(a(str, str2), str3);
    }

    public void j(String str, String str2) {
        f17217a.edit().remove(a(str, str2)).apply();
    }

    public void k(String str, String str2, boolean z10) {
        f17217a.edit().putBoolean(a(str, str2), z10).apply();
    }

    public void l(String str, String str2, int i10) {
        f17217a.edit().putInt(a(str, str2), i10).apply();
    }

    public void m(String str, String str2, long j10) {
        f17217a.edit().putLong(a(str, str2), j10).apply();
    }

    public void n(String str, String str2, String str3) {
        f17217a.edit().putString(a(str, str2), str3).apply();
    }

    public void o(String str, String str2, Set<String> set) {
        f17217a.edit().putStringSet(a(str, str2), set).apply();
    }
}
