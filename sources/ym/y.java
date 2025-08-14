package ym;

import im.c;
import km.c;
import km.g;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import pl.a1;

public abstract class y {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final c f47071a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final g f47072b;

    /* renamed from: c  reason: collision with root package name */
    private final a1 f47073c;

    public static final class a extends y {
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        private final im.c f47074d;

        /* renamed from: e  reason: collision with root package name */
        private final a f47075e;
        @NotNull

        /* renamed from: f  reason: collision with root package name */
        private final nm.b f47076f;
        @NotNull

        /* renamed from: g  reason: collision with root package name */
        private final c.C0766c f47077g;

        /* renamed from: h  reason: collision with root package name */
        private final boolean f47078h;

        public a(@NotNull im.c cVar, @NotNull km.c cVar2, @NotNull g gVar, a1 a1Var, a aVar) {
            super(cVar2, gVar, a1Var, (DefaultConstructorMarker) null);
            this.f47074d = cVar;
            this.f47075e = aVar;
            this.f47076f = w.a(cVar2, cVar.z0());
            c.C0766c d10 = km.b.f42490f.d(cVar.y0());
            this.f47077g = d10 == null ? c.C0766c.CLASS : d10;
            this.f47078h = km.b.f42491g.d(cVar.y0()).booleanValue();
        }

        @NotNull
        public nm.c a() {
            return this.f47076f.b();
        }

        @NotNull
        public final nm.b e() {
            return this.f47076f;
        }

        @NotNull
        public final im.c f() {
            return this.f47074d;
        }

        @NotNull
        public final c.C0766c g() {
            return this.f47077g;
        }

        public final a h() {
            return this.f47075e;
        }

        public final boolean i() {
            return this.f47078h;
        }
    }

    public static final class b extends y {
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        private final nm.c f47079d;

        public b(@NotNull nm.c cVar, @NotNull km.c cVar2, @NotNull g gVar, a1 a1Var) {
            super(cVar2, gVar, a1Var, (DefaultConstructorMarker) null);
            this.f47079d = cVar;
        }

        @NotNull
        public nm.c a() {
            return this.f47079d;
        }
    }

    private y(km.c cVar, g gVar, a1 a1Var) {
        this.f47071a = cVar;
        this.f47072b = gVar;
        this.f47073c = a1Var;
    }

    public /* synthetic */ y(km.c cVar, g gVar, a1 a1Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(cVar, gVar, a1Var);
    }

    @NotNull
    public abstract nm.c a();

    @NotNull
    public final km.c b() {
        return this.f47071a;
    }

    public final a1 c() {
        return this.f47073c;
    }

    @NotNull
    public final g d() {
        return this.f47072b;
    }

    @NotNull
    public String toString() {
        return getClass().getSimpleName() + ": " + a();
    }
}
