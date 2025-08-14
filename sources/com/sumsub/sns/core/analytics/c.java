package com.sumsub.sns.core.analytics;

import ch.a;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;
import sk.y;

@Metadata(bv = {}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0004\u0012\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0004\u0012\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0004\u0012\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0004¢\u0006\u0004\b\u001c\u0010\u001dJ&\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0004H\u0002J$\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0004*\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\u0004H\u0002J\u001c\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0006\u0010\u000b\u001a\u00020\u0007J\u0006\u0010\f\u001a\u00020\u0007J\u0006\u0010\b\u001a\u00020\u0007J,\u0010\n\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0004J$\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0004J$\u0010\n\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0004J$\u0010\f\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0004J$\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0004J$\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0004R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0011R \u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0012R \u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0012R \u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0012R \u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012R\"\u0010\u001b\u001a\u00020\u00178\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0018\u001a\u0004\b\n\u0010\u0019\"\u0004\b\n\u0010\u001a¨\u0006\u001e"}, d2 = {"Lcom/sumsub/sns/core/analytics/c;", "", "Lcom/sumsub/sns/core/analytics/Screen;", "screen", "", "", "payload", "", "b", "Lcom/sumsub/sns/core/analytics/GlobalStatePayload;", "a", "d", "c", "Lcom/sumsub/sns/core/analytics/Control;", "control", "f", "e", "Lcom/sumsub/sns/core/analytics/Screen;", "Ljava/util/Map;", "openPayload", "appearPayload", "closePayload", "cancelPayload", "", "Z", "()Z", "(Z)V", "onBackPressed", "<init>", "(Lcom/sumsub/sns/core/analytics/Screen;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class c {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Screen f33358a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Map<String, Object> f33359b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final Map<String, Object> f33360c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final Map<String, Object> f33361d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final Map<String, Object> f33362e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f33363f;

    public c(@NotNull Screen screen, @NotNull Map<String, ? extends Object> map, @NotNull Map<String, ? extends Object> map2, @NotNull Map<String, ? extends Object> map3, @NotNull Map<String, ? extends Object> map4) {
        this.f33358a = screen;
        this.f33359b = map;
        this.f33360c = map2;
        this.f33361d = map3;
        this.f33362e = map4;
    }

    public static /* synthetic */ void e(c cVar, Screen screen, Map map, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            map = n0.i();
        }
        cVar.e(screen, map);
    }

    public static /* synthetic */ void f(c cVar, Screen screen, Map map, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            map = n0.i();
        }
        cVar.f(screen, map);
    }

    public final void a(boolean z10) {
        this.f33363f = z10;
    }

    public final void b() {
        a(this.f33358a, this.f33360c);
    }

    public final void c() {
        if (this.f33363f) {
            b(this.f33358a, this.f33362e);
        } else {
            c(this.f33358a, this.f33361d);
        }
    }

    public final void d() {
        f(this.f33358a, this.f33359b);
    }

    public static /* synthetic */ void a(c cVar, Screen screen, Control control, Map map, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            map = n0.i();
        }
        cVar.a(screen, control, map);
    }

    private final void b(Screen screen, Map<String, ? extends Object> map) {
        if (screen != Screen.Other) {
            a.a(f.a(0, 1, (Object) null).a(screen).b().f().a((Map<String, ? extends Object>) n0.o(a((Map<GlobalStatePayload, ? extends Object>) a(screen)), map)), false, 1, (Object) null);
        }
    }

    public static /* synthetic */ void d(c cVar, Screen screen, Map map, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            map = n0.i();
        }
        cVar.d(screen, map);
    }

    public final void e(@NotNull Screen screen, @NotNull Map<String, ? extends Object> map) {
        if (screen != Screen.Other) {
            a.a(f.a(0, 1, (Object) null).a(screen).a(Control.BottomSheet).i().a((Map<String, ? extends Object>) n0.o(a((Map<GlobalStatePayload, ? extends Object>) a(screen)), map)), false, 1, (Object) null);
        }
    }

    public final void f(@NotNull Screen screen, @NotNull Map<String, ? extends Object> map) {
        if (screen != Screen.Other) {
            a.a(f.a(0, 1, (Object) null).a(screen).b().d().a((Map<String, ? extends Object>) n0.o(a((Map<GlobalStatePayload, ? extends Object>) a(screen)), map)), false, 1, (Object) null);
        }
    }

    public final void d(@NotNull Screen screen, @NotNull Map<String, ? extends Object> map) {
        if (screen != Screen.Other) {
            a.a(f.a(0, 1, (Object) null).a(screen).a(Control.BottomSheet).k().a((Map<String, ? extends Object>) n0.o(a((Map<GlobalStatePayload, ? extends Object>) a(screen)), map)), false, 1, (Object) null);
        }
    }

    public final void a(@NotNull Screen screen, @NotNull Control control, @NotNull Map<String, ? extends Object> map) {
        if (screen != Screen.Other) {
            a.a(f.a(0, 1, (Object) null).a(screen).a(control).c().a((Map<String, ? extends Object>) n0.o(a((Map<GlobalStatePayload, ? extends Object>) a(screen)), map)), false, 1, (Object) null);
        }
    }

    public final void c(@NotNull Screen screen, @NotNull Map<String, ? extends Object> map) {
        if (screen != Screen.Other) {
            a.a(f.a(0, 1, (Object) null).a(screen).b().n().a((Map<String, ? extends Object>) n0.o(a((Map<GlobalStatePayload, ? extends Object>) a(screen)), map)), false, 1, (Object) null);
        }
    }

    public final void a(@NotNull Screen screen, @NotNull Map<String, ? extends Object> map) {
        if (screen != Screen.Other) {
            a.a(f.a(0, 1, (Object) null).a(screen).b().e().a((Map<String, ? extends Object>) n0.o(a((Map<GlobalStatePayload, ? extends Object>) a(screen)), map)), false, 1, (Object) null);
        }
    }

    private final Map<String, Object> a(Map<GlobalStatePayload, ? extends Object> map) {
        Set<Map.Entry<GlobalStatePayload, ? extends Object>> entrySet = map.entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap(m.d(m0.e(s.u(entrySet, 10)), 16));
        for (Map.Entry entry : entrySet) {
            Pair a10 = y.a(((GlobalStatePayload) entry.getKey()).getText(), entry.getValue());
            linkedHashMap.put(a10.c(), a10.d());
        }
        return linkedHashMap;
    }

    private final Map<GlobalStatePayload, String> a(Screen screen) {
        return n0.o(b.f33346a.f(), m0.f(y.a(GlobalStatePayload.Screen, screen.getText())));
    }
}
