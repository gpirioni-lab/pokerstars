package kotlin.reflect.jvm.internal;

import java.lang.ref.SoftReference;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

public class z {

    public static class a<T> extends c<T> implements Function0<T> {

        /* renamed from: b  reason: collision with root package name */
        private final Function0<T> f43294b;

        /* renamed from: c  reason: collision with root package name */
        private volatile SoftReference<Object> f43295c;

        public a(T t10, @NotNull Function0<T> function0) {
            if (function0 == null) {
                e(0);
            }
            this.f43295c = null;
            this.f43294b = function0;
            if (t10 != null) {
                this.f43295c = new SoftReference<>(a(t10));
            }
        }

        private static /* synthetic */ void e(int i10) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", new Object[]{"initializer", "kotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal", "<init>"}));
        }

        public T invoke() {
            Object obj;
            SoftReference<Object> softReference = this.f43295c;
            if (softReference != null && (obj = softReference.get()) != null) {
                return c(obj);
            }
            T invoke = this.f43294b.invoke();
            this.f43295c = new SoftReference<>(a(invoke));
            return invoke;
        }
    }

    public static class b<T> extends c<T> {

        /* renamed from: b  reason: collision with root package name */
        private final Function0<T> f43296b;

        /* renamed from: c  reason: collision with root package name */
        private volatile Object f43297c;

        public b(@NotNull Function0<T> function0) {
            if (function0 == null) {
                e(0);
            }
            this.f43297c = null;
            this.f43296b = function0;
        }

        private static /* synthetic */ void e(int i10) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", new Object[]{"initializer", "kotlin/reflect/jvm/internal/ReflectProperties$LazyVal", "<init>"}));
        }

        public T invoke() {
            Object obj = this.f43297c;
            if (obj != null) {
                return c(obj);
            }
            T invoke = this.f43296b.invoke();
            this.f43297c = a(invoke);
            return invoke;
        }
    }

    public static abstract class c<T> {

        /* renamed from: a  reason: collision with root package name */
        private static final Object f43298a = new a();

        static class a {
            a() {
            }
        }

        /* access modifiers changed from: protected */
        public Object a(T t10) {
            return t10 == null ? f43298a : t10;
        }

        public final T b(Object obj, Object obj2) {
            return invoke();
        }

        /* access modifiers changed from: protected */
        public T c(Object obj) {
            if (obj == f43298a) {
                return null;
            }
            return obj;
        }

        public abstract T invoke();
    }

    private static /* synthetic */ void a(int i10) {
        Object[] objArr = new Object[3];
        objArr[0] = "initializer";
        objArr[1] = "kotlin/reflect/jvm/internal/ReflectProperties";
        if (i10 == 1 || i10 == 2) {
            objArr[2] = "lazySoft";
        } else {
            objArr[2] = "lazy";
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    @NotNull
    public static <T> b<T> b(@NotNull Function0<T> function0) {
        if (function0 == null) {
            a(0);
        }
        return new b<>(function0);
    }

    @NotNull
    public static <T> a<T> c(T t10, @NotNull Function0<T> function0) {
        if (function0 == null) {
            a(1);
        }
        return new a<>(t10, function0);
    }

    @NotNull
    public static <T> a<T> d(@NotNull Function0<T> function0) {
        if (function0 == null) {
            a(2);
        }
        return c((Object) null, function0);
    }
}
