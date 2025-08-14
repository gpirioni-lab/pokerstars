package androidx.camera.core.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.core.impl.u0;
import java.util.Set;

public final /* synthetic */ class k2 {
    public static boolean a(l2 l2Var, @NonNull u0.a aVar) {
        return l2Var.getConfig().b(aVar);
    }

    public static void b(l2 l2Var, @NonNull String str, @NonNull u0.b bVar) {
        l2Var.getConfig().l(str, bVar);
    }

    @NonNull
    public static u0.c c(l2 l2Var, @NonNull u0.a aVar) {
        return l2Var.getConfig().e(aVar);
    }

    @NonNull
    public static Set d(l2 l2Var, @NonNull u0.a aVar) {
        return l2Var.getConfig().t(aVar);
    }

    @NonNull
    public static Set e(l2 l2Var) {
        return l2Var.getConfig().c();
    }

    @Nullable
    public static Object f(l2 l2Var, @NonNull u0.a aVar) {
        return l2Var.getConfig().a(aVar);
    }

    @Nullable
    public static Object g(l2 l2Var, @NonNull u0.a aVar, @Nullable Object obj) {
        return l2Var.getConfig().d(aVar, obj);
    }

    @Nullable
    public static Object h(l2 l2Var, @NonNull u0.a aVar, @NonNull u0.c cVar) {
        return l2Var.getConfig().m(aVar, cVar);
    }
}
