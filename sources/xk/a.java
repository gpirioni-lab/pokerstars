package xk;

import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.b;
import kotlin.random.c;
import org.jetbrains.annotations.NotNull;

public class a {

    /* renamed from: xk.a$a  reason: collision with other inner class name */
    private static final class C0720a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final C0720a f40807a = new C0720a();

        /* renamed from: b  reason: collision with root package name */
        public static final Method f40808b;

        /* renamed from: c  reason: collision with root package name */
        public static final Method f40809c;

        static {
            Method method;
            Method method2;
            boolean z10;
            Class<Throwable> cls = Throwable.class;
            Method[] methods = cls.getMethods();
            int length = methods.length;
            int i10 = 0;
            int i11 = 0;
            while (true) {
                method = null;
                if (i11 >= length) {
                    method2 = null;
                    break;
                }
                method2 = methods[i11];
                if (!Intrinsics.a(method2.getName(), "addSuppressed") || !Intrinsics.a(m.h0(method2.getParameterTypes()), cls)) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (z10) {
                    break;
                }
                i11++;
            }
            f40808b = method2;
            int length2 = methods.length;
            while (true) {
                if (i10 >= length2) {
                    break;
                }
                Method method3 = methods[i10];
                if (Intrinsics.a(method3.getName(), "getSuppressed")) {
                    method = method3;
                    break;
                }
                i10++;
            }
            f40809c = method;
        }

        private C0720a() {
        }
    }

    public void a(@NotNull Throwable th2, @NotNull Throwable th3) {
        Method method = C0720a.f40808b;
        if (method != null) {
            method.invoke(th2, new Object[]{th3});
        }
    }

    @NotNull
    public c b() {
        return new b();
    }
}
