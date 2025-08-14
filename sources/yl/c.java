package yl;

import am.g;
import bm.e;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import em.a;
import em.d;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import ml.k;
import nm.b;
import nm.f;
import org.jetbrains.annotations.NotNull;
import sk.y;
import xl.b0;

public final class c {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final c f46915a = new c();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final f f46916b = f.m(WebComponentsConstants.StarsWebConstants.MESSAGE);
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static final f f46917c = f.m("allowedTargets");
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private static final f f46918d = f.m("value");
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private static final Map<nm.c, nm.c> f46919e = n0.l(y.a(k.a.H, b0.f46760d), y.a(k.a.L, b0.f46762f), y.a(k.a.P, b0.f46765i));

    private c() {
    }

    public static /* synthetic */ kotlin.reflect.jvm.internal.impl.descriptors.annotations.c f(c cVar, a aVar, g gVar, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return cVar.e(aVar, gVar, z10);
    }

    public final kotlin.reflect.jvm.internal.impl.descriptors.annotations.c a(@NotNull nm.c cVar, @NotNull d dVar, @NotNull g gVar) {
        a a10;
        a a11;
        if (Intrinsics.a(cVar, k.a.f43973y) && ((a11 = dVar.a(b0.f46764h)) != null || dVar.C())) {
            return new e(a11, gVar);
        }
        nm.c cVar2 = f46919e.get(cVar);
        if (cVar2 == null || (a10 = dVar.a(cVar2)) == null) {
            return null;
        }
        return f(f46915a, a10, gVar, false, 4, (Object) null);
    }

    @NotNull
    public final f b() {
        return f46916b;
    }

    @NotNull
    public final f c() {
        return f46918d;
    }

    @NotNull
    public final f d() {
        return f46917c;
    }

    public final kotlin.reflect.jvm.internal.impl.descriptors.annotations.c e(@NotNull a aVar, @NotNull g gVar, boolean z10) {
        b g10 = aVar.g();
        if (Intrinsics.a(g10, b.m(b0.f46760d))) {
            return new i(aVar, gVar);
        }
        if (Intrinsics.a(g10, b.m(b0.f46762f))) {
            return new h(aVar, gVar);
        }
        if (Intrinsics.a(g10, b.m(b0.f46765i))) {
            return new b(gVar, aVar, k.a.P);
        }
        if (Intrinsics.a(g10, b.m(b0.f46764h))) {
            return null;
        }
        return new e(gVar, aVar, z10);
    }
}
