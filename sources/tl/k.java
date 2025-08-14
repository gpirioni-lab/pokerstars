package tl;

import gm.g;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import pl.h0;

public final class k {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final a f46524c = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final ym.k f46525a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final a f46526b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final k a(@NotNull ClassLoader classLoader) {
            g gVar = new g(classLoader);
            g.a aVar = g.f41669b;
            g gVar2 = new g(Unit.class.getClassLoader());
            d dVar = new d(classLoader);
            g.a.C0753a a10 = aVar.a(gVar, gVar2, dVar, "runtime module for " + classLoader, j.f46523b, l.f46527a);
            return new k(a10.a().a(), new a(a10.b(), gVar), (DefaultConstructorMarker) null);
        }
    }

    private k(ym.k kVar, a aVar) {
        this.f46525a = kVar;
        this.f46526b = aVar;
    }

    public /* synthetic */ k(ym.k kVar, a aVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(kVar, aVar);
    }

    @NotNull
    public final ym.k a() {
        return this.f46525a;
    }

    @NotNull
    public final h0 b() {
        return this.f46525a.p();
    }

    @NotNull
    public final a c() {
        return this.f46526b;
    }
}
