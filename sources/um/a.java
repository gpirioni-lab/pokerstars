package um;

import am.g;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import nm.f;
import org.jetbrains.annotations.NotNull;
import pl.d;
import pl.e;
import pl.z0;

public final class a implements f {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final List<f> f46635b;

    public a(@NotNull List<? extends f> list) {
        this.f46635b = list;
    }

    public void a(@NotNull g gVar, @NotNull e eVar, @NotNull f fVar, @NotNull Collection<z0> collection) {
        for (f a10 : this.f46635b) {
            a10.a(gVar, eVar, fVar, collection);
        }
    }

    public void b(@NotNull g gVar, @NotNull e eVar, @NotNull List<d> list) {
        for (f b10 : this.f46635b) {
            b10.b(gVar, eVar, list);
        }
    }

    @NotNull
    public List<f> c(@NotNull g gVar, @NotNull e eVar) {
        List<f> list = this.f46635b;
        ArrayList arrayList = new ArrayList();
        for (f c10 : list) {
            boolean unused = w.z(arrayList, c10.c(gVar, eVar));
        }
        return arrayList;
    }

    public void d(@NotNull g gVar, @NotNull e eVar, @NotNull f fVar, @NotNull Collection<z0> collection) {
        for (f d10 : this.f46635b) {
            d10.d(gVar, eVar, fVar, collection);
        }
    }

    @NotNull
    public List<f> e(@NotNull g gVar, @NotNull e eVar) {
        List<f> list = this.f46635b;
        ArrayList arrayList = new ArrayList();
        for (f e10 : list) {
            boolean unused = w.z(arrayList, e10.e(gVar, eVar));
        }
        return arrayList;
    }

    public void f(@NotNull g gVar, @NotNull e eVar, @NotNull f fVar, @NotNull List<e> list) {
        for (f f10 : this.f46635b) {
            f10.f(gVar, eVar, fVar, list);
        }
    }

    @NotNull
    public List<f> g(@NotNull g gVar, @NotNull e eVar) {
        List<f> list = this.f46635b;
        ArrayList arrayList = new ArrayList();
        for (f g10 : list) {
            boolean unused = w.z(arrayList, g10.g(gVar, eVar));
        }
        return arrayList;
    }
}
