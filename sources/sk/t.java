package sk;

import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class t<T> implements Serializable {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final a f39789b = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final Object f39790a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static final class b implements Serializable {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public final Throwable f39791a;

        public b(@NotNull Throwable th2) {
            this.f39791a = th2;
        }

        public boolean equals(Object obj) {
            return (obj instanceof b) && Intrinsics.a(this.f39791a, ((b) obj).f39791a);
        }

        public int hashCode() {
            return this.f39791a.hashCode();
        }

        @NotNull
        public String toString() {
            return "Failure(" + this.f39791a + ')';
        }
    }

    private /* synthetic */ t(Object obj) {
        this.f39790a = obj;
    }

    public static final /* synthetic */ t a(Object obj) {
        return new t(obj);
    }

    @NotNull
    public static <T> Object b(Object obj) {
        return obj;
    }

    public static boolean c(Object obj, Object obj2) {
        return (obj2 instanceof t) && Intrinsics.a(obj, ((t) obj2).j());
    }

    public static final boolean d(Object obj, Object obj2) {
        return Intrinsics.a(obj, obj2);
    }

    public static final Throwable e(Object obj) {
        if (obj instanceof b) {
            return ((b) obj).f39791a;
        }
        return null;
    }

    public static int f(Object obj) {
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public static final boolean g(Object obj) {
        return obj instanceof b;
    }

    public static final boolean h(Object obj) {
        return !(obj instanceof b);
    }

    @NotNull
    public static String i(Object obj) {
        if (obj instanceof b) {
            return ((b) obj).toString();
        }
        return "Success(" + obj + ')';
    }

    public boolean equals(Object obj) {
        return c(this.f39790a, obj);
    }

    public int hashCode() {
        return f(this.f39790a);
    }

    public final /* synthetic */ Object j() {
        return this.f39790a;
    }

    @NotNull
    public String toString() {
        return i(this.f39790a);
    }
}
