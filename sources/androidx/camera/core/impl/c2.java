package androidx.camera.core.impl;

import android.util.ArrayMap;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.util.Map;

@RequiresApi
public class c2 extends v2 {
    private c2(Map<String, Object> map) {
        super(map);
    }

    @NonNull
    public static c2 f() {
        return new c2(new ArrayMap());
    }

    @NonNull
    public static c2 g(@NonNull v2 v2Var) {
        ArrayMap arrayMap = new ArrayMap();
        for (String next : v2Var.d()) {
            arrayMap.put(next, v2Var.c(next));
        }
        return new c2(arrayMap);
    }

    public void e(@NonNull v2 v2Var) {
        Map<String, Object> map;
        Map<String, Object> map2 = this.f2469a;
        if (map2 != null && (map = v2Var.f2469a) != null) {
            map2.putAll(map);
        }
    }

    public void h(@NonNull String str, @NonNull Object obj) {
        this.f2469a.put(str, obj);
    }
}
