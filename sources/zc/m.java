package zc;

import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public abstract class m {

    /* renamed from: a  reason: collision with root package name */
    public static final m f29131a = c();

    class a extends m {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Method f29132b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Object f29133c;

        a(Method method, Object obj) {
            this.f29132b = method;
            this.f29133c = obj;
        }

        public <T> T d(Class<T> cls) throws Exception {
            m.b(cls);
            return this.f29132b.invoke(this.f29133c, new Object[]{cls});
        }
    }

    class b extends m {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Method f29134b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ int f29135c;

        b(Method method, int i10) {
            this.f29134b = method;
            this.f29135c = i10;
        }

        public <T> T d(Class<T> cls) throws Exception {
            m.b(cls);
            return this.f29134b.invoke((Object) null, new Object[]{cls, Integer.valueOf(this.f29135c)});
        }
    }

    class c extends m {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Method f29136b;

        c(Method method) {
            this.f29136b = method;
        }

        public <T> T d(Class<T> cls) throws Exception {
            m.b(cls);
            return this.f29136b.invoke((Object) null, new Object[]{cls, Object.class});
        }
    }

    class d extends m {
        d() {
        }

        public <T> T d(Class<T> cls) {
            throw new UnsupportedOperationException("Cannot allocate " + cls + ". Usage of JDK sun.misc.Unsafe is enabled, but it could not be used. Make sure your runtime is configured correctly.");
        }
    }

    /* access modifiers changed from: private */
    public static void b(Class<?> cls) {
        String a10 = c.a(cls);
        if (a10 != null) {
            throw new AssertionError("UnsafeAllocator is used for non-instantiable type: " + a10);
        }
    }

    private static m c() {
        try {
            Class<?> cls = Class.forName("sun.misc.Unsafe");
            Field declaredField = cls.getDeclaredField("theUnsafe");
            declaredField.setAccessible(true);
            return new a(cls.getMethod("allocateInstance", new Class[]{Class.class}), declaredField.get((Object) null));
        } catch (Exception unused) {
            try {
                Method declaredMethod = ObjectStreamClass.class.getDeclaredMethod("getConstructorId", new Class[]{Class.class});
                declaredMethod.setAccessible(true);
                int intValue = ((Integer) declaredMethod.invoke((Object) null, new Object[]{Object.class})).intValue();
                Method declaredMethod2 = ObjectStreamClass.class.getDeclaredMethod("newInstance", new Class[]{Class.class, Integer.TYPE});
                declaredMethod2.setAccessible(true);
                return new b(declaredMethod2, intValue);
            } catch (Exception unused2) {
                try {
                    Method declaredMethod3 = ObjectInputStream.class.getDeclaredMethod("newInstance", new Class[]{Class.class, Class.class});
                    declaredMethod3.setAccessible(true);
                    return new c(declaredMethod3);
                } catch (Exception unused3) {
                    return new d();
                }
            }
        }
    }

    public abstract <T> T d(Class<T> cls) throws Exception;
}
