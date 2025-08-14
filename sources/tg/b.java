package tg;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
import rg.c;

public class b {

    /* renamed from: a  reason: collision with root package name */
    private final String f39967a;

    /* renamed from: b  reason: collision with root package name */
    private final HashMap<String, Object> f39968b;

    public b(@NonNull String str) {
        this(str, (Object) new HashMap());
    }

    @NonNull
    public Map<String, Object> a() {
        return this.f39968b;
    }

    @NonNull
    public b b(@Nullable Object obj) {
        if (obj == null) {
            return this;
        }
        this.f39968b.put("data", obj);
        return this;
    }

    @NonNull
    public b c(@Nullable c cVar) {
        if (cVar == null) {
            return this;
        }
        this.f39968b.put("data", cVar.getMap());
        return this;
    }

    @NonNull
    public b d(@NonNull String str) {
        c.c(str, "schema cannot be null");
        c.a(!str.isEmpty(), "schema cannot be empty.");
        this.f39968b.put("schema", str);
        return this;
    }

    @NonNull
    public String toString() {
        return new JSONObject(this.f39968b).toString();
    }

    public b(@NonNull String str, @NonNull c cVar) {
        this.f39967a = b.class.getSimpleName();
        this.f39968b = new HashMap<>();
        d(str);
        c(cVar);
    }

    public b(@NonNull String str, @NonNull Object obj) {
        this.f39967a = b.class.getSimpleName();
        this.f39968b = new HashMap<>();
        d(str);
        b(obj);
    }
}
