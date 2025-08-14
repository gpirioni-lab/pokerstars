package kotlin.jvm.internal;

import cl.b;
import cl.c;
import cl.e;
import cl.f;
import cl.h;
import cl.j;
import cl.k;
import cl.l;
import cl.m;
import cl.n;
import cl.o;
import cl.p;
import cl.q;
import cl.r;
import cl.s;
import cl.t;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.reflect.d;
import org.jetbrains.annotations.NotNull;
import sk.g;
import sk.y;

public final class i implements d<Object>, h {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final a f39135b = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static final Map<Class<? extends g<?>>, Integer> f39136c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private static final HashMap<String, String> f39137d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private static final HashMap<String, String> f39138e;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public static final HashMap<String, String> f39139f;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public static final Map<String, String> f39140g;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Class<?> f39141a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String a(@NotNull Class<?> cls) {
            String str;
            String str2 = null;
            if (cls.isAnonymousClass() || cls.isLocalClass()) {
                return null;
            }
            if (cls.isArray()) {
                Class<?> componentType = cls.getComponentType();
                if (componentType.isPrimitive() && (str = (String) i.f39139f.get(componentType.getName())) != null) {
                    str2 = str + "Array";
                }
                if (str2 == null) {
                    return "kotlin.Array";
                }
                return str2;
            }
            String str3 = (String) i.f39139f.get(cls.getName());
            if (str3 == null) {
                return cls.getCanonicalName();
            }
            return str3;
        }

        public final String b(@NotNull Class<?> cls) {
            String str;
            String str2 = null;
            if (!cls.isAnonymousClass()) {
                if (cls.isLocalClass()) {
                    String simpleName = cls.getSimpleName();
                    Method enclosingMethod = cls.getEnclosingMethod();
                    if (enclosingMethod != null) {
                        String a12 = s.a1(simpleName, enclosingMethod.getName() + '$', (String) null, 2, (Object) null);
                        if (a12 != null) {
                            return a12;
                        }
                    }
                    Constructor<?> enclosingConstructor = cls.getEnclosingConstructor();
                    if (enclosingConstructor == null) {
                        return s.Z0(simpleName, '$', (String) null, 2, (Object) null);
                    }
                    return s.a1(simpleName, enclosingConstructor.getName() + '$', (String) null, 2, (Object) null);
                } else if (cls.isArray()) {
                    Class<?> componentType = cls.getComponentType();
                    if (componentType.isPrimitive() && (str = (String) i.f39140g.get(componentType.getName())) != null) {
                        str2 = str + "Array";
                    }
                    if (str2 == null) {
                        return "Array";
                    }
                } else {
                    String str3 = (String) i.f39140g.get(cls.getName());
                    if (str3 == null) {
                        return cls.getSimpleName();
                    }
                    return str3;
                }
            }
            return str2;
        }
    }

    static {
        int i10 = 0;
        List m10 = r.m(Function0.class, Function1.class, Function2.class, n.class, o.class, p.class, q.class, r.class, s.class, t.class, cl.a.class, b.class, c.class, cl.d.class, e.class, f.class, cl.g.class, h.class, cl.i.class, j.class, k.class, l.class, m.class);
        ArrayList arrayList = new ArrayList(s.u(m10, 10));
        for (Object next : m10) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                r.t();
            }
            arrayList.add(y.a((Class) next, Integer.valueOf(i10)));
            i10 = i11;
        }
        f39136c = n0.t(arrayList);
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("boolean", "kotlin.Boolean");
        hashMap.put("char", "kotlin.Char");
        hashMap.put("byte", "kotlin.Byte");
        hashMap.put("short", "kotlin.Short");
        hashMap.put("int", "kotlin.Int");
        hashMap.put("float", "kotlin.Float");
        hashMap.put("long", "kotlin.Long");
        hashMap.put("double", "kotlin.Double");
        f39137d = hashMap;
        HashMap<String, String> hashMap2 = new HashMap<>();
        hashMap2.put("java.lang.Boolean", "kotlin.Boolean");
        hashMap2.put("java.lang.Character", "kotlin.Char");
        hashMap2.put("java.lang.Byte", "kotlin.Byte");
        hashMap2.put("java.lang.Short", "kotlin.Short");
        hashMap2.put("java.lang.Integer", "kotlin.Int");
        hashMap2.put("java.lang.Float", "kotlin.Float");
        hashMap2.put("java.lang.Long", "kotlin.Long");
        hashMap2.put("java.lang.Double", "kotlin.Double");
        f39138e = hashMap2;
        HashMap<String, String> hashMap3 = new HashMap<>();
        hashMap3.put("java.lang.Object", "kotlin.Any");
        hashMap3.put("java.lang.String", "kotlin.String");
        hashMap3.put("java.lang.CharSequence", "kotlin.CharSequence");
        hashMap3.put("java.lang.Throwable", "kotlin.Throwable");
        hashMap3.put("java.lang.Cloneable", "kotlin.Cloneable");
        hashMap3.put("java.lang.Number", "kotlin.Number");
        hashMap3.put("java.lang.Comparable", "kotlin.Comparable");
        hashMap3.put("java.lang.Enum", "kotlin.Enum");
        hashMap3.put("java.lang.annotation.Annotation", "kotlin.Annotation");
        hashMap3.put("java.lang.Iterable", "kotlin.collections.Iterable");
        hashMap3.put("java.util.Iterator", "kotlin.collections.Iterator");
        hashMap3.put("java.util.Collection", "kotlin.collections.Collection");
        hashMap3.put("java.util.List", "kotlin.collections.List");
        hashMap3.put("java.util.Set", "kotlin.collections.Set");
        hashMap3.put("java.util.ListIterator", "kotlin.collections.ListIterator");
        hashMap3.put("java.util.Map", "kotlin.collections.Map");
        hashMap3.put("java.util.Map$Entry", "kotlin.collections.Map.Entry");
        hashMap3.put("kotlin.jvm.internal.StringCompanionObject", "kotlin.String.Companion");
        hashMap3.put("kotlin.jvm.internal.EnumCompanionObject", "kotlin.Enum.Companion");
        hashMap3.putAll(hashMap);
        hashMap3.putAll(hashMap2);
        for (String str : hashMap.values()) {
            Pair a10 = y.a("kotlin.jvm.internal." + s.d1(str, '.', (String) null, 2, (Object) null) + "CompanionObject", str + ".Companion");
            hashMap3.put(a10.c(), a10.d());
        }
        for (Map.Entry next2 : f39136c.entrySet()) {
            int intValue = ((Number) next2.getValue()).intValue();
            hashMap3.put(((Class) next2.getKey()).getName(), "kotlin.Function" + intValue);
        }
        f39139f = hashMap3;
        LinkedHashMap linkedHashMap = new LinkedHashMap(m0.e(hashMap3.size()));
        for (Map.Entry entry : hashMap3.entrySet()) {
            linkedHashMap.put(entry.getKey(), s.d1((String) entry.getValue(), '.', (String) null, 2, (Object) null));
        }
        f39140g = linkedHashMap;
    }

    public i(@NotNull Class<?> cls) {
        this.f39141a = cls;
    }

    private final Void q() {
        throw new bl.b();
    }

    public boolean equals(Object obj) {
        return (obj instanceof i) && Intrinsics.a(bl.a.c(this), bl.a.c((d) obj));
    }

    public boolean h() {
        q();
        throw new sk.i();
    }

    public int hashCode() {
        return bl.a.c(this).hashCode();
    }

    @NotNull
    public List<kotlin.reflect.p> i() {
        q();
        throw new sk.i();
    }

    @NotNull
    public Class<?> j() {
        return this.f39141a;
    }

    public String l() {
        return f39135b.a(j());
    }

    public String n() {
        return f39135b.b(j());
    }

    @NotNull
    public String toString() {
        return j().toString() + " (Kotlin reflection is not available)";
    }
}
