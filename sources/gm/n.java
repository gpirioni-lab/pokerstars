package gm;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import um.e;

public abstract class n {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final b f41691a = new b((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final d f41692b = new d(e.BOOLEAN);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final d f41693c = new d(e.CHAR);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final d f41694d = new d(e.BYTE);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public static final d f41695e = new d(e.SHORT);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public static final d f41696f = new d(e.INT);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public static final d f41697g = new d(e.FLOAT);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public static final d f41698h = new d(e.LONG);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public static final d f41699i = new d(e.DOUBLE);

    public static final class a extends n {
        @NotNull

        /* renamed from: j  reason: collision with root package name */
        private final n f41700j;

        public a(@NotNull n nVar) {
            super((DefaultConstructorMarker) null);
            this.f41700j = nVar;
        }

        @NotNull
        public final n i() {
            return this.f41700j;
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final d a() {
            return n.f41692b;
        }

        @NotNull
        public final d b() {
            return n.f41694d;
        }

        @NotNull
        public final d c() {
            return n.f41693c;
        }

        @NotNull
        public final d d() {
            return n.f41699i;
        }

        @NotNull
        public final d e() {
            return n.f41697g;
        }

        @NotNull
        public final d f() {
            return n.f41696f;
        }

        @NotNull
        public final d g() {
            return n.f41698h;
        }

        @NotNull
        public final d h() {
            return n.f41695e;
        }
    }

    public static final class c extends n {
        @NotNull

        /* renamed from: j  reason: collision with root package name */
        private final String f41701j;

        public c(@NotNull String str) {
            super((DefaultConstructorMarker) null);
            this.f41701j = str;
        }

        @NotNull
        public final String i() {
            return this.f41701j;
        }
    }

    public static final class d extends n {

        /* renamed from: j  reason: collision with root package name */
        private final e f41702j;

        public d(e eVar) {
            super((DefaultConstructorMarker) null);
            this.f41702j = eVar;
        }

        public final e i() {
            return this.f41702j;
        }
    }

    private n() {
    }

    public /* synthetic */ n(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    public String toString() {
        return p.f41703a.c(this);
    }
}
