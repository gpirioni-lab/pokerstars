package androidx.lifecycle;

import androidx.annotation.Nullable;
import androidx.lifecycle.m;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Deprecated
final class c {

    /* renamed from: c  reason: collision with root package name */
    static c f5913c = new c();

    /* renamed from: a  reason: collision with root package name */
    private final Map<Class<?>, a> f5914a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    private final Map<Class<?>, Boolean> f5915b = new HashMap();

    @Deprecated
    static class a {

        /* renamed from: a  reason: collision with root package name */
        final Map<m.a, List<b>> f5916a = new HashMap();

        /* renamed from: b  reason: collision with root package name */
        final Map<b, m.a> f5917b;

        a(Map<b, m.a> map) {
            this.f5917b = map;
            for (Map.Entry next : map.entrySet()) {
                m.a aVar = (m.a) next.getValue();
                List list = this.f5916a.get(aVar);
                if (list == null) {
                    list = new ArrayList();
                    this.f5916a.put(aVar, list);
                }
                list.add((b) next.getKey());
            }
        }

        private static void b(List<b> list, v vVar, m.a aVar, Object obj) {
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    list.get(size).a(vVar, aVar, obj);
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void a(v vVar, m.a aVar, Object obj) {
            b(this.f5916a.get(aVar), vVar, aVar, obj);
            b(this.f5916a.get(m.a.ON_ANY), vVar, aVar, obj);
        }
    }

    @Deprecated
    static final class b {

        /* renamed from: a  reason: collision with root package name */
        final int f5918a;

        /* renamed from: b  reason: collision with root package name */
        final Method f5919b;

        b(int i10, Method method) {
            this.f5918a = i10;
            this.f5919b = method;
            method.setAccessible(true);
        }

        /* access modifiers changed from: package-private */
        public void a(v vVar, m.a aVar, Object obj) {
            try {
                int i10 = this.f5918a;
                if (i10 == 0) {
                    this.f5919b.invoke(obj, new Object[0]);
                } else if (i10 == 1) {
                    this.f5919b.invoke(obj, new Object[]{vVar});
                } else if (i10 == 2) {
                    this.f5919b.invoke(obj, new Object[]{vVar, aVar});
                }
            } catch (InvocationTargetException e10) {
                throw new RuntimeException("Failed to call observer method", e10.getCause());
            } catch (IllegalAccessException e11) {
                throw new RuntimeException(e11);
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (this.f5918a != bVar.f5918a || !this.f5919b.getName().equals(bVar.f5919b.getName())) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return (this.f5918a * 31) + this.f5919b.getName().hashCode();
        }
    }

    c() {
    }

    private a a(Class<?> cls, @Nullable Method[] methodArr) {
        int i10;
        a c10;
        Class<? super Object> superclass = cls.getSuperclass();
        HashMap hashMap = new HashMap();
        if (!(superclass == null || (c10 = c(superclass)) == null)) {
            hashMap.putAll(c10.f5917b);
        }
        for (Class c11 : cls.getInterfaces()) {
            for (Map.Entry next : c(c11).f5917b.entrySet()) {
                e(hashMap, (b) next.getKey(), (m.a) next.getValue(), cls);
            }
        }
        if (methodArr == null) {
            methodArr = b(cls);
        }
        boolean z10 = false;
        for (Method method : methodArr) {
            f0 f0Var = (f0) method.getAnnotation(f0.class);
            if (f0Var != null) {
                Class[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i10 = 0;
                } else if (v.class.isAssignableFrom(parameterTypes[0])) {
                    i10 = 1;
                } else {
                    throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                }
                m.a value = f0Var.value();
                if (parameterTypes.length > 1) {
                    if (!m.a.class.isAssignableFrom(parameterTypes[1])) {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    } else if (value == m.a.ON_ANY) {
                        i10 = 2;
                    } else {
                        throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                    }
                }
                if (parameterTypes.length <= 2) {
                    e(hashMap, new b(i10, method), value, cls);
                    z10 = true;
                } else {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
            }
        }
        a aVar = new a(hashMap);
        this.f5914a.put(cls, aVar);
        this.f5915b.put(cls, Boolean.valueOf(z10));
        return aVar;
    }

    private Method[] b(Class<?> cls) {
        try {
            return cls.getDeclaredMethods();
        } catch (NoClassDefFoundError e10) {
            throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e10);
        }
    }

    private void e(Map<b, m.a> map, b bVar, m.a aVar, Class<?> cls) {
        m.a aVar2 = map.get(bVar);
        if (aVar2 != null && aVar != aVar2) {
            Method method = bVar.f5919b;
            throw new IllegalArgumentException("Method " + method.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + aVar2 + ", new value " + aVar);
        } else if (aVar2 == null) {
            map.put(bVar, aVar);
        }
    }

    /* access modifiers changed from: package-private */
    public a c(Class<?> cls) {
        a aVar = this.f5914a.get(cls);
        if (aVar != null) {
            return aVar;
        }
        return a(cls, (Method[]) null);
    }

    /* access modifiers changed from: package-private */
    public boolean d(Class<?> cls) {
        Boolean bool = this.f5915b.get(cls);
        if (bool != null) {
            return bool.booleanValue();
        }
        Method[] b10 = b(cls);
        for (Method annotation : b10) {
            if (((f0) annotation.getAnnotation(f0.class)) != null) {
                a(cls, b10);
                return true;
            }
        }
        this.f5915b.put(cls, Boolean.FALSE);
        return false;
    }
}
