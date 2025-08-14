package tg;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
import qg.i;
import rg.d;

public class c implements a {

    /* renamed from: a  reason: collision with root package name */
    private final String f39969a = c.class.getSimpleName();

    /* renamed from: b  reason: collision with root package name */
    private final HashMap<String, Object> f39970b = new HashMap<>();

    public long a() {
        return d.i(toString());
    }

    public void b(@NonNull Map<String, Object> map) {
        if (map == null) {
            i.j(this.f39969a, "Map passed in is null, returning without adding map.", new Object[0]);
            return;
        }
        i.j(this.f39969a, "Adding new map: %s", map);
        for (Map.Entry next : map.entrySet()) {
            e((String) next.getKey(), next.getValue());
        }
    }

    public void c(@NonNull Map map, @NonNull Boolean bool, @Nullable String str, @Nullable String str2) {
        if (map == null) {
            i.j(this.f39969a, "Map passed in is null, returning nothing.", new Object[0]);
            return;
        }
        String jSONObject = new JSONObject(map).toString();
        i.j(this.f39969a, "Adding new map: %s", map);
        if (bool.booleanValue()) {
            d(str, d.b(jSONObject));
        } else {
            d(str2, jSONObject);
        }
    }

    public void d(@NonNull String str, @Nullable String str2) {
        if (str2 == null || str2.isEmpty()) {
            i.j(this.f39969a, "The keys value is empty, removing the key: %s", str);
            this.f39970b.remove(str);
            return;
        }
        String str3 = this.f39969a;
        i.j(str3, "Adding new kv pair: " + str + "->%s", str2);
        this.f39970b.put(str, str2);
    }

    public void e(@NonNull String str, @Nullable Object obj) {
        if (obj == null) {
            i.j(this.f39969a, "The value is empty, removing the key: %s", str);
            this.f39970b.remove(str);
            return;
        }
        String str2 = this.f39969a;
        i.j(str2, "Adding new kv pair: " + str + "->%s", obj);
        this.f39970b.put(str, obj);
    }

    @NonNull
    /* renamed from: f */
    public HashMap<String, Object> getMap() {
        return this.f39970b;
    }

    @NonNull
    public String toString() {
        return new JSONObject(this.f39970b).toString();
    }
}
