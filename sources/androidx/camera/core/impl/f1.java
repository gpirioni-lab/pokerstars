package androidx.camera.core.impl;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.util.HashMap;
import java.util.Map;

@RequiresApi
public final class f1 {

    /* renamed from: a  reason: collision with root package name */
    private static final Object f2294a = new Object();

    /* renamed from: b  reason: collision with root package name */
    private static final Map<Object, c0> f2295b = new HashMap();

    @NonNull
    public static c0 a(@NonNull Object obj) {
        c0 c0Var;
        synchronized (f2294a) {
            c0Var = f2295b.get(obj);
        }
        if (c0Var == null) {
            return c0.f2267a;
        }
        return c0Var;
    }
}
