package eg;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;
import jg.b;
import og.a;

public class d implements a, a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    public final Map<String, b> f38305a;

    public d(@Nullable Map<String, b> map) {
        this.f38305a = map == null ? new HashMap<>() : map;
    }

    public boolean v(@NonNull String str, @NonNull b bVar) {
        if (this.f38305a.get(str) != null) {
            return false;
        }
        this.f38305a.put(str, bVar);
        return true;
    }
}
