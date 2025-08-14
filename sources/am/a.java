package am;

import em.z;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;
import pl.g;
import pl.m;
import sk.q;
import xl.y;

public final class a {

    /* renamed from: am.a$a  reason: collision with other inner class name */
    static final class C0727a extends t implements Function0<y> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ g f40998l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ g f40999m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        C0727a(g gVar, g gVar2) {
            super(0);
            this.f40998l = gVar;
            this.f40999m = gVar2;
        }

        /* renamed from: b */
        public final y invoke() {
            return a.g(this.f40998l, this.f40999m.getAnnotations());
        }
    }

    static final class b extends t implements Function0<y> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ g f41000l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ kotlin.reflect.jvm.internal.impl.descriptors.annotations.g f41001m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(g gVar, kotlin.reflect.jvm.internal.impl.descriptors.annotations.g gVar2) {
            super(0);
            this.f41000l = gVar;
            this.f41001m = gVar2;
        }

        /* renamed from: b */
        public final y invoke() {
            return a.g(this.f41000l, this.f41001m);
        }
    }

    @NotNull
    public static final g a(@NotNull g gVar, @NotNull k kVar) {
        return new g(gVar.a(), kVar, gVar.c());
    }

    private static final g b(g gVar, m mVar, z zVar, int i10, sk.m<y> mVar2) {
        k kVar;
        b a10 = gVar.a();
        if (zVar != null) {
            kVar = new h(gVar, mVar, zVar, i10);
        } else {
            kVar = gVar.f();
        }
        return new g(a10, kVar, mVar2);
    }

    @NotNull
    public static final g c(@NotNull g gVar, @NotNull g gVar2, z zVar, int i10) {
        return b(gVar, gVar2, zVar, i10, o.b(q.NONE, new C0727a(gVar, gVar2)));
    }

    public static /* synthetic */ g d(g gVar, g gVar2, z zVar, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            zVar = null;
        }
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        return c(gVar, gVar2, zVar, i10);
    }

    @NotNull
    public static final g e(@NotNull g gVar, @NotNull m mVar, @NotNull z zVar, int i10) {
        return b(gVar, mVar, zVar, i10, gVar.c());
    }

    public static /* synthetic */ g f(g gVar, m mVar, z zVar, int i10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        return e(gVar, mVar, zVar, i10);
    }

    public static final y g(@NotNull g gVar, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.annotations.g gVar2) {
        return gVar.a().a().c(gVar.b(), gVar2);
    }

    @NotNull
    public static final g h(@NotNull g gVar, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.annotations.g gVar2) {
        if (gVar2.isEmpty()) {
            return gVar;
        }
        return new g(gVar.a(), gVar.f(), o.b(q.NONE, new b(gVar, gVar2)));
    }

    @NotNull
    public static final g i(@NotNull g gVar, @NotNull b bVar) {
        return new g(bVar, gVar.f(), gVar.c());
    }
}
