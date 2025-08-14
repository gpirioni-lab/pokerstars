package androidx.lifecycle;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

public final class a0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a0 f5905a = new a0();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final Map<Class<?>, Integer> f5906b = new HashMap();
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static final Map<Class<?>, List<Constructor<? extends k>>> f5907c = new HashMap();

    private a0() {
    }

    private final k a(Constructor<? extends k> constructor, Object obj) {
        try {
            return (k) constructor.newInstance(new Object[]{obj});
        } catch (IllegalAccessException e10) {
            throw new RuntimeException(e10);
        } catch (InstantiationException e11) {
            throw new RuntimeException(e11);
        } catch (InvocationTargetException e12) {
            throw new RuntimeException(e12);
        }
    }

    private final Constructor<? extends k> b(Class<?> cls) {
        String str;
        boolean z10;
        boolean z11;
        try {
            Package packageR = cls.getPackage();
            String canonicalName = cls.getCanonicalName();
            if (packageR != null) {
                str = packageR.getName();
            } else {
                str = "";
            }
            if (str.length() == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                canonicalName = canonicalName.substring(str.length() + 1);
            }
            String c10 = c(canonicalName);
            if (str.length() == 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (!z11) {
                c10 = str + '.' + c10;
            }
            Constructor<?> declaredConstructor = Class.forName(c10).getDeclaredConstructor(new Class[]{cls});
            if (declaredConstructor.isAccessible()) {
                return declaredConstructor;
            }
            declaredConstructor.setAccessible(true);
            return declaredConstructor;
        } catch (ClassNotFoundException unused) {
            return null;
        } catch (NoSuchMethodException e10) {
            throw new RuntimeException(e10);
        }
    }

    @NotNull
    public static final String c(@NotNull String str) {
        return r.L(str, ".", "_", false, 4, (Object) null) + "_LifecycleAdapter";
    }

    private final int d(Class<?> cls) {
        Map<Class<?>, Integer> map = f5906b;
        Integer num = map.get(cls);
        if (num != null) {
            return num.intValue();
        }
        int g10 = g(cls);
        map.put(cls, Integer.valueOf(g10));
        return g10;
    }

    private final boolean e(Class<?> cls) {
        return cls != null && u.class.isAssignableFrom(cls);
    }

    @NotNull
    public static final s f(@NotNull Object obj) {
        boolean z10 = obj instanceof s;
        boolean z11 = obj instanceof g;
        if (z10 && z11) {
            return new DefaultLifecycleObserverAdapter((g) obj, (s) obj);
        }
        if (z11) {
            return new DefaultLifecycleObserverAdapter((g) obj, (s) null);
        }
        if (z10) {
            return (s) obj;
        }
        Class<?> cls = obj.getClass();
        a0 a0Var = f5905a;
        if (a0Var.d(cls) != 2) {
            return new ReflectiveGenericLifecycleObserver(obj);
        }
        List list = f5907c.get(cls);
        if (list.size() == 1) {
            return new SingleGeneratedAdapterObserver(a0Var.a((Constructor) list.get(0), obj));
        }
        int size = list.size();
        k[] kVarArr = new k[size];
        for (int i10 = 0; i10 < size; i10++) {
            kVarArr[i10] = f5905a.a((Constructor) list.get(i10), obj);
        }
        return new CompositeGeneratedAdaptersObserver(kVarArr);
    }

    private final int g(Class<?> cls) {
        if (cls.getCanonicalName() == null) {
            return 1;
        }
        Constructor<? extends k> b10 = b(cls);
        if (b10 != null) {
            f5907c.put(cls, q.e(b10));
            return 2;
        } else if (c.f5913c.d(cls)) {
            return 1;
        } else {
            Class<? super Object> superclass = cls.getSuperclass();
            ArrayList arrayList = null;
            if (e(superclass)) {
                if (d(superclass) == 1) {
                    return 1;
                }
                arrayList = new ArrayList(f5907c.get(superclass));
            }
            for (Class cls2 : cls.getInterfaces()) {
                if (e(cls2)) {
                    if (d(cls2) == 1) {
                        return 1;
                    }
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.addAll(f5907c.get(cls2));
                }
            }
            if (arrayList == null) {
                return 1;
            }
            f5907c.put(cls, arrayList);
            return 2;
        }
    }
}
