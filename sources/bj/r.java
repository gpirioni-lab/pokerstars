package bj;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;

class r implements q {

    /* renamed from: a  reason: collision with root package name */
    private final Map<o, Object> f29311a = new HashMap(3);

    r() {
    }

    @Nullable
    public <T> T a(@NonNull o<T> oVar) {
        return this.f29311a.get(oVar);
    }

    public <T> void b(@NonNull o<T> oVar, @Nullable T t10) {
        if (t10 == null) {
            this.f29311a.remove(oVar);
        } else {
            this.f29311a.put(oVar, t10);
        }
    }
}
