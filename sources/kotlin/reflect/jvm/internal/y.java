package kotlin.reflect.jvm.internal;

import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import org.jetbrains.annotations.NotNull;
import tl.k;
import ul.d;

public final class y {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private static final ConcurrentMap<h0, WeakReference<k>> f43293a = new ConcurrentHashMap();

    @NotNull
    public static final k a(@NotNull Class<?> cls) {
        ClassLoader e10 = d.e(cls);
        h0 h0Var = new h0(e10);
        ConcurrentMap<h0, WeakReference<k>> concurrentMap = f43293a;
        WeakReference weakReference = concurrentMap.get(h0Var);
        if (weakReference != null) {
            k kVar = (k) weakReference.get();
            if (kVar != null) {
                return kVar;
            }
            concurrentMap.remove(h0Var, weakReference);
        }
        k a10 = k.f46524c.a(e10);
        while (true) {
            try {
                ConcurrentMap<h0, WeakReference<k>> concurrentMap2 = f43293a;
                WeakReference putIfAbsent = concurrentMap2.putIfAbsent(h0Var, new WeakReference(a10));
                if (putIfAbsent == null) {
                    h0Var.a((ClassLoader) null);
                    return a10;
                }
                k kVar2 = (k) putIfAbsent.get();
                if (kVar2 != null) {
                    return kVar2;
                }
                concurrentMap2.remove(h0Var, putIfAbsent);
            } finally {
                h0Var.a((ClassLoader) null);
            }
        }
    }
}
