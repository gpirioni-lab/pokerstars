package ig;

import androidx.annotation.NonNull;
import java.util.Map;
import rg.c;
import tg.b;

public class i extends c {
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final b f38752c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    private final Map<String, Object> f38753d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    private final String f38754e;

    public i(@NonNull b bVar) {
        c.b(bVar);
        Map<String, Object> a10 = bVar.a();
        c.b(a10);
        Map<String, Object> map = (Map) a10.get("data");
        c.b(map);
        this.f38753d = map;
        String str = (String) a10.get("schema");
        c.b(str);
        this.f38754e = str;
        this.f38752c = bVar;
    }

    @NonNull
    public Map<String, Object> e() {
        return this.f38753d;
    }

    @NonNull
    public String h() {
        return this.f38754e;
    }
}
