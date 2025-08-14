package androidx.camera.core.impl;

import android.util.ArrayMap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.util.Map;
import java.util.Set;

@RequiresApi
public class v2 {

    /* renamed from: b  reason: collision with root package name */
    private static final v2 f2468b = new v2(new ArrayMap());

    /* renamed from: a  reason: collision with root package name */
    protected final Map<String, Object> f2469a;

    protected v2(@NonNull Map<String, Object> map) {
        this.f2469a = map;
    }

    @NonNull
    public static v2 a() {
        return f2468b;
    }

    @NonNull
    public static v2 b(@NonNull v2 v2Var) {
        ArrayMap arrayMap = new ArrayMap();
        for (String next : v2Var.d()) {
            arrayMap.put(next, v2Var.c(next));
        }
        return new v2(arrayMap);
    }

    @Nullable
    public Object c(@NonNull String str) {
        return this.f2469a.get(str);
    }

    @NonNull
    public Set<String> d() {
        return this.f2469a.keySet();
    }

    @NonNull
    public final String toString() {
        return "android.hardware.camera2.CaptureRequest.setTag.CX";
    }
}
