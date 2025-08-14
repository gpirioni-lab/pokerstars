package kotlin.coroutines.jvm.internal;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.lang.reflect.Method;
import org.jetbrains.annotations.NotNull;

final class i {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final i f39119a = new i();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final a f39120b = new a((Method) null, (Method) null, (Method) null);

    /* renamed from: c  reason: collision with root package name */
    private static a f39121c;

    private static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final Method f39122a;

        /* renamed from: b  reason: collision with root package name */
        public final Method f39123b;

        /* renamed from: c  reason: collision with root package name */
        public final Method f39124c;

        public a(Method method, Method method2, Method method3) {
            this.f39122a = method;
            this.f39123b = method2;
            this.f39124c = method3;
        }
    }

    private i() {
    }

    private final a a(a aVar) {
        try {
            a aVar2 = new a(Class.class.getDeclaredMethod("getModule", new Class[0]), aVar.getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", new Class[0]), aVar.getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod(AppMeasurementSdk.ConditionalUserProperty.NAME, new Class[0]));
            f39121c = aVar2;
            return aVar2;
        } catch (Exception unused) {
            a aVar3 = f39120b;
            f39121c = aVar3;
            return aVar3;
        }
    }

    public final String b(@NotNull a aVar) {
        Object obj;
        Object obj2;
        Object obj3;
        a aVar2 = f39121c;
        if (aVar2 == null) {
            aVar2 = a(aVar);
        }
        if (aVar2 == f39120b) {
            return null;
        }
        Method method = aVar2.f39122a;
        if (method != null) {
            obj = method.invoke(aVar.getClass(), new Object[0]);
        } else {
            obj = null;
        }
        if (obj == null) {
            return null;
        }
        Method method2 = aVar2.f39123b;
        if (method2 != null) {
            obj2 = method2.invoke(obj, new Object[0]);
        } else {
            obj2 = null;
        }
        if (obj2 == null) {
            return null;
        }
        Method method3 = aVar2.f39124c;
        if (method3 != null) {
            obj3 = method3.invoke(obj2, new Object[0]);
        } else {
            obj3 = null;
        }
        if (obj3 instanceof String) {
            return (String) obj3;
        }
        return null;
    }
}
