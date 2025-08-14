package com.fasterxml.jackson.databind.type;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.util.ClassUtil;
import com.fasterxml.jackson.databind.util.k;
import java.io.Serializable;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicReference;

public final class TypeFactory implements Serializable {

    /* renamed from: e  reason: collision with root package name */
    private static final JavaType[] f10484e = new JavaType[0];

    /* renamed from: f  reason: collision with root package name */
    protected static final TypeFactory f10485f = new TypeFactory();

    /* renamed from: g  reason: collision with root package name */
    protected static final c f10486g = c.h();

    /* renamed from: h  reason: collision with root package name */
    private static final Class<?> f10487h;

    /* renamed from: i  reason: collision with root package name */
    private static final Class<?> f10488i;

    /* renamed from: j  reason: collision with root package name */
    private static final Class<?> f10489j;

    /* renamed from: k  reason: collision with root package name */
    private static final Class<?> f10490k;

    /* renamed from: l  reason: collision with root package name */
    private static final Class<?> f10491l;

    /* renamed from: m  reason: collision with root package name */
    private static final Class<?> f10492m;

    /* renamed from: n  reason: collision with root package name */
    private static final Class<?> f10493n;

    /* renamed from: o  reason: collision with root package name */
    private static final Class<?> f10494o;

    /* renamed from: p  reason: collision with root package name */
    protected static final SimpleType f10495p;

    /* renamed from: q  reason: collision with root package name */
    protected static final SimpleType f10496q;

    /* renamed from: r  reason: collision with root package name */
    protected static final SimpleType f10497r;

    /* renamed from: s  reason: collision with root package name */
    protected static final SimpleType f10498s;
    private static final long serialVersionUID = 1;

    /* renamed from: t  reason: collision with root package name */
    protected static final SimpleType f10499t;

    /* renamed from: u  reason: collision with root package name */
    protected static final SimpleType f10500u;

    /* renamed from: v  reason: collision with root package name */
    protected static final SimpleType f10501v;

    /* renamed from: w  reason: collision with root package name */
    protected static final SimpleType f10502w;

    /* renamed from: a  reason: collision with root package name */
    protected final k<Object, JavaType> f10503a;

    /* renamed from: b  reason: collision with root package name */
    protected final d[] f10504b;

    /* renamed from: c  reason: collision with root package name */
    protected final TypeParser f10505c;

    /* renamed from: d  reason: collision with root package name */
    protected final ClassLoader f10506d;

    static {
        Class<String> cls = String.class;
        f10487h = cls;
        Class<Object> cls2 = Object.class;
        f10488i = cls2;
        Class<Comparable> cls3 = Comparable.class;
        f10489j = cls3;
        Class<Class> cls4 = Class.class;
        f10490k = cls4;
        Class<Enum> cls5 = Enum.class;
        f10491l = cls5;
        Class<?> cls6 = Boolean.TYPE;
        f10492m = cls6;
        Class<?> cls7 = Integer.TYPE;
        f10493n = cls7;
        Class<?> cls8 = Long.TYPE;
        f10494o = cls8;
        f10495p = new SimpleType(cls6);
        f10496q = new SimpleType(cls7);
        f10497r = new SimpleType(cls8);
        f10498s = new SimpleType(cls);
        f10499t = new SimpleType(cls2);
        f10500u = new SimpleType(cls3);
        f10501v = new SimpleType(cls5);
        f10502w = new SimpleType(cls4);
    }

    private TypeFactory() {
        this((k<Object, JavaType>) null);
    }

    private c _bindingsForSubtype(JavaType javaType, int i10, Class<?> cls) {
        PlaceholderForType[] placeholderForTypeArr = new PlaceholderForType[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            placeholderForTypeArr[i11] = new PlaceholderForType(i11);
        }
        JavaType i12 = _fromClass((b) null, cls, c.e(cls, placeholderForTypeArr)).i(javaType.p());
        if (i12 != null) {
            String _resolveTypePlaceholders = _resolveTypePlaceholders(javaType, i12);
            if (_resolveTypePlaceholders == null) {
                JavaType[] javaTypeArr = new JavaType[i10];
                for (int i13 = 0; i13 < i10; i13++) {
                    JavaType W = placeholderForTypeArr[i13].W();
                    if (W == null) {
                        W = q();
                    }
                    javaTypeArr[i13] = W;
                }
                return c.e(cls, javaTypeArr);
            }
            throw new IllegalArgumentException("Failed to specialize base type " + javaType.c() + " as " + cls.getName() + ", problem: " + _resolveTypePlaceholders);
        }
        throw new IllegalArgumentException(String.format("Internal error: unable to locate supertype (%s) from resolved subtype %s", new Object[]{javaType.p().getName(), cls.getName()}));
    }

    private JavaType _collectionType(Class<?> cls, c cVar, JavaType javaType, JavaType[] javaTypeArr) {
        JavaType javaType2;
        List<JavaType> k10 = cVar.k();
        if (k10.isEmpty()) {
            javaType2 = _unknownType();
        } else if (k10.size() == 1) {
            javaType2 = k10.get(0);
        } else {
            throw new IllegalArgumentException("Strange Collection type " + cls.getName() + ": cannot determine type parameters");
        }
        return CollectionType.c0(cls, cVar, javaType, javaTypeArr, javaType2);
    }

    private JavaType _mapType(Class<?> cls, c cVar, JavaType javaType, JavaType[] javaTypeArr) {
        JavaType javaType2;
        JavaType javaType3;
        JavaType _unknownType;
        if (cls == Properties.class) {
            _unknownType = f10498s;
        } else {
            List<JavaType> k10 = cVar.k();
            int size = k10.size();
            if (size == 0) {
                _unknownType = _unknownType();
            } else if (size == 2) {
                javaType2 = k10.get(1);
                javaType3 = k10.get(0);
                return MapType.e0(cls, cVar, javaType, javaTypeArr, javaType3, javaType2);
            } else {
                throw new IllegalArgumentException("Strange Map type " + cls.getName() + ": cannot determine type parameters");
            }
        }
        javaType3 = _unknownType;
        javaType2 = javaType3;
        return MapType.e0(cls, cVar, javaType, javaTypeArr, javaType3, javaType2);
    }

    private JavaType _referenceType(Class<?> cls, c cVar, JavaType javaType, JavaType[] javaTypeArr) {
        JavaType javaType2;
        List<JavaType> k10 = cVar.k();
        if (k10.isEmpty()) {
            javaType2 = _unknownType();
        } else if (k10.size() == 1) {
            javaType2 = k10.get(0);
        } else {
            throw new IllegalArgumentException("Strange Reference type " + cls.getName() + ": cannot determine type parameters");
        }
        return ReferenceType.b0(cls, cVar, javaType, javaTypeArr, javaType2);
    }

    private String _resolveTypePlaceholders(JavaType javaType, JavaType javaType2) throws IllegalArgumentException {
        Class<Object> cls = Object.class;
        List<JavaType> k10 = javaType.j().k();
        List<JavaType> k11 = javaType2.j().k();
        int size = k10.size();
        int i10 = 0;
        while (i10 < size) {
            JavaType javaType3 = k10.get(i10);
            JavaType javaType4 = k11.get(i10);
            if (_verifyAndResolvePlaceholders(javaType3, javaType4) || javaType3.x(cls) || ((i10 == 0 && javaType.x(Map.class) && javaType4.x(cls)) || (javaType3.F() && javaType3.L(javaType4.p())))) {
                i10++;
            } else {
                return String.format("Type parameter #%d/%d differs; can not specialize %s with %s", new Object[]{Integer.valueOf(i10 + 1), Integer.valueOf(size), javaType3.c(), javaType4.c()});
            }
        }
        return null;
    }

    private boolean _verifyAndResolvePlaceholders(JavaType javaType, JavaType javaType2) {
        if (javaType2 instanceof PlaceholderForType) {
            ((PlaceholderForType) javaType2).X(javaType);
            return true;
        } else if (javaType.p() != javaType2.p()) {
            return false;
        } else {
            List<JavaType> k10 = javaType.j().k();
            List<JavaType> k11 = javaType2.j().k();
            int size = k10.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (!_verifyAndResolvePlaceholders(k10.get(i10), k11.get(i10))) {
                    return false;
                }
            }
            return true;
        }
    }

    public static TypeFactory l() {
        return f10485f;
    }

    public static JavaType q() {
        return l()._unknownType();
    }

    /* access modifiers changed from: protected */
    public JavaType _constructSimple(Class<?> cls, c cVar, JavaType javaType, JavaType[] javaTypeArr) {
        JavaType _findWellKnownSimple;
        if (!cVar.m() || (_findWellKnownSimple = _findWellKnownSimple(cls)) == null) {
            return _newSimpleType(cls, cVar, javaType, javaTypeArr);
        }
        return _findWellKnownSimple;
    }

    /* access modifiers changed from: protected */
    public Class<?> _findPrimitive(String str) {
        if ("int".equals(str)) {
            return Integer.TYPE;
        }
        if ("long".equals(str)) {
            return Long.TYPE;
        }
        if ("float".equals(str)) {
            return Float.TYPE;
        }
        if ("double".equals(str)) {
            return Double.TYPE;
        }
        if ("boolean".equals(str)) {
            return Boolean.TYPE;
        }
        if ("byte".equals(str)) {
            return Byte.TYPE;
        }
        if ("char".equals(str)) {
            return Character.TYPE;
        }
        if ("short".equals(str)) {
            return Short.TYPE;
        }
        if ("void".equals(str)) {
            return Void.TYPE;
        }
        return null;
    }

    /* access modifiers changed from: protected */
    public JavaType _findWellKnownSimple(Class<?> cls) {
        if (cls.isPrimitive()) {
            if (cls == f10492m) {
                return f10495p;
            }
            if (cls == f10493n) {
                return f10496q;
            }
            if (cls == f10494o) {
                return f10497r;
            }
            return null;
        } else if (cls == f10487h) {
            return f10498s;
        } else {
            if (cls == f10488i) {
                return f10499t;
            }
            return null;
        }
    }

    /* access modifiers changed from: protected */
    public JavaType _fromAny(b bVar, Type type, c cVar) {
        JavaType javaType;
        String str;
        if (type instanceof Class) {
            javaType = _fromClass(bVar, (Class) type, f10486g);
        } else if (type instanceof ParameterizedType) {
            javaType = _fromParamType(bVar, (ParameterizedType) type, cVar);
        } else if (type instanceof JavaType) {
            return (JavaType) type;
        } else {
            if (type instanceof GenericArrayType) {
                javaType = _fromArrayType(bVar, (GenericArrayType) type, cVar);
            } else if (type instanceof TypeVariable) {
                javaType = _fromVariable(bVar, (TypeVariable) type, cVar);
            } else if (type instanceof WildcardType) {
                javaType = _fromWildcard(bVar, (WildcardType) type, cVar);
            } else {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Unrecognized Type: ");
                if (type == null) {
                    str = "[null]";
                } else {
                    str = type.toString();
                }
                sb2.append(str);
                throw new IllegalArgumentException(sb2.toString());
            }
        }
        if (this.f10504b != null) {
            javaType.j();
            d[] dVarArr = this.f10504b;
            if (dVarArr.length > 0) {
                d dVar = dVarArr[0];
                throw null;
            }
        }
        return javaType;
    }

    /* access modifiers changed from: protected */
    public JavaType _fromArrayType(b bVar, GenericArrayType genericArrayType, c cVar) {
        return ArrayType.W(_fromAny(bVar, genericArrayType.getGenericComponentType(), cVar), cVar);
    }

    /* access modifiers changed from: protected */
    public JavaType _fromClass(b bVar, Class<?> cls, c cVar) {
        Object obj;
        b bVar2;
        JavaType javaType;
        JavaType[] javaTypeArr;
        JavaType javaType2;
        JavaType _findWellKnownSimple = _findWellKnownSimple(cls);
        if (_findWellKnownSimple != null) {
            return _findWellKnownSimple;
        }
        if (cVar == null || cVar.m()) {
            obj = cls;
        } else {
            obj = cVar.a(cls);
        }
        JavaType b10 = this.f10503a.b(obj);
        if (b10 != null) {
            return b10;
        }
        if (bVar == null) {
            bVar2 = new b(cls);
        } else {
            b c10 = bVar.c(cls);
            if (c10 != null) {
                ResolvedRecursiveType resolvedRecursiveType = new ResolvedRecursiveType(cls, f10486g);
                c10.a(resolvedRecursiveType);
                return resolvedRecursiveType;
            }
            bVar2 = bVar.b(cls);
        }
        if (cls.isArray()) {
            javaType = ArrayType.W(_fromAny(bVar2, cls.getComponentType(), cVar), cVar);
        } else {
            if (cls.isInterface()) {
                javaType2 = null;
                javaTypeArr = _resolveSuperInterfaces(bVar2, cls, cVar);
            } else {
                javaType2 = _resolveSuperClass(bVar2, cls, cVar);
                javaTypeArr = _resolveSuperInterfaces(bVar2, cls, cVar);
            }
            JavaType javaType3 = javaType2;
            JavaType[] javaTypeArr2 = javaTypeArr;
            if (cls == Properties.class) {
                SimpleType simpleType = f10498s;
                b10 = MapType.e0(cls, cVar, javaType3, javaTypeArr2, simpleType, simpleType);
            } else if (javaType3 != null) {
                b10 = javaType3.M(cls, cVar, javaType3, javaTypeArr2);
            }
            if (b10 == null && (b10 = _fromWellKnownClass(bVar2, cls, cVar, javaType3, javaTypeArr2)) == null && (b10 = _fromWellKnownInterface(bVar2, cls, cVar, javaType3, javaTypeArr2)) == null) {
                javaType = _newSimpleType(cls, cVar, javaType3, javaTypeArr2);
            } else {
                javaType = b10;
            }
        }
        bVar2.d(javaType);
        if (!javaType.w()) {
            this.f10503a.d(obj, javaType);
        }
        return javaType;
    }

    /* access modifiers changed from: protected */
    public JavaType _fromParamType(b bVar, ParameterizedType parameterizedType, c cVar) {
        int i10;
        c cVar2;
        Class<?> cls = (Class) parameterizedType.getRawType();
        if (cls == f10491l) {
            return f10501v;
        }
        if (cls == f10489j) {
            return f10500u;
        }
        if (cls == f10490k) {
            return f10502w;
        }
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        if (actualTypeArguments == null) {
            i10 = 0;
        } else {
            i10 = actualTypeArguments.length;
        }
        if (i10 == 0) {
            cVar2 = f10486g;
        } else {
            JavaType[] javaTypeArr = new JavaType[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                javaTypeArr[i11] = _fromAny(bVar, actualTypeArguments[i11], cVar);
            }
            cVar2 = c.e(cls, javaTypeArr);
        }
        return _fromClass(bVar, cls, cVar2);
    }

    /* access modifiers changed from: protected */
    public JavaType _fromVariable(b bVar, TypeVariable<?> typeVariable, c cVar) {
        String name = typeVariable.getName();
        if (cVar != null) {
            JavaType i10 = cVar.i(name);
            if (i10 != null) {
                return i10;
            }
            if (cVar.l(name)) {
                return f10499t;
            }
            return _fromAny(bVar, typeVariable.getBounds()[0], cVar.p(name));
        }
        throw new Error("No Bindings!");
    }

    /* access modifiers changed from: protected */
    public JavaType _fromWellKnownClass(b bVar, Class<?> cls, c cVar, JavaType javaType, JavaType[] javaTypeArr) {
        if (cVar == null) {
            cVar = f10486g;
        }
        if (cls == Map.class) {
            return _mapType(cls, cVar, javaType, javaTypeArr);
        }
        if (cls == Collection.class) {
            return _collectionType(cls, cVar, javaType, javaTypeArr);
        }
        if (cls == AtomicReference.class) {
            return _referenceType(cls, cVar, javaType, javaTypeArr);
        }
        return null;
    }

    /* access modifiers changed from: protected */
    public JavaType _fromWellKnownInterface(b bVar, Class<?> cls, c cVar, JavaType javaType, JavaType[] javaTypeArr) {
        for (JavaType M : javaTypeArr) {
            JavaType M2 = M.M(cls, cVar, javaType, javaTypeArr);
            if (M2 != null) {
                return M2;
            }
        }
        return null;
    }

    /* access modifiers changed from: protected */
    public JavaType _fromWildcard(b bVar, WildcardType wildcardType, c cVar) {
        return _fromAny(bVar, wildcardType.getUpperBounds()[0], cVar);
    }

    /* access modifiers changed from: protected */
    public JavaType _newSimpleType(Class<?> cls, c cVar, JavaType javaType, JavaType[] javaTypeArr) {
        return new SimpleType(cls, cVar, javaType, javaTypeArr);
    }

    /* access modifiers changed from: protected */
    public JavaType _resolveSuperClass(b bVar, Class<?> cls, c cVar) {
        Type B = ClassUtil.B(cls);
        if (B == null) {
            return null;
        }
        return _fromAny(bVar, B, cVar);
    }

    /* access modifiers changed from: protected */
    public JavaType[] _resolveSuperInterfaces(b bVar, Class<?> cls, c cVar) {
        Type[] A = ClassUtil.A(cls);
        if (A == null || A.length == 0) {
            return f10484e;
        }
        int length = A.length;
        JavaType[] javaTypeArr = new JavaType[length];
        for (int i10 = 0; i10 < length; i10++) {
            javaTypeArr[i10] = _fromAny(bVar, A[i10], cVar);
        }
        return javaTypeArr;
    }

    /* access modifiers changed from: protected */
    public JavaType _unknownType() {
        return f10499t;
    }

    /* access modifiers changed from: protected */
    public Class<?> a(String str) throws ClassNotFoundException {
        return Class.forName(str);
    }

    /* access modifiers changed from: protected */
    public Class<?> b(String str, boolean z10, ClassLoader classLoader) throws ClassNotFoundException {
        return Class.forName(str, true, classLoader);
    }

    public CollectionType c(Class<? extends Collection> cls, JavaType javaType) {
        c f10 = c.f(cls, javaType);
        CollectionType collectionType = (CollectionType) _fromClass((b) null, cls, f10);
        if (f10.m() && javaType != null) {
            JavaType k10 = collectionType.i(Collection.class).k();
            if (!k10.equals(javaType)) {
                throw new IllegalArgumentException(String.format("Non-generic Collection class %s did not resolve to something with element type %s but %s ", new Object[]{ClassUtil.Q(cls), javaType, k10}));
            }
        }
        return collectionType;
    }

    public CollectionType d(Class<? extends Collection> cls, Class<?> cls2) {
        return c(cls, _fromClass((b) null, cls2, f10486g));
    }

    public JavaType e(String str) throws IllegalArgumentException {
        return this.f10505c.b(str);
    }

    public JavaType f(JavaType javaType, Class<?> cls) {
        Class<?> p10 = javaType.p();
        if (p10 == cls) {
            return javaType;
        }
        JavaType i10 = javaType.i(cls);
        if (i10 != null) {
            return i10;
        }
        if (!cls.isAssignableFrom(p10)) {
            throw new IllegalArgumentException(String.format("Class %s not a super-type of %s", new Object[]{cls.getName(), javaType}));
        }
        throw new IllegalArgumentException(String.format("Internal error: class %s not included as super-type for %s", new Object[]{cls.getName(), javaType}));
    }

    public MapType g(Class<? extends Map> cls, JavaType javaType, JavaType javaType2) {
        c g10 = c.g(cls, new JavaType[]{javaType, javaType2});
        MapType mapType = (MapType) _fromClass((b) null, cls, g10);
        if (g10.m()) {
            JavaType i10 = mapType.i(Map.class);
            JavaType o10 = i10.o();
            if (o10.equals(javaType)) {
                JavaType k10 = i10.k();
                if (!k10.equals(javaType2)) {
                    throw new IllegalArgumentException(String.format("Non-generic Map class %s did not resolve to something with value type %s but %s ", new Object[]{ClassUtil.Q(cls), javaType2, k10}));
                }
            } else {
                throw new IllegalArgumentException(String.format("Non-generic Map class %s did not resolve to something with key type %s but %s ", new Object[]{ClassUtil.Q(cls), javaType, o10}));
            }
        }
        return mapType;
    }

    public MapType h(Class<? extends Map> cls, Class<?> cls2, Class<?> cls3) {
        JavaType javaType;
        JavaType javaType2;
        if (cls == Properties.class) {
            javaType2 = f10498s;
            javaType = javaType2;
        } else {
            c cVar = f10486g;
            javaType2 = _fromClass((b) null, cls2, cVar);
            javaType = _fromClass((b) null, cls3, cVar);
        }
        return g(cls, javaType2, javaType);
    }

    public JavaType i(JavaType javaType, Class<?> cls) {
        JavaType javaType2;
        Class<?> p10 = javaType.p();
        if (p10 == cls) {
            return javaType;
        }
        if (p10 == Object.class) {
            javaType2 = _fromClass((b) null, cls, f10486g);
        } else if (!p10.isAssignableFrom(cls)) {
            throw new IllegalArgumentException(String.format("Class %s not subtype of %s", new Object[]{cls.getName(), javaType}));
        } else if (javaType.j().m()) {
            javaType2 = _fromClass((b) null, cls, f10486g);
        } else {
            if (javaType.C()) {
                if (javaType.H()) {
                    if (cls == HashMap.class || cls == LinkedHashMap.class || cls == EnumMap.class || cls == TreeMap.class) {
                        javaType2 = _fromClass((b) null, cls, c.c(cls, javaType.o(), javaType.k()));
                    }
                } else if (javaType.A()) {
                    if (cls == ArrayList.class || cls == LinkedList.class || cls == HashSet.class || cls == TreeSet.class) {
                        javaType2 = _fromClass((b) null, cls, c.b(cls, javaType.k()));
                    } else if (p10 == EnumSet.class) {
                        return javaType;
                    }
                }
            }
            int length = cls.getTypeParameters().length;
            if (length == 0) {
                javaType2 = _fromClass((b) null, cls, f10486g);
            } else {
                javaType2 = _fromClass((b) null, cls, _bindingsForSubtype(javaType, length, cls));
            }
        }
        return javaType2.R(javaType);
    }

    public JavaType j(Type type) {
        return _fromAny((b) null, type, f10486g);
    }

    public JavaType k(Type type, c cVar) {
        return _fromAny((b) null, type, cVar);
    }

    public Class<?> m(String str) throws ClassNotFoundException {
        Class<?> _findPrimitive;
        if (str.indexOf(46) < 0 && (_findPrimitive = _findPrimitive(str)) != null) {
            return _findPrimitive;
        }
        Throwable th2 = null;
        ClassLoader o10 = o();
        if (o10 == null) {
            o10 = Thread.currentThread().getContextClassLoader();
        }
        if (o10 != null) {
            try {
                return b(str, true, o10);
            } catch (Exception e10) {
                th2 = ClassUtil.E(e10);
            }
        }
        try {
            return a(str);
        } catch (Exception e11) {
            if (th2 == null) {
                th2 = ClassUtil.E(e11);
            }
            ClassUtil.c0(th2);
            throw new ClassNotFoundException(th2.getMessage(), th2);
        }
    }

    public JavaType[] n(JavaType javaType, Class<?> cls) {
        JavaType i10 = javaType.i(cls);
        if (i10 == null) {
            return f10484e;
        }
        return i10.j().o();
    }

    public ClassLoader o() {
        return this.f10506d;
    }

    @Deprecated
    public JavaType p(Class<?> cls) {
        return _constructSimple(cls, f10486g, (JavaType) null, (JavaType[]) null);
    }

    protected TypeFactory(k<Object, JavaType> kVar) {
        this.f10503a = kVar == null ? new k<>(16, 200) : kVar;
        this.f10505c = new TypeParser(this);
        this.f10504b = null;
        this.f10506d = null;
    }
}
