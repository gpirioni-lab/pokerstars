package retrofit2;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
import retrofit2.c;
import retrofit2.f;

class r {

    /* renamed from: c  reason: collision with root package name */
    private static final r f46046c = e();

    /* renamed from: a  reason: collision with root package name */
    private final boolean f46047a;

    /* renamed from: b  reason: collision with root package name */
    private final Constructor<MethodHandles.Lookup> f46048b;

    static final class a extends r {

        /* renamed from: retrofit2.r$a$a  reason: collision with other inner class name */
        static final class C0854a implements Executor {

            /* renamed from: a  reason: collision with root package name */
            private final Handler f46049a = new Handler(Looper.getMainLooper());

            C0854a() {
            }

            public void execute(Runnable runnable) {
                this.f46049a.post(runnable);
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a() {
            super(Build.VERSION.SDK_INT >= 24);
        }

        public Executor b() {
            return new C0854a();
        }

        /* access modifiers changed from: package-private */
        public Object g(Method method, Class<?> cls, Object obj, Object... objArr) throws Throwable {
            if (Build.VERSION.SDK_INT >= 26) {
                return r.super.g(method, cls, obj, objArr);
            }
            throw new UnsupportedOperationException("Calling default methods on API 24 and 25 is not supported");
        }
    }

    r(boolean z10) {
        this.f46047a = z10;
        Constructor<MethodHandles.Lookup> constructor = null;
        if (z10) {
            Class<MethodHandles.Lookup> cls = MethodHandles.Lookup.class;
            try {
                constructor = cls.getDeclaredConstructor(new Class[]{Class.class, Integer.TYPE});
                constructor.setAccessible(true);
            } catch (NoClassDefFoundError | NoSuchMethodException unused) {
            }
        }
        this.f46048b = constructor;
    }

    private static r e() {
        if ("Dalvik".equals(System.getProperty("java.vm.name"))) {
            return new a();
        }
        return new r(true);
    }

    static r f() {
        return f46046c;
    }

    /* access modifiers changed from: package-private */
    public List<? extends c.a> a(Executor executor) {
        g gVar = new g(executor);
        if (!this.f46047a) {
            return Collections.singletonList(gVar);
        }
        return Arrays.asList(new c.a[]{e.f45938b, gVar});
    }

    /* access modifiers changed from: package-private */
    public Executor b() {
        return null;
    }

    /* access modifiers changed from: package-private */
    public List<? extends f.a> c() {
        return this.f46047a ? Collections.singletonList(o.f45999a) : Collections.emptyList();
    }

    /* access modifiers changed from: package-private */
    public int d() {
        return this.f46047a ? 1 : 0;
    }

    /* access modifiers changed from: package-private */
    @IgnoreJRERequirement
    public Object g(Method method, Class<?> cls, Object obj, Object... objArr) throws Throwable {
        MethodHandles.Lookup lookup;
        Constructor<MethodHandles.Lookup> constructor = this.f46048b;
        if (constructor != null) {
            lookup = constructor.newInstance(new Object[]{cls, -1});
        } else {
            lookup = MethodHandles.lookup();
        }
        return lookup.unreflectSpecial(method, cls).bindTo(obj).invokeWithArguments(objArr);
    }

    /* access modifiers changed from: package-private */
    @IgnoreJRERequirement
    public boolean h(Method method) {
        return this.f46047a && method.isDefault();
    }
}
