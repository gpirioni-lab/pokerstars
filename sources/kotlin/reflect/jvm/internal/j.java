package kotlin.reflect.jvm.internal;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.Comparator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import mm.d;
import org.jetbrains.annotations.NotNull;

public abstract class j {

    public static final class a extends j {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final Class<?> f43152a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final List<Method> f43153b;

        /* renamed from: kotlin.reflect.jvm.internal.j$a$a  reason: collision with other inner class name */
        static final class C0797a extends t implements Function1<Method, CharSequence> {

            /* renamed from: l  reason: collision with root package name */
            public static final C0797a f43154l = new C0797a();

            C0797a() {
                super(1);
            }

            @NotNull
            /* renamed from: a */
            public final CharSequence invoke(Method method) {
                return ul.d.b(method.getReturnType());
            }
        }

        public static final class b<T> implements Comparator {
            public final int compare(T t10, T t11) {
                return b.a(((Method) t10).getName(), ((Method) t11).getName());
            }
        }

        public a(@NotNull Class<?> cls) {
            super((DefaultConstructorMarker) null);
            this.f43152a = cls;
            this.f43153b = m.j0(cls.getDeclaredMethods(), new b());
        }

        @NotNull
        public String a() {
            return z.r0(this.f43153b, "", "<init>(", ")V", 0, (CharSequence) null, C0797a.f43154l, 24, (Object) null);
        }

        @NotNull
        public final List<Method> b() {
            return this.f43153b;
        }
    }

    public static final class b extends j {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final Constructor<?> f43155a;

        static final class a extends t implements Function1<Class<?>, CharSequence> {

            /* renamed from: l  reason: collision with root package name */
            public static final a f43156l = new a();

            a() {
                super(1);
            }

            @NotNull
            /* renamed from: a */
            public final CharSequence invoke(Class<?> cls) {
                return ul.d.b(cls);
            }
        }

        public b(@NotNull Constructor<?> constructor) {
            super((DefaultConstructorMarker) null);
            this.f43155a = constructor;
        }

        @NotNull
        public String a() {
            return m.Z(this.f43155a.getParameterTypes(), "", "<init>(", ")V", 0, (CharSequence) null, a.f43156l, 24, (Object) null);
        }

        @NotNull
        public final Constructor<?> b() {
            return this.f43155a;
        }
    }

    public static final class c extends j {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final Method f43157a;

        public c(@NotNull Method method) {
            super((DefaultConstructorMarker) null);
            this.f43157a = method;
        }

        @NotNull
        public String a() {
            return d0.b(this.f43157a);
        }

        @NotNull
        public final Method b() {
            return this.f43157a;
        }
    }

    public static final class d extends j {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final d.b f43158a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final String f43159b;

        public d(@NotNull d.b bVar) {
            super((DefaultConstructorMarker) null);
            this.f43158a = bVar;
            this.f43159b = bVar.a();
        }

        @NotNull
        public String a() {
            return this.f43159b;
        }

        @NotNull
        public final String b() {
            return this.f43158a.b();
        }
    }

    public static final class e extends j {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final d.b f43160a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final String f43161b;

        public e(@NotNull d.b bVar) {
            super((DefaultConstructorMarker) null);
            this.f43160a = bVar;
            this.f43161b = bVar.a();
        }

        @NotNull
        public String a() {
            return this.f43161b;
        }

        @NotNull
        public final String b() {
            return this.f43160a.b();
        }

        @NotNull
        public final String c() {
            return this.f43160a.c();
        }
    }

    private j() {
    }

    public /* synthetic */ j(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    public abstract String a();
}
