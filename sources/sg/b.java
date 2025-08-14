package sg;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import okhttp3.Cookie;
import okhttp3.CookieJar;
import okhttp3.HttpUrl;
import org.json.JSONException;

public class b implements CookieJar {

    /* renamed from: a  reason: collision with root package name */
    private Set<a> f39700a = Collections.newSetFromMap(new ConcurrentHashMap());

    /* renamed from: b  reason: collision with root package name */
    private final SharedPreferences f39701b;

    public b(@NonNull Context context) {
        this.f39701b = context.getSharedPreferences("cookie_persistance", 0);
        a();
    }

    private void a() {
        ArrayList<String> arrayList = new ArrayList<>();
        for (Map.Entry next : this.f39701b.getAll().entrySet()) {
            String str = (String) next.getValue();
            if (str != null) {
                try {
                    this.f39700a.add(new a(str));
                } catch (JSONException unused) {
                    arrayList.add(next.getKey());
                }
            }
        }
        if (!arrayList.isEmpty()) {
            SharedPreferences.Editor edit = this.f39701b.edit();
            for (String remove : arrayList) {
                edit.remove(remove);
            }
            edit.apply();
        }
    }

    private void b(Collection<a> collection) {
        SharedPreferences.Editor edit = this.f39701b.edit();
        for (a next : collection) {
            this.f39700a.remove(next);
            edit.remove(next.c());
        }
        edit.apply();
    }

    private void c(Collection<Cookie> collection) {
        SharedPreferences.Editor edit = this.f39701b.edit();
        for (a next : a.a(collection)) {
            this.f39700a.remove(next);
            this.f39700a.add(next);
            edit.putString(next.c(), next.e());
        }
        edit.apply();
    }

    @NonNull
    public List<Cookie> loadForRequest(@NonNull HttpUrl httpUrl) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (a next : this.f39700a) {
            if (next.d()) {
                arrayList.add(next);
            } else if (next.b().matches(httpUrl)) {
                arrayList2.add(next.b());
            }
        }
        if (!arrayList.isEmpty()) {
            b(arrayList);
        }
        return arrayList2;
    }

    public void saveFromResponse(@NonNull HttpUrl httpUrl, @NonNull List<Cookie> list) {
        c(list);
    }
}
