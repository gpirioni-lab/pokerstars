package k2;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class d {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final d f11833a = new d();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static c f11834b = c.f11836e;

    public enum a {
        PENALTY_LOG,
        PENALTY_DEATH,
        DETECT_FRAGMENT_REUSE,
        DETECT_FRAGMENT_TAG_USAGE,
        DETECT_WRONG_NESTED_HIERARCHY,
        DETECT_RETAIN_INSTANCE_USAGE,
        DETECT_SET_USER_VISIBLE_HINT,
        DETECT_TARGET_FRAGMENT_USAGE,
        DETECT_WRONG_FRAGMENT_CONTAINER
    }

    public interface b {
        void a(@NotNull n nVar);
    }

    public static final class c {
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        public static final a f11835d = new a((DefaultConstructorMarker) null);
        @NotNull

        /* renamed from: e  reason: collision with root package name */
        public static final c f11836e = new c(t0.e(), (b) null, n0.i());
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final Set<a> f11837a;

        /* renamed from: b  reason: collision with root package name */
        private final b f11838b;
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        private final Map<String, Set<Class<? extends n>>> f11839c;

        public static final class a {
            private a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        public c(@NotNull Set<? extends a> set, b bVar, @NotNull Map<String, ? extends Set<Class<? extends n>>> map) {
            this.f11837a = set;
            this.f11838b = bVar;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry next : map.entrySet()) {
                linkedHashMap.put((String) next.getKey(), (Set) next.getValue());
            }
            this.f11839c = linkedHashMap;
        }

        @NotNull
        public final Set<a> a() {
            return this.f11837a;
        }

        public final b b() {
            return this.f11838b;
        }

        @NotNull
        public final Map<String, Set<Class<? extends n>>> c() {
            return this.f11839c;
        }
    }

    private d() {
    }

    private final c c(Fragment fragment) {
        while (fragment != null) {
            if (fragment.isAdded()) {
                FragmentManager parentFragmentManager = fragment.getParentFragmentManager();
                if (parentFragmentManager.H0() != null) {
                    return parentFragmentManager.H0();
                }
            }
            fragment = fragment.getParentFragment();
        }
        return f11834b;
    }

    private final void d(c cVar, n nVar) {
        Fragment a10 = nVar.a();
        String name = a10.getClass().getName();
        if (cVar.a().contains(a.PENALTY_LOG)) {
            Log.d("FragmentStrictMode", "Policy violation in " + name, nVar);
        }
        if (cVar.b() != null) {
            r(a10, new b(cVar, nVar));
        }
        if (cVar.a().contains(a.PENALTY_DEATH)) {
            r(a10, new c(name, nVar));
        }
    }

    /* access modifiers changed from: private */
    public static final void e(c cVar, n nVar) {
        cVar.b().a(nVar);
    }

    /* access modifiers changed from: private */
    public static final void f(String str, n nVar) {
        Log.e("FragmentStrictMode", "Policy violation with PENALTY_DEATH in " + str, nVar);
        throw nVar;
    }

    private final void g(n nVar) {
        if (FragmentManager.O0(3)) {
            Log.d("FragmentManager", "StrictMode violation in " + nVar.a().getClass().getName(), nVar);
        }
    }

    public static final void h(@NotNull Fragment fragment, @NotNull String str) {
        a aVar = new a(fragment, str);
        d dVar = f11833a;
        dVar.g(aVar);
        c c10 = dVar.c(fragment);
        if (c10.a().contains(a.DETECT_FRAGMENT_REUSE) && dVar.s(c10, fragment.getClass(), aVar.getClass())) {
            dVar.d(c10, aVar);
        }
    }

    public static final void i(@NotNull Fragment fragment, ViewGroup viewGroup) {
        e eVar = new e(fragment, viewGroup);
        d dVar = f11833a;
        dVar.g(eVar);
        c c10 = dVar.c(fragment);
        if (c10.a().contains(a.DETECT_FRAGMENT_TAG_USAGE) && dVar.s(c10, fragment.getClass(), eVar.getClass())) {
            dVar.d(c10, eVar);
        }
    }

    public static final void j(@NotNull Fragment fragment) {
        f fVar = new f(fragment);
        d dVar = f11833a;
        dVar.g(fVar);
        c c10 = dVar.c(fragment);
        if (c10.a().contains(a.DETECT_RETAIN_INSTANCE_USAGE) && dVar.s(c10, fragment.getClass(), fVar.getClass())) {
            dVar.d(c10, fVar);
        }
    }

    public static final void k(@NotNull Fragment fragment) {
        g gVar = new g(fragment);
        d dVar = f11833a;
        dVar.g(gVar);
        c c10 = dVar.c(fragment);
        if (c10.a().contains(a.DETECT_TARGET_FRAGMENT_USAGE) && dVar.s(c10, fragment.getClass(), gVar.getClass())) {
            dVar.d(c10, gVar);
        }
    }

    public static final void l(@NotNull Fragment fragment) {
        h hVar = new h(fragment);
        d dVar = f11833a;
        dVar.g(hVar);
        c c10 = dVar.c(fragment);
        if (c10.a().contains(a.DETECT_TARGET_FRAGMENT_USAGE) && dVar.s(c10, fragment.getClass(), hVar.getClass())) {
            dVar.d(c10, hVar);
        }
    }

    public static final void m(@NotNull Fragment fragment) {
        j jVar = new j(fragment);
        d dVar = f11833a;
        dVar.g(jVar);
        c c10 = dVar.c(fragment);
        if (c10.a().contains(a.DETECT_RETAIN_INSTANCE_USAGE) && dVar.s(c10, fragment.getClass(), jVar.getClass())) {
            dVar.d(c10, jVar);
        }
    }

    public static final void n(@NotNull Fragment fragment, @NotNull Fragment fragment2, int i10) {
        k kVar = new k(fragment, fragment2, i10);
        d dVar = f11833a;
        dVar.g(kVar);
        c c10 = dVar.c(fragment);
        if (c10.a().contains(a.DETECT_TARGET_FRAGMENT_USAGE) && dVar.s(c10, fragment.getClass(), kVar.getClass())) {
            dVar.d(c10, kVar);
        }
    }

    public static final void o(@NotNull Fragment fragment, boolean z10) {
        l lVar = new l(fragment, z10);
        d dVar = f11833a;
        dVar.g(lVar);
        c c10 = dVar.c(fragment);
        if (c10.a().contains(a.DETECT_SET_USER_VISIBLE_HINT) && dVar.s(c10, fragment.getClass(), lVar.getClass())) {
            dVar.d(c10, lVar);
        }
    }

    public static final void p(@NotNull Fragment fragment, @NotNull ViewGroup viewGroup) {
        o oVar = new o(fragment, viewGroup);
        d dVar = f11833a;
        dVar.g(oVar);
        c c10 = dVar.c(fragment);
        if (c10.a().contains(a.DETECT_WRONG_FRAGMENT_CONTAINER) && dVar.s(c10, fragment.getClass(), oVar.getClass())) {
            dVar.d(c10, oVar);
        }
    }

    public static final void q(@NotNull Fragment fragment, @NotNull Fragment fragment2, int i10) {
        p pVar = new p(fragment, fragment2, i10);
        d dVar = f11833a;
        dVar.g(pVar);
        c c10 = dVar.c(fragment);
        if (c10.a().contains(a.DETECT_WRONG_NESTED_HIERARCHY) && dVar.s(c10, fragment.getClass(), pVar.getClass())) {
            dVar.d(c10, pVar);
        }
    }

    private final void r(Fragment fragment, Runnable runnable) {
        if (fragment.isAdded()) {
            Handler g10 = fragment.getParentFragmentManager().B0().g();
            if (Intrinsics.a(g10.getLooper(), Looper.myLooper())) {
                runnable.run();
            } else {
                g10.post(runnable);
            }
        } else {
            runnable.run();
        }
    }

    private final boolean s(c cVar, Class<? extends Fragment> cls, Class<? extends n> cls2) {
        Set set = cVar.c().get(cls.getName());
        if (set == null) {
            return true;
        }
        if (Intrinsics.a(cls2.getSuperclass(), n.class) || !z.X(set, cls2.getSuperclass())) {
            return !set.contains(cls2);
        }
        return false;
    }
}
