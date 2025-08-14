package kl;

import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.List;
import kl.e;
import kl.f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public abstract class j implements e<Method> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Method f42474a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final List<Type> f42475b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final Type f42476c;

    public static final class a extends j implements d {

        /* renamed from: d  reason: collision with root package name */
        private final Object f42477d;

        public a(@NotNull Method method, Object obj) {
            super(method, r.j(), (DefaultConstructorMarker) null);
            this.f42477d = obj;
        }

        public Object call(@NotNull Object[] objArr) {
            d(objArr);
            return c(this.f42477d, objArr);
        }
    }

    public static final class b extends j {
        public b(@NotNull Method method) {
            super(method, q.e(method.getDeclaringClass()), (DefaultConstructorMarker) null);
        }

        public Object call(@NotNull Object[] objArr) {
            Object[] objArr2;
            d(objArr);
            Object obj = objArr[0];
            f.d dVar = f.f42455e;
            if (objArr.length <= 1) {
                objArr2 = new Object[0];
            } else {
                objArr2 = l.j(objArr, 1, objArr.length);
            }
            return c(obj, objArr2);
        }
    }

    private j(Method method, List<? extends Type> list) {
        this.f42474a = method;
        this.f42475b = list;
        this.f42476c = method.getReturnType();
    }

    public /* synthetic */ j(Method method, List list, DefaultConstructorMarker defaultConstructorMarker) {
        this(method, list);
    }

    @NotNull
    public final List<Type> b() {
        return this.f42475b;
    }

    /* access modifiers changed from: protected */
    public final Object c(Object obj, @NotNull Object[] objArr) {
        return this.f42474a.invoke(obj, Arrays.copyOf(objArr, objArr.length));
    }

    public void d(@NotNull Object[] objArr) {
        e.a.a(this, objArr);
    }

    /* renamed from: e */
    public final Method a() {
        return null;
    }

    @NotNull
    public final Type getReturnType() {
        return this.f42476c;
    }
}
