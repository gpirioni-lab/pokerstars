package nn;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class h<T> {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final b f44192b = new b((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final c f44193c = new c();

    /* renamed from: a  reason: collision with root package name */
    private final Object f44194a;

    public static final class a extends c {

        /* renamed from: a  reason: collision with root package name */
        public final Throwable f44195a;

        public a(Throwable th2) {
            this.f44195a = th2;
        }

        public boolean equals(Object obj) {
            return (obj instanceof a) && Intrinsics.a(this.f44195a, ((a) obj).f44195a);
        }

        public int hashCode() {
            Throwable th2 = this.f44195a;
            if (th2 != null) {
                return th2.hashCode();
            }
            return 0;
        }

        @NotNull
        public String toString() {
            return "Closed(" + this.f44195a + ')';
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final <E> Object a(Throwable th2) {
            return h.c(new a(th2));
        }

        @NotNull
        public final <E> Object b() {
            return h.c(h.f44193c);
        }

        @NotNull
        public final <E> Object c(E e10) {
            return h.c(e10);
        }
    }

    public static class c {
        @NotNull
        public String toString() {
            return "Failed";
        }
    }

    private /* synthetic */ h(Object obj) {
        this.f44194a = obj;
    }

    public static final /* synthetic */ h b(Object obj) {
        return new h(obj);
    }

    @NotNull
    public static <T> Object c(Object obj) {
        return obj;
    }

    public static boolean d(Object obj, Object obj2) {
        return (obj2 instanceof h) && Intrinsics.a(obj, ((h) obj2).k());
    }

    public static final Throwable e(Object obj) {
        a aVar = obj instanceof a ? (a) obj : null;
        if (aVar != null) {
            return aVar.f44195a;
        }
        return null;
    }

    public static final T f(Object obj) {
        if (!(obj instanceof c)) {
            return obj;
        }
        return null;
    }

    public static int g(Object obj) {
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public static final boolean h(Object obj) {
        return obj instanceof a;
    }

    public static final boolean i(Object obj) {
        return !(obj instanceof c);
    }

    @NotNull
    public static String j(Object obj) {
        if (obj instanceof a) {
            return ((a) obj).toString();
        }
        return "Value(" + obj + ')';
    }

    public boolean equals(Object obj) {
        return d(this.f44194a, obj);
    }

    public int hashCode() {
        return g(this.f44194a);
    }

    public final /* synthetic */ Object k() {
        return this.f44194a;
    }

    @NotNull
    public String toString() {
        return j(this.f44194a);
    }
}
