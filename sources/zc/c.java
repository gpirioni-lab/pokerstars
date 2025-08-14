package zc;

import com.nimbusds.jose.shaded.gson.r;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.ConcurrentSkipListMap;

public final class c {

    /* renamed from: a  reason: collision with root package name */
    private final Map<Type, com.nimbusds.jose.shaded.gson.f<?>> f29066a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f29067b;

    /* renamed from: c  reason: collision with root package name */
    private final List<com.nimbusds.jose.shaded.gson.r> f29068c;

    class a implements h<T> {
        a() {
        }

        public T construct() {
            return new TreeSet();
        }
    }

    class b implements h<T> {
        b() {
        }

        public T construct() {
            return new LinkedHashSet();
        }
    }

    /* renamed from: zc.c$c  reason: collision with other inner class name */
    class C0456c implements h<T> {
        C0456c() {
        }

        public T construct() {
            return new ArrayDeque();
        }
    }

    class d implements h<T> {
        d() {
        }

        public T construct() {
            return new ArrayList();
        }
    }

    class e implements h<T> {
        e() {
        }

        public T construct() {
            return new ConcurrentSkipListMap();
        }
    }

    class f implements h<T> {
        f() {
        }

        public T construct() {
            return new ConcurrentHashMap();
        }
    }

    class g implements h<T> {
        g() {
        }

        public T construct() {
            return new TreeMap();
        }
    }

    class h implements h<T> {
        h() {
        }

        public T construct() {
            return new LinkedHashMap();
        }
    }

    class i implements h<T> {
        i() {
        }

        public T construct() {
            return new g();
        }
    }

    class j implements h<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Class f29069a;

        j(Class cls) {
            this.f29069a = cls;
        }

        public T construct() {
            try {
                return m.f29131a.d(this.f29069a);
            } catch (Exception e10) {
                throw new RuntimeException("Unable to create instance of " + this.f29069a + ". Registering an InstanceCreator or a TypeAdapter for this type, or adding a no-args constructor may fix this problem.", e10);
            }
        }
    }

    class k implements h<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.nimbusds.jose.shaded.gson.f f29071a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Type f29072b;

        k(com.nimbusds.jose.shaded.gson.f fVar, Type type) {
            this.f29071a = fVar;
            this.f29072b = type;
        }

        public T construct() {
            return this.f29071a.createInstance(this.f29072b);
        }
    }

    class l implements h<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f29074a;

        l(String str) {
            this.f29074a = str;
        }

        public T construct() {
            throw new com.nimbusds.jose.shaded.gson.j(this.f29074a);
        }
    }

    class m implements h<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.nimbusds.jose.shaded.gson.f f29076a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Type f29077b;

        m(com.nimbusds.jose.shaded.gson.f fVar, Type type) {
            this.f29076a = fVar;
            this.f29077b = type;
        }

        public T construct() {
            return this.f29076a.createInstance(this.f29077b);
        }
    }

    class n implements h<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f29079a;

        n(String str) {
            this.f29079a = str;
        }

        public T construct() {
            throw new com.nimbusds.jose.shaded.gson.j(this.f29079a);
        }
    }

    class o implements h<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f29081a;

        o(String str) {
            this.f29081a = str;
        }

        public T construct() {
            throw new com.nimbusds.jose.shaded.gson.j(this.f29081a);
        }
    }

    class p implements h<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Type f29083a;

        p(Type type) {
            this.f29083a = type;
        }

        public T construct() {
            Type type = this.f29083a;
            if (type instanceof ParameterizedType) {
                Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
                if (type2 instanceof Class) {
                    return EnumSet.noneOf((Class) type2);
                }
                throw new com.nimbusds.jose.shaded.gson.j("Invalid EnumSet type: " + this.f29083a.toString());
            }
            throw new com.nimbusds.jose.shaded.gson.j("Invalid EnumSet type: " + this.f29083a.toString());
        }
    }

    class q implements h<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Type f29084a;

        q(Type type) {
            this.f29084a = type;
        }

        public T construct() {
            Type type = this.f29084a;
            if (type instanceof ParameterizedType) {
                Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
                if (type2 instanceof Class) {
                    return new EnumMap((Class) type2);
                }
                throw new com.nimbusds.jose.shaded.gson.j("Invalid EnumMap type: " + this.f29084a.toString());
            }
            throw new com.nimbusds.jose.shaded.gson.j("Invalid EnumMap type: " + this.f29084a.toString());
        }
    }

    class r implements h<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f29085a;

        r(String str) {
            this.f29085a = str;
        }

        public T construct() {
            throw new com.nimbusds.jose.shaded.gson.j(this.f29085a);
        }
    }

    class s implements h<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f29086a;

        s(String str) {
            this.f29086a = str;
        }

        public T construct() {
            throw new com.nimbusds.jose.shaded.gson.j(this.f29086a);
        }
    }

    class t implements h<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Constructor f29087a;

        t(Constructor constructor) {
            this.f29087a = constructor;
        }

        public T construct() {
            try {
                return this.f29087a.newInstance(new Object[0]);
            } catch (InstantiationException e10) {
                throw new RuntimeException("Failed to invoke constructor '" + bd.a.c(this.f29087a) + "' with no args", e10);
            } catch (InvocationTargetException e11) {
                throw new RuntimeException("Failed to invoke constructor '" + bd.a.c(this.f29087a) + "' with no args", e11.getCause());
            } catch (IllegalAccessException e12) {
                throw bd.a.e(e12);
            }
        }
    }

    public c(Map<Type, com.nimbusds.jose.shaded.gson.f<?>> map, boolean z10, List<com.nimbusds.jose.shaded.gson.r> list) {
        this.f29066a = map;
        this.f29067b = z10;
        this.f29068c = list;
    }

    static String a(Class<?> cls) {
        int modifiers = cls.getModifiers();
        if (Modifier.isInterface(modifiers)) {
            return "Interfaces can't be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Interface name: " + cls.getName();
        } else if (!Modifier.isAbstract(modifiers)) {
            return null;
        } else {
            return "Abstract classes can't be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Class name: " + cls.getName();
        }
    }

    private static <T> h<T> c(Class<? super T> cls, r.a aVar) {
        String l10;
        if (Modifier.isAbstract(cls.getModifiers())) {
            return null;
        }
        boolean z10 = false;
        try {
            Constructor<? super T> declaredConstructor = cls.getDeclaredConstructor(new Class[0]);
            r.a aVar2 = r.a.ALLOW;
            if (aVar == aVar2 || (k.a(declaredConstructor, (Object) null) && (aVar != r.a.BLOCK_ALL || Modifier.isPublic(declaredConstructor.getModifiers())))) {
                z10 = true;
            }
            if (!z10) {
                return new r("Unable to invoke no-args constructor of " + cls + "; constructor is not accessible and ReflectionAccessFilter does not permit making it accessible. Register an InstanceCreator or a TypeAdapter for this type, change the visibility of the constructor or adjust the access filter.");
            } else if (aVar != aVar2 || (l10 = bd.a.l(declaredConstructor)) == null) {
                return new t(declaredConstructor);
            } else {
                return new s(l10);
            }
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    private static <T> h<T> d(Type type, Class<? super T> cls) {
        if (Collection.class.isAssignableFrom(cls)) {
            if (SortedSet.class.isAssignableFrom(cls)) {
                return new a();
            }
            if (Set.class.isAssignableFrom(cls)) {
                return new b();
            }
            if (Queue.class.isAssignableFrom(cls)) {
                return new C0456c();
            }
            return new d();
        } else if (!Map.class.isAssignableFrom(cls)) {
            return null;
        } else {
            if (ConcurrentNavigableMap.class.isAssignableFrom(cls)) {
                return new e();
            }
            if (ConcurrentMap.class.isAssignableFrom(cls)) {
                return new f();
            }
            if (SortedMap.class.isAssignableFrom(cls)) {
                return new g();
            }
            if (!(type instanceof ParameterizedType) || String.class.isAssignableFrom(dd.a.b(((ParameterizedType) type).getActualTypeArguments()[0]).c())) {
                return new i();
            }
            return new h();
        }
    }

    private static <T> h<T> e(Type type, Class<? super T> cls) {
        if (EnumSet.class.isAssignableFrom(cls)) {
            return new p(type);
        }
        if (cls == EnumMap.class) {
            return new q(type);
        }
        return null;
    }

    private <T> h<T> f(Class<? super T> cls) {
        if (this.f29067b) {
            return new j(cls);
        }
        return new l("Unable to create instance of " + cls + "; usage of JDK Unsafe is disabled. Registering an InstanceCreator or a TypeAdapter for this type, adding a no-args constructor, or enabling usage of JDK Unsafe may fix this problem.");
    }

    public <T> h<T> b(dd.a<T> aVar) {
        Type d10 = aVar.d();
        Class<? super T> c10 = aVar.c();
        com.nimbusds.jose.shaded.gson.f fVar = this.f29066a.get(d10);
        if (fVar != null) {
            return new k(fVar, d10);
        }
        com.nimbusds.jose.shaded.gson.f fVar2 = this.f29066a.get(c10);
        if (fVar2 != null) {
            return new m(fVar2, d10);
        }
        h<T> e10 = e(d10, c10);
        if (e10 != null) {
            return e10;
        }
        r.a b10 = k.b(this.f29068c, c10);
        h<T> c11 = c(c10, b10);
        if (c11 != null) {
            return c11;
        }
        h<T> d11 = d(d10, c10);
        if (d11 != null) {
            return d11;
        }
        String a10 = a(c10);
        if (a10 != null) {
            return new n(a10);
        }
        if (b10 == r.a.ALLOW) {
            return f(c10);
        }
        return new o("Unable to create instance of " + c10 + "; ReflectionAccessFilter does not permit using reflection or Unsafe. Register an InstanceCreator or a TypeAdapter for this type or adjust the access filter to allow using reflection.");
    }

    public String toString() {
        return this.f29066a.toString();
    }
}
