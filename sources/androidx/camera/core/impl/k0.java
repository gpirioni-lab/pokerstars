package androidx.camera.core.impl;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.d2;
import androidx.camera.core.e2;
import androidx.camera.core.x;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

@RequiresApi
public final class k0 {

    /* renamed from: a  reason: collision with root package name */
    private final Object f2314a = new Object();

    /* renamed from: b  reason: collision with root package name */
    private final Map<String, j0> f2315b = new LinkedHashMap();

    /* renamed from: c  reason: collision with root package name */
    private final Set<j0> f2316c = new HashSet();

    @NonNull
    public LinkedHashSet<j0> a() {
        LinkedHashSet<j0> linkedHashSet;
        synchronized (this.f2314a) {
            linkedHashSet = new LinkedHashSet<>(this.f2315b.values());
        }
        return linkedHashSet;
    }

    public void b(@NonNull g0 g0Var) throws d2 {
        synchronized (this.f2314a) {
            try {
                for (String next : g0Var.b()) {
                    e2.a("CameraRepository", "Added camera: " + next);
                    this.f2315b.put(next, g0Var.a(next));
                }
            } catch (x e10) {
                throw new d2(e10);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
