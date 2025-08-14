package com.fasterxml.jackson.databind.util;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.f;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import java.io.Closeable;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import okhttp3.HttpUrl;
import r6.j;

public final class ClassUtil {

    /* renamed from: a  reason: collision with root package name */
    private static final Class<?> f10545a = Object.class;

    /* renamed from: b  reason: collision with root package name */
    private static final Annotation[] f10546b = new Annotation[0];

    /* renamed from: c  reason: collision with root package name */
    private static final a[] f10547c = new a[0];

    /* renamed from: d  reason: collision with root package name */
    private static final Iterator<?> f10548d = Collections.emptyIterator();

    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final Constructor<?> f10549a;

        /* renamed from: b  reason: collision with root package name */
        private Annotation[][] f10550b;

        /* renamed from: c  reason: collision with root package name */
        private int f10551c = -1;

        public a(Constructor<?> constructor) {
            this.f10549a = constructor;
        }

        public Constructor<?> a() {
            return this.f10549a;
        }

        public Class<?> b() {
            return this.f10549a.getDeclaringClass();
        }

        public int c() {
            int i10 = this.f10551c;
            if (i10 >= 0) {
                return i10;
            }
            int length = this.f10549a.getParameterTypes().length;
            this.f10551c = length;
            return length;
        }

        public Annotation[][] d() {
            Annotation[][] annotationArr = this.f10550b;
            if (annotationArr != null) {
                return annotationArr;
            }
            Annotation[][] parameterAnnotations = this.f10549a.getParameterAnnotations();
            this.f10550b = parameterAnnotations;
            return parameterAnnotations;
        }
    }

    private static class b {

        /* renamed from: c  reason: collision with root package name */
        static final b f10552c = new b();

        /* renamed from: a  reason: collision with root package name */
        private final Field f10553a = d(EnumSet.class, "elementType", Class.class);

        /* renamed from: b  reason: collision with root package name */
        private final Field f10554b = d(EnumMap.class, "elementType", Class.class);

        private b() {
        }

        private Object c(Object obj, Field field) {
            try {
                return field.get(obj);
            } catch (Exception e10) {
                throw new IllegalArgumentException(e10);
            }
        }

        private static Field d(Class<?> cls, String str, Class<?> cls2) {
            Field field;
            Field[] x10 = ClassUtil.x(cls);
            int length = x10.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    field = null;
                    break;
                }
                field = x10[i10];
                if (str.equals(field.getName()) && field.getType() == cls2) {
                    break;
                }
                i10++;
            }
            if (field == null) {
                for (Field field2 : x10) {
                    if (field2.getType() == cls2) {
                        if (field != null) {
                            return null;
                        }
                        field = field2;
                    }
                }
            }
            if (field != null) {
                try {
                    field.setAccessible(true);
                } catch (Throwable unused) {
                }
            }
            return field;
        }

        public Class<? extends Enum<?>> a(EnumMap<?, ?> enumMap) {
            Field field = this.f10554b;
            if (field != null) {
                return (Class) c(enumMap, field);
            }
            throw new IllegalStateException("Cannot figure out type for EnumMap (odd JDK platform?)");
        }

        public Class<? extends Enum<?>> b(EnumSet<?> enumSet) {
            Field field = this.f10553a;
            if (field != null) {
                return (Class) c(enumSet, field);
            }
            throw new IllegalStateException("Cannot figure out type for EnumSet (odd JDK platform?)");
        }
    }

    public static Type[] A(Class<?> cls) {
        return cls.getGenericInterfaces();
    }

    public static Type B(Class<?> cls) {
        return cls.getGenericSuperclass();
    }

    public static Class<?> C(Class<?> cls) {
        try {
            if (!G(cls) && !Modifier.isStatic(cls.getModifiers())) {
                return z(cls);
            }
        } catch (SecurityException unused) {
        }
        return null;
    }

    public static String D(Class<?> cls) {
        Package packageR = cls.getPackage();
        if (packageR == null) {
            return null;
        }
        return packageR.getName();
    }

    public static Throwable E(Throwable th2) {
        while (th2.getCause() != null) {
            th2 = th2.getCause();
        }
        return th2;
    }

    public static boolean F(Object obj, Class<?> cls) {
        return obj != null && obj.getClass() == cls;
    }

    public static boolean G(Class<?> cls) {
        return !N(cls) && cls.getEnclosingMethod() != null;
    }

    public static boolean H(Class<?> cls) {
        return cls == Void.class || cls == Void.TYPE || cls == j.class;
    }

    public static boolean I(Class<?> cls) {
        return (cls.getModifiers() & 1536) == 0;
    }

    public static boolean J(Class<?> cls) {
        return cls.getAnnotation(r6.a.class) != null;
    }

    public static boolean K(Object obj) {
        return obj == null || J(obj.getClass());
    }

    public static String L(Class<?> cls, boolean z10) {
        try {
            if (G(cls)) {
                return "local/anonymous";
            }
            if (z10 || Modifier.isStatic(cls.getModifiers()) || z(cls) == null) {
                return null;
            }
            return "non-static member class";
        } catch (NullPointerException | SecurityException unused) {
            return null;
        }
    }

    public static boolean M(Class<?> cls) {
        if (Modifier.isStatic(cls.getModifiers()) || z(cls) == null) {
            return false;
        }
        return true;
    }

    public static boolean N(Class<?> cls) {
        return cls == f10545a || cls.isPrimitive();
    }

    public static boolean O(Class<?> cls) {
        String name = cls.getName();
        if (name.startsWith("net.sf.cglib.proxy.") || name.startsWith("org.hibernate.proxy.")) {
            return true;
        }
        return false;
    }

    public static String P(n nVar) {
        return nVar == null ? "[null]" : a(nVar.getName());
    }

    public static String Q(Class<?> cls) {
        String str;
        if (cls == null) {
            return "[null]";
        }
        int i10 = 0;
        while (cls.isArray()) {
            i10++;
            cls = cls.getComponentType();
        }
        if (cls.isPrimitive()) {
            str = cls.getSimpleName();
        } else {
            str = cls.getName();
        }
        if (i10 > 0) {
            StringBuilder sb2 = new StringBuilder(str);
            do {
                sb2.append(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
                i10--;
            } while (i10 > 0);
            str = sb2.toString();
        }
        return a(str);
    }

    public static <T> T R(T t10, T t11) {
        return t10 == null ? t11 : t10;
    }

    public static String S(String str) {
        return str == null ? "" : str;
    }

    public static String T(Object obj) {
        if (obj == null) {
            return null;
        }
        return obj.toString();
    }

    public static Class<?> U(Class<?> cls) {
        if (cls.isPrimitive()) {
            return cls;
        }
        if (cls == Integer.class) {
            return Integer.TYPE;
        }
        if (cls == Long.class) {
            return Long.TYPE;
        }
        if (cls == Boolean.class) {
            return Boolean.TYPE;
        }
        if (cls == Double.class) {
            return Double.TYPE;
        }
        if (cls == Float.class) {
            return Float.TYPE;
        }
        if (cls == Byte.class) {
            return Byte.TYPE;
        }
        if (cls == Short.class) {
            return Short.TYPE;
        }
        if (cls == Character.class) {
            return Character.TYPE;
        }
        return null;
    }

    public static String V(Object obj, String str) {
        if (obj == null) {
            return str;
        }
        return String.format("\"%s\"", new Object[]{obj});
    }

    public static Class<?> W(JavaType javaType) {
        if (javaType == null) {
            return null;
        }
        return javaType.p();
    }

    public static void X(Throwable th2) {
        Y(th2, th2.getMessage());
    }

    public static void Y(Throwable th2, String str) {
        c0(th2);
        a0(th2);
        throw new IllegalArgumentException(str, th2);
    }

    public static <T> T Z(DeserializationContext deserializationContext, IOException iOException) throws JsonMappingException {
        if (iOException instanceof JsonMappingException) {
            throw ((JsonMappingException) iOException);
        }
        JsonMappingException i10 = JsonMappingException.i(deserializationContext, iOException.getMessage());
        i10.initCause(iOException);
        throw i10;
    }

    private static void _addRawSuperTypes(Class<?> cls, Class<?> cls2, Collection<Class<?>> collection, boolean z10) {
        if (cls != cls2 && cls != null && cls != Object.class) {
            if (z10) {
                if (!collection.contains(cls)) {
                    collection.add(cls);
                } else {
                    return;
                }
            }
            for (Class _addRawSuperTypes : _interfaces(cls)) {
                _addRawSuperTypes(_addRawSuperTypes, cls2, collection, true);
            }
            _addRawSuperTypes(cls.getSuperclass(), cls2, collection, true);
        }
    }

    private static void _addSuperTypes(JavaType javaType, Class<?> cls, Collection<JavaType> collection, boolean z10) {
        Class<?> p10;
        if (javaType != null && (p10 = javaType.p()) != cls && p10 != Object.class) {
            if (z10) {
                if (!collection.contains(javaType)) {
                    collection.add(javaType);
                } else {
                    return;
                }
            }
            for (JavaType _addSuperTypes : javaType.n()) {
                _addSuperTypes(_addSuperTypes, cls, collection, true);
            }
            _addSuperTypes(javaType.r(), cls, collection, true);
        }
    }

    private static Class<?>[] _interfaces(Class<?> cls) {
        return cls.getInterfaces();
    }

    public static String a(String str) {
        if (str == null) {
            return "[null]";
        }
        StringBuilder sb2 = new StringBuilder(str.length() + 2);
        sb2.append('`');
        sb2.append(str);
        sb2.append('`');
        return sb2.toString();
    }

    public static Throwable a0(Throwable th2) {
        if (!(th2 instanceof Error)) {
            return th2;
        }
        throw ((Error) th2);
    }

    public static String b(Class<?> cls) {
        if (cls.isAnnotation()) {
            return "annotation";
        }
        if (cls.isArray()) {
            return "array";
        }
        if (cls.isEnum()) {
            return "enum";
        }
        if (cls.isPrimitive()) {
            return "primitive";
        }
        return null;
    }

    public static Throwable b0(Throwable th2) throws IOException {
        if (!(th2 instanceof IOException)) {
            return th2;
        }
        throw ((IOException) th2);
    }

    public static void c(Member member, boolean z10) {
        AccessibleObject accessibleObject = (AccessibleObject) member;
        if (!z10) {
            try {
                if (Modifier.isPublic(member.getModifiers()) && Modifier.isPublic(member.getDeclaringClass().getModifiers())) {
                    return;
                }
            } catch (SecurityException e10) {
                if (!accessibleObject.isAccessible()) {
                    Class<?> declaringClass = member.getDeclaringClass();
                    throw new IllegalArgumentException("Cannot access " + member + " (from class " + declaringClass.getName() + "; failed to set access: " + e10.getMessage());
                }
                return;
            }
        }
        accessibleObject.setAccessible(true);
    }

    public static Throwable c0(Throwable th2) {
        if (!(th2 instanceof RuntimeException)) {
            return th2;
        }
        throw ((RuntimeException) th2);
    }

    public static String d(Object obj) {
        return obj == null ? "[null]" : Q(obj.getClass());
    }

    public static Throwable d0(Throwable th2) throws IOException {
        return b0(E(th2));
    }

    public static Class<?> e(Object obj) {
        if (obj == null) {
            return null;
        }
        return obj.getClass();
    }

    public static void e0(Throwable th2) {
        X(E(th2));
    }

    public static void f(JsonGenerator jsonGenerator, Closeable closeable, Exception exc) throws IOException {
        if (jsonGenerator != null) {
            jsonGenerator.m(JsonGenerator.b.AUTO_CLOSE_JSON_CONTENT);
            try {
                jsonGenerator.close();
            } catch (Exception e10) {
                exc.addSuppressed(e10);
            }
        }
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception e11) {
                exc.addSuppressed(e11);
            }
        }
        b0(exc);
        c0(exc);
        throw new RuntimeException(exc);
    }

    public static void f0(Throwable th2, String str) {
        Y(E(th2), str);
    }

    public static void g(JsonGenerator jsonGenerator, Exception exc) throws IOException {
        jsonGenerator.m(JsonGenerator.b.AUTO_CLOSE_JSON_CONTENT);
        try {
            jsonGenerator.close();
        } catch (Exception e10) {
            exc.addSuppressed(e10);
        }
        b0(exc);
        c0(exc);
        throw new RuntimeException(exc);
    }

    public static void g0(Class<?> cls, Object obj, String str) {
        if (obj.getClass() != cls) {
            throw new IllegalStateException(String.format("Sub-class %s (of class %s) must override method '%s'", new Object[]{obj.getClass().getName(), cls.getName(), str}));
        }
    }

    public static <T> T h(Class<T> cls, boolean z10) throws IllegalArgumentException {
        Constructor<T> m10 = m(cls, z10);
        if (m10 != null) {
            try {
                return m10.newInstance(new Object[0]);
            } catch (Exception e10) {
                f0(e10, "Failed to instantiate class " + cls.getName() + ", problem: " + e10.getMessage());
                return null;
            }
        } else {
            throw new IllegalArgumentException("Class " + cls.getName() + " has no default (no arg) constructor");
        }
    }

    public static Class<?> h0(Class<?> cls) {
        if (cls == Integer.TYPE) {
            return Integer.class;
        }
        if (cls == Long.TYPE) {
            return Long.class;
        }
        if (cls == Boolean.TYPE) {
            return Boolean.class;
        }
        if (cls == Double.TYPE) {
            return Double.class;
        }
        if (cls == Float.TYPE) {
            return Float.class;
        }
        if (cls == Byte.TYPE) {
            return Byte.class;
        }
        if (cls == Short.TYPE) {
            return Short.class;
        }
        if (cls == Character.TYPE) {
            return Character.class;
        }
        throw new IllegalArgumentException("Class " + cls.getName() + " is not a primitive type");
    }

    public static Object i(Class<?> cls) {
        if (cls == Integer.TYPE) {
            return 0;
        }
        if (cls == Long.TYPE) {
            return 0L;
        }
        if (cls == Boolean.TYPE) {
            return Boolean.FALSE;
        }
        if (cls == Double.TYPE) {
            return Double.valueOf(0.0d);
        }
        if (cls == Float.TYPE) {
            return Float.valueOf(0.0f);
        }
        if (cls == Byte.TYPE) {
            return (byte) 0;
        }
        if (cls == Short.TYPE) {
            return (short) 0;
        }
        if (cls == Character.TYPE) {
            return 0;
        }
        throw new IllegalArgumentException("Class " + cls.getName() + " is not a primitive type");
    }

    public static <T> Iterator<T> j() {
        return f10548d;
    }

    public static String k(Throwable th2) {
        if (th2 instanceof f) {
            return ((f) th2).c();
        }
        return th2.getMessage();
    }

    public static Annotation[] l(Class<?> cls) {
        if (N(cls)) {
            return f10546b;
        }
        return cls.getDeclaredAnnotations();
    }

    public static <T> Constructor<T> m(Class<T> cls, boolean z10) throws IllegalArgumentException {
        try {
            Constructor<T> declaredConstructor = cls.getDeclaredConstructor(new Class[0]);
            if (z10) {
                c(declaredConstructor, z10);
            } else if (!Modifier.isPublic(declaredConstructor.getModifiers())) {
                throw new IllegalArgumentException("Default constructor for " + cls.getName() + " is not accessible (non-public?): not allowed to try modify access via Reflection: cannot instantiate type");
            }
            return declaredConstructor;
        } catch (NoSuchMethodException unused) {
            return null;
        } catch (Exception e10) {
            f0(e10, "Failed to find default constructor of class " + cls.getName() + ", problem: " + e10.getMessage());
            return null;
        }
    }

    public static Class<? extends Enum<?>> n(Class<?> cls) {
        if (cls.getSuperclass() != Enum.class) {
            return cls.getSuperclass();
        }
        return cls;
    }

    public static Class<? extends Enum<?>> o(Enum<?> enumR) {
        Class<?> cls = enumR.getClass();
        if (cls.getSuperclass() != Enum.class) {
            return cls.getSuperclass();
        }
        return cls;
    }

    public static Class<? extends Enum<?>> p(EnumMap<?, ?> enumMap) {
        if (!enumMap.isEmpty()) {
            return o((Enum) enumMap.keySet().iterator().next());
        }
        return b.f10552c.a(enumMap);
    }

    public static Class<? extends Enum<?>> q(EnumSet<?> enumSet) {
        if (!enumSet.isEmpty()) {
            return o((Enum) enumSet.iterator().next());
        }
        return b.f10552c.b(enumSet);
    }

    public static <T extends Annotation> Enum<?> r(Class<Enum<?>> cls, Class<T> cls2) {
        for (Field field : x(cls)) {
            if (field.isEnumConstant() && field.getAnnotation(cls2) != null) {
                String name = field.getName();
                for (Enum<?> enumR : (Enum[]) cls.getEnumConstants()) {
                    if (name.equals(enumR.name())) {
                        return enumR;
                    }
                }
                continue;
            }
        }
        return null;
    }

    public static List<Class<?>> s(Class<?> cls, Class<?> cls2, boolean z10) {
        if (cls == null || cls == cls2 || cls == Object.class) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList(8);
        _addRawSuperTypes(cls, cls2, arrayList, z10);
        return arrayList;
    }

    /* JADX WARNING: Incorrect type for immutable var: ssa=java.lang.Class<?>, code=java.lang.Class, for r1v0, types: [java.lang.Class<?>, java.lang.Object] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.util.List<java.lang.Class<?>> t(java.lang.Class r1, java.lang.Class<?> r2, boolean r3) {
        /*
            java.util.LinkedList r0 = new java.util.LinkedList
            r0.<init>()
            if (r1 == 0) goto L_0x001b
            if (r1 == r2) goto L_0x001b
            if (r3 == 0) goto L_0x000e
            r0.add(r1)
        L_0x000e:
            java.lang.Class r1 = r1.getSuperclass()
            if (r1 == 0) goto L_0x001b
            if (r1 != r2) goto L_0x0017
            goto L_0x001b
        L_0x0017:
            r0.add(r1)
            goto L_0x000e
        L_0x001b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.util.ClassUtil.t(java.lang.Class, java.lang.Class, boolean):java.util.List");
    }

    public static List<JavaType> u(JavaType javaType, Class<?> cls, boolean z10) {
        if (javaType == null || javaType.x(cls) || javaType.x(Object.class)) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList(8);
        _addSuperTypes(javaType, cls, arrayList, z10);
        return arrayList;
    }

    public static Method[] v(Class<?> cls) {
        try {
            return y(cls);
        } catch (NoClassDefFoundError e10) {
            ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
            if (contextClassLoader != null) {
                try {
                    return contextClassLoader.loadClass(cls.getName()).getDeclaredMethods();
                } catch (ClassNotFoundException e11) {
                    e10.addSuppressed(e11);
                    throw e10;
                }
            } else {
                throw e10;
            }
        }
    }

    public static a[] w(Class<?> cls) {
        if (cls.isInterface() || N(cls)) {
            return f10547c;
        }
        Constructor[] declaredConstructors = cls.getDeclaredConstructors();
        int length = declaredConstructors.length;
        a[] aVarArr = new a[length];
        for (int i10 = 0; i10 < length; i10++) {
            aVarArr[i10] = new a(declaredConstructors[i10]);
        }
        return aVarArr;
    }

    public static Field[] x(Class<?> cls) {
        return cls.getDeclaredFields();
    }

    public static Method[] y(Class<?> cls) {
        return cls.getDeclaredMethods();
    }

    public static Class<?> z(Class<?> cls) {
        if (N(cls)) {
            return null;
        }
        return cls.getEnclosingClass();
    }
}
